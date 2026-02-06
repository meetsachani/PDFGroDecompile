package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.stateful.ExtendableSavedState;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import oOOO0O0O.OoooO0.C0677OooOOOO;
import oOOO0O0O.OoooO0.C0684OooOo00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;
import oOOO0O0O.o0OoO0o.C3461HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0OoOOOo.C5044HISPj7KHQ7;
import oOOO0O0O.o0OoOOOo.C5045Wja3o2vx62;
import oOOO0O0O.o0OoOOo0.C5048DxDJysLV5r;
import oOOO0O0O.o0OoOOo0.C5054OooO0o0;
import oOOO0O0O.o0OoOOo0.C5059Wja3o2vx62;
import oOOO0O0O.o0OoOo00.C5120OooOOoo;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

public class FloatingActionButton extends C5120OooOOoo implements C5044HISPj7KHQ7, C5159OooOOOO, C3461HISPj7KHQ7 {
    private static final int AUTO_MINI_LARGEST_SCREEN_WIDTH = 470;
    private static final int DEF_STYLE_RES = 2132018233;
    private static final String EXPANDABLE_WIDGET_HELPER_KEY = "expandableWidgetHelper";
    private static final String LOG_TAG = "FloatingActionButton";
    @Nullable
    private ColorStateList backgroundTint;
    @Nullable
    private PorterDuff.Mode backgroundTintMode;
    private int borderWidth;
    private int customSize;
    @NonNull
    private final C5045Wja3o2vx62 expandableWidgetHelper;
    @NonNull
    private final C0684OooOo00 imageHelper;
    @Nullable
    private PorterDuff.Mode imageMode;
    /* access modifiers changed from: private */
    public int imagePadding;
    @Nullable
    private ColorStateList imageTint;
    private C5054OooO0o0 impl;
    private int maxImageSize;
    public final Rect o0000OO = new Rect();
    public boolean o0000OO0;
    @Nullable
    private ColorStateList rippleColor;
    private int size;
    private final Rect touchArea = new Rect();

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FloatingActionButton(@androidx.annotation.NonNull android.content.Context r17, @androidx.annotation.Nullable android.util.AttributeSet r18) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            int r8 = DEF_STYLE_RES
            r9 = 2130969180(0x7f04025c, float:1.7547035E38)
            r1 = r17
            android.content.Context r1 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r1, r7, r9, r8)
            r0.<init>(r1, r7)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.o0000OO = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.touchArea = r1
            android.content.Context r10 = r16.getContext()
            int[] r3 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooO00o
            r11 = 0
            int[] r6 = new int[r11]
            r1 = r10
            r2 = r18
            r4 = r9
            r5 = r8
            android.content.res.TypedArray r1 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r1, r2, r3, r4, r5, r6)
            r2 = 1
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r10, r1, r2)
            r0.backgroundTint = r3
            r3 = 2
            r4 = -1
            int r3 = r1.getInt(r3, r4)
            r5 = 0
            android.graphics.PorterDuff$Mode r3 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0O(r3, r5)
            r0.backgroundTintMode = r3
            r3 = 12
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r10, r1, r3)
            r0.rippleColor = r3
            r3 = 7
            int r3 = r1.getInt(r3, r4)
            r0.size = r3
            r3 = 6
            int r3 = r1.getDimensionPixelSize(r3, r11)
            r0.customSize = r3
            r3 = 3
            int r3 = r1.getDimensionPixelSize(r3, r11)
            r0.borderWidth = r3
            r3 = 4
            r4 = 0
            float r3 = r1.getDimension(r3, r4)
            r5 = 9
            float r5 = r1.getDimension(r5, r4)
            r6 = 11
            float r4 = r1.getDimension(r6, r4)
            r6 = 16
            boolean r6 = r1.getBoolean(r6, r11)
            r0.o0000OO0 = r6
            android.content.res.Resources r6 = r16.getResources()
            r12 = 2131166771(0x7f070633, float:1.7947797E38)
            int r6 = r6.getDimensionPixelSize(r12)
            r12 = 10
            int r12 = r1.getDimensionPixelSize(r12, r11)
            r0.setMaxImageSize(r12)
            r12 = 15
            oOOO0O0O.o0OoO0.BsUTWEAMAI r12 = oOOO0O0O.o0OoO0.BsUTWEAMAI.HISPj7KHQ7(r10, r1, r12)
            r13 = 8
            oOOO0O0O.o0OoO0.BsUTWEAMAI r13 = oOOO0O0O.o0OoO0.BsUTWEAMAI.HISPj7KHQ7(r10, r1, r13)
            oOOO0O0O.o0OoOooO.OyIbF7L6XB r14 = oOOO0O0O.o0OoOooO.C5148OooO0OO.OooO0Oo
            int[] r15 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOOO0
            android.content.res.TypedArray r8 = r10.obtainStyledAttributes(r7, r15, r9, r8)
            int r15 = r8.getResourceId(r11, r11)
            int r9 = r8.getResourceId(r2, r11)
            r8.recycle()
            oOOO0O0O.o0OoOooO.OooO0O0 r8 = oOOO0O0O.o0OoOooO.C5148OooO0OO.HISPj7KHQ7(r10, r15, r9, r14)
            oOOO0O0O.o0OoOooO.OooO0OO r8 = r8.HISPj7KHQ7()
            r9 = 5
            boolean r9 = r1.getBoolean(r9, r11)
            boolean r2 = r1.getBoolean(r11, r2)
            r0.setEnabled(r2)
            r1.recycle()
            oOOO0O0O.OoooO0.OooOo00 r1 = new oOOO0O0O.OoooO0.OooOo00
            r1.<init>(r0)
            r0.imageHelper = r1
            r2 = 2130969180(0x7f04025c, float:1.7547035E38)
            r1.R7N8DF4OVS(r7, r2)
            oOOO0O0O.o0OoOOOo.Wja3o2vx62 r1 = new oOOO0O0O.o0OoOOOo.Wja3o2vx62
            r1.<init>(r0)
            r0.expandableWidgetHelper = r1
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            r1.OooOOo(r8)
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            android.content.res.ColorStateList r2 = r0.backgroundTint
            android.graphics.PorterDuff$Mode r7 = r0.backgroundTintMode
            android.content.res.ColorStateList r8 = r0.rippleColor
            int r10 = r0.borderWidth
            r1.OooO0Oo(r2, r7, r8, r10)
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            r1.OooO0O0 = r6
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            float r2 = r1.SJowARcXwM
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x010a
            r1.SJowARcXwM = r3
            float r2 = r1.OyIbF7L6XB
            float r6 = r1.OooO00o
            r1.OooOO0O(r3, r2, r6)
        L_0x010a:
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            float r2 = r1.OyIbF7L6XB
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x011d
            r1.OyIbF7L6XB = r5
            float r2 = r1.SJowARcXwM
            float r3 = r1.OooO00o
            r1.OooOO0O(r2, r5, r3)
        L_0x011d:
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            float r2 = r1.OooO00o
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0130
            r1.OooO00o = r4
            float r2 = r1.SJowARcXwM
            float r3 = r1.OyIbF7L6XB
            r1.OooOO0O(r2, r3, r4)
        L_0x0130:
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            r1.OooOOoo(r12)
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            r1.OooOOOO(r13)
            oOOO0O0O.o0OoOOo0.OooO0o0 r1 = r16.getImpl()
            r1.R7N8DF4OVS = r9
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.MATRIX
            r0.setScaleType(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private C5054OooO0o0 getImpl() {
        if (this.impl == null) {
            this.impl = new C5054OooO0o0(this, new SJowARcXwM(this, 17));
        }
        return this.impl;
    }

    public final void BsUTWEAMAI() {
        getImpl().OooO0OO();
    }

    public final int DxDJysLV5r(int i) {
        int i2 = this.customSize;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        return i != -1 ? i != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < AUTO_MINI_LARGEST_SCREEN_WIDTH ? DxDJysLV5r(1) : DxDJysLV5r(0);
    }

    public final boolean R7N8DF4OVS() {
        return this.expandableWidgetHelper.Wja3o2vx62();
    }

    public final void SJowARcXwM() {
        getImpl().OooOo0();
    }

    public final void cWbN6pumKk() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.imageTint;
            if (colorStateList == null) {
                drawable.clearColorFilter();
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.imageMode;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(C0677OooOOOO.BsUTWEAMAI(colorForState, mode));
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().OooOO0(getDrawableState());
    }

    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.backgroundTint;
    }

    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.backgroundTintMode;
    }

    @NonNull
    public C3464Wja3o2vx62 getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().SJowARcXwM();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().OyIbF7L6XB;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().OooO00o;
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().BsUTWEAMAI;
    }

    public int getCustomSize() {
        return this.customSize;
    }

    public int getExpandedComponentIdHint() {
        return this.expandableWidgetHelper.HISPj7KHQ7();
    }

    @Nullable
    public BsUTWEAMAI getHideMotionSpec() {
        return getImpl().OyIbF7L6XB();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.rippleColor;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.rippleColor;
    }

    @NonNull
    public C5148OooO0OO getShapeAppearanceModel() {
        C5148OooO0OO oooO0OO = getImpl().HISPj7KHQ7;
        oooO0OO.getClass();
        return oooO0OO;
    }

    @Nullable
    public BsUTWEAMAI getShowMotionSpec() {
        return getImpl().OooO0O0();
    }

    public int getSize() {
        return this.size;
    }

    public int getSizeDimension() {
        return DxDJysLV5r(this.size);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.imageTint;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.imageMode;
    }

    public boolean getUseCompatPadding() {
        return this.o0000OO0;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().OooO0o();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().OooO0oO();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().OooO();
    }

    public final void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.imagePadding = (sizeDimension - this.maxImageSize) / 2;
        getImpl().OooOo();
        int min = Math.min(View.resolveSize(sizeDimension, i), View.resolveSize(sizeDimension, i2));
        Rect rect = this.o0000OO;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.HISPj7KHQ7());
        C5045Wja3o2vx62 wja3o2vx62 = this.expandableWidgetHelper;
        Bundle bundle = (Bundle) extendableSavedState.o0000OO.get(EXPANDABLE_WIDGET_HELPER_KEY);
        bundle.getClass();
        wja3o2vx62.eyd3OXAZgV(bundle);
    }

    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(onSaveInstanceState);
        extendableSavedState.o0000OO.put(EXPANDABLE_WIDGET_HELPER_KEY, this.expandableWidgetHelper.DxDJysLV5r());
        return extendableSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Rect rect = this.touchArea;
            rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
            int i = rect.left;
            Rect rect2 = this.o0000OO;
            rect.left = i + rect2.left;
            rect.top += rect2.top;
            rect.right -= rect2.right;
            rect.bottom -= rect2.bottom;
            C5054OooO0o0 oooO0o0 = this.impl;
            int i2 = -(oooO0o0.R7N8DF4OVS ? Math.max((oooO0o0.OooO0O0 - oooO0o0.OooO0OO.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i2, i2);
            if (!this.touchArea.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBackgroundColor(int i) {
        Log.i(LOG_TAG, "Setting a custom background is not supported.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        Log.i(LOG_TAG, "Setting a custom background is not supported.");
    }

    public void setBackgroundResource(int i) {
        Log.i(LOG_TAG, "Setting a custom background is not supported.");
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.backgroundTint != colorStateList) {
            this.backgroundTint = colorStateList;
            C5054OooO0o0 impl2 = getImpl();
            C5165SJowARcXwM sJowARcXwM = impl2.Wja3o2vx62;
            if (sJowARcXwM != null) {
                sJowARcXwM.setTintList(colorStateList);
            }
            C5059Wja3o2vx62 wja3o2vx62 = impl2.DxDJysLV5r;
            if (wja3o2vx62 != null) {
                wja3o2vx62.Wja3o2vx62(colorStateList);
            }
        }
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.backgroundTintMode != mode) {
            this.backgroundTintMode = mode;
            C5165SJowARcXwM sJowARcXwM = getImpl().Wja3o2vx62;
            if (sJowARcXwM != null) {
                sJowARcXwM.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        C5054OooO0o0 impl2 = getImpl();
        if (impl2.SJowARcXwM != f) {
            impl2.SJowARcXwM = f;
            impl2.OooOO0O(f, impl2.OyIbF7L6XB, impl2.OooO00o);
        }
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        C5054OooO0o0 impl2 = getImpl();
        if (impl2.OyIbF7L6XB != f) {
            impl2.OyIbF7L6XB = f;
            impl2.OooOO0O(impl2.SJowARcXwM, f, impl2.OooO00o);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        C5054OooO0o0 impl2 = getImpl();
        if (impl2.OooO00o != f) {
            impl2.OooO00o = f;
            impl2.OooOO0O(impl2.SJowARcXwM, impl2.OyIbF7L6XB, f);
        }
    }

    public void setCompatPressedTranslationZResource(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        } else if (i != this.customSize) {
            this.customSize = i;
            requestLayout();
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        C5165SJowARcXwM sJowARcXwM = getImpl().Wja3o2vx62;
        if (sJowARcXwM != null) {
            sJowARcXwM.OooOo00(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().R7N8DF4OVS) {
            getImpl().R7N8DF4OVS = z;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        this.expandableWidgetHelper.BsUTWEAMAI(i);
    }

    public void setHideMotionSpec(@Nullable BsUTWEAMAI bsUTWEAMAI) {
        getImpl().OooOOOO(bsUTWEAMAI);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(BsUTWEAMAI.Wja3o2vx62(i, getContext()));
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().OooOo0o();
            if (this.imageTint != null) {
                cWbN6pumKk();
            }
        }
    }

    public void setImageResource(int i) {
        this.imageHelper.SJowARcXwM(i);
        cWbN6pumKk();
    }

    public void setMaxImageSize(int i) {
        this.maxImageSize = i;
        getImpl().OooOOOo(i);
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().OooOOO0();
    }

    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().OooOOO0();
    }

    public void setShadowPaddingEnabled(boolean z) {
        C5054OooO0o0 impl2 = getImpl();
        impl2.cWbN6pumKk = z;
        impl2.OooOo();
    }

    public void setShapeAppearanceModel(@NonNull C5148OooO0OO oooO0OO) {
        getImpl().OooOOo(oooO0OO);
    }

    public void setShowMotionSpec(@Nullable BsUTWEAMAI bsUTWEAMAI) {
        getImpl().OooOOoo(bsUTWEAMAI);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(BsUTWEAMAI.Wja3o2vx62(i, getContext()));
    }

    public void setSize(int i) {
        this.customSize = 0;
        if (i != this.size) {
            this.size = i;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.imageTint != colorStateList) {
            this.imageTint = colorStateList;
            cWbN6pumKk();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.imageMode != mode) {
            this.imageMode = mode;
            cWbN6pumKk();
        }
    }

    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().OooOOO();
    }

    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().OooOOO();
    }

    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().OooOOO();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.o0000OO0 != z) {
            this.o0000OO0 = z;
            getImpl().OooO0oo();
        }
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends C3464Wja3o2vx62 {
        private static final boolean AUTO_HIDE_DEFAULT = true;
        private boolean autoHideEnabled;
        private C5048DxDJysLV5r internalAutoHideListener;
        private Rect tmpRect;

        public BaseBehavior() {
            this.autoHideEnabled = true;
        }

        public final boolean BsUTWEAMAI(Rect rect, View view) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.o0000OO;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public final boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List OooO0O0 = coordinatorLayout.OooO0O0(floatingActionButton);
            int size = OooO0O0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = (View) OooO0O0.get(i3);
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if ((layoutParams instanceof C3459BsUTWEAMAI ? ((C3459BsUTWEAMAI) layoutParams).HISPj7KHQ7 instanceof BottomSheetBehavior : false) && OooOOO0(view2, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.OooO0oo(i, floatingActionButton);
            Rect rect = floatingActionButton.o0000OO;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                C3459BsUTWEAMAI bsUTWEAMAI = (C3459BsUTWEAMAI) floatingActionButton.getLayoutParams();
                int i4 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - bsUTWEAMAI.rightMargin ? rect.right : floatingActionButton.getLeft() <= bsUTWEAMAI.leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - bsUTWEAMAI.bottomMargin) {
                    i2 = rect.bottom;
                } else if (floatingActionButton.getTop() <= bsUTWEAMAI.topMargin) {
                    i2 = -rect.top;
                }
                if (i2 != 0) {
                    int i5 = C1550OoooOo0.HISPj7KHQ7;
                    floatingActionButton.offsetTopAndBottom(i2);
                }
                if (i4 != 0) {
                    int i6 = C1550OoooOo0.HISPj7KHQ7;
                    floatingActionButton.offsetLeftAndRight(i4);
                }
            }
            return true;
        }

        public final boolean OooOOO0(View view, FloatingActionButton floatingActionButton) {
            if (!(this.autoHideEnabled && ((C3459BsUTWEAMAI) floatingActionButton.getLayoutParams()).R7N8DF4OVS == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((C3459BsUTWEAMAI) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.BsUTWEAMAI();
            } else {
                floatingActionButton.SJowARcXwM();
            }
            return true;
        }

        public final boolean SJowARcXwM(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams instanceof C3459BsUTWEAMAI ? ((C3459BsUTWEAMAI) layoutParams).HISPj7KHQ7 instanceof BottomSheetBehavior : false) {
                OooOOO0(view2, floatingActionButton);
            }
            return false;
        }

        public final void cWbN6pumKk(C3459BsUTWEAMAI bsUTWEAMAI) {
            if (bsUTWEAMAI.SJowARcXwM == 0) {
                bsUTWEAMAI.SJowARcXwM = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.OooO0O0);
            this.autoHideEnabled = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.rippleColor != colorStateList) {
            this.rippleColor = colorStateList;
            getImpl().OooOOo0(this.rippleColor);
        }
    }
}
