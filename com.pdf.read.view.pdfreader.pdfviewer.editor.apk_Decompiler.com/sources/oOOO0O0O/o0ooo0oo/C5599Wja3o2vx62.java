package oOOO0O0O.o0oOO0Oo;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOO0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5599Wja3o2vx62 extends C5601eyd3OXAZgV {
    private static final float FADE_THRESHOLD = 0.5f;

    public final void Wja3o2vx62(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        int i = (f > FADE_THRESHOLD ? 1 : (f == FADE_THRESHOLD ? 0 : -1));
        if (i >= 0) {
            view = view2;
        }
        RectF HISPj7KHQ7 = C5601eyd3OXAZgV.HISPj7KHQ7(tabLayout, view);
        float Wja3o2vx62 = i < 0 ? C5010HISPj7KHQ7.Wja3o2vx62(1.0f, 0.0f, 0.0f, FADE_THRESHOLD, f) : C5010HISPj7KHQ7.Wja3o2vx62(0.0f, 1.0f, FADE_THRESHOLD, 1.0f, f);
        drawable.setBounds((int) HISPj7KHQ7.left, drawable.getBounds().top, (int) HISPj7KHQ7.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (Wja3o2vx62 * 255.0f));
    }
}
