package oOOO0O0O.o0oOO0Oo;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0oOO0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public class C5601eyd3OXAZgV {
    private static final int MIN_INDICATOR_WIDTH = 24;

    public static RectF HISPj7KHQ7(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.o000Ooo || !(view instanceof C5591OooO0Oo)) {
            return new RectF((float) view.getLeft(), (float) view.getTop(), (float) view.getRight(), (float) view.getBottom());
        }
        C5591OooO0Oo oooO0Oo = (C5591OooO0Oo) view;
        int contentWidth = oooO0Oo.getContentWidth();
        int contentHeight = oooO0Oo.getContentHeight();
        int OooO0oo = (int) C8252OooO0OO.OooO0oo(24, oooO0Oo.getContext());
        if (contentWidth < OooO0oo) {
            contentWidth = OooO0oo;
        }
        int right = (oooO0Oo.getRight() + oooO0Oo.getLeft()) / 2;
        int bottom = (oooO0Oo.getBottom() + oooO0Oo.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF((float) (right - i), (float) (bottom - (contentHeight / 2)), (float) (i + right), (float) ((right / 2) + bottom));
    }

    public void Wja3o2vx62(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF HISPj7KHQ7 = HISPj7KHQ7(tabLayout, view);
        RectF HISPj7KHQ72 = HISPj7KHQ7(tabLayout, view2);
        drawable.setBounds(C5010HISPj7KHQ7.eyd3OXAZgV(f, (int) HISPj7KHQ7.left, (int) HISPj7KHQ72.left), drawable.getBounds().top, C5010HISPj7KHQ7.eyd3OXAZgV(f, (int) HISPj7KHQ7.right, (int) HISPj7KHQ72.right), drawable.getBounds().bottom);
    }
}
