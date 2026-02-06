package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.OoooO0.C0668OooO0o;
import oOOO0O0O.OoooO0.C0669OooO0o0;
import oOOO0O0O.OoooO0.C0670OooO0oO;
import oOOO0O0O.OoooO0.C0724SJowARcXwM;
import oOOO0O0O.OoooO0.C0742ooOO;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.C0749OooOOOo;
import oOOO0O0O.OoooO00.C0750OooOOo;
import oOOO0O0O.OoooO00.OooO0O0;
import oOOO0O0O.OoooO00.OooO0OO;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.OoooO00.OooOOOO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class ActionMenuView extends LinearLayoutCompat implements OooO0OO, C0750OooOOo {
    private static final String TAG = "ActionMenuView";
    private OooOOOO mActionMenuPresenterCallback;
    private boolean mFormatItems;
    private int mFormatItemsWidth;
    private int mGeneratedItemPadding;
    private C0744OooO0Oo mMenu;
    private int mMinCellSize;
    private Context mPopupContext;
    private int mPopupTheme = 0;
    private Wja3o2vx62 mPresenter;
    private boolean mReserveOverflow;
    public C0670OooO0oO o0000OO;
    public OooO0O0 o0000OO0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.mMinCellSize = (int) (56.0f * f);
        this.mGeneratedItemPadding = (int) (f * 4.0f);
        this.mPopupContext = context;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OoooO0.OooO0o, android.widget.LinearLayout$LayoutParams] */
    public static C0668OooO0o OooO0OO() {
        ? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.HISPj7KHQ7 = false;
        layoutParams.gravity = 16;
        return layoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.OoooO0.OooO0o, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.OoooO0.C0668OooO0o OooO0Oo(android.view.ViewGroup.LayoutParams r1) {
        /*
            if (r1 == 0) goto L_0x0020
            boolean r0 = r1 instanceof oOOO0O0O.OoooO0.C0668OooO0o
            if (r0 == 0) goto L_0x0012
            oOOO0O0O.OoooO0.OooO0o r0 = new oOOO0O0O.OoooO0.OooO0o
            oOOO0O0O.OoooO0.OooO0o r1 = (oOOO0O0O.OoooO0.C0668OooO0o) r1
            r0.<init>(r1)
            boolean r1 = r1.HISPj7KHQ7
            r0.HISPj7KHQ7 = r1
            goto L_0x0017
        L_0x0012:
            oOOO0O0O.OoooO0.OooO0o r0 = new oOOO0O0O.OoooO0.OooO0o
            r0.<init>(r1)
        L_0x0017:
            int r1 = r0.gravity
            if (r1 > 0) goto L_0x001f
            r1 = 16
            r0.gravity = r1
        L_0x001f:
            return r0
        L_0x0020:
            oOOO0O0O.OoooO0.OooO0o r1 = OooO0OO()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.OooO0Oo(android.view.ViewGroup$LayoutParams):oOOO0O0O.OoooO0.OooO0o");
    }

    public static int OooOO0(View view, int i, int i2, int i3, int i4) {
        int i5;
        C0668OooO0o oooO0o = (C0668OooO0o) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = true;
        boolean z2 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
        if (i2 > 0) {
            i5 = 2;
            if (!z2 || i2 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i6 = measuredWidth / i;
                if (measuredWidth % i != 0) {
                    i6++;
                }
                if (!z2 || i6 >= 2) {
                    i5 = i6;
                }
                if (oooO0o.HISPj7KHQ7 || !z2) {
                    z = false;
                }
                oooO0o.DxDJysLV5r = z;
                oooO0o.Wja3o2vx62 = i5;
                view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), makeMeasureSpec);
                return i5;
            }
        }
        i5 = 0;
        z = false;
        oooO0o.DxDJysLV5r = z;
        oooO0o.Wja3o2vx62 = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), makeMeasureSpec);
        return i5;
    }

    public final boolean HISPj7KHQ7(OooO0o oooO0o) {
        return this.mMenu.OooOOo(oooO0o, (C0749OooOOOo) null, 0);
    }

    public final boolean OooO() {
        return this.mReserveOverflow;
    }

    public final void OooO0O0() {
        Wja3o2vx62 wja3o2vx62 = this.mPresenter;
        if (wja3o2vx62 != null) {
            wja3o2vx62.OooO0oo();
            C0724SJowARcXwM sJowARcXwM = wja3o2vx62.o0000o0;
            if (sJowARcXwM != null) {
                sJowARcXwM.HISPj7KHQ7();
            }
        }
    }

    public final boolean OooO0o() {
        Wja3o2vx62 wja3o2vx62 = this.mPresenter;
        return wja3o2vx62 != null && wja3o2vx62.OooO0oo();
    }

    public final boolean OooO0o0(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof C0669OooO0o0)) {
            z = ((C0669OooO0o0) childAt).HISPj7KHQ7();
        }
        return (i <= 0 || !(childAt2 instanceof C0669OooO0o0)) ? z : z | ((C0669OooO0o0) childAt2).Wja3o2vx62();
    }

    public final boolean OooO0oO() {
        Wja3o2vx62 wja3o2vx62 = this.mPresenter;
        return wja3o2vx62 != null && (wja3o2vx62.o0000o0O != null || wja3o2vx62.OooO());
    }

    public final boolean OooO0oo() {
        Wja3o2vx62 wja3o2vx62 = this.mPresenter;
        return wja3o2vx62 != null && wja3o2vx62.OooO();
    }

    public final C0744OooO0Oo OooOO0O() {
        return this.mMenu;
    }

    public final void OooOO0o(OooOOOO oooOOOO, OooO0O0 oooO0O0) {
        this.mActionMenuPresenterCallback = oooOOOO;
        this.o0000OO0 = oooO0O0;
    }

    public final boolean OooOOO0() {
        Wja3o2vx62 wja3o2vx62 = this.mPresenter;
        return wja3o2vx62 != null && wja3o2vx62.OooOOO();
    }

    public final /* bridge */ /* synthetic */ C0742ooOO OyIbF7L6XB(ViewGroup.LayoutParams layoutParams) {
        return OooO0Oo(layoutParams);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OoooO0.ooOO, android.widget.LinearLayout$LayoutParams] */
    public final C0742ooOO SJowARcXwM(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    public final void Wja3o2vx62(C0744OooO0Oo oooO0Oo) {
        this.mMenu = oooO0Oo;
    }

    public final /* bridge */ /* synthetic */ C0742ooOO cWbN6pumKk() {
        return OooO0OO();
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0668OooO0o;
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return OooO0OO();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return OooO0Oo(layoutParams);
    }

    public Menu getMenu() {
        if (this.mMenu == null) {
            Context context = getContext();
            C0744OooO0Oo oooO0Oo = new C0744OooO0Oo(context);
            this.mMenu = oooO0Oo;
            oooO0Oo.OooOo(new eyd3OXAZgV(this, 7));
            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(context);
            this.mPresenter = wja3o2vx62;
            wja3o2vx62.OooOOO0();
            Wja3o2vx62 wja3o2vx622 = this.mPresenter;
            OooOOOO oooOOOO = this.mActionMenuPresenterCallback;
            if (oooOOOO == null) {
                oooOOOO = new HISPj7KHQ7(19);
            }
            wja3o2vx622.R7N8DF4OVS(oooOOOO);
            this.mMenu.eyd3OXAZgV(this.mPresenter, this.mPopupContext);
            Wja3o2vx62 wja3o2vx623 = this.mPresenter;
            wja3o2vx623.o0000Oo0 = this;
            Wja3o2vx62(wja3o2vx623.o0000OOO);
        }
        return this.mMenu;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.mPresenter.OooO0oO();
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Wja3o2vx62 wja3o2vx62 = this.mPresenter;
        if (wja3o2vx62 != null) {
            wja3o2vx62.Wja3o2vx62();
            if (this.mPresenter.OooO()) {
                this.mPresenter.OooO0oo();
                this.mPresenter.OooOOO();
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooO0O0();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (!this.mFormatItems) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i3 - i;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = getLayoutDirection() == 1;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C0668OooO0o oooO0o = (C0668OooO0o) childAt.getLayoutParams();
                if (oooO0o.HISPj7KHQ7) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (OooO0o0(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z2) {
                        i5 = getPaddingLeft() + oooO0o.leftMargin;
                        i6 = i5 + measuredWidth;
                    } else {
                        i6 = (getWidth() - getPaddingRight()) - oooO0o.rightMargin;
                        i5 = i6 - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(i5, i12, i6, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + oooO0o.leftMargin) + oooO0o.rightMargin;
                    OooO0o0(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth2 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth2 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        int max = Math.max(0, i15 > 0 ? paddingRight / i15 : 0);
        if (z2) {
            int width = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                C0668OooO0o oooO0o2 = (C0668OooO0o) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !oooO0o2.HISPj7KHQ7) {
                    int i17 = width - oooO0o2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width = i17 - ((measuredWidth3 + oooO0o2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            C0668OooO0o oooO0o3 = (C0668OooO0o) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !oooO0o3.HISPj7KHQ7) {
                int i20 = paddingLeft + oooO0o3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft = C2371HISPj7KHQ7.eyd3OXAZgV(measuredWidth4, oooO0o3.rightMargin, max, i20);
            }
        }
    }

    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        C0744OooO0Oo oooO0Oo;
        boolean z4 = this.mFormatItems;
        boolean z5 = View.MeasureSpec.getMode(i) == 1073741824;
        this.mFormatItems = z5;
        if (z4 != z5) {
            this.mFormatItemsWidth = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (!(!this.mFormatItems || (oooO0Oo = this.mMenu) == null || size == this.mFormatItemsWidth)) {
            this.mFormatItemsWidth = size;
            oooO0Oo.OooOOo0(true);
        }
        int childCount = getChildCount();
        if (!this.mFormatItems || childCount <= 0) {
            int i7 = i2;
            for (int i8 = 0; i8 < childCount; i8++) {
                C0668OooO0o oooO0o = (C0668OooO0o) getChildAt(i8).getLayoutParams();
                oooO0o.rightMargin = 0;
                oooO0o.leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i9 = size2 - paddingRight;
        int i10 = this.mMinCellSize;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (i11 == 0) {
            setMeasuredDimension(i9, 0);
            return;
        }
        int i13 = (i12 / i11) + i10;
        int childCount2 = getChildCount();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        boolean z6 = false;
        int i18 = 0;
        long j = 0;
        while (i17 < childCount2) {
            View childAt = getChildAt(i17);
            int i19 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z7 = childAt instanceof ActionMenuItemView;
                int i20 = i14 + 1;
                if (z7) {
                    int i21 = this.mGeneratedItemPadding;
                    i6 = i20;
                    z3 = false;
                    childAt.setPadding(i21, 0, i21, 0);
                } else {
                    i6 = i20;
                    z3 = false;
                }
                C0668OooO0o oooO0o2 = (C0668OooO0o) childAt.getLayoutParams();
                oooO0o2.R7N8DF4OVS = z3;
                oooO0o2.eyd3OXAZgV = z3 ? 1 : 0;
                oooO0o2.Wja3o2vx62 = z3;
                oooO0o2.DxDJysLV5r = z3;
                oooO0o2.leftMargin = z3;
                oooO0o2.rightMargin = z3;
                oooO0o2.BsUTWEAMAI = z7 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int OooOO0 = OooOO0(childAt, i13, oooO0o2.HISPj7KHQ7 ? 1 : i11, childMeasureSpec, paddingBottom);
                i15 = Math.max(i15, OooOO0);
                if (oooO0o2.DxDJysLV5r) {
                    i16++;
                }
                if (oooO0o2.HISPj7KHQ7) {
                    z6 = true;
                }
                i11 -= OooOO0;
                i18 = Math.max(i18, childAt.getMeasuredHeight());
                if (OooOO0 == 1) {
                    j |= (long) (1 << i17);
                }
                i14 = i6;
            }
            i17++;
            size3 = i19;
        }
        int i22 = size3;
        int i23 = i18;
        boolean z8 = z6 && i14 == 2;
        boolean z9 = false;
        while (true) {
            if (i16 <= 0 || i11 <= 0) {
                i5 = mode;
                i3 = i9;
                i4 = i23;
                z = z9;
            } else {
                int i24 = Integer.MAX_VALUE;
                i4 = i23;
                int i25 = 0;
                int i26 = 0;
                long j2 = 0;
                while (i26 < childCount2) {
                    boolean z10 = z9;
                    C0668OooO0o oooO0o3 = (C0668OooO0o) getChildAt(i26).getLayoutParams();
                    int i27 = i16;
                    if (oooO0o3.DxDJysLV5r) {
                        int i28 = oooO0o3.Wja3o2vx62;
                        if (i28 < i24) {
                            j2 = 1 << i26;
                            i25 = 1;
                            i24 = i28;
                        } else if (i28 == i24) {
                            j2 |= 1 << i26;
                            i25++;
                        }
                    }
                    i26++;
                    i16 = i27;
                    z9 = z10;
                }
                z = z9;
                int i29 = i16;
                j |= j2;
                if (i25 > i11) {
                    i5 = mode;
                    i3 = i9;
                    break;
                }
                int i30 = i24 + 1;
                int i31 = 0;
                while (i31 < childCount2) {
                    View childAt2 = getChildAt(i31);
                    C0668OooO0o oooO0o4 = (C0668OooO0o) childAt2.getLayoutParams();
                    int i32 = i9;
                    int i33 = mode;
                    long j3 = (long) (1 << i31);
                    if ((j2 & j3) == 0) {
                        if (oooO0o4.Wja3o2vx62 == i30) {
                            j |= j3;
                        }
                        z2 = z8;
                    } else {
                        if (!z8 || !oooO0o4.BsUTWEAMAI || i11 != 1) {
                            z2 = z8;
                        } else {
                            int i34 = this.mGeneratedItemPadding;
                            z2 = z8;
                            childAt2.setPadding(i34 + i13, 0, i34, 0);
                        }
                        oooO0o4.Wja3o2vx62++;
                        oooO0o4.R7N8DF4OVS = true;
                        i11--;
                    }
                    i31++;
                    mode = i33;
                    i9 = i32;
                    z8 = z2;
                }
                i23 = i4;
                i16 = i29;
                z9 = true;
            }
        }
        boolean z11 = !z6 && i14 == 1;
        if (i11 > 0 && j != 0 && (i11 < i14 - 1 || z11 || i15 > 1)) {
            float bitCount = (float) Long.bitCount(j);
            if (!z11) {
                if ((j & 1) != 0 && !((C0668OooO0o) getChildAt(0).getLayoutParams()).BsUTWEAMAI) {
                    bitCount -= 0.5f;
                }
                int i35 = childCount2 - 1;
                if ((j & ((long) (1 << i35))) != 0 && !((C0668OooO0o) getChildAt(i35).getLayoutParams()).BsUTWEAMAI) {
                    bitCount -= 0.5f;
                }
            }
            int i36 = bitCount > 0.0f ? (int) (((float) (i11 * i13)) / bitCount) : 0;
            for (int i37 = 0; i37 < childCount2; i37++) {
                if ((j & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    C0668OooO0o oooO0o5 = (C0668OooO0o) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        oooO0o5.eyd3OXAZgV = i36;
                        oooO0o5.R7N8DF4OVS = true;
                        if (i37 == 0 && !oooO0o5.BsUTWEAMAI) {
                            oooO0o5.leftMargin = (-i36) / 2;
                        }
                        z = true;
                    } else if (oooO0o5.HISPj7KHQ7) {
                        oooO0o5.eyd3OXAZgV = i36;
                        oooO0o5.R7N8DF4OVS = true;
                        oooO0o5.rightMargin = (-i36) / 2;
                        z = true;
                    } else {
                        if (i37 != 0) {
                            oooO0o5.leftMargin = i36 / 2;
                        }
                        if (i37 != childCount2 - 1) {
                            oooO0o5.rightMargin = i36 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            for (int i38 = 0; i38 < childCount2; i38++) {
                View childAt4 = getChildAt(i38);
                C0668OooO0o oooO0o6 = (C0668OooO0o) childAt4.getLayoutParams();
                if (oooO0o6.R7N8DF4OVS) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((oooO0o6.Wja3o2vx62 * i13) + oooO0o6.eyd3OXAZgV, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i3, i5 != 1073741824 ? i4 : i22);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.mPresenter.OooOO0O(z);
    }

    public void setOnMenuItemClickListener(C0670OooO0oO oooO0oO) {
        this.o0000OO = oooO0oO;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.mPresenter.OooOO0o(drawable);
    }

    public void setOverflowReserved(boolean z) {
        this.mReserveOverflow = z;
    }

    public void setPopupTheme(int i) {
        if (this.mPopupTheme != i) {
            this.mPopupTheme = i;
            if (i == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(Wja3o2vx62 wja3o2vx62) {
        this.mPresenter = wja3o2vx62;
        wja3o2vx62.o0000Oo0 = this;
        Wja3o2vx62(wja3o2vx62.o0000OOO);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }
}
