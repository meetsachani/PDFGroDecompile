package oOOO0O0O.o00o00O0;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.OooOO0.C0404OooO0Oo;

/* renamed from: oOOO0O0O.o00o00O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2703Wja3o2vx62 implements LifecycleEventObserver {
    public final /* synthetic */ Runnable o0000OO;
    public final /* synthetic */ Handler o0000OO0;

    public C2703Wja3o2vx62(Handler handler, C0404OooO0Oo oooO0Oo) {
        this.o0000OO0 = handler;
        this.o0000OO = oooO0Oo;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.o0000OO0.removeCallbacks(this.o0000OO);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
