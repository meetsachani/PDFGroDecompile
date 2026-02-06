package oOOO0O0O.o00o00Oo;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o00Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2718R7N8DF4OVS extends RecyclerView.OnScrollListener {
    private static final int NO_POSITION = -1;
    private static final int STATE_IDLE = 0;
    private static final int STATE_IN_PROGRESS_FAKE_DRAG = 4;
    private static final int STATE_IN_PROGRESS_IMMEDIATE_SCROLL = 3;
    private static final int STATE_IN_PROGRESS_MANUAL_DRAG = 1;
    private static final int STATE_IN_PROGRESS_SMOOTH_SCROLL = 2;
    private int mAdapterState;
    private C2710OooO0O0 mCallback;
    private boolean mDataSetChangeHappened;
    private boolean mDispatchSelected;
    private int mDragStartPosition;
    private boolean mFakeDragging;
    private final LinearLayoutManager mLayoutManager;
    private final RecyclerView mRecyclerView;
    private boolean mScrollHappened;
    private int mScrollState;
    private C2706BsUTWEAMAI mScrollValues = new Object();
    private int mTarget;
    private final ViewPager2 mViewPager;

    /* JADX WARNING: type inference failed for: r1v4, types: [java.lang.Object, oOOO0O0O.o00o00Oo.BsUTWEAMAI] */
    public C2718R7N8DF4OVS(ViewPager2 viewPager2) {
        this.mViewPager = viewPager2;
        C2715OooO0oO oooO0oO = viewPager2.o0000OOo;
        this.mRecyclerView = oooO0oO;
        this.mLayoutManager = (LinearLayoutManager) oooO0oO.getLayoutManager();
        SJowARcXwM();
    }

    public final boolean BsUTWEAMAI() {
        return this.mScrollState == 0;
    }

    public final boolean DxDJysLV5r() {
        return this.mFakeDragging;
    }

    public final void HISPj7KHQ7(int i) {
        if ((this.mAdapterState != 3 || this.mScrollState != 0) && this.mScrollState != i) {
            this.mScrollState = i;
            C2710OooO0O0 oooO0O0 = this.mCallback;
            if (oooO0O0 != null) {
                oooO0O0.HISPj7KHQ7(i);
            }
        }
    }

    public final void OooO00o() {
        int i;
        C2706BsUTWEAMAI bsUTWEAMAI = this.mScrollValues;
        int findFirstVisibleItemPosition = this.mLayoutManager.findFirstVisibleItemPosition();
        bsUTWEAMAI.HISPj7KHQ7 = findFirstVisibleItemPosition;
        float f = 0.0f;
        if (findFirstVisibleItemPosition == -1) {
            bsUTWEAMAI.HISPj7KHQ7 = -1;
            bsUTWEAMAI.Wja3o2vx62 = 0.0f;
            bsUTWEAMAI.eyd3OXAZgV = 0;
            return;
        }
        View findViewByPosition = this.mLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
        if (findViewByPosition == null) {
            bsUTWEAMAI.HISPj7KHQ7 = -1;
            bsUTWEAMAI.Wja3o2vx62 = 0.0f;
            bsUTWEAMAI.eyd3OXAZgV = 0;
            return;
        }
        int leftDecorationWidth = this.mLayoutManager.getLeftDecorationWidth(findViewByPosition);
        int rightDecorationWidth = this.mLayoutManager.getRightDecorationWidth(findViewByPosition);
        int topDecorationHeight = this.mLayoutManager.getTopDecorationHeight(findViewByPosition);
        int bottomDecorationHeight = this.mLayoutManager.getBottomDecorationHeight(findViewByPosition);
        ViewGroup.LayoutParams layoutParams = findViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = findViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = findViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.mLayoutManager.getOrientation() == 0) {
            i = (findViewByPosition.getLeft() - leftDecorationWidth) - this.mRecyclerView.getPaddingLeft();
            if (this.mViewPager.o0000OOO.getLayoutDirection() == 1) {
                i = -i;
            }
            height = width;
        } else {
            i = (findViewByPosition.getTop() - topDecorationHeight) - this.mRecyclerView.getPaddingTop();
        }
        int i2 = -i;
        bsUTWEAMAI.eyd3OXAZgV = i2;
        if (i2 >= 0) {
            if (height != 0) {
                f = ((float) i2) / ((float) height);
            }
            bsUTWEAMAI.Wja3o2vx62 = f;
        } else if (new C2708HISPj7KHQ7(this.mLayoutManager).Wja3o2vx62()) {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            Locale locale = Locale.US;
            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(bsUTWEAMAI.eyd3OXAZgV, "Page can only be offset by a positive amount, not by "));
        }
    }

    public final void OyIbF7L6XB(C2720Wja3o2vx62 wja3o2vx62) {
        this.mCallback = wja3o2vx62;
    }

    public final void R7N8DF4OVS() {
        this.mDataSetChangeHappened = true;
    }

    public final void SJowARcXwM() {
        this.mAdapterState = 0;
        this.mScrollState = 0;
        C2706BsUTWEAMAI bsUTWEAMAI = this.mScrollValues;
        bsUTWEAMAI.HISPj7KHQ7 = -1;
        bsUTWEAMAI.Wja3o2vx62 = 0.0f;
        bsUTWEAMAI.eyd3OXAZgV = 0;
        this.mDragStartPosition = -1;
        this.mTarget = -1;
        this.mDispatchSelected = false;
        this.mScrollHappened = false;
        this.mFakeDragging = false;
        this.mDataSetChangeHappened = false;
    }

    public final double Wja3o2vx62() {
        OooO00o();
        C2706BsUTWEAMAI bsUTWEAMAI = this.mScrollValues;
        return ((double) bsUTWEAMAI.HISPj7KHQ7) + ((double) bsUTWEAMAI.Wja3o2vx62);
    }

    public final void cWbN6pumKk(int i, boolean z) {
        C2710OooO0O0 oooO0O0;
        this.mAdapterState = z ? 2 : 3;
        boolean z2 = false;
        this.mFakeDragging = false;
        if (this.mTarget != i) {
            z2 = true;
        }
        this.mTarget = i;
        HISPj7KHQ7(2);
        if (z2 && (oooO0O0 = this.mCallback) != null) {
            oooO0O0.eyd3OXAZgV(i);
        }
    }

    public final int eyd3OXAZgV() {
        return this.mScrollState;
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        C2710OooO0O0 oooO0O0;
        C2710OooO0O0 oooO0O02;
        int i2 = this.mAdapterState;
        if (!(i2 == 1 && this.mScrollState == 1) && i == 1) {
            this.mFakeDragging = false;
            this.mAdapterState = 1;
            int i3 = this.mTarget;
            if (i3 != -1) {
                this.mDragStartPosition = i3;
                this.mTarget = -1;
            } else if (this.mDragStartPosition == -1) {
                this.mDragStartPosition = this.mLayoutManager.findFirstVisibleItemPosition();
            }
            HISPj7KHQ7(1);
            return;
        }
        if (!(i2 == 1 || i2 == 4) || i != 2) {
            if ((i2 == 1 || i2 == 4) && i == 0) {
                OooO00o();
                if (!this.mScrollHappened) {
                    int i4 = this.mScrollValues.HISPj7KHQ7;
                    if (!(i4 == -1 || (oooO0O02 = this.mCallback) == null)) {
                        oooO0O02.Wja3o2vx62(i4, 0.0f, 0);
                    }
                } else {
                    C2706BsUTWEAMAI bsUTWEAMAI = this.mScrollValues;
                    if (bsUTWEAMAI.eyd3OXAZgV == 0) {
                        int i5 = this.mDragStartPosition;
                        int i6 = bsUTWEAMAI.HISPj7KHQ7;
                        if (!(i5 == i6 || (oooO0O0 = this.mCallback) == null)) {
                            oooO0O0.eyd3OXAZgV(i6);
                        }
                    }
                }
                HISPj7KHQ7(0);
                SJowARcXwM();
            }
            if (this.mAdapterState == 2 && i == 0 && this.mDataSetChangeHappened) {
                OooO00o();
                C2706BsUTWEAMAI bsUTWEAMAI2 = this.mScrollValues;
                if (bsUTWEAMAI2.eyd3OXAZgV == 0) {
                    int i7 = this.mTarget;
                    int i8 = bsUTWEAMAI2.HISPj7KHQ7;
                    if (i7 != i8) {
                        if (i8 == -1) {
                            i8 = 0;
                        }
                        C2710OooO0O0 oooO0O03 = this.mCallback;
                        if (oooO0O03 != null) {
                            oooO0O03.eyd3OXAZgV(i8);
                        }
                    }
                    HISPj7KHQ7(0);
                    SJowARcXwM();
                }
            }
        } else if (this.mScrollHappened) {
            HISPj7KHQ7(2);
            this.mDispatchSelected = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        if ((r6 < 0) == (r4.mViewPager.o0000OOO.getLayoutDirection() == 1)) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        /*
            r4 = this;
            r5 = 1
            r4.mScrollHappened = r5
            r4.OooO00o()
            boolean r0 = r4.mDispatchSelected
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L_0x0042
            r4.mDispatchSelected = r2
            if (r7 > 0) goto L_0x0026
            if (r7 != 0) goto L_0x0030
            if (r6 >= 0) goto L_0x0016
            r6 = r5
            goto L_0x0017
        L_0x0016:
            r6 = r2
        L_0x0017:
            androidx.viewpager2.widget.ViewPager2 r7 = r4.mViewPager
            oOOO0O0O.o00o00Oo.OooO00o r7 = r7.o0000OOO
            int r7 = r7.getLayoutDirection()
            if (r7 != r5) goto L_0x0023
            r7 = r5
            goto L_0x0024
        L_0x0023:
            r7 = r2
        L_0x0024:
            if (r6 != r7) goto L_0x0030
        L_0x0026:
            oOOO0O0O.o00o00Oo.BsUTWEAMAI r6 = r4.mScrollValues
            int r7 = r6.eyd3OXAZgV
            if (r7 == 0) goto L_0x0030
            int r6 = r6.HISPj7KHQ7
            int r6 = r6 + r5
            goto L_0x0034
        L_0x0030:
            oOOO0O0O.o00o00Oo.BsUTWEAMAI r6 = r4.mScrollValues
            int r6 = r6.HISPj7KHQ7
        L_0x0034:
            r4.mTarget = r6
            int r7 = r4.mDragStartPosition
            if (r7 == r6) goto L_0x0054
            oOOO0O0O.o00o00Oo.OooO0O0 r7 = r4.mCallback
            if (r7 == 0) goto L_0x0054
            r7.eyd3OXAZgV(r6)
            goto L_0x0054
        L_0x0042:
            int r6 = r4.mAdapterState
            if (r6 != 0) goto L_0x0054
            oOOO0O0O.o00o00Oo.BsUTWEAMAI r6 = r4.mScrollValues
            int r6 = r6.HISPj7KHQ7
            if (r6 != r1) goto L_0x004d
            r6 = r2
        L_0x004d:
            oOOO0O0O.o00o00Oo.OooO0O0 r7 = r4.mCallback
            if (r7 == 0) goto L_0x0054
            r7.eyd3OXAZgV(r6)
        L_0x0054:
            oOOO0O0O.o00o00Oo.BsUTWEAMAI r6 = r4.mScrollValues
            int r7 = r6.HISPj7KHQ7
            if (r7 != r1) goto L_0x005b
            r7 = r2
        L_0x005b:
            float r0 = r6.Wja3o2vx62
            int r6 = r6.eyd3OXAZgV
            oOOO0O0O.o00o00Oo.OooO0O0 r3 = r4.mCallback
            if (r3 == 0) goto L_0x0066
            r3.Wja3o2vx62(r7, r0, r6)
        L_0x0066:
            oOOO0O0O.o00o00Oo.BsUTWEAMAI r6 = r4.mScrollValues
            int r7 = r6.HISPj7KHQ7
            int r0 = r4.mTarget
            if (r7 == r0) goto L_0x0070
            if (r0 != r1) goto L_0x007e
        L_0x0070:
            int r6 = r6.eyd3OXAZgV
            if (r6 != 0) goto L_0x007e
            int r6 = r4.mScrollState
            if (r6 == r5) goto L_0x007e
            r4.HISPj7KHQ7(r2)
            r4.SJowARcXwM()
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o00Oo.C2718R7N8DF4OVS.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
