package oOOO0O0O.o00o00Oo;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OooO0o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: oOOO0O0O.o00o00Oo.OooO00o  reason: case insensitive filesystem */
public final class C2709OooO00o extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 HISPj7KHQ7;

    public C2709OooO00o(ViewPager2 viewPager2) {
        this.HISPj7KHQ7 = viewPager2;
    }

    public final void calculateExtraLayoutSpace(C2448o00o0O o00o0o, int[] iArr) {
        ViewPager2 viewPager2 = this.HISPj7KHQ7;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.calculateExtraLayoutSpace(o00o0o, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    public final void onInitializeAccessibilityNodeInfo(OooO0o oooO0o, C2448o00o0O o00o0o, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(oooO0o, o00o0o, r7n8df4ovs);
        this.HISPj7KHQ7.o0000Oo.getClass();
    }

    public final void onInitializeAccessibilityNodeInfoForItem(OooO0o oooO0o, C2448o00o0O o00o0o, View view, R7N8DF4OVS r7n8df4ovs) {
        ViewPager2 viewPager2 = this.HISPj7KHQ7.o0000Oo.HISPj7KHQ7;
        int i = 0;
        int position = viewPager2.getOrientation() == 1 ? viewPager2.o0000OOO.getPosition(view) : 0;
        if (viewPager2.getOrientation() == 0) {
            i = viewPager2.o0000OOO.getPosition(view);
        }
        r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(position, 1, i, 1, false, false));
    }

    public final boolean performAccessibilityAction(OooO0o oooO0o, C2448o00o0O o00o0o, int i, Bundle bundle) {
        this.HISPj7KHQ7.o0000Oo.getClass();
        return super.performAccessibilityAction(oooO0o, o00o0o, i, bundle);
    }

    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
