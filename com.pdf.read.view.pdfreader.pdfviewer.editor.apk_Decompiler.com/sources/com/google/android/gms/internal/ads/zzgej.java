package com.google.android.gms.internal.ads;

import java.util.concurrent.TimeoutException;

final class zzgej extends TimeoutException {
    public /* synthetic */ zzgej(String str, zzgek zzgek) {
        super(str);
    }

    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
