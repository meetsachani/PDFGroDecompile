package androidx.viewpager.widget;

import android.os.Bundle;
import android.view.View;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;

public final class HISPj7KHQ7 extends C1565Wja3o2vx62 {
    public final /* synthetic */ ViewPager HISPj7KHQ7;

    public HISPj7KHQ7(ViewPager viewPager) {
        this.HISPj7KHQ7 = viewPager;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0017, code lost:
        if (r0.getCount() > 1) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
        /*
            r2 = this;
            super.onInitializeAccessibilityEvent(r3, r4)
            java.lang.Class<androidx.viewpager.widget.ViewPager> r3 = androidx.viewpager.widget.ViewPager.class
            java.lang.String r3 = r3.getName()
            r4.setClassName(r3)
            androidx.viewpager.widget.ViewPager r3 = r2.HISPj7KHQ7
            androidx.viewpager.widget.PagerAdapter r0 = r3.mAdapter
            if (r0 == 0) goto L_0x001a
            int r0 = r0.getCount()
            r1 = 1
            if (r0 <= r1) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            r4.setScrollable(r1)
            int r0 = r4.getEventType()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 != r1) goto L_0x003b
            androidx.viewpager.widget.PagerAdapter r0 = r3.mAdapter
            if (r0 == 0) goto L_0x003b
            int r0 = r0.getCount()
            r4.setItemCount(r0)
            int r0 = r3.mCurItem
            r4.setFromIndex(r0)
            int r3 = r3.mCurItem
            r4.setToIndex(r3)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.HISPj7KHQ7.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        r7n8df4ovs.OooOoOO(ViewPager.class.getName());
        ViewPager viewPager = this.HISPj7KHQ7;
        PagerAdapter pagerAdapter = viewPager.mAdapter;
        r7n8df4ovs.Ooooo00(pagerAdapter != null && pagerAdapter.getCount() > 1);
        if (viewPager.canScrollHorizontally(1)) {
            r7n8df4ovs.HISPj7KHQ7(4096);
        }
        if (viewPager.canScrollHorizontally(-1)) {
            r7n8df4ovs.HISPj7KHQ7(8192);
        }
    }

    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        ViewPager viewPager = this.HISPj7KHQ7;
        if (i != 4096) {
            if (i != 8192 || !viewPager.canScrollHorizontally(-1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.mCurItem - 1);
            return true;
        } else if (!viewPager.canScrollHorizontally(1)) {
            return false;
        } else {
            viewPager.setCurrentItem(viewPager.mCurItem + 1);
            return true;
        }
    }
}
