package oOOO0O0O.oO0oo00O;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8361OooOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.oO0oo00O.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8553HISPj7KHQ7 {
    public static final C8569OooOOOo HISPj7KHQ7 = new C8569OooOOOo("NO_DECISION");

    public static final Object BsUTWEAMAI(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final boolean DxDJysLV5r(Object obj) {
        return obj == C8552DxDJysLV5r.CLOSED;
    }

    public static final void HISPj7KHQ7(int i) {
        if (i < 1) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final long R7N8DF4OVS(String str, long j, long j2, long j3) {
        String str2;
        int i = C8571OooOOo0.HISPj7KHQ7;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long o0OOO0o = C8337OooOOo0.o0OOO0o(str2);
        if (o0OOO0o != null) {
            long longValue = o0OOO0o.longValue();
            if (j2 <= longValue && longValue <= j3) {
                return longValue;
            }
            StringBuilder sb = new StringBuilder("System property '");
            sb.append(str);
            sb.append("' should be in range ");
            sb.append(j2);
            OooOOO0.OooOOo(sb, "..", j3, ", but is '");
            sb.append(longValue);
            sb.append('\'');
            throw new IllegalStateException(sb.toString().toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
    }

    public static final C8566OooOOO Wja3o2vx62(Object obj) {
        if (obj != C8552DxDJysLV5r.CLOSED) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (C8566OooOOO) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static int cWbN6pumKk(String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return (int) R7N8DF4OVS(str, (long) i, (long) i2, (long) i3);
    }

    public static final void eyd3OXAZgV(C9869SJowARcXwM sJowARcXwM, Throwable th) {
        Throwable th2;
        for (C8361OooOOo Oooo00O : C8580cWbN6pumKk.HISPj7KHQ7()) {
            try {
                Oooo00O.Oooo00O(sJowARcXwM, th);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th3) {
                if (th == th3) {
                    th2 = th;
                } else {
                    th2 = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    C6887OooO0oo.OooO0O0(th2, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
            }
        }
        try {
            C6887OooO0oo.OooO0O0(th, new DiagnosticCoroutineContextException(sJowARcXwM));
        } catch (Throwable unused2) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
