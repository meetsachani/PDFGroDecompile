package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import oOOO0O0O.OooOooO.OooOO0;

/* renamed from: oOOO0O0O.OooOooo.OoooOOO  reason: case insensitive filesystem */
public abstract class C0545OoooOOO implements OooOO0 {
    private static final boolean DEBUG = false;
    private static final String TAG = "ListPopupWindow";
    private static Method sClipToWindowEnabledMethod;
    private static Method sGetMaxAvailableHeightMethod;
    private static Method sSetEpicenterBoundsMethod;
    public final C0542OoooO00 BsUTWEAMAI = new C0542OoooO00(this, 1);
    public final OooOOO0 DxDJysLV5r;
    public C0534Oooo0O0 HISPj7KHQ7;
    public final Handler Wja3o2vx62;
    public final int eyd3OXAZgV = Integer.MAX_VALUE;
    private ListAdapter mAdapter;
    private Context mContext;
    private boolean mDropDownAlwaysVisible = false;
    private View mDropDownAnchorView;
    private int mDropDownGravity = 0;
    private int mDropDownHeight = -2;
    private int mDropDownHorizontalOffset;
    private Drawable mDropDownListHighlight;
    private int mDropDownVerticalOffset;
    private boolean mDropDownVerticalOffsetSet;
    private int mDropDownWidth = -2;
    private int mDropDownWindowLayoutType = 1002;
    private Rect mEpicenterBounds;
    private boolean mForceIgnoreOutsideTouch = false;
    private final C0543OoooO0O mHideSelector = new C0543OoooO0O(this);
    private boolean mIsAnimatedFromAnchor = true;
    private AdapterView.OnItemClickListener mItemClickListener;
    private AdapterView.OnItemSelectedListener mItemSelectedListener;
    private boolean mModal;
    private DataSetObserver mObserver;
    private boolean mOverlapAnchor;
    private boolean mOverlapAnchorSet;
    private int mPromptPosition = 0;
    private View mPromptView;
    private final C0544OoooOO0 mScrollListener = new C0544OoooOO0(this);
    private Runnable mShowDropDownRunnable;
    private final Rect mTempRect = new Rect();
    private final o000oOoO mTouchInterceptor = new o000oOoO(this);

