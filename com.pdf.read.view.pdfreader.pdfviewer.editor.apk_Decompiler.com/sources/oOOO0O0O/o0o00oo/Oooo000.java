package oOOO0O0O.o0O00OO;

import android.os.Handler;
import android.os.Looper;
import oOOO0O0O.OooO0oo.C0402HISPj7KHQ7;

public final class Oooo000 {
    private final Handler handler = new Handler(Looper.getMainLooper(), new C0402HISPj7KHQ7(1));
    private boolean isRecycling;

    public final synchronized void HISPj7KHQ7(C3627OooOoo oooOoo, boolean z) {
        try {
            if (!this.isRecycling) {
                if (!z) {
                    this.isRecycling = true;
                    oooOoo.HISPj7KHQ7();
                    this.isRecycling = false;
                }
            }
            this.handler.obtainMessage(1, oooOoo).sendToTarget();
        } catch (Throwable th) {
            throw th;
        }
    }
}
