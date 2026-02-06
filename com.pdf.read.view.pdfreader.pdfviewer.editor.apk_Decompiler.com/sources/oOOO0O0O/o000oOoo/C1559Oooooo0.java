package oOOO0O0O.o000Oooo;

import android.animation.ValueAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import oOOO0O0O.OooO.SJowARcXwM;
import oOOO0O0O.OoooO00.BsUTWEAMAI;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.Oooooo0  reason: case insensitive filesystem */
public final class C1559Oooooo0 implements View.OnApplyWindowInsetsListener {
    private static final int COMPAT_ANIMATION_DURATION = 160;
    public final C1556OooooOO HISPj7KHQ7;
    private oo0o0Oo mLastInsets;

    public C1559Oooooo0(View view, C1556OooooOO oooooOO) {
        this.HISPj7KHQ7 = oooooOO;
        int i = C1550OoooOo0.HISPj7KHQ7;
        oo0o0Oo HISPj7KHQ72 = C1544OoooO0.HISPj7KHQ7(view);
        this.mLastInsets = HISPj7KHQ72 != null ? new o00O0O(HISPj7KHQ72).HISPj7KHQ7() : null;
    }

    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        View view2 = view;
        WindowInsets windowInsets2 = windowInsets;
        if (!view.isLaidOut()) {
            this.mLastInsets = oo0o0Oo.OooOOO(view, windowInsets);
            return C1558Oooooo.OooO00o(view, windowInsets);
        }
        oo0o0Oo OooOOO = oo0o0Oo.OooOOO(view, windowInsets);
        if (this.mLastInsets == null) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            this.mLastInsets = C1544OoooO0.HISPj7KHQ7(view);
        }
        if (this.mLastInsets == null) {
            this.mLastInsets = OooOOO;
            return C1558Oooooo.OooO00o(view, windowInsets);
        }
        C1556OooooOO OooO0O0 = C1558Oooooo.OooO0O0(view);
        if (OooO0O0 != null && Objects.equals(OooO0O0.o0000OO0, windowInsets2)) {
            return C1558Oooooo.OooO00o(view, windowInsets);
        }
        oo0o0Oo oo0o0oo = this.mLastInsets;
        int i2 = 0;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if (!OooOOO.R7N8DF4OVS(i3).equals(oo0o0oo.R7N8DF4OVS(i3))) {
                i2 |= i3;
            }
        }
        if (i2 == 0) {
            return C1558Oooooo.OooO00o(view, windowInsets);
        }
        oo0o0Oo oo0o0oo2 = this.mLastInsets;
        C1574ooOO oooo = new C1574ooOO(i2, C1558Oooooo.BsUTWEAMAI(i2, OooOOO, oo0o0oo2), 160);
        oooo.DxDJysLV5r(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(oooo.HISPj7KHQ7());
        eyd3OXAZgV R7N8DF4OVS = OooOOO.R7N8DF4OVS(i2);
        eyd3OXAZgV R7N8DF4OVS2 = oo0o0oo2.R7N8DF4OVS(i2);
        int min = Math.min(R7N8DF4OVS.HISPj7KHQ7, R7N8DF4OVS2.HISPj7KHQ7);
        int i4 = R7N8DF4OVS.Wja3o2vx62;
        int i5 = R7N8DF4OVS2.Wja3o2vx62;
        int min2 = Math.min(i4, i5);
        int i6 = R7N8DF4OVS.eyd3OXAZgV;
        int i7 = R7N8DF4OVS2.eyd3OXAZgV;
        int min3 = Math.min(i6, i7);
        ValueAnimator valueAnimator = duration;
        int i8 = R7N8DF4OVS.DxDJysLV5r;
        int i9 = i2;
        int i10 = R7N8DF4OVS2.DxDJysLV5r;
        C1555OooooO0 oooooO0 = new C1555OooooO0(eyd3OXAZgV.Wja3o2vx62(min, min2, min3, Math.min(i8, i10)), eyd3OXAZgV.Wja3o2vx62(Math.max(R7N8DF4OVS.HISPj7KHQ7, R7N8DF4OVS2.HISPj7KHQ7), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
        C1558Oooooo.cWbN6pumKk(view2, oooo, windowInsets2, false);
        ValueAnimator valueAnimator2 = valueAnimator;
        valueAnimator2.addUpdateListener(new C1557OooooOo(oooo, OooOOO, oo0o0oo2, i9, view));
        valueAnimator2.addListener(new SJowARcXwM(4, (KeyEvent.Callback) view2, (Object) oooo));
        C1528OooOoO0.HISPj7KHQ7(view2, new BsUTWEAMAI(view2, oooo, oooooO0, valueAnimator2));
        this.mLastInsets = OooOOO;
        return C1558Oooooo.OooO00o(view, windowInsets);
    }
}
