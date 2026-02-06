package com.google.android.material.card;

import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0OoO0oo.C5029HISPj7KHQ7;
import oOOO0O0O.o0OoO0oo.C5031eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class MaterialCardView extends CardView implements Checkable, C5159OooOOOO {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.cardview.widget.CardView";
    private static final int[] CHECKABLE_STATE_SET = {16842911};
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int DEF_STYLE_RES = 2132018444;
    private static final int[] DRAGGED_STATE_SET = {R.attr.state_dragged};
    private static final String LOG_TAG = "MaterialCardView";
    @NonNull
    private final C5031eyd3OXAZgV cardViewHelper;
    private boolean checked = false;
    private boolean dragged = false;
    private boolean isParentCardViewDoneInitializing = true;
    private C5029HISPj7KHQ7 onCheckedChangeListener;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9) {
        /*
            r7 = this;
            int r6 = DEF_STYLE_RES
            r3 = 2130969507(0x7f0403a3, float:1.7547698E38)
            android.content.Context r8 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r8, r9, r3, r6)
            r7.<init>(r8, r9, r3)
            r8 = 0
            r7.checked = r8
            r7.dragged = r8
            r0 = 1
            r7.isParentCardViewDoneInitializing = r0
            android.content.Context r0 = r7.getContext()
            int[] r2 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOO0
            int[] r5 = new int[r8]
            r1 = r9
            r4 = r6
            android.content.res.TypedArray r8 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r0, r1, r2, r3, r4, r5)
            oOOO0O0O.o0OoO0oo.eyd3OXAZgV r0 = new oOOO0O0O.o0OoO0oo.eyd3OXAZgV
            r0.<init>(r7, r9, r6)
            r7.cardViewHelper = r0
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r0.OooOOoo(r9)
            int r9 = super.getContentPaddingLeft()
            int r1 = super.getContentPaddingTop()
            int r2 = super.getContentPaddingRight()
            int r3 = super.getContentPaddingBottom()
            r0.Oooo00o(r9, r1, r2, r3)
            r0.OooOOOo(r8)
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.cardViewHelper.BsUTWEAMAI().getBounds());
        return rectF;
    }

    public final void HISPj7KHQ7(int i, int i2, int i3, int i4) {
        super.setContentPadding(i, i2, i3, i4);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.cardViewHelper.R7N8DF4OVS();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.cardViewHelper.cWbN6pumKk();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.cardViewHelper.SJowARcXwM();
    }

    public int getCheckedIconGravity() {
        return this.cardViewHelper.OyIbF7L6XB();
    }

    public int getCheckedIconMargin() {
        return this.cardViewHelper.OooO00o();
    }

    public int getCheckedIconSize() {
        return this.cardViewHelper.OooO0O0();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.cardViewHelper.OooO0OO();
    }

    public int getContentPaddingBottom() {
        return this.cardViewHelper.OooOO0o().bottom;
    }

    public int getContentPaddingLeft() {
        return this.cardViewHelper.OooOO0o().left;
    }

    public int getContentPaddingRight() {
        return this.cardViewHelper.OooOO0o().right;
    }

    public int getContentPaddingTop() {
        return this.cardViewHelper.OooOO0o().top;
    }

    public float getProgress() {
        return this.cardViewHelper.OooO0o();
    }

    public float getRadius() {
        return this.cardViewHelper.OooO0o0();
    }

    public ColorStateList getRippleColor() {
        return this.cardViewHelper.OooO0oO();
    }

    @NonNull
    public C5148OooO0OO getShapeAppearanceModel() {
        return this.cardViewHelper.OooO0oo();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.cardViewHelper.OooO();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.cardViewHelper.OooOO0();
    }

    public int getStrokeWidth() {
        return this.cardViewHelper.OooOO0O();
    }

    public final boolean isChecked() {
        return this.checked;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.cardViewHelper.Oooo0OO();
        C8259OooOO0O.o00ooo(this, this.cardViewHelper.BsUTWEAMAI());
    }

    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        C5031eyd3OXAZgV eyd3oxazgv = this.cardViewHelper;
        if (eyd3oxazgv != null && eyd3oxazgv.OooOOOO()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (this.checked) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        if (this.dragged) {
            View.mergeDrawableStates(onCreateDrawableState, DRAGGED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityEvent.setChecked(this.checked);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
        C5031eyd3OXAZgV eyd3oxazgv = this.cardViewHelper;
        accessibilityNodeInfo.setCheckable(eyd3oxazgv != null && eyd3oxazgv.OooOOOO());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.checked);
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.cardViewHelper.OooOOo0(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (this.isParentCardViewDoneInitializing) {
            if (!this.cardViewHelper.OooOOO()) {
                Log.i(LOG_TAG, "Setting a custom background is not supported.");
                this.cardViewHelper.OooOOo();
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(int i) {
        this.cardViewHelper.OooOOoo(ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.cardViewHelper.Oooo0o();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.cardViewHelper.OooOo00(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.cardViewHelper.OooOo0(z);
    }

    public void setChecked(boolean z) {
        if (this.checked != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.cardViewHelper.OooOo0o(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.cardViewHelper.OyIbF7L6XB() != i) {
            this.cardViewHelper.OooOo(i);
        }
    }

    public void setCheckedIconMargin(int i) {
        this.cardViewHelper.OooOoO0(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.cardViewHelper.OooOoO0(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.cardViewHelper.OooOo0o(Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.cardViewHelper.OooOoO(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.cardViewHelper.OooOoO(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.cardViewHelper.OooOoOO(colorStateList);
    }

    public void setClickable(boolean z) {
        super.setClickable(z);
        C5031eyd3OXAZgV eyd3oxazgv = this.cardViewHelper;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.Oooo0OO();
        }
    }

    public final void setContentPadding(int i, int i2, int i3, int i4) {
        this.cardViewHelper.Oooo00o(i, i2, i3, i4);
    }

    public void setDragged(boolean z) {
        if (this.dragged != z) {
            this.dragged = z;
            refreshDrawableState();
            this.cardViewHelper.DxDJysLV5r();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.cardViewHelper.Oooo0oO();
    }

    public void setOnCheckedChangeListener(@Nullable C5029HISPj7KHQ7 hISPj7KHQ7) {
    }

    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.cardViewHelper.Oooo0oO();
        this.cardViewHelper.Oooo0o0();
    }

    public void setProgress(float f) {
        this.cardViewHelper.OooOoo(f);
    }

    public void setRadius(float f) {
        super.setRadius(f);
        this.cardViewHelper.OooOoo0(f);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.cardViewHelper.OooOooO(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.cardViewHelper.OooOooO(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), i));
    }

    public void setShapeAppearanceModel(@NonNull C5148OooO0OO oooO0OO) {
        setClipToOutline(oooO0OO.DxDJysLV5r(getBoundsAsRectF()));
        this.cardViewHelper.OooOooo(oooO0OO);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(int i) {
        this.cardViewHelper.Oooo00O(i);
        invalidate();
    }

    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.cardViewHelper.Oooo0oO();
        this.cardViewHelper.Oooo0o0();
    }

    public final void toggle() {
        C5031eyd3OXAZgV eyd3oxazgv = this.cardViewHelper;
        if (eyd3oxazgv != null && eyd3oxazgv.OooOOOO() && isEnabled()) {
            this.checked = !this.checked;
            refreshDrawableState();
            this.cardViewHelper.DxDJysLV5r();
            this.cardViewHelper.OooOo0O(this.checked, true);
        }
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.cardViewHelper.OooOOoo(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.cardViewHelper.Oooo000(colorStateList);
        invalidate();
    }
}
