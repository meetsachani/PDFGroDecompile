package oOOO0O0O.oO000o;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o0oOO0Oo.C5585DxDJysLV5r;

/* renamed from: oOOO0O0O.oO000o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7233HISPj7KHQ7 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ TabLayout o0000OO0;
    public final /* synthetic */ C7234Wja3o2vx62 o0000OOO;

    public C7233HISPj7KHQ7(TabLayout tabLayout, int i, C7234Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = tabLayout;
        this.o0000OO = i;
        this.o0000OOO = wja3o2vx62;
    }

    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        TabLayout tabLayout = this.o0000OO0;
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{tabLayout.getScrollX(), this.o0000OO});
        ofInt.setDuration(this.o0000OOO.tabScrollDuration);
        ofInt.setInterpolator(new C1863Wja3o2vx62());
        ofInt.addUpdateListener(new C5585DxDJysLV5r(tabLayout, 1));
        ofInt.start();
    }
}
