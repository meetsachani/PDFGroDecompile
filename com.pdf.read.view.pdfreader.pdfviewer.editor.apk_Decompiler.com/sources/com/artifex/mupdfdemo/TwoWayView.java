package com.artifex.mupdfdemo;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.ContextMenu;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.Checkable;
import android.widget.ListAdapter;
import android.widget.Scroller;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0791OooOo00;
import oOOO0O0O.OoooOo0.C0793OyIbF7L6XB;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000o00O.C1583BsUTWEAMAI;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class TwoWayView extends AdapterView<ListAdapter> implements ViewTreeObserver.OnTouchModeChangeListener {
    private static final int CHECK_POSITION_SEARCH_DISTANCE = 20;
    private static final int INVALID_POINTER = -1;
    private static final int LAYOUT_FORCE_BOTTOM = 3;
    private static final int LAYOUT_FORCE_TOP = 1;
    private static final int LAYOUT_MOVE_SELECTION = 6;
    private static final int LAYOUT_NORMAL = 0;
    private static final int LAYOUT_SET_SELECTION = 2;
    private static final int LAYOUT_SPECIFIC = 4;
    private static final int LAYOUT_SYNC = 5;
    private static final String LOGTAG = "TwoWayView";
    private static final float MAX_SCROLL_FACTOR = 0.33f;
    private static final int MIN_SCROLL_PREVIEW_PIXELS = 10;
    private static final int NO_POSITION = -1;
    public static final int[] STATE_NOTHING = {0};
    private static final int SYNC_FIRST_POSITION = 1;
    private static final int SYNC_MAX_DURATION_MILLIS = 100;
    private static final int SYNC_SELECTED_POSITION = 0;
    private static final int TOUCH_MODE_DONE_WAITING = 2;
    private static final int TOUCH_MODE_DOWN = 0;
    private static final int TOUCH_MODE_DRAGGING = 3;
    private static final int TOUCH_MODE_FLINGING = 4;
    private static final int TOUCH_MODE_OFF = 1;
    private static final int TOUCH_MODE_ON = 0;
    private static final int TOUCH_MODE_OVERSCROLL = 5;
    private static final int TOUCH_MODE_REST = -1;
    private static final int TOUCH_MODE_TAP = 1;
    private static final int TOUCH_MODE_UNKNOWN = -1;
    private ListItemAccessibilityDelegate mAccessibilityDelegate;
    private int mActivePointerId;
    /* access modifiers changed from: private */
    public ListAdapter mAdapter;
    private boolean mAreAllItemsSelectable;
    private final ArrowScrollFocusResult mArrowScrollFocusResult;
    private boolean mBlockLayoutRequests;
    private SparseBooleanArray mCheckStates;
    C0795SJowARcXwM mCheckedIdStates;
    private int mCheckedItemCount;
    private ChoiceMode mChoiceMode;
    /* access modifiers changed from: private */
    public final Context mContext;
    private ContextMenu.ContextMenuInfo mContextMenuInfo;
    /* access modifiers changed from: private */
    public boolean mDataChanged;
    private AdapterDataSetObserver mDataSetObserver;
    private boolean mDesiredFocusableInTouchModeState;
    private boolean mDesiredFocusableState;
    private boolean mDrawSelectorOnTop;
    private View mEmptyView;
    private C1583BsUTWEAMAI mEndEdge;
    /* access modifiers changed from: private */
    public int mFirstPosition;
    private final int mFlingVelocity;
    /* access modifiers changed from: private */
    public boolean mHasStableIds;
    private boolean mInLayout;
    private boolean mIsAttached;
    private boolean mIsChildViewEnabled;
    final boolean[] mIsScrap;
    /* access modifiers changed from: private */
    public boolean mIsVertical;
    /* access modifiers changed from: private */
    public int mItemCount;
    private int mItemMargin;
    private boolean mItemsCanFocus;
    private int mLastAccessibilityScrollEventFromIndex;
    private int mLastAccessibilityScrollEventToIndex;
    private int mLastScrollState;
    private int mLastTouchMode;
    private float mLastTouchPos;
    /* access modifiers changed from: private */
    public int mLayoutMode;
    private final int mMaximumVelocity;
    /* access modifiers changed from: private */
    public int mMotionPosition;
    /* access modifiers changed from: private */
    public boolean mNeedSync;
    /* access modifiers changed from: private */
    public int mNextSelectedPosition;
    /* access modifiers changed from: private */
    public long mNextSelectedRowId;
    /* access modifiers changed from: private */
    public int mOldItemCount;
    private int mOldSelectedPosition;
    private long mOldSelectedRowId;
    private OnScrollListener mOnScrollListener;
    private int mOverScroll;
    private final int mOverscrollDistance;
    private CheckForKeyLongPress mPendingCheckForKeyLongPress;
    private CheckForLongPress mPendingCheckForLongPress;
    private CheckForTap mPendingCheckForTap;
    private SavedState mPendingSync;
    private PerformClick mPerformClick;
    /* access modifiers changed from: private */
    public Runnable mPositionScrollAfterLayout;
    private PositionScroller mPositionScroller;
    private final RecycleBin mRecycler;
    private int mResurrectToPosition;
    private final Scroller mScroller;
    /* access modifiers changed from: private */
    public int mSelectedPosition;
    /* access modifiers changed from: private */
    public long mSelectedRowId;
    private int mSelectedStart;
    private SelectionNotifier mSelectionNotifier;
    /* access modifiers changed from: private */
    public Drawable mSelector;
    private int mSelectorPosition;
    private final Rect mSelectorRect;
    private int mSpecificStart;
    private C1583BsUTWEAMAI mStartEdge;
    private int mSyncMode;
    private int mSyncPosition;
    private long mSyncRowId;
    private long mSyncSize;
    private final Rect mTempRect;
    private Rect mTouchFrame;
    /* access modifiers changed from: private */
    public int mTouchMode;
    /* access modifiers changed from: private */
    public Runnable mTouchModeReset;
    private float mTouchRemainderPos;
    private final int mTouchSlop;
    private VelocityTracker mVelocityTracker;

    public class AdapterDataSetObserver extends DataSetObserver {
        private Parcelable mInstanceState;

        public /* synthetic */ AdapterDataSetObserver(TwoWayView twoWayView, int i) {
            this();
        }

        public void onChanged() {
            TwoWayView.this.mDataChanged = true;
            TwoWayView twoWayView = TwoWayView.this;
            twoWayView.mOldItemCount = twoWayView.mItemCount;
            TwoWayView twoWayView2 = TwoWayView.this;
            twoWayView2.mItemCount = twoWayView2.getAdapter().getCount();
            if (!TwoWayView.this.mHasStableIds || this.mInstanceState == null || TwoWayView.this.mOldItemCount != 0 || TwoWayView.this.mItemCount <= 0) {
                TwoWayView.this.rememberSyncState();
            } else {
                TwoWayView.this.onRestoreInstanceState(this.mInstanceState);
                this.mInstanceState = null;
            }
            TwoWayView.this.checkFocus();
            TwoWayView.this.requestLayout();
        }

        public void onInvalidated() {
            TwoWayView.this.mDataChanged = true;
            if (TwoWayView.this.mHasStableIds) {
                this.mInstanceState = TwoWayView.this.onSaveInstanceState();
            }
            TwoWayView twoWayView = TwoWayView.this;
            twoWayView.mOldItemCount = twoWayView.mItemCount;
            TwoWayView.this.mItemCount = 0;
            TwoWayView.this.mSelectedPosition = -1;
            TwoWayView.this.mSelectedRowId = Long.MIN_VALUE;
            TwoWayView.this.mNextSelectedPosition = -1;
            TwoWayView.this.mNextSelectedRowId = Long.MIN_VALUE;
            TwoWayView.this.mNeedSync = false;
            TwoWayView.this.checkFocus();
            TwoWayView.this.requestLayout();
        }

        private AdapterDataSetObserver() {
            this.mInstanceState = null;
        }
    }

    public static class ArrowScrollFocusResult {
        private int mAmountToScroll;
        private int mSelectedPosition;

        public /* synthetic */ ArrowScrollFocusResult(int i) {
            this();
        }

        public int getAmountToScroll() {
            return this.mAmountToScroll;
        }

        public int getSelectedPosition() {
            return this.mSelectedPosition;
        }

        public void populate(int i, int i2) {
            this.mSelectedPosition = i;
            this.mAmountToScroll = i2;
        }

        private ArrowScrollFocusResult() {
        }
    }

    public class CheckForKeyLongPress extends WindowRunnnable implements Runnable {
        public /* synthetic */ CheckForKeyLongPress(TwoWayView twoWayView, int i) {
            this();
        }

        public void run() {
            boolean z;
            if (TwoWayView.this.isPressed() && TwoWayView.this.mSelectedPosition >= 0) {
                View childAt = TwoWayView.this.getChildAt(TwoWayView.this.mSelectedPosition - TwoWayView.this.mFirstPosition);
                if (!TwoWayView.this.mDataChanged) {
                    if (sameWindow()) {
                        TwoWayView twoWayView = TwoWayView.this;
                        z = twoWayView.performLongPress(childAt, twoWayView.mSelectedPosition, TwoWayView.this.mSelectedRowId);
                    } else {
                        z = false;
                    }
                    if (z) {
                        TwoWayView.this.setPressed(false);
                        childAt.setPressed(false);
                        return;
                    }
                    return;
                }
                TwoWayView.this.setPressed(false);
                if (childAt != null) {
                    childAt.setPressed(false);
                }
            }
        }

        private CheckForKeyLongPress() {
            super(TwoWayView.this, 0);
        }
    }

    public class CheckForLongPress extends WindowRunnnable implements Runnable {
        public /* synthetic */ CheckForLongPress(TwoWayView twoWayView, int i) {
            this();
        }

        public void run() {
            int SJowARcXwM = TwoWayView.this.mMotionPosition;
            TwoWayView twoWayView = TwoWayView.this;
            View childAt = twoWayView.getChildAt(SJowARcXwM - twoWayView.mFirstPosition);
            if (childAt != null) {
                if ((!sameWindow() || TwoWayView.this.mDataChanged) ? false : TwoWayView.this.performLongPress(childAt, SJowARcXwM, TwoWayView.this.mAdapter.getItemId(TwoWayView.this.mMotionPosition))) {
                    TwoWayView.this.mTouchMode = -1;
                    TwoWayView.this.setPressed(false);
                    childAt.setPressed(false);
                    return;
                }
                TwoWayView.this.mTouchMode = 2;
            }
        }

        private CheckForLongPress() {
            super(TwoWayView.this, 0);
        }
    }

    public final class CheckForTap implements Runnable {
        public /* synthetic */ CheckForTap(TwoWayView twoWayView, int i) {
            this();
        }

        public void run() {
            if (TwoWayView.this.mTouchMode == 0) {
                TwoWayView.this.mTouchMode = 1;
                TwoWayView twoWayView = TwoWayView.this;
                View childAt = twoWayView.getChildAt(twoWayView.mMotionPosition - TwoWayView.this.mFirstPosition);
                if (childAt != null && !childAt.hasFocusable()) {
                    TwoWayView.this.mLayoutMode = 0;
                    if (!TwoWayView.this.mDataChanged) {
                        TwoWayView.this.setPressed(true);
                        childAt.setPressed(true);
                        TwoWayView.this.layoutChildren();
                        TwoWayView twoWayView2 = TwoWayView.this;
                        twoWayView2.positionSelector(twoWayView2.mMotionPosition, childAt);
                        TwoWayView.this.refreshDrawableState();
                        TwoWayView twoWayView3 = TwoWayView.this;
                        twoWayView3.positionSelector(twoWayView3.mMotionPosition, childAt);
                        TwoWayView.this.refreshDrawableState();
                        boolean isLongClickable = TwoWayView.this.isLongClickable();
                        if (TwoWayView.this.mSelector != null) {
                            Drawable current = TwoWayView.this.mSelector.getCurrent();
                            if (current instanceof TransitionDrawable) {
                                if (isLongClickable) {
                                    ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                } else {
                                    ((TransitionDrawable) current).resetTransition();
                                }
                            }
                        }
                        if (isLongClickable) {
                            TwoWayView.this.triggerCheckForLongPress();
                        } else {
                            TwoWayView.this.mTouchMode = 2;
                        }
                    } else {
                        TwoWayView.this.mTouchMode = 2;
                    }
                }
            }
        }

        private CheckForTap() {
        }
    }

    public enum ChoiceMode {
        NONE,
        SINGLE,
        MULTIPLE
    }

    public class ListItemAccessibilityDelegate extends C1565Wja3o2vx62 {
        public /* synthetic */ ListItemAccessibilityDelegate(TwoWayView twoWayView, int i) {
            this();
        }

        public void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
            super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
            int positionForView = TwoWayView.this.getPositionForView(view);
            ListAdapter adapter = TwoWayView.this.getAdapter();
            if (positionForView != -1 && adapter != null && TwoWayView.this.isEnabled() && adapter.isEnabled(positionForView)) {
                if (positionForView == TwoWayView.this.getSelectedItemPosition()) {
                    r7n8df4ovs.Ooooo0o(true);
                    r7n8df4ovs.HISPj7KHQ7(8);
                } else {
                    r7n8df4ovs.HISPj7KHQ7(4);
                }
                if (TwoWayView.this.isClickable()) {
                    r7n8df4ovs.HISPj7KHQ7(16);
                    r7n8df4ovs.OooOoo0(true);
                }
                if (TwoWayView.this.isLongClickable()) {
                    r7n8df4ovs.HISPj7KHQ7(32);
                    r7n8df4ovs.OoooO00(true);
                }
            }
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            int positionForView = TwoWayView.this.getPositionForView(view);
            ListAdapter adapter = TwoWayView.this.getAdapter();
            if (positionForView == -1 || adapter == null || !TwoWayView.this.isEnabled() || !adapter.isEnabled(positionForView)) {
                return false;
            }
            long itemIdAtPosition = TwoWayView.this.getItemIdAtPosition(positionForView);
            if (i != 4) {
                if (i != 8) {
                    if (i == 16) {
                        return TwoWayView.this.isClickable() && TwoWayView.this.performItemClick(view, positionForView, itemIdAtPosition);
                    }
                    if (i != 32) {
                        return false;
                    }
                    return TwoWayView.this.isLongClickable() && TwoWayView.this.performLongPress(view, positionForView, itemIdAtPosition);
                } else if (TwoWayView.this.getSelectedItemPosition() != positionForView) {
                    return false;
                } else {
                    TwoWayView.this.setSelection(-1);
                    return true;
                }
            } else if (TwoWayView.this.getSelectedItemPosition() == positionForView) {
                return false;
            } else {
                TwoWayView.this.setSelection(positionForView);
                return true;
            }
        }

        private ListItemAccessibilityDelegate() {
        }
    }

    public interface OnScrollListener {
        public static final int SCROLL_STATE_FLING = 2;
        public static final int SCROLL_STATE_IDLE = 0;
        public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

        void onScroll(TwoWayView twoWayView, int i, int i2, int i3);

        void onScrollStateChanged(TwoWayView twoWayView, int i);
    }

    public enum Orientation {
        HORIZONTAL,
        VERTICAL
    }

    public class PerformClick extends WindowRunnnable implements Runnable {
        int mClickMotionPosition;

        public /* synthetic */ PerformClick(TwoWayView twoWayView, int i) {
            this();
        }

        public void run() {
            if (!TwoWayView.this.mDataChanged) {
                ListAdapter HISPj7KHQ7 = TwoWayView.this.mAdapter;
                int i = this.mClickMotionPosition;
                if (HISPj7KHQ7 != null && TwoWayView.this.mItemCount > 0 && i != -1 && i < HISPj7KHQ7.getCount() && sameWindow()) {
                    TwoWayView twoWayView = TwoWayView.this;
                    View childAt = twoWayView.getChildAt(i - twoWayView.mFirstPosition);
                    if (childAt != null) {
                        TwoWayView.this.performItemClick(childAt, i, HISPj7KHQ7.getItemId(i));
                    }
                }
            }
        }

        private PerformClick() {
            super(TwoWayView.this, 0);
        }
    }

    public class PositionScroller implements Runnable {
        private static final int MOVE_AFTER_BOUND = 3;
        private static final int MOVE_AFTER_POS = 1;
        private static final int MOVE_BEFORE_BOUND = 4;
        private static final int MOVE_BEFORE_POS = 2;
        private static final int MOVE_OFFSET = 5;
        private static final int SCROLL_DURATION = 200;
        private int mBoundPosition;
        private final int mExtraScroll;
        private int mLastSeenPosition;
        private int mMode;
        private int mOffsetFromStart;
        private int mScrollDuration;
        private int mTargetPosition;

        public PositionScroller() {
            this.mExtraScroll = ViewConfiguration.get(TwoWayView.this.mContext).getScaledFadingEdgeLength();
        }

        public void run() {
            int availableSize = TwoWayView.this.getAvailableSize();
            int DxDJysLV5r = TwoWayView.this.mFirstPosition;
            int paddingTop = TwoWayView.this.mIsVertical ? TwoWayView.this.getPaddingTop() : TwoWayView.this.getPaddingLeft();
            int paddingBottom = TwoWayView.this.mIsVertical ? TwoWayView.this.getPaddingBottom() : TwoWayView.this.getPaddingRight();
            int i = this.mMode;
            if (i != 1) {
                int i2 = 0;
                if (i != 2) {
                    if (i == 3) {
                        int childCount = TwoWayView.this.getChildCount();
                        if (DxDJysLV5r != this.mBoundPosition && childCount > 1 && childCount + DxDJysLV5r < TwoWayView.this.mItemCount) {
                            int i3 = DxDJysLV5r + 1;
                            if (i3 == this.mLastSeenPosition) {
                                TwoWayView twoWayView = TwoWayView.this;
                                int i4 = C1550OoooOo0.HISPj7KHQ7;
                                twoWayView.postOnAnimation(this);
                                return;
                            }
                            View childAt = TwoWayView.this.getChildAt(1);
                            int childSize = TwoWayView.this.getChildSize(childAt);
                            int childStartEdge = TwoWayView.this.getChildStartEdge(childAt);
                            int max = Math.max(paddingBottom, this.mExtraScroll);
                            if (i3 < this.mBoundPosition) {
                                TwoWayView.this.smoothScrollBy(Math.max(0, (childSize + childStartEdge) - max), this.mScrollDuration);
                                this.mLastSeenPosition = i3;
                                TwoWayView twoWayView2 = TwoWayView.this;
                                int i5 = C1550OoooOo0.HISPj7KHQ7;
                                twoWayView2.postOnAnimation(this);
                            } else if (childSize > max) {
                                TwoWayView.this.smoothScrollBy(childSize - max, this.mScrollDuration);
                            }
                        }
                    } else if (i == 4) {
                        int childCount2 = TwoWayView.this.getChildCount() - 2;
                        if (childCount2 >= 0) {
                            int i6 = DxDJysLV5r + childCount2;
                            if (i6 == this.mLastSeenPosition) {
                                TwoWayView twoWayView3 = TwoWayView.this;
                                int i7 = C1550OoooOo0.HISPj7KHQ7;
                                twoWayView3.postOnAnimation(this);
                                return;
                            }
                            View childAt2 = TwoWayView.this.getChildAt(childCount2);
                            int childSize2 = TwoWayView.this.getChildSize(childAt2);
                            int childStartEdge2 = TwoWayView.this.getChildStartEdge(childAt2);
                            int i8 = availableSize - childStartEdge2;
                            int max2 = Math.max(paddingTop, this.mExtraScroll);
                            this.mLastSeenPosition = i6;
                            if (i6 > this.mBoundPosition) {
                                TwoWayView.this.smoothScrollBy(-(i8 - max2), this.mScrollDuration);
                                TwoWayView twoWayView4 = TwoWayView.this;
                                int i9 = C1550OoooOo0.HISPj7KHQ7;
                                twoWayView4.postOnAnimation(this);
                                return;
                            }
                            int i10 = availableSize - max2;
                            int i11 = childStartEdge2 + childSize2;
                            if (i10 > i11) {
                                TwoWayView.this.smoothScrollBy(-(i10 - i11), this.mScrollDuration);
                            }
                        }
                    } else if (i == 5) {
                        if (this.mLastSeenPosition == DxDJysLV5r) {
                            TwoWayView twoWayView5 = TwoWayView.this;
                            int i12 = C1550OoooOo0.HISPj7KHQ7;
                            twoWayView5.postOnAnimation(this);
                            return;
                        }
                        this.mLastSeenPosition = DxDJysLV5r;
                        int childCount3 = TwoWayView.this.getChildCount();
                        int i13 = this.mTargetPosition;
                        int i14 = (DxDJysLV5r + childCount3) - 1;
                        if (i13 < DxDJysLV5r) {
                            i2 = (DxDJysLV5r - i13) + 1;
                        } else if (i13 > i14) {
                            i2 = i13 - i14;
                        }
                        float min = Math.min(Math.abs((float) (i2 / childCount3)), 1.0f);
                        if (i13 < DxDJysLV5r) {
                            TwoWayView twoWayView6 = TwoWayView.this;
                            twoWayView6.smoothScrollBy((int) (((float) (-twoWayView6.getSize())) * min), (int) (((float) this.mScrollDuration) * min));
                            TwoWayView twoWayView7 = TwoWayView.this;
                            int i15 = C1550OoooOo0.HISPj7KHQ7;
                            twoWayView7.postOnAnimation(this);
                        } else if (i13 > i14) {
                            TwoWayView twoWayView8 = TwoWayView.this;
                            twoWayView8.smoothScrollBy((int) (((float) twoWayView8.getSize()) * min), (int) (((float) this.mScrollDuration) * min));
                            TwoWayView twoWayView9 = TwoWayView.this;
                            int i16 = C1550OoooOo0.HISPj7KHQ7;
                            twoWayView9.postOnAnimation(this);
                        } else {
                            int childStartEdge3 = TwoWayView.this.getChildStartEdge(TwoWayView.this.getChildAt(i13 - DxDJysLV5r)) - this.mOffsetFromStart;
                            TwoWayView.this.smoothScrollBy(childStartEdge3, (Math.abs(childStartEdge3) / TwoWayView.this.getSize()) * this.mScrollDuration);
                        }
                    }
                } else if (DxDJysLV5r == this.mLastSeenPosition) {
                    TwoWayView twoWayView10 = TwoWayView.this;
                    int i17 = C1550OoooOo0.HISPj7KHQ7;
                    twoWayView10.postOnAnimation(this);
                } else {
                    View childAt3 = TwoWayView.this.getChildAt(0);
                    if (childAt3 != null) {
                        int childStartEdge4 = TwoWayView.this.getChildStartEdge(childAt3);
                        if (DxDJysLV5r > 0) {
                            paddingTop = Math.max(this.mExtraScroll, paddingTop);
                        }
                        TwoWayView.this.smoothScrollBy(childStartEdge4 - paddingTop, this.mScrollDuration);
                        this.mLastSeenPosition = DxDJysLV5r;
                        if (DxDJysLV5r > this.mTargetPosition) {
                            TwoWayView twoWayView11 = TwoWayView.this;
                            int i18 = C1550OoooOo0.HISPj7KHQ7;
                            twoWayView11.postOnAnimation(this);
                        }
                    }
                }
            } else {
                int childCount4 = TwoWayView.this.getChildCount() - 1;
                if (childCount4 >= 0) {
                    int i19 = DxDJysLV5r + childCount4;
                    if (i19 == this.mLastSeenPosition) {
                        TwoWayView twoWayView12 = TwoWayView.this;
                        int i20 = C1550OoooOo0.HISPj7KHQ7;
                        twoWayView12.postOnAnimation(this);
                        return;
                    }
                    View childAt4 = TwoWayView.this.getChildAt(childCount4);
                    int childSize3 = TwoWayView.this.getChildSize(childAt4);
                    int childStartEdge5 = availableSize - TwoWayView.this.getChildStartEdge(childAt4);
                    if (i19 < TwoWayView.this.mItemCount - 1) {
                        paddingBottom = Math.max(paddingBottom, this.mExtraScroll);
                    }
                    TwoWayView.this.smoothScrollBy((childSize3 - childStartEdge5) + paddingBottom, this.mScrollDuration);
                    this.mLastSeenPosition = i19;
                    if (i19 < this.mTargetPosition) {
                        TwoWayView twoWayView13 = TwoWayView.this;
                        int i21 = C1550OoooOo0.HISPj7KHQ7;
                        twoWayView13.postOnAnimation(this);
                    }
                }
            }
        }

        public void scrollToVisible(int i, int i2, int i3) {
            int childCount = TwoWayView.this.getChildCount();
            int DxDJysLV5r = TwoWayView.this.mFirstPosition;
            int i4 = (childCount + DxDJysLV5r) - 1;
            int startEdge = TwoWayView.this.getStartEdge();
            int endEdge = TwoWayView.this.getEndEdge();
            if (i < DxDJysLV5r || i > i4) {
                StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, DxDJysLV5r, "scrollToVisible called with targetPosition ", " not visible [", ", ");
                BsUTWEAMAI.append(i4);
                BsUTWEAMAI.append(d9.i.e);
                Log.w(TwoWayView.LOGTAG, BsUTWEAMAI.toString());
            }
            if (i2 < DxDJysLV5r || i2 > i4) {
                i2 = -1;
            }
            View childAt = TwoWayView.this.getChildAt(i - DxDJysLV5r);
            int childStartEdge = TwoWayView.this.getChildStartEdge(childAt);
            int childEndEdge = TwoWayView.this.getChildEndEdge(childAt);
            int i5 = childEndEdge > endEdge ? childEndEdge - endEdge : 0;
            if (childStartEdge < startEdge) {
                i5 = childStartEdge - startEdge;
            }
            if (i5 != 0) {
                if (i2 >= 0) {
                    View childAt2 = TwoWayView.this.getChildAt(i2 - DxDJysLV5r);
                    int childStartEdge2 = TwoWayView.this.getChildStartEdge(childAt2);
                    int childEndEdge2 = TwoWayView.this.getChildEndEdge(childAt2);
                    int abs = Math.abs(i5);
                    if (i5 < 0 && childEndEdge2 + abs > endEdge) {
                        i5 = Math.max(0, childEndEdge2 - endEdge);
                    } else if (i5 > 0 && childStartEdge2 - abs < startEdge) {
                        i5 = Math.min(0, childStartEdge2 - startEdge);
                    }
                }
                TwoWayView.this.smoothScrollBy(i5, i3);
            }
        }

        public void start(final int i) {
            int i2;
            stop();
            if (TwoWayView.this.mDataChanged) {
                TwoWayView.this.mPositionScrollAfterLayout = new Runnable() {
                    public void run() {
                        PositionScroller.this.start(i);
                    }
                };
                return;
            }
            int childCount = TwoWayView.this.getChildCount();
            if (childCount != 0) {
                int DxDJysLV5r = TwoWayView.this.mFirstPosition;
                int i3 = (childCount + DxDJysLV5r) - 1;
                int max = Math.max(0, Math.min(TwoWayView.this.getCount() - 1, i));
                if (max < DxDJysLV5r) {
                    i2 = (DxDJysLV5r - max) + 1;
                    this.mMode = 2;
                } else if (max > i3) {
                    i2 = (max - i3) + 1;
                    this.mMode = 1;
                } else {
                    scrollToVisible(max, -1, 200);
                    return;
                }
                if (i2 > 0) {
                    this.mScrollDuration = 200 / i2;
                } else {
                    this.mScrollDuration = 200;
                }
                this.mTargetPosition = max;
                this.mBoundPosition = -1;
                this.mLastSeenPosition = -1;
                TwoWayView twoWayView = TwoWayView.this;
                int i4 = C1550OoooOo0.HISPj7KHQ7;
                twoWayView.postOnAnimation(this);
            }
        }

        public void startWithOffset(int i, int i2) {
            startWithOffset(i, i2, 200);
        }

        public void stop() {
            TwoWayView.this.removeCallbacks(this);
        }

        public void startWithOffset(final int i, final int i2, final int i3) {
            int i4;
            stop();
            if (TwoWayView.this.mDataChanged) {
                TwoWayView.this.mPositionScrollAfterLayout = new Runnable() {
                    public void run() {
                        PositionScroller.this.startWithOffset(i, i2, i3);
                    }
                };
                return;
            }
            int childCount = TwoWayView.this.getChildCount();
            if (childCount != 0) {
                int startEdge = TwoWayView.this.getStartEdge() + i2;
                this.mTargetPosition = Math.max(0, Math.min(TwoWayView.this.getCount() - 1, i));
                this.mOffsetFromStart = startEdge;
                this.mBoundPosition = -1;
                this.mLastSeenPosition = -1;
                this.mMode = 5;
                int DxDJysLV5r = TwoWayView.this.mFirstPosition;
                int i5 = (DxDJysLV5r + childCount) - 1;
                int i6 = this.mTargetPosition;
                if (i6 < DxDJysLV5r) {
                    i4 = DxDJysLV5r - i6;
                } else if (i6 > i5) {
                    i4 = i6 - i5;
                } else {
                    TwoWayView.this.smoothScrollBy(TwoWayView.this.getChildStartEdge(TwoWayView.this.getChildAt(i6 - DxDJysLV5r)) - startEdge, i3);
                    return;
                }
                float f = (float) (i4 / childCount);
                if (f >= 1.0f) {
                    i3 = (int) (((float) i3) / f);
                }
                this.mScrollDuration = i3;
                this.mLastSeenPosition = -1;
                TwoWayView twoWayView = TwoWayView.this;
                int i7 = C1550OoooOo0.HISPj7KHQ7;
                twoWayView.postOnAnimation(this);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:30:0x006b  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x006f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void start(final int r6, final int r7) {
            /*
                r5 = this;
                r5.stop()
                r0 = -1
                if (r7 != r0) goto L_0x000a
                r5.start(r6)
                return
            L_0x000a:
                com.artifex.mupdfdemo.TwoWayView r1 = com.artifex.mupdfdemo.TwoWayView.this
                boolean r1 = r1.mDataChanged
                if (r1 == 0) goto L_0x001d
                com.artifex.mupdfdemo.TwoWayView r0 = com.artifex.mupdfdemo.TwoWayView.this
                com.artifex.mupdfdemo.TwoWayView$PositionScroller$2 r1 = new com.artifex.mupdfdemo.TwoWayView$PositionScroller$2
                r1.<init>(r6, r7)
                r0.mPositionScrollAfterLayout = r1
                return
            L_0x001d:
                com.artifex.mupdfdemo.TwoWayView r1 = com.artifex.mupdfdemo.TwoWayView.this
                int r1 = r1.getChildCount()
                if (r1 != 0) goto L_0x0026
                return
            L_0x0026:
                com.artifex.mupdfdemo.TwoWayView r2 = com.artifex.mupdfdemo.TwoWayView.this
                int r2 = r2.mFirstPosition
                int r1 = r1 + r2
                r3 = 1
                int r1 = r1 - r3
                com.artifex.mupdfdemo.TwoWayView r4 = com.artifex.mupdfdemo.TwoWayView.this
                int r4 = r4.getCount()
                int r4 = r4 - r3
                int r6 = java.lang.Math.min(r4, r6)
                r4 = 0
                int r6 = java.lang.Math.max(r4, r6)
                r4 = 200(0xc8, float:2.8E-43)
                if (r6 >= r2) goto L_0x0055
                int r1 = r1 - r7
                if (r1 >= r3) goto L_0x0047
                return
            L_0x0047:
                int r2 = r2 - r6
                int r2 = r2 + r3
                int r1 = r1 - r3
                if (r1 >= r2) goto L_0x0051
                r2 = 4
                r5.mMode = r2
            L_0x004f:
                r2 = r1
                goto L_0x0069
            L_0x0051:
                r1 = 2
                r5.mMode = r1
                goto L_0x0069
            L_0x0055:
                if (r6 <= r1) goto L_0x007f
                int r2 = r7 - r2
                if (r2 >= r3) goto L_0x005c
                return
            L_0x005c:
                int r1 = r6 - r1
                int r1 = r1 + r3
                int r2 = r2 - r3
                if (r2 >= r1) goto L_0x0066
                r1 = 3
                r5.mMode = r1
                goto L_0x0069
            L_0x0066:
                r5.mMode = r3
                goto L_0x004f
            L_0x0069:
                if (r2 <= 0) goto L_0x006f
                int r4 = r4 / r2
                r5.mScrollDuration = r4
                goto L_0x0071
            L_0x006f:
                r5.mScrollDuration = r4
            L_0x0071:
                r5.mTargetPosition = r6
                r5.mBoundPosition = r7
                r5.mLastSeenPosition = r0
                com.artifex.mupdfdemo.TwoWayView r6 = com.artifex.mupdfdemo.TwoWayView.this
                int r7 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
                r6.postOnAnimation(r5)
                return
            L_0x007f:
                r5.scrollToVisible(r6, r7, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.PositionScroller.start(int, int):void");
        }
    }

    public class RecycleBin {
        private View[] mActiveViews = new View[0];
        private ArrayList<View> mCurrentScrap;
        private int mFirstActivePosition;
        /* access modifiers changed from: private */
        public RecyclerListener mRecyclerListener;
        private ArrayList<View>[] mScrapViews;
        private C0789OooOOoo mTransientStateViews;
        private int mViewTypeCount;

        public RecycleBin() {
        }

        private void pruneScrapViews() {
            int length = this.mActiveViews.length;
            int i = this.mViewTypeCount;
            ArrayList<View>[] arrayListArr = this.mScrapViews;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                ArrayList<View> arrayList = arrayListArr[i3];
                int size = arrayList.size();
                int i4 = size - length;
                int i5 = size - 1;
                int i6 = 0;
                while (i6 < i4) {
                    TwoWayView.this.removeDetachedView(arrayList.remove(i5), false);
                    i6++;
                    i5--;
                }
            }
            if (this.mTransientStateViews != null) {
                while (i2 < this.mTransientStateViews.cWbN6pumKk()) {
                    int i7 = C1550OoooOo0.HISPj7KHQ7;
                    if (!((View) this.mTransientStateViews.SJowARcXwM(i2)).hasTransientState()) {
                        this.mTransientStateViews.R7N8DF4OVS(i2);
                        i2--;
                    }
                    i2++;
                }
            }
        }

        public void addScrapView(View view, int i) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.scrappedFromPosition = i;
                int i2 = layoutParams.viewType;
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                boolean hasTransientState = view.hasTransientState();
                if (shouldRecycleViewType(i2) && !hasTransientState) {
                    if (this.mViewTypeCount == 1) {
                        this.mCurrentScrap.add(view);
                    } else {
                        this.mScrapViews[i2].add(view);
                    }
                    view.setAccessibilityDelegate((View.AccessibilityDelegate) null);
                    RecyclerListener recyclerListener = this.mRecyclerListener;
                    if (recyclerListener != null) {
                        recyclerListener.onMovedToScrapHeap(view);
                    }
                } else if (hasTransientState) {
                    if (this.mTransientStateViews == null) {
                        this.mTransientStateViews = new C0789OooOOoo();
                    }
                    this.mTransientStateViews.BsUTWEAMAI(i, view);
                }
            }
        }

        public void clear() {
            int i = this.mViewTypeCount;
            if (i == 1) {
                ArrayList<View> arrayList = this.mCurrentScrap;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TwoWayView.this.removeDetachedView(arrayList.remove((size - 1) - i2), false);
                }
            } else {
                for (int i3 = 0; i3 < i; i3++) {
                    ArrayList<View> arrayList2 = this.mScrapViews[i3];
                    int size2 = arrayList2.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        TwoWayView.this.removeDetachedView(arrayList2.remove((size2 - 1) - i4), false);
                    }
                }
            }
            C0789OooOOoo oooOOoo = this.mTransientStateViews;
            if (oooOOoo != null) {
                oooOOoo.Wja3o2vx62();
            }
        }

        public void clearTransientStateViews() {
            C0789OooOOoo oooOOoo = this.mTransientStateViews;
            if (oooOOoo != null) {
                oooOOoo.Wja3o2vx62();
            }
        }

        public void fillActiveViews(int i, int i2) {
            if (this.mActiveViews.length < i) {
                this.mActiveViews = new View[i];
            }
            this.mFirstActivePosition = i2;
            View[] viewArr = this.mActiveViews;
            for (int i3 = 0; i3 < i; i3++) {
                viewArr[i3] = TwoWayView.this.getChildAt(i3);
            }
        }

        public View getActiveView(int i) {
            int i2 = i - this.mFirstActivePosition;
            View[] viewArr = this.mActiveViews;
            if (i2 < 0 || i2 >= viewArr.length) {
                return null;
            }
            View view = viewArr[i2];
            viewArr[i2] = null;
            return view;
        }

        public View getScrapView(int i) {
            if (this.mViewTypeCount == 1) {
                return retrieveFromScrap(this.mCurrentScrap, i);
            }
            int itemViewType = TwoWayView.this.mAdapter.getItemViewType(i);
            if (itemViewType < 0) {
                return null;
            }
            ArrayList<View>[] arrayListArr = this.mScrapViews;
            if (itemViewType < arrayListArr.length) {
                return retrieveFromScrap(arrayListArr[itemViewType], i);
            }
            return null;
        }

        public View getTransientStateView(int i) {
            C0789OooOOoo oooOOoo = this.mTransientStateViews;
            if (oooOOoo == null) {
                return null;
            }
            if (oooOOoo.o0000OO0) {
                C0791OooOo00.HISPj7KHQ7(oooOOoo);
            }
            int HISPj7KHQ7 = C0799HISPj7KHQ7.HISPj7KHQ7(oooOOoo.o0000OOo, i, oooOOoo.o0000OO);
            if (HISPj7KHQ7 < 0) {
                return null;
            }
            View view = (View) this.mTransientStateViews.SJowARcXwM(HISPj7KHQ7);
            this.mTransientStateViews.R7N8DF4OVS(HISPj7KHQ7);
            return view;
        }

        public void markChildrenDirty() {
            int i = this.mViewTypeCount;
            if (i == 1) {
                ArrayList<View> arrayList = this.mCurrentScrap;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.get(i2).forceLayout();
                }
            } else {
                for (int i3 = 0; i3 < i; i3++) {
                    Iterator<View> it2 = this.mScrapViews[i3].iterator();
                    while (it2.hasNext()) {
                        it2.next().forceLayout();
                    }
                }
            }
            C0789OooOOoo oooOOoo = this.mTransientStateViews;
            if (oooOOoo != null) {
                int cWbN6pumKk = oooOOoo.cWbN6pumKk();
                for (int i4 = 0; i4 < cWbN6pumKk; i4++) {
                    ((View) this.mTransientStateViews.SJowARcXwM(i4)).forceLayout();
                }
            }
        }

        public void reclaimScrapViews(List<View> list) {
            int i = this.mViewTypeCount;
            if (i == 1) {
                list.addAll(this.mCurrentScrap);
                return;
            }
            ArrayList<View>[] arrayListArr = this.mScrapViews;
            for (int i2 = 0; i2 < i; i2++) {
                list.addAll(arrayListArr[i2]);
            }
        }

        public View retrieveFromScrap(ArrayList<View> arrayList, int i) {
            int size = arrayList.size();
            if (size <= 0) {
                return null;
            }
            for (int i2 = 0; i2 < size; i2++) {
                View view = arrayList.get(i2);
                if (((LayoutParams) view.getLayoutParams()).scrappedFromPosition == i) {
                    arrayList.remove(i2);
                    return view;
                }
            }
            return arrayList.remove(size - 1);
        }

        public void scrapActiveViews() {
            View[] viewArr = this.mActiveViews;
            boolean z = this.mViewTypeCount > 1;
            ArrayList<View> arrayList = this.mCurrentScrap;
            for (int length = viewArr.length - 1; length >= 0; length--) {
                View view = viewArr[length];
                if (view != null) {
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    int i = layoutParams.viewType;
                    viewArr[length] = null;
                    int i2 = C1550OoooOo0.HISPj7KHQ7;
                    boolean hasTransientState = view.hasTransientState();
                    if (shouldRecycleViewType(i) && !hasTransientState) {
                        if (z) {
                            arrayList = this.mScrapViews[i];
                        }
                        layoutParams.scrappedFromPosition = this.mFirstActivePosition + length;
                        arrayList.add(view);
                        view.setAccessibilityDelegate((View.AccessibilityDelegate) null);
                        RecyclerListener recyclerListener = this.mRecyclerListener;
                        if (recyclerListener != null) {
                            recyclerListener.onMovedToScrapHeap(view);
                        }
                    } else if (hasTransientState) {
                        TwoWayView.this.removeDetachedView(view, false);
                        if (this.mTransientStateViews == null) {
                            this.mTransientStateViews = new C0789OooOOoo();
                        }
                        this.mTransientStateViews.BsUTWEAMAI(this.mFirstActivePosition + length, view);
                    }
                }
            }
            pruneScrapViews();
        }

        public void setViewTypeCount(int i) {
            if (i >= 1) {
                ArrayList<View>[] arrayListArr = new ArrayList[i];
                for (int i2 = 0; i2 < i; i2++) {
                    arrayListArr[i2] = new ArrayList<>();
                }
                this.mViewTypeCount = i;
                this.mCurrentScrap = arrayListArr[0];
                this.mScrapViews = arrayListArr;
                return;
            }
            throw new IllegalArgumentException("Can't have a viewTypeCount < 1");
        }

        public boolean shouldRecycleViewType(int i) {
            return i >= 0;
        }
    }

    public interface RecyclerListener {
        void onMovedToScrapHeap(View view);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(0, parcel);
            }

            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        C0795SJowARcXwM checkIdState;
        SparseBooleanArray checkState;
        int checkedItemCount;
        long firstId;
        int position;
        long selectedId;
        int size;
        int viewStart;

        public /* synthetic */ SavedState(int i, Parcel parcel) {
            this(parcel);
        }

        public String toString() {
            return "TwoWayView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " selectedId=" + this.selectedId + " firstId=" + this.firstId + " viewStart=" + this.viewStart + " size=" + this.size + " position=" + this.position + " checkState=" + this.checkState + "}";
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.selectedId);
            parcel.writeLong(this.firstId);
            parcel.writeInt(this.viewStart);
            parcel.writeInt(this.position);
            parcel.writeInt(this.size);
            parcel.writeInt(this.checkedItemCount);
            parcel.writeSparseBooleanArray(this.checkState);
            C0795SJowARcXwM sJowARcXwM = this.checkIdState;
            int OyIbF7L6XB = sJowARcXwM != null ? sJowARcXwM.OyIbF7L6XB() : 0;
            parcel.writeInt(OyIbF7L6XB);
            for (int i2 = 0; i2 < OyIbF7L6XB; i2++) {
                parcel.writeLong(this.checkIdState.R7N8DF4OVS(i2));
                parcel.writeInt(((Integer) this.checkIdState.OooO00o(i2)).intValue());
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.selectedId = parcel.readLong();
            this.firstId = parcel.readLong();
            this.viewStart = parcel.readInt();
            this.position = parcel.readInt();
            this.size = parcel.readInt();
            this.checkedItemCount = parcel.readInt();
            this.checkState = parcel.readSparseBooleanArray();
            int readInt = parcel.readInt();
            if (readInt > 0) {
                this.checkIdState = new C0795SJowARcXwM();
                for (int i = 0; i < readInt; i++) {
                    this.checkIdState.cWbN6pumKk(parcel.readLong(), Integer.valueOf(parcel.readInt()));
                }
            }
        }
    }

    public class SelectionNotifier implements Runnable {
        public /* synthetic */ SelectionNotifier(TwoWayView twoWayView, int i) {
            this();
        }

        public void run() {
            if (!TwoWayView.this.mDataChanged) {
                TwoWayView.this.fireOnSelected();
                TwoWayView.this.performAccessibilityActionsOnSelected();
            } else if (TwoWayView.this.mAdapter != null) {
                TwoWayView.this.post(this);
            }
        }

        private SelectionNotifier() {
        }
    }

    public class WindowRunnnable {
        private int mOriginalAttachCount;

        public /* synthetic */ WindowRunnnable(TwoWayView twoWayView, int i) {
            this();
        }

        public void rememberWindowAttachCount() {
            this.mOriginalAttachCount = TwoWayView.this.getWindowAttachCount();
        }

        public boolean sameWindow() {
            return TwoWayView.this.hasWindowFocus() && TwoWayView.this.getWindowAttachCount() == this.mOriginalAttachCount;
        }

        private WindowRunnnable() {
        }
    }

    public TwoWayView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void adjustViewsStartOrEnd() {
        if (getChildCount() != 0) {
            int i = 0;
            int childStartEdge = getChildStartEdge(getChildAt(0)) - getStartEdge();
            int i2 = this.mItemMargin;
            if (i2 >= 0 || this.mFirstPosition != 0) {
                childStartEdge -= i2;
            }
            if (childStartEdge >= 0) {
                i = childStartEdge;
            }
            if (i != 0) {
                offsetChildren(-i);
            }
        }
    }

    private int amountToScroll(int i, int i2) {
        forceValidFocusDirection(i);
        int childCount = getChildCount();
        if (i == 130 || i == 66) {
            int endEdge = getEndEdge();
            int i3 = childCount - 1;
            int i4 = i2 != -1 ? i2 - this.mFirstPosition : i3;
            int i5 = this.mFirstPosition + i4;
            View childAt = getChildAt(i4);
            int arrowScrollPreviewLength = i5 < this.mItemCount + -1 ? endEdge - getArrowScrollPreviewLength() : endEdge;
            int childStartEdge = getChildStartEdge(childAt);
            int childEndEdge = getChildEndEdge(childAt);
            if (childEndEdge <= arrowScrollPreviewLength) {
                return 0;
            }
            if (i2 != -1 && arrowScrollPreviewLength - childStartEdge >= getMaxScrollAmount()) {
                return 0;
            }
            int i6 = childEndEdge - arrowScrollPreviewLength;
            if (this.mFirstPosition + childCount == this.mItemCount) {
                i6 = Math.min(i6, getChildEndEdge(getChildAt(i3)) - endEdge);
            }
            return Math.min(i6, getMaxScrollAmount());
        }
        int startEdge = getStartEdge();
        int i7 = i2 != -1 ? i2 - this.mFirstPosition : 0;
        int i8 = this.mFirstPosition + i7;
        View childAt2 = getChildAt(i7);
        int arrowScrollPreviewLength2 = i8 > 0 ? getArrowScrollPreviewLength() + startEdge : startEdge;
        int childStartEdge2 = getChildStartEdge(childAt2);
        int childEndEdge2 = getChildEndEdge(childAt2);
        if (childStartEdge2 >= arrowScrollPreviewLength2) {
            return 0;
        }
        if (i2 != -1 && childEndEdge2 - arrowScrollPreviewLength2 >= getMaxScrollAmount()) {
            return 0;
        }
        int i9 = arrowScrollPreviewLength2 - childStartEdge2;
        if (this.mFirstPosition == 0) {
            i9 = Math.min(i9, startEdge - getChildStartEdge(getChildAt(0)));
        }
        return Math.min(i9, getMaxScrollAmount());
    }

    private int amountToScrollToNewFocus(int i, View view, int i2) {
        forceValidFocusDirection(i);
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        if (i == 33 || i == 17) {
            int startEdge = getStartEdge();
            int i3 = this.mIsVertical ? this.mTempRect.top : this.mTempRect.left;
            if (i3 >= startEdge) {
                return 0;
            }
            int i4 = startEdge - i3;
            return i2 > 0 ? i4 + getArrowScrollPreviewLength() : i4;
        }
        int endEdge = getEndEdge();
        int i5 = this.mIsVertical ? this.mTempRect.bottom : this.mTempRect.right;
        if (i5 <= endEdge) {
            return 0;
        }
        int i6 = i5 - endEdge;
        return i2 < this.mItemCount + -1 ? i6 + getArrowScrollPreviewLength() : i6;
    }

    /* JADX INFO: finally extract failed */
    private boolean arrowScroll(int i) {
        forceValidFocusDirection(i);
        try {
            this.mInLayout = true;
            boolean arrowScrollImpl = arrowScrollImpl(i);
            if (arrowScrollImpl) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            this.mInLayout = false;
            return arrowScrollImpl;
        } catch (Throwable th) {
            this.mInLayout = false;
            throw th;
        }
    }

    private ArrowScrollFocusResult arrowScrollFocused(int i) {
        View view;
        int i2;
        forceValidFocusDirection(i);
        View selectedView = getSelectedView();
        boolean z = false;
        if (selectedView == null || !selectedView.hasFocus()) {
            if (i == 130 || i == 66) {
                int startEdge = getStartEdge() + (this.mFirstPosition > 0 ? getArrowScrollPreviewLength() : 0);
                i2 = Math.max(selectedView != null ? getChildStartEdge(selectedView) : startEdge, startEdge);
            } else {
                int endEdge = getEndEdge() - ((getChildCount() + this.mFirstPosition) - 1 < this.mItemCount ? getArrowScrollPreviewLength() : 0);
                i2 = Math.min(selectedView != null ? getChildEndEdge(selectedView) : endEdge, endEdge);
            }
            boolean z2 = this.mIsVertical;
            int i3 = z2 ? 0 : i2;
            if (!z2) {
                i2 = 0;
            }
            this.mTempRect.set(i3, i2, i3, i2);
            view = FocusFinder.getInstance().findNextFocusFromRect(this, this.mTempRect, i);
        } else {
            view = FocusFinder.getInstance().findNextFocus(this, selectedView.findFocus(), i);
        }
        if (view != null) {
            int positionOfNewFocus = positionOfNewFocus(view);
            int i4 = this.mSelectedPosition;
            if (!(i4 == -1 || positionOfNewFocus == i4)) {
                int lookForSelectablePositionOnScreen = lookForSelectablePositionOnScreen(i);
                boolean z3 = i == 130 || i == 66;
                if (i == 33 || i == 17) {
                    z = true;
                }
                if (lookForSelectablePositionOnScreen != -1 && ((z3 && lookForSelectablePositionOnScreen < positionOfNewFocus) || (z && lookForSelectablePositionOnScreen > positionOfNewFocus))) {
                    return null;
                }
            }
            int amountToScrollToNewFocus = amountToScrollToNewFocus(i, view, positionOfNewFocus);
            int maxScrollAmount = getMaxScrollAmount();
            if (amountToScrollToNewFocus < maxScrollAmount) {
                view.requestFocus(i);
                this.mArrowScrollFocusResult.populate(positionOfNewFocus, amountToScrollToNewFocus);
                return this.mArrowScrollFocusResult;
            } else if (distanceToView(view) < maxScrollAmount) {
                view.requestFocus(i);
                this.mArrowScrollFocusResult.populate(positionOfNewFocus, maxScrollAmount);
                return this.mArrowScrollFocusResult;
            }
        }
        return null;
    }

    private boolean arrowScrollImpl(int i) {
        View focusedChild;
        forceValidFocusDirection(i);
        if (getChildCount() <= 0) {
            return false;
        }
        View selectedView = getSelectedView();
        int i2 = this.mSelectedPosition;
        int lookForSelectablePositionOnScreen = lookForSelectablePositionOnScreen(i);
        int amountToScroll = amountToScroll(i, lookForSelectablePositionOnScreen);
        View view = null;
        ArrowScrollFocusResult arrowScrollFocused = this.mItemsCanFocus ? arrowScrollFocused(i) : null;
        if (arrowScrollFocused != null) {
            lookForSelectablePositionOnScreen = arrowScrollFocused.getSelectedPosition();
            amountToScroll = arrowScrollFocused.getAmountToScroll();
        }
        boolean z = arrowScrollFocused != null;
        if (lookForSelectablePositionOnScreen != -1) {
            handleNewSelectionChange(selectedView, i, lookForSelectablePositionOnScreen, arrowScrollFocused != null);
            setSelectedPositionInt(lookForSelectablePositionOnScreen);
            setNextSelectedPositionInt(lookForSelectablePositionOnScreen);
            selectedView = getSelectedView();
            if (this.mItemsCanFocus && arrowScrollFocused == null && (focusedChild = getFocusedChild()) != null) {
                focusedChild.clearFocus();
            }
            checkSelectionChanged();
            i2 = lookForSelectablePositionOnScreen;
            z = true;
        }
        if (amountToScroll > 0) {
            if (!(i == 33 || i == 17)) {
                amountToScroll = -amountToScroll;
            }
            scrollListItemsBy(amountToScroll);
            z = true;
        }
        if (this.mItemsCanFocus && arrowScrollFocused == null && selectedView != null && selectedView.hasFocus()) {
            View findFocus = selectedView.findFocus();
            if (!isViewAncestorOf(findFocus, this) || distanceToView(findFocus) > 0) {
                findFocus.clearFocus();
            }
        }
        if (lookForSelectablePositionOnScreen != -1 || selectedView == null || isViewAncestorOf(selectedView, this)) {
            view = selectedView;
        } else {
            hideSelector();
            this.mResurrectToPosition = -1;
        }
        if (!z) {
            return false;
        }
        if (view != null) {
            positionSelector(i2, view);
            this.mSelectedStart = getChildStartEdge(view);
        }
        if (!awakenScrollbarsInternal()) {
            invalidate();
        }
        invokeOnItemScrollListener();
        return true;
    }

    private boolean awakenScrollbarsInternal() {
        return super.awakenScrollBars();
    }

    private void cancelCheckForLongPress() {
        CheckForLongPress checkForLongPress = this.mPendingCheckForLongPress;
        if (checkForLongPress != null) {
            removeCallbacks(checkForLongPress);
        }
    }

    private void cancelCheckForTap() {
        CheckForTap checkForTap = this.mPendingCheckForTap;
        if (checkForTap != null) {
            removeCallbacks(checkForTap);
        }
    }

    private void checkSelectionChanged() {
        if (this.mSelectedPosition != this.mOldSelectedPosition || this.mSelectedRowId != this.mOldSelectedRowId) {
            selectionChanged();
            this.mOldSelectedPosition = this.mSelectedPosition;
            this.mOldSelectedRowId = this.mSelectedRowId;
        }
    }

    private SparseBooleanArray cloneCheckStates() {
        SparseBooleanArray sparseBooleanArray = this.mCheckStates;
        if (sparseBooleanArray == null) {
            return null;
        }
        return sparseBooleanArray.clone();
    }

    private boolean contentFits() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return true;
        }
        if (childCount != this.mItemCount) {
            return false;
        }
        return getChildStartEdge(getChildAt(0)) >= getStartEdge() && getChildEndEdge(getChildAt(childCount - 1)) <= getEndEdge();
    }

    private void correctTooHigh(int i) {
        if ((this.mFirstPosition + i) - 1 == this.mItemCount - 1 && i != 0) {
            int childEndEdge = getChildEndEdge(getChildAt(i - 1));
            int startEdge = getStartEdge();
            int endEdge = getEndEdge() - childEndEdge;
            View childAt = getChildAt(0);
            int childStartEdge = getChildStartEdge(childAt);
            if (endEdge > 0) {
                int i2 = this.mFirstPosition;
                if (i2 > 0 || childStartEdge < startEdge) {
                    if (i2 == 0) {
                        endEdge = Math.min(endEdge, startEdge - childStartEdge);
                    }
                    offsetChildren(endEdge);
                    int i3 = this.mFirstPosition;
                    if (i3 > 0) {
                        fillBefore(i3 - 1, getChildStartEdge(childAt) - this.mItemMargin);
                        adjustViewsStartOrEnd();
                    }
                }
            }
        }
    }

    private void correctTooLow(int i) {
        if (this.mFirstPosition == 0 && i != 0) {
            int childStartEdge = getChildStartEdge(getChildAt(0));
            int startEdge = getStartEdge();
            int endEdge = getEndEdge();
            int i2 = childStartEdge - startEdge;
            View childAt = getChildAt(i - 1);
            int childEndEdge = getChildEndEdge(childAt);
            int i3 = this.mFirstPosition + i;
            int i4 = i3 - 1;
            if (i2 > 0) {
                int i5 = this.mItemCount;
                if (i4 < i5 - 1 || childEndEdge > endEdge) {
                    if (i4 == i5 - 1) {
                        i2 = Math.min(i2, childEndEdge - endEdge);
                    }
                    offsetChildren(-i2);
                    if (i4 < this.mItemCount - 1) {
                        fillAfter(i3, getChildEndEdge(childAt) + this.mItemMargin);
                        adjustViewsStartOrEnd();
                    }
                } else if (i4 == i5 - 1) {
                    adjustViewsStartOrEnd();
                }
            }
        }
    }

    private ContextMenu.ContextMenuInfo createContextMenuInfo(View view, int i, long j) {
        return new AdapterView.AdapterContextMenuInfo(view, i, j);
    }

    private int distanceToView(View view) {
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        int startEdge = getStartEdge();
        int endEdge = getEndEdge();
        boolean z = this.mIsVertical;
        Rect rect = this.mTempRect;
        int i = z ? rect.top : rect.left;
        int i2 = z ? this.mTempRect.bottom : this.mTempRect.right;
        if (i2 < startEdge) {
            return startEdge - i2;
        }
        if (i <= endEdge) {
            return 0;
        }
        return i - endEdge;
    }

    private boolean drawEndEdge(Canvas canvas) {
        if (this.mEndEdge.DxDJysLV5r()) {
            return false;
        }
        int save = canvas.save();
        int width = getWidth();
        int height = getHeight();
        if (this.mIsVertical) {
            canvas.translate((float) (-width), (float) height);
            canvas.rotate(180.0f, (float) width, 0.0f);
        } else {
            canvas.translate((float) width, 0.0f);
            canvas.rotate(90.0f);
        }
        boolean HISPj7KHQ7 = this.mEndEdge.HISPj7KHQ7(canvas);
        canvas.restoreToCount(save);
        return HISPj7KHQ7;
    }

    private void drawSelector(Canvas canvas) {
        if (!this.mSelectorRect.isEmpty()) {
            Drawable drawable = this.mSelector;
            drawable.setBounds(this.mSelectorRect);
            drawable.draw(canvas);
        }
    }

    private boolean drawStartEdge(Canvas canvas) {
        if (this.mStartEdge.DxDJysLV5r()) {
            return false;
        }
        if (this.mIsVertical) {
            return this.mStartEdge.HISPj7KHQ7(canvas);
        }
        int save = canvas.save();
        canvas.translate(0.0f, (float) getHeight());
        canvas.rotate(270.0f);
        boolean HISPj7KHQ7 = this.mStartEdge.HISPj7KHQ7(canvas);
        canvas.restoreToCount(save);
        return HISPj7KHQ7;
    }

    private View fillAfter(int i, int i2) {
        int endEdge = getEndEdge();
        View view = null;
        while (i2 < endEdge && i < this.mItemCount) {
            boolean z = i == this.mSelectedPosition;
            View makeAndAddView = makeAndAddView(i, i2, true, z);
            int childEndEdge = getChildEndEdge(makeAndAddView) + this.mItemMargin;
            if (z) {
                view = makeAndAddView;
            }
            i++;
            i2 = childEndEdge;
        }
        return view;
    }

    private View fillBefore(int i, int i2) {
        int startEdge = getStartEdge();
        View view = null;
        while (true) {
            boolean z = true;
            if (i2 <= startEdge || i < 0) {
                this.mFirstPosition = i + 1;
            } else {
                if (i != this.mSelectedPosition) {
                    z = false;
                }
                View makeAndAddView = makeAndAddView(i, i2, false, z);
                int childStartEdge = getChildStartEdge(makeAndAddView) - this.mItemMargin;
                if (z) {
                    view = makeAndAddView;
                }
                i--;
                i2 = childStartEdge;
            }
        }
        this.mFirstPosition = i + 1;
        return view;
    }

    private void fillBeforeAndAfter(View view, int i) {
        fillBefore(i - 1, getChildStartEdge(view) + this.mItemMargin);
        adjustViewsStartOrEnd();
        fillAfter(i + 1, getChildEndEdge(view) + this.mItemMargin);
    }

    private View fillFromMiddle(int i, int i2) {
        int i3 = i2 - i;
        int reconcileSelectedPosition = reconcileSelectedPosition();
        View makeAndAddView = makeAndAddView(reconcileSelectedPosition, i, true, true);
        this.mFirstPosition = reconcileSelectedPosition;
        if (this.mIsVertical) {
            int measuredHeight = makeAndAddView.getMeasuredHeight();
            if (measuredHeight <= i3) {
                makeAndAddView.offsetTopAndBottom((i3 - measuredHeight) / 2);
            }
        } else {
            int measuredWidth = makeAndAddView.getMeasuredWidth();
            if (measuredWidth <= i3) {
                makeAndAddView.offsetLeftAndRight((i3 - measuredWidth) / 2);
            }
        }
        fillBeforeAndAfter(makeAndAddView, reconcileSelectedPosition);
        correctTooHigh(getChildCount());
        return makeAndAddView;
    }

    private View fillFromOffset(int i) {
        int min = Math.min(this.mFirstPosition, this.mSelectedPosition);
        this.mFirstPosition = min;
        int min2 = Math.min(min, this.mItemCount - 1);
        this.mFirstPosition = min2;
        if (min2 < 0) {
            this.mFirstPosition = 0;
        }
        return fillAfter(this.mFirstPosition, i);
    }

    private View fillFromSelection(int i, int i2, int i3) {
        int fadingEdgeLength = getFadingEdgeLength();
        int i4 = this.mSelectedPosition;
        int minSelectionPixel = getMinSelectionPixel(i2, fadingEdgeLength, i4);
        int maxSelectionPixel = getMaxSelectionPixel(i3, fadingEdgeLength, i4);
        View makeAndAddView = makeAndAddView(i4, i, true, true);
        int childStartEdge = getChildStartEdge(makeAndAddView);
        int childEndEdge = getChildEndEdge(makeAndAddView);
        if (childEndEdge > maxSelectionPixel) {
            makeAndAddView.offsetTopAndBottom(-Math.min(childStartEdge - minSelectionPixel, childEndEdge - maxSelectionPixel));
        } else if (childStartEdge < minSelectionPixel) {
            makeAndAddView.offsetTopAndBottom(Math.min(minSelectionPixel - childStartEdge, maxSelectionPixel - childEndEdge));
        }
        fillBeforeAndAfter(makeAndAddView, i4);
        correctTooHigh(getChildCount());
        return makeAndAddView;
    }

    private View fillSpecific(int i, int i2) {
        boolean z = i == this.mSelectedPosition;
        View makeAndAddView = makeAndAddView(i, i2, true, z);
        this.mFirstPosition = i;
        View fillBefore = fillBefore(i - 1, getChildStartEdge(makeAndAddView) - this.mItemMargin);
        adjustViewsStartOrEnd();
        View fillAfter = fillAfter(i + 1, getChildEndEdge(makeAndAddView) + this.mItemMargin);
        int childCount = getChildCount();
        if (childCount > 0) {
            correctTooHigh(childCount);
        }
        return z ? makeAndAddView : fillBefore != null ? fillBefore : fillAfter;
    }

    private int findClosestMotionRowOrColumn(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return -1;
        }
        int findMotionRowOrColumn = findMotionRowOrColumn(i);
        return findMotionRowOrColumn != -1 ? findMotionRowOrColumn : (this.mFirstPosition + childCount) - 1;
    }

    private int findMotionRowOrColumn(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return -1;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (i <= getChildEndEdge(getChildAt(i2))) {
                return this.mFirstPosition + i2;
            }
        }
        return -1;
    }

    private int findSyncPosition() {
        int i = this.mItemCount;
        if (i == 0) {
            return -1;
        }
        long j = this.mSyncRowId;
        if (j == Long.MIN_VALUE) {
            return -1;
        }
        int min = Math.min(i - 1, Math.max(0, this.mSyncPosition));
        long uptimeMillis = SystemClock.uptimeMillis() + 100;
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter == null) {
            return -1;
        }
        int i2 = min;
        int i3 = i2;
        boolean z = false;
        while (SystemClock.uptimeMillis() <= uptimeMillis) {
            if (listAdapter.getItemId(min) != j) {
                boolean z2 = i2 == i + -1;
                boolean z3 = i3 == 0;
                if (z2 && z3) {
                    break;
                } else if (z3 || (z && !z2)) {
                    i2++;
                    z = false;
                    min = i2;
                } else if (z2 || (!z && !z3)) {
                    i3--;
                    min = i3;
                    z = true;
                }
            } else {
                return min;
            }
        }
        return -1;
    }

    private void finishEdgeGlows() {
        C1583BsUTWEAMAI bsUTWEAMAI = this.mStartEdge;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Wja3o2vx62();
        }
        C1583BsUTWEAMAI bsUTWEAMAI2 = this.mEndEdge;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.Wja3o2vx62();
        }
    }

    private void finishSmoothScrolling() {
        this.mTouchMode = -1;
        reportScrollStateChange(0);
        this.mScroller.abortAnimation();
        PositionScroller positionScroller = this.mPositionScroller;
        if (positionScroller != null) {
            positionScroller.stop();
        }
    }

    private void forceValidFocusDirection(int i) {
        boolean z = this.mIsVertical;
        if (z && i != 33 && i != 130) {
            throw new IllegalArgumentException("Focus direction must be one of {View.FOCUS_UP, View.FOCUS_DOWN} for vertical orientation");
        } else if (!z && i != 17 && i != 66) {
            throw new IllegalArgumentException("Focus direction must be one of {View.FOCUS_LEFT, View.FOCUS_RIGHT} for vertical orientation");
        }
    }

    private void forceValidInnerFocusDirection(int i) {
        boolean z = this.mIsVertical;
        if (z && i != 17 && i != 66) {
            throw new IllegalArgumentException("Direction must be one of {View.FOCUS_LEFT, View.FOCUS_RIGHT} for vertical orientation");
        } else if (!z && i != 33 && i != 130) {
            throw new IllegalArgumentException("direction must be one of {View.FOCUS_UP, View.FOCUS_DOWN} for horizontal orientation");
        }
    }

    private int getArrowScrollPreviewLength() {
        return Math.max(10, getFadingEdgeLength()) + this.mItemMargin;
    }

    private int getChildHeightMeasureSpec(LayoutParams layoutParams) {
        boolean z = this.mIsVertical;
        return (!z || layoutParams.height != -2) ? !z ? View.MeasureSpec.makeMeasureSpec((getHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824) : View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    private int getChildMeasuredSize(View view) {
        return this.mIsVertical ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int getChildWidthMeasureSpec(LayoutParams layoutParams) {
        boolean z = this.mIsVertical;
        return (z || layoutParams.width != -2) ? z ? View.MeasureSpec.makeMeasureSpec((getWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824) : View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    private final float getCurrVelocity() {
        return this.mScroller.getCurrVelocity();
    }

    private static int getDistance(Rect rect, Rect rect2, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int height;
        if (i == 1 || i == 2) {
            i5 = (rect.width() / 2) + rect.right;
            i3 = (rect.height() / 2) + rect.top;
            i4 = (rect2.width() / 2) + rect2.left;
            i6 = rect2.top;
            height = rect2.height() / 2;
        } else if (i != 17) {
            if (i == 33) {
                i5 = (rect.width() / 2) + rect.left;
                i3 = rect.top;
                i4 = (rect2.width() / 2) + rect2.left;
                i2 = rect2.bottom;
            } else if (i == 66) {
                i5 = rect.right;
                i3 = (rect.height() / 2) + rect.top;
                i4 = rect2.left;
                i6 = rect2.top;
                height = rect2.height() / 2;
            } else if (i == 130) {
                i5 = (rect.width() / 2) + rect.left;
                i3 = rect.bottom;
                i4 = (rect2.width() / 2) + rect2.left;
                i2 = rect2.top;
            } else {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT, FOCUS_FORWARD, FOCUS_BACKWARD}.");
            }
            int i7 = i4 - i5;
            int i8 = i2 - i3;
            return (i7 * i7) + (i8 * i8);
        } else {
            i5 = rect.left;
            i3 = (rect.height() / 2) + rect.top;
            i4 = rect2.right;
            i6 = rect2.top;
            height = rect2.height() / 2;
        }
        i2 = height + i6;
        int i72 = i4 - i5;
        int i82 = i2 - i3;
        return (i72 * i72) + (i82 * i82);
    }

    private int getFadingEdgeLength() {
        return this.mIsVertical ? getVerticalFadingEdgeLength() : getHorizontalFadingEdgeLength();
    }

    private int getMaxSelectionPixel(int i, int i2, int i3) {
        return i3 == this.mItemCount + -1 ? i : i - i2;
    }

    private int getMinSelectionPixel(int i, int i2, int i3) {
        return i3 <= 0 ? i : i + i2;
    }

    private int getScaledOverscrollDistance(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledOverscrollDistance();
    }

    private void handleDataChanged() {
        ListAdapter listAdapter;
        if (!(this.mChoiceMode == ChoiceMode.NONE || (listAdapter = this.mAdapter) == null || !listAdapter.hasStableIds())) {
            confirmCheckedPositionsById();
        }
        this.mRecycler.clearTransientStateViews();
        int i = this.mItemCount;
        if (i > 0) {
            if (this.mNeedSync) {
                this.mNeedSync = false;
                this.mPendingSync = null;
                int i2 = this.mSyncMode;
                if (i2 != 0) {
                    if (i2 == 1) {
                        this.mLayoutMode = 5;
                        this.mSyncPosition = Math.min(Math.max(0, this.mSyncPosition), i - 1);
                        return;
                    }
                    return;
                } else if (isInTouchMode()) {
                    this.mLayoutMode = 5;
                    this.mSyncPosition = Math.min(Math.max(0, this.mSyncPosition), i - 1);
                    return;
                } else {
                    int findSyncPosition = findSyncPosition();
                    if (findSyncPosition >= 0 && lookForSelectablePosition(findSyncPosition, true) == findSyncPosition) {
                        this.mSyncPosition = findSyncPosition;
                        if (this.mSyncSize == ((long) getSize())) {
                            this.mLayoutMode = 5;
                        } else {
                            this.mLayoutMode = 2;
                        }
                        setNextSelectedPositionInt(findSyncPosition);
                        return;
                    }
                    return;
                }
            } else if (!isInTouchMode()) {
                int selectedItemPosition = getSelectedItemPosition();
                if (selectedItemPosition >= i) {
                    selectedItemPosition = i - 1;
                }
                if (selectedItemPosition < 0) {
                    selectedItemPosition = 0;
                }
                int lookForSelectablePosition = lookForSelectablePosition(selectedItemPosition, true);
                if (lookForSelectablePosition >= 0) {
                    setNextSelectedPositionInt(lookForSelectablePosition);
                    return;
                }
                int lookForSelectablePosition2 = lookForSelectablePosition(selectedItemPosition, false);
                if (lookForSelectablePosition2 >= 0) {
                    setNextSelectedPositionInt(lookForSelectablePosition2);
                    return;
                }
            } else if (this.mResurrectToPosition >= 0) {
                return;
            }
        }
        this.mLayoutMode = 1;
        this.mSelectedPosition = -1;
        this.mSelectedRowId = Long.MIN_VALUE;
        this.mNextSelectedPosition = -1;
        this.mNextSelectedRowId = Long.MIN_VALUE;
        this.mNeedSync = false;
        this.mPendingSync = null;
        this.mSelectorPosition = -1;
        checkSelectionChanged();
    }

    private void handleDragChange(int i) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        int i2 = this.mMotionPosition;
        int childCount = i2 >= 0 ? i2 - this.mFirstPosition : getChildCount() / 2;
        View childAt = getChildAt(childCount);
        int childStartEdge = childAt != null ? getChildStartEdge(childAt) : 0;
        boolean scrollListItemsBy = scrollListItemsBy(i);
        View childAt2 = getChildAt(childCount);
        if (childAt2 != null) {
            int childStartEdge2 = getChildStartEdge(childAt2);
            if (scrollListItemsBy) {
                updateOverScrollState(i, (-i) - (childStartEdge2 - childStartEdge));
            }
        }
    }

    private boolean handleFocusWithinItem(int i) {
        View selectedView;
        forceValidInnerFocusDirection(i);
        int childCount = getChildCount();
        if (this.mItemsCanFocus && childCount > 0 && this.mSelectedPosition != -1 && (selectedView = getSelectedView()) != null && selectedView.hasFocus() && (selectedView instanceof ViewGroup)) {
            View findFocus = selectedView.findFocus();
            View findNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) selectedView, findFocus, i);
            if (findNextFocus != null) {
                findFocus.getFocusedRect(this.mTempRect);
                offsetDescendantRectToMyCoords(findFocus, this.mTempRect);
                offsetRectIntoDescendantCoords(findNextFocus, this.mTempRect);
                if (findNextFocus.requestFocus(i, this.mTempRect)) {
                    return true;
                }
            }
            View findNextFocus2 = FocusFinder.getInstance().findNextFocus((ViewGroup) getRootView(), findFocus, i);
            if (findNextFocus2 != null) {
                return isViewAncestorOf(findNextFocus2, this);
            }
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x012a, code lost:
        if (fullScroll(r5) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ab, code lost:
        if (fullScroll(r7) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00c8, code lost:
        if (fullScroll(r5) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00e1, code lost:
        if (pageScroll(r7) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00fa, code lost:
        if (fullScroll(r7) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0112, code lost:
        if (pageScroll(r5) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0179 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x017a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean handleKeyEvent(int r10, int r11, android.view.KeyEvent r12) {
        /*
            r9 = this;
            android.widget.ListAdapter r0 = r9.mAdapter
            r1 = 0
            if (r0 == 0) goto L_0x01c7
            boolean r0 = r9.mIsAttached
            if (r0 != 0) goto L_0x000b
            goto L_0x01c7
        L_0x000b:
            boolean r0 = r9.mDataChanged
            if (r0 == 0) goto L_0x0012
            r9.layoutChildren()
        L_0x0012:
            int r0 = r12.getAction()
            r2 = 2
            r3 = 1
            if (r0 == r3) goto L_0x00ad
            r4 = 62
            r5 = 17
            r6 = 33
            r7 = 130(0x82, float:1.82E-43)
            r8 = 66
            if (r10 == r4) goto L_0x014a
            if (r10 == r8) goto L_0x012d
            r4 = 92
            if (r10 == r4) goto L_0x00fd
            r4 = 93
            if (r10 == r4) goto L_0x00cb
            r4 = 122(0x7a, float:1.71E-43)
            if (r10 == r4) goto L_0x00b3
            r4 = 123(0x7b, float:1.72E-43)
            if (r10 == r4) goto L_0x0095
            switch(r10) {
                case 19: goto L_0x007f;
                case 20: goto L_0x0069;
                case 21: goto L_0x0053;
                case 22: goto L_0x003d;
                case 23: goto L_0x012d;
                default: goto L_0x003b;
            }
        L_0x003b:
            goto L_0x00ad
        L_0x003d:
            boolean r4 = r9.mIsVertical
            if (r4 != 0) goto L_0x0047
            boolean r4 = r9.handleKeyScroll(r12, r11, r8)
            goto L_0x0177
        L_0x0047:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.handleFocusWithinItem(r8)
            goto L_0x0177
        L_0x0053:
            boolean r4 = r9.mIsVertical
            if (r4 != 0) goto L_0x005d
            boolean r4 = r9.handleKeyScroll(r12, r11, r5)
            goto L_0x0177
        L_0x005d:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.handleFocusWithinItem(r5)
            goto L_0x0177
        L_0x0069:
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x0073
            boolean r4 = r9.handleKeyScroll(r12, r11, r7)
            goto L_0x0177
        L_0x0073:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.handleFocusWithinItem(r7)
            goto L_0x0177
        L_0x007f:
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x0089
            boolean r4 = r9.handleKeyScroll(r12, r11, r6)
            goto L_0x0177
        L_0x0089:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.handleFocusWithinItem(r6)
            goto L_0x0177
        L_0x0095:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x00a6
            goto L_0x00a7
        L_0x00a6:
            r7 = r8
        L_0x00a7:
            boolean r4 = r9.fullScroll(r7)
            if (r4 != 0) goto L_0x00b0
        L_0x00ad:
            r4 = r1
            goto L_0x0177
        L_0x00b0:
            r4 = r3
            goto L_0x0177
        L_0x00b3:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x00c4
            r5 = r6
        L_0x00c4:
            boolean r4 = r9.fullScroll(r5)
            if (r4 != 0) goto L_0x00b0
            goto L_0x00ad
        L_0x00cb:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00e4
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x00dc
            goto L_0x00dd
        L_0x00dc:
            r7 = r8
        L_0x00dd:
            boolean r4 = r9.pageScroll(r7)
            if (r4 != 0) goto L_0x00b0
            goto L_0x00ad
        L_0x00e4:
            boolean r4 = r12.hasModifiers(r2)
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x00f5
            goto L_0x00f6
        L_0x00f5:
            r7 = r8
        L_0x00f6:
            boolean r4 = r9.fullScroll(r7)
            if (r4 != 0) goto L_0x00b0
            goto L_0x00ad
        L_0x00fd:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x0115
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x010e
            r5 = r6
        L_0x010e:
            boolean r4 = r9.pageScroll(r5)
            if (r4 != 0) goto L_0x00b0
            goto L_0x00ad
        L_0x0115:
            boolean r4 = r12.hasModifiers(r2)
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x0126
            r5 = r6
        L_0x0126:
            boolean r4 = r9.fullScroll(r5)
            if (r4 != 0) goto L_0x00b0
            goto L_0x00ad
        L_0x012d:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x0177
            int r5 = r12.getRepeatCount()
            if (r5 != 0) goto L_0x0177
            int r5 = r9.getChildCount()
            if (r5 <= 0) goto L_0x0177
            r9.keyPressed()
            goto L_0x00b0
        L_0x014a:
            boolean r4 = r12.hasNoModifiers()
            if (r4 == 0) goto L_0x0161
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x015b
            goto L_0x015c
        L_0x015b:
            r7 = r8
        L_0x015c:
            r9.pageScroll(r7)
            goto L_0x00b0
        L_0x0161:
            boolean r4 = r12.hasModifiers(r3)
            if (r4 == 0) goto L_0x00b0
            boolean r4 = r9.resurrectSelectionIfNeeded()
            if (r4 != 0) goto L_0x00b0
            boolean r4 = r9.mIsVertical
            if (r4 == 0) goto L_0x0172
            r5 = r6
        L_0x0172:
            r9.fullScroll(r5)
            goto L_0x00b0
        L_0x0177:
            if (r4 == 0) goto L_0x017a
            return r3
        L_0x017a:
            if (r0 == 0) goto L_0x01c2
            if (r0 == r3) goto L_0x0186
            if (r0 == r2) goto L_0x0181
            return r1
        L_0x0181:
            boolean r10 = super.onKeyMultiple(r10, r11, r12)
            return r10
        L_0x0186:
            boolean r10 = r9.isEnabled()
            if (r10 != 0) goto L_0x018d
            return r3
        L_0x018d:
            boolean r10 = r9.isClickable()
            if (r10 == 0) goto L_0x01c1
            boolean r10 = r9.isPressed()
            if (r10 == 0) goto L_0x01c1
            int r10 = r9.mSelectedPosition
            if (r10 < 0) goto L_0x01c1
            android.widget.ListAdapter r11 = r9.mAdapter
            if (r11 == 0) goto L_0x01c1
            int r11 = r11.getCount()
            if (r10 < r11) goto L_0x01a8
            goto L_0x01c1
        L_0x01a8:
            int r10 = r9.mSelectedPosition
            int r11 = r9.mFirstPosition
            int r10 = r10 - r11
            android.view.View r10 = r9.getChildAt(r10)
            if (r10 == 0) goto L_0x01bd
            int r11 = r9.mSelectedPosition
            long r4 = r9.mSelectedRowId
            r9.performItemClick(r10, r11, r4)
            r10.setPressed(r1)
        L_0x01bd:
            r9.setPressed(r1)
            return r3
        L_0x01c1:
            return r1
        L_0x01c2:
            boolean r10 = super.onKeyDown(r10, r12)
            return r10
        L_0x01c7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.handleKeyEvent(int, int, android.view.KeyEvent):boolean");
    }

    private boolean handleKeyScroll(KeyEvent keyEvent, int i, int i2) {
        if (keyEvent.hasNoModifiers()) {
            boolean resurrectSelectionIfNeeded = resurrectSelectionIfNeeded();
            if (!resurrectSelectionIfNeeded) {
                while (true) {
                    int i3 = i - 1;
                    if (i <= 0 || !arrowScroll(i2)) {
                        break;
                    }
                    i = i3;
                    resurrectSelectionIfNeeded = true;
                }
            }
            return resurrectSelectionIfNeeded;
        } else if (!keyEvent.hasModifiers(2)) {
            return false;
        } else {
            return resurrectSelectionIfNeeded() || fullScroll(i2);
        }
    }

    private void handleNewSelectionChange(View view, int i, int i2, boolean z) {
        View view2;
        boolean z2;
        forceValidFocusDirection(i);
        if (i2 != -1) {
            int i3 = this.mSelectedPosition;
            int i4 = this.mFirstPosition;
            int i5 = i3 - i4;
            int i6 = i2 - i4;
            boolean z3 = true;
            if (i == 33 || i == 17) {
                z2 = true;
                view2 = view;
                view = getChildAt(i6);
                int i7 = i5;
                i5 = i6;
                i6 = i7;
            } else {
                view2 = getChildAt(i6);
                z2 = false;
            }
            int childCount = getChildCount();
            if (view != null) {
                view.setSelected(!z && z2);
                measureAndAdjustDown(view, i5, childCount);
            }
            if (view2 != null) {
                if (z || z2) {
                    z3 = false;
                }
                view2.setSelected(z3);
                measureAndAdjustDown(view2, i6, childCount);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("newSelectedPosition needs to be valid");
    }

    private void handleOverScrollChange(int i) {
        int i2;
        int i3 = this.mOverScroll;
        int i4 = i3 - i;
        int i5 = -i;
        if ((i4 >= 0 || i3 < 0) && (i4 <= 0 || i3 > 0)) {
            i2 = 0;
        } else {
            i5 = -i3;
            i2 = i + i5;
        }
        if (i5 != 0) {
            updateOverScrollState(i2, i5);
        }
        if (i2 != 0) {
            if (this.mOverScroll != 0) {
                this.mOverScroll = 0;
                int i6 = C1550OoooOo0.HISPj7KHQ7;
                postInvalidateOnAnimation();
            }
            scrollListItemsBy(i2);
            this.mTouchMode = 3;
            this.mMotionPosition = findClosestMotionRowOrColumn((int) this.mLastTouchPos);
            this.mTouchRemainderPos = 0.0f;
        }
    }

    private void hideSelector() {
        int i = this.mSelectedPosition;
        if (i != -1) {
            if (this.mLayoutMode != 4) {
                this.mResurrectToPosition = i;
            }
            int i2 = this.mNextSelectedPosition;
            if (i2 >= 0 && i2 != i) {
                this.mResurrectToPosition = i2;
            }
            setSelectedPositionInt(-1);
            setNextSelectedPositionInt(-1);
            this.mSelectedStart = 0;
        }
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void invokeOnItemScrollListener() {
        OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScroll(this, this.mFirstPosition, getChildCount(), this.mItemCount);
        }
        onScrollChanged(0, 0, 0, 0);
    }

    private boolean isViewAncestorOf(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && isViewAncestorOf((View) parent, view2);
    }

    private void keyPressed() {
        Drawable drawable;
        if (isEnabled() && isClickable() && (drawable = this.mSelector) != null) {
            if ((isFocused() || touchModeDrawsInPressedState()) && !this.mSelectorRect.isEmpty()) {
                View childAt = getChildAt(this.mSelectedPosition - this.mFirstPosition);
                if (childAt != null) {
                    if (!childAt.hasFocusable()) {
                        childAt.setPressed(true);
                    } else {
                        return;
                    }
                }
                setPressed(true);
                boolean isLongClickable = isLongClickable();
                Drawable current = drawable.getCurrent();
                if (current != null && (current instanceof TransitionDrawable)) {
                    if (isLongClickable) {
                        ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                    } else {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                if (isLongClickable && !this.mDataChanged) {
                    if (this.mPendingCheckForKeyLongPress == null) {
                        this.mPendingCheckForKeyLongPress = new CheckForKeyLongPress(this, 0);
                    }
                    this.mPendingCheckForKeyLongPress.rememberWindowAttachCount();
                    postDelayed(this.mPendingCheckForKeyLongPress, (long) ViewConfiguration.getLongPressTimeout());
                }
            }
        }
    }

    private int lookForSelectablePosition(int i) {
        return lookForSelectablePosition(i, true);
    }

    private int lookForSelectablePositionOnScreen(int i) {
        forceValidFocusDirection(i);
        int i2 = this.mFirstPosition;
        ListAdapter adapter = getAdapter();
        if (i == 130 || i == 66) {
            int i3 = this.mSelectedPosition;
            int i4 = i3 != -1 ? i3 + 1 : i2;
            if (i4 >= adapter.getCount()) {
                return -1;
            }
            if (i4 < i2) {
                i4 = i2;
            }
            int lastVisiblePosition = getLastVisiblePosition();
            while (i4 <= lastVisiblePosition) {
                if (adapter.isEnabled(i4) && getChildAt(i4 - i2).getVisibility() == 0) {
                    return i4;
                }
                i4++;
            }
        } else {
            int childCount = (getChildCount() + i2) - 1;
            int i5 = this.mSelectedPosition;
            if (i5 == -1) {
                i5 = getChildCount() + i2;
            }
            int i6 = i5 - 1;
            if (i6 < 0 || i6 >= adapter.getCount()) {
                return -1;
            }
            if (i6 <= childCount) {
                childCount = i6;
            }
            while (childCount >= i2) {
                if (adapter.isEnabled(childCount) && getChildAt(childCount - i2).getVisibility() == 0) {
                    return childCount;
                }
                childCount--;
            }
        }
        return -1;
    }

    private View makeAndAddView(int i, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        View activeView;
        if (this.mIsVertical) {
            i4 = i2;
            i3 = getPaddingLeft();
        } else {
            i3 = i2;
            i4 = getPaddingTop();
        }
        if (this.mDataChanged || (activeView = this.mRecycler.getActiveView(i)) == null) {
            View obtainView = obtainView(i, this.mIsScrap);
            setupChild(obtainView, i, i4, i3, z, z2, this.mIsScrap[0]);
            return obtainView;
        }
        setupChild(activeView, i, i4, i3, z, z2, true);
        return activeView;
    }

    private void maybeScroll(int i) {
        int i2 = this.mTouchMode;
        if (i2 == 3) {
            handleDragChange(i);
        } else if (i2 == 5) {
            handleOverScrollChange(i);
        }
    }

    private boolean maybeStartScrolling(int i) {
        boolean z = this.mOverScroll != 0;
        if (Math.abs(i) <= this.mTouchSlop && !z) {
            return false;
        }
        if (z) {
            this.mTouchMode = 5;
        } else {
            this.mTouchMode = 3;
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        cancelCheckForLongPress();
        setPressed(false);
        View childAt = getChildAt(this.mMotionPosition - this.mFirstPosition);
        if (childAt != null) {
            childAt.setPressed(false);
        }
        reportScrollStateChange(1);
        return true;
    }

    private void measureAndAdjustDown(View view, int i, int i2) {
        int childSize = getChildSize(view);
        measureChild(view);
        if (getChildMeasuredSize(view) != childSize) {
            relayoutMeasuredChild(view);
            int childMeasuredSize = getChildMeasuredSize(view) - childSize;
            while (true) {
                i++;
                if (i < i2) {
                    getChildAt(i).offsetTopAndBottom(childMeasuredSize);
                } else {
                    return;
                }
            }
        }
    }

    private void measureChild(View view) {
        measureChild(view, (LayoutParams) view.getLayoutParams());
    }

    private int measureHeightOfChildren(int i, int i2, int i3, int i4, int i5) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter == null) {
            return paddingTop + paddingBottom;
        }
        int i6 = paddingTop + paddingBottom;
        int i7 = this.mItemMargin;
        if (i3 == -1) {
            i3 = listAdapter.getCount() - 1;
        }
        RecycleBin recycleBin = this.mRecycler;
        boolean recycleOnMeasure = recycleOnMeasure();
        boolean[] zArr = this.mIsScrap;
        int i8 = 0;
        while (i2 <= i3) {
            View obtainView = obtainView(i2, zArr);
            measureScrapChild(obtainView, i2, i);
            if (i2 > 0) {
                i6 += i7;
            }
            if (recycleOnMeasure) {
                recycleBin.addScrapView(obtainView, -1);
            }
            i6 += obtainView.getMeasuredHeight();
            if (i6 >= i4) {
                return (i5 < 0 || i2 <= i5 || i8 <= 0 || i6 == i4) ? i4 : i8;
            }
            if (i5 >= 0 && i2 >= i5) {
                i8 = i6;
            }
            i2++;
        }
        return i6;
    }

    private void measureScrapChild(View view, int i, int i2) {
        int i3;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
            view.setLayoutParams(layoutParams);
        }
        layoutParams.viewType = this.mAdapter.getItemViewType(i);
        layoutParams.forceAdd = true;
        if (this.mIsVertical) {
            i3 = getChildHeightMeasureSpec(layoutParams);
        } else {
            int i4 = i2;
            i2 = getChildWidthMeasureSpec(layoutParams);
            i3 = i4;
        }
        view.measure(i2, i3);
    }

    private int measureWidthOfChildren(int i, int i2, int i3, int i4, int i5) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter == null) {
            return paddingLeft + paddingRight;
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = this.mItemMargin;
        if (i3 == -1) {
            i3 = listAdapter.getCount() - 1;
        }
        RecycleBin recycleBin = this.mRecycler;
        boolean recycleOnMeasure = recycleOnMeasure();
        boolean[] zArr = this.mIsScrap;
        int i8 = 0;
        while (i2 <= i3) {
            View obtainView = obtainView(i2, zArr);
            measureScrapChild(obtainView, i2, i);
            if (i2 > 0) {
                i6 += i7;
            }
            if (recycleOnMeasure) {
                recycleBin.addScrapView(obtainView, -1);
            }
            i6 += obtainView.getMeasuredWidth();
            if (i6 >= i4) {
                return (i5 < 0 || i2 <= i5 || i8 <= 0 || i6 == i4) ? i4 : i8;
            }
            if (i5 >= 0 && i2 >= i5) {
                i8 = i6;
            }
            i2++;
        }
        return i6;
    }

    private View moveSelection(View view, View view2, int i, int i2, int i3) {
        View view3;
        int fadingEdgeLength = getFadingEdgeLength();
        int i4 = this.mSelectedPosition;
        int childStartEdge = getChildStartEdge(view);
        int childEndEdge = getChildEndEdge(view);
        int minSelectionPixel = getMinSelectionPixel(i2, fadingEdgeLength, i4);
        int maxSelectionPixel = getMaxSelectionPixel(i3, fadingEdgeLength, i4);
        if (i > 0) {
            View makeAndAddView = makeAndAddView(i4 - 1, childStartEdge, true, false);
            int i5 = this.mItemMargin;
            view3 = makeAndAddView(i4, childEndEdge + i5, true, true);
            int childStartEdge2 = getChildStartEdge(view3);
            int childEndEdge2 = getChildEndEdge(view3);
            if (childEndEdge2 > i3) {
                int min = Math.min(Math.min(childStartEdge2 - minSelectionPixel, childEndEdge2 - maxSelectionPixel), (i3 - i2) / 2);
                if (this.mIsVertical) {
                    int i6 = -min;
                    makeAndAddView.offsetTopAndBottom(i6);
                    view3.offsetTopAndBottom(i6);
                } else {
                    int i7 = -min;
                    makeAndAddView.offsetLeftAndRight(i7);
                    view3.offsetLeftAndRight(i7);
                }
            }
            fillBefore(this.mSelectedPosition - 2, childStartEdge2 - i5);
            adjustViewsStartOrEnd();
            fillAfter(this.mSelectedPosition + 1, childEndEdge2 + i5);
        } else if (i >= 0) {
            view3 = makeAndAddView(i4, childStartEdge, true, true);
            int childStartEdge3 = getChildStartEdge(view3);
            int childEndEdge3 = getChildEndEdge(view3);
            if (childStartEdge < i2 && childEndEdge3 < i2 + 20) {
                if (this.mIsVertical) {
                    view3.offsetTopAndBottom(i2 - childStartEdge3);
                } else {
                    view3.offsetLeftAndRight(i2 - childStartEdge3);
                }
            }
            fillBeforeAndAfter(view3, i4);
        } else {
            view3 = view2 == null ? makeAndAddView(i4, childStartEdge, false, true) : makeAndAddView(i4, getChildStartEdge(view2), true, true);
            int childStartEdge4 = getChildStartEdge(view3);
            int childEndEdge4 = getChildEndEdge(view3);
            if (childStartEdge4 < minSelectionPixel) {
                int min2 = Math.min(Math.min(minSelectionPixel - childStartEdge4, maxSelectionPixel - childEndEdge4), (i3 - i2) / 2);
                if (this.mIsVertical) {
                    view3.offsetTopAndBottom(min2);
                } else {
                    view3.offsetLeftAndRight(min2);
                }
            }
            fillBeforeAndAfter(view3, i4);
        }
        return view3;
    }

    private View obtainView(int i, boolean[] zArr) {
        View view;
        zArr[0] = false;
        View transientStateView = this.mRecycler.getTransientStateView(i);
        if (transientStateView != null) {
            return transientStateView;
        }
        View scrapView = this.mRecycler.getScrapView(i);
        if (scrapView != null) {
            view = this.mAdapter.getView(i, scrapView, this);
            if (view != scrapView) {
                this.mRecycler.addScrapView(scrapView, i);
            } else {
                zArr[0] = true;
            }
        } else {
            view = this.mAdapter.getView(i, (View) null, this);
        }
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (this.mHasStableIds) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
            } else if (!checkLayoutParams(layoutParams)) {
                layoutParams = generateLayoutParams((ViewGroup.LayoutParams) layoutParams);
            }
            layoutParams.id = this.mAdapter.getItemId(i);
            view.setLayoutParams(layoutParams);
        }
        if (this.mAccessibilityDelegate == null) {
            this.mAccessibilityDelegate = new ListItemAccessibilityDelegate(this, 0);
        }
        C1550OoooOo0.OooO0o0(view, this.mAccessibilityDelegate);
        return view;
    }

    private void offsetChildren(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (this.mIsVertical) {
                childAt.offsetTopAndBottom(i);
            } else {
                childAt.offsetLeftAndRight(i);
            }
        }
    }

    private boolean overScrollByInternal(int i, int i2, int i3, int i4, int i5, int i6) {
        return super.overScrollBy(i, i2, i3, i4, 0, 0, i5, i6, true);
    }

    private int positionOfNewFocus(View view) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (isViewAncestorOf(view, getChildAt(i))) {
                return this.mFirstPosition + i;
            }
        }
        throw new IllegalArgumentException("newFocus is not a child of any of the children of the list!");
    }

    private int reconcileSelectedPosition() {
        int i = this.mSelectedPosition;
        if (i < 0) {
            i = this.mResurrectToPosition;
        }
        return Math.min(Math.max(0, i), this.mItemCount - 1);
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void relayoutMeasuredChild(View view) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int top = view.getTop();
        view.layout(paddingLeft, top, measuredWidth + paddingLeft, measuredHeight + top);
    }

    private void reportScrollStateChange(int i) {
        OnScrollListener onScrollListener;
        if (i != this.mLastScrollState && (onScrollListener = this.mOnScrollListener) != null) {
            this.mLastScrollState = i;
            onScrollListener.onScrollStateChanged(this, i);
        }
    }

    private boolean scrollListItemsBy(int i) {
        int i2;
        int i3;
        int i4;
        int i5 = i;
        int childCount = getChildCount();
        if (childCount == 0) {
            return true;
        }
        int childStartEdge = getChildStartEdge(getChildAt(0));
        int i6 = childCount - 1;
        int childEndEdge = getChildEndEdge(getChildAt(i6));
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        if (!this.mIsVertical) {
            paddingTop = paddingLeft;
        }
        int i7 = paddingTop - childStartEdge;
        int endEdge = getEndEdge();
        int i8 = childEndEdge - endEdge;
        int availableSize = getAvailableSize();
        int max = i5 < 0 ? Math.max(-(availableSize - 1), i5) : Math.min(availableSize - 1, i5);
        int i9 = this.mFirstPosition;
        boolean z = i9 == 0 && childStartEdge >= paddingTop && max >= 0;
        boolean z2 = i9 + childCount == this.mItemCount && childEndEdge <= endEdge && max <= 0;
        if (z || z2) {
            return max != 0;
        }
        boolean isInTouchMode = isInTouchMode();
        if (isInTouchMode) {
            hideSelector();
        }
        boolean z3 = max < 0;
        if (z3) {
            int i10 = (-max) + paddingTop;
            i2 = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (getChildEndEdge(childAt) >= i10) {
                    break;
                }
                i2++;
                this.mRecycler.addScrapView(childAt, i9 + i11);
            }
            i3 = 0;
        } else {
            int i12 = endEdge - max;
            int i13 = 0;
            i3 = 0;
            while (i6 >= 0) {
                View childAt2 = getChildAt(i6);
                if (getChildStartEdge(childAt2) <= i12) {
                    break;
                }
                i13++;
                this.mRecycler.addScrapView(childAt2, i9 + i6);
                i3 = i6;
                i6--;
            }
            i2 = i13;
        }
        this.mBlockLayoutRequests = true;
        if (i2 > 0) {
            detachViewsFromParent(i3, i2);
        }
        if (!awakenScrollbarsInternal()) {
            invalidate();
        }
        offsetChildren(max);
        if (z3) {
            this.mFirstPosition += i2;
        }
        int abs = Math.abs(max);
        if (i7 < abs || i8 < abs) {
            fillGap(z3);
        }
        if (isInTouchMode || (i4 = this.mSelectedPosition) == -1) {
            int i14 = this.mSelectorPosition;
            if (i14 != -1) {
                int i15 = i14 - this.mFirstPosition;
                if (i15 >= 0 && i15 < getChildCount()) {
                    positionSelector(-1, getChildAt(i15));
                }
            } else {
                this.mSelectorRect.setEmpty();
            }
            this.mBlockLayoutRequests = false;
            invokeOnItemScrollListener();
            return false;
        }
        int i16 = i4 - this.mFirstPosition;
        if (i16 >= 0 && i16 < getChildCount()) {
            positionSelector(this.mSelectedPosition, getChildAt(i16));
        }
        this.mBlockLayoutRequests = false;
        invokeOnItemScrollListener();
        return false;
    }

    private void selectionChanged() {
        if (getOnItemSelectedListener() != null) {
            if (this.mInLayout || this.mBlockLayoutRequests) {
                if (this.mSelectionNotifier == null) {
                    this.mSelectionNotifier = new SelectionNotifier(this, 0);
                }
                post(this.mSelectionNotifier);
                return;
            }
            fireOnSelected();
            performAccessibilityActionsOnSelected();
        }
    }

    private void setNextSelectedPositionInt(int i) {
        this.mNextSelectedPosition = i;
        long itemIdAtPosition = getItemIdAtPosition(i);
        this.mNextSelectedRowId = itemIdAtPosition;
        if (this.mNeedSync && this.mSyncMode == 0 && i >= 0) {
            this.mSyncPosition = i;
            this.mSyncRowId = itemIdAtPosition;
        }
    }

    private void setSelectedPositionInt(int i) {
        this.mSelectedPosition = i;
        this.mSelectedRowId = getItemIdAtPosition(i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (r4 == (r0 + 1)) goto L_0x0012;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setSelectionInt(int r4) {
        /*
            r3 = this;
            r3.setNextSelectedPositionInt(r4)
            int r0 = r3.mSelectedPosition
            if (r0 < 0) goto L_0x0011
            int r1 = r0 + -1
            r2 = 1
            if (r4 != r1) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            int r0 = r0 + r2
            if (r4 != r0) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r2 = 0
        L_0x0012:
            r3.layoutChildren()
            if (r2 == 0) goto L_0x001a
            r3.awakenScrollbarsInternal()
        L_0x001a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.setSelectionInt(int):void");
    }

    private void setupChild(View view, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        SparseBooleanArray sparseBooleanArray;
        int i4 = 0;
        boolean z4 = z2 && shouldShowSelector();
        boolean z5 = z4 != view.isSelected();
        int i5 = this.mTouchMode;
        boolean z6 = i5 > 0 && i5 < 3 && this.mMotionPosition == i;
        boolean z7 = z6 != view.isPressed();
        boolean z8 = !z3 || z5 || view.isLayoutRequested();
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        layoutParams.viewType = this.mAdapter.getItemViewType(i);
        if (!z3 || layoutParams.forceAdd) {
            layoutParams.forceAdd = false;
            if (z) {
                i4 = -1;
            }
            addViewInLayout(view, i4, layoutParams, true);
        } else {
            if (z) {
                i4 = -1;
            }
            attachViewToParent(view, i4, layoutParams);
        }
        if (z5) {
            view.setSelected(z4);
        }
        if (z7) {
            view.setPressed(z6);
        }
        if (!(this.mChoiceMode == ChoiceMode.NONE || (sparseBooleanArray = this.mCheckStates) == null)) {
            if (view instanceof Checkable) {
                ((Checkable) view).setChecked(sparseBooleanArray.get(i));
            } else {
                view.setActivated(sparseBooleanArray.get(i));
            }
        }
        if (z8) {
            measureChild(view, layoutParams);
        } else {
            cleanupLayoutState(view);
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z9 = this.mIsVertical;
        if (z9 && !z) {
            i2 -= measuredHeight;
        }
        if (!z9 && !z) {
            i3 -= measuredWidth;
        }
        if (z8) {
            view.layout(i3, i2, measuredWidth + i3, measuredHeight + i2);
            return;
        }
        view.offsetLeftAndRight(i3 - view.getLeft());
        view.offsetTopAndBottom(i2 - view.getTop());
    }

    private boolean shouldShowSelector() {
        return (hasFocus() && !isInTouchMode()) || touchModeDrawsInPressedState();
    }

    private boolean touchModeDrawsInPressedState() {
        int i = this.mTouchMode;
        return i == 1 || i == 2;
    }

    private void triggerCheckForTap() {
        if (this.mPendingCheckForTap == null) {
            this.mPendingCheckForTap = new CheckForTap(this, 0);
        }
        postDelayed(this.mPendingCheckForTap, (long) ViewConfiguration.getTapTimeout());
    }

    private void updateEmptyStatus() {
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter == null || listAdapter.isEmpty()) {
            View view = this.mEmptyView;
            if (view != null) {
                view.setVisibility(0);
                setVisibility(8);
            } else {
                setVisibility(0);
            }
            if (this.mDataChanged) {
                layout(getLeft(), getTop(), getRight(), getBottom());
                return;
            }
            return;
        }
        View view2 = this.mEmptyView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        setVisibility(0);
    }

    private void updateOnScreenCheckedViews() {
        int i = this.mFirstPosition;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int i3 = i + i2;
            if (childAt instanceof Checkable) {
                ((Checkable) childAt).setChecked(this.mCheckStates.get(i3));
            } else {
                childAt.setActivated(this.mCheckStates.get(i3));
            }
        }
    }

    private void updateOverScrollState(int i, int i2) {
        VelocityTracker velocityTracker;
        boolean z = this.mIsVertical;
        int i3 = 0;
        int i4 = z ? 0 : i2;
        int i5 = z ? i2 : 0;
        int i6 = z ? 0 : this.mOverScroll;
        int i7 = z ? this.mOverScroll : 0;
        int i8 = z ? 0 : this.mOverscrollDistance;
        if (z) {
            i3 = this.mOverscrollDistance;
        }
        overScrollByInternal(i4, i5, i6, i7, i8, i3);
        if (Math.abs(this.mOverscrollDistance) == Math.abs(this.mOverScroll) && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.clear();
        }
        int i9 = C1550OoooOo0.HISPj7KHQ7;
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && !contentFits())) {
            this.mTouchMode = 5;
            float size = (float) (i2 / getSize());
            if (i > 0) {
                this.mStartEdge.R7N8DF4OVS(size);
                if (!this.mEndEdge.DxDJysLV5r()) {
                    this.mEndEdge.SJowARcXwM();
                }
            } else if (i < 0) {
                this.mEndEdge.R7N8DF4OVS(size);
                if (!this.mStartEdge.DxDJysLV5r()) {
                    this.mStartEdge.SJowARcXwM();
                }
            }
            if (i != 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    private void updateSelectorState() {
        if (this.mSelector == null) {
            return;
        }
        if (shouldShowSelector()) {
            this.mSelector.setState(getDrawableState());
        } else {
            this.mSelector.setState(STATE_NOTHING);
        }
    }

    private void useDefaultSelector() {
        setSelector(getResources().getDrawable(17301602));
    }

    public boolean canAnimate() {
        return super.canAnimate() && this.mItemCount > 0;
    }

    public void checkFocus() {
        ListAdapter adapter = getAdapter();
        boolean z = false;
        boolean z2 = adapter != null && adapter.getCount() > 0;
        super.setFocusableInTouchMode(z2 && this.mDesiredFocusableInTouchModeState);
        if (z2 && this.mDesiredFocusableState) {
            z = true;
        }
        super.setFocusable(z);
        if (this.mEmptyView != null) {
            updateEmptyStatus();
        }
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void clearChoices() {
        SparseBooleanArray sparseBooleanArray = this.mCheckStates;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.clear();
        }
        C0795SJowARcXwM sJowARcXwM = this.mCheckedIdStates;
        if (sJowARcXwM != null) {
            sJowARcXwM.HISPj7KHQ7();
        }
        this.mCheckedItemCount = 0;
    }

    public int computeHorizontalScrollExtent() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        int i = childCount * 100;
        View childAt = getChildAt(0);
        int left = childAt.getLeft();
        int width = childAt.getWidth();
        if (width > 0) {
            i = C0810OooO0o.eyd3OXAZgV(left, 100, width, i);
        }
        View childAt2 = getChildAt(childCount - 1);
        int right = childAt2.getRight();
        int width2 = childAt2.getWidth();
        return width2 > 0 ? i - (((right - getWidth()) * 100) / width2) : i;
    }

    public int computeHorizontalScrollOffset() {
        int i = this.mFirstPosition;
        int childCount = getChildCount();
        if (i >= 0 && childCount != 0) {
            View childAt = getChildAt(0);
            int left = childAt.getLeft();
            int width = childAt.getWidth();
            if (width > 0) {
                return Math.max((i * 100) - ((left * 100) / width), 0);
            }
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = r3.mOverScroll;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int computeHorizontalScrollRange() {
        /*
            r3 = this;
            int r0 = r3.mItemCount
            int r0 = r0 * 100
            r1 = 0
            int r0 = java.lang.Math.max(r0, r1)
            boolean r1 = r3.mIsVertical
            if (r1 != 0) goto L_0x0024
            int r1 = r3.mOverScroll
            if (r1 == 0) goto L_0x0024
            int r2 = r3.getWidth()
            int r1 = r1 / r2
            int r2 = r3.mItemCount
            int r1 = r1 * r2
            float r1 = (float) r1
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r2
            int r1 = (int) r1
            int r1 = java.lang.Math.abs(r1)
            int r1 = r1 + r0
            return r1
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.computeHorizontalScrollRange():int");
    }

    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            float currY = (float) (this.mIsVertical ? this.mScroller.getCurrY() : this.mScroller.getCurrX());
            int i = (int) (currY - this.mLastTouchPos);
            this.mLastTouchPos = currY;
            boolean scrollListItemsBy = scrollListItemsBy(i);
            if (scrollListItemsBy || this.mScroller.isFinished()) {
                if (scrollListItemsBy) {
                    int i2 = C1550OoooOo0.HISPj7KHQ7;
                    if (getOverScrollMode() != 2) {
                        (i > 0 ? this.mStartEdge : this.mEndEdge).BsUTWEAMAI(Math.abs((int) getCurrVelocity()));
                        postInvalidateOnAnimation();
                    }
                    finishSmoothScrolling();
                }
                this.mTouchMode = -1;
                reportScrollStateChange(0);
                return;
            }
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public int computeVerticalScrollExtent() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        int i = childCount * 100;
        View childAt = getChildAt(0);
        int top = childAt.getTop();
        int height = childAt.getHeight();
        if (height > 0) {
            i = C0810OooO0o.eyd3OXAZgV(top, 100, height, i);
        }
        View childAt2 = getChildAt(childCount - 1);
        int bottom = childAt2.getBottom();
        int height2 = childAt2.getHeight();
        return height2 > 0 ? i - (((bottom - getHeight()) * 100) / height2) : i;
    }

    public int computeVerticalScrollOffset() {
        int i = this.mFirstPosition;
        int childCount = getChildCount();
        if (i >= 0 && childCount != 0) {
            View childAt = getChildAt(0);
            int top = childAt.getTop();
            int height = childAt.getHeight();
            if (height > 0) {
                return Math.max((i * 100) - ((top * 100) / height), 0);
            }
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = r3.mOverScroll;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int computeVerticalScrollRange() {
        /*
            r3 = this;
            int r0 = r3.mItemCount
            int r0 = r0 * 100
            r1 = 0
            int r0 = java.lang.Math.max(r0, r1)
            boolean r1 = r3.mIsVertical
            if (r1 == 0) goto L_0x0024
            int r1 = r3.mOverScroll
            if (r1 == 0) goto L_0x0024
            int r2 = r3.getHeight()
            int r1 = r1 / r2
            int r2 = r3.mItemCount
            int r1 = r1 * r2
            float r1 = (float) r1
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r2
            int r1 = (int) r1
            int r1 = java.lang.Math.abs(r1)
            int r1 = r1 + r0
            return r1
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.computeVerticalScrollRange():int");
    }

    public void confirmCheckedPositionsById() {
        this.mCheckStates.clear();
        int i = 0;
        while (i < this.mCheckedIdStates.OyIbF7L6XB()) {
            long R7N8DF4OVS = this.mCheckedIdStates.R7N8DF4OVS(i);
            int intValue = ((Integer) this.mCheckedIdStates.OooO00o(i)).intValue();
            if (R7N8DF4OVS != this.mAdapter.getItemId(intValue)) {
                int max = Math.max(0, intValue - 20);
                int min = Math.min(intValue + 20, this.mItemCount);
                while (true) {
                    if (max >= min) {
                        this.mCheckedIdStates.eyd3OXAZgV(R7N8DF4OVS);
                        i--;
                        this.mCheckedItemCount--;
                        break;
                    } else if (R7N8DF4OVS != this.mAdapter.getItemId(max)) {
                        max++;
                    } else {
                        this.mCheckStates.put(max, true);
                        C0795SJowARcXwM sJowARcXwM = this.mCheckedIdStates;
                        Integer valueOf = Integer.valueOf(max);
                        if (i >= 0) {
                            int i2 = sJowARcXwM.o0000OOo;
                            if (i < i2) {
                                if (sJowARcXwM.o0000OO0) {
                                    long[] jArr = sJowARcXwM.o0000OO;
                                    Object[] objArr = sJowARcXwM.o0000OOO;
                                    int i3 = 0;
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        Object obj = objArr[i4];
                                        if (obj != C0793OyIbF7L6XB.DELETED) {
                                            if (i4 != i3) {
                                                jArr[i3] = jArr[i4];
                                                objArr[i3] = obj;
                                                objArr[i4] = null;
                                            }
                                            i3++;
                                        }
                                    }
                                    sJowARcXwM.o0000OO0 = false;
                                    sJowARcXwM.o0000OOo = i3;
                                }
                                sJowARcXwM.o0000OOO[i] = valueOf;
                            }
                        } else {
                            sJowARcXwM.getClass();
                        }
                        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
                    }
                }
            } else {
                this.mCheckStates.put(intValue, true);
            }
            i++;
        }
    }

    public void dispatchDraw(Canvas canvas) {
        boolean z = this.mDrawSelectorOnTop;
        if (!z) {
            drawSelector(canvas);
        }
        super.dispatchDraw(canvas);
        if (z) {
            drawSelector(canvas);
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean dispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        return (dispatchKeyEvent || getFocusedChild() == null || keyEvent.getAction() != 0) ? dispatchKeyEvent : onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    public void dispatchSetPressed(boolean z) {
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        boolean drawStartEdge = this.mStartEdge != null ? drawStartEdge(canvas) : false;
        if (this.mEndEdge != null) {
            drawStartEdge |= drawEndEdge(canvas);
        }
        if (drawStartEdge) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            postInvalidateOnAnimation();
        }
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        updateSelectorState();
    }

    public void fillGap(boolean z) {
        int childCount = getChildCount();
        if (z) {
            int startEdge = getStartEdge();
            int childEndEdge = getChildEndEdge(getChildAt(childCount - 1));
            if (childCount > 0) {
                startEdge = this.mItemMargin + childEndEdge;
            }
            fillAfter(this.mFirstPosition + childCount, startEdge);
            correctTooHigh(getChildCount());
            return;
        }
        int endEdge = getEndEdge();
        int childStartEdge = getChildStartEdge(getChildAt(0));
        if (childCount > 0) {
            endEdge = childStartEdge - this.mItemMargin;
        }
        fillBefore(this.mFirstPosition - 1, endEdge);
        correctTooLow(getChildCount());
    }

    public void fireOnSelected() {
        AdapterView.OnItemSelectedListener onItemSelectedListener = getOnItemSelectedListener();
        if (onItemSelectedListener != null) {
            int selectedItemPosition = getSelectedItemPosition();
            if (selectedItemPosition >= 0) {
                onItemSelectedListener.onItemSelected(this, getSelectedView(), selectedItemPosition, this.mAdapter.getItemId(selectedItemPosition));
                return;
            }
            onItemSelectedListener.onNothingSelected(this);
        }
    }

    public boolean fullScroll(int i) {
        forceValidFocusDirection(i);
        boolean z = true;
        if (i == 33 || i == 17) {
            if (this.mSelectedPosition != 0) {
                int lookForSelectablePosition = lookForSelectablePosition(0, true);
                if (lookForSelectablePosition >= 0) {
                    this.mLayoutMode = 1;
                    setSelectionInt(lookForSelectablePosition);
                    invokeOnItemScrollListener();
                }
                if (z && !awakenScrollbarsInternal()) {
                    awakenScrollbarsInternal();
                    invalidate();
                }
                return z;
            }
        } else if (i == 130 || i == 66) {
            int i2 = this.mSelectedPosition;
            int i3 = this.mItemCount;
            if (i2 < i3 - 1) {
                int lookForSelectablePosition2 = lookForSelectablePosition(i3 - 1, true);
                if (lookForSelectablePosition2 >= 0) {
                    this.mLayoutMode = 3;
                    setSelectionInt(lookForSelectablePosition2);
                    invokeOnItemScrollListener();
                }
                awakenScrollbarsInternal();
                invalidate();
                return z;
            }
        }
        z = false;
        awakenScrollbarsInternal();
        invalidate();
        return z;
    }

    public int getAvailableSize() {
        int width;
        int paddingLeft;
        if (this.mIsVertical) {
            width = getHeight() - getPaddingBottom();
            paddingLeft = getPaddingTop();
        } else {
            width = getWidth() - getPaddingRight();
            paddingLeft = getPaddingLeft();
        }
        return width - paddingLeft;
    }

    public float getBottomFadingEdgeStrength() {
        if (!this.mIsVertical) {
            return 0.0f;
        }
        float bottomFadingEdgeStrength = super.getBottomFadingEdgeStrength();
        int childCount = getChildCount();
        if (childCount == 0) {
            return bottomFadingEdgeStrength;
        }
        if ((this.mFirstPosition + childCount) - 1 < this.mItemCount - 1) {
            return 1.0f;
        }
        int bottom = getChildAt(childCount - 1).getBottom();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        return bottom > height - paddingBottom ? ((float) ((bottom - height) + paddingBottom)) / ((float) getVerticalFadingEdgeLength()) : bottomFadingEdgeStrength;
    }

    public int getCheckedItemCount() {
        return this.mCheckedItemCount;
    }

    public long[] getCheckedItemIds() {
        C0795SJowARcXwM sJowARcXwM;
        if (this.mChoiceMode == ChoiceMode.NONE || (sJowARcXwM = this.mCheckedIdStates) == null || this.mAdapter == null) {
            return new long[0];
        }
        int OyIbF7L6XB = sJowARcXwM.OyIbF7L6XB();
        long[] jArr = new long[OyIbF7L6XB];
        for (int i = 0; i < OyIbF7L6XB; i++) {
            jArr[i] = sJowARcXwM.R7N8DF4OVS(i);
        }
        return jArr;
    }

    public int getCheckedItemPosition() {
        SparseBooleanArray sparseBooleanArray;
        if (this.mChoiceMode == ChoiceMode.SINGLE && (sparseBooleanArray = this.mCheckStates) != null && sparseBooleanArray.size() == 1) {
            return this.mCheckStates.keyAt(0);
        }
        return -1;
    }

    public SparseBooleanArray getCheckedItemPositions() {
        if (this.mChoiceMode != ChoiceMode.NONE) {
            return this.mCheckStates;
        }
        return null;
    }

    public int getChildEndEdge(View view) {
        return this.mIsVertical ? view.getBottom() : view.getRight();
    }

    public int getChildSize(View view) {
        return this.mIsVertical ? view.getHeight() : view.getWidth();
    }

    public int getChildStartEdge(View view) {
        return this.mIsVertical ? view.getTop() : view.getLeft();
    }

    public ChoiceMode getChoiceMode() {
        return this.mChoiceMode;
    }

    public ContextMenu.ContextMenuInfo getContextMenuInfo() {
        return this.mContextMenuInfo;
    }

    public int getCount() {
        return this.mItemCount;
    }

    public int getEndEdge() {
        int width;
        int paddingRight;
        if (this.mIsVertical) {
            width = getHeight();
            paddingRight = getPaddingBottom();
        } else {
            width = getWidth();
            paddingRight = getPaddingRight();
        }
        return width - paddingRight;
    }

    public int getFirstVisiblePosition() {
        return this.mFirstPosition;
    }

    public void getFocusedRect(Rect rect) {
        View selectedView = getSelectedView();
        if (selectedView == null || selectedView.getParent() != this) {
            super.getFocusedRect(rect);
            return;
        }
        selectedView.getFocusedRect(rect);
        offsetDescendantRectToMyCoords(selectedView, rect);
    }

    public int getItemMargin() {
        return this.mItemMargin;
    }

    public boolean getItemsCanFocus() {
        return this.mItemsCanFocus;
    }

    public int getLastVisiblePosition() {
        return (getChildCount() + this.mFirstPosition) - 1;
    }

    public float getLeftFadingEdgeStrength() {
        if (this.mIsVertical) {
            return 0.0f;
        }
        float leftFadingEdgeStrength = super.getLeftFadingEdgeStrength();
        if (getChildCount() == 0) {
            return leftFadingEdgeStrength;
        }
        if (this.mFirstPosition > 0) {
            return 1.0f;
        }
        int left = getChildAt(0).getLeft();
        int paddingLeft = getPaddingLeft();
        return left < paddingLeft ? ((float) (-(left - paddingLeft))) / ((float) getHorizontalFadingEdgeLength()) : leftFadingEdgeStrength;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getSize()) * MAX_SCROLL_FACTOR);
    }

    public Orientation getOrientation() {
        return this.mIsVertical ? Orientation.VERTICAL : Orientation.HORIZONTAL;
    }

    public int getPositionForView(View view) {
        while (true) {
            try {
                View view2 = (View) view.getParent();
                if (view2.equals(this)) {
                    break;
                }
                view = view2;
            } catch (ClassCastException unused) {
                return -1;
            }
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).equals(view)) {
                return this.mFirstPosition + i;
            }
        }
        return -1;
    }

    public float getRightFadingEdgeStrength() {
        if (this.mIsVertical) {
            return 0.0f;
        }
        float rightFadingEdgeStrength = super.getRightFadingEdgeStrength();
        int childCount = getChildCount();
        if (childCount == 0) {
            return rightFadingEdgeStrength;
        }
        if ((this.mFirstPosition + childCount) - 1 < this.mItemCount - 1) {
            return 1.0f;
        }
        int right = getChildAt(childCount - 1).getRight();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        return right > width - paddingRight ? ((float) ((right - width) + paddingRight)) / ((float) getHorizontalFadingEdgeLength()) : rightFadingEdgeStrength;
    }

    public long getSelectedItemId() {
        return this.mNextSelectedRowId;
    }

    public int getSelectedItemPosition() {
        return this.mNextSelectedPosition;
    }

    public View getSelectedView() {
        int i;
        if (this.mItemCount <= 0 || (i = this.mSelectedPosition) < 0) {
            return null;
        }
        return getChildAt(i - this.mFirstPosition);
    }

    public Drawable getSelector() {
        return this.mSelector;
    }

    public int getSize() {
        return this.mIsVertical ? getHeight() : getWidth();
    }

    public int getStartEdge() {
        return this.mIsVertical ? getPaddingTop() : getPaddingLeft();
    }

    public float getTopFadingEdgeStrength() {
        if (!this.mIsVertical) {
            return 0.0f;
        }
        float topFadingEdgeStrength = super.getTopFadingEdgeStrength();
        if (getChildCount() == 0) {
            return topFadingEdgeStrength;
        }
        if (this.mFirstPosition > 0) {
            return 1.0f;
        }
        int top = getChildAt(0).getTop();
        int paddingTop = getPaddingTop();
        return top < paddingTop ? ((float) (-(top - paddingTop))) / ((float) getVerticalFadingEdgeLength()) : topFadingEdgeStrength;
    }

    public boolean isItemChecked(int i) {
        SparseBooleanArray sparseBooleanArray;
        if (this.mChoiceMode != ChoiceMode.NONE || (sparseBooleanArray = this.mCheckStates) == null) {
            return false;
        }
        return sparseBooleanArray.get(i);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0080 A[Catch:{ all -> 0x00b2, all -> 0x022d }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0087 A[Catch:{ all -> 0x00b2, all -> 0x022d }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x008f A[SYNTHETIC, Splitter:B:45:0x008f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void layoutChildren() {
        /*
            r17 = this;
            r7 = r17
            java.lang.String r0 = "The content of the adapter has changed but TwoWayView did not receive a notification. Make sure the content of your adapter is not modified from a background thread, but only from the UI thread. [in TwoWayView("
            int r1 = r17.getWidth()
            if (r1 == 0) goto L_0x022d
            int r1 = r17.getHeight()
            if (r1 != 0) goto L_0x0012
            goto L_0x022d
        L_0x0012:
            boolean r1 = r7.mBlockLayoutRequests
            if (r1 == 0) goto L_0x0017
            return
        L_0x0017:
            r1 = 1
            r7.mBlockLayoutRequests = r1
            r17.invalidate()     // Catch:{ all -> 0x022d }
            android.widget.ListAdapter r2 = r7.mAdapter     // Catch:{ all -> 0x022d }
            r8 = 0
            if (r2 != 0) goto L_0x002a
            r17.resetState()     // Catch:{ all -> 0x022d }
            r7.mBlockLayoutRequests = r8     // Catch:{ all -> 0x022d }
            r7.mDataChanged = r8     // Catch:{ all -> 0x022d }
            return
        L_0x002a:
            int r5 = r17.getStartEdge()     // Catch:{ all -> 0x022d }
            int r6 = r17.getEndEdge()     // Catch:{ all -> 0x022d }
            int r2 = r17.getChildCount()     // Catch:{ all -> 0x022d }
            int r3 = r7.mLayoutMode     // Catch:{ all -> 0x022d }
            r9 = 3
            if (r3 == r1) goto L_0x0079
            r10 = 2
            if (r3 == r10) goto L_0x0068
            if (r3 == r9) goto L_0x0079
            r10 = 4
            if (r3 == r10) goto L_0x0079
            r10 = 5
            if (r3 == r10) goto L_0x0079
            int r3 = r7.mSelectedPosition     // Catch:{ all -> 0x022d }
            int r10 = r7.mFirstPosition     // Catch:{ all -> 0x022d }
            int r3 = r3 - r10
            if (r3 < 0) goto L_0x0054
            if (r3 >= r2) goto L_0x0054
            android.view.View r10 = r7.getChildAt(r3)     // Catch:{ all -> 0x022d }
            goto L_0x0055
        L_0x0054:
            r10 = 0
        L_0x0055:
            android.view.View r11 = r7.getChildAt(r8)     // Catch:{ all -> 0x022d }
            int r12 = r7.mNextSelectedPosition     // Catch:{ all -> 0x022d }
            if (r12 < 0) goto L_0x0061
            int r13 = r7.mSelectedPosition     // Catch:{ all -> 0x022d }
            int r12 = r12 - r13
            goto L_0x0062
        L_0x0061:
            r12 = r8
        L_0x0062:
            int r3 = r3 + r12
            android.view.View r3 = r7.getChildAt(r3)     // Catch:{ all -> 0x022d }
            goto L_0x007c
        L_0x0068:
            int r3 = r7.mNextSelectedPosition     // Catch:{ all -> 0x022d }
            int r10 = r7.mFirstPosition     // Catch:{ all -> 0x022d }
            int r3 = r3 - r10
            if (r3 < 0) goto L_0x0079
            if (r3 >= r2) goto L_0x0079
            android.view.View r3 = r7.getChildAt(r3)     // Catch:{ all -> 0x022d }
            r12 = r8
        L_0x0076:
            r10 = 0
            r11 = 0
            goto L_0x007c
        L_0x0079:
            r12 = r8
            r3 = 0
            goto L_0x0076
        L_0x007c:
            boolean r13 = r7.mDataChanged     // Catch:{ all -> 0x022d }
            if (r13 == 0) goto L_0x0083
            r17.handleDataChanged()     // Catch:{ all -> 0x022d }
        L_0x0083:
            int r14 = r7.mItemCount     // Catch:{ all -> 0x022d }
            if (r14 != 0) goto L_0x008f
            r17.resetState()     // Catch:{ all -> 0x022d }
            r7.mBlockLayoutRequests = r8     // Catch:{ all -> 0x022d }
            r7.mDataChanged = r8     // Catch:{ all -> 0x022d }
            return
        L_0x008f:
            android.widget.ListAdapter r15 = r7.mAdapter     // Catch:{ all -> 0x00b2 }
            int r15 = r15.getCount()     // Catch:{ all -> 0x00b2 }
            if (r14 != r15) goto L_0x01f3
            int r0 = r7.mNextSelectedPosition     // Catch:{ all -> 0x00b2 }
            r7.setSelectedPositionInt(r0)     // Catch:{ all -> 0x00b2 }
            int r0 = r7.mFirstPosition     // Catch:{ all -> 0x00b2 }
            com.artifex.mupdfdemo.TwoWayView$RecycleBin r14 = r7.mRecycler     // Catch:{ all -> 0x00b2 }
            if (r13 == 0) goto L_0x00b5
            r15 = r8
        L_0x00a3:
            if (r15 >= r2) goto L_0x00b8
            android.view.View r4 = r7.getChildAt(r15)     // Catch:{ all -> 0x00b2 }
            int r9 = r0 + r15
            r14.addScrapView(r4, r9)     // Catch:{ all -> 0x00b2 }
            int r15 = r15 + 1
            r9 = 3
            goto L_0x00a3
        L_0x00b2:
            r0 = move-exception
            goto L_0x0228
        L_0x00b5:
            r14.fillActiveViews(r2, r0)     // Catch:{ all -> 0x00b2 }
        L_0x00b8:
            android.view.View r0 = r17.getFocusedChild()     // Catch:{ all -> 0x00b2 }
            if (r0 == 0) goto L_0x00d5
            if (r13 == 0) goto L_0x00c4
            r4 = 0
            r16 = 0
            goto L_0x00d0
        L_0x00c4:
            android.view.View r4 = r17.findFocus()     // Catch:{ all -> 0x00b2 }
            if (r4 == 0) goto L_0x00cd
            r4.onStartTemporaryDetach()     // Catch:{ all -> 0x00b2 }
        L_0x00cd:
            r16 = r4
            r4 = r0
        L_0x00d0:
            r17.requestFocus()     // Catch:{ all -> 0x00b2 }
            r0 = r4
            goto L_0x00d8
        L_0x00d5:
            r0 = 0
            r16 = 0
        L_0x00d8:
            r17.detachAllViewsFromParent()     // Catch:{ all -> 0x00b2 }
            int r4 = r7.mLayoutMode     // Catch:{ all -> 0x00b2 }
            switch(r4) {
                case 1: goto L_0x0154;
                case 2: goto L_0x0144;
                case 3: goto L_0x0139;
                case 4: goto L_0x012e;
                case 5: goto L_0x0125;
                case 6: goto L_0x011c;
                default: goto L_0x00e0;
            }     // Catch:{ all -> 0x00b2 }
        L_0x00e0:
            if (r2 == 0) goto L_0x0110
            int r1 = r7.mSelectedPosition     // Catch:{ all -> 0x00b2 }
            if (r1 < 0) goto L_0x00f8
            int r2 = r7.mItemCount     // Catch:{ all -> 0x00b2 }
            if (r1 >= r2) goto L_0x00f8
            if (r10 == 0) goto L_0x00f0
            int r5 = r7.getChildStartEdge(r10)     // Catch:{ all -> 0x00b2 }
        L_0x00f0:
            int r1 = r7.mSelectedPosition     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillSpecific(r1, r5)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x00f8:
            int r1 = r7.mFirstPosition     // Catch:{ all -> 0x00b2 }
            int r2 = r7.mItemCount     // Catch:{ all -> 0x00b2 }
            if (r1 < r2) goto L_0x0103
            android.view.View r1 = r7.fillSpecific(r8, r5)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x0103:
            if (r11 == 0) goto L_0x0109
            int r5 = r7.getChildStartEdge(r11)     // Catch:{ all -> 0x00b2 }
        L_0x0109:
            int r1 = r7.mFirstPosition     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillSpecific(r1, r5)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x0110:
            int r1 = r7.lookForSelectablePosition(r8)     // Catch:{ all -> 0x00b2 }
            r7.setSelectedPositionInt(r1)     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillFromOffset(r5)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x011c:
            r1 = r17
            r2 = r10
            r4 = r12
            android.view.View r1 = r1.moveSelection(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x0125:
            int r1 = r7.mSyncPosition     // Catch:{ all -> 0x00b2 }
            int r2 = r7.mSpecificStart     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillSpecific(r1, r2)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x012e:
            int r1 = r17.reconcileSelectedPosition()     // Catch:{ all -> 0x00b2 }
            int r2 = r7.mSpecificStart     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillSpecific(r1, r2)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x0139:
            int r2 = r7.mItemCount     // Catch:{ all -> 0x00b2 }
            int r2 = r2 - r1
            android.view.View r1 = r7.fillBefore(r2, r6)     // Catch:{ all -> 0x00b2 }
            r17.adjustViewsStartOrEnd()     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x0144:
            if (r3 != 0) goto L_0x014b
            android.view.View r1 = r7.fillFromMiddle(r5, r6)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x014b:
            int r1 = r7.getChildStartEdge(r3)     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillFromSelection(r1, r5, r6)     // Catch:{ all -> 0x00b2 }
            goto L_0x015d
        L_0x0154:
            r7.mFirstPosition = r8     // Catch:{ all -> 0x00b2 }
            android.view.View r1 = r7.fillFromOffset(r5)     // Catch:{ all -> 0x00b2 }
            r17.adjustViewsStartOrEnd()     // Catch:{ all -> 0x00b2 }
        L_0x015d:
            r14.scrapActiveViews()     // Catch:{ all -> 0x00b2 }
            if (r1 == 0) goto L_0x01a3
            boolean r2 = r7.mItemsCanFocus     // Catch:{ all -> 0x00b2 }
            r3 = -1
            if (r2 == 0) goto L_0x0199
            boolean r2 = r17.hasFocus()     // Catch:{ all -> 0x00b2 }
            if (r2 == 0) goto L_0x0199
            boolean r2 = r1.hasFocus()     // Catch:{ all -> 0x00b2 }
            if (r2 != 0) goto L_0x0199
            if (r1 != r0) goto L_0x017d
            if (r16 == 0) goto L_0x017d
            boolean r0 = r16.requestFocus()     // Catch:{ all -> 0x00b2 }
            if (r0 != 0) goto L_0x0190
        L_0x017d:
            boolean r0 = r1.requestFocus()     // Catch:{ all -> 0x00b2 }
            if (r0 != 0) goto L_0x0190
            android.view.View r0 = r17.getFocusedChild()     // Catch:{ all -> 0x00b2 }
            if (r0 == 0) goto L_0x018c
            r0.clearFocus()     // Catch:{ all -> 0x00b2 }
        L_0x018c:
            r7.positionSelector(r3, r1)     // Catch:{ all -> 0x00b2 }
            goto L_0x019c
        L_0x0190:
            r1.setSelected(r8)     // Catch:{ all -> 0x00b2 }
            android.graphics.Rect r0 = r7.mSelectorRect     // Catch:{ all -> 0x00b2 }
            r0.setEmpty()     // Catch:{ all -> 0x00b2 }
            goto L_0x019c
        L_0x0199:
            r7.positionSelector(r3, r1)     // Catch:{ all -> 0x00b2 }
        L_0x019c:
            int r0 = r7.getChildStartEdge(r1)     // Catch:{ all -> 0x00b2 }
            r7.mSelectedStart = r0     // Catch:{ all -> 0x00b2 }
            goto L_0x01ce
        L_0x01a3:
            int r0 = r7.mTouchMode     // Catch:{ all -> 0x00b2 }
            if (r0 <= 0) goto L_0x01bc
            r1 = 3
            if (r0 < r1) goto L_0x01ab
            goto L_0x01bc
        L_0x01ab:
            int r0 = r7.mMotionPosition     // Catch:{ all -> 0x00b2 }
            int r1 = r7.mFirstPosition     // Catch:{ all -> 0x00b2 }
            int r0 = r0 - r1
            android.view.View r0 = r7.getChildAt(r0)     // Catch:{ all -> 0x00b2 }
            if (r0 == 0) goto L_0x01c3
            int r1 = r7.mMotionPosition     // Catch:{ all -> 0x00b2 }
            r7.positionSelector(r1, r0)     // Catch:{ all -> 0x00b2 }
            goto L_0x01c3
        L_0x01bc:
            r7.mSelectedStart = r8     // Catch:{ all -> 0x00b2 }
            android.graphics.Rect r0 = r7.mSelectorRect     // Catch:{ all -> 0x00b2 }
            r0.setEmpty()     // Catch:{ all -> 0x00b2 }
        L_0x01c3:
            boolean r0 = r17.hasFocus()     // Catch:{ all -> 0x00b2 }
            if (r0 == 0) goto L_0x01ce
            if (r16 == 0) goto L_0x01ce
            r16.requestFocus()     // Catch:{ all -> 0x00b2 }
        L_0x01ce:
            if (r16 == 0) goto L_0x01d9
            android.os.IBinder r0 = r16.getWindowToken()     // Catch:{ all -> 0x00b2 }
            if (r0 == 0) goto L_0x01d9
            r16.onFinishTemporaryDetach()     // Catch:{ all -> 0x00b2 }
        L_0x01d9:
            r7.mLayoutMode = r8     // Catch:{ all -> 0x00b2 }
            r7.mDataChanged = r8     // Catch:{ all -> 0x00b2 }
            r7.mNeedSync = r8     // Catch:{ all -> 0x00b2 }
            int r0 = r7.mSelectedPosition     // Catch:{ all -> 0x00b2 }
            r7.setNextSelectedPositionInt(r0)     // Catch:{ all -> 0x00b2 }
            int r0 = r7.mItemCount     // Catch:{ all -> 0x00b2 }
            if (r0 <= 0) goto L_0x01eb
            r17.checkSelectionChanged()     // Catch:{ all -> 0x00b2 }
        L_0x01eb:
            r17.invokeOnItemScrollListener()     // Catch:{ all -> 0x00b2 }
            r7.mBlockLayoutRequests = r8     // Catch:{ all -> 0x00b2 }
            r7.mDataChanged = r8     // Catch:{ all -> 0x00b2 }
            goto L_0x022d
        L_0x01f3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00b2 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b2 }
            r2.<init>(r0)     // Catch:{ all -> 0x00b2 }
            int r0 = r17.getId()     // Catch:{ all -> 0x00b2 }
            r2.append(r0)     // Catch:{ all -> 0x00b2 }
            java.lang.String r0 = ", "
            r2.append(r0)     // Catch:{ all -> 0x00b2 }
            java.lang.Class r0 = r17.getClass()     // Catch:{ all -> 0x00b2 }
            r2.append(r0)     // Catch:{ all -> 0x00b2 }
            java.lang.String r0 = ") with Adapter("
            r2.append(r0)     // Catch:{ all -> 0x00b2 }
            android.widget.ListAdapter r0 = r7.mAdapter     // Catch:{ all -> 0x00b2 }
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x00b2 }
            r2.append(r0)     // Catch:{ all -> 0x00b2 }
            java.lang.String r0 = ")]"
            r2.append(r0)     // Catch:{ all -> 0x00b2 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x00b2 }
            r1.<init>(r0)     // Catch:{ all -> 0x00b2 }
            throw r1     // Catch:{ all -> 0x00b2 }
        L_0x0228:
            r7.mBlockLayoutRequests = r8     // Catch:{ all -> 0x022d }
            r7.mDataChanged = r8     // Catch:{ all -> 0x022d }
            throw r0     // Catch:{ all -> 0x022d }
        L_0x022d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.layoutChildren():void");
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (this.mAdapter != null && this.mDataSetObserver == null) {
            AdapterDataSetObserver adapterDataSetObserver = new AdapterDataSetObserver(this, 0);
            this.mDataSetObserver = adapterDataSetObserver;
            this.mAdapter.registerDataSetObserver(adapterDataSetObserver);
            this.mDataChanged = true;
            this.mOldItemCount = this.mItemCount;
            this.mItemCount = this.mAdapter.getCount();
        }
        this.mIsAttached = true;
    }

    public int[] onCreateDrawableState(int i) {
        if (this.mIsChildViewEnabled) {
            return super.onCreateDrawableState(i);
        }
        int i2 = AdapterView.ENABLED_STATE_SET[0];
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        int length = onCreateDrawableState.length - 1;
        while (true) {
            if (length >= 0) {
                if (onCreateDrawableState[length] == i2) {
                    break;
                }
                length--;
            } else {
                length = -1;
                break;
            }
        }
        if (length >= 0) {
            System.arraycopy(onCreateDrawableState, length + 1, onCreateDrawableState, length, (onCreateDrawableState.length - length) - 1);
        }
        return onCreateDrawableState;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mRecycler.clear();
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter != null) {
            listAdapter.unregisterDataSetObserver(this.mDataSetObserver);
            this.mDataSetObserver = null;
        }
        PerformClick performClick = this.mPerformClick;
        if (performClick != null) {
            removeCallbacks(performClick);
        }
        Runnable runnable = this.mTouchModeReset;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.mTouchModeReset.run();
        }
        finishSmoothScrolling();
        this.mIsAttached = false;
    }

    public void onFocusChanged(boolean z, int i, Rect rect) {
        ListAdapter listAdapter;
        super.onFocusChanged(z, i, rect);
        if (z && this.mSelectedPosition < 0 && !isInTouchMode()) {
            if (!this.mIsAttached && (listAdapter = this.mAdapter) != null) {
                this.mDataChanged = true;
                this.mOldItemCount = this.mItemCount;
                this.mItemCount = listAdapter.getCount();
            }
            resurrectSelection();
        }
        ListAdapter listAdapter2 = this.mAdapter;
        int i2 = 0;
        int i3 = -1;
        if (!(listAdapter2 == null || !z || rect == null)) {
            rect.offset(getScrollX(), getScrollY());
            if (listAdapter2.getCount() < getChildCount() + this.mFirstPosition) {
                this.mLayoutMode = 0;
                layoutChildren();
            }
            Rect rect2 = this.mTempRect;
            int childCount = getChildCount();
            int i4 = this.mFirstPosition;
            int i5 = Integer.MAX_VALUE;
            int i6 = -1;
            int i7 = 0;
            while (i2 < childCount) {
                if (listAdapter2.isEnabled(i4 + i2)) {
                    View childAt = getChildAt(i2);
                    childAt.getDrawingRect(rect2);
                    offsetDescendantRectToMyCoords(childAt, rect2);
                    int distance = getDistance(rect, rect2, i);
                    if (distance < i5) {
                        i7 = getChildStartEdge(childAt);
                        i6 = i2;
                        i5 = distance;
                    }
                }
                i2++;
            }
            i2 = i7;
            i3 = i6;
        }
        if (i3 >= 0) {
            setSelectionFromOffset(this.mFirstPosition + i3, i2);
        } else {
            requestLayout();
        }
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(TwoWayView.class.getName());
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TwoWayView.class.getName());
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS((Object) accessibilityNodeInfo);
        if (isEnabled()) {
            if (getFirstVisiblePosition() > 0) {
                r7n8df4ovs.HISPj7KHQ7(8192);
            }
            if (getLastVisiblePosition() < getCount() - 1) {
                r7n8df4ovs.HISPj7KHQ7(4096);
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mIsAttached && this.mAdapter != null) {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.mTouchMode == 0) {
                            initVelocityTrackerIfNotExists();
                            this.mVelocityTracker.addMovement(motionEvent);
                            int findPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                            if (findPointerIndex < 0) {
                                Log.e(LOGTAG, "onInterceptTouchEvent could not find pointer with id " + this.mActivePointerId + " - did TwoWayView receive an inconsistent event stream?");
                                return false;
                            }
                            float y = ((this.mIsVertical ? motionEvent.getY(findPointerIndex) : motionEvent.getX(findPointerIndex)) - this.mLastTouchPos) + this.mTouchRemainderPos;
                            int i = (int) y;
                            this.mTouchRemainderPos = y - ((float) i);
                            if (maybeStartScrolling(i)) {
                                return true;
                            }
                        }
                        return false;
                    } else if (action != 3) {
                        return false;
                    }
                }
                this.mActivePointerId = -1;
                this.mTouchMode = -1;
                recycleVelocityTracker();
                reportScrollStateChange(0);
                return false;
            }
            initOrResetVelocityTracker();
            this.mVelocityTracker.addMovement(motionEvent);
            this.mScroller.abortAnimation();
            PositionScroller positionScroller = this.mPositionScroller;
            if (positionScroller != null) {
                positionScroller.stop();
            }
            float x = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (this.mIsVertical) {
                x = y2;
            }
            this.mLastTouchPos = x;
            int findMotionRowOrColumn = findMotionRowOrColumn((int) x);
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mTouchRemainderPos = 0.0f;
            if (this.mTouchMode == 4) {
                return true;
            }
            if (findMotionRowOrColumn >= 0) {
                this.mMotionPosition = findMotionRowOrColumn;
                this.mTouchMode = 0;
            }
        }
        return false;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return handleKeyEvent(i, 1, keyEvent);
    }

    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return handleKeyEvent(i, i2, keyEvent);
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return handleKeyEvent(i, 1, keyEvent);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mInLayout = true;
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                getChildAt(i5).forceLayout();
            }
            this.mRecycler.markChildrenDirty();
        }
        layoutChildren();
        this.mInLayout = false;
        int paddingLeft = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
        int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        C1583BsUTWEAMAI bsUTWEAMAI = this.mStartEdge;
        if (bsUTWEAMAI != null && this.mEndEdge != null) {
            if (this.mIsVertical) {
                bsUTWEAMAI.OyIbF7L6XB(paddingLeft, paddingTop);
                this.mEndEdge.OyIbF7L6XB(paddingLeft, paddingTop);
                return;
            }
            bsUTWEAMAI.OyIbF7L6XB(paddingTop, paddingLeft);
            this.mEndEdge.OyIbF7L6XB(paddingTop, paddingLeft);
        }
    }

    public void onMeasure(int i, int i2) {
        int i3;
        if (this.mSelector == null) {
            useDefaultSelector();
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ListAdapter listAdapter = this.mAdapter;
        int i4 = 0;
        int count = listAdapter == null ? 0 : listAdapter.getCount();
        this.mItemCount = count;
        if (count <= 0 || !(mode == 0 || mode2 == 0)) {
            i3 = 0;
        } else {
            View obtainView = obtainView(0, this.mIsScrap);
            measureScrapChild(obtainView, 0, this.mIsVertical ? i : i2);
            i4 = obtainView.getMeasuredWidth();
            i3 = obtainView.getMeasuredHeight();
            if (recycleOnMeasure()) {
                this.mRecycler.addScrapView(obtainView, -1);
            }
        }
        if (mode == 0) {
            size = getPaddingRight() + getPaddingLeft() + i4;
            if (this.mIsVertical) {
                size += getVerticalScrollbarWidth();
            }
        }
        int i5 = size;
        if (mode2 == 0) {
            size2 = getPaddingBottom() + getPaddingTop() + i3;
            if (!this.mIsVertical) {
                size2 += getHorizontalScrollbarHeight();
            }
        }
        int i6 = size2;
        if (this.mIsVertical && mode2 == Integer.MIN_VALUE) {
            i6 = measureHeightOfChildren(i, 0, -1, i6, -1);
        }
        int i7 = i6;
        if (!this.mIsVertical && mode == Integer.MIN_VALUE) {
            i5 = measureWidthOfChildren(i2, 0, -1, i5, -1);
        }
        setMeasuredDimension(i5, i7);
    }

    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        boolean z3 = this.mIsVertical;
        if (z3 && this.mOverScroll != i2) {
            onScrollChanged(getScrollX(), i2, getScrollX(), this.mOverScroll);
            this.mOverScroll = i2;
        } else if (!z3 && this.mOverScroll != i) {
            onScrollChanged(i, getScrollY(), this.mOverScroll, getScrollY());
            this.mOverScroll = i;
        } else {
            return;
        }
        invalidate();
        awakenScrollbarsInternal();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mDataChanged = true;
        this.mSyncSize = (long) savedState.size;
        long j = savedState.selectedId;
        if (j >= 0) {
            this.mNeedSync = true;
            this.mPendingSync = savedState;
            this.mSyncRowId = j;
            this.mSyncPosition = savedState.position;
            this.mSpecificStart = savedState.viewStart;
            this.mSyncMode = 0;
        } else if (savedState.firstId >= 0) {
            setSelectedPositionInt(-1);
            setNextSelectedPositionInt(-1);
            this.mSelectorPosition = -1;
            this.mNeedSync = true;
            this.mPendingSync = savedState;
            this.mSyncRowId = savedState.firstId;
            this.mSyncPosition = savedState.position;
            this.mSpecificStart = savedState.viewStart;
            this.mSyncMode = 1;
        }
        SparseBooleanArray sparseBooleanArray = savedState.checkState;
        if (sparseBooleanArray != null) {
            this.mCheckStates = sparseBooleanArray;
        }
        C0795SJowARcXwM sJowARcXwM = savedState.checkIdState;
        if (sJowARcXwM != null) {
            this.mCheckedIdStates = sJowARcXwM;
        }
        this.mCheckedItemCount = savedState.checkedItemCount;
        requestLayout();
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSync;
        if (savedState2 != null) {
            savedState.selectedId = savedState2.selectedId;
            savedState.firstId = savedState2.firstId;
            savedState.viewStart = savedState2.viewStart;
            savedState.position = savedState2.position;
            savedState.size = savedState2.size;
            return savedState;
        }
        boolean z = getChildCount() > 0 && this.mItemCount > 0;
        long selectedItemId = getSelectedItemId();
        savedState.selectedId = selectedItemId;
        savedState.size = getSize();
        if (selectedItemId >= 0) {
            savedState.viewStart = this.mSelectedStart;
            savedState.position = getSelectedItemPosition();
            savedState.firstId = -1;
        } else if (!z || this.mFirstPosition <= 0) {
            savedState.viewStart = 0;
            savedState.firstId = -1;
            savedState.position = 0;
        } else {
            savedState.viewStart = getChildStartEdge(getChildAt(0));
            int i = this.mFirstPosition;
            int i2 = this.mItemCount;
            if (i >= i2) {
                i = i2 - 1;
            }
            savedState.position = i;
            savedState.firstId = this.mAdapter.getItemId(i);
        }
        if (this.mCheckStates != null) {
            savedState.checkState = cloneCheckStates();
        }
        if (this.mCheckedIdStates != null) {
            C0795SJowARcXwM sJowARcXwM = new C0795SJowARcXwM();
            int OyIbF7L6XB = this.mCheckedIdStates.OyIbF7L6XB();
            for (int i3 = 0; i3 < OyIbF7L6XB; i3++) {
                sJowARcXwM.cWbN6pumKk(this.mCheckedIdStates.R7N8DF4OVS(i3), (Integer) this.mCheckedIdStates.OooO00o(i3));
            }
            savedState.checkIdState = sJowARcXwM;
        }
        savedState.checkedItemCount = this.mCheckedItemCount;
        return savedState;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        if (r2 != 3) goto L_0x02c3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            boolean r2 = r20.isEnabled()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L_0x001b
            boolean r1 = r20.isClickable()
            if (r1 != 0) goto L_0x001a
            boolean r1 = r20.isLongClickable()
            if (r1 == 0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r3 = r4
        L_0x001a:
            return r3
        L_0x001b:
            boolean r2 = r0.mIsAttached
            if (r2 == 0) goto L_0x02cb
            android.widget.ListAdapter r2 = r0.mAdapter
            if (r2 != 0) goto L_0x0025
            goto L_0x02cb
        L_0x0025:
            r20.initVelocityTrackerIfNotExists()
            android.view.VelocityTracker r2 = r0.mVelocityTracker
            r2.addMovement(r1)
            int r2 = r21.getAction()
            r2 = r2 & 255(0xff, float:3.57E-43)
            r5 = 4
            r6 = 0
            r7 = 3
            if (r2 == 0) goto L_0x0267
            r8 = 5
            r9 = 2
            r10 = -1
            if (r2 == r3) goto L_0x00ce
            if (r2 == r9) goto L_0x0043
            if (r2 == r7) goto L_0x009c
            goto L_0x02c3
        L_0x0043:
            int r2 = r0.mActivePointerId
            int r2 = r1.findPointerIndex(r2)
            if (r2 >= 0) goto L_0x0066
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onInterceptTouchEvent could not find pointer with id "
            r1.<init>(r2)
            int r2 = r0.mActivePointerId
            r1.append(r2)
            java.lang.String r2 = " - did TwoWayView receive an inconsistent event stream?"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "TwoWayView"
            android.util.Log.e(r2, r1)
            return r4
        L_0x0066:
            boolean r5 = r0.mIsVertical
            if (r5 == 0) goto L_0x006f
            float r1 = r1.getY(r2)
            goto L_0x0073
        L_0x006f:
            float r1 = r1.getX(r2)
        L_0x0073:
            boolean r2 = r0.mDataChanged
            if (r2 == 0) goto L_0x007a
            r20.layoutChildren()
        L_0x007a:
            float r2 = r0.mLastTouchPos
            float r2 = r1 - r2
            float r5 = r0.mTouchRemainderPos
            float r2 = r2 + r5
            int r5 = (int) r2
            float r6 = (float) r5
            float r2 = r2 - r6
            r0.mTouchRemainderPos = r2
            int r2 = r0.mTouchMode
            if (r2 == 0) goto L_0x0099
            if (r2 == r3) goto L_0x0099
            if (r2 == r9) goto L_0x0099
            if (r2 == r7) goto L_0x0093
            if (r2 == r8) goto L_0x0093
            goto L_0x009c
        L_0x0093:
            r0.mLastTouchPos = r1
            r0.maybeScroll(r5)
            goto L_0x009c
        L_0x0099:
            r0.maybeStartScrolling(r5)
        L_0x009c:
            r20.cancelCheckForTap()
            r0.mTouchMode = r10
            r0.reportScrollStateChange(r4)
            r0.setPressed(r4)
            int r1 = r0.mMotionPosition
            int r2 = r0.mFirstPosition
            int r1 = r1 - r2
            android.view.View r1 = r0.getChildAt(r1)
            if (r1 == 0) goto L_0x00b5
            r1.setPressed(r4)
        L_0x00b5:
            oOOO0O0O.o000o00O.BsUTWEAMAI r1 = r0.mStartEdge
            if (r1 == 0) goto L_0x00c9
            oOOO0O0O.o000o00O.BsUTWEAMAI r2 = r0.mEndEdge
            if (r2 == 0) goto L_0x00c9
            boolean r1 = r1.SJowARcXwM()
            oOOO0O0O.o000o00O.BsUTWEAMAI r2 = r0.mEndEdge
            boolean r2 = r2.SJowARcXwM()
            r4 = r1 | r2
        L_0x00c9:
            r20.recycleVelocityTracker()
            goto L_0x02c3
        L_0x00ce:
            int r2 = r0.mTouchMode
            if (r2 == 0) goto L_0x0164
            if (r2 == r3) goto L_0x0164
            if (r2 == r9) goto L_0x0164
            if (r2 == r7) goto L_0x00e3
            if (r2 == r8) goto L_0x00dc
            goto L_0x0244
        L_0x00dc:
            r0.mTouchMode = r10
            r0.reportScrollStateChange(r4)
            goto L_0x0244
        L_0x00e3:
            boolean r1 = r20.contentFits()
            if (r1 != 0) goto L_0x015d
            android.view.VelocityTracker r1 = r0.mVelocityTracker
            int r2 = r0.mMaximumVelocity
            float r2 = (float) r2
            r7 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r7, r2)
            boolean r1 = r0.mIsVertical
            if (r1 == 0) goto L_0x0102
            android.view.VelocityTracker r1 = r0.mVelocityTracker
            int r2 = r0.mActivePointerId
            int r7 = oOOO0O0O.o000Oooo.Oooo0.HISPj7KHQ7
            float r1 = r1.getYVelocity(r2)
            goto L_0x010c
        L_0x0102:
            android.view.VelocityTracker r1 = r0.mVelocityTracker
            int r2 = r0.mActivePointerId
            int r7 = oOOO0O0O.o000Oooo.Oooo0.HISPj7KHQ7
            float r1 = r1.getXVelocity(r2)
        L_0x010c:
            float r2 = java.lang.Math.abs(r1)
            int r7 = r0.mFlingVelocity
            float r7 = (float) r7
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 < 0) goto L_0x0156
            r0.mTouchMode = r5
            r0.reportScrollStateChange(r9)
            android.widget.Scroller r11 = r0.mScroller
            boolean r2 = r0.mIsVertical
            if (r2 == 0) goto L_0x0124
            r5 = r6
            goto L_0x0125
        L_0x0124:
            r5 = r1
        L_0x0125:
            int r14 = (int) r5
            if (r2 == 0) goto L_0x0129
            goto L_0x012a
        L_0x0129:
            r1 = r6
        L_0x012a:
            int r15 = (int) r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == 0) goto L_0x0132
            r16 = r4
            goto L_0x0134
        L_0x0132:
            r16 = r1
        L_0x0134:
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == 0) goto L_0x013c
            r17 = r4
            goto L_0x013e
        L_0x013c:
            r17 = r5
        L_0x013e:
            if (r2 == 0) goto L_0x0143
            r18 = r1
            goto L_0x0145
        L_0x0143:
            r18 = r4
        L_0x0145:
            if (r2 == 0) goto L_0x014a
            r19 = r5
            goto L_0x014c
        L_0x014a:
            r19 = r4
        L_0x014c:
            r12 = 0
            r13 = 0
            r11.fling(r12, r13, r14, r15, r16, r17, r18, r19)
            r0.mLastTouchPos = r6
            r1 = r3
            goto L_0x0245
        L_0x0156:
            r0.mTouchMode = r10
            r0.reportScrollStateChange(r4)
            goto L_0x0244
        L_0x015d:
            r0.mTouchMode = r10
            r0.reportScrollStateChange(r4)
            goto L_0x0244
        L_0x0164:
            int r2 = r0.mMotionPosition
            int r5 = r0.mFirstPosition
            int r5 = r2 - r5
            android.view.View r5 = r0.getChildAt(r5)
            float r6 = r21.getX()
            float r1 = r21.getY()
            boolean r7 = r0.mIsVertical
            if (r7 == 0) goto L_0x0195
            int r1 = r20.getPaddingLeft()
            float r1 = (float) r1
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0193
            int r1 = r20.getWidth()
            int r7 = r20.getPaddingRight()
            int r1 = r1 - r7
            float r1 = (float) r1
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x0193
        L_0x0191:
            r1 = r3
            goto L_0x01ad
        L_0x0193:
            r1 = r4
            goto L_0x01ad
        L_0x0195:
            int r6 = r20.getPaddingTop()
            float r6 = (float) r6
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x0193
            int r6 = r20.getHeight()
            int r7 = r20.getPaddingBottom()
            int r6 = r6 - r7
            float r6 = (float) r6
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 >= 0) goto L_0x0193
            goto L_0x0191
        L_0x01ad:
            if (r5 == 0) goto L_0x023c
            boolean r6 = r5.hasFocusable()
            if (r6 != 0) goto L_0x023c
            if (r1 == 0) goto L_0x023c
            int r1 = r0.mTouchMode
            if (r1 == 0) goto L_0x01be
            r5.setPressed(r4)
        L_0x01be:
            com.artifex.mupdfdemo.TwoWayView$PerformClick r1 = r0.mPerformClick
            if (r1 != 0) goto L_0x01c9
            com.artifex.mupdfdemo.TwoWayView$PerformClick r1 = new com.artifex.mupdfdemo.TwoWayView$PerformClick
            r1.<init>(r0, r4)
            r0.mPerformClick = r1
        L_0x01c9:
            com.artifex.mupdfdemo.TwoWayView$PerformClick r1 = r0.mPerformClick
            r1.mClickMotionPosition = r2
            r1.rememberWindowAttachCount()
            r0.mResurrectToPosition = r2
            int r6 = r0.mTouchMode
            if (r6 == 0) goto L_0x01e9
            if (r6 != r3) goto L_0x01d9
            goto L_0x01e9
        L_0x01d9:
            boolean r5 = r0.mDataChanged
            if (r5 != 0) goto L_0x023c
            android.widget.ListAdapter r5 = r0.mAdapter
            boolean r2 = r5.isEnabled(r2)
            if (r2 == 0) goto L_0x023c
            r1.run()
            goto L_0x023c
        L_0x01e9:
            if (r6 != 0) goto L_0x01ef
            r20.cancelCheckForTap()
            goto L_0x01f2
        L_0x01ef:
            r20.cancelCheckForLongPress()
        L_0x01f2:
            r0.mLayoutMode = r4
            boolean r6 = r0.mDataChanged
            if (r6 != 0) goto L_0x0237
            android.widget.ListAdapter r6 = r0.mAdapter
            boolean r2 = r6.isEnabled(r2)
            if (r2 == 0) goto L_0x0237
            r0.mTouchMode = r3
            r0.setPressed(r3)
            int r2 = r0.mMotionPosition
            r0.positionSelector(r2, r5)
            r5.setPressed(r3)
            android.graphics.drawable.Drawable r2 = r0.mSelector
            if (r2 == 0) goto L_0x0220
            android.graphics.drawable.Drawable r2 = r2.getCurrent()
            if (r2 == 0) goto L_0x0220
            boolean r6 = r2 instanceof android.graphics.drawable.TransitionDrawable
            if (r6 == 0) goto L_0x0220
            android.graphics.drawable.TransitionDrawable r2 = (android.graphics.drawable.TransitionDrawable) r2
            r2.resetTransition()
        L_0x0220:
            java.lang.Runnable r2 = r0.mTouchModeReset
            if (r2 == 0) goto L_0x0227
            r0.removeCallbacks(r2)
        L_0x0227:
            com.artifex.mupdfdemo.TwoWayView$1 r2 = new com.artifex.mupdfdemo.TwoWayView$1
            r2.<init>(r5, r1)
            r0.mTouchModeReset = r2
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            long r5 = (long) r1
            r0.postDelayed(r2, r5)
            goto L_0x023c
        L_0x0237:
            r0.mTouchMode = r10
            r20.updateSelectorState()
        L_0x023c:
            r0.mTouchMode = r10
            r20.finishSmoothScrolling()
            r20.updateSelectorState()
        L_0x0244:
            r1 = r4
        L_0x0245:
            r20.cancelCheckForTap()
            r20.cancelCheckForLongPress()
            r0.setPressed(r4)
            oOOO0O0O.o000o00O.BsUTWEAMAI r2 = r0.mStartEdge
            if (r2 == 0) goto L_0x0262
            oOOO0O0O.o000o00O.BsUTWEAMAI r4 = r0.mEndEdge
            if (r4 == 0) goto L_0x0262
            boolean r2 = r2.SJowARcXwM()
            oOOO0O0O.o000o00O.BsUTWEAMAI r4 = r0.mEndEdge
            boolean r4 = r4.SJowARcXwM()
            r2 = r2 | r4
            r1 = r1 | r2
        L_0x0262:
            r4 = r1
            r20.recycleVelocityTracker()
            goto L_0x02c3
        L_0x0267:
            boolean r2 = r0.mDataChanged
            if (r2 != 0) goto L_0x02c3
            android.view.VelocityTracker r2 = r0.mVelocityTracker
            r2.clear()
            android.widget.Scroller r2 = r0.mScroller
            r2.abortAnimation()
            com.artifex.mupdfdemo.TwoWayView$PositionScroller r2 = r0.mPositionScroller
            if (r2 == 0) goto L_0x027c
            r2.stop()
        L_0x027c:
            float r2 = r21.getX()
            float r8 = r21.getY()
            boolean r9 = r0.mIsVertical
            if (r9 == 0) goto L_0x028a
            r9 = r8
            goto L_0x028b
        L_0x028a:
            r9 = r2
        L_0x028b:
            r0.mLastTouchPos = r9
            int r2 = (int) r2
            int r8 = (int) r8
            int r2 = r0.pointToPosition(r2, r8)
            int r1 = r1.getPointerId(r4)
            r0.mActivePointerId = r1
            r0.mTouchRemainderPos = r6
            boolean r1 = r0.mDataChanged
            if (r1 != 0) goto L_0x02c3
            int r1 = r0.mTouchMode
            if (r1 != r5) goto L_0x02b0
            r0.mTouchMode = r7
            r0.reportScrollStateChange(r3)
            float r1 = r0.mLastTouchPos
            int r1 = (int) r1
            int r2 = r0.findMotionRowOrColumn(r1)
            goto L_0x02c1
        L_0x02b0:
            int r1 = r0.mMotionPosition
            if (r1 < 0) goto L_0x02c1
            android.widget.ListAdapter r5 = r0.mAdapter
            boolean r1 = r5.isEnabled(r1)
            if (r1 == 0) goto L_0x02c1
            r0.mTouchMode = r4
            r20.triggerCheckForTap()
        L_0x02c1:
            r0.mMotionPosition = r2
        L_0x02c3:
            if (r4 == 0) goto L_0x02ca
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r20.postInvalidateOnAnimation()
        L_0x02ca:
            return r3
        L_0x02cb:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void onTouchModeChanged(boolean z) {
        if (z) {
            hideSelector();
            if (getWidth() > 0 && getHeight() > 0 && getChildCount() > 0) {
                layoutChildren();
            }
            updateSelectorState();
        } else if (this.mTouchMode == 5) {
            finishSmoothScrolling();
            if (this.mOverScroll != 0) {
                this.mOverScroll = 0;
                finishEdgeGlows();
                invalidate();
            }
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        boolean z2 = !isInTouchMode();
        if (!z) {
            if (!this.mScroller.isFinished()) {
                finishSmoothScrolling();
                if (this.mOverScroll != 0) {
                    this.mOverScroll = 0;
                    finishEdgeGlows();
                    invalidate();
                }
            }
            if (z2) {
                this.mResurrectToPosition = this.mSelectedPosition;
            }
        } else {
            int i = this.mLastTouchMode;
            if (!(z2 == i || i == -1)) {
                if (z2) {
                    resurrectSelection();
                } else {
                    hideSelector();
                    this.mLayoutMode = 0;
                    layoutChildren();
                }
            }
        }
        this.mLastTouchMode = z2 ? 1 : 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0077 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean pageScroll(int r5) {
        /*
            r4 = this;
            r4.forceValidFocusDirection(r5)
            r0 = 33
            r1 = 1
            r2 = 0
            if (r5 == r0) goto L_0x002b
            r0 = 17
            if (r5 != r0) goto L_0x000e
            goto L_0x002b
        L_0x000e:
            r0 = 130(0x82, float:1.82E-43)
            if (r5 == r0) goto L_0x001a
            r0 = 66
            if (r5 != r0) goto L_0x0017
            goto L_0x001a
        L_0x0017:
            r5 = -1
        L_0x0018:
            r0 = r2
            goto L_0x0038
        L_0x001a:
            int r5 = r4.mItemCount
            int r5 = r5 - r1
            int r0 = r4.mSelectedPosition
            int r3 = r4.getChildCount()
            int r3 = r3 + r0
            int r3 = r3 - r1
            int r5 = java.lang.Math.min(r5, r3)
            r0 = r1
            goto L_0x0038
        L_0x002b:
            int r5 = r4.mSelectedPosition
            int r0 = r4.getChildCount()
            int r5 = r5 - r0
            int r5 = r5 - r1
            int r5 = java.lang.Math.max(r2, r5)
            goto L_0x0018
        L_0x0038:
            if (r5 < 0) goto L_0x0077
            int r5 = r4.lookForSelectablePosition(r5, r0)
            if (r5 >= 0) goto L_0x0041
            goto L_0x0077
        L_0x0041:
            r2 = 4
            r4.mLayoutMode = r2
            int r2 = r4.getStartEdge()
            int r3 = r4.getFadingEdgeLength()
            int r2 = r2 + r3
            r4.mSpecificStart = r2
            if (r0 == 0) goto L_0x005d
            int r2 = r4.mItemCount
            int r3 = r4.getChildCount()
            int r2 = r2 - r3
            if (r5 <= r2) goto L_0x005d
            r2 = 3
            r4.mLayoutMode = r2
        L_0x005d:
            if (r0 != 0) goto L_0x0067
            int r0 = r4.getChildCount()
            if (r5 >= r0) goto L_0x0067
            r4.mLayoutMode = r1
        L_0x0067:
            r4.setSelectionInt(r5)
            r4.invokeOnItemScrollListener()
            boolean r5 = r4.awakenScrollbarsInternal()
            if (r5 != 0) goto L_0x0076
            r4.invalidate()
        L_0x0076:
            return r1
        L_0x0077:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.pageScroll(int):boolean");
    }

    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (i != 4096) {
            if (i != 8192 || !isEnabled() || this.mFirstPosition <= 0) {
                return false;
            }
            scrollListItemsBy(-getAvailableSize());
            return true;
        } else if (!isEnabled() || getLastVisiblePosition() >= getCount() - 1) {
            return false;
        } else {
            scrollListItemsBy(getAvailableSize());
            return true;
        }
    }

    public void performAccessibilityActionsOnSelected() {
        if (getSelectedItemPosition() >= 0) {
            sendAccessibilityEvent(4);
        }
    }

    public boolean performItemClick(View view, int i, long j) {
        ChoiceMode choiceMode = this.mChoiceMode;
        if (choiceMode == ChoiceMode.MULTIPLE) {
            boolean z = !this.mCheckStates.get(i, false);
            this.mCheckStates.put(i, z);
            if (this.mCheckedIdStates != null && this.mAdapter.hasStableIds()) {
                if (z) {
                    this.mCheckedIdStates.cWbN6pumKk(this.mAdapter.getItemId(i), Integer.valueOf(i));
                } else {
                    this.mCheckedIdStates.eyd3OXAZgV(this.mAdapter.getItemId(i));
                }
            }
            if (z) {
                this.mCheckedItemCount++;
            } else {
                this.mCheckedItemCount--;
            }
        } else {
            if (choiceMode == ChoiceMode.SINGLE) {
                if (!this.mCheckStates.get(i, false)) {
                    this.mCheckStates.clear();
                    this.mCheckStates.put(i, true);
                    if (this.mCheckedIdStates != null && this.mAdapter.hasStableIds()) {
                        this.mCheckedIdStates.HISPj7KHQ7();
                        this.mCheckedIdStates.cWbN6pumKk(this.mAdapter.getItemId(i), Integer.valueOf(i));
                    }
                    this.mCheckedItemCount = 1;
                } else if (this.mCheckStates.size() == 0 || !this.mCheckStates.valueAt(0)) {
                    this.mCheckedItemCount = 0;
                }
            }
            return super.performItemClick(view, i, j);
        }
        updateOnScreenCheckedViews();
        return super.performItemClick(view, i, j);
    }

    public boolean performLongPress(View view, int i, long j) {
        AdapterView.OnItemLongClickListener onItemLongClickListener = getOnItemLongClickListener();
        boolean onItemLongClick = onItemLongClickListener != null ? onItemLongClickListener.onItemLongClick(this, view, i, j) : false;
        if (!onItemLongClick) {
            this.mContextMenuInfo = createContextMenuInfo(view, i, j);
            onItemLongClick = super.showContextMenuForChild(this);
        }
        if (onItemLongClick) {
            performHapticFeedback(0);
        }
        return onItemLongClick;
    }

    public int pointToPosition(int i, int i2) {
        Rect rect = this.mTouchFrame;
        if (rect == null) {
            rect = new Rect();
            this.mTouchFrame = rect;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                childAt.getHitRect(rect);
                if (rect.contains(i, i2)) {
                    return this.mFirstPosition + childCount;
                }
            }
        }
        return -1;
    }

    public void positionSelector(int i, View view) {
        if (i != -1) {
            this.mSelectorPosition = i;
        }
        this.mSelectorRect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        boolean z = this.mIsChildViewEnabled;
        if (view.isEnabled() != z) {
            this.mIsChildViewEnabled = !z;
            if (getSelectedItemPosition() != -1) {
                refreshDrawableState();
            }
        }
    }

    public boolean recycleOnMeasure() {
        return true;
    }

    public void rememberSyncState() {
        if (getChildCount() != 0) {
            this.mNeedSync = true;
            int i = this.mSelectedPosition;
            if (i >= 0) {
                View childAt = getChildAt(i - this.mFirstPosition);
                this.mSyncRowId = this.mNextSelectedRowId;
                this.mSyncPosition = this.mNextSelectedPosition;
                if (childAt != null) {
                    this.mSpecificStart = getChildStartEdge(childAt);
                }
                this.mSyncMode = 0;
                return;
            }
            View childAt2 = getChildAt(0);
            ListAdapter adapter = getAdapter();
            int i2 = this.mFirstPosition;
            if (i2 < 0 || i2 >= adapter.getCount()) {
                this.mSyncRowId = -1;
            } else {
                this.mSyncRowId = adapter.getItemId(this.mFirstPosition);
            }
            this.mSyncPosition = this.mFirstPosition;
            if (childAt2 != null) {
                this.mSpecificStart = getChildStartEdge(childAt2);
            }
            this.mSyncMode = 1;
        }
    }

    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            recycleVelocityTracker();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void requestLayout() {
        if (!this.mInLayout && !this.mBlockLayoutRequests) {
            super.requestLayout();
        }
    }

    public void resetState() {
        this.mScroller.forceFinished(true);
        removeAllViewsInLayout();
        this.mSelectedStart = 0;
        this.mFirstPosition = 0;
        this.mDataChanged = false;
        this.mNeedSync = false;
        this.mPendingSync = null;
        this.mOldSelectedPosition = -1;
        this.mOldSelectedRowId = Long.MIN_VALUE;
        this.mOverScroll = 0;
        setSelectedPositionInt(-1);
        setNextSelectedPositionInt(-1);
        this.mSelectorPosition = -1;
        this.mSelectorRect.setEmpty();
        invalidate();
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean resurrectSelection() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            r1 = 0
            if (r0 > 0) goto L_0x0008
            return r1
        L_0x0008:
            int r2 = r12.getStartEdge()
            int r3 = r12.getEndEdge()
            int r4 = r12.mFirstPosition
            int r5 = r12.mResurrectToPosition
            r6 = 1
            if (r5 < r4) goto L_0x0042
            int r7 = r4 + r0
            if (r5 >= r7) goto L_0x0042
            int r0 = r5 - r4
            android.view.View r0 = r12.getChildAt(r0)
            int r7 = r12.getChildStartEdge(r0)
            int r8 = r12.getChildEndEdge(r0)
            if (r7 >= r2) goto L_0x0032
            int r0 = r12.getFadingEdgeLength()
            int r7 = r2 + r0
            goto L_0x003f
        L_0x0032:
            if (r8 <= r3) goto L_0x003f
            int r0 = r12.getChildMeasuredSize(r0)
            int r3 = r3 - r0
            int r0 = r12.getFadingEdgeLength()
            int r7 = r3 - r0
        L_0x003f:
            r0 = r6
            goto L_0x009d
        L_0x0042:
            if (r5 >= r4) goto L_0x006a
            r3 = r1
            r5 = r3
        L_0x0046:
            if (r3 < r0) goto L_0x004b
            r7 = r5
            r5 = r4
            goto L_0x003f
        L_0x004b:
            android.view.View r7 = r12.getChildAt(r3)
            int r7 = r12.getChildStartEdge(r7)
            if (r3 != 0) goto L_0x0062
            if (r4 > 0) goto L_0x005c
            if (r7 >= r2) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            r5 = r7
            goto L_0x0062
        L_0x005c:
            int r5 = r12.getFadingEdgeLength()
            int r2 = r2 + r5
            goto L_0x005a
        L_0x0062:
            if (r7 >= r2) goto L_0x0067
            int r3 = r3 + 1
            goto L_0x0046
        L_0x0067:
            int r3 = r3 + r4
            r5 = r3
            goto L_0x003f
        L_0x006a:
            int r2 = r12.mItemCount
            int r5 = r4 + r0
            int r7 = r5 + -1
            int r0 = r0 - r6
            r9 = r0
            r8 = r1
        L_0x0073:
            if (r9 >= 0) goto L_0x0079
            r0 = r1
            r5 = r7
            r7 = r8
            goto L_0x009d
        L_0x0079:
            android.view.View r10 = r12.getChildAt(r9)
            int r11 = r12.getChildStartEdge(r10)
            int r10 = r12.getChildEndEdge(r10)
            if (r9 != r0) goto L_0x0094
            if (r5 < r2) goto L_0x008e
            if (r10 <= r3) goto L_0x008c
            goto L_0x008e
        L_0x008c:
            r8 = r11
            goto L_0x0094
        L_0x008e:
            int r8 = r12.getFadingEdgeLength()
            int r3 = r3 - r8
            goto L_0x008c
        L_0x0094:
            if (r10 <= r3) goto L_0x0099
            int r9 = r9 + -1
            goto L_0x0073
        L_0x0099:
            int r5 = r4 + r9
            r0 = r1
            r7 = r11
        L_0x009d:
            r2 = -1
            r12.mResurrectToPosition = r2
            r12.finishSmoothScrolling()
            r12.mTouchMode = r2
            r12.reportScrollStateChange(r1)
            r12.mSpecificStart = r7
            int r0 = r12.lookForSelectablePosition(r5, r0)
            if (r0 < r4) goto L_0x00c3
            int r3 = r12.getLastVisiblePosition()
            if (r0 > r3) goto L_0x00c3
            r2 = 4
            r12.mLayoutMode = r2
            r12.updateSelectorState()
            r12.setSelectionInt(r0)
            r12.invokeOnItemScrollListener()
            r2 = r0
        L_0x00c3:
            if (r2 < 0) goto L_0x00c6
            r1 = r6
        L_0x00c6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.TwoWayView.resurrectSelection():boolean");
    }

    public boolean resurrectSelectionIfNeeded() {
        if (this.mSelectedPosition >= 0 || !resurrectSelection()) {
            return false;
        }
        updateSelectorState();
        return true;
    }

    public void scrollBy(int i) {
        scrollListItemsBy(-i);
    }

    public void sendAccessibilityEvent(int i) {
        if (i == 4096) {
            int firstVisiblePosition = getFirstVisiblePosition();
            int lastVisiblePosition = getLastVisiblePosition();
            if (this.mLastAccessibilityScrollEventFromIndex != firstVisiblePosition || this.mLastAccessibilityScrollEventToIndex != lastVisiblePosition) {
                this.mLastAccessibilityScrollEventFromIndex = firstVisiblePosition;
                this.mLastAccessibilityScrollEventToIndex = lastVisiblePosition;
            } else {
                return;
            }
        }
        super.sendAccessibilityEvent(i);
    }

    public void setChoiceMode(ChoiceMode choiceMode) {
        ListAdapter listAdapter;
        this.mChoiceMode = choiceMode;
        if (choiceMode != ChoiceMode.NONE) {
            if (this.mCheckStates == null) {
                this.mCheckStates = new SparseBooleanArray();
            }
            if (this.mCheckedIdStates == null && (listAdapter = this.mAdapter) != null && listAdapter.hasStableIds()) {
                this.mCheckedIdStates = new C0795SJowARcXwM();
            }
        }
    }

    public void setDrawSelectorOnTop(boolean z) {
        this.mDrawSelectorOnTop = z;
    }

    public void setEmptyView(View view) {
        super.setEmptyView(view);
        this.mEmptyView = view;
        updateEmptyStatus();
    }

    public void setFocusable(boolean z) {
        ListAdapter adapter = getAdapter();
        boolean z2 = true;
        boolean z3 = adapter == null || adapter.getCount() == 0;
        this.mDesiredFocusableState = z;
        if (!z) {
            this.mDesiredFocusableInTouchModeState = false;
        }
        if (!z || z3) {
            z2 = false;
        }
        super.setFocusable(z2);
    }

    public void setFocusableInTouchMode(boolean z) {
        ListAdapter adapter = getAdapter();
        boolean z2 = true;
        boolean z3 = adapter == null || adapter.getCount() == 0;
        this.mDesiredFocusableInTouchModeState = z;
        if (z) {
            this.mDesiredFocusableState = true;
        }
        if (!z || z3) {
            z2 = false;
        }
        super.setFocusableInTouchMode(z2);
    }

    public void setItemChecked(int i, boolean z) {
        ChoiceMode choiceMode = this.mChoiceMode;
        if (choiceMode != ChoiceMode.NONE) {
            if (choiceMode == ChoiceMode.MULTIPLE) {
                boolean z2 = this.mCheckStates.get(i);
                this.mCheckStates.put(i, z);
                if (this.mCheckedIdStates != null && this.mAdapter.hasStableIds()) {
                    if (z) {
                        this.mCheckedIdStates.cWbN6pumKk(this.mAdapter.getItemId(i), Integer.valueOf(i));
                    } else {
                        this.mCheckedIdStates.eyd3OXAZgV(this.mAdapter.getItemId(i));
                    }
                }
                if (z2 != z) {
                    if (z) {
                        this.mCheckedItemCount++;
                    } else {
                        this.mCheckedItemCount--;
                    }
                }
            } else {
                boolean z3 = this.mCheckedIdStates != null && this.mAdapter.hasStableIds();
                if (z || isItemChecked(i)) {
                    this.mCheckStates.clear();
                    if (z3) {
                        this.mCheckedIdStates.HISPj7KHQ7();
                    }
                }
                if (z) {
                    this.mCheckStates.put(i, true);
                    if (z3) {
                        this.mCheckedIdStates.cWbN6pumKk(this.mAdapter.getItemId(i), Integer.valueOf(i));
                    }
                    this.mCheckedItemCount = 1;
                } else if (this.mCheckStates.size() == 0 || !this.mCheckStates.valueAt(0)) {
                    this.mCheckedItemCount = 0;
                }
            }
            if (!this.mInLayout && !this.mBlockLayoutRequests) {
                this.mDataChanged = true;
                rememberSyncState();
                requestLayout();
            }
        }
    }

    public void setItemMargin(int i) {
        if (this.mItemMargin != i) {
            this.mItemMargin = i;
            requestLayout();
        }
    }

    public void setItemsCanFocus(boolean z) {
        this.mItemsCanFocus = z;
        if (!z) {
            setDescendantFocusability(393216);
        }
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
        invokeOnItemScrollListener();
    }

    public void setOrientation(Orientation orientation) {
        boolean z = orientation == Orientation.VERTICAL;
        if (this.mIsVertical != z) {
            this.mIsVertical = z;
            resetState();
            this.mRecycler.clear();
            requestLayout();
        }
    }

    public void setOverScrollMode(int i) {
        if (i == 2) {
            this.mStartEdge = null;
            this.mEndEdge = null;
        } else if (this.mStartEdge == null) {
            Context context = getContext();
            this.mStartEdge = new C1583BsUTWEAMAI(context);
            this.mEndEdge = new C1583BsUTWEAMAI(context);
        }
        super.setOverScrollMode(i);
    }

    public void setRecyclerListener(RecyclerListener recyclerListener) {
        this.mRecycler.mRecyclerListener = recyclerListener;
    }

    public void setSelection(int i) {
        setSelectionFromOffset(i, 0);
    }

    public void setSelectionFromOffset(int i, int i2) {
        if (this.mAdapter != null) {
            if (!isInTouchMode()) {
                i = lookForSelectablePosition(i);
                if (i >= 0) {
                    setNextSelectedPositionInt(i);
                }
            } else {
                this.mResurrectToPosition = i;
            }
            if (i >= 0) {
                this.mLayoutMode = 4;
                if (this.mIsVertical) {
                    this.mSpecificStart = getPaddingTop() + i2;
                } else {
                    this.mSpecificStart = getPaddingLeft() + i2;
                }
                if (this.mNeedSync) {
                    this.mSyncPosition = i;
                    this.mSyncRowId = this.mAdapter.getItemId(i);
                }
                requestLayout();
            }
        }
    }

    public void setSelector(int i) {
        Resources resources = getResources();
        int i2 = C1447OooO0oO.HISPj7KHQ7;
        setSelector(resources.getDrawable(i, (Resources.Theme) null));
    }

    public boolean showContextMenuForChild(View view) {
        int positionForView = getPositionForView(view);
        boolean z = false;
        if (positionForView >= 0) {
            long itemId = this.mAdapter.getItemId(positionForView);
            AdapterView.OnItemLongClickListener onItemLongClickListener = getOnItemLongClickListener();
            if (onItemLongClickListener != null) {
                z = onItemLongClickListener.onItemLongClick(this, view, positionForView, itemId);
            }
            if (!z) {
                this.mContextMenuInfo = createContextMenuInfo(getChildAt(positionForView - this.mFirstPosition), positionForView, itemId);
                return super.showContextMenuForChild(view);
            }
        }
        return z;
    }

    public void smoothScrollBy(int i, int i2) {
        int i3 = this.mFirstPosition;
        int childCount = getChildCount();
        int i4 = i3 + childCount;
        int startEdge = getStartEdge();
        int endEdge = getEndEdge();
        if (!(i == 0 || this.mItemCount == 0 || childCount == 0)) {
            int i5 = 0;
            if (!((i3 == 0 && getChildStartEdge(getChildAt(0)) == startEdge && i < 0) || (i4 == this.mItemCount && getChildEndEdge(getChildAt(childCount - 1)) == endEdge && i > 0))) {
                Scroller scroller = this.mScroller;
                boolean z = this.mIsVertical;
                int i6 = z ? 0 : -i;
                if (z) {
                    i5 = -i;
                }
                scroller.startScroll(0, 0, i6, i5, i2);
                this.mLastTouchPos = 0.0f;
                this.mTouchMode = 4;
                reportScrollStateChange(2);
                int i7 = C1550OoooOo0.HISPj7KHQ7;
                postInvalidateOnAnimation();
                return;
            }
        }
        finishSmoothScrolling();
    }

    public void smoothScrollToPosition(int i) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = new PositionScroller();
        }
        this.mPositionScroller.start(i);
    }

    public void smoothScrollToPositionFromOffset(int i, int i2, int i3) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = new PositionScroller();
        }
        this.mPositionScroller.startWithOffset(i, i2, i3);
    }

    public void triggerCheckForLongPress() {
        if (this.mPendingCheckForLongPress == null) {
            this.mPendingCheckForLongPress = new CheckForLongPress(this, 0);
        }
        this.mPendingCheckForLongPress.rememberWindowAttachCount();
        postDelayed(this.mPendingCheckForLongPress, (long) ViewConfiguration.getLongPressTimeout());
    }

    public TwoWayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int lookForSelectablePosition(int i, boolean z) {
        int i2;
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter != null && !isInTouchMode()) {
            int i3 = this.mItemCount;
            if (!this.mAreAllItemsSelectable) {
                if (z) {
                    i2 = Math.max(0, i);
                    while (i2 < i3 && !listAdapter.isEnabled(i2)) {
                        i2++;
                    }
                } else {
                    int min = Math.min(i, i3 - 1);
                    while (i2 >= 0 && !listAdapter.isEnabled(i2)) {
                        min = i2 - 1;
                    }
                }
                if (i2 < 0 || i2 >= i3) {
                    return -1;
                }
                return i2;
            } else if (i < 0 || i >= i3) {
                return -1;
            } else {
                return i;
            }
        }
        return -1;
    }

    private void measureChild(View view, LayoutParams layoutParams) {
        view.measure(getChildWidthMeasureSpec(layoutParams), getChildHeightMeasureSpec(layoutParams));
    }

    public LayoutParams generateDefaultLayoutParams() {
        if (this.mIsVertical) {
            return new LayoutParams(-1, -2);
        }
        return new LayoutParams(-2, -1);
    }

    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ListAdapter getAdapter() {
        return this.mAdapter;
    }

    public void setAdapter(ListAdapter listAdapter) {
        AdapterDataSetObserver adapterDataSetObserver;
        ListAdapter listAdapter2 = this.mAdapter;
        if (!(listAdapter2 == null || (adapterDataSetObserver = this.mDataSetObserver) == null)) {
            listAdapter2.unregisterDataSetObserver(adapterDataSetObserver);
        }
        resetState();
        this.mRecycler.clear();
        this.mAdapter = listAdapter;
        this.mDataChanged = true;
        this.mOldSelectedPosition = -1;
        this.mOldSelectedRowId = Long.MIN_VALUE;
        SparseBooleanArray sparseBooleanArray = this.mCheckStates;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.clear();
        }
        C0795SJowARcXwM sJowARcXwM = this.mCheckedIdStates;
        if (sJowARcXwM != null) {
            sJowARcXwM.HISPj7KHQ7();
        }
        if (this.mAdapter != null) {
            this.mOldItemCount = this.mItemCount;
            this.mItemCount = listAdapter.getCount();
            AdapterDataSetObserver adapterDataSetObserver2 = new AdapterDataSetObserver(this, 0);
            this.mDataSetObserver = adapterDataSetObserver2;
            this.mAdapter.registerDataSetObserver(adapterDataSetObserver2);
            this.mRecycler.setViewTypeCount(listAdapter.getViewTypeCount());
            this.mHasStableIds = listAdapter.hasStableIds();
            this.mAreAllItemsSelectable = listAdapter.areAllItemsEnabled();
            if (this.mChoiceMode != ChoiceMode.NONE && this.mHasStableIds && this.mCheckedIdStates == null) {
                this.mCheckedIdStates = new C0795SJowARcXwM();
            }
            int lookForSelectablePosition = lookForSelectablePosition(0);
            setSelectedPositionInt(lookForSelectablePosition);
            setNextSelectedPositionInt(lookForSelectablePosition);
            if (this.mItemCount == 0) {
                checkSelectionChanged();
            }
        } else {
            this.mItemCount = 0;
            this.mHasStableIds = false;
            this.mAreAllItemsSelectable = true;
            checkSelectionChanged();
        }
        checkFocus();
        requestLayout();
    }

    public TwoWayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsScrap = new boolean[1];
        this.mContext = context;
        this.mLayoutMode = 0;
        this.mTouchMode = -1;
        this.mLastTouchMode = -1;
        this.mLastScrollState = 0;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mOverscrollDistance = getScaledOverscrollDistance(viewConfiguration);
        this.mScroller = new Scroller(context);
        this.mIsVertical = true;
        this.mTempRect = new Rect();
        this.mArrowScrollFocusResult = new ArrowScrollFocusResult(0);
        this.mSelectorPosition = -1;
        this.mSelectorRect = new Rect();
        this.mResurrectToPosition = -1;
        this.mNextSelectedPosition = -1;
        this.mNextSelectedRowId = Long.MIN_VALUE;
        this.mSelectedPosition = -1;
        this.mSelectedRowId = Long.MIN_VALUE;
        this.mOldSelectedPosition = -1;
        this.mOldSelectedRowId = Long.MIN_VALUE;
        this.mChoiceMode = ChoiceMode.NONE;
        this.mRecycler = new RecycleBin();
        this.mAreAllItemsSelectable = true;
        setClickable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setAlwaysDrawnWithCacheEnabled(false);
        setWillNotDraw(false);
        setClipToPadding(false);
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        setOverScrollMode(1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.OooO0O0, i, 0);
        this.mDrawSelectorOnTop = obtainStyledAttributes.getBoolean(36, false);
        Drawable drawable = obtainStyledAttributes.getDrawable(35);
        if (drawable != null) {
            setSelector(drawable);
        }
        int i3 = obtainStyledAttributes.getInt(8, -1);
        if (i3 >= 0) {
            setOrientation(Orientation.values()[i3]);
        }
        int i4 = obtainStyledAttributes.getInt(37, -1);
        if (i4 >= 0) {
            setChoiceMode(ChoiceMode.values()[i4]);
        }
        obtainStyledAttributes.recycle();
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setSelector(Drawable drawable) {
        Drawable drawable2 = this.mSelector;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.mSelector);
        }
        this.mSelector = drawable;
        drawable.getPadding(new Rect());
        drawable.setCallback(this);
        updateSelectorState();
    }

    public void smoothScrollToPosition(int i, int i2) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = new PositionScroller();
        }
        this.mPositionScroller.start(i, i2);
    }

    public void smoothScrollToPositionFromOffset(int i, int i2) {
        if (this.mPositionScroller == null) {
            this.mPositionScroller = new PositionScroller();
        }
        this.mPositionScroller.startWithOffset(i, i2);
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        boolean forceAdd;
        long id = -1;
        int scrappedFromPosition;
        int viewType;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            if (this.width == -1) {
                Log.w(TwoWayView.LOGTAG, "Constructing LayoutParams with width FILL_PARENT does not make much sense as the view might change orientation. Falling back to WRAP_CONTENT");
                this.width = -2;
            }
            if (this.height == -1) {
                Log.w(TwoWayView.LOGTAG, "Constructing LayoutParams with height FILL_PARENT does not make much sense as the view might change orientation. Falling back to WRAP_CONTENT");
                this.height = -2;
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            if (this.width == -1) {
                Log.w(TwoWayView.LOGTAG, "Inflation setting LayoutParams width to MATCH_PARENT - does not make much sense as the view might change orientation. Falling back to WRAP_CONTENT");
                this.width = -1;
            }
            if (this.height == -1) {
                Log.w(TwoWayView.LOGTAG, "Inflation setting LayoutParams height to MATCH_PARENT - does not make much sense as the view might change orientation. Falling back to WRAP_CONTENT");
                this.height = -2;
            }
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (this.width == -1) {
                Log.w(TwoWayView.LOGTAG, "Constructing LayoutParams with width MATCH_PARENT - does not make much sense as the view might change orientation. Falling back to WRAP_CONTENT");
                this.width = -2;
            }
            if (this.height == -1) {
                Log.w(TwoWayView.LOGTAG, "Constructing LayoutParams with height MATCH_PARENT - does not make much sense as the view might change orientation. Falling back to WRAP_CONTENT");
                this.height = -2;
            }
        }
    }
}
