package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o0O0.C1601R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0oOO0Oo.C5584BsUTWEAMAI;
import oOOO0O0O.oOOOOoo.C9448o00Ooo;
import oOOO0O0O.oo00oO.BsUTWEAMAI;
import oOOO0O0O.oo00oO.DxDJysLV5r;
import oOOO0O0O.oo00oO.HISPj7KHQ7;
import oOOO0O0O.oo00oO.OyIbF7L6XB;
import oOOO0O0O.oo00oO.R7N8DF4OVS;
import oOOO0O0O.oo00oO.SJowARcXwM;
import oOOO0O0O.oo00oO.cWbN6pumKk;
import oOOO0O0O.oo00oO.eyd3OXAZgV;

public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final Comparator<eyd3OXAZgV> COMPARATOR = new C9448o00Ooo(3);
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    static final int[] LAYOUT_ATTRS = {16842931};
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private static final Interpolator sInterpolator = new C1601R7N8DF4OVS(4);
    private static final OyIbF7L6XB sPositionComparator = new Object();
    private int mActivePointerId = -1;
    PagerAdapter mAdapter;
    private List<BsUTWEAMAI> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable = new Wja3o2vx62(this, 28);
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout = true;
    private float mFirstOffset = -3.4028235E38f;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private R7N8DF4OVS mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<eyd3OXAZgV> mItems = new ArrayList<>();
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset = Float.MAX_VALUE;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets = false;
    private SJowARcXwM mObserver;
    private int mOffscreenPageLimit = 1;
    private R7N8DF4OVS mOnPageChangeListener;
    private List<R7N8DF4OVS> mOnPageChangeListeners;
    private int mPageMargin;
    private cWbN6pumKk mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState = null;
    private ClassLoader mRestoredClassLoader = null;
    private int mRestoredCurItem = -1;
    private EdgeEffect mRightEdge;
    private int mScrollState = 0;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final eyd3OXAZgV mTempItem = new Object();
    private final Rect mTempRect = new Rect();
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO;
        public Parcelable o0000OOO;
        public final ClassLoader o0000OOo;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.o0000OO = parcel.readInt();
            this.o0000OOO = parcel.readParcelable(classLoader);
            this.o0000OOo = classLoader;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            return C2371HISPj7KHQ7.OooO0o0(sb, this.o0000OO, "}");
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO);
            parcel.writeParcelable(this.o0000OOO, i);
        }
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.oo00oO.eyd3OXAZgV, java.lang.Object] */
    public ViewPager(Context context) {
        super(context);
        initViewPager();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.mScrollingCacheEnabled != z) {
            this.mScrollingCacheEnabled = z;
        }
    }

    public final eyd3OXAZgV BsUTWEAMAI() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? ((float) getScrollX()) / ((float) clientWidth) : 0.0f;
        float f2 = clientWidth > 0 ? ((float) this.mPageMargin) / ((float) clientWidth) : 0.0f;
        int i2 = 0;
        boolean z = true;
        eyd3OXAZgV eyd3oxazgv = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.mItems.size()) {
            eyd3OXAZgV eyd3oxazgv2 = this.mItems.get(i2);
            if (!z && eyd3oxazgv2.Wja3o2vx62 != (i = i3 + 1)) {
                eyd3oxazgv2 = this.mTempItem;
                eyd3oxazgv2.BsUTWEAMAI = f + f3 + f2;
                eyd3oxazgv2.Wja3o2vx62 = i;
                eyd3oxazgv2.DxDJysLV5r = this.mAdapter.getPageWidth(i);
                i2--;
            }
            eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv2;
            f = eyd3oxazgv3.BsUTWEAMAI;
            float f4 = eyd3oxazgv3.DxDJysLV5r + f + f2;
            if (!z && scrollX < f) {
                return eyd3oxazgv;
            }
            if (scrollX < f4 || i2 == this.mItems.size() - 1) {
                return eyd3oxazgv3;
            }
            int i4 = eyd3oxazgv3.Wja3o2vx62;
            float f5 = eyd3oxazgv3.DxDJysLV5r;
            i2++;
            z = false;
            eyd3OXAZgV eyd3oxazgv4 = eyd3oxazgv3;
            i3 = i4;
            f3 = f5;
            eyd3oxazgv = eyd3oxazgv4;
        }
        return eyd3oxazgv;
    }

    public final Rect DxDJysLV5r(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final void HISPj7KHQ7(boolean z) {
        boolean z2 = this.mScrollState == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        cWbN6pumKk(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i = 0; i < this.mItems.size(); i++) {
            eyd3OXAZgV eyd3oxazgv = this.mItems.get(i);
            if (eyd3oxazgv.eyd3OXAZgV) {
                eyd3oxazgv.eyd3OXAZgV = false;
                z2 = true;
            }
        }
        if (!z2) {
            return;
        }
        if (z) {
            Runnable runnable = this.mEndScrollRunnable;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            postOnAnimation(runnable);
            return;
        }
        this.mEndScrollRunnable.run();
    }

    public final boolean OooO00o() {
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    public final void OooO0O0(int i, int i2, boolean z, boolean z2) {
        int i3;
        eyd3OXAZgV infoForPosition = infoForPosition(i);
        if (infoForPosition != null) {
            i3 = (int) (Math.max(this.mFirstOffset, Math.min(infoForPosition.BsUTWEAMAI, this.mLastOffset)) * ((float) getClientWidth()));
        } else {
            i3 = 0;
        }
        if (z) {
            smoothScrollTo(i3, 0, i2);
            if (z2) {
                eyd3OXAZgV(i);
                return;
            }
            return;
        }
        if (z2) {
            eyd3OXAZgV(i);
        }
        HISPj7KHQ7(false);
        scrollTo(i3, 0);
        cWbN6pumKk(i3);
    }

    public final void OooO0OO() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.mDrawingOrderedChildren.add(getChildAt(i));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    public final void OyIbF7L6XB(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.mItems.isEmpty()) {
            eyd3OXAZgV infoForPosition = infoForPosition(this.mCurItem);
            int min = (int) ((infoForPosition != null ? Math.min(infoForPosition.BsUTWEAMAI, this.mLastOffset) : 0.0f) * ((float) ((i - getPaddingLeft()) - getPaddingRight())));
            if (min != getScrollX()) {
                HISPj7KHQ7(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.mScroller.isFinished()) {
            this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((((float) getScrollX()) / ((float) (((i2 - getPaddingLeft()) - getPaddingRight()) + i4))) * ((float) (((i - getPaddingLeft()) - getPaddingRight()) + i3))), getScrollY());
        }
    }

    public final void R7N8DF4OVS(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean SJowARcXwM(float f) {
        boolean z;
        boolean z2;
        float f2 = this.mLastMotionX - f;
        this.mLastMotionX = f;
        float scrollX = ((float) getScrollX()) + f2;
        float clientWidth = (float) getClientWidth();
        float f3 = this.mFirstOffset * clientWidth;
        float f4 = this.mLastOffset * clientWidth;
        boolean z3 = false;
        eyd3OXAZgV eyd3oxazgv = this.mItems.get(0);
        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.mItems);
        if (eyd3oxazgv.Wja3o2vx62 != 0) {
            f3 = eyd3oxazgv.BsUTWEAMAI * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (eyd3oxazgv2.Wja3o2vx62 != this.mAdapter.getCount() - 1) {
            f4 = eyd3oxazgv2.BsUTWEAMAI * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.mLeftEdge.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.mRightEdge.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.mLastMotionX = (scrollX - ((float) i)) + this.mLastMotionX;
        scrollTo(i, getScrollY());
        cWbN6pumKk(i);
        return z3;
    }

    public final int Wja3o2vx62(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.mFlingDistance || Math.abs(i2) <= this.mMinimumVelocity) {
            i += (int) (f + (i >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        return this.mItems.size() > 0 ? Math.max(this.mItems.get(0).Wja3o2vx62, Math.min(i, ((eyd3OXAZgV) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.mItems)).Wja3o2vx62)) : i;
    }

    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        eyd3OXAZgV infoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.Wja3o2vx62 == this.mCurItem) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oo00oO.eyd3OXAZgV, java.lang.Object] */
    public eyd3OXAZgV addNewItem(int i, int i2) {
        ? obj = new Object();
        obj.Wja3o2vx62 = i;
        obj.HISPj7KHQ7 = this.mAdapter.instantiateItem((ViewGroup) this, i);
        obj.DxDJysLV5r = this.mAdapter.getPageWidth(i);
        if (i2 < 0 || i2 >= this.mItems.size()) {
            this.mItems.add(obj);
        } else {
            this.mItems.add(i2, obj);
        }
        return obj;
    }

    public void addOnAdapterChangeListener(BsUTWEAMAI bsUTWEAMAI) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(bsUTWEAMAI);
    }

    public void addOnPageChangeListener(R7N8DF4OVS r7n8df4ovs) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(r7n8df4ovs);
    }

    public void addTouchables(ArrayList<View> arrayList) {
        eyd3OXAZgV infoForChild;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.Wja3o2vx62 == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) layoutParams;
        boolean z = dxDJysLV5r.HISPj7KHQ7 | (view.getClass().getAnnotation(oOOO0O0O.oo00oO.Wja3o2vx62.class) != null);
        dxDJysLV5r.HISPj7KHQ7 = z;
        if (!this.mInLayout) {
            super.addView(view, i, layoutParams);
        } else if (!z) {
            dxDJysLV5r.DxDJysLV5r = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean arrowScroll(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L_0x0009
        L_0x0007:
            r0 = r1
            goto L_0x0060
        L_0x0009:
            if (r0 == 0) goto L_0x0060
            android.view.ViewParent r2 = r0.getParent()
        L_0x000f:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x001b
            if (r2 != r4) goto L_0x0016
            goto L_0x0060
        L_0x0016:
            android.view.ViewParent r2 = r2.getParent()
            goto L_0x000f
        L_0x001b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L_0x002f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0048
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x002f
        L_0x0048:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L_0x0007
        L_0x0060:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto L_0x00b0
            if (r1 == r0) goto L_0x00b0
            if (r5 != r3) goto L_0x0090
            android.graphics.Rect r2 = r4.mTempRect
            android.graphics.Rect r2 = r4.DxDJysLV5r(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.mTempRect
            android.graphics.Rect r3 = r4.DxDJysLV5r(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L_0x008b
            if (r2 < r3) goto L_0x008b
            boolean r0 = r4.pageLeft()
            goto L_0x00c7
        L_0x008b:
            boolean r0 = r1.requestFocus()
            goto L_0x00c7
        L_0x0090:
            if (r5 != r2) goto L_0x00bc
            android.graphics.Rect r2 = r4.mTempRect
            android.graphics.Rect r2 = r4.DxDJysLV5r(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.mTempRect
            android.graphics.Rect r3 = r4.DxDJysLV5r(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L_0x00ab
            if (r2 > r3) goto L_0x00ab
            boolean r0 = r4.pageRight()
            goto L_0x00c7
        L_0x00ab:
            boolean r0 = r1.requestFocus()
            goto L_0x00c7
        L_0x00b0:
            if (r5 == r3) goto L_0x00c3
            r0 = 1
            if (r5 != r0) goto L_0x00b6
            goto L_0x00c3
        L_0x00b6:
            if (r5 == r2) goto L_0x00be
            r0 = 2
            if (r5 != r0) goto L_0x00bc
            goto L_0x00be
        L_0x00bc:
            r0 = 0
            goto L_0x00c7
        L_0x00be:
            boolean r0 = r4.pageRight()
            goto L_0x00c7
        L_0x00c3:
            boolean r0 = r4.pageLeft()
        L_0x00c7:
            if (r0 == 0) goto L_0x00d0
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        L_0x00d0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.arrowScroll(int):boolean");
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(obtain);
        obtain.recycle();
        this.mFakeDragBeginTime = uptimeMillis;
        return true;
    }

    public final boolean cWbN6pumKk(int i) {
        if (this.mItems.size() != 0) {
            eyd3OXAZgV BsUTWEAMAI = BsUTWEAMAI();
            int clientWidth = getClientWidth();
            int i2 = this.mPageMargin;
            int i3 = clientWidth + i2;
            float f = (float) clientWidth;
            int i4 = BsUTWEAMAI.Wja3o2vx62;
            float f2 = ((((float) i) / f) - BsUTWEAMAI.BsUTWEAMAI) / (BsUTWEAMAI.DxDJysLV5r + (((float) i2) / f));
            this.mCalledSuper = false;
            onPageScrolled(i4, f2, (int) (((float) i3) * f2));
            if (this.mCalledSuper) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.mFirstLayout) {
            return false;
        } else {
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        int i4;
        View view2 = view;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom()) {
                    if (canScroll(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean canScrollHorizontally(int i) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.mFirstOffset)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof DxDJysLV5r) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<R7N8DF4OVS> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            HISPj7KHQ7(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!cWbN6pumKk(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        postInvalidateOnAnimation();
    }

    public void dataSetChanged() {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int i = this.mCurItem;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.mItems.size()) {
            eyd3OXAZgV eyd3oxazgv = this.mItems.get(i2);
            int itemPosition = this.mAdapter.getItemPosition(eyd3oxazgv.HISPj7KHQ7);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i2);
                    i2--;
                    if (!z2) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, eyd3oxazgv.Wja3o2vx62, eyd3oxazgv.HISPj7KHQ7);
                    int i3 = this.mCurItem;
                    if (i3 == eyd3oxazgv.Wja3o2vx62) {
                        i = Math.max(0, Math.min(i3, count - 1));
                    }
                } else {
                    int i4 = eyd3oxazgv.Wja3o2vx62;
                    if (i4 != itemPosition) {
                        if (i4 == this.mCurItem) {
                            i = itemPosition;
                        }
                        eyd3oxazgv.Wja3o2vx62 = itemPosition;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) getChildAt(i5).getLayoutParams();
                if (!dxDJysLV5r.HISPj7KHQ7) {
                    dxDJysLV5r.eyd3OXAZgV = 0.0f;
                }
            }
            setCurrentItemInternal(i, false, true);
            requestLayout();
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        eyd3OXAZgV infoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.Wja3o2vx62 == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public float distanceInfluenceForSnapDuration(float f) {
        return (float) Math.sin((double) ((f - 0.5f) * 0.47123894f));
    }

    public void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.mAdapter) != null && pagerAdapter.getCount() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((float) (getPaddingTop() + (-height)), this.mFirstOffset * ((float) width));
                this.mLeftEdge.setSize(height, width);
                z = this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.mRightEdge.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate((float) (-getPaddingTop()), (-(this.mLastOffset + 1.0f)) * ((float) width2));
                this.mRightEdge.setSize(height2, width2);
                z |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (z) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public void endFakeDrag() {
        if (this.mFakeDragging) {
            if (this.mAdapter != null) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
                this.mPopulatePending = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                eyd3OXAZgV BsUTWEAMAI = BsUTWEAMAI();
                setCurrentItemInternal(Wja3o2vx62(BsUTWEAMAI.Wja3o2vx62, ((((float) scrollX) / ((float) clientWidth)) - BsUTWEAMAI.BsUTWEAMAI) / BsUTWEAMAI.DxDJysLV5r, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
            }
            this.mIsBeingDragged = false;
            this.mIsUnableToDrag = false;
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.mVelocityTracker = null;
            }
            this.mFakeDragging = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? pageLeft() : arrowScroll(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? pageRight() : arrowScroll(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return arrowScroll(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return arrowScroll(1);
                }
            }
        }
        return false;
    }

    public final void eyd3OXAZgV(int i) {
        R7N8DF4OVS r7n8df4ovs = this.mOnPageChangeListener;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.onPageSelected(i);
        }
        List<R7N8DF4OVS> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                R7N8DF4OVS r7n8df4ovs2 = this.mOnPageChangeListeners.get(i2);
                if (r7n8df4ovs2 != null) {
                    r7n8df4ovs2.onPageSelected(i);
                }
            }
        }
        R7N8DF4OVS r7n8df4ovs3 = this.mInternalPageChangeListener;
        if (r7n8df4ovs3 != null) {
            r7n8df4ovs3.onPageSelected(i);
        }
    }

    public void fakeDragBy(float f) {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.mAdapter != null) {
            this.mLastMotionX += f;
            float scrollX = ((float) getScrollX()) - f;
            float clientWidth = (float) getClientWidth();
            float f2 = this.mFirstOffset * clientWidth;
            float f3 = this.mLastOffset * clientWidth;
            eyd3OXAZgV eyd3oxazgv = this.mItems.get(0);
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.mItems);
            if (eyd3oxazgv.Wja3o2vx62 != 0) {
                f2 = eyd3oxazgv.BsUTWEAMAI * clientWidth;
            }
            if (eyd3oxazgv2.Wja3o2vx62 != this.mAdapter.getCount() - 1) {
                f3 = eyd3oxazgv2.BsUTWEAMAI * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.mLastMotionX = (scrollX - ((float) i)) + this.mLastMotionX;
            scrollTo(i, getScrollY());
            cWbN6pumKk(i);
            MotionEvent obtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
            this.mVelocityTracker.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, oOOO0O0O.oo00oO.DxDJysLV5r] */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ? layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.eyd3OXAZgV = 0.0f;
        return layoutParams;
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.mAdapter;
    }

    public int getChildDrawingOrder(int i, int i2) {
        if (this.mDrawingOrder == 2) {
            i2 = (i - 1) - i2;
        }
        return ((DxDJysLV5r) this.mDrawingOrderedChildren.get(i2).getLayoutParams()).R7N8DF4OVS;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public eyd3OXAZgV infoForAnyChild(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public eyd3OXAZgV infoForChild(View view) {
        for (int i = 0; i < this.mItems.size(); i++) {
            eyd3OXAZgV eyd3oxazgv = this.mItems.get(i);
            if (this.mAdapter.isViewFromObject(view, eyd3oxazgv.HISPj7KHQ7)) {
                return eyd3oxazgv;
            }
        }
        return null;
    }

    public eyd3OXAZgV infoForPosition(int i) {
        for (int i2 = 0; i2 < this.mItems.size(); i2++) {
            eyd3OXAZgV eyd3oxazgv = this.mItems.get(i2);
            if (eyd3oxazgv.Wja3o2vx62 == i) {
                return eyd3oxazgv;
            }
        }
        return null;
    }

    public void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f);
        this.mCloseEnough = (int) (2.0f * f);
        this.mDefaultGutterSize = (int) (f * 16.0f);
        C1550OoooOo0.OooO0o0(this, new HISPj7KHQ7(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        C1545OoooO00.OooO0Oo(this, new HISPj7KHQ7(this));
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r18) {
        /*
            r17 = this;
            r0 = r17
            super.onDraw(r18)
            int r1 = r0.mPageMargin
            if (r1 <= 0) goto L_0x00a9
            android.graphics.drawable.Drawable r1 = r0.mMarginDrawable
            if (r1 == 0) goto L_0x00a9
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r1 = r0.mItems
            int r1 = r1.size()
            if (r1 <= 0) goto L_0x00a9
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            if (r1 == 0) goto L_0x00a9
            int r1 = r17.getScrollX()
            int r2 = r17.getWidth()
            int r3 = r0.mPageMargin
            float r3 = (float) r3
            float r4 = (float) r2
            float r3 = r3 / r4
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r5 = r0.mItems
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            oOOO0O0O.oo00oO.eyd3OXAZgV r5 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r5
            float r7 = r5.BsUTWEAMAI
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r8 = r0.mItems
            int r8 = r8.size()
            int r9 = r5.Wja3o2vx62
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r10 = r0.mItems
            int r11 = r8 + -1
            java.lang.Object r10 = r10.get(r11)
            oOOO0O0O.oo00oO.eyd3OXAZgV r10 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r10
            int r10 = r10.Wja3o2vx62
        L_0x0045:
            if (r9 >= r10) goto L_0x00a9
        L_0x0047:
            int r11 = r5.Wja3o2vx62
            if (r9 <= r11) goto L_0x0058
            if (r6 >= r8) goto L_0x0058
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r5 = r0.mItems
            int r6 = r6 + 1
            java.lang.Object r5 = r5.get(r6)
            oOOO0O0O.oo00oO.eyd3OXAZgV r5 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r5
            goto L_0x0047
        L_0x0058:
            if (r9 != r11) goto L_0x0064
            float r7 = r5.BsUTWEAMAI
            float r11 = r5.DxDJysLV5r
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r7 = r7 + r11
            float r7 = r7 + r3
            goto L_0x0070
        L_0x0064:
            androidx.viewpager.widget.PagerAdapter r11 = r0.mAdapter
            float r11 = r11.getPageWidth(r9)
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r11 = r11 + r3
            float r11 = r11 + r7
            r7 = r11
        L_0x0070:
            int r11 = r0.mPageMargin
            float r11 = (float) r11
            float r11 = r11 + r12
            float r13 = (float) r1
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x0098
            android.graphics.drawable.Drawable r11 = r0.mMarginDrawable
            int r13 = java.lang.Math.round(r12)
            int r14 = r0.mTopPageBounds
            int r15 = r0.mPageMargin
            float r15 = (float) r15
            float r15 = r15 + r12
            int r15 = java.lang.Math.round(r15)
            r16 = r3
            int r3 = r0.mBottomPageBounds
            r11.setBounds(r13, r14, r15, r3)
            android.graphics.drawable.Drawable r3 = r0.mMarginDrawable
            r11 = r18
            r3.draw(r11)
            goto L_0x009c
        L_0x0098:
            r11 = r18
            r16 = r3
        L_0x009c:
            int r3 = r1 + r2
            float r3 = (float) r3
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x00a4
            goto L_0x00a9
        L_0x00a4:
            int r9 = r9 + 1
            r3 = r16
            goto L_0x0045
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onDraw(android.graphics.Canvas):void");
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            OooO00o();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.mInitialMotionX = x;
            this.mLastMotionX = x;
            float y = motionEvent.getY();
            this.mInitialMotionY = y;
            this.mLastMotionY = y;
            this.mActivePointerId = motionEvent2.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                HISPj7KHQ7(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.mActivePointerId;
            if (i != -1) {
                int findPointerIndex = motionEvent2.findPointerIndex(i);
                float x2 = motionEvent2.getX(findPointerIndex);
                float f = x2 - this.mLastMotionX;
                float abs = Math.abs(f);
                float y2 = motionEvent2.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.mInitialMotionY);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    float f2 = this.mLastMotionX;
                    if ((f2 >= ((float) this.mGutterSize) || i2 <= 0) && (f2 <= ((float) (getWidth() - this.mGutterSize)) || f >= 0.0f)) {
                        if (canScroll(this, false, (int) f, (int) x2, (int) y2)) {
                            this.mLastMotionX = x2;
                            this.mLastMotionY = y2;
                            this.mIsUnableToDrag = true;
                            return false;
                        }
                    }
                }
                float f3 = (float) this.mTouchSlop;
                if (abs > f3 && abs * 0.5f > abs2) {
                    this.mIsBeingDragged = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f4 = this.mInitialMotionX;
                    float f5 = (float) this.mTouchSlop;
                    this.mLastMotionX = i2 > 0 ? f4 + f5 : f4 - f5;
                    this.mLastMotionY = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > f3) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && SJowARcXwM(x2)) {
                    int i3 = C1550OoooOo0.HISPj7KHQ7;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            R7N8DF4OVS(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent2);
        return this.mIsBeingDragged;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r18.getPaddingLeft()
            int r5 = r18.getPaddingTop()
            int r6 = r18.getPaddingRight()
            int r7 = r18.getPaddingBottom()
            int r8 = r18.getScrollX()
            r10 = 0
            r11 = 0
        L_0x0020:
            r12 = 8
            if (r10 >= r1) goto L_0x00b8
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto L_0x00b4
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            oOOO0O0O.oo00oO.DxDJysLV5r r12 = (oOOO0O0O.oo00oO.DxDJysLV5r) r12
            boolean r14 = r12.HISPj7KHQ7
            if (r14 == 0) goto L_0x00b4
            int r12 = r12.Wja3o2vx62
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L_0x0061
            r15 = 3
            if (r14 == r15) goto L_0x005b
            r15 = 5
            if (r14 == r15) goto L_0x0049
            r14 = r4
            goto L_0x006e
        L_0x0049:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
        L_0x0055:
            r17 = r14
            r14 = r4
            r4 = r17
            goto L_0x006e
        L_0x005b:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L_0x006e
        L_0x0061:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
            goto L_0x0055
        L_0x006e:
            r15 = 16
            if (r12 == r15) goto L_0x0094
            r15 = 48
            if (r12 == r15) goto L_0x008e
            r15 = 80
            if (r12 == r15) goto L_0x007c
            r12 = r5
            goto L_0x00a1
        L_0x007c:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
        L_0x0088:
            r17 = r12
            r12 = r5
            r5 = r17
            goto L_0x00a1
        L_0x008e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto L_0x00a1
        L_0x0094:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
            goto L_0x0088
        L_0x00a1:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r16 + r5
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        L_0x00b4:
            int r10 = r10 + 1
            goto L_0x0020
        L_0x00b8:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        L_0x00bb:
            if (r6 >= r1) goto L_0x0108
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L_0x0105
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            oOOO0O0O.oo00oO.DxDJysLV5r r9 = (oOOO0O0O.oo00oO.DxDJysLV5r) r9
            boolean r10 = r9.HISPj7KHQ7
            if (r10 != 0) goto L_0x0105
            oOOO0O0O.oo00oO.eyd3OXAZgV r10 = r0.infoForChild(r8)
            if (r10 == 0) goto L_0x0105
            float r13 = (float) r2
            float r10 = r10.BsUTWEAMAI
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.DxDJysLV5r
            if (r14 == 0) goto L_0x00f8
            r14 = 0
            r9.DxDJysLV5r = r14
            float r9 = r9.eyd3OXAZgV
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        L_0x00f8:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L_0x0105:
            int r6 = r6 + 1
            goto L_0x00bb
        L_0x0108:
            r0.mTopPageBounds = r5
            int r3 = r3 - r7
            r0.mBottomPageBounds = r3
            r0.mDecorChildCount = r11
            boolean r1 = r0.mFirstLayout
            if (r1 == 0) goto L_0x011a
            int r1 = r0.mCurItem
            r2 = 0
            r0.OooO0O0(r1, r2, r2, r2)
            goto L_0x011b
        L_0x011a:
            r2 = 0
        L_0x011b:
            r0.mFirstLayout = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    public void onMeasure(int i, int i2) {
        DxDJysLV5r dxDJysLV5r;
        DxDJysLV5r dxDJysLV5r2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (!(childAt.getVisibility() == 8 || (dxDJysLV5r2 = (DxDJysLV5r) childAt.getLayoutParams()) == null || !dxDJysLV5r2.HISPj7KHQ7)) {
                int i6 = dxDJysLV5r2.Wja3o2vx62;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (!(i7 == 3 || i7 == 5)) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = dxDJysLV5r2.width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = dxDJysLV5r2.height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((dxDJysLV5r = (DxDJysLV5r) childAt2.getLayoutParams()) == null || !dxDJysLV5r.HISPj7KHQ7)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (((float) paddingLeft) * dxDJysLV5r.eyd3OXAZgV), 1073741824), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onPageScrolled(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.mDecorChildCount
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006c
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L_0x001b:
            if (r7 >= r6) goto L_0x006c
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            oOOO0O0O.oo00oO.DxDJysLV5r r9 = (oOOO0O0O.oo00oO.DxDJysLV5r) r9
            boolean r10 = r9.HISPj7KHQ7
            if (r10 != 0) goto L_0x002c
            goto L_0x0069
        L_0x002c:
            int r9 = r9.Wja3o2vx62
            r9 = r9 & 7
            if (r9 == r2) goto L_0x0050
            r10 = 3
            if (r9 == r10) goto L_0x004a
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005d
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L_0x0046:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L_0x005d
        L_0x004a:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005d
        L_0x0050:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L_0x0046
        L_0x005d:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0068
            r8.offsetLeftAndRight(r3)
        L_0x0068:
            r3 = r9
        L_0x0069:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006c:
            oOOO0O0O.oo00oO.R7N8DF4OVS r0 = r12.mOnPageChangeListener
            if (r0 == 0) goto L_0x0073
            r0.onPageScrolled(r13, r14, r15)
        L_0x0073:
            java.util.List<oOOO0O0O.oo00oO.R7N8DF4OVS> r0 = r12.mOnPageChangeListeners
            if (r0 == 0) goto L_0x008d
            int r0 = r0.size()
        L_0x007b:
            if (r1 >= r0) goto L_0x008d
            java.util.List<oOOO0O0O.oo00oO.R7N8DF4OVS> r3 = r12.mOnPageChangeListeners
            java.lang.Object r3 = r3.get(r1)
            oOOO0O0O.oo00oO.R7N8DF4OVS r3 = (oOOO0O0O.oo00oO.R7N8DF4OVS) r3
            if (r3 == 0) goto L_0x008a
            r3.onPageScrolled(r13, r14, r15)
        L_0x008a:
            int r1 = r1 + 1
            goto L_0x007b
        L_0x008d:
            oOOO0O0O.oo00oO.R7N8DF4OVS r0 = r12.mInternalPageChangeListener
            if (r0 == 0) goto L_0x0094
            r0.onPageScrolled(r13, r14, r15)
        L_0x0094:
            r12.mCalledSuper = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onPageScrolled(int, float, int):void");
    }

    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        eyd3OXAZgV infoForChild;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i4 = 0;
            i2 = 1;
        } else {
            i4 = childCount - 1;
            i3 = -1;
            i2 = -1;
        }
        while (i4 != i3) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.Wja3o2vx62 == this.mCurItem && childAt.requestFocus(i, rect)) {
                return true;
            }
            i4 += i2;
        }
        return false;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        PagerAdapter pagerAdapter = this.mAdapter;
        ClassLoader classLoader = savedState.o0000OOo;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.o0000OOO, classLoader);
            setCurrentItemInternal(savedState.o0000OO, false, true);
            return;
        }
        this.mRestoredCurItem = savedState.o0000OO;
        this.mRestoredAdapterState = savedState.o0000OOO;
        this.mRestoredClassLoader = classLoader;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [androidx.viewpager.widget.ViewPager$SavedState, android.os.Parcelable, androidx.customview.view.AbsSavedState] */
    public Parcelable onSaveInstanceState() {
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        absSavedState.o0000OO = this.mCurItem;
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter != null) {
            absSavedState.o0000OOO = pagerAdapter.saveState();
        }
        return absSavedState;
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.mPageMargin;
            OyIbF7L6XB(i, i3, i5, i5);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        if (this.mFakeDragging) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.mAdapter) == null || pagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mScroller.abortAnimation();
            this.mPopulatePending = false;
            populate();
            float x = motionEvent.getX();
            this.mInitialMotionX = x;
            this.mLastMotionX = x;
            float y = motionEvent.getY();
            this.mInitialMotionY = y;
            this.mLastMotionY = y;
            this.mActivePointerId = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.mIsBeingDragged) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                    if (findPointerIndex == -1) {
                        z = OooO00o();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.mLastMotionX);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.mLastMotionY);
                        if (abs > ((float) this.mTouchSlop) && abs > abs2) {
                            this.mIsBeingDragged = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            float f = this.mInitialMotionX;
                            this.mLastMotionX = x2 - f > 0.0f ? f + ((float) this.mTouchSlop) : f - ((float) this.mTouchSlop);
                            this.mLastMotionY = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.mIsBeingDragged) {
                    z = SJowARcXwM(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.mLastMotionX = motionEvent.getX(actionIndex);
                    this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    R7N8DF4OVS(motionEvent);
                    this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                }
            } else if (this.mIsBeingDragged) {
                OooO0O0(this.mCurItem, 0, true, false);
                z = OooO00o();
            }
        } else if (this.mIsBeingDragged) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            eyd3OXAZgV BsUTWEAMAI = BsUTWEAMAI();
            float f2 = (float) clientWidth;
            setCurrentItemInternal(Wja3o2vx62(BsUTWEAMAI.Wja3o2vx62, ((((float) scrollX) / f2) - BsUTWEAMAI.BsUTWEAMAI) / (BsUTWEAMAI.DxDJysLV5r + (((float) this.mPageMargin) / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, xVelocity);
            z = OooO00o();
        }
        if (z) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
        return true;
    }

    public boolean pageLeft() {
        int i = this.mCurItem;
        if (i <= 0) {
            return false;
        }
        setCurrentItem(i - 1, true);
        return true;
    }

    public boolean pageRight() {
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter == null || this.mCurItem >= pagerAdapter.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    public void populate() {
        populate(this.mCurItem);
    }

    public void removeOnAdapterChangeListener(BsUTWEAMAI bsUTWEAMAI) {
        List<BsUTWEAMAI> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(bsUTWEAMAI);
        }
    }

    public void removeOnPageChangeListener(R7N8DF4OVS r7n8df4ovs) {
        List<R7N8DF4OVS> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(r7n8df4ovs);
        }
    }

    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.mAdapter;
        if (pagerAdapter2 != null) {
            pagerAdapter2.setViewPagerObserver((DataSetObserver) null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.mItems.size(); i++) {
                eyd3OXAZgV eyd3oxazgv = this.mItems.get(i);
                this.mAdapter.destroyItem((ViewGroup) this, eyd3oxazgv.Wja3o2vx62, eyd3oxazgv.HISPj7KHQ7);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((DxDJysLV5r) getChildAt(i2).getLayoutParams()).HISPj7KHQ7) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        this.mAdapter = pagerAdapter;
        this.mExpectedAdapterCount = 0;
        if (pagerAdapter != null) {
            if (this.mObserver == null) {
                this.mObserver = new SJowARcXwM(this);
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (!z) {
                populate();
            } else {
                requestLayout();
            }
        }
        List<BsUTWEAMAI> list = this.mAdapterChangeListeners;
        if (list != null && !list.isEmpty()) {
            int size = this.mAdapterChangeListeners.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((C5584BsUTWEAMAI) this.mAdapterChangeListeners.get(i3)).HISPj7KHQ7(this, pagerAdapter);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, !this.mFirstLayout, false);
    }

    public void setCurrentItemInternal(int i, boolean z, boolean z2) {
        setCurrentItemInternal(i, z, z2, 0);
    }

    public R7N8DF4OVS setInternalPageChangeListener(R7N8DF4OVS r7n8df4ovs) {
        R7N8DF4OVS r7n8df4ovs2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = r7n8df4ovs;
        return r7n8df4ovs2;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(TAG, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(R7N8DF4OVS r7n8df4ovs) {
        this.mOnPageChangeListener = r7n8df4ovs;
    }

    public void setPageMargin(int i) {
        int i2 = this.mPageMargin;
        this.mPageMargin = i;
        int width = getWidth();
        OyIbF7L6XB(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z, cWbN6pumKk cwbn6pumkk) {
        setPageTransformer(z, cwbn6pumkk, 2);
    }

    public void setScrollState(int i) {
        if (this.mScrollState != i) {
            this.mScrollState = i;
            R7N8DF4OVS r7n8df4ovs = this.mOnPageChangeListener;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.onPageScrollStateChanged(i);
            }
            List<R7N8DF4OVS> list = this.mOnPageChangeListeners;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    R7N8DF4OVS r7n8df4ovs2 = this.mOnPageChangeListeners.get(i2);
                    if (r7n8df4ovs2 != null) {
                        r7n8df4ovs2.onPageScrollStateChanged(i);
                    }
                }
            }
            R7N8DF4OVS r7n8df4ovs3 = this.mInternalPageChangeListener;
            if (r7n8df4ovs3 != null) {
                r7n8df4ovs3.onPageScrollStateChanged(i);
            }
        }
    }

    public void smoothScrollTo(int i, int i2) {
        smoothScrollTo(i, i2, 0);
    }

    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, oOOO0O0O.oo00oO.DxDJysLV5r] */
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? layoutParams = new ViewGroup.LayoutParams(context, attributeSet);
        layoutParams.eyd3OXAZgV = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LAYOUT_ATTRS);
        layoutParams.Wja3o2vx62 = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0060, code lost:
        if (r9 == r10) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0066, code lost:
        r8 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void populate(int r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.mCurItem
            if (r2 == r1) goto L_0x000f
            oOOO0O0O.oo00oO.eyd3OXAZgV r2 = r0.infoForPosition(r2)
            r0.mCurItem = r1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            if (r1 != 0) goto L_0x0018
            r17.OooO0OO()
            return
        L_0x0018:
            boolean r1 = r0.mPopulatePending
            if (r1 == 0) goto L_0x0020
            r17.OooO0OO()
            return
        L_0x0020:
            android.os.IBinder r1 = r17.getWindowToken()
            if (r1 != 0) goto L_0x0027
            return
        L_0x0027:
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            r1.startUpdate((android.view.ViewGroup) r0)
            int r1 = r0.mOffscreenPageLimit
            int r4 = r0.mCurItem
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            androidx.viewpager.widget.PagerAdapter r6 = r0.mAdapter
            int r6 = r6.getCount()
            int r7 = r6 + -1
            int r8 = r0.mCurItem
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.mExpectedAdapterCount
            if (r6 != r7) goto L_0x0344
            r7 = r5
        L_0x004a:
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r8 = r0.mItems
            int r8 = r8.size()
            if (r7 >= r8) goto L_0x0066
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r8 = r0.mItems
            java.lang.Object r8 = r8.get(r7)
            oOOO0O0O.oo00oO.eyd3OXAZgV r8 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r8
            int r9 = r8.Wja3o2vx62
            int r10 = r0.mCurItem
            if (r9 < r10) goto L_0x0063
            if (r9 != r10) goto L_0x0066
            goto L_0x0067
        L_0x0063:
            int r7 = r7 + 1
            goto L_0x004a
        L_0x0066:
            r8 = 0
        L_0x0067:
            if (r8 != 0) goto L_0x0071
            if (r6 <= 0) goto L_0x0071
            int r8 = r0.mCurItem
            oOOO0O0O.oo00oO.eyd3OXAZgV r8 = r0.addNewItem(r8, r7)
        L_0x0071:
            if (r8 == 0) goto L_0x02cf
            int r10 = r7 + -1
            if (r10 < 0) goto L_0x0080
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r11 = r0.mItems
            java.lang.Object r11 = r11.get(r10)
            oOOO0O0O.oo00oO.eyd3OXAZgV r11 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r11
            goto L_0x0081
        L_0x0080:
            r11 = 0
        L_0x0081:
            int r12 = r17.getClientWidth()
            r13 = 1073741824(0x40000000, float:2.0)
            if (r12 > 0) goto L_0x008b
            r15 = 0
            goto L_0x0097
        L_0x008b:
            float r14 = r8.DxDJysLV5r
            float r14 = r13 - r14
            int r15 = r17.getPaddingLeft()
            float r15 = (float) r15
            float r3 = (float) r12
            float r15 = r15 / r3
            float r15 = r15 + r14
        L_0x0097:
            int r3 = r0.mCurItem
            int r3 = r3 + -1
            r14 = 0
        L_0x009c:
            if (r3 < 0) goto L_0x00fc
            int r16 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r16 < 0) goto L_0x00cd
            if (r3 >= r4) goto L_0x00cd
            if (r11 != 0) goto L_0x00a7
            goto L_0x00fc
        L_0x00a7:
            int r9 = r11.Wja3o2vx62
            if (r3 != r9) goto L_0x00f9
            boolean r9 = r11.eyd3OXAZgV
            if (r9 != 0) goto L_0x00f9
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            r9.remove(r10)
            androidx.viewpager.widget.PagerAdapter r9 = r0.mAdapter
            java.lang.Object r11 = r11.HISPj7KHQ7
            r9.destroyItem((android.view.ViewGroup) r0, (int) r3, (java.lang.Object) r11)
            int r10 = r10 + -1
            int r7 = r7 + -1
            if (r10 < 0) goto L_0x00ca
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r10)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
            goto L_0x00cb
        L_0x00ca:
            r9 = 0
        L_0x00cb:
            r11 = r9
            goto L_0x00f9
        L_0x00cd:
            if (r11 == 0) goto L_0x00e3
            int r9 = r11.Wja3o2vx62
            if (r3 != r9) goto L_0x00e3
            float r9 = r11.DxDJysLV5r
            float r14 = r14 + r9
            int r10 = r10 + -1
            if (r10 < 0) goto L_0x00ca
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r10)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
            goto L_0x00cb
        L_0x00e3:
            int r9 = r10 + 1
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = r0.addNewItem(r3, r9)
            float r9 = r9.DxDJysLV5r
            float r14 = r14 + r9
            int r7 = r7 + 1
            if (r10 < 0) goto L_0x00ca
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r10)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
            goto L_0x00cb
        L_0x00f9:
            int r3 = r3 + -1
            goto L_0x009c
        L_0x00fc:
            float r3 = r8.DxDJysLV5r
            int r4 = r7 + 1
            int r9 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r9 >= 0) goto L_0x0191
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            int r9 = r9.size()
            if (r4 >= r9) goto L_0x0115
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r4)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
            goto L_0x0116
        L_0x0115:
            r9 = 0
        L_0x0116:
            if (r12 > 0) goto L_0x011a
            r10 = 0
            goto L_0x0122
        L_0x011a:
            int r10 = r17.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r12
            float r10 = r10 / r11
            float r10 = r10 + r13
        L_0x0122:
            int r11 = r0.mCurItem
            int r11 = r11 + 1
            r12 = r4
        L_0x0127:
            if (r11 >= r6) goto L_0x0191
            int r13 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r13 < 0) goto L_0x0159
            if (r11 <= r1) goto L_0x0159
            if (r9 != 0) goto L_0x0132
            goto L_0x0191
        L_0x0132:
            int r13 = r9.Wja3o2vx62
            if (r11 != r13) goto L_0x018e
            boolean r13 = r9.eyd3OXAZgV
            if (r13 != 0) goto L_0x018e
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r13 = r0.mItems
            r13.remove(r12)
            androidx.viewpager.widget.PagerAdapter r13 = r0.mAdapter
            java.lang.Object r9 = r9.HISPj7KHQ7
            r13.destroyItem((android.view.ViewGroup) r0, (int) r11, (java.lang.Object) r9)
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            int r9 = r9.size()
            if (r12 >= r9) goto L_0x0157
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r12)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
            goto L_0x018e
        L_0x0157:
            r9 = 0
            goto L_0x018e
        L_0x0159:
            if (r9 == 0) goto L_0x0175
            int r13 = r9.Wja3o2vx62
            if (r11 != r13) goto L_0x0175
            float r9 = r9.DxDJysLV5r
            float r3 = r3 + r9
            int r12 = r12 + 1
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            int r9 = r9.size()
            if (r12 >= r9) goto L_0x0157
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r12)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
            goto L_0x018e
        L_0x0175:
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = r0.addNewItem(r11, r12)
            int r12 = r12 + 1
            float r9 = r9.DxDJysLV5r
            float r3 = r3 + r9
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            int r9 = r9.size()
            if (r12 >= r9) goto L_0x0157
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r12)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
        L_0x018e:
            int r11 = r11 + 1
            goto L_0x0127
        L_0x0191:
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            int r1 = r1.getCount()
            int r3 = r17.getClientWidth()
            if (r3 <= 0) goto L_0x01a3
            int r6 = r0.mPageMargin
            float r6 = (float) r6
            float r3 = (float) r3
            float r6 = r6 / r3
            goto L_0x01a4
        L_0x01a3:
            r6 = 0
        L_0x01a4:
            if (r2 == 0) goto L_0x023f
            int r3 = r2.Wja3o2vx62
            int r9 = r8.Wja3o2vx62
            if (r3 >= r9) goto L_0x01fa
            float r9 = r2.BsUTWEAMAI
            float r2 = r2.DxDJysLV5r
            float r9 = r9 + r2
            float r9 = r9 + r6
            int r3 = r3 + 1
            r2 = r5
        L_0x01b5:
            int r10 = r8.Wja3o2vx62
            if (r3 > r10) goto L_0x023f
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r10 = r0.mItems
            int r10 = r10.size()
            if (r2 >= r10) goto L_0x023f
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r10 = r0.mItems
            java.lang.Object r10 = r10.get(r2)
            oOOO0O0O.oo00oO.eyd3OXAZgV r10 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r10
        L_0x01c9:
            int r11 = r10.Wja3o2vx62
            if (r3 <= r11) goto L_0x01e2
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r11 = r0.mItems
            int r11 = r11.size()
            int r11 = r11 + -1
            if (r2 >= r11) goto L_0x01e2
            int r2 = r2 + 1
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r10 = r0.mItems
            java.lang.Object r10 = r10.get(r2)
            oOOO0O0O.oo00oO.eyd3OXAZgV r10 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r10
            goto L_0x01c9
        L_0x01e2:
            int r11 = r10.Wja3o2vx62
            if (r3 >= r11) goto L_0x01f1
            androidx.viewpager.widget.PagerAdapter r11 = r0.mAdapter
            float r11 = r11.getPageWidth(r3)
            float r11 = r11 + r6
            float r9 = r9 + r11
            int r3 = r3 + 1
            goto L_0x01e2
        L_0x01f1:
            r10.BsUTWEAMAI = r9
            float r10 = r10.DxDJysLV5r
            float r10 = r10 + r6
            float r9 = r9 + r10
            int r3 = r3 + 1
            goto L_0x01b5
        L_0x01fa:
            if (r3 <= r9) goto L_0x023f
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            int r9 = r9.size()
            int r9 = r9 + -1
            float r2 = r2.BsUTWEAMAI
            int r3 = r3 + -1
        L_0x0208:
            int r10 = r8.Wja3o2vx62
            if (r3 < r10) goto L_0x023f
            if (r9 < 0) goto L_0x023f
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r10 = r0.mItems
            java.lang.Object r10 = r10.get(r9)
            oOOO0O0O.oo00oO.eyd3OXAZgV r10 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r10
        L_0x0216:
            int r11 = r10.Wja3o2vx62
            if (r3 >= r11) goto L_0x0227
            if (r9 <= 0) goto L_0x0227
            int r9 = r9 + -1
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r10 = r0.mItems
            java.lang.Object r10 = r10.get(r9)
            oOOO0O0O.oo00oO.eyd3OXAZgV r10 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r10
            goto L_0x0216
        L_0x0227:
            int r11 = r10.Wja3o2vx62
            if (r3 <= r11) goto L_0x0236
            androidx.viewpager.widget.PagerAdapter r11 = r0.mAdapter
            float r11 = r11.getPageWidth(r3)
            float r11 = r11 + r6
            float r2 = r2 - r11
            int r3 = r3 + -1
            goto L_0x0227
        L_0x0236:
            float r11 = r10.DxDJysLV5r
            float r11 = r11 + r6
            float r2 = r2 - r11
            r10.BsUTWEAMAI = r2
            int r3 = r3 + -1
            goto L_0x0208
        L_0x023f:
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r2 = r0.mItems
            int r2 = r2.size()
            float r3 = r8.BsUTWEAMAI
            int r9 = r8.Wja3o2vx62
            int r10 = r9 + -1
            if (r9 != 0) goto L_0x024f
            r11 = r3
            goto L_0x0252
        L_0x024f:
            r11 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x0252:
            r0.mFirstOffset = r11
            int r1 = r1 + -1
            r11 = 1065353216(0x3f800000, float:1.0)
            if (r9 != r1) goto L_0x025f
            float r9 = r8.DxDJysLV5r
            float r9 = r9 + r3
            float r9 = r9 - r11
            goto L_0x0262
        L_0x025f:
            r9 = 2139095039(0x7f7fffff, float:3.4028235E38)
        L_0x0262:
            r0.mLastOffset = r9
            int r7 = r7 + -1
        L_0x0266:
            if (r7 < 0) goto L_0x028f
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r7)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
        L_0x0270:
            int r12 = r9.Wja3o2vx62
            if (r10 <= r12) goto L_0x0280
            androidx.viewpager.widget.PagerAdapter r12 = r0.mAdapter
            int r13 = r10 + -1
            float r10 = r12.getPageWidth(r10)
            float r10 = r10 + r6
            float r3 = r3 - r10
            r10 = r13
            goto L_0x0270
        L_0x0280:
            float r13 = r9.DxDJysLV5r
            float r13 = r13 + r6
            float r3 = r3 - r13
            r9.BsUTWEAMAI = r3
            if (r12 != 0) goto L_0x028a
            r0.mFirstOffset = r3
        L_0x028a:
            int r7 = r7 + -1
            int r10 = r10 + -1
            goto L_0x0266
        L_0x028f:
            float r3 = r8.BsUTWEAMAI
            float r7 = r8.DxDJysLV5r
            float r3 = r3 + r7
            float r3 = r3 + r6
            int r7 = r8.Wja3o2vx62
        L_0x0297:
            int r7 = r7 + 1
            if (r4 >= r2) goto L_0x02c4
            java.util.ArrayList<oOOO0O0O.oo00oO.eyd3OXAZgV> r9 = r0.mItems
            java.lang.Object r9 = r9.get(r4)
            oOOO0O0O.oo00oO.eyd3OXAZgV r9 = (oOOO0O0O.oo00oO.eyd3OXAZgV) r9
        L_0x02a3:
            int r10 = r9.Wja3o2vx62
            if (r7 >= r10) goto L_0x02b3
            androidx.viewpager.widget.PagerAdapter r10 = r0.mAdapter
            int r12 = r7 + 1
            float r7 = r10.getPageWidth(r7)
            float r7 = r7 + r6
            float r3 = r3 + r7
            r7 = r12
            goto L_0x02a3
        L_0x02b3:
            if (r10 != r1) goto L_0x02bb
            float r10 = r9.DxDJysLV5r
            float r10 = r10 + r3
            float r10 = r10 - r11
            r0.mLastOffset = r10
        L_0x02bb:
            r9.BsUTWEAMAI = r3
            float r9 = r9.DxDJysLV5r
            float r9 = r9 + r6
            float r3 = r3 + r9
            int r4 = r4 + 1
            goto L_0x0297
        L_0x02c4:
            r0.mNeedCalculatePageOffsets = r5
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            int r2 = r0.mCurItem
            java.lang.Object r3 = r8.HISPj7KHQ7
            r1.setPrimaryItem((android.view.ViewGroup) r0, (int) r2, (java.lang.Object) r3)
        L_0x02cf:
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            r1.finishUpdate((android.view.ViewGroup) r0)
            int r1 = r17.getChildCount()
            r2 = r5
        L_0x02d9:
            if (r2 >= r1) goto L_0x0305
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            oOOO0O0O.oo00oO.DxDJysLV5r r4 = (oOOO0O0O.oo00oO.DxDJysLV5r) r4
            r4.R7N8DF4OVS = r2
            boolean r6 = r4.HISPj7KHQ7
            if (r6 != 0) goto L_0x0301
            float r6 = r4.eyd3OXAZgV
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L_0x0302
            oOOO0O0O.oo00oO.eyd3OXAZgV r3 = r0.infoForChild(r3)
            if (r3 == 0) goto L_0x0302
            float r6 = r3.DxDJysLV5r
            r4.eyd3OXAZgV = r6
            int r3 = r3.Wja3o2vx62
            r4.BsUTWEAMAI = r3
            goto L_0x0302
        L_0x0301:
            r7 = 0
        L_0x0302:
            int r2 = r2 + 1
            goto L_0x02d9
        L_0x0305:
            r17.OooO0OO()
            boolean r1 = r17.hasFocus()
            if (r1 == 0) goto L_0x0343
            android.view.View r1 = r17.findFocus()
            if (r1 == 0) goto L_0x0319
            oOOO0O0O.oo00oO.eyd3OXAZgV r3 = r0.infoForAnyChild(r1)
            goto L_0x031a
        L_0x0319:
            r3 = 0
        L_0x031a:
            if (r3 == 0) goto L_0x0322
            int r1 = r3.Wja3o2vx62
            int r2 = r0.mCurItem
            if (r1 == r2) goto L_0x0343
        L_0x0322:
            int r1 = r17.getChildCount()
            if (r5 >= r1) goto L_0x0343
            android.view.View r1 = r0.getChildAt(r5)
            oOOO0O0O.oo00oO.eyd3OXAZgV r2 = r0.infoForChild(r1)
            if (r2 == 0) goto L_0x0340
            int r2 = r2.Wja3o2vx62
            int r3 = r0.mCurItem
            if (r2 != r3) goto L_0x0340
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 == 0) goto L_0x0340
            goto L_0x0343
        L_0x0340:
            int r5 = r5 + 1
            goto L_0x0322
        L_0x0343:
            return
        L_0x0344:
            android.content.res.Resources r1 = r17.getResources()     // Catch:{ NotFoundException -> 0x0351 }
            int r2 = r17.getId()     // Catch:{ NotFoundException -> 0x0351 }
            java.lang.String r1 = r1.getResourceName(r2)     // Catch:{ NotFoundException -> 0x0351 }
            goto L_0x0359
        L_0x0351:
            int r1 = r17.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L_0x0359:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.<init>(r4)
            int r4 = r0.mExpectedAdapterCount
            java.lang.String r5 = ", found: "
            java.lang.String r7 = " Pager id: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r3, r4, r5, r6, r7)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r17.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            androidx.viewpager.widget.PagerAdapter r1 = r0.mAdapter
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.populate(int):void");
    }

    public void setCurrentItemInternal(int i, boolean z, boolean z2, int i2) {
        PagerAdapter pagerAdapter = this.mAdapter;
        boolean z3 = false;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.mCurItem != i || this.mItems.size() == 0) {
            if (i < 0) {
                i = 0;
            } else if (i >= this.mAdapter.getCount()) {
                i = this.mAdapter.getCount() - 1;
            }
            int i3 = this.mOffscreenPageLimit;
            int i4 = this.mCurItem;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.mItems.size(); i5++) {
                    this.mItems.get(i5).eyd3OXAZgV = true;
                }
            }
            if (this.mCurItem != i) {
                z3 = true;
            }
            if (this.mFirstLayout) {
                this.mCurItem = i;
                if (z3) {
                    eyd3OXAZgV(i);
                }
                requestLayout();
                return;
            }
            populate(i);
            OooO0O0(i, i2, z, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    public void setPageTransformer(boolean z, cWbN6pumKk cwbn6pumkk, int i) {
        int i2 = 1;
        boolean z2 = cwbn6pumkk != null;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.mDrawingOrder = i2;
            this.mPageTransformerLayerType = i;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z2) {
            populate();
        }
    }

    public void smoothScrollTo(int i, int i2, int i3) {
        int scrollX;
        int i4;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i5 = scrollX;
        int scrollY = getScrollY();
        int i6 = i - i5;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            HISPj7KHQ7(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = (float) clientWidth;
        float f2 = (float) i8;
        float distanceInfluenceForSnapDuration = (distanceInfluenceForSnapDuration(Math.min(1.0f, (((float) Math.abs(i6)) * 1.0f) / f)) * f2) + f2;
        int abs = Math.abs(i3);
        if (abs > 0) {
            i4 = Math.round(Math.abs(distanceInfluenceForSnapDuration / ((float) abs)) * 1000.0f) * 4;
        } else {
            i4 = (int) (((((float) Math.abs(i6)) / ((this.mAdapter.getPageWidth(this.mCurItem) * f) + ((float) this.mPageMargin))) + 1.0f) * 100.0f);
        }
        int min = Math.min(i4, 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i5, scrollY, i6, i7, min);
        int i9 = C1550OoooOo0.HISPj7KHQ7;
        postInvalidateOnAnimation();
    }

    public void setCurrentItem(int i, boolean z) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, z, false);
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(getContext(), i));
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oo00oO.eyd3OXAZgV, java.lang.Object] */
    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initViewPager();
    }
}
