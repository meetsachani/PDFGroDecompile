package oOOO0O0O.o0OoO0oo;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.google.logging.type.LogSeverity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00oOoo0.C3185OooOO0;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5142BsUTWEAMAI;
import oOOO0O0O.o0OoOooO.C5143DxDJysLV5r;
import oOOO0O0O.o0OoOooO.C5146OooO00o;
import oOOO0O0O.o0OoOooO.C5147OooO0O0;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;

/* renamed from: oOOO0O0O.o0OoO0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5031eyd3OXAZgV {
    private static final float CARD_VIEW_SHADOW_MULTIPLIER = 1.5f;
    private static final int CHECKED_ICON_LAYER_INDEX = 2;
    private static final Drawable CHECKED_ICON_NONE = (Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null);
    private static final double COS_45 = Math.cos(Math.toRadians(45.0d));
    private static final int DEFAULT_STROKE_VALUE = -1;
    @NonNull
    private final C5165SJowARcXwM bgDrawable;
    private boolean checkable;
    private float checkedAnimationProgress = 0.0f;
    @Nullable
    private Drawable checkedIcon;
    private int checkedIconGravity;
    private int checkedIconMargin;
    private int checkedIconSize;
    @Nullable
    private ColorStateList checkedIconTint;
    @Nullable
    private LayerDrawable clickableForegroundDrawable;
    @Nullable
    private C5165SJowARcXwM compatRippleDrawable;
    @Nullable
    private Drawable fgDrawable;
    @NonNull
    private final C5165SJowARcXwM foregroundContentDrawable;
    @Nullable
    private C5165SJowARcXwM foregroundShapeDrawable;
    @Nullable
    private ValueAnimator iconAnimator;
    private final TimeInterpolator iconFadeAnimInterpolator;
    private final int iconFadeInAnimDuration;
    private final int iconFadeOutAnimDuration;
    private boolean isBackgroundOverwritten = false;
    @NonNull
    private final MaterialCardView materialCardView;
    @Nullable
    private ColorStateList rippleColor;
    @Nullable
    private Drawable rippleDrawable;
    @Nullable
    private C5148OooO0OO shapeAppearanceModel;
    @Nullable
    private ColorStateList strokeColor;
    private int strokeWidth;
    @NonNull
    private final Rect userContentPadding = new Rect();

    public C5031eyd3OXAZgV(MaterialCardView materialCardView2, AttributeSet attributeSet, int i) {
        this.materialCardView = materialCardView2;
        C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM(materialCardView2.getContext(), attributeSet, R.attr.materialCardViewStyle, i);
        this.bgDrawable = sJowARcXwM;
        sJowARcXwM.OooOOOO(materialCardView2.getContext());
        sJowARcXwM.OooOoO();
        C5148OooO0OO OooOO0O = sJowARcXwM.OooOO0O();
        OooOO0O.getClass();
        C5147OooO0O0 oooO0O0 = new C5147OooO0O0(OooOO0O);
        TypedArray obtainStyledAttributes = materialCardView2.getContext().obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.DxDJysLV5r, R.attr.materialCardViewStyle, R.style.CardView);
        if (obtainStyledAttributes.hasValue(3)) {
            oooO0O0.eyd3OXAZgV(obtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.foregroundContentDrawable = new C5165SJowARcXwM();
        OooOooo(oooO0O0.HISPj7KHQ7());
        this.iconFadeAnimInterpolator = C5654OooO0O0.DxDJysLV5r(materialCardView2.getContext(), R.attr.motionEasingLinearInterpolator, C5010HISPj7KHQ7.HISPj7KHQ7);
        this.iconFadeInAnimDuration = C5654OooO0O0.eyd3OXAZgV(materialCardView2.getContext(), R.attr.motionDurationShort2, LogSeverity.NOTICE_VALUE);
        this.iconFadeOutAnimDuration = C5654OooO0O0.eyd3OXAZgV(materialCardView2.getContext(), R.attr.motionDurationShort1, LogSeverity.NOTICE_VALUE);
        obtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void HISPj7KHQ7(C5031eyd3OXAZgV eyd3oxazgv, ValueAnimator valueAnimator) {
        eyd3oxazgv.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eyd3oxazgv.checkedIcon.setAlpha((int) (255.0f * floatValue));
        eyd3oxazgv.checkedAnimationProgress = floatValue;
    }

    public static float eyd3OXAZgV(C5143DxDJysLV5r dxDJysLV5r, float f) {
        if (dxDJysLV5r instanceof C5146OooO00o) {
            return (float) ((1.0d - COS_45) * ((double) f));
        }
        if (dxDJysLV5r instanceof C5142BsUTWEAMAI) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final C5165SJowARcXwM BsUTWEAMAI() {
        return this.bgDrawable;
    }

    public final void DxDJysLV5r() {
        Drawable drawable = this.rippleDrawable;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.rippleDrawable.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.rippleDrawable.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    public final int OooO() {
        ColorStateList colorStateList = this.strokeColor;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public final int OooO00o() {
        return this.checkedIconMargin;
    }

    public final int OooO0O0() {
        return this.checkedIconSize;
    }

    public final ColorStateList OooO0OO() {
        return this.checkedIconTint;
    }

    public final LayerDrawable OooO0Oo() {
        if (this.rippleDrawable == null) {
            this.foregroundShapeDrawable = new C5165SJowARcXwM(this.shapeAppearanceModel);
            this.rippleDrawable = new RippleDrawable(this.rippleColor, (Drawable) null, this.foregroundShapeDrawable);
        }
        if (this.clickableForegroundDrawable == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.rippleDrawable, this.foregroundContentDrawable, this.checkedIcon});
            this.clickableForegroundDrawable = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.clickableForegroundDrawable;
    }

    public final float OooO0o() {
        return this.bgDrawable.OooOO0();
    }

    public final float OooO0o0() {
        return this.bgDrawable.OooOO0o();
    }

    public final ColorStateList OooO0oO() {
        return this.rippleColor;
    }

    public final C5148OooO0OO OooO0oo() {
        return this.shapeAppearanceModel;
    }

    public final ColorStateList OooOO0() {
        return this.strokeColor;
    }

    public final int OooOO0O() {
        return this.strokeWidth;
    }

    public final Rect OooOO0o() {
        return this.userContentPadding;
    }

    public final boolean OooOOO() {
        return this.isBackgroundOverwritten;
    }

    public final C5030Wja3o2vx62 OooOOO0(Drawable drawable) {
        int i;
        int i2;
        if (this.materialCardView.getUseCompatPadding()) {
            float f = 0.0f;
            int ceil = (int) Math.ceil((double) ((this.materialCardView.getMaxCardElevation() * CARD_VIEW_SHADOW_MULTIPLIER) + (Oooo0() ? Wja3o2vx62() : 0.0f)));
            float maxCardElevation = this.materialCardView.getMaxCardElevation();
            if (Oooo0()) {
                f = Wja3o2vx62();
            }
            i = ceil;
            i2 = (int) Math.ceil((double) (maxCardElevation + f));
        } else {
            i2 = 0;
            i = 0;
        }
        return new InsetDrawable(drawable, i2, i, i2, i);
    }

    public final boolean OooOOOO() {
        return this.checkable;
    }

    public final void OooOOOo(TypedArray typedArray) {
        ColorStateList HISPj7KHQ7 = C5137eyd3OXAZgV.HISPj7KHQ7(this.materialCardView.getContext(), typedArray, 11);
        this.strokeColor = HISPj7KHQ7;
        if (HISPj7KHQ7 == null) {
            this.strokeColor = ColorStateList.valueOf(-1);
        }
        this.strokeWidth = typedArray.getDimensionPixelSize(12, 0);
        boolean z = typedArray.getBoolean(0, false);
        this.checkable = z;
        this.materialCardView.setLongClickable(z);
        this.checkedIconTint = C5137eyd3OXAZgV.HISPj7KHQ7(this.materialCardView.getContext(), typedArray, 6);
        OooOo0o(C5137eyd3OXAZgV.DxDJysLV5r(this.materialCardView.getContext(), typedArray, 2));
        this.checkedIconSize = typedArray.getDimensionPixelSize(5, 0);
        this.checkedIconMargin = typedArray.getDimensionPixelSize(4, 0);
        this.checkedIconGravity = typedArray.getInteger(3, 8388661);
        ColorStateList HISPj7KHQ72 = C5137eyd3OXAZgV.HISPj7KHQ7(this.materialCardView.getContext(), typedArray, 7);
        this.rippleColor = HISPj7KHQ72;
        if (HISPj7KHQ72 == null) {
            this.rippleColor = ColorStateList.valueOf(C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorControlHighlight, this.materialCardView));
        }
        OooOo00(C5137eyd3OXAZgV.HISPj7KHQ7(this.materialCardView.getContext(), typedArray, 1));
        Drawable drawable = this.rippleDrawable;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.rippleColor);
        } else {
            C5165SJowARcXwM sJowARcXwM = this.compatRippleDrawable;
            if (sJowARcXwM != null) {
                sJowARcXwM.OooOo0(this.rippleColor);
            }
        }
        Oooo0o();
        C5165SJowARcXwM sJowARcXwM2 = this.foregroundContentDrawable;
        ColorStateList colorStateList = this.strokeColor;
        sJowARcXwM2.OooOoo0((float) this.strokeWidth);
        sJowARcXwM2.OooOoOO(colorStateList);
        this.materialCardView.setBackgroundInternal(OooOOO0(this.bgDrawable));
        Drawable OooO0Oo = Oooo0O0() ? OooO0Oo() : this.foregroundContentDrawable;
        this.fgDrawable = OooO0Oo;
        this.materialCardView.setForeground(OooOOO0(OooO0Oo));
    }

    public final void OooOOo() {
        this.isBackgroundOverwritten = true;
    }

    public final void OooOOo0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.clickableForegroundDrawable != null) {
            if (this.materialCardView.getUseCompatPadding()) {
                float f = 0.0f;
                i4 = (int) Math.ceil((double) (((this.materialCardView.getMaxCardElevation() * CARD_VIEW_SHADOW_MULTIPLIER) + (Oooo0() ? Wja3o2vx62() : 0.0f)) * 2.0f));
                float maxCardElevation = this.materialCardView.getMaxCardElevation();
                if (Oooo0()) {
                    f = Wja3o2vx62();
                }
                i3 = (int) Math.ceil((double) ((maxCardElevation + f) * 2.0f));
            } else {
                i4 = 0;
                i3 = 0;
            }
            int i7 = this.checkedIconGravity;
            int i8 = (i7 & 8388613) == 8388613 ? ((i - this.checkedIconMargin) - this.checkedIconSize) - i3 : this.checkedIconMargin;
            int i9 = (i7 & 80) == 80 ? this.checkedIconMargin : ((i2 - this.checkedIconMargin) - this.checkedIconSize) - i4;
            int i10 = (i7 & 8388613) == 8388613 ? this.checkedIconMargin : ((i - this.checkedIconMargin) - this.checkedIconSize) - i3;
            int i11 = (i7 & 80) == 80 ? ((i2 - this.checkedIconMargin) - this.checkedIconSize) - i4 : this.checkedIconMargin;
            MaterialCardView materialCardView2 = this.materialCardView;
            int i12 = C1550OoooOo0.HISPj7KHQ7;
            if (materialCardView2.getLayoutDirection() == 1) {
                i6 = i10;
                i5 = i8;
            } else {
                i5 = i10;
                i6 = i8;
            }
            this.clickableForegroundDrawable.setLayerInset(2, i6, i11, i5, i9);
        }
    }

    public final void OooOOoo(ColorStateList colorStateList) {
        this.bgDrawable.OooOo0(colorStateList);
    }

    public final void OooOo(int i) {
        this.checkedIconGravity = i;
        OooOOo0(this.materialCardView.getMeasuredWidth(), this.materialCardView.getMeasuredHeight());
    }

    public final void OooOo0(boolean z) {
        this.checkable = z;
    }

    public final void OooOo00(ColorStateList colorStateList) {
        C5165SJowARcXwM sJowARcXwM = this.foregroundContentDrawable;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        sJowARcXwM.OooOo0(colorStateList);
    }

    public final void OooOo0O(boolean z, boolean z2) {
        int i = 0;
        Drawable drawable = this.checkedIcon;
        if (drawable != null) {
            float f = 0.0f;
            if (z2) {
                if (z) {
                    f = 1.0f;
                }
                float f2 = z ? 1.0f - this.checkedAnimationProgress : this.checkedAnimationProgress;
                ValueAnimator valueAnimator = this.iconAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.iconAnimator = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.checkedAnimationProgress, f});
                this.iconAnimator = ofFloat;
                ofFloat.addUpdateListener(new C3185OooOO0(this, 2));
                this.iconAnimator.setInterpolator(this.iconFadeAnimInterpolator);
                this.iconAnimator.setDuration((long) (((float) (z ? this.iconFadeInAnimDuration : this.iconFadeOutAnimDuration)) * f2));
                this.iconAnimator.start();
                return;
            }
            if (z) {
                i = 255;
            }
            drawable.setAlpha(i);
            if (z) {
                f = 1.0f;
            }
            this.checkedAnimationProgress = f;
        }
    }

    public final void OooOo0o(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.checkedIcon = mutate;
            mutate.setTintList(this.checkedIconTint);
            OooOo0O(this.materialCardView.isChecked(), false);
        } else {
            this.checkedIcon = CHECKED_ICON_NONE;
        }
        LayerDrawable layerDrawable = this.clickableForegroundDrawable;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.checkedIcon);
        }
    }

    public final void OooOoO(int i) {
        this.checkedIconSize = i;
    }

    public final void OooOoO0(int i) {
        this.checkedIconMargin = i;
    }

    public final void OooOoOO(ColorStateList colorStateList) {
        this.checkedIconTint = colorStateList;
        Drawable drawable = this.checkedIcon;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    public final void OooOoo(float f) {
        this.bgDrawable.OooOo0O(f);
        C5165SJowARcXwM sJowARcXwM = this.foregroundContentDrawable;
        if (sJowARcXwM != null) {
            sJowARcXwM.OooOo0O(f);
        }
        C5165SJowARcXwM sJowARcXwM2 = this.foregroundShapeDrawable;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.OooOo0O(f);
        }
    }

    public final void OooOoo0(float f) {
        OooOooo(this.shapeAppearanceModel.BsUTWEAMAI(f));
        this.fgDrawable.invalidateSelf();
        if (Oooo0() || (this.materialCardView.getPreventCornerOverlap() && !this.bgDrawable.OooOOo0())) {
            Oooo0o0();
        }
        if (Oooo0()) {
            Oooo0oO();
        }
    }

    public final void OooOooO(ColorStateList colorStateList) {
        this.rippleColor = colorStateList;
        Drawable drawable = this.rippleDrawable;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(colorStateList);
            return;
        }
        C5165SJowARcXwM sJowARcXwM = this.compatRippleDrawable;
        if (sJowARcXwM != null) {
            sJowARcXwM.OooOo0(colorStateList);
        }
    }

    public final void OooOooo(C5148OooO0OO oooO0OO) {
        this.shapeAppearanceModel = oooO0OO;
        this.bgDrawable.setShapeAppearanceModel(oooO0OO);
        C5165SJowARcXwM sJowARcXwM = this.bgDrawable;
        sJowARcXwM.OooOoO0(!sJowARcXwM.OooOOo0());
        C5165SJowARcXwM sJowARcXwM2 = this.foregroundContentDrawable;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.setShapeAppearanceModel(oooO0OO);
        }
        C5165SJowARcXwM sJowARcXwM3 = this.foregroundShapeDrawable;
        if (sJowARcXwM3 != null) {
            sJowARcXwM3.setShapeAppearanceModel(oooO0OO);
        }
        C5165SJowARcXwM sJowARcXwM4 = this.compatRippleDrawable;
        if (sJowARcXwM4 != null) {
            sJowARcXwM4.setShapeAppearanceModel(oooO0OO);
        }
    }

    public final boolean Oooo0() {
        return this.materialCardView.getPreventCornerOverlap() && this.bgDrawable.OooOOo0() && this.materialCardView.getUseCompatPadding();
    }

    public final void Oooo000(ColorStateList colorStateList) {
        if (this.strokeColor != colorStateList) {
            this.strokeColor = colorStateList;
            C5165SJowARcXwM sJowARcXwM = this.foregroundContentDrawable;
            sJowARcXwM.OooOoo0((float) this.strokeWidth);
            sJowARcXwM.OooOoOO(colorStateList);
        }
    }

    public final void Oooo00O(int i) {
        if (i != this.strokeWidth) {
            this.strokeWidth = i;
            C5165SJowARcXwM sJowARcXwM = this.foregroundContentDrawable;
            ColorStateList colorStateList = this.strokeColor;
            sJowARcXwM.OooOoo0((float) i);
            sJowARcXwM.OooOoOO(colorStateList);
        }
    }

    public final void Oooo00o(int i, int i2, int i3, int i4) {
        this.userContentPadding.set(i, i2, i3, i4);
        Oooo0o0();
    }

    public final boolean Oooo0O0() {
        if (this.materialCardView.isClickable()) {
            return true;
        }
        View view = this.materialCardView;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void Oooo0OO() {
        Drawable drawable = this.fgDrawable;
        Drawable OooO0Oo = Oooo0O0() ? OooO0Oo() : this.foregroundContentDrawable;
        this.fgDrawable = OooO0Oo;
        if (drawable == OooO0Oo) {
            return;
        }
        if (this.materialCardView.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.materialCardView.getForeground()).setDrawable(OooO0Oo);
        } else {
            this.materialCardView.setForeground(OooOOO0(OooO0Oo));
        }
    }

    public final void Oooo0o() {
        this.bgDrawable.OooOo00(this.materialCardView.getCardElevation());
    }

    public final void Oooo0o0() {
        float f = 0.0f;
        float Wja3o2vx62 = ((this.materialCardView.getPreventCornerOverlap() && !this.bgDrawable.OooOOo0()) || Oooo0()) ? Wja3o2vx62() : 0.0f;
        if (this.materialCardView.getPreventCornerOverlap() && this.materialCardView.getUseCompatPadding()) {
            f = (float) ((1.0d - COS_45) * ((double) this.materialCardView.getCardViewRadius()));
        }
        int i = (int) (Wja3o2vx62 - f);
        MaterialCardView materialCardView2 = this.materialCardView;
        Rect rect = this.userContentPadding;
        materialCardView2.HISPj7KHQ7(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
    }

    public final void Oooo0oO() {
        if (!this.isBackgroundOverwritten) {
            this.materialCardView.setBackgroundInternal(OooOOO0(this.bgDrawable));
        }
        this.materialCardView.setForeground(OooOOO0(this.fgDrawable));
    }

    public final int OyIbF7L6XB() {
        return this.checkedIconGravity;
    }

    public final ColorStateList R7N8DF4OVS() {
        return this.bgDrawable.OooO();
    }

    public final Drawable SJowARcXwM() {
        return this.checkedIcon;
    }

    public final float Wja3o2vx62() {
        return Math.max(Math.max(eyd3OXAZgV(this.shapeAppearanceModel.HISPj7KHQ7, this.bgDrawable.OooOO0o()), eyd3OXAZgV(this.shapeAppearanceModel.Wja3o2vx62, this.bgDrawable.OooOOO0())), Math.max(eyd3OXAZgV(this.shapeAppearanceModel.eyd3OXAZgV, this.bgDrawable.OooO0o()), eyd3OXAZgV(this.shapeAppearanceModel.DxDJysLV5r, this.bgDrawable.OooO0o0())));
    }

    public final ColorStateList cWbN6pumKk() {
        return this.foregroundContentDrawable.OooO();
    }
}
