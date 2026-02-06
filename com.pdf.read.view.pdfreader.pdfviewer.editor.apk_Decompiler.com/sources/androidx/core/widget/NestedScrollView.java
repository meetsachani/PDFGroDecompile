package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.itextpdf.text.pdf.PdfFormField;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.o000OoOO.C1458HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1517OooO0oO;
import oOOO0O0O.o000Oooo.C1521OooOOo;
import oOOO0O0O.o000Oooo.C1522OooOOo0;
import oOOO0O0O.o000Oooo.C1525OooOo0O;
import oOOO0O0O.o000Oooo.C1529OooOoOO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000Oooo.OooOo00;
import oOOO0O0O.o000o00O.C1583BsUTWEAMAI;
import oOOO0O0O.o000o00O.C1584DxDJysLV5r;
import oOOO0O0O.o000o00O.C1588OyIbF7L6XB;
import oOOO0O0O.o000o00O.C1590SJowARcXwM;
import oOOO0O0O.o000o00O.C1592cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class NestedScrollView extends FrameLayout implements OooOo00, C1522OooOOo0, C1529OooOoOO {
    private static final C1592cWbN6pumKk ACCESSIBILITY_DELEGATE = new C1565Wja3o2vx62();
    private static final float DECELERATION_RATE = ((float) (Math.log(0.78d) / Math.log(0.9d)));
    private static final int DEFAULT_SMOOTH_SCROLL_DURATION = 250;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    private static final int[] SCROLLVIEW_STYLEABLE = {16843130};
    private static final float SCROLL_FRICTION = 0.015f;
    private static final String TAG = "NestedScrollView";
    private int mActivePointerId = -1;
    private final C1521OooOOo mChildHelper;
    private View mChildToScrollTo = null;
    private boolean mFillViewport;
    private boolean mIsBeingDragged = false;
    private boolean mIsLaidOut = false;
    private boolean mIsLayoutDirty = true;
    private int mLastMotionY;
    private long mLastScroll;
    private int mLastScrollerY;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private int mNestedYOffset;
    private C1588OyIbF7L6XB mOnScrollChangeListener;
    private final C1525OooOo0O mParentHelper;
    private final float mPhysicalCoeff;
    private SavedState mSavedState;
    private final int[] mScrollConsumed = new int[2];
    private final int[] mScrollOffset = new int[2];
    /* access modifiers changed from: private */
    public OverScroller mScroller;
    private boolean mSmoothScrollingEnabled = true;
    private final Rect mTempRect = new Rect();
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private float mVerticalScrollFactor;
    public final EdgeEffect o0000OO;
    public final EdgeEffect o0000OO0;
    public final C1517OooO0oO o0000OOO = new C1517OooO0oO(getContext(), new eyd3OXAZgV(this, 14));

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public int o0000OO0;

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return C2371HISPj7KHQ7.OooO0o0(sb, this.o0000OO0, "}");
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO0);
        }
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [oOOO0O0O.o000Oooo.OooOo0O, java.lang.Object] */
    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.nestedScrollViewStyle);
        int i = Build.VERSION.SDK_INT;
        this.o0000OO0 = i >= 31 ? C1584DxDJysLV5r.HISPj7KHQ7(context, attributeSet) : new EdgeEffect(context);
        this.o0000OO = i >= 31 ? C1584DxDJysLV5r.HISPj7KHQ7(context, attributeSet) : new EdgeEffect(context);
        this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.mScroller = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SCROLLVIEW_STYLEABLE, R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.mParentHelper = new Object();
        this.mChildHelper = new C1521OooOOo(this);
        setNestedScrollingEnabled(true);
        C1550OoooOo0.OooO0o0(this, ACCESSIBILITY_DELEGATE);
    }

    public static boolean OooO0o0(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && OooO0o0((View) parent, view2);
    }

    public final void BsUTWEAMAI(View view, int i, int i2, int i3, int i4, int i5) {
        OooO0oO(i4, i5, (int[]) null);
    }

    public final void DxDJysLV5r(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        OooO0oO(i4, i5, iArr);
    }

    public final void HISPj7KHQ7(int i, View view) {
        this.mParentHelper.BsUTWEAMAI(i);
        OooOOo0(i);
    }

    public final boolean OooO(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        int overScrollMode = getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i5 = i3 + i;
        if (i2 <= 0 && i2 >= 0) {
            z = false;
        } else {
            i2 = 0;
            z = true;
        }
        if (i5 <= i4) {
            if (i5 < 0) {
                i4 = 0;
            } else {
                i4 = i5;
                z2 = false;
                if (z2 && !this.mChildHelper.cWbN6pumKk(1)) {
                    this.mScroller.springBack(i2, i4, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i2, i4);
                return z || z2;
            }
        }
        z2 = true;
        this.mScroller.springBack(i2, i4, 0, 0, 0, getScrollRange());
        super.scrollTo(i2, i4);
        if (z) {
            return true;
        }
    }

    public final boolean OooO00o(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.mChildHelper.eyd3OXAZgV(i, i2, iArr, (int[]) null, i3);
    }

    public final boolean OooO0O0(KeyEvent keyEvent) {
        this.mTempRect.setEmpty();
        int i = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return keyEvent.isAltPressed() ? OooO0Oo(33) : SJowARcXwM(33);
                }
                if (keyCode == 20) {
                    return keyEvent.isAltPressed() ? OooO0Oo(130) : SJowARcXwM(130);
                }
                if (keyCode == 62) {
                    if (keyEvent.isShiftPressed()) {
                        i = 33;
                    }
                    OooOO0(i);
                    return false;
                } else if (keyCode == 92) {
                    return OooO0Oo(33);
                } else {
                    if (keyCode == 93) {
                        return OooO0Oo(130);
                    }
                    if (keyCode == 122) {
                        OooOO0(33);
                        return false;
                    } else if (keyCode != 123) {
                        return false;
                    } else {
                        OooOO0(130);
                        return false;
                    }
                }
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
        return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
    }

    public final void OooO0OO(int i) {
        if (getChildCount() > 0) {
            this.mScroller.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            OooOOOO(2, 1);
            this.mLastScrollerY = getScrollY();
            postInvalidateOnAnimation();
            if (C1458HISPj7KHQ7.HISPj7KHQ7()) {
                C1590SJowARcXwM.HISPj7KHQ7(this, Math.abs(this.mScroller.getCurrVelocity()));
            }
        }
    }

    public final boolean OooO0Oo(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.mTempRect;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.mTempRect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.mTempRect;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.mTempRect;
        return OooOO0O(i, rect3.top, rect3.bottom);
    }

    public final boolean OooO0o(int i, View view, int i2) {
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        return this.mTempRect.bottom + i >= getScrollY() && this.mTempRect.top - i <= getScrollY() + i2;
    }

    public final void OooO0oO(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.mChildHelper.DxDJysLV5r(iArr, scrollY2, i - scrollY2, i2);
    }

    public final void OooO0oo(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mLastMotionY = (int) motionEvent.getY(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void OooOO0(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.mTempRect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                Rect rect = this.mTempRect;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            this.mTempRect.top = getScrollY() - height;
            Rect rect2 = this.mTempRect;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.mTempRect;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        OooOO0O(i, i2, i3);
    }

    public final boolean OooOO0O(int i, int i2, int i3) {
        boolean z;
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        int height = getHeight();
        int scrollY = getScrollY();
        int i7 = height + scrollY;
        boolean z2 = i4 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = focusables.get(i8);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top < i6) {
                boolean z4 = i5 < top && bottom < i6;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4) {
                            if (!z5) {
                            }
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else if (!z5) {
                    }
                    view = view2;
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i5 < scrollY || i6 > i7) {
            OooOO0o(z2 ? i5 - scrollY : i6 - i7, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i4);
        }
        return z;
    }

    public final int OooOO0o(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        boolean z2;
        VelocityTracker velocityTracker;
        int i6 = i2;
        int i7 = i3;
        if (i7 == 1) {
            OooOOOO(2, i7);
        }
        if (this.mChildHelper.eyd3OXAZgV(0, i, this.mScrollConsumed, this.mScrollOffset, i3)) {
            i5 = i - this.mScrollConsumed[1];
            i4 = this.mScrollOffset[1];
        } else {
            i5 = i;
            i4 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z3 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z4 = OooO(i5, 0, scrollY, scrollRange) && !this.mChildHelper.cWbN6pumKk(i7);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.mScrollConsumed;
        iArr[1] = 0;
        int i8 = scrollRange;
        this.mChildHelper.BsUTWEAMAI(0, scrollY2, 0, i5 - scrollY2, this.mScrollOffset, i3, iArr);
        int i9 = i4 + this.mScrollOffset[1];
        int i10 = i5 - this.mScrollConsumed[1];
        int i11 = scrollY + i10;
        EdgeEffect edgeEffect = this.o0000OO;
        EdgeEffect edgeEffect2 = this.o0000OO0;
        if (i11 < 0) {
            if (z3) {
                C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect2, ((float) (-i10)) / ((float) getHeight()), ((float) i6) / ((float) getWidth()));
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i11 > i8 && z3) {
            C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect, ((float) i10) / ((float) getHeight()), 1.0f - (((float) i6) / ((float) getWidth())));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (!edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
            postInvalidateOnAnimation();
            z2 = false;
        } else {
            z2 = z4;
        }
        if (z2 && i7 == 0 && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.clear();
        }
        if (i7 == 1) {
            OooOOo0(i7);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i9;
    }

    public final void OooOOO(int i, int i2, boolean z) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.mLastScroll > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.mScroller;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, DEFAULT_SMOOTH_SCROLL_DURATION);
                if (z) {
                    OooOOOO(2, 1);
                } else {
                    OooOOo0(1);
                }
                this.mLastScrollerY = getScrollY();
                postInvalidateOnAnimation();
            } else {
                if (!this.mScroller.isFinished()) {
                    this.mScroller.abortAnimation();
                    OooOOo0(1);
                }
                scrollBy(i, i2);
            }
            this.mLastScroll = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    public final boolean OooOOO0(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float eyd3OXAZgV = C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) * ((float) getHeight());
        double log = Math.log((double) ((((float) Math.abs(-i)) * INFLEXION) / (this.mPhysicalCoeff * SCROLL_FRICTION)));
        double d = (double) DECELERATION_RATE;
        return ((float) (Math.exp((d / (d - 1.0d)) * log) * ((double) (this.mPhysicalCoeff * SCROLL_FRICTION)))) < eyd3OXAZgV;
    }

    public final boolean OooOOOO(int i, int i2) {
        return this.mChildHelper.OooO00o(2, i2);
    }

    public final boolean OooOOOo(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.o0000OO0;
        if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) != DECELERATION_RATE) {
            C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect, DECELERATION_RATE, motionEvent.getX() / ((float) getWidth()));
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.o0000OO;
        if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) == DECELERATION_RATE) {
            return z;
        }
        C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect2, DECELERATION_RATE, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    public final void OooOOo0(int i) {
        this.mChildHelper.OooO0O0(i);
    }

    public final int OyIbF7L6XB(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        } else if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        } else {
            return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
        }
    }

    public final boolean R7N8DF4OVS(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    public final boolean SJowARcXwM(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !OooO0o(maxScrollAmount, findNextFocus, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            OooOO0o(maxScrollAmount, 0, 1, true);
        } else {
            findNextFocus.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(findNextFocus, this.mTempRect);
            OooOO0o(OyIbF7L6XB(this.mTempRect), 0, 1, true);
            findNextFocus.requestFocus(i);
        }
        if (findFocus != null && findFocus.isFocused() && (!OooO0o(0, findFocus, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final void Wja3o2vx62(View view, View view2, int i, int i2) {
        this.mParentHelper.eyd3OXAZgV(i, i2);
        OooOOOO(2, i2);
    }

    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void computeScroll() {
        /*
            r20 = this;
            r6 = r20
            android.widget.OverScroller r0 = r6.mScroller
            boolean r0 = r0.isFinished()
            if (r0 == 0) goto L_0x000b
            return
        L_0x000b:
            android.widget.OverScroller r0 = r6.mScroller
            r0.computeScrollOffset()
            android.widget.OverScroller r0 = r6.mScroller
            int r0 = r0.getCurrY()
            int r1 = r6.mLastScrollerY
            int r1 = r0 - r1
            int r2 = r20.getHeight()
            android.widget.EdgeEffect r7 = r6.o0000OO
            android.widget.EdgeEffect r8 = r6.o0000OO0
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 0
            r5 = 1082130432(0x40800000, float:4.0)
            if (r1 <= 0) goto L_0x004a
            float r9 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.eyd3OXAZgV(r8)
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L_0x004a
            int r4 = -r1
            float r4 = (float) r4
            float r4 = r4 * r5
            float r9 = (float) r2
            float r4 = r4 / r9
            int r2 = -r2
            float r2 = (float) r2
            float r2 = r2 / r5
            float r3 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.cWbN6pumKk(r8, r4, r3)
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            if (r2 == r1) goto L_0x0047
            r8.finish()
        L_0x0047:
            int r1 = r1 - r2
        L_0x0048:
            r9 = r1
            goto L_0x0068
        L_0x004a:
            if (r1 >= 0) goto L_0x0048
            float r9 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.eyd3OXAZgV(r7)
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x0048
            float r4 = (float) r1
            float r4 = r4 * r5
            float r2 = (float) r2
            float r4 = r4 / r2
            float r2 = r2 / r5
            float r3 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.cWbN6pumKk(r7, r4, r3)
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            if (r2 == r1) goto L_0x0047
            r7.finish()
            goto L_0x0047
        L_0x0068:
            r6.mLastScrollerY = r0
            int[] r3 = r6.mScrollConsumed
            r10 = 1
            r11 = 0
            r3[r10] = r11
            r5 = 1
            r1 = 0
            r4 = 0
            r0 = r20
            r2 = r9
            r0.OooO00o(r1, r2, r3, r4, r5)
            int[] r0 = r6.mScrollConsumed
            r0 = r0[r10]
            int r9 = r9 - r0
            int r0 = r20.getScrollRange()
            boolean r1 = oOOO0O0O.o000OoOO.C1458HISPj7KHQ7.HISPj7KHQ7()
            if (r1 == 0) goto L_0x0095
            android.widget.OverScroller r1 = r6.mScroller
            float r1 = r1.getCurrVelocity()
            float r1 = java.lang.Math.abs(r1)
            oOOO0O0O.o000o00O.C1590SJowARcXwM.HISPj7KHQ7(r6, r1)
        L_0x0095:
            if (r9 == 0) goto L_0x00c3
            int r1 = r20.getScrollY()
            int r2 = r20.getScrollX()
            r6.OooO(r9, r2, r1, r0)
            int r2 = r20.getScrollY()
            int r14 = r2 - r1
            int r9 = r9 - r14
            int[] r1 = r6.mScrollConsumed
            r1[r10] = r11
            int[] r2 = r6.mScrollOffset
            oOOO0O0O.o000Oooo.OooOOo r12 = r6.mChildHelper
            r13 = 0
            r15 = 0
            r18 = 1
            r16 = r9
            r17 = r2
            r19 = r1
            r12.BsUTWEAMAI(r13, r14, r15, r16, r17, r18, r19)
            int[] r1 = r6.mScrollConsumed
            r1 = r1[r10]
            int r9 = r9 - r1
        L_0x00c3:
            if (r9 == 0) goto L_0x00fa
            int r1 = r20.getOverScrollMode()
            if (r1 == 0) goto L_0x00cf
            if (r1 != r10) goto L_0x00f2
            if (r0 <= 0) goto L_0x00f2
        L_0x00cf:
            if (r9 >= 0) goto L_0x00e2
            boolean r0 = r8.isFinished()
            if (r0 == 0) goto L_0x00f2
            android.widget.OverScroller r0 = r6.mScroller
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r8.onAbsorb(r0)
            goto L_0x00f2
        L_0x00e2:
            boolean r0 = r7.isFinished()
            if (r0 == 0) goto L_0x00f2
            android.widget.OverScroller r0 = r6.mScroller
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r7.onAbsorb(r0)
        L_0x00f2:
            android.widget.OverScroller r0 = r6.mScroller
            r0.abortAnimation()
            r6.OooOOo0(r10)
        L_0x00fa:
            android.widget.OverScroller r0 = r6.mScroller
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x0106
            r20.postInvalidateOnAnimation()
            goto L_0x0109
        L_0x0106:
            r6.OooOOo0(r10)
        L_0x0109:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || OooO0O0(keyEvent);
    }

    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.mChildHelper.HISPj7KHQ7(f, f2, z);
    }

    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.mChildHelper.Wja3o2vx62(f, f2);
    }

    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.mChildHelper.eyd3OXAZgV(i, i2, iArr, iArr2, 0);
    }

    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.mChildHelper.BsUTWEAMAI(i, i2, i3, i4, iArr, 0, (int[]) null);
    }

    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.o0000OO0;
        int i2 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i = getPaddingLeft();
            } else {
                i = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate((float) i, (float) min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.o0000OO;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i2 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i2 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, DECELERATION_RATE);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    public final void eyd3OXAZgV(View view, int i, int i2, int[] iArr, int i3) {
        OooO00o(i, i2, iArr, (int[]) null, i3);
    }

    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return DECELERATION_RATE;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        return this.mParentHelper.HISPj7KHQ7();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return DECELERATION_RATE;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.mVerticalScrollFactor == DECELERATION_RATE) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.mVerticalScrollFactor = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.mVerticalScrollFactor;
    }

    public final boolean hasNestedScrollingParent() {
        return this.mChildHelper.cWbN6pumKk(0);
    }

    public final boolean isNestedScrollingEnabled() {
        return this.mChildHelper.SJowARcXwM();
    }

    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsLaidOut = false;
    }

    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        float f;
        int i2;
        boolean z = false;
        if (motionEvent.getAction() == 8 && !this.mIsBeingDragged) {
            if ((motionEvent.getSource() & 2) == 2) {
                i2 = 9;
                f = motionEvent.getAxisValue(9);
                i = (int) motionEvent.getX();
            } else if ((motionEvent.getSource() & PdfFormField.FF_DONOTSPELLCHECK) == 4194304) {
                i2 = 26;
                float axisValue = motionEvent.getAxisValue(26);
                i = getWidth() / 2;
                f = axisValue;
            } else {
                i2 = 0;
                i = 0;
                f = 0.0f;
            }
            if (f != DECELERATION_RATE) {
                int verticalScrollFactorCompat = (int) (getVerticalScrollFactorCompat() * f);
                if ((motionEvent.getSource() & 8194) == 8194) {
                    z = true;
                }
                OooOO0o(-verticalScrollFactorCompat, i, 1, z);
                if (i2 != 0) {
                    this.o0000OOO.HISPj7KHQ7(motionEvent, i2);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.mIsBeingDragged) {
            return true;
        }
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.mActivePointerId;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        if (findPointerIndex == -1) {
                            Log.e(TAG, "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                        } else {
                            int y = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y - this.mLastMotionY) > this.mTouchSlop && (2 & getNestedScrollAxes()) == 0) {
                                this.mIsBeingDragged = true;
                                this.mLastMotionY = y;
                                if (this.mVelocityTracker == null) {
                                    this.mVelocityTracker = VelocityTracker.obtain();
                                }
                                this.mVelocityTracker.addMovement(motionEvent);
                                this.mNestedYOffset = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i != 3) {
                    if (i == 6) {
                        OooO0oo(motionEvent);
                    }
                }
            }
            this.mIsBeingDragged = false;
            this.mActivePointerId = -1;
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.mVelocityTracker = null;
            }
            if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            OooOOo0(0);
        } else {
            int y2 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y2 >= childAt.getTop() - scrollY && y2 < childAt.getBottom() - scrollY && x >= childAt.getLeft() && x < childAt.getRight()) {
                    this.mLastMotionY = y2;
                    this.mActivePointerId = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.mVelocityTracker;
                    if (velocityTracker2 == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    this.mScroller.computeScrollOffset();
                    if (!OooOOOo(motionEvent) && this.mScroller.isFinished()) {
                        z = false;
                    }
                    this.mIsBeingDragged = z;
                    OooOOOO(2, 0);
                }
            }
            if (!OooOOOo(motionEvent) && this.mScroller.isFinished()) {
                z = false;
            }
            this.mIsBeingDragged = z;
            VelocityTracker velocityTracker3 = this.mVelocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.mVelocityTracker = null;
            }
        }
        return this.mIsBeingDragged;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = 0;
        this.mIsLayoutDirty = false;
        View view = this.mChildToScrollTo;
        if (view != null && OooO0o0(view, this)) {
            View view2 = this.mChildToScrollTo;
            view2.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            int OyIbF7L6XB = OyIbF7L6XB(this.mTempRect);
            if (OyIbF7L6XB != 0) {
                scrollBy(0, OyIbF7L6XB);
            }
        }
        this.mChildToScrollTo = null;
        if (!this.mIsLaidOut) {
            if (this.mSavedState != null) {
                scrollTo(getScrollX(), this.mSavedState.o0000OO0);
                this.mSavedState = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i5 = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i5 && scrollY >= 0) {
                i6 = paddingTop + scrollY > i5 ? i5 - paddingTop : scrollY;
            }
            if (i6 != scrollY) {
                scrollTo(getScrollX(), i6);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.mIsLaidOut = true;
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mFillViewport && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(DECELERATION_RATE, f2, true);
        OooO0OO((int) f2);
        return true;
    }

    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.mChildHelper.Wja3o2vx62(f, f2);
    }

    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        OooO00o(i, i2, iArr, (int[]) null, 0);
    }

    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        OooO0oO(i4, 0, (int[]) null);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i) {
        Wja3o2vx62(view, view2, i, 0);
    }

    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, (View) null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (findNextFocus != null && !(true ^ OooO0o(0, findNextFocus, getHeight()))) {
            return findNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mSavedState = savedState;
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, androidx.core.widget.NestedScrollView$SavedState, android.os.Parcelable] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.o0000OO0 = getScrollY();
        return baseSavedState;
    }

    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.mOnScrollChangeListener != null) {
            throw null;
        }
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && OooO0o(0, findFocus, i4)) {
            findFocus.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(findFocus, this.mTempRect);
            int OyIbF7L6XB = OyIbF7L6XB(this.mTempRect);
            if (OyIbF7L6XB == 0) {
                return;
            }
            if (this.mSmoothScrollingEnabled) {
                OooOOO(0, OyIbF7L6XB, false);
            } else {
                scrollBy(0, OyIbF7L6XB);
            }
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return R7N8DF4OVS(view, view2, i, 0);
    }

    public final void onStopNestedScroll(View view) {
        HISPj7KHQ7(0, view);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        MotionEvent motionEvent2 = motionEvent;
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mNestedYOffset = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f = DECELERATION_RATE;
        obtain.offsetLocation(DECELERATION_RATE, (float) this.mNestedYOffset);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.o0000OO;
            EdgeEffect edgeEffect2 = this.o0000OO0;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumVelocity);
                int yVelocity = (int) velocityTracker.getYVelocity(this.mActivePointerId);
                if (Math.abs(yVelocity) >= this.mMinimumVelocity) {
                    if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) != DECELERATION_RATE) {
                        if (OooOOO0(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            OooO0OO(-yVelocity);
                        }
                    } else if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) != DECELERATION_RATE) {
                        int i = -yVelocity;
                        if (OooOOO0(edgeEffect, i)) {
                            edgeEffect.onAbsorb(i);
                        } else {
                            OooO0OO(i);
                        }
                    } else {
                        int i2 = -yVelocity;
                        float f2 = (float) i2;
                        if (!this.mChildHelper.Wja3o2vx62(DECELERATION_RATE, f2)) {
                            dispatchNestedFling(DECELERATION_RATE, f2, true);
                            OooO0OO(i2);
                        }
                    }
                } else if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.mActivePointerId = -1;
                this.mIsBeingDragged = false;
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mVelocityTracker = null;
                }
                OooOOo0(0);
                this.o0000OO0.onRelease();
                this.o0000OO.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent2.findPointerIndex(this.mActivePointerId);
                if (findPointerIndex == -1) {
                    Log.e(TAG, "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent2.getY(findPointerIndex);
                    int i3 = this.mLastMotionY - y;
                    float x = motionEvent2.getX(findPointerIndex) / ((float) getWidth());
                    float height = ((float) i3) / ((float) getHeight());
                    if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) != DECELERATION_RATE) {
                        float f3 = -C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect2, -height, x);
                        if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) == DECELERATION_RATE) {
                            edgeEffect2.onRelease();
                        }
                        f = f3;
                    } else if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) != DECELERATION_RATE) {
                        float cWbN6pumKk = C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect, height, 1.0f - x);
                        if (C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) == DECELERATION_RATE) {
                            edgeEffect.onRelease();
                        }
                        f = cWbN6pumKk;
                    }
                    int round = Math.round(f * ((float) getHeight()));
                    if (round != 0) {
                        invalidate();
                    }
                    int i4 = i3 - round;
                    if (!this.mIsBeingDragged && Math.abs(i4) > this.mTouchSlop) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.mIsBeingDragged = true;
                        i4 = i4 > 0 ? i4 - this.mTouchSlop : i4 + this.mTouchSlop;
                    }
                    if (this.mIsBeingDragged) {
                        int OooOO0o = OooOO0o(i4, (int) motionEvent2.getX(findPointerIndex), 0, false);
                        this.mLastMotionY = y - OooOO0o;
                        this.mNestedYOffset += OooOO0o;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.mIsBeingDragged && getChildCount() > 0 && this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.mActivePointerId = -1;
                this.mIsBeingDragged = false;
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.mVelocityTracker = null;
                }
                OooOOo0(0);
                this.o0000OO0.onRelease();
                this.o0000OO.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.mLastMotionY = (int) motionEvent2.getY(actionIndex);
                this.mActivePointerId = motionEvent2.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                OooO0oo(motionEvent);
                this.mLastMotionY = (int) motionEvent2.getY(motionEvent2.findPointerIndex(this.mActivePointerId));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            if (this.mIsBeingDragged && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                OooOOo0(1);
            }
            int pointerId = motionEvent2.getPointerId(0);
            this.mLastMotionY = (int) motionEvent.getY();
            this.mActivePointerId = pointerId;
            OooOOOO(2, 0);
        }
        VelocityTracker velocityTracker4 = this.mVelocityTracker;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void requestChildFocus(View view, View view2) {
        if (!this.mIsLayoutDirty) {
            view2.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            int OyIbF7L6XB = OyIbF7L6XB(this.mTempRect);
            if (OyIbF7L6XB != 0) {
                scrollBy(0, OyIbF7L6XB);
            }
        } else {
            this.mChildToScrollTo = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int OyIbF7L6XB = OyIbF7L6XB(rect);
        boolean z2 = OyIbF7L6XB != 0;
        if (z2) {
            if (z) {
                scrollBy(0, OyIbF7L6XB);
            } else {
                OooOOO(0, OyIbF7L6XB, false);
            }
        }
        return z2;
    }

    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void requestLayout() {
        this.mIsLayoutDirty = true;
        super.requestLayout();
    }

    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i != getScrollX() || i2 != getScrollY()) {
                super.scrollTo(i, i2);
            }
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.mFillViewport) {
            this.mFillViewport = z;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z) {
        this.mChildHelper.OyIbF7L6XB(z);
    }

    public void setOnScrollChangeListener(C1588OyIbF7L6XB oyIbF7L6XB) {
        this.mOnScrollChangeListener = oyIbF7L6XB;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.mSmoothScrollingEnabled = z;
    }

    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean startNestedScroll(int i) {
        return this.mChildHelper.OooO00o(i, 0);
    }

    public final void stopNestedScroll() {
        OooOOo0(0);
    }

    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
