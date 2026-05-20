package com.pushfusion.mpns.exceptions;

/**
 * Base class for all the exceptions thrown in Apns Library
 */
public abstract class MpnsException extends RuntimeException {
    private static final long serialVersionUID = -4756693306121825229L;

    public MpnsException()                      { super(); }
    public MpnsException(String message)        { super(message); }
    public MpnsException(Throwable cause)       { super(cause); }
    public MpnsException(String m, Throwable c) { super(m, c); }

}
