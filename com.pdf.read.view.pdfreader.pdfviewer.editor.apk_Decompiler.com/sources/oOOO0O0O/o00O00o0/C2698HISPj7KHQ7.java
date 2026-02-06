package oOOO0O0O.o00o00O0;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o00o00O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2698HISPj7KHQ7 implements LifecycleEventObserver {
    public final /* synthetic */ C2702SJowARcXwM o0000OO;
    public final /* synthetic */ C2700OyIbF7L6XB o0000OO0;

    public C2698HISPj7KHQ7(C2702SJowARcXwM sJowARcXwM, C2700OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO = sJowARcXwM;
        this.o0000OO0 = oyIbF7L6XB;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C2702SJowARcXwM sJowARcXwM = this.o0000OO;
        if (!sJowARcXwM.Wja3o2vx62.Ooooo0o()) {
            lifecycleOwner.getLifecycle().removeObserver(this);
            C2700OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
            int i = C1550OoooOo0.HISPj7KHQ7;
            if (((FrameLayout) oyIbF7L6XB.itemView).isAttachedToWindow()) {
                sJowARcXwM.R7N8DF4OVS(oyIbF7L6XB);
            }
        }
    }
}
