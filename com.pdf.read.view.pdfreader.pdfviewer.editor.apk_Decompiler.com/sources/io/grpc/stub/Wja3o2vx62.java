package io.grpc.stub;

import com.google.common.base.BsUTWEAMAI;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0.eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7613SJowARcXwM;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public abstract class Wja3o2vx62 {
    public static final boolean HISPj7KHQ7 = (!BsUTWEAMAI.eyd3OXAZgV(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")));
    public static final C7613SJowARcXwM Wja3o2vx62 = new C7613SJowARcXwM("internal-stub-type");
    private static final Logger logger = Logger.getLogger(Wja3o2vx62.class.getName());

    public static Object DxDJysLV5r(oOOO0O0O.oO0.Wja3o2vx62 wja3o2vx62) {
        StatusRuntimeException statusRuntimeException;
        try {
            return wja3o2vx62.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new StatusRuntimeException(C7622o0000oO.Wja3o2vx62.OooO0OO("Thread interrupted").OooO0O0(e));
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            C5505OooOOO0.OoooO0O(cause, "t");
            Throwable th = cause;
            while (true) {
                if (th != null) {
                    if (!(th instanceof StatusException)) {
                        if (th instanceof StatusRuntimeException) {
                            StatusRuntimeException statusRuntimeException2 = (StatusRuntimeException) th;
                            statusRuntimeException = new StatusRuntimeException(statusRuntimeException2.getStatus(), statusRuntimeException2.getTrailers());
                            break;
                        }
                        th = th.getCause();
                    } else {
                        StatusException statusException = (StatusException) th;
                        statusRuntimeException = new StatusRuntimeException(statusException.getStatus(), statusException.getTrailers());
                        break;
                    }
                } else {
                    statusRuntimeException = new StatusRuntimeException(C7622o0000oO.eyd3OXAZgV.OooO0OO("unexpected exception").OooO0O0(cause));
                    break;
                }
            }
            throw statusRuntimeException;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object HISPj7KHQ7(oOOO0O0O.oO00ooOo.C7553OooO00o r3, oOOO0O0O.oO00ooOo.o000OOo r4, oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB r5, java.lang.Object r6) {
        /*
            io.grpc.stub.ClientCalls$ThreadlessExecutor r0 = new io.grpc.stub.ClientCalls$ThreadlessExecutor
            r0.<init>()
            oOOO0O0O.oO00ooOo.SJowARcXwM r1 = Wja3o2vx62
            io.grpc.stub.ClientCalls$StubType r2 = io.grpc.stub.ClientCalls$StubType.BLOCKING
            oOOO0O0O.oO00ooOo.OyIbF7L6XB r5 = r5.OooO0OO(r1, r2)
            oOOO0O0O.oO00ooOo.cWbN6pumKk r5 = oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB.OooO0O0(r5)
            r5.Wja3o2vx62 = r0
            oOOO0O0O.oO00ooOo.OyIbF7L6XB r1 = new oOOO0O0O.oO00ooOo.OyIbF7L6XB
            r1.<init>(r5)
            oOOO0O0O.oO00ooOo.OooO0o0 r3 = r3.OyIbF7L6XB(r4, r1)
            r4 = 0
            oOOO0O0O.oO0.Wja3o2vx62 r5 = eyd3OXAZgV(r3, r6)     // Catch:{ RuntimeException -> 0x002f, Error -> 0x002d }
        L_0x0021:
            boolean r6 = r5.isDone()     // Catch:{ RuntimeException -> 0x002f, Error -> 0x002d }
            if (r6 != 0) goto L_0x0042
            r0.waitAndDrain()     // Catch:{ InterruptedException -> 0x0031 }
            goto L_0x0021
        L_0x002b:
            r3 = move-exception
            goto L_0x0058
        L_0x002d:
            r5 = move-exception
            goto L_0x0053
        L_0x002f:
            r5 = move-exception
            goto L_0x0053
        L_0x0031:
            r4 = move-exception
            r6 = 1
            java.lang.String r1 = "Thread interrupted"
            r3.HISPj7KHQ7(r1, r4)     // Catch:{ RuntimeException -> 0x0040, Error -> 0x003d, all -> 0x003a }
            r4 = r6
            goto L_0x0021
        L_0x003a:
            r3 = move-exception
            r4 = r6
            goto L_0x0058
        L_0x003d:
            r5 = move-exception
        L_0x003e:
            r4 = r6
            goto L_0x0053
        L_0x0040:
            r5 = move-exception
            goto L_0x003e
        L_0x0042:
            r0.shutdown()     // Catch:{ RuntimeException -> 0x002f, Error -> 0x002d }
            java.lang.Object r3 = DxDJysLV5r(r5)     // Catch:{ RuntimeException -> 0x002f, Error -> 0x002d }
            if (r4 == 0) goto L_0x0052
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
        L_0x0052:
            return r3
        L_0x0053:
            Wja3o2vx62(r3, r5)     // Catch:{ all -> 0x002b }
            r3 = 0
            throw r3     // Catch:{ all -> 0x002b }
        L_0x0058:
            if (r4 == 0) goto L_0x0061
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
        L_0x0061:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.stub.Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.oO00ooOo.OooO00o, oOOO0O0O.oO00ooOo.o000OOo, oOOO0O0O.oO00ooOo.OyIbF7L6XB, java.lang.Object):java.lang.Object");
    }

    public static void Wja3o2vx62(C7558OooO0o0 oooO0o0, Throwable th) {
        try {
            oooO0o0.HISPj7KHQ7((String) null, th);
        } catch (Error | RuntimeException e) {
            logger.log(Level.SEVERE, "RuntimeException encountered while closing call", e);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else if (th instanceof Error) {
            throw ((Error) th);
        } else {
            throw new AssertionError(th);
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public static oOOO0O0O.oO0.Wja3o2vx62 eyd3OXAZgV(C7558OooO0o0 oooO0o0, Object obj) {
        oOOO0O0O.oO0.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.oO0.Wja3o2vx62(oooO0o0);
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(wja3o2vx62);
        oooO0o0.BsUTWEAMAI(eyd3oxazgv, new Object());
        eyd3oxazgv.BsUTWEAMAI();
        try {
            oooO0o0.DxDJysLV5r(obj);
            oooO0o0.Wja3o2vx62();
            return wja3o2vx62;
        } catch (Error | RuntimeException e) {
            Wja3o2vx62(oooO0o0, e);
            throw null;
        }
    }
}
