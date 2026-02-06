package oOOO0O0O.o0oo0O0o;

import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.C0368OooO0Oo;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoO.C2405OooOoo;
import oOOO0O0O.o00OoO.o0OoOo0;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0oOoOo.C6386DxDJysLV5r;
import oOOO0O0O.o0oOoOo.C6390eyd3OXAZgV;
import oOOO0O0O.o0oo0.C6444HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooOO0O {
    private static final boolean LOCAL_LOGD = false;
    private static final boolean LOCAL_LOGI = true;
    private static final boolean LOCAL_LOGV = false;
    private static final float SCROLL_AMOUNT_COEFF = 25.0f;
    private static final int SCROLL_DIR_DOWN = 2;
    private static final int SCROLL_DIR_LEFT = 4;
    private static final int SCROLL_DIR_NONE = 0;
    private static final int SCROLL_DIR_RIGHT = 8;
    private static final int SCROLL_DIR_UP = 1;
    private static final float SCROLL_THRESHOLD = 0.3f;
    private static final float SCROLL_TOUCH_SLOP_MULTIPLY = 1.5f;
    private static final String TAG = "ARVDragDropManager";
    public static final C6498DxDJysLV5r Wja3o2vx62 = new C6498DxDJysLV5r();
    public static final DecelerateInterpolator eyd3OXAZgV = new DecelerateInterpolator();
    public C0372OooOO0o HISPj7KHQ7;
    private int mActualScrollByXAmount;
    private int mActualScrollByYAmount;
    private boolean mCanDragH;
    private boolean mCanDragV;
    private boolean mCheckCanDrop;
    private final Runnable mCheckItemSwappingRunnable;
    private Object mComposedAdapterTag;
    private int mCurrentItemMoveMode;
    private float mDisplayDensity;
    private float mDragEdgeScrollSpeed;
    private int mDragMaxTouchX;
    private int mDragMaxTouchY;
    private int mDragMinTouchX;
    private int mDragMinTouchY;
    private int mDragScrollDistanceX;
    private int mDragScrollDistanceY;
    private int mDragStartTouchX;
    private int mDragStartTouchY;
    private C6502OooO0OO mDraggableRange;
    private C6509OyIbF7L6XB mDraggingItemDecorator;
    private C6500OooO00o mDraggingItemEffectsInfo;
    private C6501OooO0O0 mDraggingItemInfo;
    private C6514eyd3OXAZgV mEdgeEffectDecorator;
    private C6504OooO0o mFindSwapTargetContext;
    private C6506OooO0oO mHandler;
    private boolean mInScrollByMethod;
    private long mInitialTouchItemId = -1;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private boolean mInitiateOnLongPress;
    private boolean mInitiateOnMove = true;
    private boolean mInitiateOnTouch;
    private o0OoOo0 mInternalUseOnItemTouchListener;
    private RecyclerView.OnScrollListener mInternalUseOnScrollListener;
    private C6507OooO0oo mItemDragEventListener;
    private int mItemMoveMode = 0;
    private int mItemSettleBackIntoPlaceAnimationDuration = 200;
    private Interpolator mItemSettleBackIntoPlaceAnimationInterpolator = eyd3OXAZgV;
    private int mLastTouchX;
    private int mLastTouchY;
    private int mLongPressTimeout;
    private NestedScrollView mNestedScrollView;
    private int mNestedScrollViewScrollX;
    private int mNestedScrollViewScrollY;
    private int mOrigOverScrollMode;
    private RecyclerView mRecyclerView;
    private C6502OooO0OO mRootDraggableRange;
    private int mScrollDirMask;
    private OooO mScrollOnDraggingProcess;
    private int mScrollTouchSlop;
    private NinePatchDrawable mShadowDrawable;
    private OooOOO0 mSwapTargetItemOperator;
    private Interpolator mSwapTargetTranslationInterpolator = Wja3o2vx62;
    private OooOO0 mTempSwapTarget;
    private final Rect mTmpRect1 = new Rect();
    private int mTouchSlop;
    private C6511SJowARcXwM mWrapperAdapter;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0oo0O0o.OooO00o, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Object, oOOO0O0O.o0oo0O0o.OooOO0] */
    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.o0oo0O0o.OooO0o, java.lang.Object] */
    public OooOO0O() {
        ? obj = new Object();
        obj.Wja3o2vx62 = 1.0f;
        obj.eyd3OXAZgV = 0.0f;
        obj.DxDJysLV5r = 1.0f;
        this.mDraggingItemEffectsInfo = obj;
        this.mScrollDirMask = 0;
        this.mDragEdgeScrollSpeed = 1.0f;
        this.mCurrentItemMoveMode = 0;
        this.mTempSwapTarget = new Object();
        this.mFindSwapTargetContext = new Object();
        this.mCheckItemSwappingRunnable = new Wja3o2vx62(this, 6);
        this.mInternalUseOnItemTouchListener = new C2405OooOoo(this, 1);
        this.mInternalUseOnScrollListener = new C6505OooO0o0(this);
        this.mScrollOnDraggingProcess = new OooO(this);
        this.mLongPressTimeout = ViewConfiguration.getLongPressTimeout();
    }

    public static Integer OyIbF7L6XB(View view, boolean z) {
        if (view == null) {
            return null;
        }
        return Integer.valueOf(z ? view.getTop() : view.getLeft());
    }

    /* JADX WARNING: Removed duplicated region for block: B:117:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01c9  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(androidx.recyclerview.widget.RecyclerView r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            androidx.recyclerview.widget.OooOO0o r2 = r0.HISPj7KHQ7
            oOOO0O0O.o0oo0O0o.OooO0o r3 = r0.mFindSwapTargetContext
            oOOO0O0O.o0oo0O0o.OooO0O0 r4 = r0.mDraggingItemInfo
            int r5 = r22.OooO00o()
            int r6 = r22.OooO0O0()
            oOOO0O0O.o0oo0O0o.OooO0OO r7 = r0.mDraggableRange
            oOOO0O0O.o0oo0O0o.OooO0OO r8 = r0.mRootDraggableRange
            boolean r9 = r0.mCheckCanDrop
            r3.HISPj7KHQ7 = r1
            r3.Wja3o2vx62 = r4
            r3.eyd3OXAZgV = r2
            r3.DxDJysLV5r = r5
            r3.BsUTWEAMAI = r6
            r3.OooO00o = r7
            r3.OooO0O0 = r8
            r3.OooO0OO = r9
            int r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo00O(r23)
            r3.SJowARcXwM = r7
            int r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoO(r7)
            r8 = 1
            r9 = 0
            if (r7 != r8) goto L_0x0038
            r7 = r8
            goto L_0x0039
        L_0x0038:
            r7 = r9
        L_0x0039:
            r3.OyIbF7L6XB = r7
            int r10 = r4.DxDJysLV5r
            int r5 = r5 - r10
            r3.R7N8DF4OVS = r5
            int r4 = r4.BsUTWEAMAI
            int r6 = r6 - r4
            r3.cWbN6pumKk = r6
            if (r7 == 0) goto L_0x006a
            int r4 = r23.getPaddingLeft()
            int r4 = java.lang.Math.max(r5, r4)
            r3.R7N8DF4OVS = r4
            int r5 = r23.getWidth()
            int r6 = r23.getPaddingRight()
            int r5 = r5 - r6
            oOOO0O0O.o0oo0O0o.OooO0O0 r6 = r3.Wja3o2vx62
            int r6 = r6.HISPj7KHQ7
            int r5 = r5 - r6
            int r5 = java.lang.Math.max(r9, r5)
            int r4 = java.lang.Math.min(r4, r5)
            r3.R7N8DF4OVS = r4
            goto L_0x008c
        L_0x006a:
            int r4 = r23.getPaddingTop()
            int r4 = java.lang.Math.max(r6, r4)
            r3.cWbN6pumKk = r4
            int r5 = r23.getHeight()
            int r6 = r23.getPaddingBottom()
            int r5 = r5 - r6
            oOOO0O0O.o0oo0O0o.OooO0O0 r6 = r3.Wja3o2vx62
            int r6 = r6.Wja3o2vx62
            int r5 = r5 - r6
            int r5 = java.lang.Math.max(r9, r5)
            int r4 = java.lang.Math.min(r4, r5)
            r3.cWbN6pumKk = r4
        L_0x008c:
            oOOO0O0O.o0oo0O0o.SJowARcXwM r4 = r0.mWrapperAdapter
            r4.getClass()
            oOOO0O0O.o0oo0O0o.SJowARcXwM r4 = r0.mWrapperAdapter
            int r4 = r4.OooO0O0()
            oOOO0O0O.o0oo0O0o.OooOO0 r5 = r0.mTempSwapTarget
            r0.cWbN6pumKk(r5, r3, r9)
            int r6 = r5.Wja3o2vx62
            r7 = -1
            if (r6 == r7) goto L_0x00be
            boolean r6 = r0.mCheckCanDrop
            r6 = r6 ^ r8
            if (r6 != 0) goto L_0x00ac
            oOOO0O0O.o0oo0O0o.SJowARcXwM r6 = r0.mWrapperAdapter
            r6.SJowARcXwM()
            r6 = r8
        L_0x00ac:
            if (r6 != 0) goto L_0x00bf
            oOOO0O0O.o0oo0O0o.OooOO0 r5 = r0.mTempSwapTarget
            r0.cWbN6pumKk(r5, r3, r8)
            int r10 = r5.Wja3o2vx62
            if (r10 == r7) goto L_0x00bf
            oOOO0O0O.o0oo0O0o.SJowARcXwM r6 = r0.mWrapperAdapter
            r6.SJowARcXwM()
            r6 = r8
            goto L_0x00bf
        L_0x00be:
            r6 = r9
        L_0x00bf:
            if (r6 == 0) goto L_0x00ce
            androidx.recyclerview.widget.OooOO0o r10 = r5.HISPj7KHQ7
            if (r10 == 0) goto L_0x00c6
            goto L_0x00ce
        L_0x00c6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "bug check"
            r1.<init>(r2)
            throw r1
        L_0x00ce:
            if (r6 == 0) goto L_0x0289
            androidx.recyclerview.widget.OooOO0o r11 = r5.HISPj7KHQ7
            android.view.View r12 = r11.itemView
            android.graphics.Rect r13 = r0.mTmpRect1
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo000(r13, r12)
            int r12 = r0.OooO0Oo(r11)
            int r14 = r4 - r12
            int r14 = java.lang.Math.abs(r14)
            if (r4 == r7) goto L_0x0289
            if (r12 != r7) goto L_0x00e9
            goto L_0x0289
        L_0x00e9:
            oOOO0O0O.o0oo0O0o.SJowARcXwM r15 = r0.mWrapperAdapter
            long r15 = r15.getItemId(r4)
            r17 = -1
            int r19 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            r20 = 8
            if (r19 != 0) goto L_0x00fa
            r15 = r17
            goto L_0x00fe
        L_0x00fa:
            long r15 = r15 << r20
            long r15 = r15 >> r20
        L_0x00fe:
            oOOO0O0O.o0oo0O0o.OooO0O0 r10 = r0.mDraggingItemInfo
            long r9 = r10.eyd3OXAZgV
            int r21 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r21 != 0) goto L_0x0107
            goto L_0x010b
        L_0x0107:
            long r9 = r9 << r20
            long r17 = r9 >> r20
        L_0x010b:
            int r9 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r9 == 0) goto L_0x0111
            goto L_0x0289
        L_0x0111:
            int r9 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo00O(r23)
            if (r9 == r8) goto L_0x0119
            if (r9 != 0) goto L_0x011f
        L_0x0119:
            boolean r9 = r0.mCheckCanDrop
            if (r9 != 0) goto L_0x011f
            r9 = r8
            goto L_0x0120
        L_0x011f:
            r9 = 0
        L_0x0120:
            if (r14 != 0) goto L_0x0127
            r20 = r3
            r3 = 0
            goto L_0x01d6
        L_0x0127:
            if (r14 != r8) goto L_0x01d3
            if (r2 == 0) goto L_0x01d3
            if (r9 == 0) goto L_0x01d3
            android.view.View r9 = r2.itemView
            android.view.View r10 = r11.itemView
            oOOO0O0O.o0oo0O0o.OooO0O0 r14 = r0.mDraggingItemInfo
            android.graphics.Rect r14 = r14.R7N8DF4OVS
            boolean r15 = r0.mCanDragH
            r16 = 1056964608(0x3f000000, float:0.5)
            if (r15 == 0) goto L_0x0184
            int r15 = r9.getLeft()
            int r7 = r14.left
            int r15 = r15 - r7
            int r7 = r10.getLeft()
            int r8 = r13.left
            int r7 = r7 - r8
            int r7 = java.lang.Math.min(r15, r7)
            int r8 = r9.getRight()
            int r15 = r14.right
            int r8 = r8 + r15
            int r15 = r10.getRight()
            r20 = r3
            int r3 = r13.right
            int r15 = r15 + r3
            int r3 = java.lang.Math.max(r8, r15)
            float r8 = (float) r7
            int r3 = r3 - r7
            float r3 = (float) r3
            float r3 = r3 * r16
            float r3 = r3 + r8
            int r7 = r22.OooO00o()
            oOOO0O0O.o0oo0O0o.OooO0O0 r8 = r0.mDraggingItemInfo
            int r15 = r8.DxDJysLV5r
            int r7 = r7 - r15
            float r7 = (float) r7
            int r8 = r8.HISPj7KHQ7
            float r8 = (float) r8
            float r8 = r8 * r16
            float r8 = r8 + r7
            if (r12 >= r4) goto L_0x017f
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0186
        L_0x017d:
            r3 = 1
            goto L_0x0187
        L_0x017f:
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0186
            goto L_0x017d
        L_0x0184:
            r20 = r3
        L_0x0186:
            r3 = 0
        L_0x0187:
            if (r3 != 0) goto L_0x01d6
            boolean r7 = r0.mCanDragV
            if (r7 == 0) goto L_0x01d6
            int r7 = r9.getTop()
            int r8 = r14.top
            int r7 = r7 - r8
            int r8 = r10.getTop()
            int r15 = r13.top
            int r8 = r8 - r15
            int r7 = java.lang.Math.min(r7, r8)
            int r8 = r9.getBottom()
            int r9 = r14.bottom
            int r8 = r8 + r9
            int r9 = r10.getBottom()
            int r10 = r13.bottom
            int r9 = r9 + r10
            int r8 = java.lang.Math.max(r8, r9)
            float r9 = (float) r7
            int r8 = r8 - r7
            float r7 = (float) r8
            float r7 = r7 * r16
            float r7 = r7 + r9
            int r8 = r22.OooO0O0()
            oOOO0O0O.o0oo0O0o.OooO0O0 r9 = r0.mDraggingItemInfo
            int r10 = r9.BsUTWEAMAI
            int r8 = r8 - r10
            float r8 = (float) r8
            int r9 = r9.Wja3o2vx62
            float r9 = (float) r9
            float r9 = r9 * r16
            float r9 = r9 + r8
            if (r12 >= r4) goto L_0x01ce
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 >= 0) goto L_0x01d6
            goto L_0x01d5
        L_0x01ce:
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 <= 0) goto L_0x01d6
            goto L_0x01d5
        L_0x01d3:
            r20 = r3
        L_0x01d5:
            r3 = 1
        L_0x01d6:
            if (r3 == 0) goto L_0x028b
            androidx.recyclerview.widget.RecyclerView r3 = r0.mRecyclerView
            androidx.recyclerview.widget.OooO0o0 r3 = r3.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r7 = r0.mRecyclerView
            int r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo00O(r7)
            int r8 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoO(r7)
            r9 = 1
            if (r8 != r9) goto L_0x01ed
            r8 = r9
            goto L_0x01ee
        L_0x01ed:
            r8 = 0
        L_0x01ee:
            androidx.recyclerview.widget.RecyclerView r9 = r0.mRecyclerView
            r10 = 0
            int r9 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoo0(r9, r10)
            if (r2 == 0) goto L_0x01fa
            android.view.View r10 = r2.itemView
            goto L_0x01fb
        L_0x01fa:
            r10 = 0
        L_0x01fb:
            android.view.View r13 = r11.itemView
            r14 = -1
            if (r9 == r14) goto L_0x0205
            android.view.View r14 = r3.findViewByPosition(r9)
            goto L_0x0206
        L_0x0205:
            r14 = 0
        L_0x0206:
            if (r2 == 0) goto L_0x020d
            int r2 = r2.getLayoutPosition()
            goto L_0x020e
        L_0x020d:
            r2 = -1
        L_0x020e:
            int r11 = r11.getLayoutPosition()
            java.lang.Integer r15 = OyIbF7L6XB(r10, r8)
            java.lang.Integer r13 = OyIbF7L6XB(r13, r8)
            java.lang.Integer r14 = OyIbF7L6XB(r14, r8)
            r16 = r5
            oOOO0O0O.o0oo0O0o.SJowARcXwM r5 = r0.mWrapperAdapter
            r5.OooO0Oo(r4, r12, r7)
            if (r9 != r2) goto L_0x024a
            if (r14 == 0) goto L_0x024a
            if (r13 == 0) goto L_0x024a
            int r2 = r13.intValue()
            int r3 = r14.intValue()
            int r2 = r2 - r3
            int r2 = -r2
            if (r8 == 0) goto L_0x023c
            r3 = 0
            r1.scrollBy(r3, r2)
            goto L_0x0240
        L_0x023c:
            r3 = 0
            r1.scrollBy(r2, r3)
        L_0x0240:
            androidx.recyclerview.widget.OooO0Oo r1 = r23.getItemAnimator()
            if (r1 == 0) goto L_0x028d
            r1.SJowARcXwM()
            goto L_0x028d
        L_0x024a:
            if (r9 != r11) goto L_0x028d
            if (r10 == 0) goto L_0x028d
            if (r15 == 0) goto L_0x028d
            boolean r2 = r15.equals(r13)
            if (r2 != 0) goto L_0x028d
            android.view.ViewGroup$LayoutParams r2 = r10.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            if (r8 == 0) goto L_0x026a
            int r3 = r3.getDecoratedMeasuredHeight(r10)
            int r4 = r2.topMargin
            int r3 = r3 + r4
            int r2 = r2.bottomMargin
        L_0x0267:
            int r3 = r3 + r2
            int r2 = -r3
            goto L_0x0274
        L_0x026a:
            int r3 = r3.getDecoratedMeasuredWidth(r10)
            int r4 = r2.leftMargin
            int r3 = r3 + r4
            int r2 = r2.rightMargin
            goto L_0x0267
        L_0x0274:
            if (r8 == 0) goto L_0x027b
            r3 = 0
            r1.scrollBy(r3, r2)
            goto L_0x027f
        L_0x027b:
            r3 = 0
            r1.scrollBy(r2, r3)
        L_0x027f:
            androidx.recyclerview.widget.OooO0Oo r1 = r23.getItemAnimator()
            if (r1 == 0) goto L_0x028d
            r1.SJowARcXwM()
            goto L_0x028d
        L_0x0289:
            r20 = r3
        L_0x028b:
            r16 = r5
        L_0x028d:
            oOOO0O0O.o0oo0O0o.OooOOO0 r1 = r0.mSwapTargetItemOperator
            r5 = r16
            if (r1 == 0) goto L_0x029c
            if (r6 == 0) goto L_0x0298
            androidx.recyclerview.widget.OooOO0o r2 = r5.HISPj7KHQ7
            goto L_0x0299
        L_0x0298:
            r2 = 0
        L_0x0299:
            r1.OooO0O0(r2)
        L_0x029c:
            if (r6 == 0) goto L_0x02a4
            oOOO0O0O.o0oo0O0o.OooO0oO r1 = r0.mHandler
            r2 = 3
            r1.sendEmptyMessage(r2)
        L_0x02a4:
            r1 = 0
            r5.HISPj7KHQ7 = r1
            r2 = -1
            r5.Wja3o2vx62 = r2
            r2 = r20
            r2.HISPj7KHQ7 = r1
            r2.Wja3o2vx62 = r1
            r2.eyd3OXAZgV = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0O0o.OooOO0O.BsUTWEAMAI(androidx.recyclerview.widget.RecyclerView):void");
    }

    public final boolean DxDJysLV5r(RecyclerView recyclerView, MotionEvent motionEvent, boolean z) {
        C0372OooOO0o OooOoOO;
        NestedScrollView nestedScrollView;
        if (this.mDraggingItemInfo != null) {
            return false;
        }
        int x = (int) (motionEvent.getX() + 0.5f);
        int y = (int) (motionEvent.getY() + 0.5f);
        this.mLastTouchX = x;
        this.mLastTouchY = y;
        if (this.mInitialTouchItemId == -1) {
            return false;
        }
        if ((z && ((!this.mCanDragH || Math.abs(x - this.mInitialTouchX) <= this.mTouchSlop) && (!this.mCanDragV || Math.abs(y - this.mInitialTouchY) <= this.mTouchSlop))) || (OooOoOO = C8368OooOo0o.OooOoOO(recyclerView, (float) this.mInitialTouchX, (float) this.mInitialTouchY)) == null || !Wja3o2vx62(OooOoOO)) {
            return false;
        }
        OooO0OO adapter = this.mRecyclerView.getAdapter();
        C6444HISPj7KHQ7 hISPj7KHQ7 = new C6444HISPj7KHQ7();
        int OoooOOo = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOOo(adapter, this.mWrapperAdapter, (Object) null, OooOoOO.getAdapterPosition(), hISPj7KHQ7);
        C6511SJowARcXwM sJowARcXwM = this.mWrapperAdapter;
        sJowARcXwM.getClass();
        if (((C6497BsUTWEAMAI) oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo00(OoooOOo, sJowARcXwM)) != null) {
            C6390eyd3OXAZgV eyd3oxazgv = (C6390eyd3OXAZgV) OooOoOO;
        }
        C6502OooO0OO oooO0OO = new C6502OooO0OO(0, Math.max(0, this.mWrapperAdapter.getItemCount() - 1));
        int max = Math.max(0, this.mWrapperAdapter.getItemCount() - 1);
        if (oooO0OO.eyd3OXAZgV() > oooO0OO.Wja3o2vx62()) {
            throw new IllegalStateException("Invalid wrappedAdapterRange specified --- start > wrappedAdapterRange (wrappedAdapterRange = " + oooO0OO + ")");
        } else if (oooO0OO.eyd3OXAZgV() < 0) {
            throw new IllegalStateException("Invalid wrappedAdapterRange specified --- start < 0 (wrappedAdapterRange = " + oooO0OO + ")");
        } else if (oooO0OO.Wja3o2vx62() > max) {
            throw new IllegalStateException("Invalid wrappedAdapterRange specified --- end >= count (wrappedAdapterRange = " + oooO0OO + ")");
        } else if (oooO0OO.HISPj7KHQ7(OoooOOo)) {
            Object obj = hISPj7KHQ7.DxDJysLV5r().Wja3o2vx62;
            C0368OooO0Oo itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.cWbN6pumKk(OooOoOO);
            }
            this.mHandler.HISPj7KHQ7();
            this.mDraggingItemInfo = new C6501OooO0O0(OooOoOO, this.mLastTouchX, this.mLastTouchY);
            this.HISPj7KHQ7 = OooOoOO;
            this.mDraggableRange = oooO0OO;
            OooO0OO adapter2 = this.mRecyclerView.getAdapter();
            this.mRootDraggableRange = new C6502OooO0OO(oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOo0(hISPj7KHQ7, this.mWrapperAdapter, adapter2, oooO0OO.eyd3OXAZgV()), oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOo0(hISPj7KHQ7, this.mWrapperAdapter, adapter2, oooO0OO.Wja3o2vx62()));
            ViewParent parent = this.mRecyclerView.getParent();
            while (true) {
                if (parent == null) {
                    nestedScrollView = null;
                    break;
                } else if (parent instanceof NestedScrollView) {
                    nestedScrollView = (NestedScrollView) parent;
                    break;
                } else {
                    parent = parent.getParent();
                }
            }
            if (nestedScrollView == null || this.mRecyclerView.isNestedScrollingEnabled()) {
                this.mNestedScrollView = null;
            } else {
                this.mNestedScrollView = nestedScrollView;
            }
            this.mOrigOverScrollMode = recyclerView.getOverScrollMode();
            recyclerView.setOverScrollMode(2);
            this.mLastTouchX = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchY = (int) (motionEvent.getY() + 0.5f);
            NestedScrollView nestedScrollView2 = this.mNestedScrollView;
            this.mNestedScrollViewScrollX = nestedScrollView2 != null ? nestedScrollView2.getScrollX() : 0;
            NestedScrollView nestedScrollView3 = this.mNestedScrollView;
            this.mNestedScrollViewScrollY = nestedScrollView3 != null ? nestedScrollView3.getScrollY() : 0;
            int i = this.mLastTouchY;
            this.mDragMaxTouchY = i;
            this.mDragMinTouchY = i;
            this.mDragStartTouchY = i;
            int i2 = this.mLastTouchX;
            this.mDragMaxTouchX = i2;
            this.mDragMinTouchX = i2;
            this.mDragStartTouchX = i2;
            this.mScrollDirMask = 0;
            this.mCurrentItemMoveMode = this.mItemMoveMode;
            this.mComposedAdapterTag = obj;
            this.mRecyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            this.mScrollOnDraggingProcess.Wja3o2vx62();
            this.mWrapperAdapter.OooO(this.mDraggingItemInfo, OooOoOO, this.mDraggableRange, OoooOOo, this.mCurrentItemMoveMode);
            this.mWrapperAdapter.onBindViewHolder(OooOoOO, OoooOOo);
            C6509OyIbF7L6XB oyIbF7L6XB = new C6509OyIbF7L6XB(this.mRecyclerView, OooOoOO, this.mRootDraggableRange);
            this.mDraggingItemDecorator = oyIbF7L6XB;
            oyIbF7L6XB.OooOOOO(this.mShadowDrawable);
            this.mDraggingItemDecorator.OooOOOo(this.mDraggingItemEffectsInfo);
            this.mDraggingItemDecorator.OooOOo0(this.mDraggingItemInfo, this.mLastTouchX, this.mLastTouchY);
            int Oooo00O = C8368OooOo0o.Oooo00O(this.mRecyclerView);
            if (!this.mCheckCanDrop && (Oooo00O == 1 || Oooo00O == 0)) {
                OooOOO0 oooOOO0 = new OooOOO0(this.mRecyclerView, OooOoOO, this.mDraggingItemInfo);
                this.mSwapTargetItemOperator = oooOOO0;
                oooOOO0.OooO0OO(this.mSwapTargetTranslationInterpolator);
                this.mSwapTargetItemOperator.OooO0Oo();
                this.mSwapTargetItemOperator.OooO0o0(this.mDraggingItemDecorator.OooO0O0(), this.mDraggingItemDecorator.OooO0OO());
            }
            C6514eyd3OXAZgV eyd3oxazgv2 = this.mEdgeEffectDecorator;
            if (eyd3oxazgv2 != null) {
                eyd3oxazgv2.OooO0OO();
            }
            this.mWrapperAdapter.OooO0o();
            return true;
        } else {
            throw new IllegalStateException("Invalid wrappedAdapterRange specified --- does not contain drag target item (wrappedAdapterRange = " + oooO0OO + ", position = " + OoooOOo + ")");
        }
    }

    public final void HISPj7KHQ7(RecyclerView recyclerView) {
        if (this.mInternalUseOnItemTouchListener == null) {
            throw new IllegalStateException("Accessing released object");
        } else if (this.mRecyclerView == null) {
            this.mRecyclerView = recyclerView;
            recyclerView.addOnScrollListener(this.mInternalUseOnScrollListener);
            this.mRecyclerView.addOnItemTouchListener(this.mInternalUseOnItemTouchListener);
            this.mDisplayDensity = this.mRecyclerView.getResources().getDisplayMetrics().density;
            int scaledTouchSlop = ViewConfiguration.get(this.mRecyclerView.getContext()).getScaledTouchSlop();
            this.mTouchSlop = scaledTouchSlop;
            this.mScrollTouchSlop = (int) ((((float) scaledTouchSlop) * SCROLL_TOUCH_SLOP_MULTIPLY) + 0.5f);
            this.mHandler = new C6506OooO0oO(this);
            int Oooo0 = C8368OooOo0o.Oooo0(this.mRecyclerView);
            if (Oooo0 == 0) {
                this.mEdgeEffectDecorator = new C6503OooO0Oo(this.mRecyclerView, 0);
            } else if (Oooo0 == 1) {
                this.mEdgeEffectDecorator = new C6503OooO0Oo(this.mRecyclerView, 1);
            }
            C6514eyd3OXAZgV eyd3oxazgv = this.mEdgeEffectDecorator;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.OooO0Oo();
            }
        } else {
            throw new IllegalStateException("RecyclerView instance has already been set");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0099, code lost:
        if ((r7 & (r2 ? 8 : 2)) == 0) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a8, code lost:
        if ((r7 & (r2 ? 4 : 1)) == 0) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0196, code lost:
        if ((r7 & (r2 ? 8 : 2)) == 0) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01a5, code lost:
        if ((r7 & (r2 ? 4 : 1)) == 0) goto L_0x0198;
     */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x027a  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x028a  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO() {
        /*
            r20 = this;
            r0 = r20
            androidx.recyclerview.widget.RecyclerView r1 = r0.mRecyclerView
            int r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0(r1)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0011
            if (r2 == r4) goto L_0x000f
            return
        L_0x000f:
            r2 = r3
            goto L_0x0012
        L_0x0011:
            r2 = r4
        L_0x0012:
            androidx.core.widget.NestedScrollView r5 = r0.mNestedScrollView
            r9 = 1103626240(0x41c80000, float:25.0)
            r10 = 1079334229(0x40555555, float:3.3333333)
            r11 = 0
            r12 = 1050253722(0x3e99999a, float:0.3)
            r13 = 1056964608(0x3f000000, float:0.5)
            r14 = 1065353216(0x3f800000, float:1.0)
            if (r5 == 0) goto L_0x00ee
            int r15 = r5.getScrollX()
            int r16 = r5.getScrollY()
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            int r8 = r20.OooO00o()
            r6.right = r8
            r6.left = r8
            int r8 = r20.OooO0O0()
            r6.bottom = r8
            r6.top = r8
            androidx.recyclerview.widget.RecyclerView r8 = r0.mRecyclerView
        L_0x0042:
            android.view.ViewParent r7 = r8.getParent()
            boolean r4 = r7 instanceof android.view.ViewGroup
            if (r4 != 0) goto L_0x004b
            goto L_0x0056
        L_0x004b:
            r4 = r7
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r4.offsetDescendantRectToMyCoords(r8, r6)
            r8 = r7
            android.view.View r8 = (android.view.View) r8
            if (r7 != r5) goto L_0x00eb
        L_0x0056:
            int r4 = r6.left
            int r4 = r4 - r15
            int r6 = r6.top
            int r6 = r6 - r16
            if (r2 == 0) goto L_0x0064
            int r7 = r5.getWidth()
            goto L_0x0068
        L_0x0064:
            int r7 = r5.getHeight()
        L_0x0068:
            float r7 = (float) r7
            float r14 = r14 / r7
            if (r2 == 0) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r4 = r6
        L_0x006e:
            float r4 = (float) r4
            float r4 = r4 * r14
            float r4 = r4 - r13
            float r6 = java.lang.Math.abs(r4)
            float r6 = r13 - r6
            float r12 = r12 - r6
            float r6 = java.lang.Math.max(r11, r12)
            float r6 = r6 * r10
            int r7 = r0.mScrollDirMask
            float r4 = java.lang.Math.signum(r4)
            int r4 = (int) r4
            float r8 = r0.mDragEdgeScrollSpeed
            float r8 = r8 * r9
            float r9 = r0.mDisplayDensity
            float r8 = r8 * r9
            float r8 = r8 * r6
            float r8 = r8 + r13
            int r6 = (int) r8
            int r4 = r4 * r6
            if (r4 <= 0) goto L_0x009d
            if (r2 == 0) goto L_0x0095
            r18 = 8
            goto L_0x0097
        L_0x0095:
            r18 = 2
        L_0x0097:
            r6 = r7 & r18
            if (r6 != 0) goto L_0x00ab
        L_0x009b:
            r4 = r3
            goto L_0x00ab
        L_0x009d:
            if (r4 >= 0) goto L_0x00ab
            if (r2 == 0) goto L_0x00a4
            r17 = 4
            goto L_0x00a6
        L_0x00a4:
            r17 = 1
        L_0x00a6:
            r6 = r7 & r17
            if (r6 != 0) goto L_0x00ab
            goto L_0x009b
        L_0x00ab:
            if (r4 == 0) goto L_0x00c3
            oOOO0O0O.o0oo0O0o.OooOOO0 r6 = r0.mSwapTargetItemOperator
            if (r6 == 0) goto L_0x00ba
            androidx.recyclerview.widget.OooO0Oo r6 = r1.getItemAnimator()
            if (r6 == 0) goto L_0x00ba
            r6.SJowARcXwM()
        L_0x00ba:
            if (r2 == 0) goto L_0x00c0
            r5.scrollBy(r4, r3)
            goto L_0x00c3
        L_0x00c0:
            r5.scrollBy(r3, r4)
        L_0x00c3:
            oOOO0O0O.o0oo0O0o.OyIbF7L6XB r2 = r0.mDraggingItemDecorator
            int r4 = r20.OooO00o()
            int r5 = r20.OooO0O0()
            boolean r2 = r2.OooOOo(r4, r5, r3)
            if (r2 == 0) goto L_0x02a7
            oOOO0O0O.o0oo0O0o.OooOOO0 r2 = r0.mSwapTargetItemOperator
            if (r2 == 0) goto L_0x00e6
            oOOO0O0O.o0oo0O0o.OyIbF7L6XB r3 = r0.mDraggingItemDecorator
            int r3 = r3.OooO0O0()
            oOOO0O0O.o0oo0O0o.OyIbF7L6XB r4 = r0.mDraggingItemDecorator
            int r4 = r4.OooO0OO()
            r2.OooO0o0(r3, r4)
        L_0x00e6:
            r0.BsUTWEAMAI(r1)
            goto L_0x02a7
        L_0x00eb:
            r4 = 1
            goto L_0x0042
        L_0x00ee:
            if (r2 == 0) goto L_0x00f5
            int r4 = r1.getWidth()
            goto L_0x00f9
        L_0x00f5:
            int r4 = r1.getHeight()
        L_0x00f9:
            if (r4 != 0) goto L_0x00fd
            goto L_0x02a7
        L_0x00fd:
            float r5 = (float) r4
            float r14 = r14 / r5
            if (r2 == 0) goto L_0x0106
            int r5 = r20.OooO00o()
            goto L_0x010a
        L_0x0106:
            int r5 = r20.OooO0O0()
        L_0x010a:
            float r5 = (float) r5
            float r5 = r5 * r14
            float r5 = r5 - r13
            float r6 = java.lang.Math.abs(r5)
            float r6 = r13 - r6
            float r12 = r12 - r6
            float r6 = java.lang.Math.max(r11, r12)
            float r6 = r6 * r10
            int r7 = r0.mScrollDirMask
            oOOO0O0O.o0oo0O0o.OyIbF7L6XB r8 = r0.mDraggingItemDecorator
            float r5 = java.lang.Math.signum(r5)
            int r5 = (int) r5
            float r10 = r0.mDragEdgeScrollSpeed
            float r10 = r10 * r9
            float r9 = r0.mDisplayDensity
            float r10 = r10 * r9
            float r10 = r10 * r6
            float r10 = r10 + r13
            int r6 = (int) r10
            int r5 = r5 * r6
            oOOO0O0O.o0oo0O0o.OooO0OO r6 = r0.mRootDraggableRange
            androidx.recyclerview.widget.RecyclerView r9 = r0.mRecyclerView
            androidx.recyclerview.widget.OooO0o0 r9 = r9.getLayoutManager()
            boolean r10 = r9 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r12 = -1
            if (r10 == 0) goto L_0x0140
            androidx.recyclerview.widget.LinearLayoutManager r9 = (androidx.recyclerview.widget.LinearLayoutManager) r9
            int r9 = r9.findFirstCompletelyVisibleItemPosition()
            goto L_0x0141
        L_0x0140:
            r9 = r12
        L_0x0141:
            androidx.recyclerview.widget.RecyclerView r10 = r0.mRecyclerView
            androidx.recyclerview.widget.OooO0o0 r10 = r10.getLayoutManager()
            boolean r15 = r10 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r15 == 0) goto L_0x0152
            androidx.recyclerview.widget.LinearLayoutManager r10 = (androidx.recyclerview.widget.LinearLayoutManager) r10
            int r10 = r10.findLastCompletelyVisibleItemPosition()
            goto L_0x0153
        L_0x0152:
            r10 = r12
        L_0x0153:
            if (r9 == r12) goto L_0x016d
            int r15 = r6.eyd3OXAZgV()
            if (r9 > r15) goto L_0x015d
            r15 = 1
            goto L_0x015e
        L_0x015d:
            r15 = r3
        L_0x015e:
            int r16 = r6.eyd3OXAZgV()
            r19 = 1
            int r11 = r16 + -1
            if (r9 > r11) goto L_0x016b
            r11 = r19
            goto L_0x0171
        L_0x016b:
            r11 = r3
            goto L_0x0171
        L_0x016d:
            r19 = 1
            r11 = r3
            r15 = r11
        L_0x0171:
            if (r10 == r12) goto L_0x0189
            int r12 = r6.Wja3o2vx62()
            if (r10 < r12) goto L_0x017c
            r12 = r19
            goto L_0x017d
        L_0x017c:
            r12 = r3
        L_0x017d:
            int r6 = r6.Wja3o2vx62()
            int r6 = r6 + 1
            if (r10 < r6) goto L_0x0187
            r6 = 1
            goto L_0x018b
        L_0x0187:
            r6 = r3
            goto L_0x018b
        L_0x0189:
            r6 = r3
            r12 = r6
        L_0x018b:
            if (r5 <= 0) goto L_0x019a
            if (r2 == 0) goto L_0x0192
            r18 = 8
            goto L_0x0194
        L_0x0192:
            r18 = 2
        L_0x0194:
            r7 = r7 & r18
            if (r7 != 0) goto L_0x01a8
        L_0x0198:
            r5 = r3
            goto L_0x01a8
        L_0x019a:
            if (r5 >= 0) goto L_0x01a8
            if (r2 == 0) goto L_0x01a1
            r17 = 4
            goto L_0x01a3
        L_0x01a1:
            r17 = 1
        L_0x01a3:
            r7 = r7 & r17
            if (r7 != 0) goto L_0x01a8
            goto L_0x0198
        L_0x01a8:
            if (r11 != 0) goto L_0x01ac
            if (r5 < 0) goto L_0x01b0
        L_0x01ac:
            if (r6 != 0) goto L_0x01fc
            if (r5 <= 0) goto L_0x01fc
        L_0x01b0:
            oOOO0O0O.o0oo0O0o.OooOOO0 r6 = r0.mSwapTargetItemOperator
            if (r6 == 0) goto L_0x01bd
            androidx.recyclerview.widget.OooO0Oo r1 = r1.getItemAnimator()
            if (r1 == 0) goto L_0x01bd
            r1.SJowARcXwM()
        L_0x01bd:
            if (r2 == 0) goto L_0x01ce
            r0.mActualScrollByXAmount = r3
            r1 = 1
            r0.mInScrollByMethod = r1
            androidx.recyclerview.widget.RecyclerView r6 = r0.mRecyclerView
            r6.scrollBy(r5, r3)
            r0.mInScrollByMethod = r3
            int r6 = r0.mActualScrollByXAmount
            goto L_0x01dc
        L_0x01ce:
            r1 = 1
            r0.mActualScrollByYAmount = r3
            r0.mInScrollByMethod = r1
            androidx.recyclerview.widget.RecyclerView r6 = r0.mRecyclerView
            r6.scrollBy(r3, r5)
            r0.mInScrollByMethod = r3
            int r6 = r0.mActualScrollByYAmount
        L_0x01dc:
            if (r5 >= 0) goto L_0x01e4
            r7 = r15 ^ 1
            r8.OooOOO(r7)
            goto L_0x01e9
        L_0x01e4:
            r7 = r12 ^ 1
            r8.OooOOO(r7)
        L_0x01e9:
            r8.OooOOO0(r1)
            oOOO0O0O.o0oo0O0o.OooOOO0 r7 = r0.mSwapTargetItemOperator
            if (r7 == 0) goto L_0x0201
            int r11 = r8.OooO0O0()
            int r12 = r8.OooO0OO()
            r7.OooO0o0(r11, r12)
            goto L_0x0201
        L_0x01fc:
            r1 = 1
            r8.OooOOO(r3)
            r6 = r3
        L_0x0201:
            oOOO0O0O.o0oo0O0o.eyd3OXAZgV r7 = r0.mEdgeEffectDecorator
            if (r7 == 0) goto L_0x028f
            int r7 = r0.mOrigOverScrollMode
            r11 = 2
            if (r7 == r11) goto L_0x0274
            if (r6 == 0) goto L_0x020d
            r3 = r1
        L_0x020d:
            if (r2 == 0) goto L_0x0214
            int r1 = r8.OooO0o0()
            goto L_0x0218
        L_0x0214:
            int r1 = r8.OooO0oO()
        L_0x0218:
            if (r2 == 0) goto L_0x021f
            int r7 = r8.OooO0o()
            goto L_0x0223
        L_0x021f:
            int r7 = r8.OooO0Oo()
        L_0x0223:
            int r11 = r1 + r7
            r12 = 2
            int r11 = r11 / r12
            if (r9 != 0) goto L_0x0230
            if (r10 != 0) goto L_0x0230
            if (r5 >= 0) goto L_0x022e
            goto L_0x0233
        L_0x022e:
            r1 = r7
            goto L_0x0233
        L_0x0230:
            int r4 = r4 / r12
            if (r11 >= r4) goto L_0x022e
        L_0x0233:
            float r1 = (float) r1
            float r1 = r1 * r14
            float r1 = r1 - r13
            float r4 = java.lang.Math.abs(r1)
            r7 = 1053609165(0x3ecccccd, float:0.4)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x0274
            if (r5 == 0) goto L_0x0274
            if (r3 != 0) goto L_0x0274
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r3 = 1000593162(0x3ba3d70a, float:0.005)
            if (r1 >= 0) goto L_0x0262
            if (r2 == 0) goto L_0x0256
            boolean r1 = r8.OooOO0()
            if (r1 == 0) goto L_0x0274
            goto L_0x025c
        L_0x0256:
            boolean r1 = r8.OooOO0o()
            if (r1 == 0) goto L_0x0274
        L_0x025c:
            float r1 = r0.mDisplayDensity
            float r1 = -r1
        L_0x025f:
            float r3 = r3 * r1
            r1 = 0
            goto L_0x0276
        L_0x0262:
            if (r2 == 0) goto L_0x026b
            boolean r1 = r8.OooOO0O()
            if (r1 == 0) goto L_0x0274
            goto L_0x0271
        L_0x026b:
            boolean r1 = r8.OooO()
            if (r1 == 0) goto L_0x0274
        L_0x0271:
            float r1 = r0.mDisplayDensity
            goto L_0x025f
        L_0x0274:
            r1 = 0
            r3 = 0
        L_0x0276:
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x028a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x0284
            oOOO0O0O.o0oo0O0o.eyd3OXAZgV r1 = r0.mEdgeEffectDecorator
            r1.OyIbF7L6XB(r3)
            goto L_0x028f
        L_0x0284:
            oOOO0O0O.o0oo0O0o.eyd3OXAZgV r1 = r0.mEdgeEffectDecorator
            r1.OooO00o(r3)
            goto L_0x028f
        L_0x028a:
            oOOO0O0O.o0oo0O0o.eyd3OXAZgV r1 = r0.mEdgeEffectDecorator
            r1.OooO0O0()
        L_0x028f:
            androidx.recyclerview.widget.RecyclerView r1 = r0.mRecyclerView
            java.lang.Runnable r3 = r0.mCheckItemSwappingRunnable
            int r4 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r1.postOnAnimation(r3)
            if (r6 == 0) goto L_0x02a7
            if (r2 == 0) goto L_0x02a2
            int r1 = r0.mDragScrollDistanceX
            int r1 = r1 + r6
            r0.mDragScrollDistanceX = r1
            goto L_0x02a7
        L_0x02a2:
            int r1 = r0.mDragScrollDistanceY
            int r1 = r1 + r6
            r0.mDragScrollDistanceY = r1
        L_0x02a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0O0o.OooOO0O.OooO():void");
    }

    public final int OooO00o() {
        int i = this.mLastTouchX;
        NestedScrollView nestedScrollView = this.mNestedScrollView;
        return nestedScrollView != null ? i + (nestedScrollView.getScrollX() - this.mNestedScrollViewScrollX) : i;
    }

    public final int OooO0O0() {
        int i = this.mLastTouchY;
        NestedScrollView nestedScrollView = this.mNestedScrollView;
        return nestedScrollView != null ? i + (nestedScrollView.getScrollY() - this.mNestedScrollViewScrollY) : i;
    }

    public final RecyclerView OooO0OO() {
        return this.mRecyclerView;
    }

    public final int OooO0Oo(C0372OooOO0o oooOO0o) {
        if (oooOO0o == null) {
            return -1;
        }
        return oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOOo(this.mRecyclerView.getAdapter(), this.mWrapperAdapter, this.mComposedAdapterTag, oooOO0o.getAdapterPosition(), (C6444HISPj7KHQ7) null);
    }

    public final boolean OooO0o(int i, boolean z) {
        boolean z2 = true;
        if (i != 1) {
            z2 = false;
        }
        boolean OooOO0 = OooOO0();
        C6506OooO0oO oooO0oO = this.mHandler;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7();
        }
        this.mInitialTouchX = 0;
        this.mInitialTouchY = 0;
        this.mLastTouchX = 0;
        this.mLastTouchY = 0;
        this.mDragStartTouchX = 0;
        this.mDragStartTouchY = 0;
        this.mDragMinTouchX = 0;
        this.mDragMinTouchY = 0;
        this.mDragMaxTouchX = 0;
        this.mDragMaxTouchY = 0;
        this.mDragScrollDistanceX = 0;
        this.mDragScrollDistanceY = 0;
        this.mInitialTouchItemId = -1;
        this.mCanDragH = false;
        this.mCanDragV = false;
        if (z && OooOO0()) {
            SJowARcXwM(z2);
        }
        return OooOO0;
    }

    public final void OooO0o0(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.mLastTouchX = (int) (motionEvent.getX() + 0.5f);
        this.mLastTouchY = (int) (motionEvent.getY() + 0.5f);
        NestedScrollView nestedScrollView = this.mNestedScrollView;
        this.mNestedScrollViewScrollX = nestedScrollView != null ? nestedScrollView.getScrollX() : 0;
        NestedScrollView nestedScrollView2 = this.mNestedScrollView;
        this.mNestedScrollViewScrollY = nestedScrollView2 != null ? nestedScrollView2.getScrollY() : 0;
        this.mDragMinTouchX = Math.min(this.mDragMinTouchX, this.mLastTouchX);
        this.mDragMinTouchY = Math.min(this.mDragMinTouchY, this.mLastTouchY);
        this.mDragMaxTouchX = Math.max(this.mDragMaxTouchX, this.mLastTouchX);
        this.mDragMaxTouchY = Math.max(this.mDragMaxTouchY, this.mLastTouchY);
        int Oooo0 = C8368OooOo0o.Oooo0(this.mRecyclerView);
        if (Oooo0 == 0) {
            int OooO00o = OooO00o();
            int i = this.mDragStartTouchX;
            int i2 = this.mDragMinTouchX;
            int i3 = i - i2;
            int i4 = this.mScrollTouchSlop;
            if (i3 > i4 || this.mDragMaxTouchX - OooO00o > i4) {
                this.mScrollDirMask |= 4;
            }
            if (this.mDragMaxTouchX - i > i4 || OooO00o - i2 > i4) {
                this.mScrollDirMask |= 8;
            }
        } else if (Oooo0 == 1) {
            int OooO0O0 = OooO0O0();
            int i5 = this.mDragStartTouchY;
            int i6 = this.mDragMinTouchY;
            int i7 = i5 - i6;
            int i8 = this.mScrollTouchSlop;
            if (i7 > i8 || this.mDragMaxTouchY - OooO0O0 > i8) {
                this.mScrollDirMask = 1 | this.mScrollDirMask;
            }
            if (this.mDragMaxTouchY - i5 > i8 || OooO0O0 - i6 > i8) {
                this.mScrollDirMask |= 2;
            }
        }
        if (this.mDraggingItemDecorator.OooOOo(OooO00o(), OooO0O0(), false)) {
            OooOOO0 oooOOO0 = this.mSwapTargetItemOperator;
            if (oooOOO0 != null) {
                oooOOO0.OooO0o0(this.mDraggingItemDecorator.OooO0O0(), this.mDraggingItemDecorator.OooO0OO());
            }
            BsUTWEAMAI(recyclerView);
        }
    }

    public final void OooO0oO() {
        C0372OooOO0o findViewHolderForItemId = this.mRecyclerView.findViewHolderForItemId(this.mDraggingItemInfo.eyd3OXAZgV);
        if (findViewHolderForItemId != null) {
            int width = findViewHolderForItemId.itemView.getWidth();
            int height = findViewHolderForItemId.itemView.getHeight();
            C6501OooO0O0 oooO0O0 = this.mDraggingItemInfo;
            if (width != oooO0O0.HISPj7KHQ7 || height != oooO0O0.Wja3o2vx62) {
                C6501OooO0O0 oooO0O02 = new C6501OooO0O0(oooO0O0, findViewHolderForItemId);
                this.mDraggingItemInfo = oooO0O02;
                this.mDraggingItemDecorator.OooOo00(oooO0O02, findViewHolderForItemId);
            }
        }
    }

    public final void OooO0oo(MotionEvent motionEvent) {
        if (this.mInitiateOnLongPress) {
            DxDJysLV5r(this.mRecyclerView, motionEvent, false);
        }
    }

    public final boolean OooOO0() {
        return this.mDraggingItemInfo != null && !this.mHandler.hasMessages(2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        if (r0 != 3) goto L_0x00c7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOO0O(androidx.recyclerview.widget.RecyclerView r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            int r0 = r10.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0031
            if (r0 == r1) goto L_0x002b
            r3 = 2
            if (r0 == r3) goto L_0x0012
            r9 = 3
            if (r0 == r9) goto L_0x002b
            goto L_0x00c7
        L_0x0012:
            boolean r0 = r8.OooOO0()
            if (r0 == 0) goto L_0x001d
            r8.OooO0o0(r9, r10)
            goto L_0x00c8
        L_0x001d:
            boolean r0 = r8.mInitiateOnMove
            if (r0 == 0) goto L_0x0026
            boolean r9 = r8.DxDJysLV5r(r9, r10, r1)
            goto L_0x0027
        L_0x0026:
            r9 = r2
        L_0x0027:
            if (r9 == 0) goto L_0x00c7
            goto L_0x00c8
        L_0x002b:
            boolean r1 = r8.OooO0o(r0, r1)
            goto L_0x00c8
        L_0x0031:
            boolean r0 = r8.OooOO0()
            if (r0 != 0) goto L_0x00c7
            float r0 = r10.getX()
            float r3 = r10.getY()
            androidx.recyclerview.widget.OooOO0o r0 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r9, r0, r3)
            boolean r3 = r0 instanceof oOOO0O0O.o0oo0O0o.C6513cWbN6pumKk
            if (r3 != 0) goto L_0x0049
            goto L_0x00c7
        L_0x0049:
            int r3 = r8.OooO0Oo(r0)
            oOOO0O0O.o0oo0O0o.SJowARcXwM r4 = r8.mWrapperAdapter
            if (r3 < 0) goto L_0x00c7
            int r4 = r4.getItemCount()
            if (r3 < r4) goto L_0x0059
            goto L_0x00c7
        L_0x0059:
            float r3 = r10.getX()
            r4 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r4
            int r3 = (int) r3
            float r5 = r10.getY()
            float r5 = r5 + r4
            int r4 = (int) r5
            boolean r5 = r8.Wja3o2vx62(r0)
            if (r5 != 0) goto L_0x006e
            goto L_0x00c7
        L_0x006e:
            androidx.recyclerview.widget.RecyclerView r5 = r8.mRecyclerView
            int r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0(r5)
            androidx.recyclerview.widget.RecyclerView r6 = r8.mRecyclerView
            androidx.recyclerview.widget.OooO0o0 r6 = r6.getLayoutManager()
            boolean r7 = r6 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r7 == 0) goto L_0x0083
            androidx.recyclerview.widget.GridLayoutManager r6 = (androidx.recyclerview.widget.GridLayoutManager) r6
            int r6 = r6.Wja3o2vx62
            goto L_0x008f
        L_0x0083:
            boolean r7 = r6 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r7 == 0) goto L_0x008e
            androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r6
            int r6 = r6.OooO()
            goto L_0x008f
        L_0x008e:
            r6 = r1
        L_0x008f:
            r8.mLastTouchX = r3
            r8.mInitialTouchX = r3
            r8.mLastTouchY = r4
            r8.mInitialTouchY = r4
            long r3 = r0.getItemId()
            r8.mInitialTouchItemId = r3
            if (r5 == 0) goto L_0x00a6
            if (r5 != r1) goto L_0x00a4
            if (r6 <= r1) goto L_0x00a4
            goto L_0x00a6
        L_0x00a4:
            r0 = r2
            goto L_0x00a7
        L_0x00a6:
            r0 = r1
        L_0x00a7:
            r8.mCanDragH = r0
            if (r5 == r1) goto L_0x00b1
            if (r5 != 0) goto L_0x00b0
            if (r6 <= r1) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r1 = r2
        L_0x00b1:
            r8.mCanDragV = r1
            boolean r0 = r8.mInitiateOnTouch
            if (r0 == 0) goto L_0x00bc
            boolean r2 = r8.DxDJysLV5r(r9, r10, r2)
            goto L_0x00c7
        L_0x00bc:
            boolean r9 = r8.mInitiateOnLongPress
            if (r9 == 0) goto L_0x00c7
            oOOO0O0O.o0oo0O0o.OooO0oO r9 = r8.mHandler
            int r0 = r8.mLongPressTimeout
            r9.eyd3OXAZgV(r10, r0)
        L_0x00c7:
            r1 = r2
        L_0x00c8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0O0o.OooOO0O.OooOO0O(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public final void OooOO0o(C0372OooOO0o oooOO0o) {
        if (oooOO0o == this.HISPj7KHQ7) {
            Log.i(TAG, "a view holder object which is bound to currently dragging item is recycled");
            this.HISPj7KHQ7 = null;
            this.mDraggingItemDecorator.OooO0oo();
            return;
        }
        OooOOO0 oooOOO0 = this.mSwapTargetItemOperator;
        if (oooOOO0 != null) {
            oooOOO0.OooO00o(oooOO0o);
        }
    }

    public final void OooOOO(int i, int i2) {
        if (this.mInScrollByMethod) {
            this.mActualScrollByXAmount = i;
            this.mActualScrollByYAmount = i2;
        } else if (OooOO0()) {
            RecyclerView recyclerView = this.mRecyclerView;
            Runnable runnable = this.mCheckItemSwappingRunnable;
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            recyclerView.postOnAnimationDelayed(runnable, 500);
        }
    }

    public final void OooOOO0(C0372OooOO0o oooOO0o) {
        if (this.HISPj7KHQ7 != null) {
            Log.i(TAG, "a view holder object which is bound to currently dragging item is recycled");
            this.HISPj7KHQ7 = null;
            this.mDraggingItemDecorator.OooO0oo();
        }
        this.HISPj7KHQ7 = oooOO0o;
        C6509OyIbF7L6XB oyIbF7L6XB = this.mDraggingItemDecorator;
        if (oyIbF7L6XB.Wja3o2vx62 == null) {
            oyIbF7L6XB.Wja3o2vx62 = oooOO0o;
            oooOO0o.itemView.setVisibility(4);
            return;
        }
        throw new IllegalStateException("A new view holder is attempt to be assigned before invalidating the older one");
    }

    public final void OooOOOO() {
        RecyclerView.OnScrollListener onScrollListener;
        o0OoOo0 o0oooo0;
        eyd3OXAZgV(true);
        C6506OooO0oO oooO0oO = this.mHandler;
        if (oooO0oO != null) {
            oooO0oO.Wja3o2vx62();
            this.mHandler = null;
        }
        C6514eyd3OXAZgV eyd3oxazgv = this.mEdgeEffectDecorator;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.cWbN6pumKk();
            this.mEdgeEffectDecorator = null;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (!(recyclerView == null || (o0oooo0 = this.mInternalUseOnItemTouchListener) == null)) {
            recyclerView.removeOnItemTouchListener(o0oooo0);
        }
        this.mInternalUseOnItemTouchListener = null;
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (!(recyclerView2 == null || (onScrollListener = this.mInternalUseOnScrollListener) == null)) {
            recyclerView2.removeOnScrollListener(onScrollListener);
        }
        this.mInternalUseOnScrollListener = null;
        OooO oooO = this.mScrollOnDraggingProcess;
        if (oooO != null) {
            oooO.HISPj7KHQ7();
            this.mScrollOnDraggingProcess = null;
        }
        this.mWrapperAdapter = null;
        this.mRecyclerView = null;
        this.mSwapTargetTranslationInterpolator = null;
    }

    public final void OooOOOo() {
        this.mDraggingItemEffectsInfo.HISPj7KHQ7 = 750;
    }

    public final void OooOOo() {
        this.mDraggingItemEffectsInfo.eyd3OXAZgV = 15.0f;
    }

    public final void OooOOo0() {
        this.mDraggingItemEffectsInfo.DxDJysLV5r = 0.8f;
    }

    public final void OooOOoo() {
        this.mDraggingItemEffectsInfo.Wja3o2vx62 = 1.3f;
    }

    public final void OooOo0() {
        this.mInitiateOnMove = false;
    }

    public final void OooOo00() {
        this.mInitiateOnLongPress = true;
    }

    public final C6511SJowARcXwM R7N8DF4OVS(C6386DxDJysLV5r dxDJysLV5r) {
        if (!dxDJysLV5r.hasStableIds()) {
            throw new IllegalArgumentException("The passed adapter does not support stable IDs");
        } else if (this.mWrapperAdapter == null) {
            C6511SJowARcXwM sJowARcXwM = new C6511SJowARcXwM(this, dxDJysLV5r);
            this.mWrapperAdapter = sJowARcXwM;
            return sJowARcXwM;
        } else {
            throw new IllegalStateException("already have a wrapped adapter");
        }
    }

    public final void SJowARcXwM(boolean z) {
        if (OooOO0()) {
            C6506OooO0oO oooO0oO = this.mHandler;
            if (oooO0oO != null) {
                oooO0oO.removeMessages(2);
                this.mHandler.removeMessages(3);
            }
            RecyclerView recyclerView = this.mRecyclerView;
            if (!(recyclerView == null || this.HISPj7KHQ7 == null)) {
                recyclerView.setOverScrollMode(this.mOrigOverScrollMode);
            }
            C6509OyIbF7L6XB oyIbF7L6XB = this.mDraggingItemDecorator;
            if (oyIbF7L6XB != null) {
                oyIbF7L6XB.cWbN6pumKk(this.mItemSettleBackIntoPlaceAnimationDuration);
                this.mDraggingItemDecorator.SJowARcXwM(this.mItemSettleBackIntoPlaceAnimationInterpolator);
                this.mDraggingItemDecorator.OooO00o();
            }
            OooOOO0 oooOOO0 = this.mSwapTargetItemOperator;
            if (oooOOO0 != null) {
                oooOOO0.cWbN6pumKk(this.mItemSettleBackIntoPlaceAnimationDuration);
                this.mDraggingItemDecorator.SJowARcXwM(this.mItemSettleBackIntoPlaceAnimationInterpolator);
                this.mSwapTargetItemOperator.OyIbF7L6XB();
            }
            C6514eyd3OXAZgV eyd3oxazgv = this.mEdgeEffectDecorator;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.OooO0O0();
            }
            OooO oooO = this.mScrollOnDraggingProcess;
            if (oooO != null) {
                oooO.eyd3OXAZgV();
            }
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (!(recyclerView2 == null || recyclerView2.getParent() == null)) {
                this.mRecyclerView.getParent().requestDisallowInterceptTouchEvent(false);
            }
            RecyclerView recyclerView3 = this.mRecyclerView;
            if (recyclerView3 != null) {
                recyclerView3.invalidate();
            }
            this.mDraggableRange = null;
            this.mRootDraggableRange = null;
            this.mDraggingItemDecorator = null;
            this.mSwapTargetItemOperator = null;
            this.HISPj7KHQ7 = null;
            this.mDraggingItemInfo = null;
            this.mComposedAdapterTag = null;
            this.mNestedScrollView = null;
            this.mLastTouchX = 0;
            this.mLastTouchY = 0;
            this.mNestedScrollViewScrollX = 0;
            this.mNestedScrollViewScrollY = 0;
            this.mDragStartTouchX = 0;
            this.mDragStartTouchY = 0;
            this.mDragMinTouchX = 0;
            this.mDragMinTouchY = 0;
            this.mDragMaxTouchX = 0;
            this.mDragMaxTouchY = 0;
            this.mDragScrollDistanceX = 0;
            this.mDragScrollDistanceY = 0;
            this.mCanDragH = false;
            this.mCanDragV = false;
            C6511SJowARcXwM sJowARcXwM = this.mWrapperAdapter;
            if (sJowARcXwM != null) {
                this.mWrapperAdapter.OooO0o0(sJowARcXwM.OooO0OO(), this.mWrapperAdapter.OooO0O0(), z);
            }
        }
    }

    public final boolean Wja3o2vx62(C0372OooOO0o oooOO0o) {
        int adapterPosition = oooOO0o.getAdapterPosition();
        int OoooOOo = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOOo(this.mRecyclerView.getAdapter(), this.mWrapperAdapter, (Object) null, adapterPosition, (C6444HISPj7KHQ7) null);
        if (OoooOOo == -1) {
            return false;
        }
        View view = oooOO0o.itemView;
        view.getTranslationX();
        view.getTranslationY();
        view.getLeft();
        view.getTop();
        C6511SJowARcXwM sJowARcXwM = this.mWrapperAdapter;
        sJowARcXwM.getClass();
        if (((C6497BsUTWEAMAI) oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo00(OoooOOo, sJowARcXwM)) == null) {
            return false;
        }
        C6390eyd3OXAZgV eyd3oxazgv = (C6390eyd3OXAZgV) oooOO0o;
        return oooOO0o.getAdapterPosition() == adapterPosition;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009a, code lost:
        if (r7 == r5) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0162, code lost:
        if (r4 <= r3) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x016a, code lost:
        r5 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0231  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(oOOO0O0O.o0oo0O0o.OooOO0 r18, oOOO0O0O.o0oo0O0o.C6504OooO0o r19, boolean r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 0
            r1.HISPj7KHQ7 = r3
            r4 = -1
            r1.Wja3o2vx62 = r4
            androidx.recyclerview.widget.OooOO0o r5 = r2.eyd3OXAZgV
            if (r5 == 0) goto L_0x0024
            int r5 = r0.OooO0Oo(r5)
            if (r5 == r4) goto L_0x0037
            androidx.recyclerview.widget.OooOO0o r5 = r2.eyd3OXAZgV
            long r5 = r5.getItemId()
            oOOO0O0O.o0oo0O0o.OooO0O0 r7 = r2.Wja3o2vx62
            long r7 = r7.eyd3OXAZgV
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x0037
        L_0x0024:
            int r5 = r2.SJowARcXwM
            r6 = 1
            if (r5 == 0) goto L_0x0170
            if (r5 == r6) goto L_0x0170
            r7 = 2
            if (r5 == r7) goto L_0x009d
            r8 = 3
            if (r5 == r8) goto L_0x009d
            r8 = 4
            if (r5 == r8) goto L_0x003b
            r8 = 5
            if (r5 == r8) goto L_0x003b
        L_0x0037:
            r7 = r3
        L_0x0038:
            r11 = r4
            goto L_0x0215
        L_0x003b:
            if (r20 == 0) goto L_0x003e
        L_0x003d:
            goto L_0x0037
        L_0x003e:
            androidx.recyclerview.widget.OooOO0o r5 = r2.eyd3OXAZgV
            if (r5 != 0) goto L_0x0043
            goto L_0x003d
        L_0x0043:
            int r5 = r2.R7N8DF4OVS
            int r8 = r5 + 1
            oOOO0O0O.o0oo0O0o.OooO0O0 r9 = r2.Wja3o2vx62
            int r10 = r9.HISPj7KHQ7
            int r11 = r10 / 2
            int r11 = r11 + r5
            int r11 = r11 - r6
            int r5 = r5 + r10
            int r5 = r5 - r7
            int r10 = r2.cWbN6pumKk
            int r12 = r10 + 1
            int r9 = r9.Wja3o2vx62
            int r13 = r9 / 2
            int r13 = r13 + r10
            int r13 = r13 - r6
            int r10 = r10 + r9
            int r10 = r10 - r7
            boolean r6 = r2.OyIbF7L6XB
            if (r6 == 0) goto L_0x0078
            androidx.recyclerview.widget.RecyclerView r6 = r2.HISPj7KHQ7
            float r7 = (float) r8
            float r8 = (float) r13
            androidx.recyclerview.widget.OooOO0o r6 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r6, r7, r8)
            androidx.recyclerview.widget.RecyclerView r7 = r2.HISPj7KHQ7
            float r5 = (float) r5
            androidx.recyclerview.widget.OooOO0o r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r7, r5, r8)
            androidx.recyclerview.widget.RecyclerView r7 = r2.HISPj7KHQ7
            float r9 = (float) r11
            androidx.recyclerview.widget.OooOO0o r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r7, r9, r8)
            goto L_0x0094
        L_0x0078:
            androidx.recyclerview.widget.RecyclerView r5 = r2.HISPj7KHQ7
            float r6 = (float) r11
            float r7 = (float) r12
            androidx.recyclerview.widget.OooOO0o r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r5, r6, r7)
            androidx.recyclerview.widget.RecyclerView r7 = r2.HISPj7KHQ7
            float r8 = (float) r13
            androidx.recyclerview.widget.OooOO0o r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r7, r6, r8)
            androidx.recyclerview.widget.RecyclerView r8 = r2.HISPj7KHQ7
            float r9 = (float) r10
            androidx.recyclerview.widget.OooOO0o r6 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r8, r6, r9)
            r16 = r6
            r6 = r5
            r5 = r7
            r7 = r16
        L_0x0094:
            androidx.recyclerview.widget.OooOO0o r8 = r2.eyd3OXAZgV
            if (r7 == r8) goto L_0x0037
            if (r7 == r6) goto L_0x0038
            if (r7 != r5) goto L_0x0037
            goto L_0x0038
        L_0x009d:
            if (r20 == 0) goto L_0x00a0
            goto L_0x0037
        L_0x00a0:
            androidx.recyclerview.widget.RecyclerView r5 = r2.HISPj7KHQ7
            int r8 = r2.DxDJysLV5r
            float r8 = (float) r8
            int r9 = r2.BsUTWEAMAI
            float r9 = (float) r9
            androidx.recyclerview.widget.OooOO0o r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r5, r8, r9)
            if (r5 != 0) goto L_0x016c
            androidx.recyclerview.widget.RecyclerView r5 = r2.HISPj7KHQ7
            androidx.recyclerview.widget.OooO0o0 r5 = r5.getLayoutManager()
            boolean r8 = r5 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r8 == 0) goto L_0x00bd
            androidx.recyclerview.widget.GridLayoutManager r5 = (androidx.recyclerview.widget.GridLayoutManager) r5
            int r5 = r5.Wja3o2vx62
            goto L_0x00c9
        L_0x00bd:
            boolean r8 = r5 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r8 == 0) goto L_0x00c8
            androidx.recyclerview.widget.StaggeredGridLayoutManager r5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r5
            int r5 = r5.OooO()
            goto L_0x00c9
        L_0x00c8:
            r5 = r6
        L_0x00c9:
            androidx.recyclerview.widget.RecyclerView r8 = r2.HISPj7KHQ7
            int r8 = r8.getHeight()
            androidx.recyclerview.widget.RecyclerView r9 = r2.HISPj7KHQ7
            int r9 = r9.getWidth()
            boolean r10 = r2.OyIbF7L6XB
            r11 = 0
            if (r10 == 0) goto L_0x00e1
            androidx.recyclerview.widget.RecyclerView r10 = r2.HISPj7KHQ7
            int r10 = r10.getPaddingLeft()
            goto L_0x00e2
        L_0x00e1:
            r10 = r11
        L_0x00e2:
            boolean r12 = r2.OyIbF7L6XB
            if (r12 != 0) goto L_0x00ed
            androidx.recyclerview.widget.RecyclerView r12 = r2.HISPj7KHQ7
            int r12 = r12.getPaddingTop()
            goto L_0x00ee
        L_0x00ed:
            r12 = r11
        L_0x00ee:
            boolean r13 = r2.OyIbF7L6XB
            if (r13 == 0) goto L_0x00f9
            androidx.recyclerview.widget.RecyclerView r13 = r2.HISPj7KHQ7
            int r13 = r13.getPaddingRight()
            goto L_0x00fa
        L_0x00f9:
            r13 = r11
        L_0x00fa:
            boolean r14 = r2.OyIbF7L6XB
            if (r14 != 0) goto L_0x0105
            androidx.recyclerview.widget.RecyclerView r14 = r2.HISPj7KHQ7
            int r14 = r14.getPaddingBottom()
            goto L_0x0106
        L_0x0105:
            r14 = r11
        L_0x0106:
            int r9 = r9 - r10
            int r9 = r9 - r13
            int r9 = r9 / r5
            int r8 = r8 - r12
            int r8 = r8 - r14
            int r8 = r8 / r5
            int r13 = r2.DxDJysLV5r
            int r14 = r2.BsUTWEAMAI
            oOOO0O0O.o0oo0O0o.OooO0OO r15 = r2.OooO0O0
            int r15 = r15.eyd3OXAZgV()
            oOOO0O0O.o0oo0O0o.OooO0OO r3 = r2.OooO0O0
            int r3 = r3.Wja3o2vx62()
            boolean r4 = r2.OyIbF7L6XB
            if (r4 == 0) goto L_0x0126
            int r4 = r13 - r10
            float r4 = (float) r4
            float r7 = (float) r9
        L_0x0124:
            float r4 = r4 / r7
            goto L_0x012b
        L_0x0126:
            int r4 = r14 - r12
            float r4 = (float) r4
            float r7 = (float) r8
            goto L_0x0124
        L_0x012b:
            int r4 = (int) r4
            int r4 = java.lang.Math.max(r4, r11)
            int r5 = r5 - r6
            int r4 = java.lang.Math.min(r4, r5)
        L_0x0135:
            if (r4 < 0) goto L_0x0169
            boolean r5 = r2.OyIbF7L6XB
            if (r5 == 0) goto L_0x0143
            int r6 = r9 * r4
            int r6 = r6 + r10
            r7 = 2
            int r11 = r9 / 2
            int r11 = r11 + r6
            goto L_0x0145
        L_0x0143:
            r7 = 2
            r11 = r13
        L_0x0145:
            if (r5 != 0) goto L_0x014e
            int r5 = r8 * r4
            int r5 = r5 + r12
            int r6 = r8 / 2
            int r6 = r6 + r5
            goto L_0x014f
        L_0x014e:
            r6 = r14
        L_0x014f:
            androidx.recyclerview.widget.RecyclerView r5 = r2.HISPj7KHQ7
            float r11 = (float) r11
            float r6 = (float) r6
            androidx.recyclerview.widget.OooOO0o r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r5, r11, r6)
            if (r5 == 0) goto L_0x0165
            int r4 = r5.getAdapterPosition()
            r11 = -1
            if (r4 == r11) goto L_0x016a
            if (r4 < r15) goto L_0x016a
            if (r4 > r3) goto L_0x016a
            goto L_0x016d
        L_0x0165:
            r11 = -1
            int r4 = r4 + -1
            goto L_0x0135
        L_0x0169:
            r11 = -1
        L_0x016a:
            r5 = 0
            goto L_0x016d
        L_0x016c:
            r11 = r4
        L_0x016d:
            r7 = r5
            goto L_0x0215
        L_0x0170:
            r11 = r4
            androidx.recyclerview.widget.OooOO0o r3 = r2.eyd3OXAZgV
            if (r3 != 0) goto L_0x0178
            r7 = 0
            goto L_0x0215
        L_0x0178:
            boolean r4 = r2.OooO0OO
            if (r4 != 0) goto L_0x01c3
            if (r20 != 0) goto L_0x01c3
            int r3 = r3.getAdapterPosition()
            boolean r4 = r2.OyIbF7L6XB
            if (r4 == 0) goto L_0x018f
            androidx.recyclerview.widget.OooOO0o r4 = r2.eyd3OXAZgV
            android.view.View r4 = r4.itemView
            int r4 = r4.getTop()
            goto L_0x0197
        L_0x018f:
            androidx.recyclerview.widget.OooOO0o r4 = r2.eyd3OXAZgV
            android.view.View r4 = r4.itemView
            int r4 = r4.getLeft()
        L_0x0197:
            boolean r5 = r2.OyIbF7L6XB
            if (r5 == 0) goto L_0x019e
            int r5 = r2.cWbN6pumKk
            goto L_0x01a0
        L_0x019e:
            int r5 = r2.R7N8DF4OVS
        L_0x01a0:
            if (r5 >= r4) goto L_0x01ac
            if (r3 <= 0) goto L_0x0213
            androidx.recyclerview.widget.RecyclerView r4 = r2.HISPj7KHQ7
            int r3 = r3 - r6
            androidx.recyclerview.widget.OooOO0o r3 = r4.findViewHolderForAdapterPosition(r3)
            goto L_0x0214
        L_0x01ac:
            if (r5 <= r4) goto L_0x0213
            androidx.recyclerview.widget.RecyclerView r4 = r2.HISPj7KHQ7
            androidx.recyclerview.widget.OooO0OO r4 = r4.getAdapter()
            int r4 = r4.getItemCount()
            int r4 = r4 - r6
            if (r3 >= r4) goto L_0x0213
            androidx.recyclerview.widget.RecyclerView r4 = r2.HISPj7KHQ7
            int r3 = r3 + r6
            androidx.recyclerview.widget.OooOO0o r3 = r4.findViewHolderForAdapterPosition(r3)
            goto L_0x0214
        L_0x01c3:
            android.view.View r3 = r3.itemView
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            r4 = 1090519040(0x41000000, float:8.0)
            float r3 = r3 * r4
            oOOO0O0O.o0oo0O0o.OooO0O0 r4 = r2.Wja3o2vx62
            int r4 = r4.HISPj7KHQ7
            float r4 = (float) r4
            r5 = 1045220557(0x3e4ccccd, float:0.2)
            float r4 = r4 * r5
            float r4 = java.lang.Math.min(r4, r3)
            oOOO0O0O.o0oo0O0o.OooO0O0 r6 = r2.Wja3o2vx62
            int r6 = r6.Wja3o2vx62
            float r6 = (float) r6
            float r6 = r6 * r5
            float r3 = java.lang.Math.min(r6, r3)
            int r5 = r2.R7N8DF4OVS
            float r5 = (float) r5
            oOOO0O0O.o0oo0O0o.OooO0O0 r6 = r2.Wja3o2vx62
            int r7 = r6.HISPj7KHQ7
            float r7 = (float) r7
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 * r8
            float r7 = r7 + r5
            int r5 = r2.cWbN6pumKk
            float r5 = (float) r5
            int r6 = r6.Wja3o2vx62
            float r6 = (float) r6
            float r6 = r6 * r8
            float r6 = r6 + r5
            androidx.recyclerview.widget.RecyclerView r5 = r2.HISPj7KHQ7
            float r8 = r7 - r4
            float r9 = r6 - r3
            androidx.recyclerview.widget.OooOO0o r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r5, r8, r9)
            androidx.recyclerview.widget.RecyclerView r8 = r2.HISPj7KHQ7
            float r7 = r7 + r4
            float r6 = r6 + r3
            androidx.recyclerview.widget.OooOO0o r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOoOO(r8, r7, r6)
            if (r5 != r3) goto L_0x0213
            r3 = r5
            goto L_0x0214
        L_0x0213:
            r3 = 0
        L_0x0214:
            r7 = r3
        L_0x0215:
            androidx.recyclerview.widget.OooOO0o r3 = r2.eyd3OXAZgV
            if (r7 != r3) goto L_0x021a
            r7 = 0
        L_0x021a:
            int r3 = r0.OooO0Oo(r7)
            if (r7 == 0) goto L_0x022b
            oOOO0O0O.o0oo0O0o.OooO0OO r2 = r2.OooO00o
            if (r2 == 0) goto L_0x022b
            boolean r2 = r2.HISPj7KHQ7(r3)
            if (r2 != 0) goto L_0x022b
            r7 = 0
        L_0x022b:
            r1.HISPj7KHQ7 = r7
            if (r7 == 0) goto L_0x0231
            r4 = r3
            goto L_0x0232
        L_0x0231:
            r4 = r11
        L_0x0232:
            r1.Wja3o2vx62 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0O0o.OooOO0O.cWbN6pumKk(oOOO0O0O.o0oo0O0o.OooOO0, oOOO0O0O.o0oo0O0o.OooO0o, boolean):void");
    }

    public final void eyd3OXAZgV(boolean z) {
        OooO0o(3, false);
        if (z) {
            SJowARcXwM(false);
        } else if (OooOO0()) {
            C6506OooO0oO oooO0oO = this.mHandler;
            if (!oooO0oO.hasMessages(2)) {
                oooO0oO.sendEmptyMessage(2);
            }
        }
    }
}
