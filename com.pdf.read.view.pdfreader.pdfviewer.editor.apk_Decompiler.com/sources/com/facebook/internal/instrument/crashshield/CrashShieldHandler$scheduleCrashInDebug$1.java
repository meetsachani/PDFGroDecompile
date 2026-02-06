package com.facebook.internal.instrument.crashshield;

public final class CrashShieldHandler$scheduleCrashInDebug$1 implements Runnable {
    public final /* synthetic */ Throwable o0000OO0;

    public CrashShieldHandler$scheduleCrashInDebug$1(Throwable th) {
        this.o0000OO0 = th;
    }

    public void run() {
        throw new RuntimeException(this.o0000OO0);
    }
}
