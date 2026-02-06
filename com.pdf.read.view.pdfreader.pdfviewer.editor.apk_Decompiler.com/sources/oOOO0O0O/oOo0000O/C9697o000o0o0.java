package oOOO0O0O.oOo0000O;

import io.grpc.StatusRuntimeException;
import java.lang.Thread;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

/* renamed from: oOOO0O0O.oOo0000O.o000o0o0  reason: case insensitive filesystem */
public final class C9697o000o0o0 implements Thread.UncaughtExceptionHandler {
    public final void uncaughtException(Thread thread, Throwable th) {
        throw new StatusRuntimeException(C7622o0000oO.R7N8DF4OVS(th).OooO0OO("Uncaught exception in the SynchronizationContext. Re-thrown."));
    }
}
