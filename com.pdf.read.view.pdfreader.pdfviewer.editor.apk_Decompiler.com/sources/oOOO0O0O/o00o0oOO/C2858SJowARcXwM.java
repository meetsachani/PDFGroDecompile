package oOOO0O0O.o00o0Ooo;

import android.content.Intent;

/* renamed from: oOOO0O0O.o00o0Ooo.SJowARcXwM  reason: case insensitive filesystem */
public final class C2858SJowARcXwM implements Runnable {
    private final C2855OooO0O0 mDispatcher;
    private final Intent mIntent;
    private final int mStartId;

    public C2858SJowARcXwM(int i, Intent intent, C2855OooO0O0 oooO0O0) {
        this.mDispatcher = oooO0O0;
        this.mIntent = intent;
        this.mStartId = i;
    }

    public final void run() {
        this.mDispatcher.HISPj7KHQ7(this.mStartId, this.mIntent);
    }
}
