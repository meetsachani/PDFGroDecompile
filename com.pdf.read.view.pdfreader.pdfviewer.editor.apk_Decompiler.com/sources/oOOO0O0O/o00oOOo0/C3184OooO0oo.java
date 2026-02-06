package oOOO0O0O.o00oOoo0;

import android.graphics.drawable.Drawable;
import com.airbnb.lottie.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oOoo0.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C3184OooO0oo implements Runnable {
    public final /* synthetic */ Wja3o2vx62 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3184OooO0oo(Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000OO = wja3o2vx62;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62 wja3o2vx62 = this.o0000OO;
                Drawable.Callback callback = wja3o2vx62.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(wja3o2vx62);
                    return;
                }
                return;
            default:
                Wja3o2vx62.Wja3o2vx62(this.o0000OO);
                return;
        }
    }
}
