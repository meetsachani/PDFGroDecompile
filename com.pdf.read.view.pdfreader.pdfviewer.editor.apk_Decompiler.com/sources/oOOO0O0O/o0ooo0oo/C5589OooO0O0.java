package oOOO0O0O.o0oOO0Oo;

import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import oOOO0O0O.oo00oO.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0oOO0Oo.OooO0O0  reason: case insensitive filesystem */
public final class C5589OooO0O0 implements R7N8DF4OVS {
    private int previousScrollState;
    private int scrollState;
    @NonNull
    private final WeakReference<TabLayout> tabLayoutRef;

    public C5589OooO0O0(TabLayout tabLayout) {
        this.tabLayoutRef = new WeakReference<>(tabLayout);
    }

    public final void HISPj7KHQ7() {
        this.scrollState = 0;
        this.previousScrollState = 0;
    }

    public final void onPageScrollStateChanged(int i) {
        this.previousScrollState = this.scrollState;
        this.scrollState = i;
        TabLayout tabLayout = this.tabLayoutRef.get();
        if (tabLayout != null) {
            tabLayout.OooOOOO(this.scrollState);
        }
    }

    public final void onPageScrolled(int i, float f, int i2) {
        TabLayout tabLayout = this.tabLayoutRef.get();
        if (tabLayout != null) {
            int i3 = this.scrollState;
            tabLayout.OooOO0o(i, f, i3 != 2 || this.previousScrollState == 1, (i3 == 2 && this.previousScrollState == 0) ? false : true, false);
        }
    }

    public final void onPageSelected(int i) {
        TabLayout tabLayout = this.tabLayoutRef.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
            int i2 = this.scrollState;
            tabLayout.OooOO0(tabLayout.OooO0o0(i), i2 == 0 || (i2 == 2 && this.previousScrollState == 0));
        }
    }
}
