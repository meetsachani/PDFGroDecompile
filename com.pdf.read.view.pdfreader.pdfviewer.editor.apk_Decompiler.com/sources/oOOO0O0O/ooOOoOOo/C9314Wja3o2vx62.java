package oOOO0O0O.oOOOOoOO;

import android.os.Handler;
import android.os.Looper;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoOO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9314Wja3o2vx62 {
    private boolean canceled = false;

    public final void HISPj7KHQ7(Object obj) {
        if (!this.canceled) {
            new Handler(Looper.getMainLooper()).post(new C4815DxDJysLV5r(12, this, obj));
        }
    }
}
