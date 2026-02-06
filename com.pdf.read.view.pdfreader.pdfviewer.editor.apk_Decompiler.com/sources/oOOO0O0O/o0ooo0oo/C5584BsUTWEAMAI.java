package oOOO0O0O.o0oOO0Oo;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.oo00oO.BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0oOO0Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5584BsUTWEAMAI implements BsUTWEAMAI {
    public final /* synthetic */ TabLayout HISPj7KHQ7;
    private boolean autoRefresh;

    public C5584BsUTWEAMAI(TabLayout tabLayout) {
        this.HISPj7KHQ7 = tabLayout;
    }

    public final void HISPj7KHQ7(ViewPager viewPager, PagerAdapter pagerAdapter) {
        TabLayout tabLayout = this.HISPj7KHQ7;
        if (tabLayout.o000O00O == viewPager) {
            tabLayout.OooOO0O(pagerAdapter, this.autoRefresh);
        }
    }

    public final void Wja3o2vx62() {
        this.autoRefresh = true;
    }
}
