package oOOO0O0O.o00o00Oo;

import androidx.recyclerview.widget.OooO0OO;
import androidx.viewpager2.widget.ViewPager2;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.OooO0o;
import oOOO0O0O.o00OoO.C2427OoooOo0;

/* renamed from: oOOO0O0O.o00o00Oo.OooO0Oo  reason: case insensitive filesystem */
public final class C2712OooO0Oo {
    public final /* synthetic */ ViewPager2 HISPj7KHQ7;
    private final OooO0o mActionPageBackward = new C2711OooO0OO(this, 1);
    private final OooO0o mActionPageForward = new C2711OooO0OO(this, 0);
    private C2427OoooOo0 mAdapterDataObserver;

    public C2712OooO0Oo(ViewPager2 viewPager2) {
        this.HISPj7KHQ7 = viewPager2;
    }

    public final void DxDJysLV5r() {
        int itemCount;
        int i = 16908360;
        ViewPager2 viewPager2 = this.HISPj7KHQ7;
        C1550OoooOo0.OooO0O0(16908360, viewPager2);
        boolean z = false;
        C1550OoooOo0.SJowARcXwM(0, viewPager2);
        C1550OoooOo0.OooO0O0(16908361, viewPager2);
        C1550OoooOo0.SJowARcXwM(0, viewPager2);
        C1550OoooOo0.OooO0O0(16908358, viewPager2);
        C1550OoooOo0.SJowARcXwM(0, viewPager2);
        C1550OoooOo0.OooO0O0(16908359, viewPager2);
        C1550OoooOo0.SJowARcXwM(0, viewPager2);
        if (viewPager2.getAdapter() != null && (itemCount = viewPager2.getAdapter().getItemCount()) != 0 && viewPager2.Wja3o2vx62()) {
            if (viewPager2.getOrientation() == 0) {
                if (viewPager2.o0000OOO.getLayoutDirection() == 1) {
                    z = true;
                }
                int i2 = z ? 16908360 : 16908361;
                if (z) {
                    i = 16908361;
                }
                if (viewPager2.o0000OO0 < itemCount - 1) {
                    C1550OoooOo0.OooO0OO(viewPager2, new BsUTWEAMAI(i2, (String) null), this.mActionPageForward);
                }
                if (viewPager2.o0000OO0 > 0) {
                    C1550OoooOo0.OooO0OO(viewPager2, new BsUTWEAMAI(i, (String) null), this.mActionPageBackward);
                    return;
                }
                return;
            }
            if (viewPager2.o0000OO0 < itemCount - 1) {
                C1550OoooOo0.OooO0OO(viewPager2, new BsUTWEAMAI(16908359, (String) null), this.mActionPageForward);
            }
            if (viewPager2.o0000OO0 > 0) {
                C1550OoooOo0.OooO0OO(viewPager2, new BsUTWEAMAI(16908358, (String) null), this.mActionPageBackward);
            }
        }
    }

    public final void HISPj7KHQ7(OooO0OO oooO0OO) {
        DxDJysLV5r();
        if (oooO0OO != null) {
            oooO0OO.registerAdapterDataObserver(this.mAdapterDataObserver);
        }
    }

    public final void Wja3o2vx62(OooO0OO oooO0OO) {
        if (oooO0OO != null) {
            oooO0OO.unregisterAdapterDataObserver(this.mAdapterDataObserver);
        }
    }

    public final void eyd3OXAZgV(C2715OooO0oO oooO0oO) {
        int i = C1550OoooOo0.HISPj7KHQ7;
        oooO0oO.setImportantForAccessibility(2);
        this.mAdapterDataObserver = new C2721cWbN6pumKk(this, 1);
        ViewPager2 viewPager2 = this.HISPj7KHQ7;
        if (viewPager2.getImportantForAccessibility() == 0) {
            viewPager2.setImportantForAccessibility(1);
        }
    }
}
