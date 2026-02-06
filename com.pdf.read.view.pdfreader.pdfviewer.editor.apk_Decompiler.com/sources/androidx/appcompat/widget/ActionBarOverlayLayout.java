package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.Oooo0o0.C0645Oooo0oo;
import oOOO0O0O.OoooO0.C0660BsUTWEAMAI;
import oOOO0O0O.OoooO0.C0661DxDJysLV5r;
import oOOO0O0O.OoooO0.C0709OoooOOo;
import oOOO0O0O.OoooO0.C0710OoooOo0;
import oOOO0O0O.OoooO0.C0723R7N8DF4OVS;
import oOOO0O0O.OoooO0.C0726cWbN6pumKk;
import oOOO0O0O.OoooO0.o000OO;
import oOOO0O0O.OoooO00.OooOOOO;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1523OooOOoo;
import oOOO0O0O.o000Oooo.C1524OooOo0;
import oOOO0O0O.o000Oooo.C1525OooOo0O;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.OooOo00;
import oOOO0O0O.o000Oooo.o00O0O;
import oOOO0O0O.o000Oooo.oo0o0Oo;

public class ActionBarOverlayLayout extends ViewGroup implements C0709OoooOOo, C1524OooOo0, C1523OooOOoo, OooOo00 {
    private static final int ACTION_BAR_ANIMATE_DELAY = 600;
    private static final oo0o0Oo NON_EMPTY_SYSTEM_WINDOW_INSETS;
    private static final String TAG = "ActionBarOverlayLayout";
    private static final Rect ZERO_INSETS = new Rect();
    public static final int[] o0000Oo0 = {R.attr.actionBarSize, 16842841};
    private int mActionBarHeight;
    private C0660BsUTWEAMAI mActionBarVisibilityCallback;
    private final Runnable mAddActionBarHideOffset;
    private final Rect mBaseContentInsets = new Rect();
    private oo0o0Oo mBaseInnerInsets;
    private final Rect mBaseInnerInsetsRect = new Rect();
    private ContentFrameLayout mContent;
    private final Rect mContentInsets = new Rect();
    private C0710OoooOo0 mDecorToolbar;
    private OverScroller mFlingEstimator;
    private boolean mHasNonEmbeddedTabs;
    private boolean mHideOnContentScroll;
    private int mHideOnContentScrollReference;
    private oo0o0Oo mInnerInsets;
    private final Rect mInnerInsetsRect = new Rect();
    private final Rect mLastBaseContentInsets = new Rect();
    private oo0o0Oo mLastBaseInnerInsets;
    private final Rect mLastBaseInnerInsetsRect = new Rect();
    private oo0o0Oo mLastInnerInsets;
    private final Rect mLastInnerInsetsRect = new Rect();
    private int mLastSystemUiVisibility;
    private final C0726cWbN6pumKk mNoSystemUiLayoutFlagView;
    private boolean mOverlayMode;
    private final C1525OooOo0O mParentHelper;
    private final Runnable mRemoveActionBarHideOffset;
    private final Rect mTmpRect = new Rect();
    private Drawable mWindowContentOverlay;
    private int mWindowVisibility = 0;
    public boolean o0000OO;
    public ActionBarContainer o0000OO0;
    public ViewPropertyAnimator o0000OOO;
    public final C0385OooOo0O o0000OOo;

