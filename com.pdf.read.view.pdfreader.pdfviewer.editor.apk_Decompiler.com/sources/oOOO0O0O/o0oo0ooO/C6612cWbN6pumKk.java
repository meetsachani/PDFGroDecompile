package oOOO0O0O.o0oo0OoO;

import android.view.ViewTreeObserver;
import com.ironsource.cx;
import oOOO0O0O.oO000O0O.OooOO0;

/* renamed from: oOOO0O0O.o0oo0OoO.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C6612cWbN6pumKk implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C6612cWbN6pumKk(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onWindowFocusChanged(boolean z) {
        switch (this.HISPj7KHQ7) {
            case 0:
                cx.a((cx) this.Wja3o2vx62, z);
                return;
            default:
                ((OooOO0) this.Wja3o2vx62).onWindowFocusChanged(z);
                return;
        }
    }
}
