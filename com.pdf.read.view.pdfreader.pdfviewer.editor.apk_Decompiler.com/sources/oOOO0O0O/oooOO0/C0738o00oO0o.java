package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import oOOO0O0O.OooOooo.C0540OoooO;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO00.OooOo00;

/* renamed from: oOOO0O0O.OoooO0.o00oO0o  reason: case insensitive filesystem */
public class C0738o00oO0o implements OooOo00 {
    private static final boolean DEBUG = false;
    private static final String TAG = "ListPopupWindow";
    private static Method sGetMaxAvailableHeightMethod;
    private static Method sSetClipToWindowEnabledMethod;
    private static Method sSetEpicenterBoundsMethod;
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
    private final C0737o00o0O mHideSelector = new C0737o00o0O(this);
    private AdapterView.OnItemClickListener mItemClickListener;
    private AdapterView.OnItemSelectedListener mItemSelectedListener;
    private boolean mModal;
    private DataSetObserver mObserver;
    private boolean mOverlapAnchor;
    private boolean mOverlapAnchorSet;
    private int mPromptPosition = 0;
    private View mPromptView;
    private final C0739o00ooo mScrollListener = new C0739o00ooo(this);
    private Runnable mShowDropDownRunnable;
    private final Rect mTempRect = new Rect();
    private final oo000o mTouchInterceptor = new oo000o(this);
    public final int o0000OO = Integer.MAX_VALUE;
    public C0718Oooooo o0000OO0;
    public final o00O0O o0000OOO = new o00O0O(this, 1);
    public final Handler o0000OOo;
    public final C0685OooOo0O o0000Oo0;

