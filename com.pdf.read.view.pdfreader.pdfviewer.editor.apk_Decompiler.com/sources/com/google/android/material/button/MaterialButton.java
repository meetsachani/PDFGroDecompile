package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.customview.view.AbsSavedState;
import java.util.Iterator;
import java.util.LinkedHashSet;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooO0.C0672OooOO0;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoO0oO.C5024BsUTWEAMAI;
import oOOO0O0O.o0OoO0oO.C5026HISPj7KHQ7;
import oOOO0O0O.o0OoO0oO.C5027Wja3o2vx62;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class MaterialButton extends C0672OooOO0 implements Checkable, C5159OooOOOO {
    private static final int[] CHECKABLE_STATE_SET = {16842911};
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int DEF_STYLE_RES = 2132018432;
    private static final String LOG_TAG = "MaterialButton";
    @Nullable
    private String accessibilityClassName;
    private boolean broadcasting;
    private boolean checked;
    @Nullable
    private Drawable icon;
    private int iconGravity;
    private int iconLeft;
    private int iconPadding;
    private int iconSize;
    @Nullable
    private ColorStateList iconTint;
    @Nullable
    private PorterDuff.Mode iconTintMode;
    private int iconTop;
    @NonNull
    private final C5027Wja3o2vx62 materialButtonHelper;
    @NonNull
    private final LinkedHashSet<Object> onCheckedChangeListeners = new LinkedHashSet<>();
    @Nullable
    private C5026HISPj7KHQ7 onPressedChangeListenerInternal;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public boolean o0000OO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.o0000OO = parcel.readInt() != 1 ? false : true;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO ? 1 : 0);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialButton(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.Nullable android.util.AttributeSet r11) {
        /*
            r9 = this;
            int r6 = DEF_STYLE_RES
            r7 = 2130969487(0x7f04038f, float:1.7547657E38)
            android.content.Context r10 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r10, r11, r7, r6)
            r9.<init>(r10, r11, r7)
            java.util.LinkedHashSet r10 = new java.util.LinkedHashSet
            r10.<init>()
            r9.onCheckedChangeListeners = r10
            r10 = 0
            r9.checked = r10
            r9.broadcasting = r10
            android.content.Context r8 = r9.getContext()
            int[] r2 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooO0o
            int[] r5 = new int[r10]
            r0 = r8
            r1 = r11
            r3 = r7
            r4 = r6
            android.content.res.TypedArray r0 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r0, r1, r2, r3, r4, r5)
            r1 = 12
            int r1 = r0.getDimensionPixelSize(r1, r10)
            r9.iconPadding = r1
            r1 = 15
            r2 = -1
            int r1 = r0.getInt(r1, r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r1 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0O(r1, r2)
            r9.iconTintMode = r1
            android.content.Context r1 = r9.getContext()
            r2 = 14
            android.content.res.ColorStateList r1 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r1, r0, r2)
            r9.iconTint = r1
            android.content.Context r1 = r9.getContext()
            r2 = 10
            android.graphics.drawable.Drawable r1 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.DxDJysLV5r(r1, r0, r2)
            r9.icon = r1
            r1 = 11
            r2 = 1
            int r1 = r0.getInteger(r1, r2)
            r9.iconGravity = r1
            r1 = 13
            int r1 = r0.getDimensionPixelSize(r1, r10)
            r9.iconSize = r1
            oOOO0O0O.o0OoOooO.OooO0O0 r11 = oOOO0O0O.o0OoOooO.C5148OooO0OO.Wja3o2vx62(r8, r11, r7, r6)
            oOOO0O0O.o0OoOooO.OooO0OO r11 = r11.HISPj7KHQ7()
            oOOO0O0O.o0OoO0oO.Wja3o2vx62 r1 = new oOOO0O0O.o0OoO0oO.Wja3o2vx62
            r1.<init>(r9, r11)
            r9.materialButtonHelper = r1
            r1.OooO0o(r0)
            r0.recycle()
            int r11 = r9.iconPadding
            r9.setCompoundDrawablePadding(r11)
            android.graphics.drawable.Drawable r11 = r9.icon
            if (r11 == 0) goto L_0x0087
            r10 = r2
        L_0x0087:
            r9.DxDJysLV5r(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f = Math.max(f, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil((double) f);
    }

    public final void BsUTWEAMAI(int i, int i2) {
        if (this.icon != null && getLayout() != null) {
            int i3 = this.iconGravity;
            boolean z = true;
            if ((i3 == 1 || i3 == 2) || i3 == 3 || i3 == 4) {
                this.iconTop = 0;
                Layout.Alignment actualTextAlignment = getActualTextAlignment();
                int i4 = this.iconGravity;
                if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
                    this.iconLeft = 0;
                    DxDJysLV5r(false);
                    return;
                }
                int i5 = this.iconSize;
                if (i5 == 0) {
                    i5 = this.icon.getIntrinsicWidth();
                }
                int textLayoutWidth = i - getTextLayoutWidth();
                int i6 = C1550OoooOo0.HISPj7KHQ7;
                int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - i5) - this.iconPadding) - getPaddingStart();
                if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                    paddingEnd /= 2;
                }
                boolean z2 = getLayoutDirection() == 1;
                if (this.iconGravity != 4) {
                    z = false;
                }
                if (z2 != z) {
                    paddingEnd = -paddingEnd;
                }
                if (this.iconLeft != paddingEnd) {
                    this.iconLeft = paddingEnd;
                    DxDJysLV5r(false);
                }
            } else if (i3 == 16 || i3 == 32) {
                this.iconLeft = 0;
                if (i3 == 16) {
                    this.iconTop = 0;
                    DxDJysLV5r(false);
                    return;
                }
                int i7 = this.iconSize;
                if (i7 == 0) {
                    i7 = this.icon.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - i7) - this.iconPadding) - getPaddingBottom()) / 2);
                if (this.iconTop != max) {
                    this.iconTop = max;
                    DxDJysLV5r(false);
                }
            }
        }
    }

    public final void DxDJysLV5r(boolean z) {
        Drawable drawable = this.icon;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.icon = mutate;
            mutate.setTintList(this.iconTint);
            PorterDuff.Mode mode = this.iconTintMode;
            if (mode != null) {
                this.icon.setTintMode(mode);
            }
            int i = this.iconSize;
            if (i == 0) {
                i = this.icon.getIntrinsicWidth();
            }
            int i2 = this.iconSize;
            if (i2 == 0) {
                i2 = this.icon.getIntrinsicHeight();
            }
            Drawable drawable2 = this.icon;
            int i3 = this.iconLeft;
            int i4 = this.iconTop;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.icon.setVisible(true, z);
        }
        if (z) {
            eyd3OXAZgV();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i5 = this.iconGravity;
        if (((i5 == 1 || i5 == 2) && drawable3 != this.icon) || (((i5 == 3 || i5 == 4) && drawable5 != this.icon) || ((i5 == 16 || i5 == 32) && drawable4 != this.icon))) {
            eyd3OXAZgV();
        }
    }

    public final boolean HISPj7KHQ7() {
        C5027Wja3o2vx62 wja3o2vx62 = this.materialButtonHelper;
        return wja3o2vx62 != null && wja3o2vx62.OooO0Oo();
    }

    public final boolean Wja3o2vx62() {
        C5027Wja3o2vx62 wja3o2vx62 = this.materialButtonHelper;
        return wja3o2vx62 != null && !wja3o2vx62.OooO0OO();
    }

    public final void eyd3OXAZgV() {
        int i = this.iconGravity;
        boolean z = true;
        if (!(i == 1 || i == 2)) {
            z = false;
        }
        if (z) {
            setCompoundDrawablesRelative(this.icon, (Drawable) null, (Drawable) null, (Drawable) null);
        } else if (i == 3 || i == 4) {
            setCompoundDrawablesRelative((Drawable) null, (Drawable) null, this.icon, (Drawable) null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative((Drawable) null, this.icon, (Drawable) null, (Drawable) null);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.accessibilityClassName)) {
            return this.accessibilityClassName;
        }
        return (HISPj7KHQ7() ? CompoundButton.class : Button.class).getName();
    }

    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (Wja3o2vx62()) {
            return this.materialButtonHelper.HISPj7KHQ7();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.icon;
    }

    public int getIconGravity() {
        return this.iconGravity;
    }

    public int getIconPadding() {
        return this.iconPadding;
    }

    public int getIconSize() {
        return this.iconSize;
    }

    public ColorStateList getIconTint() {
        return this.iconTint;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.iconTintMode;
    }

    public int getInsetBottom() {
        return this.materialButtonHelper.Wja3o2vx62();
    }

    public int getInsetTop() {
        return this.materialButtonHelper.eyd3OXAZgV();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (Wja3o2vx62()) {
            return this.materialButtonHelper.R7N8DF4OVS();
        }
        return null;
    }

    @NonNull
    public C5148OooO0OO getShapeAppearanceModel() {
        if (Wja3o2vx62()) {
            return this.materialButtonHelper.cWbN6pumKk();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (Wja3o2vx62()) {
            return this.materialButtonHelper.SJowARcXwM();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (Wja3o2vx62()) {
            return this.materialButtonHelper.OyIbF7L6XB();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return Wja3o2vx62() ? this.materialButtonHelper.OooO00o() : super.getSupportBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return Wja3o2vx62() ? this.materialButtonHelper.OooO0O0() : super.getSupportBackgroundTintMode();
    }

    public final boolean isChecked() {
        return this.checked;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Wja3o2vx62()) {
            C8259OooOO0O.o00ooo(this, this.materialButtonHelper.BsUTWEAMAI(false));
        }
    }

    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (HISPj7KHQ7()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (this.checked) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.checked);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(HISPj7KHQ7());
        accessibilityNodeInfo.setChecked(this.checked);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        BsUTWEAMAI(getMeasuredWidth(), getMeasuredHeight());
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        setChecked(savedState.o0000OO);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, com.google.android.material.button.MaterialButton$SavedState] */
    public final Parcelable onSaveInstanceState() {
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        absSavedState.o0000OO = this.checked;
        return absSavedState;
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        BsUTWEAMAI(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean performClick() {
        if (this.materialButtonHelper.OooO0o0()) {
            toggle();
        }
        return super.performClick();
    }

    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.icon != null) {
            if (this.icon.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(@Nullable String str) {
        this.accessibilityClassName = str;
    }

    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(int i) {
        if (Wja3o2vx62()) {
            C5027Wja3o2vx62 wja3o2vx62 = this.materialButtonHelper;
            if (wja3o2vx62.BsUTWEAMAI(false) != null) {
                wja3o2vx62.BsUTWEAMAI(false).setTint(i);
                return;
            }
            return;
        }
        super.setBackgroundColor(i);
    }

    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!Wja3o2vx62()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.w(LOG_TAG, "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.materialButtonHelper.OooO0oO();
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? Wja3o2vx62.OooOoo0(getContext(), i) : null);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooO0oo(z);
        }
    }

    public void setChecked(boolean z) {
        if (HISPj7KHQ7() && isEnabled() && this.checked != z) {
            this.checked = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).BsUTWEAMAI(this, this.checked);
            }
            if (!this.broadcasting) {
                this.broadcasting = true;
                Iterator<Object> it2 = this.onCheckedChangeListeners.iterator();
                if (!it2.hasNext()) {
                    this.broadcasting = false;
                } else {
                    C2371HISPj7KHQ7.OooOo00(it2.next());
                    throw null;
                }
            }
        }
    }

    public void setCornerRadius(int i) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooO(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (Wja3o2vx62()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        if (Wja3o2vx62()) {
            this.materialButtonHelper.BsUTWEAMAI(false).OooOo00(f);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.icon != drawable) {
            this.icon = drawable;
            DxDJysLV5r(true);
            BsUTWEAMAI(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.iconGravity != i) {
            this.iconGravity = i;
            BsUTWEAMAI(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.iconPadding != i) {
            this.iconPadding = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? Wja3o2vx62.OooOoo0(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.iconSize != i) {
            this.iconSize = i;
            DxDJysLV5r(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.iconTint != colorStateList) {
            this.iconTint = colorStateList;
            DxDJysLV5r(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.iconTintMode != mode) {
            this.iconTintMode = mode;
            DxDJysLV5r(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.materialButtonHelper.OooOO0(i);
    }

    public void setInsetTop(int i) {
        this.materialButtonHelper.OooOO0O(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@Nullable C5026HISPj7KHQ7 hISPj7KHQ7) {
        this.onPressedChangeListenerInternal = hISPj7KHQ7;
    }

    public void setPressed(boolean z) {
        C5026HISPj7KHQ7 hISPj7KHQ7 = this.onPressedChangeListenerInternal;
        if (hISPj7KHQ7 != null) {
            ((C5024BsUTWEAMAI) hISPj7KHQ7).HISPj7KHQ7.invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOO0o(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (Wja3o2vx62()) {
            setRippleColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), i));
        }
    }

    public void setShapeAppearanceModel(@NonNull C5148OooO0OO oooO0OO) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOOO0(oooO0OO);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOOO(z);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOOOO(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (Wja3o2vx62()) {
            setStrokeColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOOOo(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (Wja3o2vx62()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOOo0(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (Wja3o2vx62()) {
            this.materialButtonHelper.OooOOo(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        BsUTWEAMAI(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.materialButtonHelper.OooOOoo(z);
    }

    public final void toggle() {
        setChecked(!this.checked);
    }
}
