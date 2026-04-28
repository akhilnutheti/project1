package com.karolium.metadata.logging;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.spi.LocationAwareLogger;

@Getter
public class CustomLogger {

    private final Logger logger;

    private static final String FQCN = CustomLogger.class.getName();

    public CustomLogger(Class<?> clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }

    /* ===================== INFO ===================== */

    public void info(String message, Object... args) {
        log(null, LocationAwareLogger.INFO_INT, message, args, null);
    }

    public void info(Marker marker, String message, Object... args) {
        log(marker, LocationAwareLogger.INFO_INT, message, args, null);
    }

    public void info(String message, Throwable t) {
        log(null, LocationAwareLogger.INFO_INT, message, null, t);
    }

    /* ===================== DEBUG ===================== */

    public void debug(String message, Object... args) {
        log(null, LocationAwareLogger.DEBUG_INT, message, args, null);
    }

    public void debug(Marker marker, String message, Object... args) {
        log(marker, LocationAwareLogger.DEBUG_INT, message, args, null);
    }

    public void debug(String message, Throwable t) {
        log(null, LocationAwareLogger.DEBUG_INT, message, null, t);
    }

    /* ===================== TRACE ===================== */

    public void trace(String message, Object... args) {
        log(null, LocationAwareLogger.TRACE_INT, message, args, null);
    }

    public void trace(Marker marker, String message, Object... args) {
        log(marker, LocationAwareLogger.TRACE_INT, message, args, null);
    }

    public void trace(String message, Throwable t) {
        log(null, LocationAwareLogger.TRACE_INT, message, null, t);
    }

    /* ===================== WARN ===================== */

    public void warn(String message, Object... args) {
        log(null, LocationAwareLogger.WARN_INT, message, args, null);
    }

    public void warn(Marker marker, String message, Object... args) {
        log(marker, LocationAwareLogger.WARN_INT, message, args, null);
    }

    public void warn(String message, Throwable t) {
        log(null, LocationAwareLogger.WARN_INT, message, null, t);
    }

    /* ===================== ERROR ===================== */

    public void error(String message, Object... args) {
        log(null, LocationAwareLogger.ERROR_INT, message, args, null);
    }

    public void error(Marker marker, String message, Object... args) {
        log(marker, LocationAwareLogger.ERROR_INT, message, args, null);
    }

    public void error(String message, Throwable t) {
        log(null, LocationAwareLogger.ERROR_INT, message, null, t);
    }

    /* ===================== CORE LOG METHOD ===================== */

    private void log(Marker marker, int level, String message, Object[] args, Throwable t) {

        if (!isEnabled(level)) {
            return;
        }

        if (logger instanceof LocationAwareLogger locationAwareLogger) {

            locationAwareLogger.log(
                marker,
                FQCN,
                level,
                message,
                args,
                t
            );

        } else {

            switch (level) {

                case LocationAwareLogger.TRACE_INT:
                    if (t != null) logger.trace(message, t);
                    else logger.trace(message, args);
                    break;

                case LocationAwareLogger.DEBUG_INT:
                    if (t != null) logger.debug(message, t);
                    else logger.debug(message, args);
                    break;

                case LocationAwareLogger.INFO_INT:
                    if (t != null) logger.info(message, t);
                    else logger.info(message, args);
                    break;

                case LocationAwareLogger.WARN_INT:
                    if (t != null) logger.warn(message, t);
                    else logger.warn(message, args);
                    break;

                case LocationAwareLogger.ERROR_INT:
                    if (t != null) logger.error(message, t);
                    else logger.error(message, args);
                    break;

                default:
                    logger.info(message, args);
            }
        }
    }

    private boolean isEnabled(int level) {
        return switch (level) {
            case LocationAwareLogger.TRACE_INT -> logger.isTraceEnabled();
            case LocationAwareLogger.DEBUG_INT -> logger.isDebugEnabled();
            case LocationAwareLogger.INFO_INT  -> logger.isInfoEnabled();
            case LocationAwareLogger.WARN_INT  -> logger.isWarnEnabled();
            case LocationAwareLogger.ERROR_INT -> logger.isErrorEnabled();
            default -> false;
        };
    }
}
