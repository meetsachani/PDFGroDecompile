package oOOO0O0O.oo00oO;

import android.graphics.Rect;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.o00O0O;
import oOOO0O0O.o000Oooo.oo0o0Oo;

public final class HISPj7KHQ7 implements C1526OooOo0o {
    private final Rect mTempRect = new Rect();
    public final /* synthetic */ ViewPager o0000OO0;

    public HISPj7KHQ7(ViewPager viewPager) {
        this.o0000OO0 = viewPager;
    }

    public final oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        oo0o0Oo OyIbF7L6XB = C1550OoooOo0.OyIbF7L6XB(view, oo0o0oo);
        if (OyIbF7L6XB.OooO0oo()) {
            return OyIbF7L6XB;
        }
        Rect rect = this.mTempRect;
        rect.left = OyIbF7L6XB.OooO0O0();
        rect.top = OyIbF7L6XB.OooO0Oo();
        rect.right = OyIbF7L6XB.OooO0OO();
        rect.bottom = OyIbF7L6XB.OooO00o();
        ViewPager viewPager = this.o0000OO0;
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            oo0o0Oo eyd3OXAZgV = C1550OoooOo0.eyd3OXAZgV(viewPager.getChildAt(i), OyIbF7L6XB);
            rect.left = Math.min(eyd3OXAZgV.OooO0O0(), rect.left);
            rect.top = Math.min(eyd3OXAZgV.OooO0Oo(), rect.top);
            rect.right = Math.min(eyd3OXAZgV.OooO0OO(), rect.right);
            rect.bottom = Math.min(eyd3OXAZgV.OooO00o(), rect.bottom);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        o00O0O o00o0o = new o00O0O(OyIbF7L6XB);
        o00o0o.DxDJysLV5r(eyd3OXAZgV.Wja3o2vx62(i2, i3, i4, i5));
        return o00o0o.HISPj7KHQ7();
    }
}
