package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: oOOO0O0O.o000Oooo.Oooo  reason: case insensitive filesystem */
public final class C1534Oooo implements View.OnApplyWindowInsetsListener {
    public oo0o0Oo HISPj7KHQ7 = null;
    public final /* synthetic */ View Wja3o2vx62;
    public final /* synthetic */ C1526OooOo0o eyd3OXAZgV;

    public C1534Oooo(View view, C1526OooOo0o oooOo0o) {
        this.Wja3o2vx62 = view;
        this.eyd3OXAZgV = oooOo0o;
    }

    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        oo0o0Oo OooOOO = oo0o0Oo.OooOOO(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        C1526OooOo0o oooOo0o = this.eyd3OXAZgV;
        if (i < 30) {
            C1545OoooO00.HISPj7KHQ7(windowInsets, this.Wja3o2vx62);
            if (OooOOO.equals(this.HISPj7KHQ7)) {
                return oooOo0o.OooO0o(view, OooOOO).OooOOO0();
            }
        }
        this.HISPj7KHQ7 = OooOOO;
        oo0o0Oo OooO0o = oooOo0o.OooO0o(view, OooOOO);
        if (i >= 30) {
            return OooO0o.OooOOO0();
        }
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        C1542Oooo0oo.eyd3OXAZgV(view);
        return OooO0o.OooOOO0();
    }
}
