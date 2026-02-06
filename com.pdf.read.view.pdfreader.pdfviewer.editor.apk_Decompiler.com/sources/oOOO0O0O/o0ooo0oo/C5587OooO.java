package oOOO0O0O.o0oOO0Oo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.OooO0OO;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o00OoO.C2421OoooO0;
import oOOO0O0O.o00OoO.C2427OoooOo0;

/* renamed from: oOOO0O0O.o0oOO0Oo.OooO  reason: case insensitive filesystem */
public final class C5587OooO {
    @Nullable
    private OooO0OO adapter;
    private boolean attached;
    private final boolean autoRefresh = true;
    @Nullable
    private C5594OooO0oO onPageChangeCallback;
    @Nullable
    private C5600cWbN6pumKk onTabSelectedListener;
    @Nullable
    private C2427OoooOo0 pagerAdapterObserver;
    private final boolean smoothScroll = true;
    private final C5592OooO0o tabConfigurationStrategy;
    @NonNull
    private final TabLayout tabLayout;
    @NonNull
    private final ViewPager2 viewPager;

    public C5587OooO(TabLayout tabLayout2, ViewPager2 viewPager2, C5592OooO0o oooO0o) {
        this.tabLayout = tabLayout2;
        this.viewPager = viewPager2;
        this.tabConfigurationStrategy = oooO0o;
    }

    public final void HISPj7KHQ7() {
        if (!this.attached) {
            OooO0OO adapter2 = this.viewPager.getAdapter();
            this.adapter = adapter2;
            if (adapter2 != null) {
                this.attached = true;
                C5594OooO0oO oooO0oO = new C5594OooO0oO(this.tabLayout);
                this.onPageChangeCallback = oooO0oO;
                this.viewPager.eyd3OXAZgV(oooO0oO);
                C5595OooO0oo oooO0oo = new C5595OooO0oo(this.viewPager, this.smoothScroll);
                this.onTabSelectedListener = oooO0oo;
                this.tabLayout.cWbN6pumKk(oooO0oo);
                if (this.autoRefresh) {
                    C2421OoooO0 ooooO0 = new C2421OoooO0(this, 2);
                    this.pagerAdapterObserver = ooooO0;
                    this.adapter.registerAdapterDataObserver(ooooO0);
                }
                eyd3OXAZgV();
                this.tabLayout.OooOO0o(this.viewPager.getCurrentItem(), 0.0f, true, true, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    public final void Wja3o2vx62() {
        OooO0OO oooO0OO;
        if (this.autoRefresh && (oooO0OO = this.adapter) != null) {
            oooO0OO.unregisterAdapterDataObserver(this.pagerAdapterObserver);
            this.pagerAdapterObserver = null;
        }
        this.tabLayout.OooO(this.onTabSelectedListener);
        this.viewPager.cWbN6pumKk(this.onPageChangeCallback);
        this.onTabSelectedListener = null;
        this.onPageChangeCallback = null;
        this.adapter = null;
        this.attached = false;
    }

    public final void eyd3OXAZgV() {
        int min;
        this.tabLayout.OooO0oo();
        OooO0OO oooO0OO = this.adapter;
        if (oooO0OO != null) {
            int itemCount = oooO0OO.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                C5588OooO00o OooO0o = this.tabLayout.OooO0o();
                this.tabConfigurationStrategy.eyd3OXAZgV(OooO0o, i);
                this.tabLayout.SJowARcXwM(OooO0o, false);
            }
            if (itemCount > 0 && (min = Math.min(this.viewPager.getCurrentItem(), this.tabLayout.getTabCount() - 1)) != this.tabLayout.getSelectedTabPosition()) {
                TabLayout tabLayout2 = this.tabLayout;
                tabLayout2.OooOO0(tabLayout2.OooO0o0(min), true);
            }
        }
    }
}
