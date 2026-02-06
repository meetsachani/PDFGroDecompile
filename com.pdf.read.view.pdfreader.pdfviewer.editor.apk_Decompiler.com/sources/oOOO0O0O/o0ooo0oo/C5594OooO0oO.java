package oOOO0O0O.o0oOO0Oo;

import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00o00Oo.C2710OooO0O0;

/* renamed from: oOOO0O0O.o0oOO0Oo.OooO0oO  reason: case insensitive filesystem */
public final class C5594OooO0oO extends C2710OooO0O0 {
    private int previousScrollState = 0;
    private int scrollState = 0;
    @NonNull
    private final WeakReference<TabLayout> tabLayoutRef;

    public C5594OooO0oO(TabLayout tabLayout) {
        this.tabLayoutRef = new WeakReference<>(tabLayout);
    }

    public final void HISPj7KHQ7(int i) {
        this.previousScrollState = this.scrollState;
        this.scrollState = i;
        TabLayout tabLayout = this.tabLayoutRef.get();
        if (tabLayout != null) {
            tabLayout.OooOOOO(this.scrollState);
        }
    }

    public final void Wja3o2vx62(int i, float f, int i2) {
        TabLayout tabLayout = this.tabLayoutRef.get();
        if (tabLayout != null) {
            int i3 = this.scrollState;
            tabLayout.OooOO0o(i, f, i3 != 2 || this.previousScrollState == 1, (i3 == 2 && this.previousScrollState == 0) ? false : true, false);
        }
    }

    public final void eyd3OXAZgV(int i) {
        TabLayout tabLayout = this.tabLayoutRef.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
            int i2 = this.scrollState;
            tabLayout.OooOO0(tabLayout.OooO0o0(i), i2 == 0 || (i2 == 2 && this.previousScrollState == 0));
        }
    }
}
