package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o00o.C1594HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2449o00oO0o;
import oOOO0O0O.o00OoO.C2453ooOO;
import oOOO0O0O.o00OoO.o00O0O;
import oOOO0O0O.o00OoO.o00oO0O;
import oOOO0O0O.o00OoO.oo000o;

public final class OooO0o {
    public o00O0O BsUTWEAMAI;
    public int DxDJysLV5r;
    public final ArrayList HISPj7KHQ7;
    public final /* synthetic */ RecyclerView R7N8DF4OVS;
    public ArrayList Wja3o2vx62 = null;
    public final ArrayList eyd3OXAZgV = new ArrayList();
    private int mRequestedCacheMax;
    private final List<C0372OooOO0o> mUnmodifiableAttachedScrap;
    private oo000o mViewCacheExtension;

    public OooO0o(RecyclerView recyclerView) {
        this.R7N8DF4OVS = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.HISPj7KHQ7 = arrayList;
        this.mUnmodifiableAttachedScrap = Collections.unmodifiableList(arrayList);
        this.mRequestedCacheMax = 2;
        this.DxDJysLV5r = 2;
    }

    public static void BsUTWEAMAI(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                BsUTWEAMAI((ViewGroup) childAt, true);
            }
        }
        if (z) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
                return;
            }
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }
    }

    public final List DxDJysLV5r() {
        return this.mUnmodifiableAttachedScrap;
    }

    public final void HISPj7KHQ7(C0372OooOO0o oooOO0o, boolean z) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(oooOO0o);
        View view = oooOO0o.itemView;
        RecyclerView recyclerView = this.R7N8DF4OVS;
        o00oO0O o00oo0o = recyclerView.mAccessibilityDelegate;
        if (o00oo0o != null) {
            C2449o00oO0o HISPj7KHQ72 = o00oo0o.HISPj7KHQ7();
            C1550OoooOo0.OooO0o0(view, HISPj7KHQ72 instanceof C2449o00oO0o ? HISPj7KHQ72.HISPj7KHQ7(view) : null);
        }
        if (z) {
            if (recyclerView.mRecyclerListeners.size() <= 0) {
                OooO0OO oooO0OO = recyclerView.mAdapter;
                if (oooO0OO != null) {
                    oooO0OO.onViewRecycled(oooOO0o);
                }
                if (recyclerView.mState != null) {
                    recyclerView.mViewInfoStore.DxDJysLV5r(oooOO0o);
                }
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "dispatchViewRecycled: " + oooOO0o);
                }
            } else {
                C2371HISPj7KHQ7.OooOo00(recyclerView.mRecyclerListeners.get(0));
                throw null;
            }
        }
        oooOO0o.mBindingAdapter = null;
        oooOO0o.mOwnerRecyclerView = null;
        o00O0O eyd3OXAZgV2 = eyd3OXAZgV();
        eyd3OXAZgV2.getClass();
        int itemViewType = oooOO0o.getItemViewType();
        ArrayList arrayList = eyd3OXAZgV2.HISPj7KHQ7(itemViewType).HISPj7KHQ7;
        if (((C2453ooOO) eyd3OXAZgV2.HISPj7KHQ7.get(itemViewType)).Wja3o2vx62 <= arrayList.size()) {
            C1594HISPj7KHQ7.HISPj7KHQ7(oooOO0o.itemView);
        } else if (!RecyclerView.sDebugAssertionsEnabled || !arrayList.contains(oooOO0o)) {
            oooOO0o.resetInternal();
            arrayList.add(oooOO0o);
        } else {
            throw new IllegalArgumentException("this scrap item already exists");
        }
    }

    public final void OooO00o(View view) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean isTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.R7N8DF4OVS;
        if (isTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        OooO0O0(childViewHolderInt);
        if (recyclerView.mItemAnimator != null && !childViewHolderInt.isRecyclable()) {
            recyclerView.mItemAnimator.cWbN6pumKk(childViewHolderInt);
        }
    }

    public final void OooO0O0(C0372OooOO0o oooOO0o) {
        boolean z;
        boolean isScrap = oooOO0o.isScrap();
        boolean z2 = false;
        boolean z3 = true;
        RecyclerView recyclerView = this.R7N8DF4OVS;
        if (isScrap || oooOO0o.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(oooOO0o.isScrap());
            sb.append(" isAttached:");
            if (oooOO0o.itemView.getParent() != null) {
                z2 = true;
            }
            sb.append(z2);
            sb.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb.toString());
        } else if (oooOO0o.isTmpDetached()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(oooOO0o);
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, sb2));
        } else if (!oooOO0o.shouldIgnore()) {
            boolean doesTransientStatePreventRecycling = oooOO0o.doesTransientStatePreventRecycling();
            OooO0OO oooO0OO = recyclerView.mAdapter;
            boolean z4 = oooO0OO != null && doesTransientStatePreventRecycling && oooO0OO.onFailedToRecycleView(oooOO0o);
            boolean z5 = RecyclerView.sDebugAssertionsEnabled;
            ArrayList arrayList = this.eyd3OXAZgV;
            if (!z5 || !arrayList.contains(oooOO0o)) {
                if (z4 || oooOO0o.isRecyclable()) {
                    if (this.DxDJysLV5r <= 0 || oooOO0o.hasAnyOfTheFlags(IronSourceError.ERROR_CAPPED_PER_SESSION)) {
                        z = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.DxDJysLV5r && size > 0) {
                            OyIbF7L6XB(0);
                            size--;
                        }
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                            BsUTWEAMAI bsUTWEAMAI = recyclerView.mPrefetchRegistry;
                            int i = oooOO0o.mPosition;
                            if (bsUTWEAMAI.eyd3OXAZgV != null) {
                                int i2 = bsUTWEAMAI.DxDJysLV5r * 2;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= i2) {
                                        break;
                                    } else if (bsUTWEAMAI.eyd3OXAZgV[i3] == i) {
                                        break;
                                    } else {
                                        i3 += 2;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1:
                            while (i4 >= 0) {
                                int i5 = ((C0372OooOO0o) arrayList.get(i4)).mPosition;
                                BsUTWEAMAI bsUTWEAMAI2 = recyclerView.mPrefetchRegistry;
                                if (bsUTWEAMAI2.eyd3OXAZgV == null) {
                                    break;
                                }
                                int i6 = bsUTWEAMAI2.DxDJysLV5r * 2;
                                int i7 = 0;
                                while (i7 < i6) {
                                    if (bsUTWEAMAI2.eyd3OXAZgV[i7] == i5) {
                                        i4--;
                                    } else {
                                        i7 += 2;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, oooOO0o);
                        z = true;
                    }
                    if (!z) {
                        HISPj7KHQ7(oooOO0o, true);
                    } else {
                        z3 = false;
                    }
                    z2 = z;
                } else {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.exceptionLabel());
                    }
                    z3 = false;
                }
                recyclerView.mViewInfoStore.DxDJysLV5r(oooOO0o);
                if (!z2 && !z3 && doesTransientStatePreventRecycling) {
                    C1594HISPj7KHQ7.HISPj7KHQ7(oooOO0o.itemView);
                    oooOO0o.mBindingAdapter = null;
                    oooOO0o.mOwnerRecyclerView = null;
                    return;
                }
                return;
            }
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(oooOO0o);
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, sb3));
        } else {
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
    }

    public final void OooO0OO(View view) {
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean hasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.R7N8DF4OVS;
        if (!hasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.Wja3o2vx62 == null) {
                this.Wja3o2vx62 = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.Wja3o2vx62.add(childViewHolderInt);
        } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || recyclerView.mAdapter.hasStableIds()) {
            childViewHolderInt.setScrapContainer(this, false);
            this.HISPj7KHQ7.add(childViewHolderInt);
        } else {
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
    }

    public final void OooO0Oo(int i) {
        this.mRequestedCacheMax = i;
        OooO0oO();
    }

    public final void OooO0o(C0372OooOO0o oooOO0o) {
        if (oooOO0o.mInChangeScrap) {
            this.Wja3o2vx62.remove(oooOO0o);
        } else {
            this.HISPj7KHQ7.remove(oooOO0o);
        }
        oooOO0o.mScrapContainer = null;
        oooOO0o.mInChangeScrap = false;
        oooOO0o.clearReturnedFromScrapFlag();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: androidx.recyclerview.widget.OooOO0o} */
    /* JADX WARNING: type inference failed for: r2v38, types: [java.lang.Object, oOOO0O0O.o00OoO.Ooooo0o] */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x02fb, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0495, code lost:
        if ((r11 + r7) >= r29) goto L_0x044a;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0519  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x0525  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.recyclerview.widget.C0372OooOO0o OooO0o0(int r28, long r29) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = -1
            r3 = 1
            androidx.recyclerview.widget.RecyclerView r4 = r0.R7N8DF4OVS
            if (r1 < 0) goto L_0x0544
            oOOO0O0O.o00OoO.o00o0O r5 = r4.mState
            int r5 = r5.Wja3o2vx62()
            if (r1 >= r5) goto L_0x0544
            oOOO0O0O.o00OoO.o00o0O r5 = r4.mState
            boolean r5 = r5.cWbN6pumKk
            r6 = 0
            r8 = 32
            if (r5 == 0) goto L_0x0088
            java.util.ArrayList r5 = r0.Wja3o2vx62
            if (r5 == 0) goto L_0x0081
            int r5 = r5.size()
            if (r5 != 0) goto L_0x0026
            goto L_0x0081
        L_0x0026:
            r9 = r6
        L_0x0027:
            if (r9 >= r5) goto L_0x0043
            java.util.ArrayList r10 = r0.Wja3o2vx62
            java.lang.Object r10 = r10.get(r9)
            androidx.recyclerview.widget.OooOO0o r10 = (androidx.recyclerview.widget.C0372OooOO0o) r10
            boolean r11 = r10.wasReturnedFromScrap()
            if (r11 != 0) goto L_0x0041
            int r11 = r10.getLayoutPosition()
            if (r11 != r1) goto L_0x0041
            r10.addFlags(r8)
            goto L_0x0082
        L_0x0041:
            int r9 = r9 + r3
            goto L_0x0027
        L_0x0043:
            androidx.recyclerview.widget.OooO0OO r9 = r4.mAdapter
            boolean r9 = r9.hasStableIds()
            if (r9 == 0) goto L_0x0081
            androidx.recyclerview.widget.HISPj7KHQ7 r9 = r4.mAdapterHelper
            int r9 = r9.R7N8DF4OVS(r1, r6)
            if (r9 <= 0) goto L_0x0081
            androidx.recyclerview.widget.OooO0OO r10 = r4.mAdapter
            int r10 = r10.getItemCount()
            if (r9 >= r10) goto L_0x0081
            androidx.recyclerview.widget.OooO0OO r10 = r4.mAdapter
            long r9 = r10.getItemId(r9)
            r11 = r6
        L_0x0062:
            if (r11 >= r5) goto L_0x0081
            java.util.ArrayList r12 = r0.Wja3o2vx62
            java.lang.Object r12 = r12.get(r11)
            androidx.recyclerview.widget.OooOO0o r12 = (androidx.recyclerview.widget.C0372OooOO0o) r12
            boolean r13 = r12.wasReturnedFromScrap()
            if (r13 != 0) goto L_0x007f
            long r13 = r12.getItemId()
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 != 0) goto L_0x007f
            r12.addFlags(r8)
            r10 = r12
            goto L_0x0082
        L_0x007f:
            int r11 = r11 + r3
            goto L_0x0062
        L_0x0081:
            r10 = 0
        L_0x0082:
            if (r10 == 0) goto L_0x0086
            r5 = r3
            goto L_0x008a
        L_0x0086:
            r5 = r6
            goto L_0x008a
        L_0x0088:
            r5 = r6
            r10 = 0
        L_0x008a:
            java.util.ArrayList r9 = r0.eyd3OXAZgV
            java.util.ArrayList r11 = r0.HISPj7KHQ7
            java.lang.String r12 = "RecyclerView"
            if (r10 != 0) goto L_0x024d
            int r10 = r11.size()
            r13 = r6
        L_0x0097:
            if (r13 >= r10) goto L_0x00c5
            java.lang.Object r14 = r11.get(r13)
            androidx.recyclerview.widget.OooOO0o r14 = (androidx.recyclerview.widget.C0372OooOO0o) r14
            boolean r15 = r14.wasReturnedFromScrap()
            if (r15 != 0) goto L_0x00c3
            int r15 = r14.getLayoutPosition()
            if (r15 != r1) goto L_0x00c3
            boolean r15 = r14.isInvalid()
            if (r15 != 0) goto L_0x00c3
            oOOO0O0O.o00OoO.o00o0O r15 = r4.mState
            boolean r15 = r15.cWbN6pumKk
            if (r15 != 0) goto L_0x00bd
            boolean r15 = r14.isRemoved()
            if (r15 != 0) goto L_0x00c3
        L_0x00bd:
            r14.addFlags(r8)
            r10 = r14
            goto L_0x01b0
        L_0x00c3:
            int r13 = r13 + r3
            goto L_0x0097
        L_0x00c5:
            androidx.recyclerview.widget.Wja3o2vx62 r10 = r4.mChildHelper
            java.util.ArrayList r13 = r10.eyd3OXAZgV
            int r14 = r13.size()
            r15 = r6
        L_0x00ce:
            if (r15 >= r14) goto L_0x00f8
            java.lang.Object r16 = r13.get(r15)
            android.view.View r16 = (android.view.View) r16
            oOOO0O0O.o00OoO.o000oOoO r7 = r10.HISPj7KHQ7
            r7.getClass()
            androidx.recyclerview.widget.OooOO0o r7 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r16)
            int r8 = r7.getLayoutPosition()
            if (r8 != r1) goto L_0x00f4
            boolean r8 = r7.isInvalid()
            if (r8 != 0) goto L_0x00f4
            boolean r7 = r7.isRemoved()
            if (r7 != 0) goto L_0x00f4
            r7 = r16
            goto L_0x00f9
        L_0x00f4:
            int r15 = r15 + r3
            r8 = 32
            goto L_0x00ce
        L_0x00f8:
            r7 = 0
        L_0x00f9:
            if (r7 == 0) goto L_0x016d
            androidx.recyclerview.widget.OooOO0o r8 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r7)
            androidx.recyclerview.widget.Wja3o2vx62 r10 = r4.mChildHelper
            oOOO0O0O.o00OoO.o000oOoO r13 = r10.HISPj7KHQ7
            androidx.recyclerview.widget.RecyclerView r13 = r13.HISPj7KHQ7
            int r13 = r13.indexOfChild(r7)
            if (r13 < 0) goto L_0x0159
            oOOO0O0O.o00OoO.OooO0O0 r14 = r10.Wja3o2vx62
            boolean r15 = r14.DxDJysLV5r(r13)
            if (r15 == 0) goto L_0x0145
            r14.HISPj7KHQ7(r13)
            r10.OooO0o(r7)
            androidx.recyclerview.widget.Wja3o2vx62 r10 = r4.mChildHelper
            int r10 = r10.OooO00o(r7)
            if (r10 == r2) goto L_0x0131
            androidx.recyclerview.widget.Wja3o2vx62 r13 = r4.mChildHelper
            r13.eyd3OXAZgV(r10)
            r0.OooO0OO(r7)
            r7 = 8224(0x2020, float:1.1524E-41)
            r8.addFlags(r7)
            r10 = r8
            goto L_0x01b0
        L_0x0131:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "layout index should not be -1 after unhiding a view:"
            r2.<init>(r3)
            r2.append(r8)
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.R7N8DF4OVS(r4, r2)
            r1.<init>(r2)
            throw r1
        L_0x0145:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "trying to unhide a view that was not hidden"
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0159:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "view is not a child, cannot hide "
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x016d:
            int r7 = r9.size()
            r8 = r6
        L_0x0172:
            if (r8 >= r7) goto L_0x01af
            java.lang.Object r10 = r9.get(r8)
            androidx.recyclerview.widget.OooOO0o r10 = (androidx.recyclerview.widget.C0372OooOO0o) r10
            boolean r13 = r10.isInvalid()
            if (r13 != 0) goto L_0x01ad
            int r13 = r10.getLayoutPosition()
            if (r13 != r1) goto L_0x01ad
            boolean r13 = r10.isAttachedToTransitionOverlay()
            if (r13 != 0) goto L_0x01ad
            r9.remove(r8)
            boolean r7 = androidx.recyclerview.widget.RecyclerView.sVerboseLoggingEnabled
            if (r7 == 0) goto L_0x01b0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "getScrapOrHiddenOrCachedHolderForPosition("
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r8 = ") found match in cache: "
            r7.append(r8)
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            android.util.Log.d(r12, r7)
            goto L_0x01b0
        L_0x01ad:
            int r8 = r8 + r3
            goto L_0x0172
        L_0x01af:
            r10 = 0
        L_0x01b0:
            if (r10 == 0) goto L_0x024d
            boolean r7 = r10.isRemoved()
            if (r7 == 0) goto L_0x01d9
            boolean r7 = androidx.recyclerview.widget.RecyclerView.sDebugAssertionsEnabled
            if (r7 == 0) goto L_0x01d4
            oOOO0O0O.o00OoO.o00o0O r7 = r4.mState
            boolean r7 = r7.cWbN6pumKk
            if (r7 == 0) goto L_0x01c3
            goto L_0x01d4
        L_0x01c3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "should not receive a removed view unless it is pre layout"
            r2.<init>(r3)
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.R7N8DF4OVS(r4, r2)
            r1.<init>(r2)
            throw r1
        L_0x01d4:
            oOOO0O0O.o00OoO.o00o0O r7 = r4.mState
            boolean r7 = r7.cWbN6pumKk
            goto L_0x0214
        L_0x01d9:
            int r7 = r10.mPosition
            if (r7 < 0) goto L_0x0239
            androidx.recyclerview.widget.OooO0OO r8 = r4.mAdapter
            int r8 = r8.getItemCount()
            if (r7 >= r8) goto L_0x0239
            oOOO0O0O.o00OoO.o00o0O r7 = r4.mState
            boolean r7 = r7.cWbN6pumKk
            if (r7 != 0) goto L_0x01fb
            androidx.recyclerview.widget.OooO0OO r7 = r4.mAdapter
            int r8 = r10.mPosition
            int r7 = r7.getItemViewType(r8)
            int r8 = r10.getItemViewType()
            if (r7 == r8) goto L_0x01fb
        L_0x01f9:
            r7 = r6
            goto L_0x0214
        L_0x01fb:
            androidx.recyclerview.widget.OooO0OO r7 = r4.mAdapter
            boolean r7 = r7.hasStableIds()
            if (r7 == 0) goto L_0x0213
            long r7 = r10.getItemId()
            androidx.recyclerview.widget.OooO0OO r13 = r4.mAdapter
            int r14 = r10.mPosition
            long r13 = r13.getItemId(r14)
            int r7 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r7 != 0) goto L_0x01f9
        L_0x0213:
            r7 = r3
        L_0x0214:
            if (r7 != 0) goto L_0x0237
            r7 = 4
            r10.addFlags(r7)
            boolean r7 = r10.isScrap()
            if (r7 == 0) goto L_0x0229
            android.view.View r7 = r10.itemView
            r4.removeDetachedView(r7, r6)
            r10.unScrap()
            goto L_0x0232
        L_0x0229:
            boolean r7 = r10.wasReturnedFromScrap()
            if (r7 == 0) goto L_0x0232
            r10.clearReturnedFromScrapFlag()
        L_0x0232:
            r0.OooO0O0(r10)
            r10 = 0
            goto L_0x024d
        L_0x0237:
            r5 = r3
            goto L_0x024d
        L_0x0239:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Inconsistency detected. Invalid view holder adapter position"
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.R7N8DF4OVS(r4, r2)
            r1.<init>(r2)
            throw r1
        L_0x024d:
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r10 != 0) goto L_0x03f9
            androidx.recyclerview.widget.HISPj7KHQ7 r7 = r4.mAdapterHelper
            int r7 = r7.R7N8DF4OVS(r1, r6)
            if (r7 < 0) goto L_0x03d5
            androidx.recyclerview.widget.OooO0OO r8 = r4.mAdapter
            int r8 = r8.getItemCount()
            if (r7 >= r8) goto L_0x03d5
            androidx.recyclerview.widget.OooO0OO r8 = r4.mAdapter
            int r8 = r8.getItemViewType(r7)
            androidx.recyclerview.widget.OooO0OO r13 = r4.mAdapter
            boolean r13 = r13.hasStableIds()
            if (r13 == 0) goto L_0x0307
            androidx.recyclerview.widget.OooO0OO r10 = r4.mAdapter
            long r13 = r10.getItemId(r7)
            int r10 = r11.size()
            int r10 = r10 - r3
        L_0x027d:
            if (r10 < 0) goto L_0x02d1
            java.lang.Object r23 = r11.get(r10)
            r15 = r23
            androidx.recyclerview.widget.OooOO0o r15 = (androidx.recyclerview.widget.C0372OooOO0o) r15
            long r25 = r15.getItemId()
            int r16 = (r25 > r13 ? 1 : (r25 == r13 ? 0 : -1))
            if (r16 != 0) goto L_0x02ce
            boolean r16 = r15.wasReturnedFromScrap()
            if (r16 != 0) goto L_0x02ce
            int r3 = r15.getItemViewType()
            if (r8 != r3) goto L_0x02b3
            r3 = 32
            r15.addFlags(r3)
            boolean r3 = r15.isRemoved()
            if (r3 == 0) goto L_0x02ff
            oOOO0O0O.o00OoO.o00o0O r3 = r4.mState
            boolean r3 = r3.cWbN6pumKk
            if (r3 != 0) goto L_0x02ff
            r3 = 2
            r9 = 14
            r15.setFlags(r3, r9)
            goto L_0x02ff
        L_0x02b3:
            r3 = 32
            r11.remove(r10)
            android.view.View r3 = r15.itemView
            r4.removeDetachedView(r3, r6)
            android.view.View r3 = r15.itemView
            androidx.recyclerview.widget.OooOO0o r3 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r3)
            r15 = 0
            r3.mScrapContainer = r15
            r3.mInChangeScrap = r6
            r3.clearReturnedFromScrapFlag()
            r0.OooO0O0(r3)
        L_0x02ce:
            int r10 = r10 + r2
            r3 = 1
            goto L_0x027d
        L_0x02d1:
            int r3 = r9.size()
            r10 = 1
            int r3 = r3 - r10
        L_0x02d7:
            if (r3 < 0) goto L_0x02fb
            java.lang.Object r10 = r9.get(r3)
            androidx.recyclerview.widget.OooOO0o r10 = (androidx.recyclerview.widget.C0372OooOO0o) r10
            long r25 = r10.getItemId()
            int r11 = (r25 > r13 ? 1 : (r25 == r13 ? 0 : -1))
            if (r11 != 0) goto L_0x02fd
            boolean r11 = r10.isAttachedToTransitionOverlay()
            if (r11 != 0) goto L_0x02fd
            int r11 = r10.getItemViewType()
            if (r8 != r11) goto L_0x02f8
            r9.remove(r3)
            r15 = r10
            goto L_0x02ff
        L_0x02f8:
            r0.OyIbF7L6XB(r3)
        L_0x02fb:
            r15 = 0
            goto L_0x02ff
        L_0x02fd:
            int r3 = r3 + r2
            goto L_0x02d7
        L_0x02ff:
            if (r15 == 0) goto L_0x0306
            r15.mPosition = r7
            r10 = r15
            r5 = 1
            goto L_0x0307
        L_0x0306:
            r10 = r15
        L_0x0307:
            if (r10 != 0) goto L_0x036c
            boolean r3 = androidx.recyclerview.widget.RecyclerView.sVerboseLoggingEnabled
            if (r3 == 0) goto L_0x0323
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "tryGetViewHolderForPositionByDeadline("
            r3.<init>(r7)
            r3.append(r1)
            java.lang.String r7 = ") fetching from shared pool"
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r12, r3)
        L_0x0323:
            oOOO0O0O.o00OoO.o00O0O r3 = r27.eyd3OXAZgV()
            android.util.SparseArray r3 = r3.HISPj7KHQ7
            java.lang.Object r3 = r3.get(r8)
            oOOO0O0O.o00OoO.ooOO r3 = (oOOO0O0O.o00OoO.C2453ooOO) r3
            if (r3 == 0) goto L_0x0356
            java.util.ArrayList r3 = r3.HISPj7KHQ7
            boolean r7 = r3.isEmpty()
            if (r7 != 0) goto L_0x0356
            int r7 = r3.size()
            r9 = 1
            int r7 = r7 - r9
        L_0x033f:
            if (r7 < 0) goto L_0x0356
            java.lang.Object r9 = r3.get(r7)
            androidx.recyclerview.widget.OooOO0o r9 = (androidx.recyclerview.widget.C0372OooOO0o) r9
            boolean r9 = r9.isAttachedToTransitionOverlay()
            if (r9 != 0) goto L_0x0354
            java.lang.Object r2 = r3.remove(r7)
            androidx.recyclerview.widget.OooOO0o r2 = (androidx.recyclerview.widget.C0372OooOO0o) r2
            goto L_0x0357
        L_0x0354:
            int r7 = r7 + r2
            goto L_0x033f
        L_0x0356:
            r2 = 0
        L_0x0357:
            if (r2 == 0) goto L_0x036b
            r2.resetInternal()
            boolean r3 = androidx.recyclerview.widget.RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST
            if (r3 == 0) goto L_0x036b
            android.view.View r3 = r2.itemView
            boolean r7 = r3 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x036b
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            BsUTWEAMAI(r3, r6)
        L_0x036b:
            r10 = r2
        L_0x036c:
            if (r10 != 0) goto L_0x03f9
            long r2 = r4.getNanoTime()
            int r7 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r7 == 0) goto L_0x0391
            oOOO0O0O.o00OoO.o00O0O r7 = r0.BsUTWEAMAI
            oOOO0O0O.o00OoO.ooOO r7 = r7.HISPj7KHQ7(r8)
            long r9 = r7.eyd3OXAZgV
            r13 = 0
            int r7 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r7 == 0) goto L_0x038c
            long r9 = r9 + r2
            int r7 = (r9 > r29 ? 1 : (r9 == r29 ? 0 : -1))
            if (r7 >= 0) goto L_0x038a
            goto L_0x038c
        L_0x038a:
            r10 = r6
            goto L_0x038d
        L_0x038c:
            r10 = 1
        L_0x038d:
            if (r10 != 0) goto L_0x0391
            r7 = 0
            return r7
        L_0x0391:
            androidx.recyclerview.widget.OooO0OO r7 = r4.mAdapter
            androidx.recyclerview.widget.OooOO0o r10 = r7.createViewHolder(r4, r8)
            boolean r7 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK
            if (r7 == 0) goto L_0x03aa
            android.view.View r7 = r10.itemView
            androidx.recyclerview.widget.RecyclerView r7 = androidx.recyclerview.widget.RecyclerView.findNestedRecyclerView(r7)
            if (r7 == 0) goto L_0x03aa
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r7)
            r10.mNestedRecyclerView = r9
        L_0x03aa:
            long r13 = r4.getNanoTime()
            oOOO0O0O.o00OoO.o00O0O r7 = r0.BsUTWEAMAI
            long r13 = r13 - r2
            oOOO0O0O.o00OoO.ooOO r2 = r7.HISPj7KHQ7(r8)
            long r7 = r2.eyd3OXAZgV
            r23 = 0
            int r3 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r3 != 0) goto L_0x03be
            goto L_0x03c9
        L_0x03be:
            r21 = 4
            long r7 = r7 / r21
            r19 = 3
            long r7 = r7 * r19
            long r13 = r13 / r21
            long r13 = r13 + r7
        L_0x03c9:
            r2.eyd3OXAZgV = r13
            boolean r2 = androidx.recyclerview.widget.RecyclerView.sVerboseLoggingEnabled
            if (r2 == 0) goto L_0x03f9
            java.lang.String r2 = "tryGetViewHolderForPositionByDeadline created new ViewHolder"
            android.util.Log.d(r12, r2)
            goto L_0x03f9
        L_0x03d5:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r3 = "Inconsistency detected. Invalid item position "
            java.lang.String r5 = "(offset:"
            java.lang.String r6 = ").state:"
            java.lang.StringBuilder r1 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r1, r7, r3, r5, r6)
            oOOO0O0O.o00OoO.o00o0O r3 = r4.mState
            int r3 = r3.Wja3o2vx62()
            r1.append(r3)
            java.lang.String r3 = r4.exceptionLabel()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x03f9:
            if (r5 == 0) goto L_0x0428
            oOOO0O0O.o00OoO.o00o0O r2 = r4.mState
            boolean r2 = r2.cWbN6pumKk
            if (r2 != 0) goto L_0x0428
            r2 = 8192(0x2000, float:1.14794E-41)
            boolean r3 = r10.hasAnyOfTheFlags(r2)
            if (r3 == 0) goto L_0x0428
            r10.setFlags(r6, r2)
            oOOO0O0O.o00OoO.o00o0O r2 = r4.mState
            boolean r2 = r2.OooO00o
            if (r2 == 0) goto L_0x0428
            androidx.recyclerview.widget.C0368OooO0Oo.HISPj7KHQ7(r10)
            androidx.recyclerview.widget.OooO0Oo r2 = r4.mItemAnimator
            r10.getUnmodifiedPayloads()
            r2.getClass()
            oOOO0O0O.o00OoO.Ooooo0o r2 = new oOOO0O0O.o00OoO.Ooooo0o
            r2.<init>()
            r2.HISPj7KHQ7(r10)
            r4.recordAnimationInfoIfBouncedHiddenView(r10, r2)
        L_0x0428:
            oOOO0O0O.o00OoO.o00o0O r2 = r4.mState
            boolean r2 = r2.cWbN6pumKk
            if (r2 == 0) goto L_0x0437
            boolean r2 = r10.isBound()
            if (r2 == 0) goto L_0x0437
            r10.mPreLayoutPosition = r1
            goto L_0x044a
        L_0x0437:
            boolean r2 = r10.isBound()
            if (r2 == 0) goto L_0x044e
            boolean r2 = r10.needsUpdate()
            if (r2 != 0) goto L_0x044e
            boolean r2 = r10.isInvalid()
            if (r2 == 0) goto L_0x044a
            goto L_0x044e
        L_0x044a:
            r1 = r6
            r3 = 1
            goto L_0x0511
        L_0x044e:
            boolean r2 = androidx.recyclerview.widget.RecyclerView.sDebugAssertionsEnabled
            if (r2 == 0) goto L_0x046d
            boolean r2 = r10.isRemoved()
            if (r2 != 0) goto L_0x0459
            goto L_0x046d
        L_0x0459:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Removed holder should be bound and it should come here only in pre-layout. Holder: "
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.R7N8DF4OVS(r4, r2)
            r1.<init>(r2)
            throw r1
        L_0x046d:
            androidx.recyclerview.widget.HISPj7KHQ7 r2 = r4.mAdapterHelper
            int r2 = r2.R7N8DF4OVS(r1, r6)
            r3 = 0
            r10.mBindingAdapter = r3
            r10.mOwnerRecyclerView = r4
            int r3 = r10.getItemViewType()
            long r7 = r4.getNanoTime()
            int r9 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r9 == 0) goto L_0x0497
            oOOO0O0O.o00OoO.o00O0O r9 = r0.BsUTWEAMAI
            oOOO0O0O.o00OoO.ooOO r3 = r9.HISPj7KHQ7(r3)
            long r11 = r3.DxDJysLV5r
            r13 = 0
            int r3 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r3 == 0) goto L_0x0497
            long r11 = r11 + r7
            int r3 = (r11 > r29 ? 1 : (r11 == r29 ? 0 : -1))
            if (r3 >= 0) goto L_0x044a
        L_0x0497:
            boolean r3 = r10.isTmpDetached()
            if (r3 == 0) goto L_0x04ae
            android.view.View r3 = r10.itemView
            int r9 = r4.getChildCount()
            android.view.View r11 = r10.itemView
            android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
            r4.attachViewToParent(r3, r9, r11)
            r3 = 1
            goto L_0x04af
        L_0x04ae:
            r3 = r6
        L_0x04af:
            androidx.recyclerview.widget.OooO0OO r9 = r4.mAdapter
            r9.bindViewHolder(r10, r2)
            if (r3 == 0) goto L_0x04bb
            android.view.View r2 = r10.itemView
            r4.detachViewFromParent(r2)
        L_0x04bb:
            long r2 = r4.getNanoTime()
            oOOO0O0O.o00OoO.o00O0O r9 = r0.BsUTWEAMAI
            int r11 = r10.getItemViewType()
            long r2 = r2 - r7
            oOOO0O0O.o00OoO.ooOO r7 = r9.HISPj7KHQ7(r11)
            long r8 = r7.DxDJysLV5r
            r11 = 0
            int r11 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r11 != 0) goto L_0x04d3
            goto L_0x04db
        L_0x04d3:
            r11 = 4
            long r8 = r8 / r11
            r13 = 3
            long r8 = r8 * r13
            long r2 = r2 / r11
            long r2 = r2 + r8
        L_0x04db:
            r7.DxDJysLV5r = r2
            boolean r2 = r4.isAccessibilityEnabled()
            if (r2 == 0) goto L_0x0507
            android.view.View r2 = r10.itemView
            int r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r3 = r2.getImportantForAccessibility()
            if (r3 != 0) goto L_0x04f2
            r3 = 1
            r2.setImportantForAccessibility(r3)
            goto L_0x04f3
        L_0x04f2:
            r3 = 1
        L_0x04f3:
            oOOO0O0O.o00OoO.o00oO0O r7 = r4.mAccessibilityDelegate
            if (r7 != 0) goto L_0x04f8
            goto L_0x0508
        L_0x04f8:
            oOOO0O0O.o00OoO.o00oO0o r7 = r7.HISPj7KHQ7()
            boolean r8 = r7 instanceof oOOO0O0O.o00OoO.C2449o00oO0o
            if (r8 == 0) goto L_0x0503
            r7.Wja3o2vx62(r2)
        L_0x0503:
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0o0(r2, r7)
            goto L_0x0508
        L_0x0507:
            r3 = 1
        L_0x0508:
            oOOO0O0O.o00OoO.o00o0O r2 = r4.mState
            boolean r2 = r2.cWbN6pumKk
            if (r2 == 0) goto L_0x0510
            r10.mPreLayoutPosition = r1
        L_0x0510:
            r1 = r3
        L_0x0511:
            android.view.View r2 = r10.itemView
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            if (r2 != 0) goto L_0x0525
            android.view.ViewGroup$LayoutParams r2 = r4.generateDefaultLayoutParams()
            oOOO0O0O.o00OoO.Oooooo r2 = (oOOO0O0O.o00OoO.C2435Oooooo) r2
            android.view.View r4 = r10.itemView
            r4.setLayoutParams(r2)
            goto L_0x0539
        L_0x0525:
            boolean r7 = r4.checkLayoutParams(r2)
            if (r7 != 0) goto L_0x0537
            android.view.ViewGroup$LayoutParams r2 = r4.generateLayoutParams((android.view.ViewGroup.LayoutParams) r2)
            oOOO0O0O.o00OoO.Oooooo r2 = (oOOO0O0O.o00OoO.C2435Oooooo) r2
            android.view.View r4 = r10.itemView
            r4.setLayoutParams(r2)
            goto L_0x0539
        L_0x0537:
            oOOO0O0O.o00OoO.Oooooo r2 = (oOOO0O0O.o00OoO.C2435Oooooo) r2
        L_0x0539:
            r2.HISPj7KHQ7 = r10
            if (r5 == 0) goto L_0x0540
            if (r1 == 0) goto L_0x0540
            goto L_0x0541
        L_0x0540:
            r3 = r6
        L_0x0541:
            r2.DxDJysLV5r = r3
            return r10
        L_0x0544:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r3 = "Invalid item position "
            java.lang.String r5 = "("
            java.lang.String r6 = "). Item count:"
            java.lang.StringBuilder r1 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r1, r1, r3, r5, r6)
            oOOO0O0O.o00OoO.o00o0O r3 = r4.mState
            int r3 = r3.Wja3o2vx62()
            r1.append(r3)
            java.lang.String r3 = r4.exceptionLabel()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.OooO0o.OooO0o0(int, long):androidx.recyclerview.widget.OooOO0o");
    }

    public final void OooO0oO() {
        C0369OooO0o0 oooO0o0 = this.R7N8DF4OVS.mLayout;
        this.DxDJysLV5r = this.mRequestedCacheMax + (oooO0o0 != null ? oooO0o0.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.eyd3OXAZgV;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.DxDJysLV5r; size--) {
            OyIbF7L6XB(size);
        }
    }

    public final void OyIbF7L6XB(int i) {
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        ArrayList arrayList = this.eyd3OXAZgV;
        C0372OooOO0o oooOO0o = (C0372OooOO0o) arrayList.get(i);
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + oooOO0o);
        }
        HISPj7KHQ7(oooOO0o, true);
        arrayList.remove(i);
    }

    public final void R7N8DF4OVS() {
        if (this.BsUTWEAMAI != null) {
            RecyclerView recyclerView = this.R7N8DF4OVS;
            if (recyclerView.mAdapter != null && recyclerView.isAttachedToWindow()) {
                o00O0O o00o0o = this.BsUTWEAMAI;
                o00o0o.eyd3OXAZgV.add(recyclerView.mAdapter);
            }
        }
    }

    public final void SJowARcXwM() {
        ArrayList arrayList = this.eyd3OXAZgV;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            OyIbF7L6XB(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            BsUTWEAMAI bsUTWEAMAI = this.R7N8DF4OVS.mPrefetchRegistry;
            int[] iArr = bsUTWEAMAI.eyd3OXAZgV;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            bsUTWEAMAI.DxDJysLV5r = 0;
        }
    }

    public final int Wja3o2vx62(int i) {
        RecyclerView recyclerView = this.R7N8DF4OVS;
        if (i >= 0 && i < recyclerView.mState.Wja3o2vx62()) {
            return !recyclerView.mState.cWbN6pumKk ? i : recyclerView.mAdapterHelper.R7N8DF4OVS(i, 0);
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "invalid position ", ". State item count is ");
        OooOO0.append(recyclerView.mState.Wja3o2vx62());
        OooOO0.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(OooOO0.toString());
    }

    public final void cWbN6pumKk(OooO0OO oooO0OO, boolean z) {
        o00O0O o00o0o = this.BsUTWEAMAI;
        if (o00o0o != null) {
            Set set = o00o0o.eyd3OXAZgV;
            set.remove(oooO0OO);
            if (set.size() == 0 && !z) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = o00o0o.HISPj7KHQ7;
                    if (i < sparseArray.size()) {
                        ArrayList arrayList = ((C2453ooOO) sparseArray.get(sparseArray.keyAt(i))).HISPj7KHQ7;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            C1594HISPj7KHQ7.HISPj7KHQ7(((C0372OooOO0o) arrayList.get(i2)).itemView);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o00OoO.o00O0O, java.lang.Object] */
    public final o00O0O eyd3OXAZgV() {
        if (this.BsUTWEAMAI == null) {
            ? obj = new Object();
            obj.HISPj7KHQ7 = new SparseArray();
            obj.Wja3o2vx62 = 0;
            obj.eyd3OXAZgV = Collections.newSetFromMap(new IdentityHashMap());
            this.BsUTWEAMAI = obj;
            R7N8DF4OVS();
        }
        return this.BsUTWEAMAI;
    }
}
