package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.R;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.itextpdf.text.pdf.PdfFormField;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000OoOO.C1459OyIbF7L6XB;
import oOOO0O0O.o000Oooo.C1521OooOOo;
import oOOO0O0O.o000Oooo.C1522OooOOo0;
import oOOO0O0O.o000Oooo.C1529OooOoOO;
import oOOO0O0O.o000Oooo.C1543OoooO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1551OoooOoO;
import oOOO0O0O.o000o00O.C1583BsUTWEAMAI;
import oOOO0O0O.o000o00o.C1594HISPj7KHQ7;
import oOOO0O0O.o000o0O0.C1601R7N8DF4OVS;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2377HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2428OoooOoO;
import oOOO0O0O.o00OoO.C2429OoooOoo;
import oOOO0O0O.o00OoO.C2430Ooooo00;
import oOOO0O0O.o00OoO.C2431Ooooo0o;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.C2437OoooooO;
import oOOO0O0O.o00OoO.C2438Ooooooo;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.C2450o00ooo;
import oOOO0O0O.o00OoO.C2451o0ooOO0;
import oOOO0O0O.o00OoO.C2453ooOO;
import oOOO0O0O.o00OoO.o00000;
import oOOO0O0O.o00OoO.o00000O;
import oOOO0O0O.o00OoO.o00000O0;
import oOOO0O0O.o00OoO.o000oOoO;
import oOOO0O0O.o00OoO.o00O0O;
import oOOO0O0O.o00OoO.o00Oo0;
import oOOO0O0O.o00OoO.o00oO0O;
import oOOO0O0O.o00OoO.o0OoOo0;
import oOOO0O0O.o00OoO.oo000o;

public class RecyclerView extends ViewGroup implements C1529OooOoOO, C1522OooOOo0 {
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final float DECELERATION_RATE = ((float) (Math.log(0.78d) / Math.log(0.9d)));
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    private static final int[] NESTED_SCROLLING_ATTRS = {16843830};
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled = false;
    static final C2450o00ooo sDefaultEdgeEffectFactory = new Object();
    static final Interpolator sQuinticInterpolator = new C1601R7N8DF4OVS(3);
    static boolean sVerboseLoggingEnabled = false;
    o00oO0O mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    OooO0OO mAdapter;
    HISPj7KHQ7 mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private C2428OoooOoO mChildDrawingOrderCallback;
    Wja3o2vx62 mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private C2429OoooOoo mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    R7N8DF4OVS mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private o0OoOo0 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    C0368OooO0Oo mItemAnimator;
    private C2430Ooooo00 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<C2432OooooO0> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    C0369OooO0o0 mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C0370OooO0oO mObserver;
    private List<C2437OoooooO> mOnChildAttachStateListeners;
    private C2438Ooooooo mOnFlingListener;
    private final ArrayList<o0OoOo0> mOnItemTouchListeners;
    final List<C0372OooOO0o> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    BsUTWEAMAI mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final OooO0o mRecycler;
    o00Oo0 mRecyclerListener;
    final List<o00Oo0> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private OnScrollListener mScrollListener;
    private List<OnScrollListener> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private C1521OooOOo mScrollingChildHelper;
    final C2448o00o0O mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final OooOO0O mViewFlinger;
    private final o00000O0 mViewInfoProcessCallback;
    final o00000O mViewInfoStore;

