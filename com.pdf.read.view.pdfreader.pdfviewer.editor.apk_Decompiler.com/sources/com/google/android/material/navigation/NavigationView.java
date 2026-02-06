package com.google.android.material.navigation;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooO.SJowARcXwM;
import oOOO0O0O.Oooo.C0574OooO00o;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o000oo0.BsUTWEAMAI;
import oOOO0O0O.o000oo0.DxDJysLV5r;
import oOOO0O0O.o00oOoo0.C3185OooOO0;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOo00.C5100DxDJysLV5r;
import oOOO0O0O.o0OoOo00.C5107OooO0o;
import oOOO0O0O.o0OoOo00.C5110OooO0oo;
import oOOO0O0O.o0OoOo0o.C5127HISPj7KHQ7;
import oOOO0O0O.o0OoOo0o.C5129eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5144HISPj7KHQ7;
import oOOO0O0O.o0OoOooO.C5147OooO0O0;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5160OooOOOo;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0ooOOoo.C5653OooO00o;
import oOOO0O0O.o0ooOOoo.C5658Wja3o2vx62;
import oOOO0O0O.o0ooOOoo.C5659cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class NavigationView extends C5110OooO0oo implements C5658Wja3o2vx62 {
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int DEF_STYLE_RES = 2132018234;
    private static final int[] DISABLED_STATE_SET = {-16842910};
    private static final int PRESENTER_NAVIGATION_VIEW_ID = 1;
    private final DxDJysLV5r backDrawerListener;
    /* access modifiers changed from: private */
    public final C5659cWbN6pumKk backOrchestrator;
    private boolean bottomInsetScrimEnabled = true;
    private int drawerLayoutCornerSize = 0;
    private final boolean drawerLayoutCornerSizeBackAnimationEnabled;
    private final int drawerLayoutCornerSizeBackAnimationMax;
    private final int maxWidth;
    @NonNull
    private final C5100DxDJysLV5r menu;
    private MenuInflater menuInflater;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    /* access modifiers changed from: private */
    public final C5107OooO0o presenter;
    private final C5160OooOOOo shapeableDelegate;
    private final C5653OooO00o sideContainerBackHelper;
    /* access modifiers changed from: private */
    public final int[] tmpLocation = new int[2];
    private boolean topInsetScrimEnabled = true;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public Bundle o0000OO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = parcel.readBundle(classLoader);
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.o0000OO);
        }
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.OoooO00.OooO0Oo, oOOO0O0O.o0OoOo00.DxDJysLV5r] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public NavigationView(@androidx.annotation.NonNull android.content.Context r19, @androidx.annotation.Nullable android.util.AttributeSet r20) {
        /*
            r18 = this;
            r0 = r18
            r7 = r20
            int r9 = DEF_STYLE_RES
            r10 = 2130969629(0x7f04041d, float:1.7547945E38)
            r1 = r19
            android.content.Context r1 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r1, r7, r10, r9)
            r0.<init>(r1, r7)
            oOOO0O0O.o0OoOo00.OooO0o r11 = new oOOO0O0O.o0OoOo00.OooO0o
            r11.<init>()
            r0.presenter = r11
            r12 = 2
            int[] r1 = new int[r12]
            r0.tmpLocation = r1
            r13 = 1
            r0.topInsetScrimEnabled = r13
            r0.bottomInsetScrimEnabled = r13
            r14 = 0
            r0.drawerLayoutCornerSize = r14
            int r1 = android.os.Build.VERSION.SDK_INT
            r15 = 33
            if (r1 < r15) goto L_0x0032
            oOOO0O0O.o0OoOooO.OooOOo r1 = new oOOO0O0O.o0OoOooO.OooOOo
            r1.<init>(r0)
            goto L_0x0037
        L_0x0032:
            oOOO0O0O.o0OoOooO.OooOOo0 r1 = new oOOO0O0O.o0OoOooO.OooOOo0
            r1.<init>(r0)
        L_0x0037:
            r0.shapeableDelegate = r1
            oOOO0O0O.o0ooOOoo.OooO00o r1 = new oOOO0O0O.o0ooOOoo.OooO00o
            r1.<init>(r0)
            r0.sideContainerBackHelper = r1
            oOOO0O0O.o0ooOOoo.cWbN6pumKk r1 = new oOOO0O0O.o0ooOOoo.cWbN6pumKk
            r1.<init>(r0, r0)
            r0.backOrchestrator = r1
            oOOO0O0O.o0OoOo0o.Wja3o2vx62 r1 = new oOOO0O0O.o0OoOo0o.Wja3o2vx62
            r1.<init>(r0)
            r0.backDrawerListener = r1
            android.content.Context r6 = r18.getContext()
            oOOO0O0O.o0OoOo00.DxDJysLV5r r5 = new oOOO0O0O.o0OoOo00.DxDJysLV5r
            r5.<init>(r6)
            r0.menu = r5
            int[] r4 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOOo0
            int[] r3 = new int[r14]
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r6, r7, r10, r9)
            r1 = r6
            r2 = r20
            r16 = r3
            r3 = r4
            r15 = r4
            r4 = r10
            r17 = r5
            r5 = r9
            r8 = r6
            r6 = r16
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r1, r2, r3, r4, r5, r6)
            oOOO0O0O.OoooO0.o0000Ooo r1 = new oOOO0O0O.OoooO0.o0000Ooo
            android.content.res.TypedArray r2 = r8.obtainStyledAttributes(r7, r15, r10, r9)
            r1.<init>(r8, r2)
            boolean r2 = r1.OooOO0(r13)
            if (r2 == 0) goto L_0x0089
            android.graphics.drawable.Drawable r2 = r1.cWbN6pumKk(r13)
            int r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r0.setBackground(r2)
        L_0x0089:
            r2 = 7
            int r2 = r1.R7N8DF4OVS(r2, r14)
            r0.drawerLayoutCornerSize = r2
            if (r2 != 0) goto L_0x0094
            r2 = r13
            goto L_0x0095
        L_0x0094:
            r2 = r14
        L_0x0095:
            r0.drawerLayoutCornerSizeBackAnimationEnabled = r2
            android.content.res.Resources r2 = r18.getResources()
            r3 = 2131166507(0x7f07052b, float:1.7947261E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r0.drawerLayoutCornerSizeBackAnimationMax = r2
            android.graphics.drawable.Drawable r2 = r18.getBackground()
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV.HISPj7KHQ7(r2)
            if (r2 == 0) goto L_0x00b0
            if (r3 == 0) goto L_0x00ca
        L_0x00b0:
            oOOO0O0O.o0OoOooO.OooO0O0 r2 = oOOO0O0O.o0OoOooO.C5148OooO0OO.Wja3o2vx62(r8, r7, r10, r9)
            oOOO0O0O.o0OoOooO.OooO0OO r2 = r2.HISPj7KHQ7()
            oOOO0O0O.o0OoOooO.SJowARcXwM r4 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            r4.<init>((oOOO0O0O.o0OoOooO.C5148OooO0OO) r2)
            if (r3 == 0) goto L_0x00c2
            r4.OooOo0(r3)
        L_0x00c2:
            r4.OooOOOO(r8)
            int r2 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r0.setBackground(r4)
        L_0x00ca:
            r2 = 8
            boolean r3 = r1.OooOO0(r2)
            if (r3 == 0) goto L_0x00da
            int r2 = r1.R7N8DF4OVS(r2, r14)
            float r2 = (float) r2
            r0.setElevation(r2)
        L_0x00da:
            boolean r2 = r1.HISPj7KHQ7(r12, r14)
            r0.setFitsSystemWindows(r2)
            r2 = 3
            int r2 = r1.R7N8DF4OVS(r2, r14)
            r0.maxWidth = r2
            r2 = 31
            boolean r3 = r1.OooOO0(r2)
            r4 = 0
            if (r3 == 0) goto L_0x00f6
            android.content.res.ColorStateList r2 = r1.eyd3OXAZgV(r2)
            goto L_0x00f7
        L_0x00f6:
            r2 = r4
        L_0x00f7:
            r3 = 34
            boolean r5 = r1.OooOO0(r3)
            if (r5 == 0) goto L_0x0104
            int r3 = r1.OooO0o0(r3, r14)
            goto L_0x0105
        L_0x0104:
            r3 = r14
        L_0x0105:
            r5 = 16842808(0x1010038, float:2.3693715E-38)
            if (r3 != 0) goto L_0x0110
            if (r2 != 0) goto L_0x0110
            android.content.res.ColorStateList r2 = r0.OyIbF7L6XB(r5)
        L_0x0110:
            r6 = 14
            boolean r7 = r1.OooOO0(r6)
            if (r7 == 0) goto L_0x011d
            android.content.res.ColorStateList r5 = r1.eyd3OXAZgV(r6)
            goto L_0x0121
        L_0x011d:
            android.content.res.ColorStateList r5 = r0.OyIbF7L6XB(r5)
        L_0x0121:
            r6 = 24
            boolean r7 = r1.OooOO0(r6)
            if (r7 == 0) goto L_0x012e
            int r6 = r1.OooO0o0(r6, r14)
            goto L_0x012f
        L_0x012e:
            r6 = r14
        L_0x012f:
            r7 = 25
            boolean r7 = r1.HISPj7KHQ7(r7, r13)
            r9 = 13
            boolean r10 = r1.OooOO0(r9)
            if (r10 == 0) goto L_0x0144
            int r9 = r1.R7N8DF4OVS(r9, r14)
            r0.setItemIconSize(r9)
        L_0x0144:
            r9 = 26
            boolean r10 = r1.OooOO0(r9)
            if (r10 == 0) goto L_0x0151
            android.content.res.ColorStateList r9 = r1.eyd3OXAZgV(r9)
            goto L_0x0152
        L_0x0151:
            r9 = r4
        L_0x0152:
            if (r6 != 0) goto L_0x015d
            if (r9 != 0) goto L_0x015d
            r9 = 16842806(0x1010036, float:2.369371E-38)
            android.content.res.ColorStateList r9 = r0.OyIbF7L6XB(r9)
        L_0x015d:
            r10 = 10
            android.graphics.drawable.Drawable r10 = r1.cWbN6pumKk(r10)
            if (r10 != 0) goto L_0x0199
            r12 = 17
            boolean r12 = r1.OooOO0(r12)
            if (r12 != 0) goto L_0x0175
            r12 = 18
            boolean r12 = r1.OooOO0(r12)
            if (r12 == 0) goto L_0x0199
        L_0x0175:
            android.content.Context r10 = r18.getContext()
            r12 = 19
            android.content.res.ColorStateList r10 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(r10, r1, r12)
            android.graphics.drawable.InsetDrawable r10 = r0.OooO00o(r1, r10)
            r12 = 16
            android.content.res.ColorStateList r12 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(r8, r1, r12)
            if (r12 == 0) goto L_0x0199
            android.graphics.drawable.InsetDrawable r15 = r0.OooO00o(r1, r4)
            android.graphics.drawable.RippleDrawable r13 = new android.graphics.drawable.RippleDrawable
            r13.<init>(r12, r4, r15)
            r11.o0000oO0 = r13
            r11.Wja3o2vx62()
        L_0x0199:
            r4 = 11
            boolean r12 = r1.OooOO0(r4)
            if (r12 == 0) goto L_0x01a8
            int r4 = r1.R7N8DF4OVS(r4, r14)
            r0.setItemHorizontalPadding(r4)
        L_0x01a8:
            r4 = 27
            boolean r12 = r1.OooOO0(r4)
            if (r12 == 0) goto L_0x01b7
            int r4 = r1.R7N8DF4OVS(r4, r14)
            r0.setItemVerticalPadding(r4)
        L_0x01b7:
            r4 = 6
            int r4 = r1.R7N8DF4OVS(r4, r14)
            r0.setDividerInsetStart(r4)
            r4 = 5
            int r12 = r1.R7N8DF4OVS(r4, r14)
            r0.setDividerInsetEnd(r12)
            r4 = 33
            int r4 = r1.R7N8DF4OVS(r4, r14)
            r0.setSubheaderInsetStart(r4)
            r4 = 32
            int r4 = r1.R7N8DF4OVS(r4, r14)
            r0.setSubheaderInsetEnd(r4)
            r4 = 35
            boolean r12 = r0.topInsetScrimEnabled
            boolean r4 = r1.HISPj7KHQ7(r4, r12)
            r0.setTopInsetScrimEnabled(r4)
            r4 = 4
            boolean r12 = r0.bottomInsetScrimEnabled
            boolean r4 = r1.HISPj7KHQ7(r4, r12)
            r0.setBottomInsetScrimEnabled(r4)
            r4 = 12
            int r4 = r1.R7N8DF4OVS(r4, r14)
            r12 = 15
            r13 = 1
            int r12 = r1.OooO0O0(r12, r13)
            r0.setItemMaxLines(r12)
            oOOO0O0O.o0OO.SJowARcXwM r12 = new oOOO0O0O.o0OO.SJowARcXwM
            r13 = 20
            r12.<init>(r0, r13)
            r13 = r17
            r13.OooOo(r12)
            r11.OooO0oO()
            r11.OooO0OO(r8, r13)
            if (r3 == 0) goto L_0x0217
            r11.o0000Oo0 = r3
            r11.Wja3o2vx62()
        L_0x0217:
            r11.o0000Oo = r2
            r11.Wja3o2vx62()
            r11.o0000o0o = r5
            r11.Wja3o2vx62()
            int r2 = r18.getOverScrollMode()
            r11.OooO(r2)
            if (r6 == 0) goto L_0x022f
            r11.o0000OoO = r6
            r11.Wja3o2vx62()
        L_0x022f:
            r11.o0000o0 = r7
            r11.Wja3o2vx62()
            r11.o0000o0O = r9
            r11.Wja3o2vx62()
            r11.o0000o = r10
            r11.Wja3o2vx62()
            r11.o0000oo0 = r4
            r11.Wja3o2vx62()
            r13.Wja3o2vx62(r11)
            oOOO0O0O.OoooO00.OooOOo r2 = r11.OooO0o0(r0)
            android.view.View r2 = (android.view.View) r2
            r0.addView(r2)
            r2 = 28
            boolean r3 = r1.OooOO0(r2)
            if (r3 == 0) goto L_0x0274
            int r2 = r1.OooO0o0(r2, r14)
            oOOO0O0O.o0OoOo00.cWbN6pumKk r3 = r11.o0000OOO
            if (r3 == 0) goto L_0x0263
            r4 = 1
            r3.cWbN6pumKk(r4)
        L_0x0263:
            android.view.MenuInflater r3 = r18.getMenuInflater()
            r3.inflate(r2, r13)
            oOOO0O0O.o0OoOo00.cWbN6pumKk r2 = r11.o0000OOO
            if (r2 == 0) goto L_0x0271
            r2.cWbN6pumKk(r14)
        L_0x0271:
            r11.Wja3o2vx62()
        L_0x0274:
            r2 = 9
            boolean r3 = r1.OooOO0(r2)
            if (r3 == 0) goto L_0x0283
            int r2 = r1.OooO0o0(r2, r14)
            r11.OooO0o(r2)
        L_0x0283:
            r1.OooOOO0()
            oOOO0O0O.OooOooo.OooOo0O r1 = new oOOO0O0O.OooOooo.OooOo0O
            r2 = 5
            r1.<init>(r0, r2)
            r0.onGlobalLayoutListener = r1
            android.view.ViewTreeObserver r1 = r18.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r2 = r0.onGlobalLayoutListener
            r1.addOnGlobalLayoutListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private MenuInflater getMenuInflater() {
        if (this.menuInflater == null) {
            this.menuInflater = new C0574OooO00o(getContext());
        }
        return this.menuInflater;
    }

    public final void BsUTWEAMAI(oo0o0Oo oo0o0oo) {
        this.presenter.BsUTWEAMAI(oo0o0oo);
    }

    public final void DxDJysLV5r() {
        Pair OooO0o = OooO0o();
        DrawerLayout drawerLayout = (DrawerLayout) OooO0o.first;
        Wja3o2vx62 eyd3OXAZgV = this.sideContainerBackHelper.eyd3OXAZgV();
        if (eyd3OXAZgV == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.DxDJysLV5r(this, true);
            return;
        }
        int i = ((BsUTWEAMAI) OooO0o.second).HISPj7KHQ7;
        int i2 = C5127HISPj7KHQ7.HISPj7KHQ7;
        this.sideContainerBackHelper.cWbN6pumKk(eyd3OXAZgV, i, new SJowARcXwM(7, (KeyEvent.Callback) this, (Object) drawerLayout), new C3185OooOO0(drawerLayout, 3));
    }

    public final void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        Pair OooO0o = OooO0o();
        C5653OooO00o oooO00o = this.sideContainerBackHelper;
        int i = ((BsUTWEAMAI) OooO0o.second).HISPj7KHQ7;
        if (oooO00o.BsUTWEAMAI(wja3o2vx62) != null) {
            oooO00o.SJowARcXwM(i, wja3o2vx62.HISPj7KHQ7(), wja3o2vx62.Wja3o2vx62() == 0);
        }
        if (this.drawerLayoutCornerSizeBackAnimationEnabled) {
            this.drawerLayoutCornerSize = C5010HISPj7KHQ7.eyd3OXAZgV(this.sideContainerBackHelper.HISPj7KHQ7(wja3o2vx62.HISPj7KHQ7()), 0, this.drawerLayoutCornerSizeBackAnimationMax);
            OooO0o0(getWidth(), getHeight());
        }
    }

    public final InsetDrawable OooO00o(C0734o0000Ooo o0000ooo, ColorStateList colorStateList) {
        C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM(C5148OooO0OO.HISPj7KHQ7(getContext(), o0000ooo.OooO0o0(17, 0), o0000ooo.OooO0o0(18, 0), new C5144HISPj7KHQ7((float) 0)).HISPj7KHQ7());
        sJowARcXwM.OooOo0(colorStateList);
        return new InsetDrawable(sJowARcXwM, o0000ooo.R7N8DF4OVS(22, 0), o0000ooo.R7N8DF4OVS(23, 0), o0000ooo.R7N8DF4OVS(21, 0), o0000ooo.R7N8DF4OVS(20, 0));
    }

    public final boolean OooO0O0() {
        return this.bottomInsetScrimEnabled;
    }

    public final boolean OooO0OO() {
        return this.topInsetScrimEnabled;
    }

    public final void OooO0Oo() {
        if (this.drawerLayoutCornerSizeBackAnimationEnabled && this.drawerLayoutCornerSize != 0) {
            this.drawerLayoutCornerSize = 0;
            OooO0o0(getWidth(), getHeight());
        }
    }

    public final Pair OooO0o() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof BsUTWEAMAI)) {
            return new Pair((DrawerLayout) parent, (BsUTWEAMAI) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    public final void OooO0o0(int i, int i2) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof BsUTWEAMAI)) {
            if ((this.drawerLayoutCornerSize > 0 || this.drawerLayoutCornerSizeBackAnimationEnabled) && (getBackground() instanceof C5165SJowARcXwM)) {
                int i3 = ((BsUTWEAMAI) getLayoutParams()).HISPj7KHQ7;
                int i4 = C1550OoooOo0.HISPj7KHQ7;
                boolean z = Gravity.getAbsoluteGravity(i3, getLayoutDirection()) == 3;
                C5165SJowARcXwM sJowARcXwM = (C5165SJowARcXwM) getBackground();
                C5148OooO0OO OooOO0O = sJowARcXwM.OooOO0O();
                OooOO0O.getClass();
                C5147OooO0O0 oooO0O0 = new C5147OooO0O0(OooOO0O);
                oooO0O0.eyd3OXAZgV((float) this.drawerLayoutCornerSize);
                if (z) {
                    oooO0O0.OooO0o(0.0f);
                    oooO0O0.cWbN6pumKk(0.0f);
                } else {
                    oooO0O0.OooOO0(0.0f);
                    oooO0O0.OooO0O0(0.0f);
                }
                C5148OooO0OO HISPj7KHQ7 = oooO0O0.HISPj7KHQ7();
                sJowARcXwM.setShapeAppearanceModel(HISPj7KHQ7);
                C5160OooOOOo oooOOOo = this.shapeableDelegate;
                oooOOOo.eyd3OXAZgV = HISPj7KHQ7;
                oooOOOo.eyd3OXAZgV();
                oooOOOo.HISPj7KHQ7(this);
                C5160OooOOOo oooOOOo2 = this.shapeableDelegate;
                oooOOOo2.DxDJysLV5r = new RectF(0.0f, 0.0f, (float) i, (float) i2);
                oooOOOo2.eyd3OXAZgV();
                oooOOOo2.HISPj7KHQ7(this);
                C5160OooOOOo oooOOOo3 = this.shapeableDelegate;
                oooOOOo3.Wja3o2vx62 = true;
                oooOOOo3.HISPj7KHQ7(this);
            }
        }
    }

    public final ColorStateList OyIbF7L6XB(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = DISABLED_STATE_SET;
        return new ColorStateList(new int[][]{iArr, CHECKED_STATE_SET, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public final void Wja3o2vx62() {
        OooO0o();
        this.sideContainerBackHelper.R7N8DF4OVS();
        OooO0Oo();
    }

    public final void dispatchDraw(Canvas canvas) {
        C5160OooOOOo oooOOOo = this.shapeableDelegate;
        if (oooOOOo.Wja3o2vx62()) {
            Path path = oooOOOo.BsUTWEAMAI;
            if (!path.isEmpty()) {
                canvas.save();
                canvas.clipPath(path);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        OooO0o();
        this.sideContainerBackHelper.DxDJysLV5r(wja3o2vx62);
    }

    public C5653OooO00o getBackHelper() {
        return this.sideContainerBackHelper;
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.presenter.o0000OOO.Wja3o2vx62();
    }

    public int getDividerInsetEnd() {
        return this.presenter.o000O000;
    }

    public int getDividerInsetStart() {
        return this.presenter.o000;
    }

    public int getHeaderCount() {
        return this.presenter.o0000OO0.getChildCount();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.presenter.o0000o;
    }

    public int getItemHorizontalPadding() {
        return this.presenter.o0000oOO;
    }

    public int getItemIconPadding() {
        return this.presenter.o0000oo0;
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.presenter.o0000o0o;
    }

    public int getItemMaxLines() {
        return this.presenter.OooO0Oo();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.presenter.o0000o0O;
    }

    public int getItemVerticalPadding() {
        return this.presenter.o0000oOo;
    }

    @NonNull
    public Menu getMenu() {
        return this.menu;
    }

    public int getSubheaderInsetEnd() {
        return this.presenter.o000O0o;
    }

    public int getSubheaderInsetStart() {
        return this.presenter.o000OoO;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C5165SJowARcXwM) {
            C8259OooOO0O.o00ooo(this, (C5165SJowARcXwM) background);
        }
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.backOrchestrator.HISPj7KHQ7()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.OooO0oo(this.backDrawerListener);
            drawerLayout.HISPj7KHQ7(this.backDrawerListener);
            if (DrawerLayout.OooO0o0(this)) {
                this.backOrchestrator.Wja3o2vx62(true);
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).OooO0oo(this.backDrawerListener);
        }
    }

    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.maxWidth), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.maxWidth, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        this.menu.OooOo0(savedState.o0000OO);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, com.google.android.material.navigation.NavigationView$SavedState] */
    public final Parcelable onSaveInstanceState() {
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        absSavedState.o0000OO = bundle;
        this.menu.OooOo0o(bundle);
        return absSavedState;
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OooO0o0(i, i2);
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.bottomInsetScrimEnabled = z;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.menu.findItem(i);
        if (findItem != null) {
            this.presenter.o0000OOO.R7N8DF4OVS((OooO0o) findItem);
        }
    }

    public void setDividerInsetEnd(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o000O000 = i;
        oooO0o.Wja3o2vx62();
    }

    public void setDividerInsetStart(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o000 = i;
        oooO0o.Wja3o2vx62();
    }

    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof C5165SJowARcXwM) {
            ((C5165SJowARcXwM) background).OooOo00(f);
        }
    }

    public void setForceCompatClippingEnabled(boolean z) {
        C5160OooOOOo oooOOOo = this.shapeableDelegate;
        if (z != oooOOOo.HISPj7KHQ7) {
            oooOOOo.HISPj7KHQ7 = z;
            oooOOOo.HISPj7KHQ7(this);
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000o = drawable;
        oooO0o.Wja3o2vx62();
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000oOO = i;
        oooO0o.Wja3o2vx62();
    }

    public void setItemHorizontalPaddingResource(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000oOO = getResources().getDimensionPixelSize(i);
        oooO0o.Wja3o2vx62();
    }

    public void setItemIconPadding(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000oo0 = i;
        oooO0o.Wja3o2vx62();
    }

    public void setItemIconPaddingResource(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000oo0 = getResources().getDimensionPixelSize(i);
        oooO0o.Wja3o2vx62();
    }

    public void setItemIconSize(int i) {
        C5107OooO0o oooO0o = this.presenter;
        if (oooO0o.o0000ooO != i) {
            oooO0o.o0000ooO = i;
            oooO0o.o000Ooo = true;
            oooO0o.Wja3o2vx62();
        }
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000o0o = colorStateList;
        oooO0o.Wja3o2vx62();
    }

    public void setItemMaxLines(int i) {
        this.presenter.OooO0oo(i);
    }

    public void setItemTextAppearance(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000OoO = i;
        oooO0o.Wja3o2vx62();
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000o0 = z;
        oooO0o.Wja3o2vx62();
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000o0O = colorStateList;
        oooO0o.Wja3o2vx62();
    }

    public void setItemVerticalPadding(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000oOo = i;
        oooO0o.Wja3o2vx62();
    }

    public void setItemVerticalPaddingResource(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o0000oOo = getResources().getDimensionPixelSize(i);
        oooO0o.Wja3o2vx62();
    }

    public void setNavigationItemSelectedListener(@Nullable C5129eyd3OXAZgV eyd3oxazgv) {
    }

    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        C5107OooO0o oooO0o = this.presenter;
        if (oooO0o != null) {
            oooO0o.OooO(i);
        }
    }

    public void setSubheaderInsetEnd(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o000O0o = i;
        oooO0o.Wja3o2vx62();
    }

    public void setSubheaderInsetStart(int i) {
        C5107OooO0o oooO0o = this.presenter;
        oooO0o.o000OoO = i;
        oooO0o.Wja3o2vx62();
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.topInsetScrimEnabled = z;
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.menu.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.presenter.o0000OOO.R7N8DF4OVS((OooO0o) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
