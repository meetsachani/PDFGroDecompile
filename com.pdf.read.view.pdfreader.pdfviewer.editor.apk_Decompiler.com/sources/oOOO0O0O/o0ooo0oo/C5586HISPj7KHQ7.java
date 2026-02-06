package oOOO0O0O.o0oOO0Oo;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOO0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5586HISPj7KHQ7 extends C5601eyd3OXAZgV {
    public final void Wja3o2vx62(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float f2;
        float f3;
        RectF HISPj7KHQ7 = C5601eyd3OXAZgV.HISPj7KHQ7(tabLayout, view);
        RectF HISPj7KHQ72 = C5601eyd3OXAZgV.HISPj7KHQ7(tabLayout, view2);
        if (HISPj7KHQ7.left < HISPj7KHQ72.left) {
            double d = (((double) f) * 3.141592653589793d) / 2.0d;
            f3 = (float) (1.0d - Math.cos(d));
            f2 = (float) Math.sin(d);
        } else {
            double d2 = (((double) f) * 3.141592653589793d) / 2.0d;
            f2 = (float) (1.0d - Math.cos(d2));
            f3 = (float) Math.sin(d2);
        }
        drawable.setBounds(C5010HISPj7KHQ7.eyd3OXAZgV(f3, (int) HISPj7KHQ7.left, (int) HISPj7KHQ72.left), drawable.getBounds().top, C5010HISPj7KHQ7.eyd3OXAZgV(f2, (int) HISPj7KHQ7.right, (int) HISPj7KHQ72.right), drawable.getBounds().bottom);
    }
}
