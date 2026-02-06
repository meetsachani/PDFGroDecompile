package oOOO0O0O.o00O0Oo0;

import android.os.Looper;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.o000oo0o.C1767HISPj7KHQ7;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0Oo0.OooOO0O  reason: case insensitive filesystem */
public final class C2158OooOO0O {
    private static final int ACTION_TYPE_DONT_RETRY = 2;
    private static final int ACTION_TYPE_DONT_RETRY_FATAL = 3;
    private static final int ACTION_TYPE_RETRY = 0;
    private static final int ACTION_TYPE_RETRY_AND_RESET_ERROR_COUNT = 1;
    public static final C2153OooO0o HISPj7KHQ7 = new C2153OooO0o(2, C.TIME_UNSET);
    private static final String THREAD_NAME_PREFIX = "ExoPlayer:Loader:";
    public static final C2153OooO0o Wja3o2vx62 = new C2153OooO0o(3, C.TIME_UNSET);
    /* access modifiers changed from: private */
    public C2155OooO0oO currentTask;
    /* access modifiers changed from: private */
    public final ExecutorService downloadExecutorService;
    /* access modifiers changed from: private */
    public IOException fatalError;

    public C2158OooOO0O(String str) {
        String concat = THREAD_NAME_PREFIX.concat(str);
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.downloadExecutorService = Executors.newSingleThreadExecutor(new C1767HISPj7KHQ7(concat, 1));
    }

    public final void BsUTWEAMAI() {
        C2155OooO0oO oooO0oO = this.currentTask;
        C8253OooO0Oo.OooOOOO(oooO0oO);
        oooO0oO.HISPj7KHQ7(false);
    }

    public final void OooO00o(C2148OooO oooO) {
        C2155OooO0oO oooO0oO = this.currentTask;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7(true);
        }
        if (oooO != null) {
            this.downloadExecutorService.execute(new C2157OooOO0(oooO));
        }
        this.downloadExecutorService.shutdown();
    }

    public final long OooO0O0(C2156OooO0oo oooO0oo, C2154OooO0o0 oooO0o0, int i) {
        Looper myLooper = Looper.myLooper();
        C8253OooO0Oo.OooOOOO(myLooper);
        this.fatalError = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new C2155OooO0oO(this, myLooper, oooO0oo, oooO0o0, i, elapsedRealtime).eyd3OXAZgV(0);
        return elapsedRealtime;
    }

    public final void OyIbF7L6XB(int i) {
        IOException iOException = this.fatalError;
        if (iOException == null) {
            C2155OooO0oO oooO0oO = this.currentTask;
            if (oooO0oO != null) {
                if (i == Integer.MIN_VALUE) {
                    i = oooO0oO.o0000OO0;
                }
                oooO0oO.Wja3o2vx62(i);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void R7N8DF4OVS() {
        this.fatalError = null;
    }

    public final boolean SJowARcXwM() {
        return this.currentTask != null;
    }

    public final boolean cWbN6pumKk() {
        return this.fatalError != null;
    }
}
