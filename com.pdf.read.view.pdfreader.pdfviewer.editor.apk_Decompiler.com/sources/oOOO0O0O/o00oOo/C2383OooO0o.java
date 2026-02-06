package oOOO0O0O.o00OoO;

import android.util.Log;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.ConcatAdapter$Config$StableIdMode;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter$StateRestorationPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OoO.OooO0o  reason: case insensitive filesystem */
public final class C2383OooO0o {
    private List<WeakReference<RecyclerView>> mAttachedRecyclerViews = new ArrayList();
    private final IdentityHashMap<C0372OooOO0o, C2423OoooO0O> mBinderLookup = new IdentityHashMap<>();
    private final C2382OooO0Oo mConcatAdapter;
    private C2384OooO0o0 mReusableHolder = new Object();
    private final ConcatAdapter$Config$StableIdMode mStableIdMode;
    private final oo0o0Oo mStableIdStorage;
    private final o0000Ooo mViewTypeStorage;
    private List<C2423OoooO0O> mWrappers = new ArrayList();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o00OoO.OooO0o0] */
    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o00OoO.o0000Ooo, oOOO0O0O.o00OoO.o00000Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v5, types: [oOOO0O0O.o00OoO.o0ooOoO, oOOO0O0O.o00OoO.oo0o0Oo, java.lang.Object] */
    public C2383OooO0o(C2382OooO0Oo oooO0Oo, C2381OooO0OO oooO0OO) {
        this.mConcatAdapter = oooO0Oo;
        oooO0OO.getClass();
        ? obj = new Object();
        obj.o0000OO = new SparseArray();
        obj.o0000OO0 = 0;
        this.mViewTypeStorage = obj;
        ConcatAdapter$Config$StableIdMode concatAdapter$Config$StableIdMode = oooO0OO.HISPj7KHQ7;
        this.mStableIdMode = concatAdapter$Config$StableIdMode;
        if (concatAdapter$Config$StableIdMode == ConcatAdapter$Config$StableIdMode.NO_STABLE_IDS) {
            this.mStableIdStorage = new o0OOO0o();
        } else if (concatAdapter$Config$StableIdMode == ConcatAdapter$Config$StableIdMode.ISOLATED_STABLE_IDS) {
            ? obj2 = new Object();
            obj2.HISPj7KHQ7 = 0;
            this.mStableIdStorage = obj2;
        } else if (concatAdapter$Config$StableIdMode == ConcatAdapter$Config$StableIdMode.SHARED_STABLE_IDS) {
            this.mStableIdStorage = new o0Oo0oo();
        } else {
            throw new IllegalArgumentException("unknown stable id mode");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.o00OoO.OooO0o0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: oOOO0O0O.o00OoO.OooO0o0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: oOOO0O0O.o00OoO.OooO0o0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00OoO.C2384OooO0o0 BsUTWEAMAI(int r6) {
        /*
            r5 = this;
            oOOO0O0O.o00OoO.OooO0o0 r0 = r5.mReusableHolder
            boolean r1 = r0.eyd3OXAZgV
            if (r1 == 0) goto L_0x000c
            oOOO0O0O.o00OoO.OooO0o0 r0 = new oOOO0O0O.o00OoO.OooO0o0
            r0.<init>()
            goto L_0x000f
        L_0x000c:
            r1 = 1
            r0.eyd3OXAZgV = r1
        L_0x000f:
            java.util.List<oOOO0O0O.o00OoO.OoooO0O> r1 = r5.mWrappers
            java.util.Iterator r1 = r1.iterator()
            r2 = r6
        L_0x0016:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x002d
            java.lang.Object r3 = r1.next()
            oOOO0O0O.o00OoO.OoooO0O r3 = (oOOO0O0O.o00OoO.C2423OoooO0O) r3
            int r4 = r3.eyd3OXAZgV
            if (r4 <= r2) goto L_0x002b
            r0.HISPj7KHQ7 = r3
            r0.Wja3o2vx62 = r2
            goto L_0x002d
        L_0x002b:
            int r2 = r2 - r4
            goto L_0x0016
        L_0x002d:
            oOOO0O0O.o00OoO.OoooO0O r1 = r0.HISPj7KHQ7
            if (r1 == 0) goto L_0x0032
            return r0
        L_0x0032:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot find wrapper for "
            java.lang.String r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r6, r1)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2383OooO0o.BsUTWEAMAI(int):oOOO0O0O.o00OoO.OooO0o0");
    }

    public final int DxDJysLV5r(C2423OoooO0O ooooO0O) {
        C2423OoooO0O next;
        Iterator<C2423OoooO0O> it2 = this.mWrappers.iterator();
        int i = 0;
        while (it2.hasNext() && (next = it2.next()) != ooooO0O) {
            i += next.eyd3OXAZgV;
        }
        return i;
    }

    public final boolean HISPj7KHQ7(int i, OooO0OO oooO0OO) {
        if (i < 0 || i > this.mWrappers.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.mWrappers.size() + ". Given:" + i);
        }
        if (OooO00o()) {
            eyd3OXAZgV.OooO00o(oooO0OO.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else if (oooO0OO.hasStableIds()) {
            Log.w("ConcatAdapter", "Stable ids in the adapter will be ignored as the ConcatAdapter is configured not to have stable ids");
        }
        int size = this.mWrappers.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.mWrappers.get(i2).HISPj7KHQ7 == oooO0OO) {
                break;
            } else {
                i2++;
            }
        }
        if ((i2 == -1 ? null : this.mWrappers.get(i2)) != null) {
            return false;
        }
        C2423OoooO0O ooooO0O = new C2423OoooO0O(oooO0OO, this, this.mViewTypeStorage, this.mStableIdStorage.HISPj7KHQ7());
        this.mWrappers.add(i, ooooO0O);
        for (WeakReference<RecyclerView> weakReference : this.mAttachedRecyclerViews) {
            RecyclerView recyclerView = (RecyclerView) weakReference.get();
            if (recyclerView != null) {
                oooO0OO.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (ooooO0O.eyd3OXAZgV > 0) {
            this.mConcatAdapter.notifyItemRangeInserted(DxDJysLV5r(ooooO0O), ooooO0O.eyd3OXAZgV);
        }
        eyd3OXAZgV();
        return true;
    }

    public final void OooO(C2423OoooO0O ooooO0O, int i, int i2) {
        this.mConcatAdapter.notifyItemRangeInserted(i + DxDJysLV5r(ooooO0O), i2);
    }

    public final boolean OooO00o() {
        return this.mStableIdMode != ConcatAdapter$Config$StableIdMode.NO_STABLE_IDS;
    }

    public final void OooO0O0(RecyclerView recyclerView) {
        for (WeakReference<RecyclerView> weakReference : this.mAttachedRecyclerViews) {
            if (weakReference.get() == recyclerView) {
                return;
            }
        }
        this.mAttachedRecyclerViews.add(new WeakReference(recyclerView));
        for (C2423OoooO0O ooooO0O : this.mWrappers) {
            ooooO0O.HISPj7KHQ7.onAttachedToRecyclerView(recyclerView);
        }
    }

    public final void OooO0OO(C0372OooOO0o oooOO0o, int i) {
        C2384OooO0o0 BsUTWEAMAI = BsUTWEAMAI(i);
        this.mBinderLookup.put(oooOO0o, BsUTWEAMAI.HISPj7KHQ7);
        C2423OoooO0O ooooO0O = BsUTWEAMAI.HISPj7KHQ7;
        ooooO0O.HISPj7KHQ7.bindViewHolder(oooOO0o, BsUTWEAMAI.Wja3o2vx62);
        OooOOO0(BsUTWEAMAI);
    }

    public final void OooO0Oo() {
        this.mConcatAdapter.notifyDataSetChanged();
        eyd3OXAZgV();
    }

    public final void OooO0o(RecyclerView recyclerView) {
        int size = this.mAttachedRecyclerViews.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference weakReference = this.mAttachedRecyclerViews.get(size);
            if (weakReference.get() == null) {
                this.mAttachedRecyclerViews.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.mAttachedRecyclerViews.remove(size);
                break;
            }
            size--;
        }
        for (C2423OoooO0O ooooO0O : this.mWrappers) {
            ooooO0O.HISPj7KHQ7.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public final C0372OooOO0o OooO0o0(ViewGroup viewGroup, int i) {
        C2423OoooO0O ooooO0O = (C2423OoooO0O) ((SparseArray) ((C2446o00000Oo) this.mViewTypeStorage).o0000OO).get(i);
        if (ooooO0O != null) {
            return ooooO0O.DxDJysLV5r(viewGroup, i);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Cannot find the wrapper for global view type "));
    }

    public final boolean OooO0oO(C0372OooOO0o oooOO0o) {
        C2423OoooO0O ooooO0O = this.mBinderLookup.get(oooOO0o);
        if (ooooO0O != null) {
            boolean onFailedToRecycleView = ooooO0O.HISPj7KHQ7.onFailedToRecycleView(oooOO0o);
            this.mBinderLookup.remove(oooOO0o);
            return onFailedToRecycleView;
        }
        throw new IllegalStateException("Cannot find wrapper for " + oooOO0o + ", seems like it is not bound by this adapter: " + this);
    }

    public final void OooO0oo(C2423OoooO0O ooooO0O, int i, int i2, Object obj) {
        this.mConcatAdapter.notifyItemRangeChanged(i + DxDJysLV5r(ooooO0O), i2, obj);
    }

    public final void OooOO0(C2423OoooO0O ooooO0O, int i, int i2) {
        int DxDJysLV5r = DxDJysLV5r(ooooO0O);
        this.mConcatAdapter.notifyItemMoved(i + DxDJysLV5r, i2 + DxDJysLV5r);
    }

    public final void OooOO0O(C2423OoooO0O ooooO0O, int i, int i2) {
        this.mConcatAdapter.notifyItemRangeRemoved(i + DxDJysLV5r(ooooO0O), i2);
    }

    public final void OooOO0o(C0372OooOO0o oooOO0o) {
        C2423OoooO0O ooooO0O = this.mBinderLookup.get(oooOO0o);
        if (ooooO0O != null) {
            ooooO0O.HISPj7KHQ7.onViewRecycled(oooOO0o);
            this.mBinderLookup.remove(oooOO0o);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + oooOO0o + ", seems like it is not bound by this adapter: " + this);
    }

    public final boolean OooOOO(OooO0OO oooO0OO) {
        int size = this.mWrappers.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (this.mWrappers.get(i).HISPj7KHQ7 == oooO0OO) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return false;
        }
        C2423OoooO0O ooooO0O = this.mWrappers.get(i);
        int DxDJysLV5r = DxDJysLV5r(ooooO0O);
        this.mWrappers.remove(i);
        this.mConcatAdapter.notifyItemRangeRemoved(DxDJysLV5r, ooooO0O.eyd3OXAZgV);
        for (WeakReference<RecyclerView> weakReference : this.mAttachedRecyclerViews) {
            RecyclerView recyclerView = (RecyclerView) weakReference.get();
            if (recyclerView != null) {
                oooO0OO.onDetachedFromRecyclerView(recyclerView);
            }
        }
        ooooO0O.HISPj7KHQ7();
        eyd3OXAZgV();
        return true;
    }

    public final void OooOOO0(C2384OooO0o0 oooO0o0) {
        oooO0o0.eyd3OXAZgV = false;
        oooO0o0.HISPj7KHQ7 = null;
        oooO0o0.Wja3o2vx62 = -1;
        this.mReusableHolder = oooO0o0;
    }

    public final C2423OoooO0O OyIbF7L6XB(C0372OooOO0o oooOO0o) {
        C2423OoooO0O ooooO0O = this.mBinderLookup.get(oooOO0o);
        if (ooooO0O != null) {
            return ooooO0O;
        }
        throw new IllegalStateException("Cannot find wrapper for " + oooOO0o + ", seems like it is not bound by this adapter: " + this);
    }

    public final List R7N8DF4OVS() {
        if (this.mWrappers.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.mWrappers.size());
        for (C2423OoooO0O ooooO0O : this.mWrappers) {
            arrayList.add(ooooO0O.HISPj7KHQ7);
        }
        return arrayList;
    }

    public final int SJowARcXwM() {
        int i = 0;
        for (C2423OoooO0O ooooO0O : this.mWrappers) {
            i += ooooO0O.eyd3OXAZgV;
        }
        return i;
    }

    public final boolean Wja3o2vx62(OooO0OO oooO0OO) {
        return HISPj7KHQ7(this.mWrappers.size(), oooO0OO);
    }

    public final int cWbN6pumKk(OooO0OO oooO0OO, C0372OooOO0o oooOO0o, int i) {
        C2423OoooO0O ooooO0O = this.mBinderLookup.get(oooOO0o);
        if (ooooO0O == null) {
            return -1;
        }
        int DxDJysLV5r = i - DxDJysLV5r(ooooO0O);
        OooO0OO oooO0OO2 = ooooO0O.HISPj7KHQ7;
        int itemCount = oooO0OO2.getItemCount();
        if (DxDJysLV5r >= 0 && DxDJysLV5r < itemCount) {
            return oooO0OO2.findRelativeAdapterPositionIn(oooO0OO, oooOO0o, DxDJysLV5r);
        }
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(DxDJysLV5r, itemCount, "Detected inconsistent adapter updates. The local position of the view holder maps to ", " which is out of bounds for the adapter with size ", ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
        BsUTWEAMAI.append(oooOO0o);
        BsUTWEAMAI.append("adapter:");
        BsUTWEAMAI.append(oooO0OO);
        throw new IllegalStateException(BsUTWEAMAI.toString());
    }

    public final void eyd3OXAZgV() {
        RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy;
        Iterator<C2423OoooO0O> it2 = this.mWrappers.iterator();
        while (true) {
            if (!it2.hasNext()) {
                recyclerView$Adapter$StateRestorationPolicy = RecyclerView$Adapter$StateRestorationPolicy.ALLOW;
                break;
            }
            C2423OoooO0O next = it2.next();
            RecyclerView$Adapter$StateRestorationPolicy stateRestorationPolicy = next.HISPj7KHQ7.getStateRestorationPolicy();
            recyclerView$Adapter$StateRestorationPolicy = RecyclerView$Adapter$StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicy == recyclerView$Adapter$StateRestorationPolicy || (stateRestorationPolicy == RecyclerView$Adapter$StateRestorationPolicy.PREVENT_WHEN_EMPTY && next.eyd3OXAZgV == 0)) {
                break;
            }
        }
        if (recyclerView$Adapter$StateRestorationPolicy != this.mConcatAdapter.getStateRestorationPolicy()) {
            this.mConcatAdapter.eyd3OXAZgV(recyclerView$Adapter$StateRestorationPolicy);
        }
    }
}
