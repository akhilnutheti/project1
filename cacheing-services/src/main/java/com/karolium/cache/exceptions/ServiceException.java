package com.karolium.cache.exceptions;

/**
 * Service Exception Occurs when anything unexpected within UCBOS Services
 * 
 * @author Shivling
 */
public class ServiceException extends BaseException {

    private static final long serialVersionUID = 1L;

    /**
     * Method to set arguments for Exception
     * 
     * @param args array of arguments used as parameter in Message
     * @return ServiceException the Exception to which arguments are applied
     */
    @Override
    public ServiceException set(Object[] args) {
        super.set(args);
        return this;
    }

    /**
     * Method to set one argument for Exception
     * 
     * @param arg1 argument used as parameter in Message
     * @return ServiceException the Exception to which arguments are applied
     */
    @Override
    public ServiceException set(Object arg1) {
        super.set(new Object[] {arg1});
        return this;
    }

    /**
     * Method to set one argument for Exception
     * 
     * @param arg1 argument used as first parameter in Message
     * @param arg2 argument used as second parameter in Message
     * @return ServiceException the Exception to which arguments are applied
     */
    @Override
    public ServiceException set(Object arg1, Object arg2) {
        super.set(new Object[] {arg1, arg2});
        return this;
    }

    /**
     * Constructor for ServiceException with ErrorCode
     * 
     * @param errorCode the Error Code to set
     */
    public ServiceException(ErrorCode errorCode) {
        super(errorCode);
    }

    /**
     * Constructor for ServiceException with Message and ErrorCode
     * 
     * @param message the Message
     * @param errorCode the Error Code to set
     */
    public ServiceException(String message, ErrorCode errorCode) {
        super(message, errorCode);
    }

    /**
     * Constructor for ServiceException with Throwable and ErrorCode
     * 
     * @param cause the Throwable exception
     * @param errorCode the Error Code to set
     */
    public ServiceException(Throwable cause, ErrorCode errorCode) {
        super(cause, errorCode);
    }

    /**
     * Constructor for ServiceException with Message, Throwable and ErrorCode
     * 
     * @param message the Message
     * @param cause the Throwable exception
     * @param errorCode the Error Code to set
     */
    public ServiceException(String message, Throwable cause, ErrorCode errorCode) {
        super(message, cause, errorCode);
    }

}