    static {
        Class<PopupWindow> cls = PopupWindow.class;
        try {
            sClipToWindowEnabledMethod = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
        } catch (NoSuchMethodException unused) {
            Log.i(TAG, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
        }
        try {
            sGetMaxAvailableHeightMethod = cls.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, Boolean.TYPE});
        } catch (NoSuchMethodException unused2) {
            Log.i(TAG, "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
        }
        try {
            sSetEpicenterBoundsMethod = cls.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
        } catch (NoSuchMethodException unused3) {
            Log.i(TAG, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
        }
    }

    public C0545OoooOOO(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mContext = context;
        this.Wja3o2vx62 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ListPopupWindow, i, i2);
        this.mDropDownHorizontalOffset = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.mDropDownVerticalOffset = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.mDropDownVerticalOffsetSet = true;
        }
        obtainStyledAttributes.recycle();
        OooOOO0 oooOOO0 = new OooOOO0(context, attributeSet, i, i2);
        this.DxDJysLV5r = oooOOO0;
        oooOOO0.setInputMethodMode(1);
    }

    public final C0534Oooo0O0 BsUTWEAMAI() {
        return this.HISPj7KHQ7;
    }

    public final int DxDJysLV5r() {
        return this.mDropDownHorizontalOffset;
    }

    public final boolean HISPj7KHQ7() {
        return this.DxDJysLV5r.isShowing();
    }

    public final void OooO(int i) {
        this.mDropDownVerticalOffset = i;
        this.mDropDownVerticalOffsetSet = true;
    }

    public final void OooO00o(Drawable drawable) {
        this.DxDJysLV5r.setBackgroundDrawable(drawable);
    }

    public final void OooO0O0(int i) {
        Drawable background = this.DxDJysLV5r.getBackground();
        if (background != null) {
            background.getPadding(this.mTempRect);
            Rect rect = this.mTempRect;
            this.mDropDownWidth = rect.left + rect.right + i;
            return;
        }
        this.mDropDownWidth = i;
    }

    public final void OooO0OO(int i) {
        this.mDropDownHorizontalOffset = i;
    }

    public final void OooO0Oo() {
        this.DxDJysLV5r.setInputMethodMode(2);
    }

    public final void OooO0o(PopupWindow.OnDismissListener onDismissListener) {
        this.DxDJysLV5r.setOnDismissListener(onDismissListener);
    }

    public final void OooO0o0() {
        this.mModal = true;
        this.DxDJysLV5r.setFocusable(true);
    }

    public final void OooO0oO(AdapterView.OnItemClickListener onItemClickListener) {
        this.mItemClickListener = onItemClickListener;
    }

    public final void OooO0oo() {
        this.mPromptPosition = 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: oOOO0O0O.OooOooo.Oooo0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: oOOO0O0O.OooOooo.Oooo0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: oOOO0O0O.OooOooo.Oooo0O0} */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0139, code lost:
        if (r10 != -1) goto L_0x013b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void OooOO0() {
        /*
            r14 = this;
            r0 = 0
            oOOO0O0O.OooOooo.Oooo0O0 r1 = r14.HISPj7KHQ7
            oOOO0O0O.OooOooo.OooOOO0 r2 = r14.DxDJysLV5r
            r3 = 1
            java.lang.String r4 = "ListPopupWindow"
            r5 = -1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != 0) goto L_0x00bb
            android.content.Context r1 = r14.mContext
            oOOO0O0O.OooOooo.OoooO00 r7 = new oOOO0O0O.OooOooo.OoooO00
            r7.<init>(r14, r0)
            r14.mShowDropDownRunnable = r7
            boolean r7 = r14.mModal
            r7 = r7 ^ r3
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.Wja3o2vx62(r1, r7)
            r14.HISPj7KHQ7 = r7
            android.graphics.drawable.Drawable r8 = r14.mDropDownListHighlight
            if (r8 == 0) goto L_0x0026
            r7.setSelector(r8)
        L_0x0026:
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            android.widget.ListAdapter r8 = r14.mAdapter
            r7.setAdapter(r8)
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            android.widget.AdapterView$OnItemClickListener r8 = r14.mItemClickListener
            r7.setOnItemClickListener(r8)
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            r7.setFocusable(r3)
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            r7.setFocusableInTouchMode(r3)
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            oOOO0O0O.OooOooo.OoooO0 r8 = new oOOO0O0O.OooOooo.OoooO0
            r8.<init>(r14, r0)
            r7.setOnItemSelectedListener(r8)
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            oOOO0O0O.OooOooo.OoooOO0 r8 = r14.mScrollListener
            r7.setOnScrollListener(r8)
            android.widget.AdapterView$OnItemSelectedListener r7 = r14.mItemSelectedListener
            if (r7 == 0) goto L_0x0058
            oOOO0O0O.OooOooo.Oooo0O0 r8 = r14.HISPj7KHQ7
            r8.setOnItemSelectedListener(r7)
        L_0x0058:
            oOOO0O0O.OooOooo.Oooo0O0 r7 = r14.HISPj7KHQ7
            android.view.View r8 = r14.mPromptView
            if (r8 == 0) goto L_0x00b6
            android.widget.LinearLayout r9 = new android.widget.LinearLayout
            r9.<init>(r1)
            r9.setOrientation(r3)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r10 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r5, r0, r10)
            int r10 = r14.mPromptPosition
            if (r10 == 0) goto L_0x008e
            if (r10 == r3) goto L_0x0087
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid hint position "
            r1.<init>(r7)
            int r7 = r14.mPromptPosition
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r4, r1)
            goto L_0x0094
        L_0x0087:
            r9.addView(r7, r1)
            r9.addView(r8)
            goto L_0x0094
        L_0x008e:
            r9.addView(r8)
            r9.addView(r7, r1)
        L_0x0094:
            int r1 = r14.mDropDownWidth
            if (r1 < 0) goto L_0x009a
            r7 = r6
            goto L_0x009c
        L_0x009a:
            r1 = r0
            r7 = r1
        L_0x009c:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r7)
            r8.measure(r1, r0)
            android.view.ViewGroup$LayoutParams r1 = r8.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            int r7 = r8.getMeasuredHeight()
            int r8 = r1.topMargin
            int r7 = r7 + r8
            int r1 = r1.bottomMargin
            int r7 = r7 + r1
            r1 = r7
            r7 = r9
            goto L_0x00b7
        L_0x00b6:
            r1 = r0
        L_0x00b7:
            r2.setContentView(r7)
            goto L_0x00d7
        L_0x00bb:
            android.view.View r1 = r2.getContentView()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.view.View r1 = r14.mPromptView
            if (r1 == 0) goto L_0x00d6
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r7 = (android.widget.LinearLayout.LayoutParams) r7
            int r1 = r1.getMeasuredHeight()
            int r8 = r7.topMargin
            int r1 = r1 + r8
            int r7 = r7.bottomMargin
            int r1 = r1 + r7
            goto L_0x00d7
        L_0x00d6:
            r1 = r0
        L_0x00d7:
            android.graphics.drawable.Drawable r7 = r2.getBackground()
            if (r7 == 0) goto L_0x00f1
            android.graphics.Rect r8 = r14.mTempRect
            r7.getPadding(r8)
            android.graphics.Rect r7 = r14.mTempRect
            int r8 = r7.top
            int r7 = r7.bottom
            int r7 = r7 + r8
            boolean r9 = r14.mDropDownVerticalOffsetSet
            if (r9 != 0) goto L_0x00f7
            int r8 = -r8
            r14.mDropDownVerticalOffset = r8
            goto L_0x00f7
        L_0x00f1:
            android.graphics.Rect r7 = r14.mTempRect
            r7.setEmpty()
            r7 = r0
        L_0x00f7:
            int r8 = r2.getInputMethodMode()
            r9 = 2
            if (r8 != r9) goto L_0x0100
            r8 = r3
            goto L_0x0101
        L_0x0100:
            r8 = r0
        L_0x0101:
            android.view.View r10 = r14.mDropDownAnchorView
            int r11 = r14.mDropDownVerticalOffset
            java.lang.reflect.Method r12 = sGetMaxAvailableHeightMethod
            if (r12 == 0) goto L_0x0125
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)     // Catch:{ Exception -> 0x0120 }
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch:{ Exception -> 0x0120 }
            java.lang.Object[] r8 = new java.lang.Object[]{r10, r13, r8}     // Catch:{ Exception -> 0x0120 }
            java.lang.Object r8 = r12.invoke(r2, r8)     // Catch:{ Exception -> 0x0120 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ Exception -> 0x0120 }
            int r8 = r8.intValue()     // Catch:{ Exception -> 0x0120 }
            goto L_0x0129
        L_0x0120:
            java.lang.String r8 = "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version."
            android.util.Log.i(r4, r8)
        L_0x0125:
            int r8 = r2.getMaxAvailableHeight(r10, r11)
        L_0x0129:
            boolean r10 = r14.mDropDownAlwaysVisible
            r11 = -2
            if (r10 != 0) goto L_0x016f
            int r10 = r14.mDropDownHeight
            if (r10 != r5) goto L_0x0133
            goto L_0x016f
        L_0x0133:
            int r10 = r14.mDropDownWidth
            if (r10 == r11) goto L_0x0140
            r6 = 1073741824(0x40000000, float:2.0)
            if (r10 == r5) goto L_0x0140
        L_0x013b:
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r6)
            goto L_0x0155
        L_0x0140:
            android.content.Context r10 = r14.mContext
            android.content.res.Resources r10 = r10.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            int r10 = r10.widthPixels
            android.graphics.Rect r12 = r14.mTempRect
            int r13 = r12.left
            int r12 = r12.right
            int r13 = r13 + r12
            int r10 = r10 - r13
            goto L_0x013b
        L_0x0155:
            oOOO0O0O.OooOooo.Oooo0O0 r10 = r14.HISPj7KHQ7
            int r8 = r8 - r1
            int r6 = r10.HISPj7KHQ7(r6, r8)
            if (r6 <= 0) goto L_0x016d
            oOOO0O0O.OooOooo.Oooo0O0 r8 = r14.HISPj7KHQ7
            int r8 = r8.getPaddingTop()
            oOOO0O0O.OooOooo.Oooo0O0 r10 = r14.HISPj7KHQ7
            int r10 = r10.getPaddingBottom()
            int r10 = r10 + r8
            int r10 = r10 + r7
            int r1 = r1 + r10
        L_0x016d:
            int r6 = r6 + r1
            goto L_0x0171
        L_0x016f:
            int r6 = r8 + r7
        L_0x0171:
            oOOO0O0O.OooOooo.OooOOO0 r1 = r14.DxDJysLV5r
            int r1 = r1.getInputMethodMode()
            if (r1 != r9) goto L_0x017b
            r1 = r3
            goto L_0x017c
        L_0x017b:
            r1 = r0
        L_0x017c:
            int r7 = r14.mDropDownWindowLayoutType
            r2.setWindowLayoutType(r7)
            boolean r7 = r2.isShowing()
            if (r7 == 0) goto L_0x01ef
            android.view.View r4 = r14.mDropDownAnchorView
            int r7 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            boolean r4 = r4.isAttachedToWindow()
            if (r4 != 0) goto L_0x0192
            return
        L_0x0192:
            int r4 = r14.mDropDownWidth
            if (r4 != r5) goto L_0x0198
            r4 = r5
            goto L_0x01a0
        L_0x0198:
            if (r4 != r11) goto L_0x01a0
            android.view.View r4 = r14.mDropDownAnchorView
            int r4 = r4.getWidth()
        L_0x01a0:
            int r7 = r14.mDropDownHeight
            if (r7 != r5) goto L_0x01c6
            if (r1 == 0) goto L_0x01a7
            goto L_0x01a8
        L_0x01a7:
            r6 = r5
        L_0x01a8:
            if (r1 == 0) goto L_0x01b8
            int r1 = r14.mDropDownWidth
            if (r1 != r5) goto L_0x01b0
            r1 = r5
            goto L_0x01b1
        L_0x01b0:
            r1 = r0
        L_0x01b1:
            r2.setWidth(r1)
            r2.setHeight(r0)
            goto L_0x01ca
        L_0x01b8:
            int r1 = r14.mDropDownWidth
            if (r1 != r5) goto L_0x01be
            r1 = r5
            goto L_0x01bf
        L_0x01be:
            r1 = r0
        L_0x01bf:
            r2.setWidth(r1)
            r2.setHeight(r5)
            goto L_0x01ca
        L_0x01c6:
            if (r7 != r11) goto L_0x01c9
            goto L_0x01ca
        L_0x01c9:
            r6 = r7
        L_0x01ca:
            boolean r1 = r14.mForceIgnoreOutsideTouch
            if (r1 != 0) goto L_0x01d3
            boolean r1 = r14.mDropDownAlwaysVisible
            if (r1 != 0) goto L_0x01d3
            r0 = r3
        L_0x01d3:
            r2.setOutsideTouchable(r0)
            android.view.View r3 = r14.mDropDownAnchorView
            int r0 = r14.mDropDownHorizontalOffset
            int r1 = r14.mDropDownVerticalOffset
            if (r4 >= 0) goto L_0x01e0
            r7 = r5
            goto L_0x01e1
        L_0x01e0:
            r7 = r4
        L_0x01e1:
            if (r6 >= 0) goto L_0x01e5
            r8 = r5
            goto L_0x01e6
        L_0x01e5:
            r8 = r6
        L_0x01e6:
            r4 = r0
            r5 = r1
            r6 = r7
            r7 = r8
            r2.update(r3, r4, r5, r6, r7)
            goto L_0x027f
        L_0x01ef:
            int r1 = r14.mDropDownWidth
            if (r1 != r5) goto L_0x01f5
            r1 = r5
            goto L_0x01fd
        L_0x01f5:
            if (r1 != r11) goto L_0x01fd
            android.view.View r1 = r14.mDropDownAnchorView
            int r1 = r1.getWidth()
        L_0x01fd:
            int r7 = r14.mDropDownHeight
            if (r7 != r5) goto L_0x0203
            r6 = r5
            goto L_0x0207
        L_0x0203:
            if (r7 != r11) goto L_0x0206
            goto L_0x0207
        L_0x0206:
            r6 = r7
        L_0x0207:
            r2.setWidth(r1)
            r2.setHeight(r6)
            java.lang.reflect.Method r1 = sClipToWindowEnabledMethod
            if (r1 == 0) goto L_0x0220
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x021b }
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch:{ Exception -> 0x021b }
            r1.invoke(r2, r6)     // Catch:{ Exception -> 0x021b }
            goto L_0x0220
        L_0x021b:
            java.lang.String r1 = "Could not call setClipToScreenEnabled() on PopupWindow. Oh well."
            android.util.Log.i(r4, r1)
        L_0x0220:
            boolean r1 = r14.mForceIgnoreOutsideTouch
            if (r1 != 0) goto L_0x0229
            boolean r1 = r14.mDropDownAlwaysVisible
            if (r1 != 0) goto L_0x0229
            r0 = r3
        L_0x0229:
            r2.setOutsideTouchable(r0)
            oOOO0O0O.OooOooo.o000oOoO r0 = r14.mTouchInterceptor
            r2.setTouchInterceptor(r0)
            boolean r0 = r14.mOverlapAnchorSet
            if (r0 == 0) goto L_0x023a
            boolean r0 = r14.mOverlapAnchor
            r2.setOverlapAnchor(r0)
        L_0x023a:
            java.lang.reflect.Method r0 = sSetEpicenterBoundsMethod
            if (r0 == 0) goto L_0x024e
            android.graphics.Rect r1 = r14.mEpicenterBounds     // Catch:{ Exception -> 0x0248 }
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch:{ Exception -> 0x0248 }
            r0.invoke(r2, r1)     // Catch:{ Exception -> 0x0248 }
            goto L_0x024e
        L_0x0248:
            r0 = move-exception
            java.lang.String r1 = "Could not invoke setEpicenterBounds on PopupWindow"
            android.util.Log.e(r4, r1, r0)
        L_0x024e:
            android.view.View r0 = r14.mDropDownAnchorView
            int r1 = r14.mDropDownHorizontalOffset
            int r4 = r14.mDropDownVerticalOffset
            int r6 = r14.mDropDownGravity
            r2.showAsDropDown(r0, r1, r4, r6)
            oOOO0O0O.OooOooo.Oooo0O0 r0 = r14.HISPj7KHQ7
            r0.setSelection(r5)
            boolean r0 = r14.mModal
            if (r0 == 0) goto L_0x026a
            oOOO0O0O.OooOooo.Oooo0O0 r0 = r14.HISPj7KHQ7
            boolean r0 = r0.isInTouchMode()
            if (r0 == 0) goto L_0x0274
        L_0x026a:
            oOOO0O0O.OooOooo.Oooo0O0 r0 = r14.HISPj7KHQ7
            if (r0 == 0) goto L_0x0274
            r0.eyd3OXAZgV(r3)
            r0.requestLayout()
        L_0x0274:
            boolean r0 = r14.mModal
            if (r0 != 0) goto L_0x027f
            android.os.Handler r0 = r14.Wja3o2vx62
            oOOO0O0O.OooOooo.OoooO0O r1 = r14.mHideSelector
            r0.post(r1)
        L_0x027f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0545OoooOOO.OooOO0():void");
    }

    public final void OyIbF7L6XB(View view) {
        this.mDropDownAnchorView = view;
    }

    public final int R7N8DF4OVS() {
        if (!this.mDropDownVerticalOffsetSet) {
            return 0;
        }
        return this.mDropDownVerticalOffset;
    }

    public void SJowARcXwM(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.mObserver;
        if (dataSetObserver == null) {
            this.mObserver = new C0540OoooO(this, 0);
        } else {
            ListAdapter listAdapter2 = this.mAdapter;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.mAdapter = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.mObserver);
        }
        C0534Oooo0O0 oooo0O0 = this.HISPj7KHQ7;
        if (oooo0O0 != null) {
            oooo0O0.setAdapter(this.mAdapter);
        }
    }

    public C0534Oooo0O0 Wja3o2vx62(Context context, boolean z) {
        return new C0534Oooo0O0(context, z);
    }

    public final int cWbN6pumKk() {
        return this.mDropDownWidth;
    }

    public final void dismiss() {
        OooOOO0 oooOOO0 = this.DxDJysLV5r;
        oooOOO0.dismiss();
        View view = this.mPromptView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.mPromptView);
            }
        }
        oooOOO0.setContentView((View) null);
        this.HISPj7KHQ7 = null;
        this.Wja3o2vx62.removeCallbacks(this.BsUTWEAMAI);
    }

    public final View eyd3OXAZgV() {
        return this.mDropDownAnchorView;
    }
}
