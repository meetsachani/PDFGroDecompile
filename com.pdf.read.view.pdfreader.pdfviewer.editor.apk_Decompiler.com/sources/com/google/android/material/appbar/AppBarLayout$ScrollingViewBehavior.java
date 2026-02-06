package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0oO0O00.C5583eyd3OXAZgV;

public class AppBarLayout$ScrollingViewBehavior extends C5583eyd3OXAZgV {
    public AppBarLayout$ScrollingViewBehavior() {
    }

    public static void OooOOo0(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = (View) list.get(i);
        }
    }

    public final void OooO0oO(CoordinatorLayout coordinatorLayout, View view) {
        OooOOo0(coordinatorLayout.OooO0O0(view));
    }

    public final boolean R7N8DF4OVS(View view, View view2) {
        return false;
    }

    public boolean SJowARcXwM(CoordinatorLayout coordinatorLayout, View view, View view2) {
        C3464Wja3o2vx62 wja3o2vx62 = ((C3459BsUTWEAMAI) view2.getLayoutParams()).HISPj7KHQ7;
        if (!(wja3o2vx62 instanceof AppBarLayout$BaseBehavior)) {
            return false;
        }
        int OooOOOO = (OooOOOO() + (((AppBarLayout$BaseBehavior) wja3o2vx62).offsetDelta + (view2.getBottom() - view.getTop()))) - OooOOO();
        int i = C1550OoooOo0.HISPj7KHQ7;
        view.offsetTopAndBottom(OooOOOO);
        return false;
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.OooOo00);
        OooOOOo(obtainStyledAttributes.getDimensionPixelSize(0, 0));
        obtainStyledAttributes.recycle();
    }
}
