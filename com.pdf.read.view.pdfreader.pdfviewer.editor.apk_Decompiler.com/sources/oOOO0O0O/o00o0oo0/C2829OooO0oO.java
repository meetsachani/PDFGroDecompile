package oOOO0O0O.o00o0Oo0;

import android.util.Log;
import java.util.concurrent.CancellationException;
import oOOO0O0O.o00o0Oo.C2813OooOOOo;

/* renamed from: oOOO0O0O.o00o0Oo0.OooO0oO  reason: case insensitive filesystem */
public final class C2829OooO0oO extends C2830OooO0oo {
    private final int mLoggingLevel;

    public C2829OooO0oO(int i) {
        this.mLoggingLevel = i;
    }

    public final void DxDJysLV5r(String str, String str2, Throwable th) {
        if (this.mLoggingLevel <= 6) {
            Log.e(str, str2, th);
        }
    }

    public final void HISPj7KHQ7(String str, String str2) {
        if (this.mLoggingLevel <= 3) {
            Log.d(str, str2);
        }
    }

    public final void OooO00o(String str) {
        if (this.mLoggingLevel <= 2) {
            Log.v(str, "Rescheduling alarm that keeps track of force-stops.");
        }
    }

    public final void OooO0O0(String str, String str2) {
        if (this.mLoggingLevel <= 5) {
            Log.w(str, str2);
        }
    }

    public final void OooO0OO(String str, String str2, RuntimeException runtimeException) {
        if (this.mLoggingLevel <= 5) {
            Log.w(str, str2, runtimeException);
        }
    }

    public final void R7N8DF4OVS(String str, String str2) {
        if (this.mLoggingLevel <= 4) {
            Log.i(str, str2);
        }
    }

    public final void Wja3o2vx62(String str, String str2, Throwable th) {
        if (this.mLoggingLevel <= 3) {
            Log.d(str, str2, th);
        }
    }

    public final void cWbN6pumKk(String str, CancellationException cancellationException) {
        String str2 = C2813OooOOOo.o0000o0;
        if (this.mLoggingLevel <= 4) {
            Log.i(str2, str, cancellationException);
        }
    }

    public final void eyd3OXAZgV(String str, String str2) {
        if (this.mLoggingLevel <= 6) {
            Log.e(str, str2);
        }
    }
}
