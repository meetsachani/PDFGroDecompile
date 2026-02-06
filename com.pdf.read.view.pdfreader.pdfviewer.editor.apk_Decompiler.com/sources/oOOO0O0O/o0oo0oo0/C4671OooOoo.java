package oOOO0O0O.o0Oo0Oo0;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.o000oo0o.C1767HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOoo  reason: case insensitive filesystem */
public final class C4671OooOoo {
    private static final int ACTION_TYPE_DONT_RETRY = 2;
    private static final int ACTION_TYPE_DONT_RETRY_FATAL = 3;
    private static final int ACTION_TYPE_RETRY = 0;
    private static final int ACTION_TYPE_RETRY_AND_RESET_ERROR_COUNT = 1;
    public static final OooOo HISPj7KHQ7 = new OooOo(2, C.TIME_UNSET);
    private static final String THREAD_NAME_PREFIX = "ExoPlayer:Loader:";
    public static final OooOo Wja3o2vx62 = new OooOo(3, C.TIME_UNSET);
    /* access modifiers changed from: private */
    @Nullable
    public C4669OooOoO0 currentTask;
    /* access modifiers changed from: private */
    public final ExecutorService downloadExecutorService;
    /* access modifiers changed from: private */
    @Nullable
    public IOException fatalError;

    public C4671OooOoo(String str) {
        String concat = THREAD_NAME_PREFIX.concat(str);
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.downloadExecutorService = Executors.newSingleThreadExecutor(new C1767HISPj7KHQ7(concat, 2));
    }

    public final void BsUTWEAMAI() {
        C4669OooOoO0 oooOoO0 = this.currentTask;
        C3607eyd3OXAZgV.OooO0o0(oooOoO0);
        oooOoO0.HISPj7KHQ7(false);
    }

    public final void OooO00o(C4670OooOoOO oooOoOO) {
        C4669OooOoO0 oooOoO0 = this.currentTask;
        if (oooOoO0 != null) {
            oooOoO0.HISPj7KHQ7(true);
        }
        if (oooOoOO != null) {
            this.downloadExecutorService.execute(new C4672OooOoo0(oooOoOO));
        }
        this.downloadExecutorService.shutdown();
    }

    public final long OooO0O0(C4668OooOoO oooOoO, C4667OooOo0o oooOo0o, int i) {
        Looper myLooper = Looper.myLooper();
        C3607eyd3OXAZgV.OooO0o0(myLooper);
        this.fatalError = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new C4669OooOoO0(this, myLooper, oooOoO, oooOo0o, i, elapsedRealtime).eyd3OXAZgV(0);
        return elapsedRealtime;
    }

    public final void OyIbF7L6XB(int i) {
        IOException iOException = this.fatalError;
        if (iOException == null) {
            C4669OooOoO0 oooOoO0 = this.currentTask;
            if (oooOoO0 != null) {
                if (i == Integer.MIN_VALUE) {
                    i = oooOoO0.o0000OO0;
                }
                oooOoO0.Wja3o2vx62(i);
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
