package com.karolium.metadata.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.karolium.metadata.logging.CustomLogger;
import com.karolium.metadata.logging.LogMarker;

import lombok.extern.slf4j.Slf4j;

/***
 * Logs:
 * - ENTRY: method name + only @PathVariable and @RequestParam values
 * - EXIT:  method name + HTTP status code + duration
 */
@Slf4j
@Aspect
@Component
public class ControllerLoggingAspect {

    CustomLogger logger = new CustomLogger(ControllerLoggingAspect.class);

    @Around("within(@org.springframework.web.bind.annotation.RestController *)")
    public Object logControllerCall(ProceedingJoinPoint joinPoint) throws Throwable {

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className          = signature.getDeclaringType().getSimpleName();
        String methodName         = signature.getName();

        // ── ENTRY — log only @PathVariable and @RequestParam, never @RequestBody ──
        String safeArgs = extractSafeArgs(joinPoint, signature);
        logger.info(LogMarker.ENTRY, ">>> ENTRY  {}.{}() | params: {}", className, methodName, safeArgs);

        long start = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long elapsed  = System.currentTimeMillis() - start;

            // ── EXIT (success) — log HTTP status only, never the response body ───
            String status = extractStatus(result);
            logger.info(LogMarker.EXIT, "<<< EXIT   {}.{}() | status: {} | duration: {}ms",
                className, methodName, status, elapsed);

            return result;

        } catch (Throwable ex) {
            long elapsed = System.currentTimeMillis() - start;

            // ── EXIT (exception) — exception type and message only ───────────────
            logger.error("<<< EXIT   {}.{}() | duration: {}ms | exception: {} — {}",
                className, methodName, elapsed,
                ex.getClass().getSimpleName(), ex.getMessage());

            throw ex;
        }
    }

    /**
     * Extracts only @PathVariable and @RequestParam argument values.
     * Skips @RequestBody, @RequestHeader, and any other parameter types
     * to avoid logging sensitive data.
     */
    private String extractSafeArgs(ProceedingJoinPoint joinPoint, MethodSignature signature) {
        var parameters = signature.getMethod().getParameters();
        var args       = joinPoint.getArgs();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parameters.length; i++) {
            var param = parameters[i];
            if (param.isAnnotationPresent(PathVariable.class)
                || param.isAnnotationPresent(RequestParam.class)) {

                if (!sb.isEmpty()) sb.append(", ");
                sb.append(param.getName()).append("=").append(args[i]);
            }
        }
        return sb.isEmpty() ? "none" : sb.toString();
    }

    /**
     * Extracts the HTTP status code from a ResponseEntity without
     * touching or serializing the response body.
     */
    private String extractStatus(Object result) {
        if (result instanceof ResponseEntity<?> re) {
            return re.getStatusCode().toString();
        }
        return "OK";
    }
}