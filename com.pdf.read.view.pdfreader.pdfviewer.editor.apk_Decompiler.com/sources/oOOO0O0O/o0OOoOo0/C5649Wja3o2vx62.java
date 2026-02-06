package oOOO0O0O.o0ooOOO0;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o0O0.C1602SJowARcXwM;
import oOOO0O0O.o0Ooo00.C5314R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0ooOOO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5649Wja3o2vx62 implements Runnable {
    private final boolean dismiss;
    public final /* synthetic */ SwipeDismissBehavior o0000OO0;
    private final View view;

    public C5649Wja3o2vx62(SwipeDismissBehavior swipeDismissBehavior, View view2, boolean z) {
        this.o0000OO0 = swipeDismissBehavior;
        this.view = view2;
        this.dismiss = z;
    }

    public final void run() {
        C5314R7N8DF4OVS r7n8df4ovs;
        SwipeDismissBehavior swipeDismissBehavior = this.o0000OO0;
        C1602SJowARcXwM sJowARcXwM = swipeDismissBehavior.o0000OO0;
        if (sJowARcXwM != null && sJowARcXwM.SJowARcXwM()) {
            View view2 = this.view;
            int i = C1550OoooOo0.HISPj7KHQ7;
            view2.postOnAnimation(this);
        } else if (this.dismiss && (r7n8df4ovs = swipeDismissBehavior.o0000OO) != null) {
            r7n8df4ovs.HISPj7KHQ7(this.view);
        }
    }
}
