package oOOO0O0O.o000OoOo;

import android.os.Process;

/* renamed from: oOOO0O0O.o000OoOo.OooO0Oo  reason: case insensitive filesystem */
public final class C1471OooO0Oo extends Thread {
    private final int mPriority;

    public C1471OooO0Oo(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.mPriority = i;
    }

    public final void run() {
        Process.setThreadPriority(this.mPriority);
        super.run();
    }
}
