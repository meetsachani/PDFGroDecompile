package org.bouncycastle.cms;

public class CMSException extends Exception {
    Exception e;

    public CMSException(String str) {
        super(str);
    }

    public Throwable getCause() {
        return this.e;
    }

    public Exception getUnderlyingException() {
        return this.e;
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.e = exc;
    }
}
