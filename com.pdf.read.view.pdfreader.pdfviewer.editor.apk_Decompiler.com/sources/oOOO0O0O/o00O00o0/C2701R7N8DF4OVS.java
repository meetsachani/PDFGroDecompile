package oOOO0O0O.o00o00O0;

import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.HISPj7KHQ7;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00OoO.C2421OoooO0;
import oOOO0O0O.o00OoO.C2427OoooOo0;
import oOOO0O0O.o00o00Oo.C2710OooO0O0;

/* renamed from: oOOO0O0O.o00o00O0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2701R7N8DF4OVS {
    public final /* synthetic */ C2702SJowARcXwM HISPj7KHQ7;
    private C2427OoooOo0 mDataObserver;
    private LifecycleEventObserver mLifecycleObserver;
    private C2710OooO0O0 mPageChangeCallback;
    private long mPrimaryItemId = -1;
    private ViewPager2 mViewPager;

    public C2701R7N8DF4OVS(C2702SJowARcXwM sJowARcXwM) {
        this.HISPj7KHQ7 = sJowARcXwM;
    }

    public static ViewPager2 HISPj7KHQ7(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public final void DxDJysLV5r(boolean z) {
        int currentItem;
        Fragment fragment;
        C2702SJowARcXwM sJowARcXwM = this.HISPj7KHQ7;
        if (!sJowARcXwM.Wja3o2vx62.Ooooo0o() && this.mViewPager.getScrollState() == 0) {
            C0795SJowARcXwM sJowARcXwM2 = sJowARcXwM.eyd3OXAZgV;
            if (sJowARcXwM2.OyIbF7L6XB() != 0 && sJowARcXwM.getItemCount() != 0 && (currentItem = this.mViewPager.getCurrentItem()) < sJowARcXwM.getItemCount()) {
                long j = (long) currentItem;
                if ((j != this.mPrimaryItemId || z) && (fragment = (Fragment) sJowARcXwM2.DxDJysLV5r(j)) != null && fragment.isAdded()) {
                    this.mPrimaryItemId = j;
                    OooOO0O oooOO0O = sJowARcXwM.Wja3o2vx62;
                    oooOO0O.getClass();
                    HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
                    ArrayList arrayList = new ArrayList();
                    Fragment fragment2 = null;
                    for (int i = 0; i < sJowARcXwM2.OyIbF7L6XB(); i++) {
                        long R7N8DF4OVS = sJowARcXwM2.R7N8DF4OVS(i);
                        Fragment fragment3 = (Fragment) sJowARcXwM2.OooO00o(i);
                        if (fragment3.isAdded()) {
                            if (R7N8DF4OVS != this.mPrimaryItemId) {
                                hISPj7KHQ7.DxDJysLV5r(fragment3, Lifecycle.State.STARTED);
                                arrayList.add(sJowARcXwM.DxDJysLV5r.HISPj7KHQ7());
                            } else {
                                fragment2 = fragment3;
                            }
                            fragment3.setMenuVisibility(R7N8DF4OVS == this.mPrimaryItemId);
                        }
                    }
                    if (fragment2 != null) {
                        hISPj7KHQ7.DxDJysLV5r(fragment2, Lifecycle.State.RESUMED);
                        arrayList.add(sJowARcXwM.DxDJysLV5r.HISPj7KHQ7());
                    }
                    if (!hISPj7KHQ7.HISPj7KHQ7.isEmpty()) {
                        hISPj7KHQ7.cWbN6pumKk();
                        Collections.reverse(arrayList);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            sJowARcXwM.DxDJysLV5r.getClass();
                            C2705eyd3OXAZgV.Wja3o2vx62((List) it2.next());
                        }
                    }
                }
            }
        }
    }

    public final void Wja3o2vx62(RecyclerView recyclerView) {
        ViewPager2 HISPj7KHQ72 = HISPj7KHQ7(recyclerView);
        this.mViewPager = HISPj7KHQ72;
        C2697DxDJysLV5r dxDJysLV5r = new C2697DxDJysLV5r(this, 0);
        this.mPageChangeCallback = dxDJysLV5r;
        HISPj7KHQ72.eyd3OXAZgV(dxDJysLV5r);
        C2421OoooO0 ooooO0 = new C2421OoooO0(this, 1);
        this.mDataObserver = ooooO0;
        C2702SJowARcXwM sJowARcXwM = this.HISPj7KHQ7;
        sJowARcXwM.registerAdapterDataObserver(ooooO0);
        C2696BsUTWEAMAI bsUTWEAMAI = new C2696BsUTWEAMAI(this);
        this.mLifecycleObserver = bsUTWEAMAI;
        sJowARcXwM.HISPj7KHQ7.addObserver(bsUTWEAMAI);
    }

    public final void eyd3OXAZgV(RecyclerView recyclerView) {
        HISPj7KHQ7(recyclerView).cWbN6pumKk(this.mPageChangeCallback);
        C2427OoooOo0 ooooOo0 = this.mDataObserver;
        C2702SJowARcXwM sJowARcXwM = this.HISPj7KHQ7;
        sJowARcXwM.unregisterAdapterDataObserver(ooooOo0);
        sJowARcXwM.HISPj7KHQ7.removeObserver(this.mLifecycleObserver);
        this.mViewPager = null;
    }
}
