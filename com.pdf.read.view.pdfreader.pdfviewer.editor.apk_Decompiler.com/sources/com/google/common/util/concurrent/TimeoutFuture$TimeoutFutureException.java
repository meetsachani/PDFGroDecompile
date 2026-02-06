package com.google.common.util.concurrent;

import java.util.concurrent.TimeoutException;

final class TimeoutFuture$TimeoutFutureException extends TimeoutException {
    public synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    private TimeoutFuture$TimeoutFutureException(String str) {
        super(str);
    }
}
