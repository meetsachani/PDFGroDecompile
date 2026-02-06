package oOOO0O0O.oOOOOoOO;

import android.app.Activity;
import android.view.ViewTreeObserver;

public final class cWbN6pumKk implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b  reason: collision with root package name */
    private final Activity f6925b;
    public final /* synthetic */ OyIbF7L6XB o0000OO0;

    public cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB, Activity activity) {
        this.o0000OO0 = oyIbF7L6XB;
        this.f6925b = activity;
    }

    public final void onGlobalLayout() {
        Activity activity = this.f6925b;
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        int Wja3o2vx62 = OyIbF7L6XB.Wja3o2vx62(oyIbF7L6XB, activity);
        oyIbF7L6XB.d = Wja3o2vx62 > 0;
        if (Wja3o2vx62 > 0 && oyIbF7L6XB.c != Wja3o2vx62) {
            oyIbF7L6XB.c = Wja3o2vx62;
        }
        if (oyIbF7L6XB.e == null || Wja3o2vx62 <= 0) {
            OyIbF7L6XB.cWbN6pumKk(oyIbF7L6XB);
        } else {
            OyIbF7L6XB.R7N8DF4OVS(oyIbF7L6XB);
        }
    }
}