    public static abstract class OnScrollListener {
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public Parcelable o0000OO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = parcel.readParcelable(classLoader == null ? C0369OooO0o0.class.getClassLoader() : classLoader);
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.o0000OO, 0);
        }
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [oOOO0O0O.o00OoO.o00ooo, java.lang.Object] */
    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
    }

    public RecyclerView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void addAnimatingView(C0372OooOO0o oooOO0o) {
        View view = oooOO0o.itemView;
        boolean z = view.getParent() == this;
        this.mRecycler.OooO0o(getChildViewHolder(view));
        if (oooOO0o.isTmpDetached()) {
            this.mChildHelper.Wja3o2vx62(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.mChildHelper.HISPj7KHQ7(view, -1, true);
        } else {
            Wja3o2vx62 wja3o2vx62 = this.mChildHelper;
            int indexOfChild = wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7.indexOfChild(view);
            if (indexOfChild >= 0) {
                wja3o2vx62.Wja3o2vx62.SJowARcXwM(indexOfChild);
                wja3o2vx62.OyIbF7L6XB(view);
                return;
            }
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    private void animateChange(C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2, C2431Ooooo0o ooooo0o, C2431Ooooo0o ooooo0o2, boolean z, boolean z2) {
        int i;
        int i2;
        oooOO0o.setIsRecyclable(false);
        if (z) {
            addAnimatingView(oooOO0o);
        }
        if (oooOO0o != oooOO0o2) {
            if (z2) {
                addAnimatingView(oooOO0o2);
            }
            oooOO0o.mShadowedHolder = oooOO0o2;
            addAnimatingView(oooOO0o);
            this.mRecycler.OooO0o(oooOO0o);
            oooOO0o2.setIsRecyclable(false);
            oooOO0o2.mShadowingHolder = oooOO0o;
        }
        C2451o0ooOO0 o0oooo0 = (C2451o0ooOO0) this.mItemAnimator;
        o0oooo0.getClass();
        int i3 = ooooo0o.HISPj7KHQ7;
        int i4 = ooooo0o.Wja3o2vx62;
        if (oooOO0o2.shouldIgnore()) {
            int i5 = ooooo0o.HISPj7KHQ7;
            i = ooooo0o.Wja3o2vx62;
            i2 = i5;
        } else {
            i2 = ooooo0o2.HISPj7KHQ7;
            i = ooooo0o2.Wja3o2vx62;
        }
        if (o0oooo0.OooO0oo(oooOO0o, oooOO0o2, i3, i4, i2, i)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(C0372OooOO0o oooOO0o) {
        WeakReference<RecyclerView> weakReference = oooOO0o.mNestedRecyclerView;
        if (weakReference != null) {
            View view = weakReference.get();
            while (view != null) {
                if (view != oooOO0o.itemView) {
                    ViewParent parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                } else {
                    return;
                }
            }
            oooOO0o.mNestedRecyclerView = null;
        }
    }

    private int consumeFlingInStretch(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) != DECELERATION_RATE) {
            int round = Math.round(C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect, (((float) (-i)) * FLING_DESTRETCH_FACTOR) / ((float) i2), 0.5f) * (((float) (-i2)) / FLING_DESTRETCH_FACTOR));
            if (round != i) {
                edgeEffect.finish();
            }
            return i - round;
        } else if (i >= 0 || edgeEffect2 == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) == DECELERATION_RATE) {
            return i;
        } else {
            float f = (float) i2;
            float f2 = (((float) i) * FLING_DESTRETCH_FACTOR) / f;
            int round2 = Math.round(C1583BsUTWEAMAI.cWbN6pumKk(edgeEffect2, f2, 0.5f) * (f / FLING_DESTRETCH_FACTOR));
            if (round2 != i) {
                edgeEffect2.finish();
            }
            return i - round2;
        }
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Object[] objArr;
        Constructor<? extends U> constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String fullClassName = getFullClassName(context, trim);
                try {
                    Class<? extends U> asSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(C0369OooO0o0.class);
                    try {
                        constructor = asSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                    } catch (NoSuchMethodException e) {
                        objArr = null;
                        constructor = asSubclass.getConstructor((Class[]) null);
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((C0369OooO0o0) constructor.newInstance(objArr));
                } catch (NoSuchMethodException e2) {
                    e2.initCause(e);
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e2);
                } catch (ClassNotFoundException e3) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e3);
                } catch (InvocationTargetException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e4);
                } catch (InstantiationException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e6);
                } catch (ClassCastException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e7);
                }
            }
        }
    }

    private boolean didChildRangeChange(int i, int i2) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i != 0 && isAccessibilityEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            obtain.setContentChangeTypes(i);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [java.lang.Object, oOOO0O0O.o00OoO.Ooooo0o] */
    /* JADX WARNING: type inference failed for: r4v15, types: [java.lang.Object, oOOO0O0O.o00OoO.Ooooo0o] */
    private void dispatchLayoutStep1() {
        o00000 o00000;
        boolean z = true;
        this.mState.HISPj7KHQ7(1);
        fillRemainingScrollValues(this.mState);
        this.mState.OyIbF7L6XB = false;
        startInterceptRequestLayout();
        o00000O o00000o = this.mViewInfoStore;
        o00000o.HISPj7KHQ7.clear();
        o00000o.Wja3o2vx62.HISPj7KHQ7();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        C2448o00o0O o00o0o = this.mState;
        if (!o00o0o.OooO00o || !this.mItemsChanged) {
            z = false;
        }
        o00o0o.SJowARcXwM = z;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        o00o0o.cWbN6pumKk = o00o0o.OooO0O0;
        o00o0o.BsUTWEAMAI = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.OooO00o) {
            int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
            for (int i = 0; i < BsUTWEAMAI; i++) {
                C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.DxDJysLV5r(i));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    C0368OooO0Oo oooO0Oo = this.mItemAnimator;
                    C0368OooO0Oo.HISPj7KHQ7(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    oooO0Oo.getClass();
                    ? obj = new Object();
                    obj.HISPj7KHQ7(childViewHolderInt);
                    C0787OooOOo oooOOo = this.mViewInfoStore.HISPj7KHQ7;
                    o00000 o000002 = (o00000) oooOOo.get(childViewHolderInt);
                    if (o000002 == null) {
                        o000002 = o00000.HISPj7KHQ7();
                        oooOOo.put(childViewHolderInt, o000002);
                    }
                    o000002.Wja3o2vx62 = obj;
                    o000002.HISPj7KHQ7 |= 4;
                    if (this.mState.SJowARcXwM && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.Wja3o2vx62.cWbN6pumKk(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.OooO0O0) {
            saveOldPositions();
            C2448o00o0O o00o0o2 = this.mState;
            boolean z2 = o00o0o2.R7N8DF4OVS;
            o00o0o2.R7N8DF4OVS = false;
            this.mLayout.onLayoutChildren(this.mRecycler, o00o0o2);
            this.mState.R7N8DF4OVS = z2;
            for (int i2 = 0; i2 < this.mChildHelper.BsUTWEAMAI(); i2++) {
                C0372OooOO0o childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.DxDJysLV5r(i2));
                if (!childViewHolderInt2.shouldIgnore() && ((o00000 = (o00000) this.mViewInfoStore.HISPj7KHQ7.get(childViewHolderInt2)) == null || (o00000.HISPj7KHQ7 & 4) == 0)) {
                    C0368OooO0Oo.HISPj7KHQ7(childViewHolderInt2);
                    boolean hasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    C0368OooO0Oo oooO0Oo2 = this.mItemAnimator;
                    childViewHolderInt2.getUnmodifiedPayloads();
                    oooO0Oo2.getClass();
                    ? obj2 = new Object();
                    obj2.HISPj7KHQ7(childViewHolderInt2);
                    if (hasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, obj2);
                    } else {
                        C0787OooOOo oooOOo2 = this.mViewInfoStore.HISPj7KHQ7;
                        o00000 o000003 = (o00000) oooOOo2.get(childViewHolderInt2);
                        if (o000003 == null) {
                            o000003 = o00000.HISPj7KHQ7();
                            oooOOo2.put(childViewHolderInt2, o000003);
                        }
                        o000003.HISPj7KHQ7 |= 2;
                        o000003.Wja3o2vx62 = obj2;
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.DxDJysLV5r = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.HISPj7KHQ7(6);
        this.mAdapterHelper.eyd3OXAZgV();
        this.mState.BsUTWEAMAI = this.mAdapter.getItemCount();
        this.mState.eyd3OXAZgV = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.o0000OO;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        C2448o00o0O o00o0o = this.mState;
        o00o0o.cWbN6pumKk = false;
        this.mLayout.onLayoutChildren(this.mRecycler, o00o0o);
        C2448o00o0O o00o0o2 = this.mState;
        o00o0o2.R7N8DF4OVS = false;
        o00o0o2.OooO00o = o00o0o2.OooO00o && this.mItemAnimator != null;
        o00o0o2.DxDJysLV5r = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    /* JADX WARNING: type inference failed for: r3v11, types: [java.lang.Object, oOOO0O0O.o00OoO.Ooooo0o] */
    private void dispatchLayoutStep3() {
        RecyclerView recyclerView;
        boolean z;
        int i;
        int i2;
        this.mState.HISPj7KHQ7(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C2448o00o0O o00o0o = this.mState;
        o00o0o.DxDJysLV5r = 1;
        if (o00o0o.OooO00o) {
            for (int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI() - 1; BsUTWEAMAI >= 0; BsUTWEAMAI--) {
                C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.DxDJysLV5r(BsUTWEAMAI));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    this.mItemAnimator.getClass();
                    ? obj = new Object();
                    obj.HISPj7KHQ7(childViewHolderInt);
                    C0372OooOO0o oooOO0o = (C0372OooOO0o) this.mViewInfoStore.Wja3o2vx62.DxDJysLV5r(changedHolderKey);
                    if (oooOO0o == null || oooOO0o.shouldIgnore()) {
                        this.mViewInfoStore.HISPj7KHQ7(childViewHolderInt, obj);
                    } else {
                        o00000 o00000 = (o00000) this.mViewInfoStore.HISPj7KHQ7.get(oooOO0o);
                        boolean z2 = (o00000 == null || (o00000.HISPj7KHQ7 & 1) == 0) ? false : true;
                        o00000 o000002 = (o00000) this.mViewInfoStore.HISPj7KHQ7.get(childViewHolderInt);
                        boolean z3 = (o000002 == null || (o000002.HISPj7KHQ7 & 1) == 0) ? false : true;
                        if (!z2 || oooOO0o != childViewHolderInt) {
                            C2431Ooooo0o Wja3o2vx62 = this.mViewInfoStore.Wja3o2vx62(oooOO0o, 4);
                            this.mViewInfoStore.HISPj7KHQ7(childViewHolderInt, obj);
                            C2431Ooooo0o Wja3o2vx622 = this.mViewInfoStore.Wja3o2vx62(childViewHolderInt, 8);
                            if (Wja3o2vx62 == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, oooOO0o);
                            } else {
                                animateChange(oooOO0o, childViewHolderInt, Wja3o2vx62, Wja3o2vx622, z2, z3);
                            }
                        } else {
                            this.mViewInfoStore.HISPj7KHQ7(childViewHolderInt, obj);
                        }
                    }
                }
            }
            o00000O o00000o = this.mViewInfoStore;
            o00000O0 o00000o0 = this.mViewInfoProcessCallback;
            C0787OooOOo oooOOo = o00000o.HISPj7KHQ7;
            for (int size = oooOOo.size() - 1; size >= 0; size--) {
                C0372OooOO0o oooOO0o2 = (C0372OooOO0o) oooOOo.SJowARcXwM(size);
                o00000 o000003 = (o00000) oooOOo.OooO00o(size);
                int i3 = o000003.HISPj7KHQ7;
                if ((i3 & 3) == 3) {
                    RecyclerView recyclerView2 = ((o000oOoO) o00000o0).HISPj7KHQ7;
                    recyclerView2.mLayout.removeAndRecycleView(oooOO0o2.itemView, recyclerView2.mRecycler);
                } else if ((i3 & 1) != 0) {
                    C2431Ooooo0o ooooo0o = o000003.Wja3o2vx62;
                    if (ooooo0o == null) {
                        RecyclerView recyclerView3 = ((o000oOoO) o00000o0).HISPj7KHQ7;
                        recyclerView3.mLayout.removeAndRecycleView(oooOO0o2.itemView, recyclerView3.mRecycler);
                    } else {
                        C2431Ooooo0o ooooo0o2 = o000003.eyd3OXAZgV;
                        RecyclerView recyclerView4 = ((o000oOoO) o00000o0).HISPj7KHQ7;
                        recyclerView4.mRecycler.OooO0o(oooOO0o2);
                        recyclerView4.animateDisappearance(oooOO0o2, ooooo0o, ooooo0o2);
                    }
                } else if ((i3 & 14) == 14) {
                    ((o000oOoO) o00000o0).HISPj7KHQ7.animateAppearance(oooOO0o2, o000003.Wja3o2vx62, o000003.eyd3OXAZgV);
                } else if ((i3 & 12) == 12) {
                    C2431Ooooo0o ooooo0o3 = o000003.Wja3o2vx62;
                    C2431Ooooo0o ooooo0o4 = o000003.eyd3OXAZgV;
                    o000oOoO o000oooo = (o000oOoO) o00000o0;
                    o000oooo.getClass();
                    oooOO0o2.setIsRecyclable(false);
                    RecyclerView recyclerView5 = o000oooo.HISPj7KHQ7;
                    if (recyclerView5.mDataSetHasChangedAfterLayout) {
                        C2451o0ooOO0 o0oooo0 = (C2451o0ooOO0) recyclerView5.mItemAnimator;
                        o0oooo0.getClass();
                        int i4 = ooooo0o3.HISPj7KHQ7;
                        int i5 = ooooo0o3.Wja3o2vx62;
                        if (oooOO0o2.shouldIgnore()) {
                            int i6 = ooooo0o3.HISPj7KHQ7;
                            i = ooooo0o3.Wja3o2vx62;
                            i2 = i6;
                        } else {
                            i2 = ooooo0o4.HISPj7KHQ7;
                            i = ooooo0o4.Wja3o2vx62;
                        }
                        C0372OooOO0o oooOO0o3 = oooOO0o2;
                        int i7 = i5;
                        C0372OooOO0o oooOO0o4 = oooOO0o2;
                        RecyclerView recyclerView6 = recyclerView5;
                        if (o0oooo0.OooO0oo(oooOO0o3, oooOO0o4, i4, i7, i2, i)) {
                            recyclerView6.postAnimationRunner();
                        }
                    } else {
                        C2451o0ooOO0 o0oooo02 = (C2451o0ooOO0) recyclerView5.mItemAnimator;
                        o0oooo02.getClass();
                        int i8 = ooooo0o3.HISPj7KHQ7;
                        int i9 = ooooo0o4.HISPj7KHQ7;
                        if (i8 == i9 && ooooo0o3.Wja3o2vx62 == ooooo0o4.Wja3o2vx62) {
                            o0oooo02.DxDJysLV5r(oooOO0o2);
                            z = false;
                            recyclerView = recyclerView5;
                        } else {
                            C0372OooOO0o oooOO0o5 = oooOO0o2;
                            int i10 = i9;
                            int i11 = ooooo0o3.Wja3o2vx62;
                            recyclerView = recyclerView5;
                            z = o0oooo02.OooO(oooOO0o5, i8, i11, i10, ooooo0o4.Wja3o2vx62);
                        }
                        if (z) {
                            recyclerView.postAnimationRunner();
                        }
                    }
                } else if ((i3 & 4) != 0) {
                    C2431Ooooo0o ooooo0o5 = o000003.Wja3o2vx62;
                    RecyclerView recyclerView7 = ((o000oOoO) o00000o0).HISPj7KHQ7;
                    recyclerView7.mRecycler.OooO0o(oooOO0o2);
                    recyclerView7.animateDisappearance(oooOO0o2, ooooo0o5, (C2431Ooooo0o) null);
                } else if ((i3 & 8) != 0) {
                    ((o000oOoO) o00000o0).HISPj7KHQ7.animateAppearance(oooOO0o2, o000003.Wja3o2vx62, o000003.eyd3OXAZgV);
                }
                o000003.HISPj7KHQ7 = 0;
                o000003.Wja3o2vx62 = null;
                o000003.eyd3OXAZgV = null;
                o00000.DxDJysLV5r.HISPj7KHQ7(o000003);
            }
        }
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        C2448o00o0O o00o0o2 = this.mState;
        o00o0o2.Wja3o2vx62 = o00o0o2.BsUTWEAMAI;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        o00o0o2.OooO00o = false;
        o00o0o2.OooO0O0 = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        ArrayList arrayList = this.mRecycler.Wja3o2vx62;
        if (arrayList != null) {
            arrayList.clear();
        }
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0.mPrefetchMaxObservedInInitialPrefetch) {
            oooO0o0.mPrefetchMaxCountObserved = 0;
            oooO0o0.mPrefetchMaxObservedInInitialPrefetch = false;
            this.mRecycler.OooO0oO();
        }
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        o00000O o00000o2 = this.mViewInfoStore;
        o00000o2.HISPj7KHQ7.clear();
        o00000o2.Wja3o2vx62.HISPj7KHQ7();
        int[] iArr = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        o0OoOo0 o0oooo0 = this.mInterceptingOnItemTouchListener;
        if (o0oooo0 != null) {
            o0oooo0.HISPj7KHQ7(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.mInterceptingOnItemTouchListener = null;
            }
            return true;
        } else if (motionEvent.getAction() == 0) {
            return false;
        } else {
            return findInterceptingOnItemTouchListener(motionEvent);
        }
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        int i = 0;
        while (i < size) {
            o0OoOo0 o0oooo0 = this.mOnItemTouchListeners.get(i);
            if (!o0oooo0.eyd3OXAZgV(this, motionEvent) || action == 3) {
                i++;
            } else {
                this.mInterceptingOnItemTouchListener = o0oooo0;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
        if (BsUTWEAMAI == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < BsUTWEAMAI; i3++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.DxDJysLV5r(i3));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView findNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i));
            if (findNestedRecyclerView != null) {
                return findNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        C0372OooOO0o findViewHolderForAdapterPosition;
        C2448o00o0O o00o0o = this.mState;
        int i = o00o0o.OooO0OO;
        if (i == -1) {
            i = 0;
        }
        int Wja3o2vx62 = o00o0o.Wja3o2vx62();
        int i2 = i;
        while (i2 < Wja3o2vx62) {
            C0372OooOO0o findViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i2);
            if (findViewHolderForAdapterPosition2 == null) {
                break;
            } else if (findViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return findViewHolderForAdapterPosition2.itemView;
            } else {
                i2++;
            }
        }
        int min = Math.min(Wja3o2vx62, i);
        while (true) {
            min--;
            if (min < 0 || (findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(min)) == null) {
                return null;
            }
            if (findViewHolderForAdapterPosition.itemView.hasFocusable()) {
                return findViewHolderForAdapterPosition.itemView;
            }
        }
    }

    public static C0372OooOO0o getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((C2435Oooooo) view.getLayoutParams()).HISPj7KHQ7;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        Rect rect2 = oooooo.Wja3o2vx62;
        rect.set((view.getLeft() - rect2.left) - oooooo.leftMargin, (view.getTop() - rect2.top) - oooooo.topMargin, view.getRight() + rect2.right + oooooo.rightMargin, view.getBottom() + rect2.bottom + oooooo.bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    private C1521OooOOo getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new C1521OooOOo(this);
        }
        return this.mScrollingChildHelper;
    }

    private float getSplineFlingDistance(int i) {
        double log = Math.log((double) ((((float) Math.abs(i)) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION)));
        float f = DECELERATION_RATE;
        return (float) (Math.exp((((double) f) / (((double) f) - 1.0d)) * log) * ((double) (this.mPhysicalCoef * SCROLL_FRICTION)));
    }

    private void handleMissingPreInfoForChangeError(long j, C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2) {
        int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
        for (int i = 0; i < BsUTWEAMAI; i++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.DxDJysLV5r(i));
            if (childViewHolderInt != oooOO0o && getChangedHolderKey(childViewHolderInt) == j) {
                OooO0OO oooO0OO = this.mAdapter;
                if (oooO0OO == null || !oooO0OO.hasStableIds()) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(childViewHolderInt);
                    sb.append(" \n View Holder 2:");
                    sb.append(oooOO0o);
                    throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, sb));
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(childViewHolderInt);
                sb2.append(" \n View Holder 2:");
                sb2.append(oooOO0o);
                throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, sb2));
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + oooOO0o2 + " cannot be found but it is necessary for " + oooOO0o + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
        for (int i = 0; i < BsUTWEAMAI; i++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.DxDJysLV5r(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private void initAutofill() {
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (C1543OoooO.HISPj7KHQ7(this) == 0) {
            C1543OoooO.Wja3o2vx62(this, 8);
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new Wja3o2vx62(new o000oOoO(this));
    }

    private boolean isPreferredNextFocus(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || view2 == view || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        char c = 65535;
        int i3 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i4 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            c = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                c = 0;
            }
        }
        if (i == 1) {
            return c < 0 || (c == 0 && i2 * i3 < 0);
        }
        if (i == 2) {
            return c > 0 || (c == 0 && i2 * i3 > 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return c < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return c > 0;
        }
        throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(this, C2371HISPj7KHQ7.OooO(i, "Invalid direction: ")));
    }

    private void nestedScrollByInternal(int i, int i2, MotionEvent motionEvent, int i3) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            int[] iArr = this.mReusableIntPair;
            int i4 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean canScrollHorizontally = oooO0o0.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            boolean z = canScrollVertically ? canScrollHorizontally | true : canScrollHorizontally;
            float height = motionEvent == null ? ((float) getHeight()) / 2.0f : motionEvent.getY();
            float width = motionEvent == null ? ((float) getWidth()) / 2.0f : motionEvent.getX();
            int releaseHorizontalGlow = i - releaseHorizontalGlow(i, height);
            int releaseVerticalGlow = i2 - releaseVerticalGlow(i2, width);
            startNestedScroll(z ? 1 : 0, i3);
            if (dispatchNestedPreScroll(canScrollHorizontally ? releaseHorizontalGlow : 0, canScrollVertically ? releaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, i3)) {
                int[] iArr2 = this.mReusableIntPair;
                releaseHorizontalGlow -= iArr2[0];
                releaseVerticalGlow -= iArr2[1];
            }
            int i5 = canScrollHorizontally ? releaseHorizontalGlow : 0;
            if (canScrollVertically) {
                i4 = releaseVerticalGlow;
            }
            scrollByInternal(i5, i4, motionEvent, i3);
            R7N8DF4OVS r7n8df4ovs = this.mGapWorker;
            if (!(r7n8df4ovs == null || (releaseHorizontalGlow == 0 && releaseVerticalGlow == 0))) {
                r7n8df4ovs.HISPj7KHQ7(this, releaseHorizontalGlow, releaseVerticalGlow);
            }
            stopNestedScroll(i3);
        }
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z;
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.OooO();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.OooO0o();
        } else {
            this.mAdapterHelper.eyd3OXAZgV();
        }
        boolean z2 = true;
        boolean z3 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.OooO00o = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z = this.mDataSetHasChangedAfterLayout) || z3 || this.mLayout.mRequestedSimpleAnimations) && (!z || this.mAdapter.hasStableIds());
        C2448o00o0O o00o0o = this.mState;
        if (!o00o0o.OooO00o || !z3 || this.mDataSetHasChangedAfterLayout || !predictiveItemAnimationsEnabled()) {
            z2 = false;
        }
        o00o0o.OooO0O0 = z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void pullGlows(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r1 >= 0) goto L_0x0021
            r6.ensureLeftGlow()
            android.widget.EdgeEffect r1 = r6.mLeftGlow
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r2 - r9
            oOOO0O0O.o000o00O.C1583BsUTWEAMAI.cWbN6pumKk(r1, r4, r9)
        L_0x001f:
            r9 = r3
            goto L_0x003c
        L_0x0021:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x003b
            r6.ensureRightGlow()
            android.widget.EdgeEffect r1 = r6.mRightGlow
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            oOOO0O0O.o000o00O.C1583BsUTWEAMAI.cWbN6pumKk(r1, r4, r9)
            goto L_0x001f
        L_0x003b:
            r9 = 0
        L_0x003c:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0056
            r6.ensureTopGlow()
            android.widget.EdgeEffect r9 = r6.mTopGlow
            float r1 = -r10
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 / r2
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r7 = r7 / r2
            oOOO0O0O.o000o00O.C1583BsUTWEAMAI.cWbN6pumKk(r9, r1, r7)
            goto L_0x0072
        L_0x0056:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0071
            r6.ensureBottomGlow()
            android.widget.EdgeEffect r9 = r6.mBottomGlow
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r1 = r10 / r1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r2 = r2 - r7
            oOOO0O0O.o000o00O.C1583BsUTWEAMAI.cWbN6pumKk(r9, r1, r2)
            goto L_0x0072
        L_0x0071:
            r3 = r9
        L_0x0072:
            if (r3 != 0) goto L_0x007c
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L_0x007c
            int r7 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r7 == 0) goto L_0x0081
        L_0x007c:
            int r7 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r6.postInvalidateOnAnimation()
        L_0x0081:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.pullGlows(float, float, float, float):void");
    }

    private void recoverFocusFromState() {
        View findViewById;
        if (this.mPreserveFocusAfterLayout && this.mAdapter != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                        if (!this.mChildHelper.OooO0O0(focusedChild)) {
                            return;
                        }
                    } else if (this.mChildHelper.BsUTWEAMAI() == 0) {
                        requestFocus();
                        return;
                    }
                }
                View view = null;
                C0372OooOO0o findViewHolderForItemId = (this.mState.OooO0Oo == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.OooO0Oo);
                if (findViewHolderForItemId != null && !this.mChildHelper.OooO0O0(findViewHolderForItemId.itemView) && findViewHolderForItemId.itemView.hasFocusable()) {
                    view = findViewHolderForItemId.itemView;
                } else if (this.mChildHelper.BsUTWEAMAI() > 0) {
                    view = findNextViewToFocus();
                }
                if (view != null) {
                    int i = this.mState.OooO0o0;
                    if (!(((long) i) == -1 || (findViewById = view.findViewById(i)) == null || !findViewById.isFocusable())) {
                        view = findViewById;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    private void releaseGlows() {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.mLeftGlow.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    private int releaseHorizontalGlow(int i, float f) {
        float height = f / ((float) getHeight());
        float width = ((float) i) / ((float) getWidth());
        EdgeEffect edgeEffect = this.mLeftGlow;
        float f2 = DECELERATION_RATE;
        if (edgeEffect == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) == DECELERATION_RATE) {
            EdgeEffect edgeEffect2 = this.mRightGlow;
            if (!(edgeEffect2 == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) == DECELERATION_RATE)) {
                if (canScrollHorizontally(1)) {
                    this.mRightGlow.onRelease();
                } else {
                    float cWbN6pumKk = C1583BsUTWEAMAI.cWbN6pumKk(this.mRightGlow, width, height);
                    if (C1583BsUTWEAMAI.eyd3OXAZgV(this.mRightGlow) == DECELERATION_RATE) {
                        this.mRightGlow.onRelease();
                    }
                    f2 = cWbN6pumKk;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.mLeftGlow.onRelease();
            } else {
                float f3 = -C1583BsUTWEAMAI.cWbN6pumKk(this.mLeftGlow, -width, 1.0f - height);
                if (C1583BsUTWEAMAI.eyd3OXAZgV(this.mLeftGlow) == DECELERATION_RATE) {
                    this.mLeftGlow.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * ((float) getWidth()));
    }

    private int releaseVerticalGlow(int i, float f) {
        float width = f / ((float) getWidth());
        float height = ((float) i) / ((float) getHeight());
        EdgeEffect edgeEffect = this.mTopGlow;
        float f2 = DECELERATION_RATE;
        if (edgeEffect == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) == DECELERATION_RATE) {
            EdgeEffect edgeEffect2 = this.mBottomGlow;
            if (!(edgeEffect2 == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) == DECELERATION_RATE)) {
                if (canScrollVertically(1)) {
                    this.mBottomGlow.onRelease();
                } else {
                    float cWbN6pumKk = C1583BsUTWEAMAI.cWbN6pumKk(this.mBottomGlow, height, 1.0f - width);
                    if (C1583BsUTWEAMAI.eyd3OXAZgV(this.mBottomGlow) == DECELERATION_RATE) {
                        this.mBottomGlow.onRelease();
                    }
                    f2 = cWbN6pumKk;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.mTopGlow.onRelease();
            } else {
                float f3 = -C1583BsUTWEAMAI.cWbN6pumKk(this.mTopGlow, -height, width);
                if (C1583BsUTWEAMAI.eyd3OXAZgV(this.mTopGlow) == DECELERATION_RATE) {
                    this.mTopGlow.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * ((float) getHeight()));
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C2435Oooooo) {
            C2435Oooooo oooooo = (C2435Oooooo) layoutParams;
            if (!oooooo.eyd3OXAZgV) {
                Rect rect = this.mTempRect;
                int i = rect.left;
                Rect rect2 = oooooo.Wja3o2vx62;
                rect.left = i - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        C2448o00o0O o00o0o = this.mState;
        o00o0o.OooO0Oo = -1;
        o00o0o.OooO0OO = -1;
        o00o0o.OooO0o0 = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        C0372OooOO0o oooOO0o = null;
        View focusedChild = (!this.mPreserveFocusAfterLayout || !hasFocus() || this.mAdapter == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            oooOO0o = findContainingViewHolder(focusedChild);
        }
        if (oooOO0o == null) {
            resetFocusInfo();
            return;
        }
        this.mState.OooO0Oo = this.mAdapter.hasStableIds() ? oooOO0o.getItemId() : -1;
        this.mState.OooO0OO = this.mDataSetHasChangedAfterLayout ? -1 : oooOO0o.isRemoved() ? oooOO0o.mOldPosition : oooOO0o.getAbsoluteAdapterPosition();
        this.mState.OooO0o0 = getDeepestFocusedViewWithId(oooOO0o.itemView);
    }

    private void setAdapterInternal(OooO0OO oooO0OO, boolean z, boolean z2) {
        OooO0OO oooO0OO2 = this.mAdapter;
        if (oooO0OO2 != null) {
            oooO0OO2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.OooO();
        OooO0OO oooO0OO3 = this.mAdapter;
        this.mAdapter = oooO0OO;
        if (oooO0OO != null) {
            oooO0OO.registerAdapterDataObserver(this.mObserver);
            oooO0OO.onAttachedToRecyclerView(this);
        }
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.onAdapterChanged(oooO0OO3, this.mAdapter);
        }
        OooO0o oooO0o = this.mRecycler;
        OooO0OO oooO0OO4 = this.mAdapter;
        oooO0o.HISPj7KHQ7.clear();
        oooO0o.SJowARcXwM();
        oooO0o.cWbN6pumKk(oooO0OO3, true);
        o00O0O eyd3OXAZgV = oooO0o.eyd3OXAZgV();
        if (oooO0OO3 != null) {
            eyd3OXAZgV.Wja3o2vx62--;
        }
        if (!z && eyd3OXAZgV.Wja3o2vx62 == 0) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = eyd3OXAZgV.HISPj7KHQ7;
                if (i >= sparseArray.size()) {
                    break;
                }
                C2453ooOO oooo = (C2453ooOO) sparseArray.valueAt(i);
                Iterator it2 = oooo.HISPj7KHQ7.iterator();
                while (it2.hasNext()) {
                    C1594HISPj7KHQ7.HISPj7KHQ7(((C0372OooOO0o) it2.next()).itemView);
                }
                oooo.HISPj7KHQ7.clear();
                i++;
            }
        }
        if (oooO0OO4 != null) {
            eyd3OXAZgV.Wja3o2vx62++;
        } else {
            eyd3OXAZgV.getClass();
        }
        oooO0o.R7N8DF4OVS();
        this.mState.R7N8DF4OVS = true;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        sDebugAssertionsEnabled = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        sVerboseLoggingEnabled = z;
    }

    private boolean shouldAbsorb(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        return getSplineFlingDistance(-i) < C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) * ((float) i2);
    }

    private boolean stopGlowAnimations(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect) == DECELERATION_RATE || canScrollHorizontally(-1)) {
            z = false;
        } else {
            C1583BsUTWEAMAI.cWbN6pumKk(this.mLeftGlow, DECELERATION_RATE, 1.0f - (motionEvent.getY() / ((float) getHeight())));
            z = true;
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (!(edgeEffect2 == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect2) == DECELERATION_RATE || canScrollHorizontally(1))) {
            C1583BsUTWEAMAI.cWbN6pumKk(this.mRightGlow, DECELERATION_RATE, motionEvent.getY() / ((float) getHeight()));
            z = true;
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (!(edgeEffect3 == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect3) == DECELERATION_RATE || canScrollVertically(-1))) {
            C1583BsUTWEAMAI.cWbN6pumKk(this.mTopGlow, DECELERATION_RATE, motionEvent.getX() / ((float) getWidth()));
            z = true;
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 == null || C1583BsUTWEAMAI.eyd3OXAZgV(edgeEffect4) == DECELERATION_RATE || canScrollVertically(1)) {
            return z;
        }
        C1583BsUTWEAMAI.cWbN6pumKk(this.mBottomGlow, DECELERATION_RATE, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    private void stopScrollersInternal() {
        OooOO0O oooOO0O = this.mViewFlinger;
        oooOO0O.o0000OOO.removeCallbacks(oooOO0O);
        oooOO0O.o0000OO0.abortAnimation();
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.stopSmoothScroller();
        }
    }

    public void absorbGlows(int i, int i2) {
        if (i < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i);
            }
        } else if (i > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i2);
            }
        }
        if (i != 0 || i2 != 0) {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 == null || !oooO0o0.onAddFocusables(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    public void addItemDecoration(C2432OooooO0 oooooO0, int i) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.mItemDecorations.add(oooooO0);
        } else {
            this.mItemDecorations.add(i, oooooO0);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(C2437OoooooO ooooooO) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(ooooooO);
    }

    public void addOnItemTouchListener(o0OoOo0 o0oooo0) {
        this.mOnItemTouchListeners.add(o0oooo0);
    }

    public void addOnScrollListener(OnScrollListener onScrollListener) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(onScrollListener);
    }

    public void addRecyclerListener(o00Oo0 o00oo0) {
        eyd3OXAZgV.OooO00o(o00oo0 != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(o00oo0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void animateAppearance(androidx.recyclerview.widget.C0372OooOO0o r8, oOOO0O0O.o00OoO.C2431Ooooo0o r9, oOOO0O0O.o00OoO.C2431Ooooo0o r10) {
        /*
            r7 = this;
            r0 = 0
            r8.setIsRecyclable(r0)
            androidx.recyclerview.widget.OooO0Oo r0 = r7.mItemAnimator
            r1 = r0
            oOOO0O0O.o00OoO.o0ooOO0 r1 = (oOOO0O0O.o00OoO.C2451o0ooOO0) r1
            if (r9 == 0) goto L_0x0024
            r1.getClass()
            int r3 = r9.HISPj7KHQ7
            int r5 = r10.HISPj7KHQ7
            if (r3 != r5) goto L_0x001a
            int r0 = r9.Wja3o2vx62
            int r2 = r10.Wja3o2vx62
            if (r0 == r2) goto L_0x0024
        L_0x001a:
            int r4 = r9.Wja3o2vx62
            int r6 = r10.Wja3o2vx62
            r2 = r8
            boolean r8 = r1.OooO(r2, r3, r4, r5, r6)
            goto L_0x0028
        L_0x0024:
            r1.OooO0oO(r8)
            r8 = 1
        L_0x0028:
            if (r8 == 0) goto L_0x002d
            r7.postAnimationRunner()
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.animateAppearance(androidx.recyclerview.widget.OooOO0o, oOOO0O0O.o00OoO.Ooooo0o, oOOO0O0O.o00OoO.Ooooo0o):void");
    }

    public void animateDisappearance(C0372OooOO0o oooOO0o, C2431Ooooo0o ooooo0o, C2431Ooooo0o ooooo0o2) {
        boolean z;
        addAnimatingView(oooOO0o);
        oooOO0o.setIsRecyclable(false);
        C2451o0ooOO0 o0oooo0 = (C2451o0ooOO0) this.mItemAnimator;
        o0oooo0.getClass();
        int i = ooooo0o.HISPj7KHQ7;
        int i2 = ooooo0o.Wja3o2vx62;
        View view = oooOO0o.itemView;
        int left = ooooo0o2 == null ? view.getLeft() : ooooo0o2.HISPj7KHQ7;
        int top = ooooo0o2 == null ? view.getTop() : ooooo0o2.Wja3o2vx62;
        if (oooOO0o.isRemoved() || (i == left && i2 == top)) {
            o0oooo0.OooOO0(oooOO0o);
            z = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z = o0oooo0.OooO(oooOO0o, i, i2, left, top);
        }
        if (z) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
        }
        throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, C2371HISPj7KHQ7.OooOO0O(str)));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str == null) {
                throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
            }
            throw new IllegalStateException(str);
        } else if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder(""))));
        }
    }

    public boolean canReuseUpdatedViewHolder(C0372OooOO0o oooOO0o) {
        C0368OooO0Oo oooO0Oo = this.mItemAnimator;
        return oooO0Oo == null || oooO0Oo.Wja3o2vx62(oooOO0o, oooOO0o.getUnmodifiedPayloads());
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C2435Oooooo) && this.mLayout.checkLayoutParams((C2435Oooooo) layoutParams);
    }

    public void clearOldPositions() {
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        for (int i = 0; i < SJowARcXwM; i++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        OooO0o oooO0o = this.mRecycler;
        ArrayList arrayList = oooO0o.eyd3OXAZgV;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0372OooOO0o) arrayList.get(i2)).clearOldPosition();
        }
        ArrayList arrayList2 = oooO0o.HISPj7KHQ7;
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((C0372OooOO0o) arrayList2.get(i3)).clearOldPosition();
        }
        ArrayList arrayList3 = oooO0o.Wja3o2vx62;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((C0372OooOO0o) oooO0o.Wja3o2vx62.get(i4)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<C2437OoooooO> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    public int computeHorizontalScrollExtent() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null && oooO0o0.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    public int computeHorizontalScrollOffset() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null && oooO0o0.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    public int computeHorizontalScrollRange() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null && oooO0o0.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    public int computeVerticalScrollExtent() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null && oooO0o0.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    public int computeVerticalScrollOffset() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null && oooO0o0.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    public int computeVerticalScrollRange() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null && oooO0o0.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.mLeftGlow.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.mRightGlow.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.mTopGlow.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.mBottomGlow.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public int consumeFlingInHorizontalStretch(int i) {
        return consumeFlingInStretch(i, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i) {
        return consumeFlingInStretch(i, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            int i = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            Trace.endSection();
        } else if (this.mAdapterHelper.SJowARcXwM()) {
            if (this.mAdapterHelper.cWbN6pumKk(4) && !this.mAdapterHelper.cWbN6pumKk(11)) {
                int i2 = C1459OyIbF7L6XB.HISPj7KHQ7;
                Trace.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                this.mAdapterHelper.OooO0o();
                if (!this.mLayoutWasDefered) {
                    if (hasUpdatedView()) {
                        dispatchLayout();
                    } else {
                        this.mAdapterHelper.Wja3o2vx62();
                    }
                }
                stopInterceptRequestLayout(true);
                onExitLayoutOrScroll();
                Trace.endSection();
            } else if (this.mAdapterHelper.SJowARcXwM()) {
                int i3 = C1459OyIbF7L6XB.HISPj7KHQ7;
                Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                dispatchLayout();
                Trace.endSection();
            }
        }
    }

    public void defaultOnMeasure(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int i3 = C1550OoooOo0.HISPj7KHQ7;
        setMeasuredDimension(C0369OooO0o0.chooseSize(i, paddingRight, getMinimumWidth()), C0369OooO0o0.chooseSize(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        C0372OooOO0o childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        OooO0OO oooO0OO = this.mAdapter;
        if (!(oooO0OO == null || childViewHolderInt == null)) {
            oooO0OO.onViewAttachedToWindow(childViewHolderInt);
        }
        List<C2437OoooooO> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).DxDJysLV5r(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        C0372OooOO0o childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        OooO0OO oooO0OO = this.mAdapter;
        if (!(oooO0OO == null || childViewHolderInt == null)) {
            oooO0OO.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<C2437OoooooO> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).Wja3o2vx62(view);
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout");
        } else if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
        } else {
            this.mState.OyIbF7L6XB = false;
            boolean z = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
            this.mLastAutoMeasureNonExactMeasuredWidth = 0;
            this.mLastAutoMeasureNonExactMeasuredHeight = 0;
            this.mLastAutoMeasureSkippedDueToExact = false;
            if (this.mState.DxDJysLV5r == 1) {
                dispatchLayoutStep1();
                this.mLayout.setExactMeasureSpecsFrom(this);
                dispatchLayoutStep2();
            } else {
                HISPj7KHQ7 hISPj7KHQ7 = this.mAdapterHelper;
                if ((hISPj7KHQ7.Wja3o2vx62.isEmpty() || hISPj7KHQ7.HISPj7KHQ7.isEmpty()) && !z && this.mLayout.getWidth() == getWidth() && this.mLayout.getHeight() == getHeight()) {
                    this.mLayout.setExactMeasureSpecsFrom(this);
                } else {
                    this.mLayout.setExactMeasureSpecsFrom(this);
                    dispatchLayoutStep2();
                }
            }
            dispatchLayoutStep3();
        }
    }

    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().HISPj7KHQ7(f, f2, z);
    }

    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().Wja3o2vx62(f, f2);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().eyd3OXAZgV(i, i2, iArr, iArr2, 0);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().BsUTWEAMAI(i, i2, i3, i4, iArr, 0, (int[]) null);
    }

    public void dispatchOnScrollStateChanged(int i) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.onScrollStateChanged(i);
        }
        onScrollStateChanged(i);
        OnScrollListener onScrollListener = this.mScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(this, i);
        }
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i);
            }
        }
    }

    public void dispatchOnScrolled(int i, int i2) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        onScrolled(i, i2);
        OnScrollListener onScrollListener = this.mScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrolled(this, i, i2);
        }
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i, i2);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            C0372OooOO0o oooOO0o = this.mPendingAccessibilityImportanceChange.get(size);
            if (oooOO0o.itemView.getParent() == this && !oooOO0o.shouldIgnore() && (i = oooOO0o.mPendingAccessibilityState) != -1) {
                View view = oooOO0o.itemView;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                view.setImportantForAccessibility(i);
                oooOO0o.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public void draw(Canvas canvas) {
        boolean z;
        boolean z2 = true;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((float) ((-getHeight()) + paddingBottom), DECELERATION_RATE);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate((float) paddingTop, (float) (-width));
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate((float) (getPaddingRight() + (-getWidth())), (float) (getPaddingBottom() + (-getHeight())));
            } else {
                canvas.translate((float) (-getWidth()), (float) (-getHeight()));
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z |= z3;
            canvas.restoreToCount(save4);
        }
        if (z || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.OooO0Oo()) {
            z2 = z;
        }
        if (z2) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow == null) {
            ((C2450o00ooo) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mBottomGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow == null) {
            ((C2450o00ooo) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mLeftGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow == null) {
            ((C2450o00ooo) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mRightGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow == null) {
            ((C2450o00ooo) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mTopGlow = edgeEffect;
            if (this.mClipToPadding) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public String exceptionLabel() {
        return MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(C2448o00o0O o00o0o) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.mViewFlinger.o0000OO0;
            overScroller.getFinalX();
            overScroller.getCurrX();
            o00o0o.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        o00o0o.getClass();
    }

    public View findChildViewUnder(float f, float f2) {
        for (int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI() - 1; BsUTWEAMAI >= 0; BsUTWEAMAI--) {
            View DxDJysLV5r = this.mChildHelper.DxDJysLV5r(BsUTWEAMAI);
            float translationX = DxDJysLV5r.getTranslationX();
            float translationY = DxDJysLV5r.getTranslationY();
            if (f >= ((float) DxDJysLV5r.getLeft()) + translationX && f <= ((float) DxDJysLV5r.getRight()) + translationX && f2 >= ((float) DxDJysLV5r.getTop()) + translationY && f2 <= ((float) DxDJysLV5r.getBottom()) + translationY) {
                return DxDJysLV5r;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = (View) parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public C0372OooOO0o findContainingViewHolder(View view) {
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(findContainingItemView);
    }

    public C0372OooOO0o findViewHolderForAdapterPosition(int i) {
        C0372OooOO0o oooOO0o = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        for (int i2 = 0; i2 < SJowARcXwM; i2++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i) {
                if (!this.mChildHelper.OooO0O0(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                oooOO0o = childViewHolderInt;
            }
        }
        return oooOO0o;
    }

    public C0372OooOO0o findViewHolderForItemId(long j) {
        OooO0OO oooO0OO = this.mAdapter;
        C0372OooOO0o oooOO0o = null;
        if (oooO0OO != null && oooO0OO.hasStableIds()) {
            int SJowARcXwM = this.mChildHelper.SJowARcXwM();
            for (int i = 0; i < SJowARcXwM; i++) {
                C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                    if (!this.mChildHelper.OooO0O0(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    oooOO0o = childViewHolderInt;
                }
            }
        }
        return oooOO0o;
    }

    public C0372OooOO0o findViewHolderForLayoutPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    @Deprecated
    public C0372OooOO0o findViewHolderForPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean fling(int r8, int r9) {
        /*
            r7 = this;
            androidx.recyclerview.widget.OooO0o0 r0 = r7.mLayout
            r1 = 0
            if (r0 != 0) goto L_0x000d
            java.lang.String r8 = "RecyclerView"
            java.lang.String r9 = "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument."
            android.util.Log.e(r8, r9)
            return r1
        L_0x000d:
            boolean r2 = r7.mLayoutSuppressed
            if (r2 == 0) goto L_0x0012
            return r1
        L_0x0012:
            boolean r0 = r0.canScrollHorizontally()
            androidx.recyclerview.widget.OooO0o0 r2 = r7.mLayout
            boolean r2 = r2.canScrollVertically()
            if (r0 == 0) goto L_0x0026
            int r3 = java.lang.Math.abs(r8)
            int r4 = r7.mMinFlingVelocity
            if (r3 >= r4) goto L_0x0027
        L_0x0026:
            r8 = r1
        L_0x0027:
            if (r2 == 0) goto L_0x0031
            int r3 = java.lang.Math.abs(r9)
            int r4 = r7.mMinFlingVelocity
            if (r3 >= r4) goto L_0x0032
        L_0x0031:
            r9 = r1
        L_0x0032:
            if (r8 != 0) goto L_0x0037
            if (r9 != 0) goto L_0x0037
            return r1
        L_0x0037:
            r3 = 0
            if (r8 == 0) goto L_0x007a
            android.widget.EdgeEffect r4 = r7.mLeftGlow
            if (r4 == 0) goto L_0x005c
            float r4 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.eyd3OXAZgV(r4)
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x005c
            android.widget.EdgeEffect r4 = r7.mLeftGlow
            int r5 = -r8
            int r6 = r7.getWidth()
            boolean r4 = r7.shouldAbsorb(r4, r5, r6)
            if (r4 == 0) goto L_0x0059
            android.widget.EdgeEffect r8 = r7.mLeftGlow
            r8.onAbsorb(r5)
        L_0x0058:
            r8 = r1
        L_0x0059:
            r4 = r8
            r8 = r1
            goto L_0x007b
        L_0x005c:
            android.widget.EdgeEffect r4 = r7.mRightGlow
            if (r4 == 0) goto L_0x007a
            float r4 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.eyd3OXAZgV(r4)
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x007a
            android.widget.EdgeEffect r4 = r7.mRightGlow
            int r5 = r7.getWidth()
            boolean r4 = r7.shouldAbsorb(r4, r8, r5)
            if (r4 == 0) goto L_0x0059
            android.widget.EdgeEffect r4 = r7.mRightGlow
            r4.onAbsorb(r8)
            goto L_0x0058
        L_0x007a:
            r4 = r1
        L_0x007b:
            if (r9 == 0) goto L_0x00bc
            android.widget.EdgeEffect r5 = r7.mTopGlow
            if (r5 == 0) goto L_0x009e
            float r5 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.eyd3OXAZgV(r5)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x009e
            android.widget.EdgeEffect r3 = r7.mTopGlow
            int r5 = -r9
            int r6 = r7.getHeight()
            boolean r3 = r7.shouldAbsorb(r3, r5, r6)
            if (r3 == 0) goto L_0x009c
            android.widget.EdgeEffect r9 = r7.mTopGlow
            r9.onAbsorb(r5)
        L_0x009b:
            r9 = r1
        L_0x009c:
            r3 = r1
            goto L_0x00be
        L_0x009e:
            android.widget.EdgeEffect r5 = r7.mBottomGlow
            if (r5 == 0) goto L_0x00bc
            float r5 = oOOO0O0O.o000o00O.C1583BsUTWEAMAI.eyd3OXAZgV(r5)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x00bc
            android.widget.EdgeEffect r3 = r7.mBottomGlow
            int r5 = r7.getHeight()
            boolean r3 = r7.shouldAbsorb(r3, r9, r5)
            if (r3 == 0) goto L_0x009c
            android.widget.EdgeEffect r3 = r7.mBottomGlow
            r3.onAbsorb(r9)
            goto L_0x009b
        L_0x00bc:
            r3 = r9
            r9 = r1
        L_0x00be:
            if (r4 != 0) goto L_0x00c2
            if (r9 == 0) goto L_0x00dd
        L_0x00c2:
            int r5 = r7.mMaxFlingVelocity
            int r6 = -r5
            int r4 = java.lang.Math.min(r4, r5)
            int r4 = java.lang.Math.max(r6, r4)
            int r5 = r7.mMaxFlingVelocity
            int r6 = -r5
            int r9 = java.lang.Math.min(r9, r5)
            int r9 = java.lang.Math.max(r6, r9)
            androidx.recyclerview.widget.OooOO0O r5 = r7.mViewFlinger
            r5.HISPj7KHQ7(r4, r9)
        L_0x00dd:
            r5 = 1
            if (r8 != 0) goto L_0x00e8
            if (r3 != 0) goto L_0x00e8
            if (r4 != 0) goto L_0x00e6
            if (r9 == 0) goto L_0x00e7
        L_0x00e6:
            r1 = r5
        L_0x00e7:
            return r1
        L_0x00e8:
            float r9 = (float) r8
            float r4 = (float) r3
            boolean r6 = r7.dispatchNestedPreFling(r9, r4)
            if (r6 != 0) goto L_0x012b
            if (r0 != 0) goto L_0x00f7
            if (r2 == 0) goto L_0x00f5
            goto L_0x00f7
        L_0x00f5:
            r6 = r1
            goto L_0x00f8
        L_0x00f7:
            r6 = r5
        L_0x00f8:
            r7.dispatchNestedFling(r9, r4, r6)
            oOOO0O0O.o00OoO.Ooooooo r9 = r7.mOnFlingListener
            if (r9 == 0) goto L_0x0106
            boolean r9 = r9.onFling(r8, r3)
            if (r9 == 0) goto L_0x0106
            return r5
        L_0x0106:
            if (r6 == 0) goto L_0x012b
            if (r2 == 0) goto L_0x010c
            r0 = r0 | 2
        L_0x010c:
            r7.startNestedScroll(r0, r5)
            int r9 = r7.mMaxFlingVelocity
            int r0 = -r9
            int r8 = java.lang.Math.min(r8, r9)
            int r8 = java.lang.Math.max(r0, r8)
            int r9 = r7.mMaxFlingVelocity
            int r0 = -r9
            int r9 = java.lang.Math.min(r3, r9)
            int r9 = java.lang.Math.max(r0, r9)
            androidx.recyclerview.widget.OooOO0O r0 = r7.mViewFlinger
            r0.HISPj7KHQ7(r8, r9)
            return r5
        L_0x012b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.fling(int, int):boolean");
    }

    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        View onInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i);
        if (onInterceptFocusSearch != null) {
            return onInterceptFocusSearch;
        }
        boolean z2 = true;
        boolean z3 = this.mAdapter != null && this.mLayout != null && !isComputingLayout() && !this.mLayoutSuppressed;
        FocusFinder instance = FocusFinder.getInstance();
        if (!z3 || !(i == 2 || i == 1)) {
            View findNextFocus = instance.findNextFocus(this, view, i);
            if (findNextFocus != null || !z3) {
                view2 = findNextFocus;
            } else {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                view2 = this.mLayout.onFocusSearchFailed(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
        } else {
            if (this.mLayout.canScrollVertically()) {
                int i2 = i == 2 ? 130 : 33;
                z = instance.findNextFocus(this, view, i2) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.mLayout.canScrollHorizontally()) {
                int i3 = (this.mLayout.getLayoutDirection() == 1) ^ (i == 2) ? 66 : 17;
                if (instance.findNextFocus(this, view, i3) != null) {
                    z2 = false;
                }
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i3;
                }
                z = z2;
            }
            if (z) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            view2 = instance.findNextFocus(this, view, i);
        }
        if (view2 == null || view2.hasFocusable()) {
            return isPreferredNextFocus(view, view2, i) ? view2 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        requestChildOnScreen(view2, (View) null);
        return view;
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            return oooO0o0.generateDefaultLayoutParams();
        }
        throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            return oooO0o0.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public OooO0OO getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(C0372OooOO0o oooOO0o) {
        if (oooOO0o.hasAnyOfTheFlags(IronSourceError.ERROR_PLACEMENT_CAPPED) || !oooOO0o.isBound()) {
            return -1;
        }
        HISPj7KHQ7 hISPj7KHQ7 = this.mAdapterHelper;
        int i = oooOO0o.mPosition;
        ArrayList arrayList = hISPj7KHQ7.HISPj7KHQ7;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2377HISPj7KHQ7 hISPj7KHQ72 = (C2377HISPj7KHQ7) arrayList.get(i2);
            int i3 = hISPj7KHQ72.HISPj7KHQ7;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = hISPj7KHQ72.Wja3o2vx62;
                    if (i4 <= i) {
                        int i5 = hISPj7KHQ72.DxDJysLV5r;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = hISPj7KHQ72.Wja3o2vx62;
                    if (i6 == i) {
                        i = hISPj7KHQ72.DxDJysLV5r;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (hISPj7KHQ72.DxDJysLV5r <= i) {
                            i++;
                        }
                    }
                }
            } else if (hISPj7KHQ72.Wja3o2vx62 <= i) {
                i += hISPj7KHQ72.DxDJysLV5r;
            }
        }
        return i;
    }

    public int getBaseline() {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        return oooO0o0 != null ? oooO0o0.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(C0372OooOO0o oooOO0o) {
        return this.mAdapter.hasStableIds() ? oooOO0o.getItemId() : (long) oooOO0o.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        C0372OooOO0o childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    public long getChildItemId(View view) {
        C0372OooOO0o childViewHolderInt;
        OooO0OO oooO0OO = this.mAdapter;
        if (oooO0OO == null || !oooO0OO.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        C0372OooOO0o childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public C0372OooOO0o getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public o00oO0O getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public C2429OoooOoo getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public C0368OooO0Oo getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
        boolean z = oooooo.eyd3OXAZgV;
        Rect rect = oooooo.Wja3o2vx62;
        if (!z) {
            return rect;
        }
        if (this.mState.cWbN6pumKk && (oooooo.HISPj7KHQ7.isUpdated() || oooooo.HISPj7KHQ7.isInvalid())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i2 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        oooooo.eyd3OXAZgV = false;
        return rect;
    }

    public C2432OooooO0 getItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return this.mItemDecorations.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public C0369OooO0o0 getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0;
    }

    public C2438Ooooooo getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public o00O0O getRecycledViewPool() {
        return this.mRecycler.eyd3OXAZgV();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().cWbN6pumKk(0);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.SJowARcXwM();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new HISPj7KHQ7(new OooO0O0(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new DxDJysLV5r(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R.dimen.fastscroll_margin));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) {
            C0369OooO0o0 oooO0o0 = this.mLayout;
            if (oooO0o0 != null) {
                oooO0o0.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
            }
            markItemDecorInsetsDirty();
            requestLayout();
        }
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        C0368OooO0Oo oooO0Oo = this.mItemAnimator;
        return oooO0Oo != null && oooO0Oo.OooO0Oo();
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().SJowARcXwM();
    }

    public void jumpToPositionForSmoothScroller(int i) {
        if (this.mLayout != null) {
            setScrollState(2);
            this.mLayout.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    public void markItemDecorInsetsDirty() {
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        for (int i = 0; i < SJowARcXwM; i++) {
            ((C2435Oooooo) this.mChildHelper.cWbN6pumKk(i).getLayoutParams()).eyd3OXAZgV = true;
        }
        ArrayList arrayList = this.mRecycler.eyd3OXAZgV;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2435Oooooo oooooo = (C2435Oooooo) ((C0372OooOO0o) arrayList.get(i2)).itemView.getLayoutParams();
            if (oooooo != null) {
                oooooo.eyd3OXAZgV = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        for (int i = 0; i < SJowARcXwM; i++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        OooO0o oooO0o = this.mRecycler;
        ArrayList arrayList = oooO0o.eyd3OXAZgV;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0372OooOO0o oooOO0o = (C0372OooOO0o) arrayList.get(i2);
            if (oooOO0o != null) {
                oooOO0o.addFlags(6);
                oooOO0o.addChangePayload((Object) null);
            }
        }
        OooO0OO oooO0OO = oooO0o.R7N8DF4OVS.mAdapter;
        if (oooO0OO == null || !oooO0OO.hasStableIds()) {
            oooO0o.SJowARcXwM();
        }
    }

    public void nestedScrollBy(int i, int i2) {
        nestedScrollByInternal(i, i2, (MotionEvent) null, 1);
    }

    public void offsetChildrenHorizontal(int i) {
        int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
        for (int i2 = 0; i2 < BsUTWEAMAI; i2++) {
            this.mChildHelper.DxDJysLV5r(i2).offsetLeftAndRight(i);
        }
    }

    public void offsetChildrenVertical(int i) {
        int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
        for (int i2 = 0; i2 < BsUTWEAMAI; i2++) {
            this.mChildHelper.DxDJysLV5r(i2).offsetTopAndBottom(i);
        }
    }

    public void offsetPositionRecordsForInsert(int i, int i2) {
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        for (int i3 = 0; i3 < SJowARcXwM; i3++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert attached child " + i3 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition + i2));
                }
                childViewHolderInt.offsetPosition(i2, false);
                this.mState.R7N8DF4OVS = true;
            }
        }
        ArrayList arrayList = this.mRecycler.eyd3OXAZgV;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            C0372OooOO0o oooOO0o = (C0372OooOO0o) arrayList.get(i4);
            if (oooOO0o != null && oooOO0o.mPosition >= i) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert cached " + i4 + " holder " + oooOO0o + " now at position " + (oooOO0o.mPosition + i2));
                }
                oooOO0o.offsetPosition(i2, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        int i10 = -1;
        if (i < i2) {
            i5 = i;
            i4 = i2;
            i3 = -1;
        } else {
            i4 = i;
            i5 = i2;
            i3 = 1;
        }
        for (int i11 = 0; i11 < SJowARcXwM; i11++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i11));
            if (childViewHolderInt != null && (i9 = childViewHolderInt.mPosition) >= i5 && i9 <= i4) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove attached child " + i11 + " holder " + childViewHolderInt);
                }
                if (childViewHolderInt.mPosition == i) {
                    childViewHolderInt.offsetPosition(i2 - i, false);
                } else {
                    childViewHolderInt.offsetPosition(i3, false);
                }
                this.mState.R7N8DF4OVS = true;
            }
        }
        OooO0o oooO0o = this.mRecycler;
        oooO0o.getClass();
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i10 = 1;
            i7 = i2;
        }
        ArrayList arrayList = oooO0o.eyd3OXAZgV;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C0372OooOO0o oooOO0o = (C0372OooOO0o) arrayList.get(i12);
            if (oooOO0o != null && (i8 = oooOO0o.mPosition) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    oooOO0o.offsetPosition(i2 - i, false);
                } else {
                    oooOO0o.offsetPosition(i10, false);
                }
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove cached child " + i12 + " holder " + oooOO0o);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i, int i2, boolean z) {
        int i3 = i + i2;
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        for (int i4 = 0; i4 < SJowARcXwM; i4++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i5 = childViewHolderInt.mPosition;
                if (i5 >= i3) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i4 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition - i2));
                    }
                    childViewHolderInt.offsetPosition(-i2, z);
                    this.mState.R7N8DF4OVS = true;
                } else if (i5 >= i) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i4 + " holder " + childViewHolderInt + " now REMOVED");
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.mState.R7N8DF4OVS = true;
                }
            }
        }
        OooO0o oooO0o = this.mRecycler;
        ArrayList arrayList = oooO0o.eyd3OXAZgV;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0372OooOO0o oooOO0o = (C0372OooOO0o) arrayList.get(size);
            if (oooOO0o != null) {
                int i6 = oooOO0o.mPosition;
                if (i6 >= i3) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove cached " + size + " holder " + oooOO0o + " now at position " + (oooOO0o.mPosition - i2));
                    }
                    oooOO0o.offsetPosition(-i2, z);
                } else if (i6 >= i) {
                    oooOO0o.addFlags(8);
                    oooO0o.OyIbF7L6XB(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        if (r1 >= 30.0f) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.mLayoutOrScrollCounter = r0
            r1 = 1
            r5.mIsAttached = r1
            boolean r2 = r5.mFirstLayoutComplete
            if (r2 == 0) goto L_0x0014
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r1 = r0
        L_0x0015:
            r5.mFirstLayoutComplete = r1
            androidx.recyclerview.widget.OooO0o r1 = r5.mRecycler
            r1.R7N8DF4OVS()
            androidx.recyclerview.widget.OooO0o0 r1 = r5.mLayout
            if (r1 == 0) goto L_0x0023
            r1.dispatchAttachedToWindow(r5)
        L_0x0023:
            r5.mPostedAnimatorRunner = r0
            boolean r0 = ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L_0x0080
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.R7N8DF4OVS.o0000OOo
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.R7N8DF4OVS r1 = (androidx.recyclerview.widget.R7N8DF4OVS) r1
            r5.mGapWorker = r1
            if (r1 != 0) goto L_0x0063
            androidx.recyclerview.widget.R7N8DF4OVS r1 = new androidx.recyclerview.widget.R7N8DF4OVS
            r1.<init>()
            r5.mGapWorker = r1
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L_0x0055
            if (r1 == 0) goto L_0x0055
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r1 = 1114636288(0x42700000, float:60.0)
        L_0x0057:
            androidx.recyclerview.widget.R7N8DF4OVS r2 = r5.mGapWorker
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.o0000OOO = r3
            r0.set(r2)
        L_0x0063:
            androidx.recyclerview.widget.R7N8DF4OVS r0 = r5.mGapWorker
            r0.getClass()
            boolean r1 = sDebugAssertionsEnabled
            java.util.ArrayList r0 = r0.o0000OO0
            if (r1 == 0) goto L_0x007d
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L_0x0075
            goto L_0x007d
        L_0x0075:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "RecyclerView already present in worker list!"
            r0.<init>(r1)
            throw r0
        L_0x007d:
            r0.add(r5)
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    public void onDetachedFromWindow() {
        R7N8DF4OVS r7n8df4ovs;
        super.onDetachedFromWindow();
        C0368OooO0Oo oooO0Oo = this.mItemAnimator;
        if (oooO0Oo != null) {
            oooO0Oo.SJowARcXwM();
        }
        stopScroll();
        this.mIsAttached = false;
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        do {
        } while (o00000.DxDJysLV5r.Wja3o2vx62() != null);
        OooO0o oooO0o = this.mRecycler;
        int i = 0;
        while (true) {
            ArrayList arrayList = oooO0o.eyd3OXAZgV;
            if (i >= arrayList.size()) {
                break;
            }
            C1594HISPj7KHQ7.HISPj7KHQ7(((C0372OooOO0o) arrayList.get(i)).itemView);
            i++;
        }
        oooO0o.cWbN6pumKk(oooO0o.R7N8DF4OVS.mAdapter, false);
        C1551OoooOoO ooooOoO = new C1551OoooOoO(this);
        while (ooooOoO.hasNext()) {
            C1594HISPj7KHQ7.Wja3o2vx62((View) ooooOoO.next()).Wja3o2vx62();
        }
        if (ALLOW_THREAD_GAP_WORK && (r7n8df4ovs = this.mGapWorker) != null) {
            boolean remove = r7n8df4ovs.o0000OO0.remove(this);
            if (!sDebugAssertionsEnabled || remove) {
                this.mGapWorker = null;
                return;
            }
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.mLayout.canScrollHorizontally()) {
                    f = motionEvent.getAxisValue(10);
                    if (!(f2 == DECELERATION_RATE && f == DECELERATION_RATE)) {
                        nestedScrollByInternal((int) (f * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent, 1);
                    }
                }
            } else {
                if ((motionEvent.getSource() & PdfFormField.FF_DONOTSPELLCHECK) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.mLayout.canScrollVertically()) {
                        f2 = -axisValue;
                    } else if (this.mLayout.canScrollHorizontally()) {
                        f = axisValue;
                        f2 = 0.0f;
                        nestedScrollByInternal((int) (f * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent, 1);
                    }
                }
                f2 = 0.0f;
                f = 0.0f;
                nestedScrollByInternal((int) (f * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent, 1);
            }
            f = 0.0f;
            nestedScrollByInternal((int) (f * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent, 1);
        }
        return false;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 == null) {
            return false;
        }
        boolean canScrollHorizontally = oooO0o0.canScrollHorizontally();
        boolean canScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
            if (stopGlowAnimations(motionEvent) || this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            if (canScrollVertically) {
                canScrollHorizontally |= true;
            }
            startNestedScroll(canScrollHorizontally ? 1 : 0, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (findPointerIndex < 0) {
                Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i = x2 - this.mInitialTouchX;
                int i2 = y2 - this.mInitialTouchY;
                if (!canScrollHorizontally || Math.abs(i) <= this.mTouchSlop) {
                    z = false;
                } else {
                    this.mLastTouchX = x2;
                    z = true;
                }
                if (canScrollVertically && Math.abs(i2) > this.mTouchSlop) {
                    this.mLastTouchY = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x3;
            this.mInitialTouchX = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y3;
            this.mInitialTouchY = y3;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = C1459OyIbF7L6XB.HISPj7KHQ7;
        Trace.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
        this.mFirstLayoutComplete = true;
    }

    public void onMeasure(int i, int i2) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 == null) {
            defaultOnMeasure(i, i2);
            return;
        }
        boolean z = false;
        if (oooO0o0.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z;
            if (!z && this.mAdapter != null) {
                if (this.mState.DxDJysLV5r == 1) {
                    dispatchLayoutStep1();
                }
                this.mLayout.setMeasureSpecs(i, i2);
                this.mState.OyIbF7L6XB = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                if (this.mLayout.shouldMeasureTwice()) {
                    this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.mState.OyIbF7L6XB = true;
                    dispatchLayoutStep2();
                    this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                }
                this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
                this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            }
        } else if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
        } else {
            if (this.mAdapterUpdateDuringMeasure) {
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                processAdapterUpdatesAndSetAnimationFlags();
                onExitLayoutOrScroll();
                C2448o00o0O o00o0o = this.mState;
                if (o00o0o.OooO0O0) {
                    o00o0o.cWbN6pumKk = true;
                } else {
                    this.mAdapterHelper.eyd3OXAZgV();
                    this.mState.cWbN6pumKk = false;
                }
                this.mAdapterUpdateDuringMeasure = false;
                stopInterceptRequestLayout(false);
            } else if (this.mState.OooO0O0) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            OooO0OO oooO0OO = this.mAdapter;
            if (oooO0OO != null) {
                this.mState.BsUTWEAMAI = oooO0OO.getItemCount();
            } else {
                this.mState.BsUTWEAMAI = 0;
            }
            startInterceptRequestLayout();
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            stopInterceptRequestLayout(false);
            this.mState.cWbN6pumKk = false;
        }
    }

    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, androidx.recyclerview.widget.RecyclerView$SavedState, androidx.customview.view.AbsSavedState] */
    public Parcelable onSaveInstanceState() {
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            absSavedState.o0000OO = savedState.o0000OO;
        } else {
            C0369OooO0o0 oooO0o0 = this.mLayout;
            if (oooO0o0 != null) {
                absSavedState.o0000OO = oooO0o0.onSaveInstanceState();
            } else {
                absSavedState.o0000OO = null;
            }
        }
        return absSavedState;
    }

    public void onScrollStateChanged(int i) {
    }

    public void onScrolled(int i, int i2) {
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            invalidateGlows();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
            boolean r0 = r6.mLayoutSuppressed
            r8 = 0
            if (r0 != 0) goto L_0x01ec
            boolean r0 = r6.mIgnoreMotionEventTillDown
            if (r0 == 0) goto L_0x000f
            goto L_0x01ec
        L_0x000f:
            boolean r0 = r17.dispatchToOnItemTouchListeners(r18)
            r9 = 1
            if (r0 == 0) goto L_0x001a
            r17.cancelScroll()
            return r9
        L_0x001a:
            androidx.recyclerview.widget.OooO0o0 r0 = r6.mLayout
            if (r0 != 0) goto L_0x001f
            return r8
        L_0x001f:
            boolean r10 = r0.canScrollHorizontally()
            androidx.recyclerview.widget.OooO0o0 r0 = r6.mLayout
            boolean r11 = r0.canScrollVertically()
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            if (r0 != 0) goto L_0x0033
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.mVelocityTracker = r0
        L_0x0033:
            int r0 = r18.getActionMasked()
            int r1 = r18.getActionIndex()
            if (r0 != 0) goto L_0x0043
            int[] r2 = r6.mNestedOffsets
            r2[r9] = r8
            r2[r8] = r8
        L_0x0043:
            android.view.MotionEvent r12 = android.view.MotionEvent.obtain(r18)
            int[] r2 = r6.mNestedOffsets
            r3 = r2[r8]
            float r3 = (float) r3
            r2 = r2[r9]
            float r2 = (float) r2
            r12.offsetLocation(r3, r2)
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r0 == 0) goto L_0x01c2
            if (r0 == r9) goto L_0x0181
            r3 = 2
            if (r0 == r3) goto L_0x008c
            r3 = 3
            if (r0 == r3) goto L_0x0087
            r3 = 5
            if (r0 == r3) goto L_0x006b
            r1 = 6
            if (r0 == r1) goto L_0x0066
            goto L_0x01e3
        L_0x0066:
            r17.onPointerUp(r18)
            goto L_0x01e3
        L_0x006b:
            int r0 = r7.getPointerId(r1)
            r6.mScrollPointerId = r0
            float r0 = r7.getX(r1)
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.mLastTouchX = r0
            r6.mInitialTouchX = r0
            float r0 = r7.getY(r1)
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.mLastTouchY = r0
            r6.mInitialTouchY = r0
            goto L_0x01e3
        L_0x0087:
            r17.cancelScroll()
            goto L_0x01e3
        L_0x008c:
            int r0 = r6.mScrollPointerId
            int r0 = r7.findPointerIndex(r0)
            if (r0 >= 0) goto L_0x00af
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error processing scroll; pointer index for id "
            r0.<init>(r1)
            int r1 = r6.mScrollPointerId
            r0.append(r1)
            java.lang.String r1 = " not found. Did any MotionEvents get skipped?"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "RecyclerView"
            android.util.Log.e(r1, r0)
            return r8
        L_0x00af:
            float r1 = r7.getX(r0)
            float r1 = r1 + r2
            int r13 = (int) r1
            float r0 = r7.getY(r0)
            float r0 = r0 + r2
            int r14 = (int) r0
            int r0 = r6.mLastTouchX
            int r0 = r0 - r13
            int r1 = r6.mLastTouchY
            int r1 = r1 - r14
            int r2 = r6.mScrollState
            if (r2 == r9) goto L_0x00f8
            if (r10 == 0) goto L_0x00dc
            if (r0 <= 0) goto L_0x00d1
            int r2 = r6.mTouchSlop
            int r0 = r0 - r2
            int r0 = java.lang.Math.max(r8, r0)
            goto L_0x00d8
        L_0x00d1:
            int r2 = r6.mTouchSlop
            int r0 = r0 + r2
            int r0 = java.lang.Math.min(r8, r0)
        L_0x00d8:
            if (r0 == 0) goto L_0x00dc
            r2 = r9
            goto L_0x00dd
        L_0x00dc:
            r2 = r8
        L_0x00dd:
            if (r11 == 0) goto L_0x00f3
            if (r1 <= 0) goto L_0x00e9
            int r3 = r6.mTouchSlop
            int r1 = r1 - r3
            int r1 = java.lang.Math.max(r8, r1)
            goto L_0x00f0
        L_0x00e9:
            int r3 = r6.mTouchSlop
            int r1 = r1 + r3
            int r1 = java.lang.Math.min(r8, r1)
        L_0x00f0:
            if (r1 == 0) goto L_0x00f3
            r2 = r9
        L_0x00f3:
            if (r2 == 0) goto L_0x00f8
            r6.setScrollState(r9)
        L_0x00f8:
            int r2 = r6.mScrollState
            if (r2 != r9) goto L_0x01e3
            int[] r2 = r6.mReusableIntPair
            r2[r8] = r8
            r2[r9] = r8
            float r2 = r18.getY()
            int r2 = r6.releaseHorizontalGlow(r0, r2)
            int r15 = r0 - r2
            float r0 = r18.getX()
            int r0 = r6.releaseVerticalGlow(r1, r0)
            int r16 = r1 - r0
            if (r10 == 0) goto L_0x011a
            r1 = r15
            goto L_0x011b
        L_0x011a:
            r1 = r8
        L_0x011b:
            if (r11 == 0) goto L_0x0120
            r2 = r16
            goto L_0x0121
        L_0x0120:
            r2 = r8
        L_0x0121:
            int[] r3 = r6.mReusableIntPair
            int[] r4 = r6.mScrollOffset
            r5 = 0
            r0 = r17
            boolean r0 = r0.dispatchNestedPreScroll(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0150
            int[] r0 = r6.mReusableIntPair
            r1 = r0[r8]
            int r15 = r15 - r1
            r0 = r0[r9]
            int r16 = r16 - r0
            int[] r0 = r6.mNestedOffsets
            r1 = r0[r8]
            int[] r2 = r6.mScrollOffset
            r3 = r2[r8]
            int r1 = r1 + r3
            r0[r8] = r1
            r1 = r0[r9]
            r2 = r2[r9]
            int r1 = r1 + r2
            r0[r9] = r1
            android.view.ViewParent r0 = r17.getParent()
            r0.requestDisallowInterceptTouchEvent(r9)
        L_0x0150:
            r0 = r16
            int[] r1 = r6.mScrollOffset
            r2 = r1[r8]
            int r13 = r13 - r2
            r6.mLastTouchX = r13
            r1 = r1[r9]
            int r14 = r14 - r1
            r6.mLastTouchY = r14
            if (r10 == 0) goto L_0x0162
            r1 = r15
            goto L_0x0163
        L_0x0162:
            r1 = r8
        L_0x0163:
            if (r11 == 0) goto L_0x0167
            r2 = r0
            goto L_0x0168
        L_0x0167:
            r2 = r8
        L_0x0168:
            boolean r1 = r6.scrollByInternal(r1, r2, r7, r8)
            if (r1 == 0) goto L_0x0175
            android.view.ViewParent r1 = r17.getParent()
            r1.requestDisallowInterceptTouchEvent(r9)
        L_0x0175:
            androidx.recyclerview.widget.R7N8DF4OVS r1 = r6.mGapWorker
            if (r1 == 0) goto L_0x01e3
            if (r15 != 0) goto L_0x017d
            if (r0 == 0) goto L_0x01e3
        L_0x017d:
            r1.HISPj7KHQ7(r6, r15, r0)
            goto L_0x01e3
        L_0x0181:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            r0.addMovement(r12)
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            int r1 = r6.mMaxFlingVelocity
            float r1 = (float) r1
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2, r1)
            r0 = 0
            if (r10 == 0) goto L_0x019d
            android.view.VelocityTracker r1 = r6.mVelocityTracker
            int r2 = r6.mScrollPointerId
            float r1 = r1.getXVelocity(r2)
            float r1 = -r1
            goto L_0x019e
        L_0x019d:
            r1 = r0
        L_0x019e:
            if (r11 == 0) goto L_0x01aa
            android.view.VelocityTracker r2 = r6.mVelocityTracker
            int r3 = r6.mScrollPointerId
            float r2 = r2.getYVelocity(r3)
            float r2 = -r2
            goto L_0x01ab
        L_0x01aa:
            r2 = r0
        L_0x01ab:
            int r3 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r3 != 0) goto L_0x01b3
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x01bb
        L_0x01b3:
            int r0 = (int) r1
            int r1 = (int) r2
            boolean r0 = r6.fling(r0, r1)
            if (r0 != 0) goto L_0x01be
        L_0x01bb:
            r6.setScrollState(r8)
        L_0x01be:
            r17.resetScroll()
            goto L_0x01e8
        L_0x01c2:
            int r0 = r7.getPointerId(r8)
            r6.mScrollPointerId = r0
            float r0 = r18.getX()
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.mLastTouchX = r0
            r6.mInitialTouchX = r0
            float r0 = r18.getY()
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.mLastTouchY = r0
            r6.mInitialTouchY = r0
            if (r11 == 0) goto L_0x01e0
            r10 = r10 | 2
        L_0x01e0:
            r6.startNestedScroll(r10, r8)
        L_0x01e3:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            r0.addMovement(r12)
        L_0x01e8:
            r12.recycle()
            return r9
        L_0x01ec:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void postAnimationRunner() {
        if (!this.mPostedAnimatorRunner && this.mIsAttached) {
            Runnable runnable = this.mItemAnimatorRunner;
            int i = C1550OoooOo0.HISPj7KHQ7;
            postOnAnimation(runnable);
            this.mPostedAnimatorRunner = true;
        }
    }

    public void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(C0372OooOO0o oooOO0o, C2431Ooooo0o ooooo0o) {
        oooOO0o.setFlags(0, 8192);
        if (this.mState.SJowARcXwM && oooOO0o.isUpdated() && !oooOO0o.isRemoved() && !oooOO0o.shouldIgnore()) {
            this.mViewInfoStore.Wja3o2vx62.cWbN6pumKk(getChangedHolderKey(oooOO0o), oooOO0o);
        }
        C0787OooOOo oooOOo = this.mViewInfoStore.HISPj7KHQ7;
        o00000 o00000 = (o00000) oooOOo.get(oooOO0o);
        if (o00000 == null) {
            o00000 = o00000.HISPj7KHQ7();
            oooOOo.put(oooOO0o, o00000);
        }
        o00000.Wja3o2vx62 = ooooo0o;
        o00000.HISPj7KHQ7 |= 4;
    }

    public void removeAndRecycleViews() {
        C0368OooO0Oo oooO0Oo = this.mItemAnimator;
        if (oooO0Oo != null) {
            oooO0Oo.SJowARcXwM();
        }
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        OooO0o oooO0o = this.mRecycler;
        oooO0o.HISPj7KHQ7.clear();
        oooO0o.SJowARcXwM();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean OooO0o0 = this.mChildHelper.OooO0o0(view);
        if (OooO0o0) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.OooO0o(childViewHolderInt);
            this.mRecycler.OooO0O0(childViewHolderInt);
            if (sVerboseLoggingEnabled) {
                Log.d(TAG, "after removing animated view: " + view + ", " + this);
            }
        }
        stopInterceptRequestLayout(!OooO0o0);
        return OooO0o0;
    }

    public void removeDetachedView(View view, boolean z) {
        C0372OooOO0o childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(this, sb));
            }
        } else if (sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(this, sb2));
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z);
    }

    public void removeItemDecoration(C2432OooooO0 oooooO0) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            oooO0o0.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(oooooO0);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i < 0 || i >= itemDecorationCount) {
            throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
        }
        removeItemDecoration(getItemDecorationAt(i));
    }

    public void removeOnChildAttachStateChangeListener(C2437OoooooO ooooooO) {
        List<C2437OoooooO> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.remove(ooooooO);
        }
    }

    public void removeOnItemTouchListener(o0OoOo0 o0oooo0) {
        this.mOnItemTouchListeners.remove(o0oooo0);
        if (this.mInterceptingOnItemTouchListener == o0oooo0) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(OnScrollListener onScrollListener) {
        List<OnScrollListener> list = this.mScrollListeners;
        if (list != null) {
            list.remove(onScrollListener);
        }
    }

    public void removeRecyclerListener(o00Oo0 o00oo0) {
        this.mRecyclerListeners.remove(o00oo0);
    }

    public void repositionShadowingViews() {
        C0372OooOO0o oooOO0o;
        int BsUTWEAMAI = this.mChildHelper.BsUTWEAMAI();
        for (int i = 0; i < BsUTWEAMAI; i++) {
            View DxDJysLV5r = this.mChildHelper.DxDJysLV5r(i);
            C0372OooOO0o childViewHolder = getChildViewHolder(DxDJysLV5r);
            if (!(childViewHolder == null || (oooOO0o = childViewHolder.mShadowingHolder) == null)) {
                View view = oooOO0o.itemView;
                int left = DxDJysLV5r.getLeft();
                int top = DxDJysLV5r.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z);
    }

    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            this.mOnItemTouchListeners.get(i).BsUTWEAMAI(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        int i = 0;
        while (i < SJowARcXwM) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i));
            if (!sDebugAssertionsEnabled || childViewHolderInt.mPosition != -1 || childViewHolderInt.isRemoved()) {
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.saveOldPosition();
                }
                i++;
            } else {
                throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
            }
        }
    }

    public void scrollBy(int i, int i2) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            boolean canScrollHorizontally = oooO0o0.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (canScrollHorizontally || canScrollVertically) {
                if (!canScrollHorizontally) {
                    i = 0;
                }
                if (!canScrollVertically) {
                    i2 = 0;
                }
                scrollByInternal(i, i2, (MotionEvent) null, 0);
            }
        }
    }

    public boolean scrollByInternal(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i;
        int i9 = i2;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i8, i9, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i10 = iArr2[0];
            int i11 = iArr2[1];
            i7 = i11;
            i6 = i10;
            i5 = i8 - i10;
            i4 = i9 - i11;
        } else {
            i7 = 0;
            i6 = 0;
            i5 = 0;
            i4 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i6, i7, i5, i4, this.mScrollOffset, i3, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i12 = iArr4[0];
        int i13 = i5 - i12;
        int i14 = iArr4[1];
        int i15 = i4 - i14;
        boolean z = (i12 == 0 && i14 == 0) ? false : true;
        int i16 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i17 = iArr5[0];
        this.mLastTouchX = i16 - i17;
        int i18 = this.mLastTouchY;
        int i19 = iArr5[1];
        this.mLastTouchY = i18 - i19;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i17;
        iArr6[1] = iArr6[1] + i19;
        if (getOverScrollMode() != 2) {
            if (!(motionEvent == null || (motionEvent.getSource() & 8194) == 8194)) {
                pullGlows(motionEvent.getX(), (float) i13, motionEvent.getY(), (float) i15);
            }
            considerReleasingGlowsOnScroll(i, i2);
        }
        if (!(i6 == 0 && i7 == 0)) {
            dispatchOnScrolled(i6, i7);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i6 == 0 && i7 == 0) ? false : true;
    }

    public void scrollStep(int i, int i2, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        int i3 = C1459OyIbF7L6XB.HISPj7KHQ7;
        Trace.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int scrollHorizontallyBy = i != 0 ? this.mLayout.scrollHorizontallyBy(i, this.mRecycler, this.mState) : 0;
        int scrollVerticallyBy = i2 != 0 ? this.mLayout.scrollVerticallyBy(i2, this.mRecycler, this.mState) : 0;
        Trace.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = scrollHorizontallyBy;
            iArr[1] = scrollVerticallyBy;
        }
    }

    public void scrollTo(int i, int i2) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i) {
        if (!this.mLayoutSuppressed) {
            stopScroll();
            C0369OooO0o0 oooO0o0 = this.mLayout;
            if (oooO0o0 == null) {
                Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            oooO0o0.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!shouldDeferAccessibilityEvent(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    public void setAccessibilityDelegateCompat(o00oO0O o00oo0o) {
        this.mAccessibilityDelegate = o00oo0o;
        C1550OoooOo0.OooO0o0(this, o00oo0o);
    }

    public void setAdapter(OooO0OO oooO0OO) {
        setLayoutFrozen(false);
        setAdapterInternal(oooO0OO, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(C2428OoooOoO ooooOoO) {
        if (ooooOoO != this.mChildDrawingOrderCallback) {
            setChildrenDrawingOrderEnabled(ooooOoO != null);
        }
    }

    public boolean setChildImportantForAccessibilityInternal(C0372OooOO0o oooOO0o, int i) {
        if (isComputingLayout()) {
            oooOO0o.mPendingAccessibilityState = i;
            this.mPendingAccessibilityImportanceChange.add(oooOO0o);
            return false;
        }
        View view = oooOO0o.itemView;
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        view.setImportantForAccessibility(i);
        return true;
    }

    public void setClipToPadding(boolean z) {
        if (z != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C2429OoooOoo ooooOoo) {
        ooooOoo.getClass();
        this.mEdgeEffectFactory = ooooOoo;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z) {
        this.mHasFixedSize = z;
    }

    public void setItemAnimator(C0368OooO0Oo oooO0Oo) {
        C0368OooO0Oo oooO0Oo2 = this.mItemAnimator;
        if (oooO0Oo2 != null) {
            oooO0Oo2.SJowARcXwM();
            this.mItemAnimator.OooO0o((C2430Ooooo00) null);
        }
        this.mItemAnimator = oooO0Oo;
        if (oooO0Oo != null) {
            oooO0Oo.OooO0o(this.mItemAnimatorListener);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.mRecycler.OooO0Oo(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(C0369OooO0o0 oooO0o0) {
        o000oOoO o000oooo;
        if (oooO0o0 != this.mLayout) {
            stopScroll();
            if (this.mLayout != null) {
                C0368OooO0Oo oooO0Oo = this.mItemAnimator;
                if (oooO0Oo != null) {
                    oooO0Oo.SJowARcXwM();
                }
                this.mLayout.removeAndRecycleAllViews(this.mRecycler);
                this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
                OooO0o oooO0o = this.mRecycler;
                oooO0o.HISPj7KHQ7.clear();
                oooO0o.SJowARcXwM();
                if (this.mIsAttached) {
                    this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
                }
                this.mLayout.setRecyclerView((RecyclerView) null);
                this.mLayout = null;
            } else {
                OooO0o oooO0o2 = this.mRecycler;
                oooO0o2.HISPj7KHQ7.clear();
                oooO0o2.SJowARcXwM();
            }
            Wja3o2vx62 wja3o2vx62 = this.mChildHelper;
            wja3o2vx62.Wja3o2vx62.cWbN6pumKk();
            ArrayList arrayList = wja3o2vx62.eyd3OXAZgV;
            int size = arrayList.size();
            while (true) {
                size--;
                o000oooo = wja3o2vx62.HISPj7KHQ7;
                if (size < 0) {
                    break;
                }
                o000oooo.getClass();
                C0372OooOO0o childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
                if (childViewHolderInt != null) {
                    childViewHolderInt.onLeftHiddenState(o000oooo.HISPj7KHQ7);
                }
                arrayList.remove(size);
            }
            RecyclerView recyclerView = o000oooo.HISPj7KHQ7;
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                recyclerView.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeAllViews();
            this.mLayout = oooO0o0;
            if (oooO0o0 != null) {
                if (oooO0o0.mRecyclerView == null) {
                    oooO0o0.setRecyclerView(this);
                    if (this.mIsAttached) {
                        this.mLayout.dispatchAttachedToWindow(this);
                    }
                } else {
                    StringBuilder sb = new StringBuilder("LayoutManager ");
                    sb.append(oooO0o0);
                    sb.append(" is already attached to a RecyclerView:");
                    throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(oooO0o0.mRecyclerView, sb));
                }
            }
            this.mRecycler.OooO0oO();
            requestLayout();
        }
    }

    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition((LayoutTransition) null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().OyIbF7L6XB(z);
    }

    public void setOnFlingListener(C2438Ooooooo ooooooo) {
        this.mOnFlingListener = ooooooo;
    }

    @Deprecated
    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mScrollListener = onScrollListener;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.mPreserveFocusAfterLayout = z;
    }

    public void setRecycledViewPool(o00O0O o00o0o) {
        OooO0o oooO0o = this.mRecycler;
        RecyclerView recyclerView = oooO0o.R7N8DF4OVS;
        oooO0o.cWbN6pumKk(recyclerView.mAdapter, false);
        o00O0O o00o0o2 = oooO0o.BsUTWEAMAI;
        if (o00o0o2 != null) {
            o00o0o2.Wja3o2vx62--;
        }
        oooO0o.BsUTWEAMAI = o00o0o;
        if (!(o00o0o == null || recyclerView.getAdapter() == null)) {
            oooO0o.BsUTWEAMAI.Wja3o2vx62++;
        }
        oooO0o.R7N8DF4OVS();
    }

    @Deprecated
    public void setRecyclerListener(o00Oo0 o00oo0) {
    }

    public void setScrollState(int i) {
        if (i != this.mScrollState) {
            if (sVerboseLoggingEnabled) {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "setting scroll state to ", " from ");
                OooOO0.append(this.mScrollState);
                Log.d(TAG, OooOO0.toString(), new Exception());
            }
            this.mScrollState = i;
            if (i != 2) {
                stopScrollersInternal();
            }
            dispatchOnScrollStateChanged(i);
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i != 1) {
                Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
            } else {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(oo000o oo000o) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int i = 0;
        if (!isComputingLayout()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
        if (contentChangeTypes != 0) {
            i = contentChangeTypes;
        }
        this.mEatenAccessibilityChangeFlags |= i;
        return true;
    }

    public void smoothScrollBy(int i, int i2) {
        smoothScrollBy(i, i2, (Interpolator) null);
    }

    public void smoothScrollToPosition(int i) {
        if (!this.mLayoutSuppressed) {
            C0369OooO0o0 oooO0o0 = this.mLayout;
            if (oooO0o0 == null) {
                Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                oooO0o0.smoothScrollToPosition(this, this.mState, i);
            }
        }
    }

    public void startInterceptRequestLayout() {
        int i = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i;
        if (i == 1 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
    }

    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().OooO00o(i, 0);
    }

    public void stopInterceptRequestLayout(boolean z) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            if (!sDebugAssertionsEnabled) {
                this.mInterceptRequestLayoutDepth = 1;
            } else {
                throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
        }
        if (!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    public void stopNestedScroll() {
        getScrollingChildHelper().OooO0O0(0);
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    public final void suppressLayout(boolean z) {
        if (z != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.mLayoutSuppressed = false;
                if (!(!this.mLayoutWasDefered || this.mLayout == null || this.mAdapter == null)) {
                    requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, DECELERATION_RATE, DECELERATION_RATE, 0));
            this.mLayoutSuppressed = true;
            this.mIgnoreMotionEventTillDown = true;
            stopScroll();
        }
    }

    public void swapAdapter(OooO0OO oooO0OO, boolean z) {
        setLayoutFrozen(false);
        setAdapterInternal(oooO0OO, true, z);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i, int i2, Object obj) {
        int i3;
        int i4;
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < SJowARcXwM; i6++) {
            View cWbN6pumKk = this.mChildHelper.cWbN6pumKk(i6);
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(cWbN6pumKk);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i4 = childViewHolderInt.mPosition) >= i && i4 < i5) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((C2435Oooooo) cWbN6pumKk.getLayoutParams()).eyd3OXAZgV = true;
            }
        }
        OooO0o oooO0o = this.mRecycler;
        ArrayList arrayList = oooO0o.eyd3OXAZgV;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0372OooOO0o oooOO0o = (C0372OooOO0o) arrayList.get(size);
            if (oooOO0o != null && (i3 = oooOO0o.mPosition) >= i && i3 < i5) {
                oooOO0o.addFlags(2);
                oooO0o.OyIbF7L6XB(size);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public C0372OooOO0o findViewHolderForPosition(int i, boolean z) {
        int SJowARcXwM = this.mChildHelper.SJowARcXwM();
        C0372OooOO0o oooOO0o = null;
        for (int i2 = 0; i2 < SJowARcXwM; i2++) {
            C0372OooOO0o childViewHolderInt = getChildViewHolderInt(this.mChildHelper.cWbN6pumKk(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z) {
                    if (childViewHolderInt.mPosition != i) {
                        continue;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i) {
                    continue;
                }
                if (!this.mChildHelper.OooO0O0(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                oooOO0o = childViewHolderInt;
            }
        }
        return oooOO0o;
    }

    public void onExitLayoutOrScroll(boolean z) {
        int i = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i;
        if (i >= 1) {
            return;
        }
        if (!sDebugAssertionsEnabled || i >= 0) {
            this.mLayoutOrScrollCounter = 0;
            if (z) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
                return;
            }
            return;
        }
        throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator) {
        smoothScrollBy(i, i2, interpolator, Integer.MIN_VALUE);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: androidx.recyclerview.widget.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v45, resolved type: androidx.recyclerview.widget.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v46, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v47, resolved type: androidx.recyclerview.widget.BsUTWEAMAI} */
    /* JADX WARNING: type inference failed for: r0v16, types: [oOOO0O0O.o00OoO.o00o0O, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RecyclerView(android.content.Context r15, android.util.AttributeSet r16, int r17) {
        /*
            r14 = this;
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r14.<init>(r15, r16, r17)
            androidx.recyclerview.widget.OooO0oO r0 = new androidx.recyclerview.widget.OooO0oO
            r0.<init>(r14)
            r6.mObserver = r0
            androidx.recyclerview.widget.OooO0o r0 = new androidx.recyclerview.widget.OooO0o
            r0.<init>(r14)
            r6.mRecycler = r0
            oOOO0O0O.o00OoO.o00000O r0 = new oOOO0O0O.o00OoO.o00000O
            r0.<init>()
            r6.mViewInfoStore = r0
            androidx.recyclerview.widget.OooO00o r0 = new androidx.recyclerview.widget.OooO00o
            r10 = 0
            r0.<init>(r14, r10)
            r6.mUpdateChildViewsRunnable = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.mTempRect = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.mTempRect2 = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r6.mTempRectF = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mRecyclerListeners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mItemDecorations = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mOnItemTouchListeners = r0
            r6.mInterceptRequestLayoutDepth = r10
            r6.mDataSetHasChangedAfterLayout = r10
            r6.mDispatchItemsChangedEvent = r10
            r6.mLayoutOrScrollCounter = r10
            r6.mDispatchScrollCounter = r10
            oOOO0O0O.o00OoO.o00ooo r0 = sDefaultEdgeEffectFactory
            r6.mEdgeEffectFactory = r0
            oOOO0O0O.o00OoO.OooOOO0 r0 = new oOOO0O0O.o00OoO.OooOOO0
            r0.<init>()
            r6.mItemAnimator = r0
            r6.mScrollState = r10
            r11 = -1
            r6.mScrollPointerId = r11
            r0 = 1
            r6.mScaledHorizontalScrollFactor = r0
            r6.mScaledVerticalScrollFactor = r0
            r12 = 1
            r6.mPreserveFocusAfterLayout = r12
            androidx.recyclerview.widget.OooOO0O r0 = new androidx.recyclerview.widget.OooOO0O
            r0.<init>(r14)
            r6.mViewFlinger = r0
            boolean r0 = ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L_0x0083
            androidx.recyclerview.widget.BsUTWEAMAI r0 = new androidx.recyclerview.widget.BsUTWEAMAI
            r0.<init>()
            goto L_0x0084
        L_0x0083:
            r0 = 0
        L_0x0084:
            r6.mPrefetchRegistry = r0
            oOOO0O0O.o00OoO.o00o0O r0 = new oOOO0O0O.o00OoO.o00o0O
            r0.<init>()
            r0.HISPj7KHQ7 = r11
            r0.Wja3o2vx62 = r10
            r0.eyd3OXAZgV = r10
            r0.DxDJysLV5r = r12
            r0.BsUTWEAMAI = r10
            r0.R7N8DF4OVS = r10
            r0.cWbN6pumKk = r10
            r0.SJowARcXwM = r10
            r0.OyIbF7L6XB = r10
            r0.OooO00o = r10
            r0.OooO0O0 = r10
            r6.mState = r0
            r6.mItemsAddedOrRemoved = r10
            r6.mItemsChanged = r10
            oOOO0O0O.o00OoO.o000oOoO r0 = new oOOO0O0O.o00OoO.o000oOoO
            r0.<init>(r14)
            r6.mItemAnimatorListener = r0
            r6.mPostedAnimatorRunner = r10
            r0 = 2
            int[] r1 = new int[r0]
            r6.mMinMaxLayoutPositions = r1
            int[] r1 = new int[r0]
            r6.mScrollOffset = r1
            int[] r1 = new int[r0]
            r6.mNestedOffsets = r1
            int[] r1 = new int[r0]
            r6.mReusableIntPair = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r6.mPendingAccessibilityImportanceChange = r1
            androidx.recyclerview.widget.OooO00o r1 = new androidx.recyclerview.widget.OooO00o
            r1.<init>(r14, r12)
            r6.mItemAnimatorRunner = r1
            r6.mLastAutoMeasureNonExactMeasuredWidth = r10
            r6.mLastAutoMeasureNonExactMeasuredHeight = r10
            oOOO0O0O.o00OoO.o000oOoO r1 = new oOOO0O0O.o00OoO.o000oOoO
            r1.<init>(r14)
            r6.mViewInfoProcessCallback = r1
            r14.setScrollContainer(r12)
            r14.setFocusableInTouchMode(r12)
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r15)
            int r2 = r1.getScaledTouchSlop()
            r6.mTouchSlop = r2
            float r2 = r1.getScaledHorizontalScrollFactor()
            r6.mScaledHorizontalScrollFactor = r2
            float r2 = r1.getScaledVerticalScrollFactor()
            r6.mScaledVerticalScrollFactor = r2
            int r2 = r1.getScaledMinimumFlingVelocity()
            r6.mMinFlingVelocity = r2
            int r1 = r1.getScaledMaximumFlingVelocity()
            r6.mMaxFlingVelocity = r1
            android.content.res.Resources r1 = r15.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            r2 = 1126170624(0x43200000, float:160.0)
            float r1 = r1 * r2
            r2 = 1136724797(0x43c10b3d, float:386.0878)
            float r1 = r1 * r2
            r2 = 1062668861(0x3f570a3d, float:0.84)
            float r1 = r1 * r2
            r6.mPhysicalCoef = r1
            int r1 = r14.getOverScrollMode()
            if (r1 != r0) goto L_0x0121
            r0 = r12
            goto L_0x0122
        L_0x0121:
            r0 = r10
        L_0x0122:
            r14.setWillNotDraw(r0)
            androidx.recyclerview.widget.OooO0Oo r0 = r6.mItemAnimator
            oOOO0O0O.o00OoO.Ooooo00 r1 = r6.mItemAnimatorListener
            r0.OooO0o(r1)
            r14.initAdapterManager()
            r14.initChildrenHelper()
            r14.initAutofill()
            int r0 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r0 = r14.getImportantForAccessibility()
            if (r0 != 0) goto L_0x0140
            r14.setImportantForAccessibility(r12)
        L_0x0140:
            android.content.Context r0 = r14.getContext()
            java.lang.String r1 = "accessibility"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            r6.mAccessibilityManager = r0
            oOOO0O0O.o00OoO.o00oO0O r0 = new oOOO0O0O.o00OoO.o00oO0O
            r0.<init>(r14)
            r14.setAccessibilityDelegateCompat(r0)
            int[] r0 = androidx.recyclerview.R.styleable.RecyclerView
            android.content.res.TypedArray r13 = r15.obtainStyledAttributes(r8, r0, r9, r10)
            int[] r2 = androidx.recyclerview.R.styleable.RecyclerView
            r0 = r14
            r1 = r15
            r3 = r16
            r4 = r13
            r5 = r17
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0Oo(r0, r1, r2, r3, r4, r5)
            int r0 = androidx.recyclerview.R.styleable.RecyclerView_layoutManager
            java.lang.String r2 = r13.getString(r0)
            int r0 = androidx.recyclerview.R.styleable.RecyclerView_android_descendantFocusability
            int r0 = r13.getInt(r0, r11)
            if (r0 != r11) goto L_0x017b
            r0 = 262144(0x40000, float:3.67342E-40)
            r14.setDescendantFocusability(r0)
        L_0x017b:
            int r0 = androidx.recyclerview.R.styleable.RecyclerView_android_clipToPadding
            boolean r0 = r13.getBoolean(r0, r12)
            r6.mClipToPadding = r0
            int r0 = androidx.recyclerview.R.styleable.RecyclerView_fastScrollEnabled
            boolean r0 = r13.getBoolean(r0, r10)
            r6.mEnableFastScroller = r0
            if (r0 == 0) goto L_0x01ac
            int r0 = androidx.recyclerview.R.styleable.RecyclerView_fastScrollVerticalThumbDrawable
            android.graphics.drawable.Drawable r0 = r13.getDrawable(r0)
            android.graphics.drawable.StateListDrawable r0 = (android.graphics.drawable.StateListDrawable) r0
            int r1 = androidx.recyclerview.R.styleable.RecyclerView_fastScrollVerticalTrackDrawable
            android.graphics.drawable.Drawable r1 = r13.getDrawable(r1)
            int r3 = androidx.recyclerview.R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable
            android.graphics.drawable.Drawable r3 = r13.getDrawable(r3)
            android.graphics.drawable.StateListDrawable r3 = (android.graphics.drawable.StateListDrawable) r3
            int r4 = androidx.recyclerview.R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable
            android.graphics.drawable.Drawable r4 = r13.getDrawable(r4)
            r14.initFastScroller(r0, r1, r3, r4)
        L_0x01ac:
            r13.recycle()
            r5 = 0
            r0 = r14
            r1 = r15
            r3 = r16
            r4 = r17
            r0.createLayoutManager(r1, r2, r3, r4, r5)
            int[] r2 = NESTED_SCROLLING_ATTRS
            android.content.res.TypedArray r11 = r15.obtainStyledAttributes(r8, r2, r9, r10)
            r0 = r14
            r1 = r15
            r3 = r16
            r4 = r11
            r5 = r17
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0Oo(r0, r1, r2, r3, r4, r5)
            boolean r0 = r11.getBoolean(r10, r12)
            r11.recycle()
            r14.setNestedScrollingEnabled(r0)
            oOOO0O0O.o000o00o.C1594HISPj7KHQ7.DxDJysLV5r(r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().eyd3OXAZgV(i, i2, iArr, iArr2, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().BsUTWEAMAI(i, i2, i3, i4, iArr, i5, (int[]) null);
    }

    public boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().cWbN6pumKk(i);
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3) {
        smoothScrollBy(i, i2, interpolator, i3, false);
    }

    public boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().OooO00o(i, i2);
    }

    public void stopNestedScroll(int i) {
        getScrollingChildHelper().OooO0O0(i);
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            int i4 = 0;
            if (!oooO0o0.canScrollHorizontally()) {
                i = 0;
            }
            if (!this.mLayout.canScrollVertically()) {
                i2 = 0;
            }
            if (i != 0 || i2 != 0) {
                if (i3 == Integer.MIN_VALUE || i3 > 0) {
                    if (z) {
                        if (i != 0) {
                            i4 = 1;
                        }
                        if (i2 != 0) {
                            i4 |= 2;
                        }
                        startNestedScroll(i4, 1);
                    }
                    this.mViewFlinger.eyd3OXAZgV(i, i2, interpolator, i3);
                    return;
                }
                scrollBy(i, i2);
            }
        }
    }

    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().BsUTWEAMAI(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public void addItemDecoration(C2432OooooO0 oooooO0) {
        addItemDecoration(oooooO0, -1);
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C0369OooO0o0 oooO0o0 = this.mLayout;
        if (oooO0o0 != null) {
            return oooO0o0.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException(OooOOO0.R7N8DF4OVS(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