    static {
        o00O0O o00o0o = new o00O0O();
        o00o0o.DxDJysLV5r(eyd3OXAZgV.Wja3o2vx62(0, 1, 0, 1));
        NON_EMPTY_SYSTEM_WINDOW_INSETS = o00o0o.HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [oOOO0O0O.o000Oooo.OooOo0O, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v15, types: [oOOO0O0O.OoooO0.cWbN6pumKk, android.view.View] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        oo0o0Oo oo0o0oo = oo0o0Oo.HISPj7KHQ7;
        this.mBaseInnerInsets = oo0o0oo;
        this.mLastBaseInnerInsets = oo0o0oo;
        this.mInnerInsets = oo0o0oo;
        this.mLastInnerInsets = oo0o0oo;
        this.o0000OOo = new C0385OooOo0O(this, 2);
        this.mRemoveActionBarHideOffset = new C0661DxDJysLV5r(this, 0);
        this.mAddActionBarHideOffset = new C0661DxDJysLV5r(this, 1);
        OooO0OO(context);
        this.mParentHelper = new Object();
        ? view = new View(context);
        view.setWillNotDraw(true);
        this.mNoSystemUiLayoutFlagView = view;
        addView(view);
    }

    public static boolean cWbN6pumKk(View view, Rect rect, boolean z) {
        boolean z2;
        int i;
        C0723R7N8DF4OVS r7n8df4ovs = (C0723R7N8DF4OVS) view.getLayoutParams();
        int i2 = r7n8df4ovs.leftMargin;
        int i3 = rect.left;
        if (i2 != i3) {
            r7n8df4ovs.leftMargin = i3;
            z2 = true;
        } else {
            z2 = false;
        }
        int i4 = r7n8df4ovs.topMargin;
        int i5 = rect.top;
        if (i4 != i5) {
            r7n8df4ovs.topMargin = i5;
            z2 = true;
        }
        int i6 = r7n8df4ovs.rightMargin;
        int i7 = rect.right;
        if (i6 != i7) {
            r7n8df4ovs.rightMargin = i7;
            z2 = true;
        }
        if (!z || r7n8df4ovs.bottomMargin == (i = rect.bottom)) {
            return z2;
        }
        r7n8df4ovs.bottomMargin = i;
        return true;
    }

    public final void BsUTWEAMAI(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    public final void DxDJysLV5r(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        BsUTWEAMAI(view, i, i2, i3, i4, i5);
    }

    public final void HISPj7KHQ7(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    public final void OooO(Menu menu, OooOOOO oooOOOO) {
        OooO0oo();
        ((o000OO) this.mDecorToolbar).cWbN6pumKk(menu, oooOOOO);
    }

    public final void OooO00o() {
        removeCallbacks(this.mRemoveActionBarHideOffset);
        removeCallbacks(this.mAddActionBarHideOffset);
        ViewPropertyAnimator viewPropertyAnimator = this.o0000OOO;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final boolean OooO0O0() {
        OooO0oo();
        ActionMenuView actionMenuView = ((o000OO) this.mDecorToolbar).HISPj7KHQ7.o0000OO0;
        return actionMenuView != null && actionMenuView.OooO0o();
    }

    public final void OooO0OO(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(o0000Oo0);
        boolean z = false;
        this.mActionBarHeight = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.mWindowContentOverlay = drawable;
        if (drawable == null) {
            z = true;
        }
        setWillNotDraw(z);
        obtainStyledAttributes.recycle();
        this.mFlingEstimator = new OverScroller(context);
    }

    public final void OooO0Oo(int i) {
        OooO0oo();
        if (i == 2) {
            ((o000OO) this.mDecorToolbar).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((o000OO) this.mDecorToolbar).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    public final boolean OooO0o() {
        OooO0oo();
        ActionMenuView actionMenuView = ((o000OO) this.mDecorToolbar).HISPj7KHQ7.o0000OO0;
        return actionMenuView != null && actionMenuView.OooO0oO();
    }

    public final boolean OooO0o0() {
        return this.mOverlayMode;
    }

    public final boolean OooO0oO() {
        OooO0oo();
        return ((o000OO) this.mDecorToolbar).HISPj7KHQ7.OooO();
    }

    public final void OooO0oo() {
        C0710OoooOo0 ooooOo0;
        if (this.mContent == null) {
            this.mContent = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.o0000OO0 = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof C0710OoooOo0) {
                ooooOo0 = (C0710OoooOo0) findViewById;
            } else if (findViewById instanceof Toolbar) {
                ooooOo0 = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.mDecorToolbar = ooooOo0;
        }
    }

    public final void OooOO0() {
        OooO0oo();
        ((o000OO) this.mDecorToolbar).DxDJysLV5r = true;
    }

    public final boolean OooOO0O() {
        OooO0oo();
        return ((o000OO) this.mDecorToolbar).HISPj7KHQ7.OooOo0();
    }

    public final void OyIbF7L6XB() {
        OooO0oo();
        ActionMenuView actionMenuView = ((o000OO) this.mDecorToolbar).HISPj7KHQ7.o0000OO0;
        if (actionMenuView != null) {
            actionMenuView.OooO0O0();
        }
    }

    public final boolean R7N8DF4OVS(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r0 = r0.o0000OO0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean SJowARcXwM() {
        /*
            r2 = this;
            r2.OooO0oo()
            oOOO0O0O.OoooO0.OoooOo0 r0 = r2.mDecorToolbar
            oOOO0O0O.OoooO0.o000OO r0 = (oOOO0O0O.OoooO0.o000OO) r0
            androidx.appcompat.widget.Toolbar r0 = r0.HISPj7KHQ7
            int r1 = r0.getVisibility()
            if (r1 != 0) goto L_0x001b
            androidx.appcompat.widget.ActionMenuView r0 = r0.o0000OO0
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.OooO()
            if (r0 == 0) goto L_0x001b
            r0 = 1
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.SJowARcXwM():boolean");
    }

    public final void Wja3o2vx62(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0723R7N8DF4OVS;
    }

    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.mWindowContentOverlay != null) {
            if (this.o0000OO0.getVisibility() == 0) {
                i = (int) (this.o0000OO0.getTranslationY() + ((float) this.o0000OO0.getBottom()) + 0.5f);
            } else {
                i = 0;
            }
            this.mWindowContentOverlay.setBounds(0, i, getWidth(), this.mWindowContentOverlay.getIntrinsicHeight() + i);
            this.mWindowContentOverlay.draw(canvas);
        }
    }

    public final void eyd3OXAZgV(View view, int i, int i2, int[] iArr, int i3) {
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.o0000OO0;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        return this.mParentHelper.HISPj7KHQ7();
    }

    public CharSequence getTitle() {
        OooO0oo();
        return ((o000OO) this.mDecorToolbar).HISPj7KHQ7.getTitle();
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        OooO0oo();
        oo0o0Oo OooOOO = oo0o0Oo.OooOOO(this, windowInsets);
        boolean cWbN6pumKk = cWbN6pumKk(this.o0000OO0, new Rect(OooOOO.OooO0O0(), OooOOO.OooO0Oo(), OooOOO.OooO0OO(), OooOOO.OooO00o()), false);
        Rect rect = this.mBaseContentInsets;
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1545OoooO00.Wja3o2vx62(this, OooOOO, rect);
        Rect rect2 = this.mBaseContentInsets;
        oo0o0Oo OooO0o = OooOOO.OooO0o(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.mBaseInnerInsets = OooO0o;
        boolean z = true;
        if (!this.mLastBaseInnerInsets.equals(OooO0o)) {
            this.mLastBaseInnerInsets = this.mBaseInnerInsets;
            cWbN6pumKk = true;
        }
        if (!this.mLastBaseContentInsets.equals(this.mBaseContentInsets)) {
            this.mLastBaseContentInsets.set(this.mBaseContentInsets);
        } else {
            z = cWbN6pumKk;
        }
        if (z) {
            requestLayout();
        }
        return OooOOO.HISPj7KHQ7().eyd3OXAZgV().Wja3o2vx62().OooOOO0();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OooO0OO(getContext());
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1542Oooo0oo.eyd3OXAZgV(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooO00o();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0723R7N8DF4OVS r7n8df4ovs = (C0723R7N8DF4OVS) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = r7n8df4ovs.leftMargin + paddingLeft;
                int i7 = r7n8df4ovs.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r12, int r13) {
        /*
            r11 = this;
            r11.OooO0oo()
            androidx.appcompat.widget.ActionBarContainer r1 = r11.o0000OO0
            r3 = 0
            r5 = 0
            r0 = r11
            r2 = r12
            r4 = r13
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            androidx.appcompat.widget.ActionBarContainer r0 = r11.o0000OO0
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            oOOO0O0O.OoooO0.R7N8DF4OVS r0 = (oOOO0O0O.OoooO0.C0723R7N8DF4OVS) r0
            androidx.appcompat.widget.ActionBarContainer r1 = r11.o0000OO0
            int r1 = r1.getMeasuredWidth()
            int r2 = r0.leftMargin
            int r1 = r1 + r2
            int r2 = r0.rightMargin
            int r1 = r1 + r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            androidx.appcompat.widget.ActionBarContainer r3 = r11.o0000OO0
            int r3 = r3.getMeasuredHeight()
            int r4 = r0.topMargin
            int r3 = r3 + r4
            int r0 = r0.bottomMargin
            int r3 = r3 + r0
            int r0 = java.lang.Math.max(r2, r3)
            androidx.appcompat.widget.ActionBarContainer r3 = r11.o0000OO0
            int r3 = r3.getMeasuredState()
            int r3 = android.view.View.combineMeasuredStates(r2, r3)
            int r4 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r4 = r11.getWindowSystemUiVisibility()
            r4 = r4 & 256(0x100, float:3.59E-43)
            r5 = 1
            if (r4 == 0) goto L_0x004d
            r4 = r5
            goto L_0x004e
        L_0x004d:
            r4 = r2
        L_0x004e:
            if (r4 == 0) goto L_0x0062
            int r6 = r11.mActionBarHeight
            boolean r7 = r11.mHasNonEmbeddedTabs
            if (r7 == 0) goto L_0x0074
            androidx.appcompat.widget.ActionBarContainer r7 = r11.o0000OO0
            android.view.View r7 = r7.getTabContainer()
            if (r7 == 0) goto L_0x0074
            int r7 = r11.mActionBarHeight
            int r6 = r6 + r7
            goto L_0x0074
        L_0x0062:
            androidx.appcompat.widget.ActionBarContainer r6 = r11.o0000OO0
            int r6 = r6.getVisibility()
            r7 = 8
            if (r6 == r7) goto L_0x0073
            androidx.appcompat.widget.ActionBarContainer r6 = r11.o0000OO0
            int r6 = r6.getMeasuredHeight()
            goto L_0x0074
        L_0x0073:
            r6 = r2
        L_0x0074:
            android.graphics.Rect r7 = r11.mContentInsets
            android.graphics.Rect r8 = r11.mBaseContentInsets
            r7.set(r8)
            oOOO0O0O.o000Oooo.oo0o0Oo r7 = r11.mBaseInnerInsets
            r11.mInnerInsets = r7
            boolean r7 = r11.mOverlayMode
            if (r7 != 0) goto L_0x00ad
            if (r4 != 0) goto L_0x00ad
            oOOO0O0O.OoooO0.cWbN6pumKk r4 = r11.mNoSystemUiLayoutFlagView
            oOOO0O0O.o000Oooo.oo0o0Oo r7 = NON_EMPTY_SYSTEM_WINDOW_INSETS
            android.graphics.Rect r8 = r11.mTmpRect
            oOOO0O0O.o000Oooo.C1545OoooO00.Wja3o2vx62(r4, r7, r8)
            android.graphics.Rect r4 = r11.mTmpRect
            android.graphics.Rect r7 = ZERO_INSETS
            boolean r4 = r4.equals(r7)
            r4 = r4 ^ r5
            if (r4 == 0) goto L_0x00ad
            android.graphics.Rect r4 = r11.mContentInsets
            int r7 = r4.top
            int r7 = r7 + r6
            r4.top = r7
            int r7 = r4.bottom
            r4.bottom = r7
            oOOO0O0O.o000Oooo.oo0o0Oo r4 = r11.mInnerInsets
            oOOO0O0O.o000Oooo.oo0o0Oo r2 = r4.OooO0o(r2, r6, r2, r2)
            r11.mInnerInsets = r2
            goto L_0x00da
        L_0x00ad:
            oOOO0O0O.o000Oooo.oo0o0Oo r2 = r11.mInnerInsets
            int r2 = r2.OooO0O0()
            oOOO0O0O.o000Oooo.oo0o0Oo r4 = r11.mInnerInsets
            int r4 = r4.OooO0Oo()
            int r4 = r4 + r6
            oOOO0O0O.o000Oooo.oo0o0Oo r6 = r11.mInnerInsets
            int r6 = r6.OooO0OO()
            oOOO0O0O.o000Oooo.oo0o0Oo r7 = r11.mInnerInsets
            int r7 = r7.OooO00o()
            oOOO0O0O.o000Oo00.eyd3OXAZgV r2 = oOOO0O0O.o000Oo00.eyd3OXAZgV.Wja3o2vx62(r2, r4, r6, r7)
            oOOO0O0O.o000Oooo.o00O0O r4 = new oOOO0O0O.o000Oooo.o00O0O
            oOOO0O0O.o000Oooo.oo0o0Oo r6 = r11.mInnerInsets
            r4.<init>(r6)
            r4.DxDJysLV5r(r2)
            oOOO0O0O.o000Oooo.oo0o0Oo r2 = r4.HISPj7KHQ7()
            r11.mInnerInsets = r2
        L_0x00da:
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.mContent
            android.graphics.Rect r4 = r11.mContentInsets
            cWbN6pumKk(r2, r4, r5)
            oOOO0O0O.o000Oooo.oo0o0Oo r2 = r11.mLastInnerInsets
            oOOO0O0O.o000Oooo.oo0o0Oo r4 = r11.mInnerInsets
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00f4
            oOOO0O0O.o000Oooo.oo0o0Oo r2 = r11.mInnerInsets
            r11.mLastInnerInsets = r2
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.mContent
            oOOO0O0O.o000Oooo.C1550OoooOo0.eyd3OXAZgV(r4, r2)
        L_0x00f4:
            androidx.appcompat.widget.ContentFrameLayout r6 = r11.mContent
            r8 = 0
            r10 = 0
            r5 = r11
            r7 = r12
            r9 = r13
            r5.measureChildWithMargins(r6, r7, r8, r9, r10)
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.mContent
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            oOOO0O0O.OoooO0.R7N8DF4OVS r2 = (oOOO0O0O.OoooO0.C0723R7N8DF4OVS) r2
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.mContent
            int r4 = r4.getMeasuredWidth()
            int r5 = r2.leftMargin
            int r4 = r4 + r5
            int r5 = r2.rightMargin
            int r4 = r4 + r5
            int r1 = java.lang.Math.max(r1, r4)
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.mContent
            int r4 = r4.getMeasuredHeight()
            int r5 = r2.topMargin
            int r4 = r4 + r5
            int r2 = r2.bottomMargin
            int r4 = r4 + r2
            int r0 = java.lang.Math.max(r0, r4)
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.mContent
            int r2 = r2.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r3, r2)
            int r3 = r11.getPaddingLeft()
            int r4 = r11.getPaddingRight()
            int r4 = r4 + r3
            int r4 = r4 + r1
            int r1 = r11.getPaddingTop()
            int r3 = r11.getPaddingBottom()
            int r3 = r3 + r1
            int r3 = r3 + r0
            int r0 = r11.getSuggestedMinimumHeight()
            int r0 = java.lang.Math.max(r3, r0)
            int r1 = r11.getSuggestedMinimumWidth()
            int r1 = java.lang.Math.max(r4, r1)
            int r12 = android.view.View.resolveSizeAndState(r1, r12, r2)
            int r1 = r2 << 16
            int r13 = android.view.View.resolveSizeAndState(r0, r13, r1)
            r11.setMeasuredDimension(r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.mHideOnContentScroll || !z) {
            return false;
        }
        this.mFlingEstimator.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.mFlingEstimator.getFinalY() > this.o0000OO0.getHeight()) {
            OooO00o();
            this.mAddActionBarHideOffset.run();
        } else {
            OooO00o();
            this.mRemoveActionBarHideOffset.run();
        }
        this.o0000OO = true;
        return true;
    }

    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.mHideOnContentScrollReference + i2;
        this.mHideOnContentScrollReference = i5;
        setActionBarHideOffset(i5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r1 = (oOOO0O0O.Oooo0o0.C0645Oooo0oo) r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onNestedScrollAccepted(android.view.View r1, android.view.View r2, int r3) {
        /*
            r0 = this;
            oOOO0O0O.o000Oooo.OooOo0O r1 = r0.mParentHelper
            r1.Wja3o2vx62(r3)
            int r1 = r0.getActionBarHideOffset()
            r0.mHideOnContentScrollReference = r1
            r0.OooO00o()
            oOOO0O0O.OoooO0.BsUTWEAMAI r1 = r0.mActionBarVisibilityCallback
            if (r1 == 0) goto L_0x001e
            oOOO0O0O.Oooo0o0.Oooo0oo r1 = (oOOO0O0O.Oooo0o0.C0645Oooo0oo) r1
            oOOO0O0O.Oooo.OooO0OO r2 = r1.OooO0OO
            if (r2 == 0) goto L_0x001e
            r2.HISPj7KHQ7()
            r2 = 0
            r1.OooO0OO = r2
        L_0x001e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onNestedScrollAccepted(android.view.View, android.view.View, int):void");
    }

    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.o0000OO0.getVisibility() != 0) {
            return false;
        }
        return this.mHideOnContentScroll;
    }

    public final void onStopNestedScroll(View view) {
        if (this.mHideOnContentScroll && !this.o0000OO) {
            if (this.mHideOnContentScrollReference <= this.o0000OO0.getHeight()) {
                OooO00o();
                postDelayed(this.mRemoveActionBarHideOffset, 600);
            } else {
                OooO00o();
                postDelayed(this.mAddActionBarHideOffset, 600);
            }
        }
        C0660BsUTWEAMAI bsUTWEAMAI = this.mActionBarVisibilityCallback;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.getClass();
        }
    }

    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        OooO0oo();
        int i2 = this.mLastSystemUiVisibility ^ i;
        this.mLastSystemUiVisibility = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        C0660BsUTWEAMAI bsUTWEAMAI = this.mActionBarVisibilityCallback;
        if (bsUTWEAMAI != null) {
            ((C0645Oooo0oo) bsUTWEAMAI).OooO00o = !z2;
            if (z || !z2) {
                C0645Oooo0oo oooo0oo = (C0645Oooo0oo) bsUTWEAMAI;
                if (oooo0oo.OooO0O0) {
                    oooo0oo.OooO0O0 = false;
                    oooo0oo.OooOOO(true);
                }
            } else {
                C0645Oooo0oo oooo0oo2 = (C0645Oooo0oo) bsUTWEAMAI;
                if (!oooo0oo2.OooO0O0) {
                    oooo0oo2.OooO0O0 = true;
                    oooo0oo2.OooOOO(true);
                }
            }
        }
        if ((i2 & 256) != 0 && this.mActionBarVisibilityCallback != null) {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            C1542Oooo0oo.eyd3OXAZgV(this);
        }
    }

    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.mWindowVisibility = i;
        C0660BsUTWEAMAI bsUTWEAMAI = this.mActionBarVisibilityCallback;
        if (bsUTWEAMAI != null) {
            ((C0645Oooo0oo) bsUTWEAMAI).OooOO0O(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        OooO00o();
        this.o0000OO0.setTranslationY((float) (-Math.max(0, Math.min(i, this.o0000OO0.getHeight()))));
    }

    public void setActionBarVisibilityCallback(C0660BsUTWEAMAI bsUTWEAMAI) {
        this.mActionBarVisibilityCallback = bsUTWEAMAI;
        if (getWindowToken() != null) {
            ((C0645Oooo0oo) this.mActionBarVisibilityCallback).OooOO0O(this.mWindowVisibility);
            int i = this.mLastSystemUiVisibility;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                C1542Oooo0oo.eyd3OXAZgV(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.mHasNonEmbeddedTabs = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.mHideOnContentScroll) {
            this.mHideOnContentScroll = z;
            if (!z) {
                OooO00o();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i) {
        OooO0oo();
        o000OO o000oo = (o000OO) this.mDecorToolbar;
        o000oo.BsUTWEAMAI(i != 0 ? Wja3o2vx62.OooOoo0(o000oo.HISPj7KHQ7.getContext(), i) : null);
    }

    public void setLogo(int i) {
        OooO0oo();
        o000OO o000oo = (o000OO) this.mDecorToolbar;
        o000oo.R7N8DF4OVS(i != 0 ? Wja3o2vx62.OooOoo0(o000oo.HISPj7KHQ7.getContext(), i) : null);
    }

    public void setOverlayMode(boolean z) {
        this.mOverlayMode = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        OooO0oo();
        ((o000OO) this.mDecorToolbar).eyd3OXAZgV = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        OooO0oo();
        ((o000OO) this.mDecorToolbar).SJowARcXwM(charSequence);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        OooO0oo();
        ((o000OO) this.mDecorToolbar).BsUTWEAMAI(drawable);
    }
}
