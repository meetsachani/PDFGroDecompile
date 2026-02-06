package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2414Oooo0O0;
import oOOO0O0O.o00OoO.C2418Oooo0oO;
import oOOO0O0O.o00OoO.C2424OoooOO0;
import oOOO0O0O.o00OoO.C2434OooooOo;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.C2436Oooooo0;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.o000000;
import oOOO0O0O.o00OoO.o000OOo;
import oOOO0O0O.o00OoO.o00Ooo;
import oOOO0O0O.o00OoO.o0O0O00;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class StaggeredGridLayoutManager extends C0369OooO0o0 implements o00Ooo {
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "StaggeredGridLManager";
    public boolean BsUTWEAMAI = false;
    public boolean DxDJysLV5r = false;
    public final o000000[] HISPj7KHQ7;
    public int R7N8DF4OVS = -1;
    public final C0373OooOOOo SJowARcXwM;
    public final C2424OoooOO0 Wja3o2vx62;
    public int cWbN6pumKk = Integer.MIN_VALUE;
    public final C2424OoooOO0 eyd3OXAZgV;
    private final o0O0O00 mAnchorInfo;
    private final Runnable mCheckForGapsRunnable;
    private int mFullSizeSpec;
    private int mGapStrategy;
    private boolean mLaidOutInvalidFullSpan;
    private boolean mLastLayoutFromEnd;
    private boolean mLastLayoutRTL;
    private final C2414Oooo0O0 mLayoutState;
    private int mOrientation;
    private SavedState mPendingSavedState;
    private int[] mPrefetchDistances;
    private BitSet mRemainingSpans;
    private int mSizePerSpan;
    private boolean mSmoothScrollbarEnabled;
    private int mSpanCount = -1;
    private final Rect mTmpRect;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO;
        public int o0000OO0;
        public int o0000OOO;
        public int[] o0000OOo;
        public int[] o0000Oo;
        public int o0000Oo0;
        public List o0000OoO;
        public boolean o0000o0;
        public boolean o0000o0O;
        public boolean o0000o0o;

        public final int describeContents() {
            return 0;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o0000OO0);
            parcel.writeInt(this.o0000OO);
            parcel.writeInt(this.o0000OOO);
            if (this.o0000OOO > 0) {
                parcel.writeIntArray(this.o0000OOo);
            }
            parcel.writeInt(this.o0000Oo0);
            if (this.o0000Oo0 > 0) {
                parcel.writeIntArray(this.o0000Oo);
            }
            parcel.writeInt(this.o0000o0 ? 1 : 0);
            parcel.writeInt(this.o0000o0O ? 1 : 0);
            parcel.writeInt(this.o0000o0o ? 1 : 0);
            parcel.writeList(this.o0000OoO);
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.recyclerview.widget.OooOOOo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, oOOO0O0O.o00OoO.Oooo0O0] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        ? obj = new Object();
        this.SJowARcXwM = obj;
        this.mGapStrategy = 2;
        this.mTmpRect = new Rect();
        this.mAnchorInfo = new o0O0O00(this);
        this.mLaidOutInvalidFullSpan = false;
        this.mSmoothScrollbarEnabled = true;
        this.mCheckForGapsRunnable = new C0404OooO0Oo((Object) this, 20);
        C2436Oooooo0 properties = C0369OooO0o0.getProperties(context, attributeSet, i, i2);
        int i3 = properties.HISPj7KHQ7;
        if (i3 == 0 || i3 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i3 != this.mOrientation) {
                this.mOrientation = i3;
                C2424OoooOO0 ooooOO0 = this.Wja3o2vx62;
                this.Wja3o2vx62 = this.eyd3OXAZgV;
                this.eyd3OXAZgV = ooooOO0;
                requestLayout();
            }
            int i4 = properties.Wja3o2vx62;
            assertNotInLayoutOrScroll((String) null);
            if (i4 != this.mSpanCount) {
                obj.HISPj7KHQ7();
                requestLayout();
                this.mSpanCount = i4;
                this.mRemainingSpans = new BitSet(this.mSpanCount);
                this.HISPj7KHQ7 = new o000000[this.mSpanCount];
                for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                    this.HISPj7KHQ7[i5] = new o000000(this, i5);
                }
                requestLayout();
            }
            boolean z = properties.eyd3OXAZgV;
            assertNotInLayoutOrScroll((String) null);
            SavedState savedState = this.mPendingSavedState;
            if (!(savedState == null || savedState.o0000o0 == z)) {
                savedState.o0000o0 = z;
            }
            this.DxDJysLV5r = z;
            requestLayout();
            ? obj2 = new Object();
            obj2.HISPj7KHQ7 = true;
            obj2.R7N8DF4OVS = 0;
            obj2.cWbN6pumKk = 0;
            this.mLayoutState = obj2;
            this.Wja3o2vx62 = C2424OoooOO0.HISPj7KHQ7(this, this.mOrientation);
            this.eyd3OXAZgV = C2424OoooOO0.HISPj7KHQ7(this, 1 - this.mOrientation);
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public static int OooOo0o(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final boolean BsUTWEAMAI() {
        int i;
        int i2;
        if (getChildCount() == 0 || this.mGapStrategy == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.BsUTWEAMAI) {
            i2 = OooO0o();
            i = OooO0o0();
        } else {
            i2 = OooO0o0();
            i = OooO0o();
        }
        C0373OooOOOo oooOOOo = this.SJowARcXwM;
        if (i2 == 0 && OooOO0O() != null) {
            oooOOOo.HISPj7KHQ7();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        } else if (!this.mLaidOutInvalidFullSpan) {
            return false;
        } else {
            int i3 = this.BsUTWEAMAI ? -1 : 1;
            int i4 = i + 1;
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem DxDJysLV5r2 = oooOOOo.DxDJysLV5r(i2, i4, i3);
            if (DxDJysLV5r2 == null) {
                this.mLaidOutInvalidFullSpan = false;
                oooOOOo.eyd3OXAZgV(i4);
                return false;
            }
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem DxDJysLV5r3 = oooOOOo.DxDJysLV5r(i2, DxDJysLV5r2.o0000OO0, i3 * -1);
            if (DxDJysLV5r3 == null) {
                oooOOOo.eyd3OXAZgV(DxDJysLV5r2.o0000OO0);
            } else {
                oooOOOo.eyd3OXAZgV(DxDJysLV5r3.o0000OO0 + 1);
            }
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
    }

    public final int DxDJysLV5r(int i) {
        if (getChildCount() == 0) {
            return this.BsUTWEAMAI ? 1 : -1;
        }
        return (i < OooO0o0()) != this.BsUTWEAMAI ? -1 : 1;
    }

    public final int OooO() {
        return this.mSpanCount;
    }

    public final View OooO00o(boolean z) {
        int OooO0O0 = this.Wja3o2vx62.OooO0O0();
        int cWbN6pumKk2 = this.Wja3o2vx62.cWbN6pumKk();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int BsUTWEAMAI2 = this.Wja3o2vx62.BsUTWEAMAI(childAt);
            int Wja3o2vx622 = this.Wja3o2vx62.Wja3o2vx62(childAt);
            if (Wja3o2vx622 > OooO0O0 && BsUTWEAMAI2 < cWbN6pumKk2) {
                if (Wja3o2vx622 <= cWbN6pumKk2 || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View OooO0O0(boolean z) {
        int OooO0O0 = this.Wja3o2vx62.OooO0O0();
        int cWbN6pumKk2 = this.Wja3o2vx62.cWbN6pumKk();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int BsUTWEAMAI2 = this.Wja3o2vx62.BsUTWEAMAI(childAt);
            if (this.Wja3o2vx62.Wja3o2vx62(childAt) > OooO0O0 && BsUTWEAMAI2 < cWbN6pumKk2) {
                if (BsUTWEAMAI2 >= OooO0O0 || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void OooO0OO(OooO0o oooO0o, C2448o00o0O o00o0o, boolean z) {
        int cWbN6pumKk2;
        int OooO0oO = OooO0oO(Integer.MIN_VALUE);
        if (OooO0oO != Integer.MIN_VALUE && (cWbN6pumKk2 = this.Wja3o2vx62.cWbN6pumKk() - OooO0oO) > 0) {
            int i = cWbN6pumKk2 - (-scrollBy(-cWbN6pumKk2, oooO0o, o00o0o));
            if (z && i > 0) {
                this.Wja3o2vx62.OooO0oO(i);
            }
        }
    }

    public final void OooO0Oo(OooO0o oooO0o, C2448o00o0O o00o0o, boolean z) {
        int OooO0O0;
        int OooO0oo = OooO0oo(Integer.MAX_VALUE);
        if (OooO0oo != Integer.MAX_VALUE && (OooO0O0 = OooO0oo - this.Wja3o2vx62.OooO0O0()) > 0) {
            int scrollBy = OooO0O0 - scrollBy(OooO0O0, oooO0o, o00o0o);
            if (z && scrollBy > 0) {
                this.Wja3o2vx62.OooO0oO(-scrollBy);
            }
        }
    }

    public final int OooO0o() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int OooO0o0() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final int OooO0oO(int i) {
        int R7N8DF4OVS2 = this.HISPj7KHQ7[0].R7N8DF4OVS(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int R7N8DF4OVS3 = this.HISPj7KHQ7[i2].R7N8DF4OVS(i);
            if (R7N8DF4OVS3 > R7N8DF4OVS2) {
                R7N8DF4OVS2 = R7N8DF4OVS3;
            }
        }
        return R7N8DF4OVS2;
    }

    public final int OooO0oo(int i) {
        int SJowARcXwM2 = this.HISPj7KHQ7[0].SJowARcXwM(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int SJowARcXwM3 = this.HISPj7KHQ7[i2].SJowARcXwM(i);
            if (SJowARcXwM3 < SJowARcXwM2) {
                SJowARcXwM2 = SJowARcXwM3;
            }
        }
        return SJowARcXwM2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.BsUTWEAMAI
            if (r0 == 0) goto L_0x0009
            int r0 = r7.OooO0o()
            goto L_0x000d
        L_0x0009:
            int r0 = r7.OooO0o0()
        L_0x000d:
            r1 = 8
            if (r10 != r1) goto L_0x001b
            if (r8 >= r9) goto L_0x0017
            int r2 = r9 + 1
        L_0x0015:
            r3 = r8
            goto L_0x001e
        L_0x0017:
            int r2 = r8 + 1
            r3 = r9
            goto L_0x001e
        L_0x001b:
            int r2 = r8 + r9
            goto L_0x0015
        L_0x001e:
            androidx.recyclerview.widget.OooOOOo r4 = r7.SJowARcXwM
            r4.BsUTWEAMAI(r3)
            r5 = 1
            if (r10 == r5) goto L_0x0037
            r6 = 2
            if (r10 == r6) goto L_0x0033
            if (r10 == r1) goto L_0x002c
            goto L_0x003a
        L_0x002c:
            r4.cWbN6pumKk(r8, r5)
            r4.R7N8DF4OVS(r9, r5)
            goto L_0x003a
        L_0x0033:
            r4.cWbN6pumKk(r8, r9)
            goto L_0x003a
        L_0x0037:
            r4.R7N8DF4OVS(r8, r9)
        L_0x003a:
            if (r2 > r0) goto L_0x003d
            return
        L_0x003d:
            boolean r8 = r7.BsUTWEAMAI
            if (r8 == 0) goto L_0x0046
            int r8 = r7.OooO0o0()
            goto L_0x004a
        L_0x0046:
            int r8 = r7.OooO0o()
        L_0x004a:
            if (r3 > r8) goto L_0x004f
            r7.requestLayout()
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.OooOO0(int, int, int):void");
    }

    public final View OooOO0O() {
        int childCount = getChildCount();
        int i = childCount - 1;
        BitSet bitSet = new BitSet(this.mSpanCount);
        bitSet.set(0, this.mSpanCount, true);
        int i2 = -1;
        char c = (this.mOrientation != 1 || !isLayoutRTL()) ? (char) 65535 : 1;
        if (this.BsUTWEAMAI) {
            childCount = -1;
        } else {
            i = 0;
        }
        if (i < childCount) {
            i2 = 1;
        }
        while (i != childCount) {
            View childAt = getChildAt(i);
            o000OOo o000ooo = (o000OOo) childAt.getLayoutParams();
            if (bitSet.get(o000ooo.BsUTWEAMAI.BsUTWEAMAI)) {
                o000000 o000000 = o000ooo.BsUTWEAMAI;
                if (this.BsUTWEAMAI) {
                    int i3 = o000000.eyd3OXAZgV;
                    if (i3 == Integer.MIN_VALUE) {
                        o000000.HISPj7KHQ7();
                        i3 = o000000.eyd3OXAZgV;
                    }
                    if (i3 < this.Wja3o2vx62.cWbN6pumKk()) {
                        ((o000OOo) ((View) C2371HISPj7KHQ7.BsUTWEAMAI(1, o000000.HISPj7KHQ7)).getLayoutParams()).getClass();
                    }
                    bitSet.clear(o000ooo.BsUTWEAMAI.BsUTWEAMAI);
                } else {
                    int i4 = o000000.Wja3o2vx62;
                    if (i4 == Integer.MIN_VALUE) {
                        View view = (View) o000000.HISPj7KHQ7.get(0);
                        o000000.Wja3o2vx62 = o000000.R7N8DF4OVS.Wja3o2vx62.BsUTWEAMAI(view);
                        ((o000OOo) view.getLayoutParams()).getClass();
                        i4 = o000000.Wja3o2vx62;
                    }
                    if (i4 > this.Wja3o2vx62.OooO0O0()) {
                        ((o000OOo) ((View) o000000.HISPj7KHQ7.get(0)).getLayoutParams()).getClass();
                    }
                    bitSet.clear(o000ooo.BsUTWEAMAI.BsUTWEAMAI);
                }
                return childAt;
            }
            i += i2;
            if (i != childCount) {
                View childAt2 = getChildAt(i);
                if (this.BsUTWEAMAI) {
                    int Wja3o2vx622 = this.Wja3o2vx62.Wja3o2vx62(childAt);
                    int Wja3o2vx623 = this.Wja3o2vx62.Wja3o2vx62(childAt2);
                    if (Wja3o2vx622 < Wja3o2vx623) {
                        return childAt;
                    }
                    if (Wja3o2vx622 != Wja3o2vx623) {
                        continue;
                    }
                } else {
                    int BsUTWEAMAI2 = this.Wja3o2vx62.BsUTWEAMAI(childAt);
                    int BsUTWEAMAI3 = this.Wja3o2vx62.BsUTWEAMAI(childAt2);
                    if (BsUTWEAMAI2 > BsUTWEAMAI3) {
                        return childAt;
                    }
                    if (BsUTWEAMAI2 != BsUTWEAMAI3) {
                        continue;
                    }
                }
                if ((o000ooo.BsUTWEAMAI.BsUTWEAMAI - ((o000OOo) childAt2.getLayoutParams()).BsUTWEAMAI.BsUTWEAMAI < 0) != (c < 0)) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final void OooOO0o(int i, View view, int i2) {
        calculateItemDecorationsForChild(view, this.mTmpRect);
        o000OOo o000ooo = (o000OOo) view.getLayoutParams();
        int i3 = o000ooo.leftMargin;
        Rect rect = this.mTmpRect;
        int OooOo0o = OooOo0o(i, i3 + rect.left, o000ooo.rightMargin + rect.right);
        int i4 = o000ooo.topMargin;
        Rect rect2 = this.mTmpRect;
        int OooOo0o2 = OooOo0o(i2, i4 + rect2.top, o000ooo.bottomMargin + rect2.bottom);
        if (shouldMeasureChild(view, OooOo0o, OooOo0o2, o000ooo)) {
            view.measure(OooOo0o, OooOo0o2);
        }
    }

    public final boolean OooOOO(int i) {
        if (this.mOrientation == 0) {
            return (i == -1) != this.BsUTWEAMAI;
        }
        return ((i == -1) == this.BsUTWEAMAI) == isLayoutRTL();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0417, code lost:
        if (BsUTWEAMAI() != false) goto L_0x041b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO0(androidx.recyclerview.widget.OooO0o r13, oOOO0O0O.o00OoO.C2448o00o0O r14, boolean r15) {
        /*
            r12 = this;
            oOOO0O0O.o00OoO.o0O0O00 r0 = r12.mAnchorInfo
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r12.mPendingSavedState
            r2 = -1
            if (r1 != 0) goto L_0x000b
            int r1 = r12.R7N8DF4OVS
            if (r1 == r2) goto L_0x0018
        L_0x000b:
            int r1 = r14.Wja3o2vx62()
            if (r1 != 0) goto L_0x0018
            r12.removeAndRecycleAllViews(r13)
            r0.HISPj7KHQ7()
            return
        L_0x0018:
            boolean r1 = r0.BsUTWEAMAI
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0029
            int r1 = r12.R7N8DF4OVS
            if (r1 != r2) goto L_0x0029
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r12.mPendingSavedState
            if (r1 == 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r1 = r3
            goto L_0x002a
        L_0x0029:
            r1 = r4
        L_0x002a:
            androidx.recyclerview.widget.OooOOOo r5 = r12.SJowARcXwM
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L_0x0208
            r0.HISPj7KHQ7()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r7 = r12.mPendingSavedState
            if (r7 == 0) goto L_0x00bb
            int r8 = r7.o0000OOO
            r9 = 0
            if (r8 <= 0) goto L_0x0080
            int r10 = r12.mSpanCount
            if (r8 != r10) goto L_0x0072
            r7 = r3
        L_0x0041:
            int r8 = r12.mSpanCount
            if (r7 >= r8) goto L_0x0080
            oOOO0O0O.o00OoO.o000000[] r8 = r12.HISPj7KHQ7
            r8 = r8[r7]
            r8.Wja3o2vx62()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r8 = r12.mPendingSavedState
            int[] r10 = r8.o0000OOo
            r10 = r10[r7]
            if (r10 == r6) goto L_0x0067
            boolean r8 = r8.o0000o0O
            if (r8 == 0) goto L_0x0060
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.cWbN6pumKk()
        L_0x005e:
            int r10 = r10 + r8
            goto L_0x0067
        L_0x0060:
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.OooO0O0()
            goto L_0x005e
        L_0x0067:
            oOOO0O0O.o00OoO.o000000[] r8 = r12.HISPj7KHQ7
            r8 = r8[r7]
            r8.Wja3o2vx62 = r10
            r8.eyd3OXAZgV = r10
            int r7 = r7 + 1
            goto L_0x0041
        L_0x0072:
            r7.o0000OOo = r9
            r7.o0000OOO = r3
            r7.o0000Oo0 = r3
            r7.o0000Oo = r9
            r7.o0000OoO = r9
            int r8 = r7.o0000OO
            r7.o0000OO0 = r8
        L_0x0080:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r7 = r12.mPendingSavedState
            boolean r8 = r7.o0000o0o
            r12.mLastLayoutRTL = r8
            boolean r7 = r7.o0000o0
            r12.assertNotInLayoutOrScroll(r9)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r8 = r12.mPendingSavedState
            if (r8 == 0) goto L_0x0095
            boolean r9 = r8.o0000o0
            if (r9 == r7) goto L_0x0095
            r8.o0000o0 = r7
        L_0x0095:
            r12.DxDJysLV5r = r7
            r12.requestLayout()
            r12.OooOOoo()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r7 = r12.mPendingSavedState
            int r8 = r7.o0000OO0
            if (r8 == r2) goto L_0x00aa
            r12.R7N8DF4OVS = r8
            boolean r8 = r7.o0000o0O
            r0.eyd3OXAZgV = r8
            goto L_0x00ae
        L_0x00aa:
            boolean r8 = r12.BsUTWEAMAI
            r0.eyd3OXAZgV = r8
        L_0x00ae:
            int r8 = r7.o0000Oo0
            if (r8 <= r4) goto L_0x00c2
            int[] r8 = r7.o0000Oo
            r5.HISPj7KHQ7 = r8
            java.util.List r7 = r7.o0000OoO
            r5.Wja3o2vx62 = r7
            goto L_0x00c2
        L_0x00bb:
            r12.OooOOoo()
            boolean r7 = r12.BsUTWEAMAI
            r0.eyd3OXAZgV = r7
        L_0x00c2:
            boolean r7 = r14.cWbN6pumKk
            if (r7 != 0) goto L_0x01c5
            int r7 = r12.R7N8DF4OVS
            if (r7 != r2) goto L_0x00cc
            goto L_0x01c5
        L_0x00cc:
            if (r7 < 0) goto L_0x01c1
            int r8 = r14.Wja3o2vx62()
            if (r7 < r8) goto L_0x00d6
            goto L_0x01c1
        L_0x00d6:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r7 = r12.mPendingSavedState
            if (r7 == 0) goto L_0x00eb
            int r8 = r7.o0000OO0
            if (r8 == r2) goto L_0x00eb
            int r7 = r7.o0000OOO
            if (r7 >= r4) goto L_0x00e3
            goto L_0x00eb
        L_0x00e3:
            r0.Wja3o2vx62 = r6
            int r7 = r12.R7N8DF4OVS
            r0.HISPj7KHQ7 = r7
            goto L_0x0206
        L_0x00eb:
            int r7 = r12.R7N8DF4OVS
            android.view.View r7 = r12.findViewByPosition(r7)
            if (r7 == 0) goto L_0x0180
            boolean r8 = r12.BsUTWEAMAI
            if (r8 == 0) goto L_0x00fc
            int r8 = r12.OooO0o()
            goto L_0x0100
        L_0x00fc:
            int r8 = r12.OooO0o0()
        L_0x0100:
            r0.HISPj7KHQ7 = r8
            int r8 = r12.cWbN6pumKk
            if (r8 == r6) goto L_0x0132
            boolean r8 = r0.eyd3OXAZgV
            if (r8 == 0) goto L_0x011e
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.cWbN6pumKk()
            int r9 = r12.cWbN6pumKk
            int r8 = r8 - r9
            oOOO0O0O.o00OoO.OoooOO0 r9 = r12.Wja3o2vx62
            int r7 = r9.Wja3o2vx62(r7)
            int r8 = r8 - r7
            r0.Wja3o2vx62 = r8
            goto L_0x0206
        L_0x011e:
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.OooO0O0()
            int r9 = r12.cWbN6pumKk
            int r8 = r8 + r9
            oOOO0O0O.o00OoO.OoooOO0 r9 = r12.Wja3o2vx62
            int r7 = r9.BsUTWEAMAI(r7)
            int r8 = r8 - r7
            r0.Wja3o2vx62 = r8
            goto L_0x0206
        L_0x0132:
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.eyd3OXAZgV(r7)
            oOOO0O0O.o00OoO.OoooOO0 r9 = r12.Wja3o2vx62
            int r9 = r9.OooO0OO()
            if (r8 <= r9) goto L_0x0155
            boolean r7 = r0.eyd3OXAZgV
            if (r7 == 0) goto L_0x014b
            oOOO0O0O.o00OoO.OoooOO0 r7 = r12.Wja3o2vx62
            int r7 = r7.cWbN6pumKk()
            goto L_0x0151
        L_0x014b:
            oOOO0O0O.o00OoO.OoooOO0 r7 = r12.Wja3o2vx62
            int r7 = r7.OooO0O0()
        L_0x0151:
            r0.Wja3o2vx62 = r7
            goto L_0x0206
        L_0x0155:
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.BsUTWEAMAI(r7)
            oOOO0O0O.o00OoO.OoooOO0 r9 = r12.Wja3o2vx62
            int r9 = r9.OooO0O0()
            int r8 = r8 - r9
            if (r8 >= 0) goto L_0x0169
            int r7 = -r8
            r0.Wja3o2vx62 = r7
            goto L_0x0206
        L_0x0169:
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.Wja3o2vx62
            int r8 = r8.cWbN6pumKk()
            oOOO0O0O.o00OoO.OoooOO0 r9 = r12.Wja3o2vx62
            int r7 = r9.Wja3o2vx62(r7)
            int r8 = r8 - r7
            if (r8 >= 0) goto L_0x017c
            r0.Wja3o2vx62 = r8
            goto L_0x0206
        L_0x017c:
            r0.Wja3o2vx62 = r6
            goto L_0x0206
        L_0x0180:
            int r7 = r12.R7N8DF4OVS
            r0.HISPj7KHQ7 = r7
            int r8 = r12.cWbN6pumKk
            androidx.recyclerview.widget.StaggeredGridLayoutManager r9 = r0.cWbN6pumKk
            if (r8 != r6) goto L_0x01a7
            int r7 = r12.DxDJysLV5r(r7)
            if (r7 != r4) goto L_0x0192
            r7 = r4
            goto L_0x0193
        L_0x0192:
            r7 = r3
        L_0x0193:
            r0.eyd3OXAZgV = r7
            if (r7 == 0) goto L_0x019e
            oOOO0O0O.o00OoO.OoooOO0 r7 = r9.Wja3o2vx62
            int r7 = r7.cWbN6pumKk()
            goto L_0x01a4
        L_0x019e:
            oOOO0O0O.o00OoO.OoooOO0 r7 = r9.Wja3o2vx62
            int r7 = r7.OooO0O0()
        L_0x01a4:
            r0.Wja3o2vx62 = r7
            goto L_0x01be
        L_0x01a7:
            boolean r7 = r0.eyd3OXAZgV
            if (r7 == 0) goto L_0x01b5
            oOOO0O0O.o00OoO.OoooOO0 r7 = r9.Wja3o2vx62
            int r7 = r7.cWbN6pumKk()
            int r7 = r7 - r8
            r0.Wja3o2vx62 = r7
            goto L_0x01be
        L_0x01b5:
            oOOO0O0O.o00OoO.OoooOO0 r7 = r9.Wja3o2vx62
            int r7 = r7.OooO0O0()
            int r7 = r7 + r8
            r0.Wja3o2vx62 = r7
        L_0x01be:
            r0.DxDJysLV5r = r4
            goto L_0x0206
        L_0x01c1:
            r12.R7N8DF4OVS = r2
            r12.cWbN6pumKk = r6
        L_0x01c5:
            boolean r7 = r12.mLastLayoutFromEnd
            if (r7 == 0) goto L_0x01e6
            int r7 = r14.Wja3o2vx62()
            int r8 = r12.getChildCount()
            int r8 = r8 - r4
        L_0x01d2:
            if (r8 < 0) goto L_0x01e4
            android.view.View r9 = r12.getChildAt(r8)
            int r9 = r12.getPosition(r9)
            if (r9 < 0) goto L_0x01e1
            if (r9 >= r7) goto L_0x01e1
            goto L_0x0202
        L_0x01e1:
            int r8 = r8 + -1
            goto L_0x01d2
        L_0x01e4:
            r9 = r3
            goto L_0x0202
        L_0x01e6:
            int r7 = r14.Wja3o2vx62()
            int r8 = r12.getChildCount()
            r9 = r3
        L_0x01ef:
            if (r9 >= r8) goto L_0x01e4
            android.view.View r10 = r12.getChildAt(r9)
            int r10 = r12.getPosition(r10)
            if (r10 < 0) goto L_0x01ff
            if (r10 >= r7) goto L_0x01ff
            r9 = r10
            goto L_0x0202
        L_0x01ff:
            int r9 = r9 + 1
            goto L_0x01ef
        L_0x0202:
            r0.HISPj7KHQ7 = r9
            r0.Wja3o2vx62 = r6
        L_0x0206:
            r0.BsUTWEAMAI = r4
        L_0x0208:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r7 = r12.mPendingSavedState
            if (r7 != 0) goto L_0x0223
            int r7 = r12.R7N8DF4OVS
            if (r7 != r2) goto L_0x0223
            boolean r7 = r0.eyd3OXAZgV
            boolean r8 = r12.mLastLayoutFromEnd
            if (r7 != r8) goto L_0x021e
            boolean r7 = r12.isLayoutRTL()
            boolean r8 = r12.mLastLayoutRTL
            if (r7 == r8) goto L_0x0223
        L_0x021e:
            r5.HISPj7KHQ7()
            r0.DxDJysLV5r = r4
        L_0x0223:
            int r5 = r12.getChildCount()
            if (r5 <= 0) goto L_0x02d9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r5 = r12.mPendingSavedState
            if (r5 == 0) goto L_0x0231
            int r5 = r5.o0000OOO
            if (r5 >= r4) goto L_0x02d9
        L_0x0231:
            boolean r5 = r0.DxDJysLV5r
            if (r5 == 0) goto L_0x0250
            r1 = r3
        L_0x0236:
            int r5 = r12.mSpanCount
            if (r1 >= r5) goto L_0x02d9
            oOOO0O0O.o00OoO.o000000[] r5 = r12.HISPj7KHQ7
            r5 = r5[r1]
            r5.Wja3o2vx62()
            int r5 = r0.Wja3o2vx62
            if (r5 == r6) goto L_0x024d
            oOOO0O0O.o00OoO.o000000[] r7 = r12.HISPj7KHQ7
            r7 = r7[r1]
            r7.Wja3o2vx62 = r5
            r7.eyd3OXAZgV = r5
        L_0x024d:
            int r1 = r1 + 1
            goto L_0x0236
        L_0x0250:
            if (r1 != 0) goto L_0x0272
            oOOO0O0O.o00OoO.o0O0O00 r1 = r12.mAnchorInfo
            int[] r1 = r1.R7N8DF4OVS
            if (r1 != 0) goto L_0x0259
            goto L_0x0272
        L_0x0259:
            r1 = r3
        L_0x025a:
            int r5 = r12.mSpanCount
            if (r1 >= r5) goto L_0x02d9
            oOOO0O0O.o00OoO.o000000[] r5 = r12.HISPj7KHQ7
            r5 = r5[r1]
            r5.Wja3o2vx62()
            oOOO0O0O.o00OoO.o0O0O00 r7 = r12.mAnchorInfo
            int[] r7 = r7.R7N8DF4OVS
            r7 = r7[r1]
            r5.Wja3o2vx62 = r7
            r5.eyd3OXAZgV = r7
            int r1 = r1 + 1
            goto L_0x025a
        L_0x0272:
            r1 = r3
        L_0x0273:
            int r5 = r12.mSpanCount
            if (r1 >= r5) goto L_0x02b1
            oOOO0O0O.o00OoO.o000000[] r5 = r12.HISPj7KHQ7
            r5 = r5[r1]
            boolean r7 = r12.BsUTWEAMAI
            int r8 = r0.Wja3o2vx62
            if (r7 == 0) goto L_0x0286
            int r9 = r5.R7N8DF4OVS(r6)
            goto L_0x028a
        L_0x0286:
            int r9 = r5.SJowARcXwM(r6)
        L_0x028a:
            r5.Wja3o2vx62()
            if (r9 != r6) goto L_0x0290
            goto L_0x02ae
        L_0x0290:
            androidx.recyclerview.widget.StaggeredGridLayoutManager r10 = r5.R7N8DF4OVS
            if (r7 == 0) goto L_0x029c
            oOOO0O0O.o00OoO.OoooOO0 r11 = r10.Wja3o2vx62
            int r11 = r11.cWbN6pumKk()
            if (r9 < r11) goto L_0x02ae
        L_0x029c:
            if (r7 != 0) goto L_0x02a7
            oOOO0O0O.o00OoO.OoooOO0 r7 = r10.Wja3o2vx62
            int r7 = r7.OooO0O0()
            if (r9 <= r7) goto L_0x02a7
            goto L_0x02ae
        L_0x02a7:
            if (r8 == r6) goto L_0x02aa
            int r9 = r9 + r8
        L_0x02aa:
            r5.eyd3OXAZgV = r9
            r5.Wja3o2vx62 = r9
        L_0x02ae:
            int r1 = r1 + 1
            goto L_0x0273
        L_0x02b1:
            oOOO0O0O.o00OoO.o0O0O00 r1 = r12.mAnchorInfo
            oOOO0O0O.o00OoO.o000000[] r5 = r12.HISPj7KHQ7
            r1.getClass()
            int r7 = r5.length
            int[] r8 = r1.R7N8DF4OVS
            if (r8 == 0) goto L_0x02c0
            int r8 = r8.length
            if (r8 >= r7) goto L_0x02c9
        L_0x02c0:
            androidx.recyclerview.widget.StaggeredGridLayoutManager r8 = r1.cWbN6pumKk
            oOOO0O0O.o00OoO.o000000[] r8 = r8.HISPj7KHQ7
            int r8 = r8.length
            int[] r8 = new int[r8]
            r1.R7N8DF4OVS = r8
        L_0x02c9:
            r8 = r3
        L_0x02ca:
            if (r8 >= r7) goto L_0x02d9
            int[] r9 = r1.R7N8DF4OVS
            r10 = r5[r8]
            int r10 = r10.SJowARcXwM(r6)
            r9[r8] = r10
            int r8 = r8 + 1
            goto L_0x02ca
        L_0x02d9:
            r12.detachAndScrapAttachedViews(r13)
            oOOO0O0O.o00OoO.Oooo0O0 r1 = r12.mLayoutState
            r1.HISPj7KHQ7 = r3
            r12.mLaidOutInvalidFullSpan = r3
            oOOO0O0O.o00OoO.OoooOO0 r1 = r12.eyd3OXAZgV
            int r1 = r1.OooO0OO()
            int r5 = r12.mSpanCount
            int r5 = r1 / r5
            r12.mSizePerSpan = r5
            oOOO0O0O.o00OoO.OoooOO0 r5 = r12.eyd3OXAZgV
            int r5 = r5.OyIbF7L6XB()
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r5)
            r12.mFullSizeSpec = r1
            int r1 = r0.HISPj7KHQ7
            r12.OooOo0(r1, r14)
            boolean r1 = r0.eyd3OXAZgV
            if (r1 == 0) goto L_0x031b
            r12.OooOo00(r2)
            oOOO0O0O.o00OoO.Oooo0O0 r1 = r12.mLayoutState
            r12.OyIbF7L6XB(r13, r1, r14)
            r12.OooOo00(r4)
            oOOO0O0O.o00OoO.Oooo0O0 r1 = r12.mLayoutState
            int r2 = r0.HISPj7KHQ7
            int r5 = r1.DxDJysLV5r
            int r2 = r2 + r5
            r1.eyd3OXAZgV = r2
            r12.OyIbF7L6XB(r13, r1, r14)
            goto L_0x0332
        L_0x031b:
            r12.OooOo00(r4)
            oOOO0O0O.o00OoO.Oooo0O0 r1 = r12.mLayoutState
            r12.OyIbF7L6XB(r13, r1, r14)
            r12.OooOo00(r2)
            oOOO0O0O.o00OoO.Oooo0O0 r1 = r12.mLayoutState
            int r2 = r0.HISPj7KHQ7
            int r5 = r1.DxDJysLV5r
            int r2 = r2 + r5
            r1.eyd3OXAZgV = r2
            r12.OyIbF7L6XB(r13, r1, r14)
        L_0x0332:
            oOOO0O0O.o00OoO.OoooOO0 r1 = r12.eyd3OXAZgV
            int r1 = r1.OyIbF7L6XB()
            r2 = 1073741824(0x40000000, float:2.0)
            if (r1 != r2) goto L_0x033e
            goto L_0x03dd
        L_0x033e:
            int r1 = r12.getChildCount()
            r2 = 0
            r5 = r3
        L_0x0344:
            if (r5 >= r1) goto L_0x0366
            android.view.View r7 = r12.getChildAt(r5)
            oOOO0O0O.o00OoO.OoooOO0 r8 = r12.eyd3OXAZgV
            int r8 = r8.eyd3OXAZgV(r7)
            float r8 = (float) r8
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 >= 0) goto L_0x0356
            goto L_0x0363
        L_0x0356:
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            oOOO0O0O.o00OoO.o000OOo r7 = (oOOO0O0O.o00OoO.o000OOo) r7
            r7.getClass()
            float r2 = java.lang.Math.max(r2, r8)
        L_0x0363:
            int r5 = r5 + 1
            goto L_0x0344
        L_0x0366:
            int r5 = r12.mSizePerSpan
            int r7 = r12.mSpanCount
            float r7 = (float) r7
            float r2 = r2 * r7
            int r2 = java.lang.Math.round(r2)
            oOOO0O0O.o00OoO.OoooOO0 r7 = r12.eyd3OXAZgV
            int r7 = r7.OyIbF7L6XB()
            if (r7 != r6) goto L_0x0382
            oOOO0O0O.o00OoO.OoooOO0 r6 = r12.eyd3OXAZgV
            int r6 = r6.OooO0OO()
            int r2 = java.lang.Math.min(r2, r6)
        L_0x0382:
            int r6 = r12.mSpanCount
            int r6 = r2 / r6
            r12.mSizePerSpan = r6
            oOOO0O0O.o00OoO.OoooOO0 r6 = r12.eyd3OXAZgV
            int r6 = r6.OyIbF7L6XB()
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r6)
            r12.mFullSizeSpec = r2
            int r2 = r12.mSizePerSpan
            if (r2 != r5) goto L_0x0399
            goto L_0x03dd
        L_0x0399:
            r2 = r3
        L_0x039a:
            if (r2 >= r1) goto L_0x03dd
            android.view.View r6 = r12.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            oOOO0O0O.o00OoO.o000OOo r7 = (oOOO0O0O.o00OoO.o000OOo) r7
            r7.getClass()
            boolean r8 = r12.isLayoutRTL()
            if (r8 == 0) goto L_0x03c5
            int r8 = r12.mOrientation
            if (r8 != r4) goto L_0x03c5
            int r8 = r12.mSpanCount
            int r8 = r8 - r4
            oOOO0O0O.o00OoO.o000000 r7 = r7.BsUTWEAMAI
            int r7 = r7.BsUTWEAMAI
            int r8 = r8 - r7
            int r7 = -r8
            int r8 = r12.mSizePerSpan
            int r8 = r8 * r7
            int r7 = r7 * r5
            int r8 = r8 - r7
            r6.offsetLeftAndRight(r8)
            goto L_0x03da
        L_0x03c5:
            oOOO0O0O.o00OoO.o000000 r7 = r7.BsUTWEAMAI
            int r7 = r7.BsUTWEAMAI
            int r8 = r12.mSizePerSpan
            int r8 = r8 * r7
            int r7 = r7 * r5
            int r9 = r12.mOrientation
            if (r9 != r4) goto L_0x03d6
            int r8 = r8 - r7
            r6.offsetLeftAndRight(r8)
            goto L_0x03da
        L_0x03d6:
            int r8 = r8 - r7
            r6.offsetTopAndBottom(r8)
        L_0x03da:
            int r2 = r2 + 1
            goto L_0x039a
        L_0x03dd:
            int r1 = r12.getChildCount()
            if (r1 <= 0) goto L_0x03f4
            boolean r1 = r12.BsUTWEAMAI
            if (r1 == 0) goto L_0x03ee
            r12.OooO0OO(r13, r14, r4)
            r12.OooO0Oo(r13, r14, r3)
            goto L_0x03f4
        L_0x03ee:
            r12.OooO0Oo(r13, r14, r4)
            r12.OooO0OO(r13, r14, r3)
        L_0x03f4:
            if (r15 == 0) goto L_0x041a
            boolean r15 = r14.cWbN6pumKk
            if (r15 != 0) goto L_0x041a
            int r15 = r12.mGapStrategy
            if (r15 == 0) goto L_0x041a
            int r15 = r12.getChildCount()
            if (r15 <= 0) goto L_0x041a
            boolean r15 = r12.mLaidOutInvalidFullSpan
            if (r15 != 0) goto L_0x040e
            android.view.View r15 = r12.OooOO0O()
            if (r15 == 0) goto L_0x041a
        L_0x040e:
            java.lang.Runnable r15 = r12.mCheckForGapsRunnable
            r12.removeCallbacks(r15)
            boolean r15 = r12.BsUTWEAMAI()
            if (r15 == 0) goto L_0x041a
            goto L_0x041b
        L_0x041a:
            r4 = r3
        L_0x041b:
            boolean r15 = r14.cWbN6pumKk
            if (r15 == 0) goto L_0x0424
            oOOO0O0O.o00OoO.o0O0O00 r15 = r12.mAnchorInfo
            r15.HISPj7KHQ7()
        L_0x0424:
            boolean r15 = r0.eyd3OXAZgV
            r12.mLastLayoutFromEnd = r15
            boolean r15 = r12.isLayoutRTL()
            r12.mLastLayoutRTL = r15
            if (r4 == 0) goto L_0x0438
            oOOO0O0O.o00OoO.o0O0O00 r15 = r12.mAnchorInfo
            r15.HISPj7KHQ7()
            r12.OooOOO0(r13, r14, r3)
        L_0x0438:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.OooOOO0(androidx.recyclerview.widget.OooO0o, oOOO0O0O.o00OoO.o00o0O, boolean):void");
    }

    public final void OooOOOO(int i, C2448o00o0O o00o0o) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = OooO0o();
            i2 = 1;
        } else {
            i3 = OooO0o0();
            i2 = -1;
        }
        this.mLayoutState.HISPj7KHQ7 = true;
        OooOo0(i3, o00o0o);
        OooOo00(i2);
        C2414Oooo0O0 oooo0O0 = this.mLayoutState;
        oooo0O0.eyd3OXAZgV = i3 + oooo0O0.DxDJysLV5r;
        oooo0O0.Wja3o2vx62 = Math.abs(i);
    }

    public final void OooOOOo(OooO0o oooO0o, C2414Oooo0O0 oooo0O0) {
        if (oooo0O0.HISPj7KHQ7 && !oooo0O0.OyIbF7L6XB) {
            if (oooo0O0.Wja3o2vx62 != 0) {
                int i = 1;
                if (oooo0O0.BsUTWEAMAI == -1) {
                    int i2 = oooo0O0.R7N8DF4OVS;
                    int SJowARcXwM2 = this.HISPj7KHQ7[0].SJowARcXwM(i2);
                    while (i < this.mSpanCount) {
                        int SJowARcXwM3 = this.HISPj7KHQ7[i].SJowARcXwM(i2);
                        if (SJowARcXwM3 > SJowARcXwM2) {
                            SJowARcXwM2 = SJowARcXwM3;
                        }
                        i++;
                    }
                    int i3 = i2 - SJowARcXwM2;
                    OooOOo0(i3 < 0 ? oooo0O0.cWbN6pumKk : oooo0O0.cWbN6pumKk - Math.min(i3, oooo0O0.Wja3o2vx62), oooO0o);
                    return;
                }
                int i4 = oooo0O0.cWbN6pumKk;
                int R7N8DF4OVS2 = this.HISPj7KHQ7[0].R7N8DF4OVS(i4);
                while (i < this.mSpanCount) {
                    int R7N8DF4OVS3 = this.HISPj7KHQ7[i].R7N8DF4OVS(i4);
                    if (R7N8DF4OVS3 < R7N8DF4OVS2) {
                        R7N8DF4OVS2 = R7N8DF4OVS3;
                    }
                    i++;
                }
                int i5 = R7N8DF4OVS2 - oooo0O0.cWbN6pumKk;
                OooOOo(i5 < 0 ? oooo0O0.R7N8DF4OVS : Math.min(i5, oooo0O0.Wja3o2vx62) + oooo0O0.R7N8DF4OVS, oooO0o);
            } else if (oooo0O0.BsUTWEAMAI == -1) {
                OooOOo0(oooo0O0.cWbN6pumKk, oooO0o);
            } else {
                OooOOo(oooo0O0.R7N8DF4OVS, oooO0o);
            }
        }
    }

    public final void OooOOo(int i, OooO0o oooO0o) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.Wja3o2vx62.Wja3o2vx62(childAt) <= i && this.Wja3o2vx62.OooO0o0(childAt) <= i) {
                o000OOo o000ooo = (o000OOo) childAt.getLayoutParams();
                o000ooo.getClass();
                if (o000ooo.BsUTWEAMAI.HISPj7KHQ7.size() != 1) {
                    o000000 o000000 = o000ooo.BsUTWEAMAI;
                    ArrayList arrayList = o000000.HISPj7KHQ7;
                    View view = (View) arrayList.remove(0);
                    o000OOo o000ooo2 = (o000OOo) view.getLayoutParams();
                    o000ooo2.BsUTWEAMAI = null;
                    if (arrayList.size() == 0) {
                        o000000.eyd3OXAZgV = Integer.MIN_VALUE;
                    }
                    if (o000ooo2.HISPj7KHQ7.isRemoved() || o000ooo2.HISPj7KHQ7.isUpdated()) {
                        o000000.DxDJysLV5r -= o000000.R7N8DF4OVS.Wja3o2vx62.eyd3OXAZgV(view);
                    }
                    o000000.Wja3o2vx62 = Integer.MIN_VALUE;
                    removeAndRecycleView(childAt, oooO0o);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void OooOOo0(int i, OooO0o oooO0o) {
        int childCount = getChildCount() - 1;
        while (childCount >= 0) {
            View childAt = getChildAt(childCount);
            if (this.Wja3o2vx62.BsUTWEAMAI(childAt) >= i && this.Wja3o2vx62.OooO0o(childAt) >= i) {
                o000OOo o000ooo = (o000OOo) childAt.getLayoutParams();
                o000ooo.getClass();
                if (o000ooo.BsUTWEAMAI.HISPj7KHQ7.size() != 1) {
                    o000000 o000000 = o000ooo.BsUTWEAMAI;
                    ArrayList arrayList = o000000.HISPj7KHQ7;
                    int size = arrayList.size();
                    View view = (View) arrayList.remove(size - 1);
                    o000OOo o000ooo2 = (o000OOo) view.getLayoutParams();
                    o000ooo2.BsUTWEAMAI = null;
                    if (o000ooo2.HISPj7KHQ7.isRemoved() || o000ooo2.HISPj7KHQ7.isUpdated()) {
                        o000000.DxDJysLV5r -= o000000.R7N8DF4OVS.Wja3o2vx62.eyd3OXAZgV(view);
                    }
                    if (size == 1) {
                        o000000.Wja3o2vx62 = Integer.MIN_VALUE;
                    }
                    o000000.eyd3OXAZgV = Integer.MIN_VALUE;
                    removeAndRecycleView(childAt, oooO0o);
                    childCount--;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void OooOOoo() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.BsUTWEAMAI = this.DxDJysLV5r;
        } else {
            this.BsUTWEAMAI = !this.DxDJysLV5r;
        }
    }

    public final void OooOo0(int i, C2448o00o0O o00o0o) {
        int i2;
        int i3;
        int i4;
        C2414Oooo0O0 oooo0O0 = this.mLayoutState;
        boolean z = false;
        oooo0O0.Wja3o2vx62 = 0;
        oooo0O0.eyd3OXAZgV = i;
        if (!isSmoothScrolling() || (i4 = o00o0o.HISPj7KHQ7) == -1) {
            i3 = 0;
            i2 = 0;
        } else {
            if (this.BsUTWEAMAI == (i4 < i)) {
                i3 = this.Wja3o2vx62.OooO0OO();
                i2 = 0;
            } else {
                i2 = this.Wja3o2vx62.OooO0OO();
                i3 = 0;
            }
        }
        if (getClipToPadding()) {
            this.mLayoutState.R7N8DF4OVS = this.Wja3o2vx62.OooO0O0() - i2;
            this.mLayoutState.cWbN6pumKk = this.Wja3o2vx62.cWbN6pumKk() + i3;
        } else {
            this.mLayoutState.cWbN6pumKk = this.Wja3o2vx62.R7N8DF4OVS() + i3;
            this.mLayoutState.R7N8DF4OVS = -i2;
        }
        C2414Oooo0O0 oooo0O02 = this.mLayoutState;
        oooo0O02.SJowARcXwM = false;
        oooo0O02.HISPj7KHQ7 = true;
        if (this.Wja3o2vx62.OyIbF7L6XB() == 0 && this.Wja3o2vx62.R7N8DF4OVS() == 0) {
            z = true;
        }
        oooo0O02.OyIbF7L6XB = z;
    }

    public final void OooOo00(int i) {
        C2414Oooo0O0 oooo0O0 = this.mLayoutState;
        oooo0O0.BsUTWEAMAI = i;
        int i2 = 1;
        if (this.BsUTWEAMAI != (i == -1)) {
            i2 = -1;
        }
        oooo0O0.DxDJysLV5r = i2;
    }

    public final void OooOo0O(o000000 o000000, int i, int i2) {
        int i3 = o000000.DxDJysLV5r;
        int i4 = o000000.BsUTWEAMAI;
        if (i == -1) {
            int i5 = o000000.Wja3o2vx62;
            if (i5 == Integer.MIN_VALUE) {
                View view = (View) o000000.HISPj7KHQ7.get(0);
                o000000.Wja3o2vx62 = o000000.R7N8DF4OVS.Wja3o2vx62.BsUTWEAMAI(view);
                ((o000OOo) view.getLayoutParams()).getClass();
                i5 = o000000.Wja3o2vx62;
            }
            if (i5 + i3 <= i2) {
                this.mRemainingSpans.set(i4, false);
                return;
            }
            return;
        }
        int i6 = o000000.eyd3OXAZgV;
        if (i6 == Integer.MIN_VALUE) {
            o000000.HISPj7KHQ7();
            i6 = o000000.eyd3OXAZgV;
        }
        if (i6 - i3 >= i2) {
            this.mRemainingSpans.set(i4, false);
        }
    }

    public final int OyIbF7L6XB(OooO0o oooO0o, C2414Oooo0O0 oooo0O0, C2448o00o0O o00o0o) {
        int i;
        o000000 o000000;
        boolean z;
        int i2;
        int i3;
        int OooO0O0;
        int eyd3OXAZgV2;
        int i4;
        int i5;
        int i6;
        OooO0o oooO0o2 = oooO0o;
        C2414Oooo0O0 oooo0O02 = oooo0O0;
        int i7 = 0;
        int i8 = 1;
        this.mRemainingSpans.set(0, this.mSpanCount, true);
        if (this.mLayoutState.OyIbF7L6XB) {
            i = oooo0O02.BsUTWEAMAI == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = oooo0O02.BsUTWEAMAI == 1 ? oooo0O02.cWbN6pumKk + oooo0O02.Wja3o2vx62 : oooo0O02.R7N8DF4OVS - oooo0O02.Wja3o2vx62;
        }
        int i9 = oooo0O02.BsUTWEAMAI;
        for (int i10 = 0; i10 < this.mSpanCount; i10++) {
            if (!this.HISPj7KHQ7[i10].HISPj7KHQ7.isEmpty()) {
                OooOo0O(this.HISPj7KHQ7[i10], i9, i);
            }
        }
        int cWbN6pumKk2 = this.BsUTWEAMAI ? this.Wja3o2vx62.cWbN6pumKk() : this.Wja3o2vx62.OooO0O0();
        boolean z2 = false;
        while (true) {
            int i11 = oooo0O02.eyd3OXAZgV;
            int i12 = -1;
            if (((i11 < 0 || i11 >= o00o0o.Wja3o2vx62()) ? i7 : i8) == 0 || (!this.mLayoutState.OyIbF7L6XB && this.mRemainingSpans.isEmpty())) {
                int i13 = i7;
            } else {
                View view = oooO0o2.OooO0o0(oooo0O02.eyd3OXAZgV, Long.MAX_VALUE).itemView;
                oooo0O02.eyd3OXAZgV += oooo0O02.DxDJysLV5r;
                o000OOo o000ooo = (o000OOo) view.getLayoutParams();
                int layoutPosition = o000ooo.HISPj7KHQ7.getLayoutPosition();
                C0373OooOOOo oooOOOo = this.SJowARcXwM;
                int[] iArr = oooOOOo.HISPj7KHQ7;
                int i14 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
                if (i14 == -1) {
                    if (OooOOO(oooo0O02.BsUTWEAMAI)) {
                        i5 = this.mSpanCount - i8;
                        i6 = -1;
                    } else {
                        i12 = this.mSpanCount;
                        i5 = i7;
                        i6 = i8;
                    }
                    o000000 o0000002 = null;
                    if (oooo0O02.BsUTWEAMAI == i8) {
                        int OooO0O02 = this.Wja3o2vx62.OooO0O0();
                        int i15 = Integer.MAX_VALUE;
                        while (i5 != i12) {
                            o000000 o0000003 = this.HISPj7KHQ7[i5];
                            int R7N8DF4OVS2 = o0000003.R7N8DF4OVS(OooO0O02);
                            if (R7N8DF4OVS2 < i15) {
                                o0000002 = o0000003;
                                i15 = R7N8DF4OVS2;
                            }
                            i5 += i6;
                        }
                    } else {
                        int cWbN6pumKk3 = this.Wja3o2vx62.cWbN6pumKk();
                        int i16 = Integer.MIN_VALUE;
                        while (i5 != i12) {
                            o000000 o0000004 = this.HISPj7KHQ7[i5];
                            int SJowARcXwM2 = o0000004.SJowARcXwM(cWbN6pumKk3);
                            if (SJowARcXwM2 > i16) {
                                o0000002 = o0000004;
                                i16 = SJowARcXwM2;
                            }
                            i5 += i6;
                        }
                    }
                    o000000 = o0000002;
                    oooOOOo.Wja3o2vx62(layoutPosition);
                    oooOOOo.HISPj7KHQ7[layoutPosition] = o000000.BsUTWEAMAI;
                } else {
                    o000000 = this.HISPj7KHQ7[i14];
                }
                o000000 o0000005 = o000000;
                o000ooo.BsUTWEAMAI = o0000005;
                if (oooo0O02.BsUTWEAMAI == 1) {
                    addView(view);
                    z = false;
                } else {
                    z = false;
                    addView(view, 0);
                }
                if (this.mOrientation == 1) {
                    OooOO0o(C0369OooO0o0.getChildMeasureSpec(this.mSizePerSpan, getWidthMode(), z ? 1 : 0, o000ooo.width, z), view, C0369OooO0o0.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop(), o000ooo.height, true));
                } else {
                    OooOO0o(C0369OooO0o0.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft(), o000ooo.width, true), view, C0369OooO0o0.getChildMeasureSpec(this.mSizePerSpan, getHeightMode(), 0, o000ooo.height, false));
                }
                if (oooo0O02.BsUTWEAMAI == 1) {
                    int R7N8DF4OVS3 = o0000005.R7N8DF4OVS(cWbN6pumKk2);
                    i3 = R7N8DF4OVS3;
                    i2 = this.Wja3o2vx62.eyd3OXAZgV(view) + R7N8DF4OVS3;
                } else {
                    int SJowARcXwM3 = o0000005.SJowARcXwM(cWbN6pumKk2);
                    i2 = SJowARcXwM3;
                    i3 = SJowARcXwM3 - this.Wja3o2vx62.eyd3OXAZgV(view);
                }
                if (oooo0O02.BsUTWEAMAI == 1) {
                    o000000 o0000006 = o000ooo.BsUTWEAMAI;
                    o0000006.getClass();
                    o000OOo o000ooo2 = (o000OOo) view.getLayoutParams();
                    o000ooo2.BsUTWEAMAI = o0000006;
                    ArrayList arrayList = o0000006.HISPj7KHQ7;
                    arrayList.add(view);
                    o0000006.eyd3OXAZgV = Integer.MIN_VALUE;
                    if (arrayList.size() == 1) {
                        o0000006.Wja3o2vx62 = Integer.MIN_VALUE;
                    }
                    if (o000ooo2.HISPj7KHQ7.isRemoved() || o000ooo2.HISPj7KHQ7.isUpdated()) {
                        o0000006.DxDJysLV5r = o0000006.R7N8DF4OVS.Wja3o2vx62.eyd3OXAZgV(view) + o0000006.DxDJysLV5r;
                    }
                } else {
                    o000000 o0000007 = o000ooo.BsUTWEAMAI;
                    o0000007.getClass();
                    o000OOo o000ooo3 = (o000OOo) view.getLayoutParams();
                    o000ooo3.BsUTWEAMAI = o0000007;
                    ArrayList arrayList2 = o0000007.HISPj7KHQ7;
                    arrayList2.add(0, view);
                    o0000007.Wja3o2vx62 = Integer.MIN_VALUE;
                    if (arrayList2.size() == 1) {
                        o0000007.eyd3OXAZgV = Integer.MIN_VALUE;
                    }
                    if (o000ooo3.HISPj7KHQ7.isRemoved() || o000ooo3.HISPj7KHQ7.isUpdated()) {
                        o0000007.DxDJysLV5r = o0000007.R7N8DF4OVS.Wja3o2vx62.eyd3OXAZgV(view) + o0000007.DxDJysLV5r;
                    }
                }
                if (!isLayoutRTL() || this.mOrientation != 1) {
                    OooO0O0 = this.eyd3OXAZgV.OooO0O0() + (o0000005.BsUTWEAMAI * this.mSizePerSpan);
                    eyd3OXAZgV2 = this.eyd3OXAZgV.eyd3OXAZgV(view) + OooO0O0;
                } else {
                    eyd3OXAZgV2 = this.eyd3OXAZgV.cWbN6pumKk() - (((this.mSpanCount - 1) - o0000005.BsUTWEAMAI) * this.mSizePerSpan);
                    OooO0O0 = eyd3OXAZgV2 - this.eyd3OXAZgV.eyd3OXAZgV(view);
                }
                int i17 = eyd3OXAZgV2;
                int i18 = OooO0O0;
                if (this.mOrientation == 1) {
                    layoutDecoratedWithMargins(view, i18, i3, i17, i2);
                } else {
                    layoutDecoratedWithMargins(view, i3, i18, i2, i17);
                }
                OooOo0O(o0000005, this.mLayoutState.BsUTWEAMAI, i);
                OooOOOo(oooO0o2, this.mLayoutState);
                if (!this.mLayoutState.SJowARcXwM || !view.hasFocusable()) {
                    i4 = 0;
                } else {
                    i4 = 0;
                    this.mRemainingSpans.set(o0000005.BsUTWEAMAI, false);
                }
                i7 = i4;
                z2 = true;
                i8 = 1;
            }
        }
        int i132 = i7;
        if (!z2) {
            OooOOOo(oooO0o2, this.mLayoutState);
        }
        int OooO0O03 = this.mLayoutState.BsUTWEAMAI == -1 ? this.Wja3o2vx62.OooO0O0() - OooO0oo(this.Wja3o2vx62.OooO0O0()) : OooO0oO(this.Wja3o2vx62.cWbN6pumKk()) - this.Wja3o2vx62.cWbN6pumKk();
        return OooO0O03 > 0 ? Math.min(oooo0O02.Wja3o2vx62, OooO0O03) : i132;
    }

    public final int R7N8DF4OVS(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C3607eyd3OXAZgV.OooO(o00o0o, this.Wja3o2vx62, OooO0O0(!this.mSmoothScrollbarEnabled), OooO00o(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled);
    }

    public final int SJowARcXwM(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C3607eyd3OXAZgV.OooOO0O(o00o0o, this.Wja3o2vx62, OooO0O0(!this.mSmoothScrollbarEnabled), OooO00o(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled);
    }

    public final void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final int cWbN6pumKk(C2448o00o0O o00o0o) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C3607eyd3OXAZgV.OooOO0(o00o0o, this.Wja3o2vx62, OooO0O0(!this.mSmoothScrollbarEnabled), OooO00o(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled, this.BsUTWEAMAI);
    }

    public final boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    public final boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    public final boolean checkLayoutParams(C2435Oooooo oooooo) {
        return oooooo instanceof o000OOo;
    }

    public final void collectAdjacentPrefetchPositions(int i, int i2, C2448o00o0O o00o0o, C2434OooooOo oooooOo) {
        int R7N8DF4OVS2;
        int i3;
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            OooOOOO(i, o00o0o);
            int[] iArr = this.mPrefetchDistances;
            if (iArr == null || iArr.length < this.mSpanCount) {
                this.mPrefetchDistances = new int[this.mSpanCount];
            }
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < this.mSpanCount; i6++) {
                C2414Oooo0O0 oooo0O0 = this.mLayoutState;
                if (oooo0O0.DxDJysLV5r == -1) {
                    R7N8DF4OVS2 = oooo0O0.R7N8DF4OVS;
                    i3 = this.HISPj7KHQ7[i6].SJowARcXwM(R7N8DF4OVS2);
                } else {
                    R7N8DF4OVS2 = this.HISPj7KHQ7[i6].R7N8DF4OVS(oooo0O0.cWbN6pumKk);
                    i3 = this.mLayoutState.cWbN6pumKk;
                }
                int i7 = R7N8DF4OVS2 - i3;
                if (i7 >= 0) {
                    this.mPrefetchDistances[i5] = i7;
                    i5++;
                }
            }
            Arrays.sort(this.mPrefetchDistances, 0, i5);
            while (i4 < i5) {
                int i8 = this.mLayoutState.eyd3OXAZgV;
                if (i8 >= 0 && i8 < o00o0o.Wja3o2vx62()) {
                    ((BsUTWEAMAI) oooooOo).HISPj7KHQ7(this.mLayoutState.eyd3OXAZgV, this.mPrefetchDistances[i4]);
                    C2414Oooo0O0 oooo0O02 = this.mLayoutState;
                    oooo0O02.eyd3OXAZgV += oooo0O02.DxDJysLV5r;
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final int computeHorizontalScrollExtent(C2448o00o0O o00o0o) {
        return R7N8DF4OVS(o00o0o);
    }

    public final int computeHorizontalScrollOffset(C2448o00o0O o00o0o) {
        return cWbN6pumKk(o00o0o);
    }

    public final int computeHorizontalScrollRange(C2448o00o0O o00o0o) {
        return SJowARcXwM(o00o0o);
    }

    public final PointF computeScrollVectorForPosition(int i) {
        int DxDJysLV5r2 = DxDJysLV5r(i);
        PointF pointF = new PointF();
        if (DxDJysLV5r2 == 0) {
            return null;
        }
        if (this.mOrientation == 0) {
            pointF.x = (float) DxDJysLV5r2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = (float) DxDJysLV5r2;
        }
        return pointF;
    }

    public final int computeVerticalScrollExtent(C2448o00o0O o00o0o) {
        return R7N8DF4OVS(o00o0o);
    }

    public final int computeVerticalScrollOffset(C2448o00o0O o00o0o) {
        return cWbN6pumKk(o00o0o);
    }

    public final int computeVerticalScrollRange(C2448o00o0O o00o0o) {
        return SJowARcXwM(o00o0o);
    }

    public final C2435Oooooo generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new C2435Oooooo(-2, -1) : new C2435Oooooo(-1, -2);
    }

    public final C2435Oooooo generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C2435Oooooo(context, attributeSet);
    }

    public final int getOrientation() {
        return this.mOrientation;
    }

    public final boolean isAutoMeasureEnabled() {
        return this.mGapStrategy != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public final void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            o000000 o000000 = this.HISPj7KHQ7[i2];
            int i3 = o000000.Wja3o2vx62;
            if (i3 != Integer.MIN_VALUE) {
                o000000.Wja3o2vx62 = i3 + i;
            }
            int i4 = o000000.eyd3OXAZgV;
            if (i4 != Integer.MIN_VALUE) {
                o000000.eyd3OXAZgV = i4 + i;
            }
        }
    }

    public final void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            o000000 o000000 = this.HISPj7KHQ7[i2];
            int i3 = o000000.Wja3o2vx62;
            if (i3 != Integer.MIN_VALUE) {
                o000000.Wja3o2vx62 = i3 + i;
            }
            int i4 = o000000.eyd3OXAZgV;
            if (i4 != Integer.MIN_VALUE) {
                o000000.eyd3OXAZgV = i4 + i;
            }
        }
    }

    public final void onAdapterChanged(OooO0OO oooO0OO, OooO0OO oooO0OO2) {
        this.SJowARcXwM.HISPj7KHQ7();
        for (int i = 0; i < this.mSpanCount; i++) {
            this.HISPj7KHQ7[i].Wja3o2vx62();
        }
    }

    public final void onDetachedFromWindow(RecyclerView recyclerView, OooO0o oooO0o) {
        onDetachedFromWindow(recyclerView);
        removeCallbacks(this.mCheckForGapsRunnable);
        for (int i = 0; i < this.mSpanCount; i++) {
            this.HISPj7KHQ7[i].Wja3o2vx62();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0039, code lost:
        if (r8.mOrientation == 1) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003e, code lost:
        if (r8.mOrientation == 0) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x004b, code lost:
        if (isLayoutRTL() == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0058, code lost:
        if (isLayoutRTL() == false) goto L_0x004d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x005d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onFocusSearchFailed(android.view.View r9, int r10, androidx.recyclerview.widget.OooO0o r11, oOOO0O0O.o00OoO.C2448o00o0O r12) {
        /*
            r8 = this;
            int r0 = r8.getChildCount()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            android.view.View r9 = r8.findContainingItemView(r9)
            if (r9 != 0) goto L_0x000f
            return r1
        L_0x000f:
            r8.OooOOoo()
            r0 = 1
            r2 = -1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == r0) goto L_0x004f
            r4 = 2
            if (r10 == r4) goto L_0x0041
            r4 = 17
            if (r10 == r4) goto L_0x003c
            r4 = 33
            if (r10 == r4) goto L_0x0037
            r4 = 66
            if (r10 == r4) goto L_0x0032
            r4 = 130(0x82, float:1.82E-43)
            if (r10 == r4) goto L_0x002d
        L_0x002b:
            r10 = r3
            goto L_0x005b
        L_0x002d:
            int r10 = r8.mOrientation
            if (r10 != r0) goto L_0x002b
            goto L_0x0045
        L_0x0032:
            int r10 = r8.mOrientation
            if (r10 != 0) goto L_0x002b
            goto L_0x0045
        L_0x0037:
            int r10 = r8.mOrientation
            if (r10 != r0) goto L_0x002b
            goto L_0x004d
        L_0x003c:
            int r10 = r8.mOrientation
            if (r10 != 0) goto L_0x002b
            goto L_0x004d
        L_0x0041:
            int r10 = r8.mOrientation
            if (r10 != r0) goto L_0x0047
        L_0x0045:
            r10 = r0
            goto L_0x005b
        L_0x0047:
            boolean r10 = r8.isLayoutRTL()
            if (r10 == 0) goto L_0x0045
        L_0x004d:
            r10 = r2
            goto L_0x005b
        L_0x004f:
            int r10 = r8.mOrientation
            if (r10 != r0) goto L_0x0054
            goto L_0x004d
        L_0x0054:
            boolean r10 = r8.isLayoutRTL()
            if (r10 == 0) goto L_0x004d
            goto L_0x0045
        L_0x005b:
            if (r10 != r3) goto L_0x005e
            return r1
        L_0x005e:
            android.view.ViewGroup$LayoutParams r3 = r9.getLayoutParams()
            oOOO0O0O.o00OoO.o000OOo r3 = (oOOO0O0O.o00OoO.o000OOo) r3
            r3.getClass()
            oOOO0O0O.o00OoO.o000000 r3 = r3.BsUTWEAMAI
            if (r10 != r0) goto L_0x0070
            int r4 = r8.OooO0o()
            goto L_0x0074
        L_0x0070:
            int r4 = r8.OooO0o0()
        L_0x0074:
            r8.OooOo0(r4, r12)
            r8.OooOo00(r10)
            oOOO0O0O.o00OoO.Oooo0O0 r5 = r8.mLayoutState
            int r6 = r5.DxDJysLV5r
            int r6 = r6 + r4
            r5.eyd3OXAZgV = r6
            oOOO0O0O.o00OoO.OoooOO0 r6 = r8.Wja3o2vx62
            int r6 = r6.OooO0OO()
            float r6 = (float) r6
            r7 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r6 = r6 * r7
            int r6 = (int) r6
            r5.Wja3o2vx62 = r6
            oOOO0O0O.o00OoO.Oooo0O0 r5 = r8.mLayoutState
            r5.SJowARcXwM = r0
            r6 = 0
            r5.HISPj7KHQ7 = r6
            r8.OyIbF7L6XB(r11, r5, r12)
            boolean r11 = r8.BsUTWEAMAI
            r8.mLastLayoutFromEnd = r11
            android.view.View r11 = r3.cWbN6pumKk(r4, r10)
            if (r11 == 0) goto L_0x00a6
            if (r11 == r9) goto L_0x00a6
            return r11
        L_0x00a6:
            boolean r11 = r8.OooOOO(r10)
            if (r11 == 0) goto L_0x00c1
            int r11 = r8.mSpanCount
            int r11 = r11 - r0
        L_0x00af:
            if (r11 < 0) goto L_0x00d6
            oOOO0O0O.o00OoO.o000000[] r12 = r8.HISPj7KHQ7
            r12 = r12[r11]
            android.view.View r12 = r12.cWbN6pumKk(r4, r10)
            if (r12 == 0) goto L_0x00be
            if (r12 == r9) goto L_0x00be
            return r12
        L_0x00be:
            int r11 = r11 + -1
            goto L_0x00af
        L_0x00c1:
            r11 = r6
        L_0x00c2:
            int r12 = r8.mSpanCount
            if (r11 >= r12) goto L_0x00d6
            oOOO0O0O.o00OoO.o000000[] r12 = r8.HISPj7KHQ7
            r12 = r12[r11]
            android.view.View r12 = r12.cWbN6pumKk(r4, r10)
            if (r12 == 0) goto L_0x00d3
            if (r12 == r9) goto L_0x00d3
            return r12
        L_0x00d3:
            int r11 = r11 + 1
            goto L_0x00c2
        L_0x00d6:
            boolean r11 = r8.DxDJysLV5r
            r11 = r11 ^ r0
            if (r10 != r2) goto L_0x00dd
            r12 = r0
            goto L_0x00de
        L_0x00dd:
            r12 = r6
        L_0x00de:
            if (r11 != r12) goto L_0x00e2
            r11 = r0
            goto L_0x00e3
        L_0x00e2:
            r11 = r6
        L_0x00e3:
            if (r11 == 0) goto L_0x00ea
            int r12 = r3.eyd3OXAZgV()
            goto L_0x00ee
        L_0x00ea:
            int r12 = r3.DxDJysLV5r()
        L_0x00ee:
            android.view.View r12 = r8.findViewByPosition(r12)
            if (r12 == 0) goto L_0x00f7
            if (r12 == r9) goto L_0x00f7
            return r12
        L_0x00f7:
            boolean r10 = r8.OooOOO(r10)
            if (r10 == 0) goto L_0x0126
            int r10 = r8.mSpanCount
            int r10 = r10 - r0
        L_0x0100:
            if (r10 < 0) goto L_0x0149
            int r12 = r3.BsUTWEAMAI
            if (r10 != r12) goto L_0x0107
            goto L_0x0123
        L_0x0107:
            if (r11 == 0) goto L_0x0112
            oOOO0O0O.o00OoO.o000000[] r12 = r8.HISPj7KHQ7
            r12 = r12[r10]
            int r12 = r12.eyd3OXAZgV()
            goto L_0x011a
        L_0x0112:
            oOOO0O0O.o00OoO.o000000[] r12 = r8.HISPj7KHQ7
            r12 = r12[r10]
            int r12 = r12.DxDJysLV5r()
        L_0x011a:
            android.view.View r12 = r8.findViewByPosition(r12)
            if (r12 == 0) goto L_0x0123
            if (r12 == r9) goto L_0x0123
            return r12
        L_0x0123:
            int r10 = r10 + -1
            goto L_0x0100
        L_0x0126:
            int r10 = r8.mSpanCount
            if (r6 >= r10) goto L_0x0149
            if (r11 == 0) goto L_0x0135
            oOOO0O0O.o00OoO.o000000[] r10 = r8.HISPj7KHQ7
            r10 = r10[r6]
            int r10 = r10.eyd3OXAZgV()
            goto L_0x013d
        L_0x0135:
            oOOO0O0O.o00OoO.o000000[] r10 = r8.HISPj7KHQ7
            r10 = r10[r6]
            int r10 = r10.DxDJysLV5r()
        L_0x013d:
            android.view.View r10 = r8.findViewByPosition(r10)
            if (r10 == 0) goto L_0x0146
            if (r10 == r9) goto L_0x0146
            return r10
        L_0x0146:
            int r6 = r6 + 1
            goto L_0x0126
        L_0x0149:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.OooO0o, oOOO0O0O.o00OoO.o00o0O):android.view.View");
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View OooO0O0 = OooO0O0(false);
            View OooO00o = OooO00o(false);
            if (OooO0O0 != null && OooO00o != null) {
                int position = getPosition(OooO0O0);
                int position2 = getPosition(OooO00o);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        OooOO0(i, i2, 1);
    }

    public final void onItemsChanged(RecyclerView recyclerView) {
        this.SJowARcXwM.HISPj7KHQ7();
        requestLayout();
    }

    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        OooOO0(i, i2, 8);
    }

    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        OooOO0(i, i2, 2);
    }

    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        OooOO0(i, i2, 4);
    }

    public final void onLayoutChildren(OooO0o oooO0o, C2448o00o0O o00o0o) {
        OooOOO0(oooO0o, o00o0o, true);
    }

    public final void onLayoutCompleted(C2448o00o0O o00o0o) {
        this.R7N8DF4OVS = -1;
        this.cWbN6pumKk = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo.HISPj7KHQ7();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.R7N8DF4OVS != -1) {
                savedState.o0000OOo = null;
                savedState.o0000OOO = 0;
                savedState.o0000OO0 = -1;
                savedState.o0000OO = -1;
                savedState.o0000OOo = null;
                savedState.o0000OOO = 0;
                savedState.o0000Oo0 = 0;
                savedState.o0000Oo = null;
                savedState.o0000OoO = null;
            }
            requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, android.os.Parcelable, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v27, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, android.os.Parcelable, java.lang.Object] */
    public final Parcelable onSaveInstanceState() {
        int i;
        int OooO0O0;
        int[] iArr;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            ? obj = new Object();
            obj.o0000OOO = savedState.o0000OOO;
            obj.o0000OO0 = savedState.o0000OO0;
            obj.o0000OO = savedState.o0000OO;
            obj.o0000OOo = savedState.o0000OOo;
            obj.o0000Oo0 = savedState.o0000Oo0;
            obj.o0000Oo = savedState.o0000Oo;
            obj.o0000o0 = savedState.o0000o0;
            obj.o0000o0O = savedState.o0000o0O;
            obj.o0000o0o = savedState.o0000o0o;
            obj.o0000OoO = savedState.o0000OoO;
            return obj;
        }
        ? obj2 = new Object();
        obj2.o0000o0 = this.DxDJysLV5r;
        obj2.o0000o0O = this.mLastLayoutFromEnd;
        obj2.o0000o0o = this.mLastLayoutRTL;
        C0373OooOOOo oooOOOo = this.SJowARcXwM;
        if (oooOOOo == null || (iArr = oooOOOo.HISPj7KHQ7) == null) {
            obj2.o0000Oo0 = 0;
        } else {
            obj2.o0000Oo = iArr;
            obj2.o0000Oo0 = iArr.length;
            obj2.o0000OoO = oooOOOo.Wja3o2vx62;
        }
        int i2 = -1;
        if (getChildCount() > 0) {
            obj2.o0000OO0 = this.mLastLayoutFromEnd ? OooO0o() : OooO0o0();
            View OooO00o = this.BsUTWEAMAI ? OooO00o(true) : OooO0O0(true);
            if (OooO00o != null) {
                i2 = getPosition(OooO00o);
            }
            obj2.o0000OO = i2;
            int i3 = this.mSpanCount;
            obj2.o0000OOO = i3;
            obj2.o0000OOo = new int[i3];
            for (int i4 = 0; i4 < this.mSpanCount; i4++) {
                if (this.mLastLayoutFromEnd) {
                    i = this.HISPj7KHQ7[i4].R7N8DF4OVS(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        OooO0O0 = this.Wja3o2vx62.cWbN6pumKk();
                    } else {
                        obj2.o0000OOo[i4] = i;
                    }
                } else {
                    i = this.HISPj7KHQ7[i4].SJowARcXwM(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        OooO0O0 = this.Wja3o2vx62.OooO0O0();
                    } else {
                        obj2.o0000OOo[i4] = i;
                    }
                }
                i -= OooO0O0;
                obj2.o0000OOo[i4] = i;
            }
        } else {
            obj2.o0000OO0 = -1;
            obj2.o0000OO = -1;
            obj2.o0000OOO = 0;
        }
        return obj2;
    }

    public final void onScrollStateChanged(int i) {
        if (i == 0) {
            BsUTWEAMAI();
        }
    }

    public final int scrollBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        OooOOOO(i, o00o0o);
        int OyIbF7L6XB = OyIbF7L6XB(oooO0o, this.mLayoutState, o00o0o);
        if (this.mLayoutState.Wja3o2vx62 >= OyIbF7L6XB) {
            i = i < 0 ? -OyIbF7L6XB : OyIbF7L6XB;
        }
        this.Wja3o2vx62.OooO0oO(-i);
        this.mLastLayoutFromEnd = this.BsUTWEAMAI;
        C2414Oooo0O0 oooo0O0 = this.mLayoutState;
        oooo0O0.Wja3o2vx62 = 0;
        OooOOOo(oooO0o, oooo0O0);
        return i;
    }

    public final int scrollHorizontallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        return scrollBy(i, oooO0o, o00o0o);
    }

    public final void scrollToPosition(int i) {
        SavedState savedState = this.mPendingSavedState;
        if (!(savedState == null || savedState.o0000OO0 == i)) {
            savedState.o0000OOo = null;
            savedState.o0000OOO = 0;
            savedState.o0000OO0 = -1;
            savedState.o0000OO = -1;
        }
        this.R7N8DF4OVS = i;
        this.cWbN6pumKk = Integer.MIN_VALUE;
        requestLayout();
    }

    public final int scrollVerticallyBy(int i, OooO0o oooO0o, C2448o00o0O o00o0o) {
        return scrollBy(i, oooO0o, o00o0o);
    }

    public final void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            i4 = C0369OooO0o0.chooseSize(i2, rect.height() + paddingBottom, getMinimumHeight());
            i3 = C0369OooO0o0.chooseSize(i, (this.mSizePerSpan * this.mSpanCount) + paddingRight, getMinimumWidth());
        } else {
            i3 = C0369OooO0o0.chooseSize(i, rect.width() + paddingRight, getMinimumWidth());
            i4 = C0369OooO0o0.chooseSize(i2, (this.mSizePerSpan * this.mSpanCount) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    public final void smoothScrollToPosition(RecyclerView recyclerView, C2448o00o0O o00o0o, int i) {
        C2418Oooo0oO oooo0oO = new C2418Oooo0oO(recyclerView.getContext());
        oooo0oO.setTargetPosition(i);
        startSmoothScroll(oooo0oO);
    }

    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null;
    }

    public final C2435Oooooo generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C2435Oooooo((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C2435Oooooo(layoutParams);
    }
}