    static {
        Class<PopupWindow> cls = PopupWindow.class;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                sSetClipToWindowEnabledMethod = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException unused) {
                Log.i(TAG, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                sSetEpicenterBoundsMethod = cls.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
                Log.i(TAG, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public C0738o00oO0o(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mContext = context;
        this.o0000OOo = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.OooO0o, i, i2);
        this.mDropDownHorizontalOffset = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.mDropDownVerticalOffset = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.mDropDownVerticalOffsetSet = true;
        }
        obtainStyledAttributes.recycle();
        C0685OooOo0O oooOo0O = new C0685OooOo0O(context, attributeSet, i, i2);
        this.o0000Oo0 = oooOo0O;
        oooOo0O.setInputMethodMode(1);
    }

    public final C0718Oooooo BsUTWEAMAI() {
        return this.o0000OO0;
    }

    public final boolean HISPj7KHQ7() {
        return this.o0000Oo0.isShowing();
    }

    public final int OooO() {
        return this.mDropDownWidth;
    }

    public final int OooO0OO() {
        if (!this.mDropDownVerticalOffsetSet) {
            return 0;
        }
        return this.mDropDownVerticalOffset;
    }

    public final void OooO0o(Drawable drawable) {
        this.o0000Oo0.setBackgroundDrawable(drawable);
    }

    public void OooO0o0(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.mObserver;
        if (dataSetObserver == null) {
            this.mObserver = new C0540OoooO(this, 1);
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
        C0718Oooooo oooooo = this.o0000OO0;
        if (oooooo != null) {
            oooooo.setAdapter(this.mAdapter);
        }
    }

    public C0718Oooooo OooO0oO(Context context, boolean z) {
        return new C0718Oooooo(context, z);
    }

    public final View OooO0oo() {
        return this.mDropDownAnchorView;
    }

    public final boolean OooOO0() {
        return this.mModal;
    }

    public final void OooOO0O(View view) {
        this.mDropDownAnchorView = view;
    }

    public final void OooOO0o(int i) {
        Drawable background = this.o0000Oo0.getBackground();
        if (background != null) {
            background.getPadding(this.mTempRect);
            Rect rect = this.mTempRect;
            this.mDropDownWidth = rect.left + rect.right + i;
            return;
        }
        this.mDropDownWidth = i;
    }

    public final void OooOOO(Rect rect) {
        this.mEpicenterBounds = rect != null ? new Rect(rect) : null;
    }

    public final void OooOOO0(int i) {
        this.mDropDownGravity = i;
    }

    public final void OooOOOO() {
        this.mModal = true;
        this.o0000Oo0.setFocusable(true);
    }

    public final void OooOOOo(AdapterView.OnItemClickListener onItemClickListener) {
        this.mItemClickListener = onItemClickListener;
    }

    public final void OooOOo() {
        this.mOverlapAnchorSet = true;
        this.mOverlapAnchor = true;
    }

    public final void OooOOo0(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.mItemSelectedListener = onItemSelectedListener;
    }

    public final void OooOOoo() {
        this.mPromptPosition = 0;
    }

    public final Drawable R7N8DF4OVS() {
        return this.o0000Oo0.getBackground();
    }

    public final void SJowARcXwM(int i) {
        this.mDropDownVerticalOffset = i;
        this.mDropDownVerticalOffsetSet = true;
    }

    public final int Wja3o2vx62() {
        return this.mDropDownHorizontalOffset;
    }

    public final void dismiss() {
        C0685OooOo0O oooOo0O = this.o0000Oo0;
        oooOo0O.dismiss();
        View view = this.mPromptView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.mPromptView);
            }
        }
        oooOo0O.setContentView((View) null);
        this.o0000OO0 = null;
        this.o0000OOo.removeCallbacks(this.o0000OOO);
    }

    public final void eyd3OXAZgV(int i) {
        this.mDropDownHorizontalOffset = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: oOOO0O0O.OoooO0.Oooooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: oOOO0O0O.OoooO0.Oooooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: oOOO0O0O.OoooO0.Oooooo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void show() {
        /*
            r14 = this;
            oOOO0O0O.OoooO0.Oooooo r0 = r14.o0000OO0
            oOOO0O0O.OoooO0.OooOo0O r1 = r14.o0000Oo0
            r2 = 0
            r3 = 1
            java.lang.String r4 = "ListPopupWindow"
            r5 = -1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L_0x00bd
            android.content.Context r0 = r14.mContext
            oOOO0O0O.OoooO0.o00O0O r7 = new oOOO0O0O.OoooO0.o00O0O
            r8 = 0
            r7.<init>(r14, r8)
            r14.mShowDropDownRunnable = r7
            boolean r7 = r14.mModal
            r7 = r7 ^ r3
            oOOO0O0O.OoooO0.Oooooo r7 = r14.OooO0oO(r0, r7)
            r14.o0000OO0 = r7
            android.graphics.drawable.Drawable r8 = r14.mDropDownListHighlight
            if (r8 == 0) goto L_0x0027
            r7.setSelector(r8)
        L_0x0027:
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            android.widget.ListAdapter r8 = r14.mAdapter
            r7.setAdapter(r8)
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            android.widget.AdapterView$OnItemClickListener r8 = r14.mItemClickListener
            r7.setOnItemClickListener(r8)
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            r7.setFocusable(r3)
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            r7.setFocusableInTouchMode(r3)
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            oOOO0O0O.OooOooo.OoooO0 r8 = new oOOO0O0O.OooOooo.OoooO0
            r9 = 1
            r8.<init>(r14, r9)
            r7.setOnItemSelectedListener(r8)
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            oOOO0O0O.OoooO0.o00ooo r8 = r14.mScrollListener
            r7.setOnScrollListener(r8)
            android.widget.AdapterView$OnItemSelectedListener r7 = r14.mItemSelectedListener
            if (r7 == 0) goto L_0x005a
            oOOO0O0O.OoooO0.Oooooo r8 = r14.o0000OO0
            r8.setOnItemSelectedListener(r7)
        L_0x005a:
            oOOO0O0O.OoooO0.Oooooo r7 = r14.o0000OO0
            android.view.View r8 = r14.mPromptView
            if (r8 == 0) goto L_0x00b8
            android.widget.LinearLayout r9 = new android.widget.LinearLayout
            r9.<init>(r0)
            r9.setOrientation(r3)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r10 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r5, r2, r10)
            int r10 = r14.mPromptPosition
            if (r10 == 0) goto L_0x0090
            if (r10 == r3) goto L_0x0089
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid hint position "
            r0.<init>(r7)
            int r7 = r14.mPromptPosition
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r4, r0)
            goto L_0x0096
        L_0x0089:
            r9.addView(r7, r0)
            r9.addView(r8)
            goto L_0x0096
        L_0x0090:
            r9.addView(r8)
            r9.addView(r7, r0)
        L_0x0096:
            int r0 = r14.mDropDownWidth
            if (r0 < 0) goto L_0x009c
            r7 = r6
            goto L_0x009e
        L_0x009c:
            r0 = r2
            r7 = r0
        L_0x009e:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r7)
            r8.measure(r0, r2)
            android.view.ViewGroup$LayoutParams r0 = r8.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            int r7 = r8.getMeasuredHeight()
            int r8 = r0.topMargin
            int r7 = r7 + r8
            int r0 = r0.bottomMargin
            int r7 = r7 + r0
            r0 = r7
            r7 = r9
            goto L_0x00b9
        L_0x00b8:
            r0 = r2
        L_0x00b9:
            r1.setContentView(r7)
            goto L_0x00d9
        L_0x00bd:
            android.view.View r0 = r1.getContentView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r0 = r14.mPromptView
            if (r0 == 0) goto L_0x00d8
            android.view.ViewGroup$LayoutParams r7 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r7 = (android.widget.LinearLayout.LayoutParams) r7
            int r0 = r0.getMeasuredHeight()
            int r8 = r7.topMargin
            int r0 = r0 + r8
            int r7 = r7.bottomMargin
            int r0 = r0 + r7
            goto L_0x00d9
        L_0x00d8:
            r0 = r2
        L_0x00d9:
            android.graphics.drawable.Drawable r7 = r1.getBackground()
            if (r7 == 0) goto L_0x00f3
            android.graphics.Rect r8 = r14.mTempRect
            r7.getPadding(r8)
            android.graphics.Rect r7 = r14.mTempRect
            int r8 = r7.top
            int r7 = r7.bottom
            int r7 = r7 + r8
            boolean r9 = r14.mDropDownVerticalOffsetSet
            if (r9 != 0) goto L_0x00f9
            int r8 = -r8
            r14.mDropDownVerticalOffset = r8
            goto L_0x00f9
        L_0x00f3:
            android.graphics.Rect r7 = r14.mTempRect
            r7.setEmpty()
            r7 = r2
        L_0x00f9:
            int r8 = r1.getInputMethodMode()
            r9 = 2
            if (r8 != r9) goto L_0x0102
            r8 = r3
            goto L_0x0103
        L_0x0102:
            r8 = r2
        L_0x0103:
            android.view.View r10 = r14.mDropDownAnchorView
            int r11 = r14.mDropDownVerticalOffset
            int r8 = oOOO0O0O.OoooO0.o00Oo0.HISPj7KHQ7(r1, r10, r11, r8)
            boolean r10 = r14.mDropDownAlwaysVisible
            r11 = -2
            if (r10 != 0) goto L_0x016d
            int r10 = r14.mDropDownHeight
            if (r10 != r5) goto L_0x0115
            goto L_0x016d
        L_0x0115:
            int r10 = r14.mDropDownWidth
            if (r10 == r11) goto L_0x013b
            r6 = 1073741824(0x40000000, float:2.0)
            if (r10 == r5) goto L_0x0122
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r6)
            goto L_0x0153
        L_0x0122:
            android.content.Context r10 = r14.mContext
            android.content.res.Resources r10 = r10.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            int r10 = r10.widthPixels
            android.graphics.Rect r12 = r14.mTempRect
            int r13 = r12.left
            int r12 = r12.right
            int r13 = r13 + r12
            int r10 = r10 - r13
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r6)
            goto L_0x0153
        L_0x013b:
            android.content.Context r10 = r14.mContext
            android.content.res.Resources r10 = r10.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            int r10 = r10.widthPixels
            android.graphics.Rect r12 = r14.mTempRect
            int r13 = r12.left
            int r12 = r12.right
            int r13 = r13 + r12
            int r10 = r10 - r13
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r6)
        L_0x0153:
            oOOO0O0O.OoooO0.Oooooo r10 = r14.o0000OO0
            int r8 = r8 - r0
            int r6 = r10.HISPj7KHQ7(r6, r8)
            if (r6 <= 0) goto L_0x016b
            oOOO0O0O.OoooO0.Oooooo r8 = r14.o0000OO0
            int r8 = r8.getPaddingTop()
            oOOO0O0O.OoooO0.Oooooo r10 = r14.o0000OO0
            int r10 = r10.getPaddingBottom()
            int r10 = r10 + r8
            int r10 = r10 + r7
            int r0 = r0 + r10
        L_0x016b:
            int r6 = r6 + r0
            goto L_0x016f
        L_0x016d:
            int r6 = r8 + r7
        L_0x016f:
            oOOO0O0O.OoooO0.OooOo0O r0 = r14.o0000Oo0
            int r0 = r0.getInputMethodMode()
            if (r0 != r9) goto L_0x0179
            r0 = r3
            goto L_0x017a
        L_0x0179:
            r0 = r2
        L_0x017a:
            int r7 = r14.mDropDownWindowLayoutType
            r1.setWindowLayoutType(r7)
            boolean r7 = r1.isShowing()
            if (r7 == 0) goto L_0x01e7
            android.view.View r4 = r14.mDropDownAnchorView
            boolean r4 = r4.isAttachedToWindow()
            if (r4 != 0) goto L_0x018e
            return
        L_0x018e:
            int r4 = r14.mDropDownWidth
            if (r4 != r5) goto L_0x0194
            r4 = r5
            goto L_0x019c
        L_0x0194:
            if (r4 != r11) goto L_0x019c
            android.view.View r4 = r14.mDropDownAnchorView
            int r4 = r4.getWidth()
        L_0x019c:
            int r7 = r14.mDropDownHeight
            if (r7 != r5) goto L_0x01c2
            if (r0 == 0) goto L_0x01a3
            goto L_0x01a4
        L_0x01a3:
            r6 = r5
        L_0x01a4:
            if (r0 == 0) goto L_0x01b4
            int r0 = r14.mDropDownWidth
            if (r0 != r5) goto L_0x01ac
            r0 = r5
            goto L_0x01ad
        L_0x01ac:
            r0 = r2
        L_0x01ad:
            r1.setWidth(r0)
            r1.setHeight(r2)
            goto L_0x01c6
        L_0x01b4:
            int r0 = r14.mDropDownWidth
            if (r0 != r5) goto L_0x01ba
            r0 = r5
            goto L_0x01bb
        L_0x01ba:
            r0 = r2
        L_0x01bb:
            r1.setWidth(r0)
            r1.setHeight(r5)
            goto L_0x01c6
        L_0x01c2:
            if (r7 != r11) goto L_0x01c5
            goto L_0x01c6
        L_0x01c5:
            r6 = r7
        L_0x01c6:
            boolean r0 = r14.mForceIgnoreOutsideTouch
            if (r0 != 0) goto L_0x01cf
            boolean r0 = r14.mDropDownAlwaysVisible
            if (r0 != 0) goto L_0x01cf
            r2 = r3
        L_0x01cf:
            r1.setOutsideTouchable(r2)
            android.view.View r2 = r14.mDropDownAnchorView
            int r3 = r14.mDropDownHorizontalOffset
            int r0 = r14.mDropDownVerticalOffset
            if (r4 >= 0) goto L_0x01dc
            r7 = r5
            goto L_0x01dd
        L_0x01dc:
            r7 = r4
        L_0x01dd:
            if (r6 >= 0) goto L_0x01e0
            r6 = r5
        L_0x01e0:
            r4 = r0
            r5 = r7
            r1.update(r2, r3, r4, r5, r6)
            goto L_0x028b
        L_0x01e7:
            int r0 = r14.mDropDownWidth
            if (r0 != r5) goto L_0x01ed
            r0 = r5
            goto L_0x01f5
        L_0x01ed:
            if (r0 != r11) goto L_0x01f5
            android.view.View r0 = r14.mDropDownAnchorView
            int r0 = r0.getWidth()
        L_0x01f5:
            int r7 = r14.mDropDownHeight
            if (r7 != r5) goto L_0x01fb
            r6 = r5
            goto L_0x01ff
        L_0x01fb:
            if (r7 != r11) goto L_0x01fe
            goto L_0x01ff
        L_0x01fe:
            r6 = r7
        L_0x01ff:
            r1.setWidth(r0)
            r1.setHeight(r6)
            int r0 = android.os.Build.VERSION.SDK_INT
            r6 = 28
            if (r0 > r6) goto L_0x021f
            java.lang.reflect.Method r0 = sSetClipToWindowEnabledMethod
            if (r0 == 0) goto L_0x0222
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0219 }
            java.lang.Object[] r7 = new java.lang.Object[]{r7}     // Catch:{ Exception -> 0x0219 }
            r0.invoke(r1, r7)     // Catch:{ Exception -> 0x0219 }
            goto L_0x0222
        L_0x0219:
            java.lang.String r0 = "Could not call setClipToScreenEnabled() on PopupWindow. Oh well."
            android.util.Log.i(r4, r0)
            goto L_0x0222
        L_0x021f:
            oOOO0O0O.OoooO0.o00Ooo.Wja3o2vx62(r1, r3)
        L_0x0222:
            boolean r0 = r14.mForceIgnoreOutsideTouch
            if (r0 != 0) goto L_0x022b
            boolean r0 = r14.mDropDownAlwaysVisible
            if (r0 != 0) goto L_0x022b
            r2 = r3
        L_0x022b:
            r1.setOutsideTouchable(r2)
            oOOO0O0O.OoooO0.oo000o r0 = r14.mTouchInterceptor
            r1.setTouchInterceptor(r0)
            boolean r0 = r14.mOverlapAnchorSet
            if (r0 == 0) goto L_0x023c
            boolean r0 = r14.mOverlapAnchor
            r1.setOverlapAnchor(r0)
        L_0x023c:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 > r6) goto L_0x0255
            java.lang.reflect.Method r0 = sSetEpicenterBoundsMethod
            if (r0 == 0) goto L_0x025a
            android.graphics.Rect r2 = r14.mEpicenterBounds     // Catch:{ Exception -> 0x024e }
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch:{ Exception -> 0x024e }
            r0.invoke(r1, r2)     // Catch:{ Exception -> 0x024e }
            goto L_0x025a
        L_0x024e:
            r0 = move-exception
            java.lang.String r2 = "Could not invoke setEpicenterBounds on PopupWindow"
            android.util.Log.e(r4, r2, r0)
            goto L_0x025a
        L_0x0255:
            android.graphics.Rect r0 = r14.mEpicenterBounds
            oOOO0O0O.OoooO0.o00Ooo.HISPj7KHQ7(r1, r0)
        L_0x025a:
            android.view.View r0 = r14.mDropDownAnchorView
            int r2 = r14.mDropDownHorizontalOffset
            int r4 = r14.mDropDownVerticalOffset
            int r6 = r14.mDropDownGravity
            r1.showAsDropDown(r0, r2, r4, r6)
            oOOO0O0O.OoooO0.Oooooo r0 = r14.o0000OO0
            r0.setSelection(r5)
            boolean r0 = r14.mModal
            if (r0 == 0) goto L_0x0276
            oOOO0O0O.OoooO0.Oooooo r0 = r14.o0000OO0
            boolean r0 = r0.isInTouchMode()
            if (r0 == 0) goto L_0x0280
        L_0x0276:
            oOOO0O0O.OoooO0.Oooooo r0 = r14.o0000OO0
            if (r0 == 0) goto L_0x0280
            r0.setListSelectionHidden(r3)
            r0.requestLayout()
        L_0x0280:
            boolean r0 = r14.mModal
            if (r0 != 0) goto L_0x028b
            android.os.Handler r0 = r14.o0000OOo
            oOOO0O0O.OoooO0.o00o0O r1 = r14.mHideSelector
            r0.post(r1)
        L_0x028b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0738o00oO0o.show():void");
    }
}
