package oOOO0O0O.o00o0Oo;

import android.os.Handler;
import android.os.Looper;
import oOOO0O0O.o00o0Oo0.C2837OooOOOo;

/* renamed from: oOOO0O0O.o00o0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2818eyd3OXAZgV implements C2837OooOOOo {
    private final Handler mHandler = Handler.createAsync(Looper.getMainLooper());

    public final void HISPj7KHQ7(Runnable runnable) {
        this.mHandler.removeCallbacks(runnable);
    }

    public final void Wja3o2vx62(Runnable runnable, long j) {
        this.mHandler.postDelayed(runnable, j);
    }
}
