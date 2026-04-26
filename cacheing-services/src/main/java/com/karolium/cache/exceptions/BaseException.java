package com.karolium.cache.exceptions;

/**
 * Occurs when anything unexpected within UCBOS Platform
 * 
 * @author Prasanna
 */
public class BaseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Error Code object having Message Key and Default Message
     */
    private ErrorCode errorCode;

    /**
     * An array of arguments used for parameters within the message Parameters look like "{0}", "{1}", "{2}" within a
     * message), or null if none.
     */
    private Object[] args;

    /**
     * Method to set arguments for Exception
     * 
     * @param arguments array of arguments used as parameter in Message
     * @return UcbosException the Exception to which arguments are applied
     */
    public BaseException set(Object[] arguments) {
        this.args = arguments;
        return this;
    }

    /**
     * Method to set one argument for Exception
     * 
     * @param arg1 argument used as parameter in Message
     * @return UcbosException the Exception to which arguments are applied
     */
    public BaseException set(Object arg1) {
        this.args = new Object[] {arg1};
        return this;
    }

    /**
     * Method to set one argument for Exception
     * 
     * @param arg1 argument used as first parameter in Message
     * @param arg2 argument used as second parameter in Message
     * @return UcbosException the Exception to which arguments are applied
     */
    public BaseException set(Object arg1, Object arg2) {
        this.args = new Object[] {arg1, arg2};
        return this;
    }

    /**
     * Constructor for UcbosException with ErrorCode
     * 
     * @param errorCode the Error Code to set
     */
    public BaseException(ErrorCode errorCode) {
        super(errorCode.getDefaultMessage());
        this.errorCode = errorCode;
    }

    /**
     * Constructor for UcbosException with Message and ErrorCode
     * 
     * @param message the Message
     * @param errorCode the Error Code to set
     */
    public BaseException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * Constructor for UcbosException with Throwable and ErrorCode
     * 
     * @param cause the Throwable exception
     * @param errorCode the Error Code to set
     */
    public BaseException(Throwable cause, ErrorCode errorCode) {
        super(errorCode.getDefaultMessage(), cause);
        this.errorCode = errorCode;
    }

    /**
     * Constructor for UcbosException with Throwable, ErrorCode and resultBean
     * 
     * @param cause the Throwable exception
     * @param errorCode the Error Code to set
     * @param resultBean Result Bean Object
     */
//    public BaseException(Throwable cause, ErrorCode errorCode, ResultBean resultBean) {
//        super(errorCode.getDefaultMessage(), cause);
//        this.errorCode = errorCode;
//        this.set(resultBean);
//    }

    /**
     * Constructor for UcbosException with Throwable, ErrorCode and ResultBean
     * 
     * @param errorCode the Error Code to set
     * @param resultBean Result Bean Object
     */
//    public BaseException(ErrorCode errorCode, ResultBean resultBean) {
//        super(errorCode.getDefaultMessage());
//        this.errorCode = errorCode;
//        this.set(resultBean);
//    }

    /**
     * Constructor for UcbosException with Message, Throwable and ErrorCode
     * 
     * @param message the Message
     * @param cause the Throwable exception
     * @param errorCode the Error Code to set
     */
    public BaseException(String message, Throwable cause, ErrorCode errorCode) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    /**
     * @return the errorCode
     */
    public ErrorCode getErrorCode() {
        return this.errorCode;
    }

    /**
     * @param errorCode the errorCode to set
     */
    public void setErrorCode(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    /**
     * @return the args
     */
    public Object[] getArgs() {
        return args;
    }

    /**
     * @param args the args to set
     */
    public void setArgs(Object[] args) {
        this.args = args;
    }

}
