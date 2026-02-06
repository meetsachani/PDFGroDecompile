package com.google.android.material.checkbox;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o000.C2662cWbN6pumKk;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public final class Wja3o2vx62 extends AppCompatCheckBox {
    private static final int[][] CHECKBOX_STATES = {new int[]{16842910, R.attr.state_error}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    private static final int DEF_STYLE_RES = 2132018456;
    private static final int[] ERROR_STATE_SET = {R.attr.state_error};
    private static final int FRAMEWORK_BUTTON_DRAWABLE_RES_ID = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    private static final int[] INDETERMINATE_STATE_SET = {R.attr.state_indeterminate};
    private boolean broadcasting;
    @Nullable
    private Drawable buttonDrawable;
    @Nullable
    private Drawable buttonIconDrawable;
    @NonNull
    private PorterDuff.Mode buttonIconTintMode;
    private boolean centerIfNoTextEnabled;
    private int checkedState;
    /* access modifiers changed from: private */
    public int[] currentStateChecked;
    @Nullable
    private CharSequence customStateDescription;
    @Nullable
    private CharSequence errorAccessibilityLabel;
    private boolean errorShown;
    @Nullable
    private ColorStateList materialThemeColorsTintList;
    public ColorStateList o0000OO;
    public ColorStateList o0000OO0;
    @Nullable
    private CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
    @NonNull
    private final LinkedHashSet<Object> onCheckedStateChangedListeners = new LinkedHashSet<>();
    @NonNull
    private final LinkedHashSet<Object> onErrorChangedListeners = new LinkedHashSet<>();
    @Nullable
    private final C2662cWbN6pumKk transitionToUnchecked;
    private final C2663eyd3OXAZgV transitionToUncheckedCallback;
    private boolean useMaterialThemeColors;
    private boolean usingMaterialButtonDrawable;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r12 = this;
            r0 = 2
            int r7 = DEF_STYLE_RES
            r8 = 2130968813(0x7f0400ed, float:1.754629E38)
            android.content.Context r13 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r13, r14, r8, r7)
            r12.<init>(r13, r14, r8)
            java.util.LinkedHashSet r13 = new java.util.LinkedHashSet
            r13.<init>()
            r12.onErrorChangedListeners = r13
            java.util.LinkedHashSet r13 = new java.util.LinkedHashSet
            r13.<init>()
            r12.onCheckedStateChangedListeners = r13
            android.content.Context r13 = r12.getContext()
            oOOO0O0O.o00o000.cWbN6pumKk r1 = new oOOO0O0O.o00o000.cWbN6pumKk
            r1.<init>(r13)
            android.content.res.Resources r2 = r13.getResources()
            android.content.res.Resources$Theme r13 = r13.getTheme()
            int r3 = oOOO0O0O.o000OOoO.C1447OooO0oO.HISPj7KHQ7
            r3 = 2131231951(0x7f0804cf, float:1.8079998E38)
            android.graphics.drawable.Drawable r13 = r2.getDrawable(r3, r13)
            r1.o0000OO = r13
            oOOO0O0O.o00o000.DxDJysLV5r r2 = r1.o0000OOo
            r13.setCallback(r2)
            oOOO0O0O.o00o000.R7N8DF4OVS r13 = new oOOO0O0O.o00o000.R7N8DF4OVS
            java.lang.Object r2 = r1.o0000OO
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            android.graphics.drawable.Drawable$ConstantState r2 = r2.getConstantState()
            r13.<init>(r2)
            r12.transitionToUnchecked = r1
            oOOO0O0O.o0OoOo.eyd3OXAZgV r13 = new oOOO0O0O.o0OoOo.eyd3OXAZgV
            r13.<init>(r0, r12)
            r12.transitionToUncheckedCallback = r13
            android.content.Context r13 = r12.getContext()
            android.graphics.drawable.Drawable r1 = r12.getButtonDrawable()
            r12.buttonDrawable = r1
            android.content.res.ColorStateList r1 = r12.getSuperButtonTintList()
            r12.o0000OO0 = r1
            r9 = 0
            r12.setSupportButtonTintList(r9)
            int[] r10 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOO0O
            r11 = 0
            int[] r6 = new int[r11]
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r13, r14, r8, r7)
            r1 = r13
            r2 = r14
            r3 = r10
            r4 = r8
            r5 = r7
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r1, r2, r3, r4, r5, r6)
            oOOO0O0O.OoooO0.o0000Ooo r1 = new oOOO0O0O.OoooO0.o0000Ooo
            android.content.res.TypedArray r14 = r13.obtainStyledAttributes(r14, r10, r8, r7)
            r1.<init>(r13, r14)
            android.graphics.drawable.Drawable r14 = r1.cWbN6pumKk(r0)
            r12.buttonIconDrawable = r14
            android.graphics.drawable.Drawable r14 = r12.buttonDrawable
            r0 = 1
            if (r14 == 0) goto L_0x00bc
            r14 = 2130969302(0x7f0402d6, float:1.7547282E38)
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooO(r13, r14, r11)
            if (r14 == 0) goto L_0x00bc
            int r14 = r1.OooO0o0(r11, r11)
            int r2 = r1.OooO0o0(r0, r11)
            int r3 = FRAMEWORK_BUTTON_DRAWABLE_RES_ID
            if (r14 != r3) goto L_0x00bc
            if (r2 != 0) goto L_0x00bc
            super.setButtonDrawable((android.graphics.drawable.Drawable) r9)
            r14 = 2131231950(0x7f0804ce, float:1.8079995E38)
            android.graphics.drawable.Drawable r14 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r13, r14)
            r12.buttonDrawable = r14
            r12.usingMaterialButtonDrawable = r0
            android.graphics.drawable.Drawable r14 = r12.buttonIconDrawable
            if (r14 != 0) goto L_0x00bc
            r14 = 2131231952(0x7f0804d0, float:1.808E38)
            android.graphics.drawable.Drawable r14 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r13, r14)
            r12.buttonIconDrawable = r14
        L_0x00bc:
            r14 = 3
            android.content.res.ColorStateList r13 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(r13, r1, r14)
            r12.o0000OO = r13
            r13 = 4
            r14 = -1
            int r13 = r1.OooO0O0(r13, r14)
            android.graphics.PorterDuff$Mode r14 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r13 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0O(r13, r14)
            r12.buttonIconTintMode = r13
            r13 = 10
            boolean r13 = r1.HISPj7KHQ7(r13, r11)
            r12.useMaterialThemeColors = r13
            r13 = 6
            boolean r13 = r1.HISPj7KHQ7(r13, r0)
            r12.centerIfNoTextEnabled = r13
            r13 = 9
            boolean r13 = r1.HISPj7KHQ7(r13, r11)
            r12.errorShown = r13
            r13 = 8
            java.lang.CharSequence r13 = r1.OooO0oO(r13)
            r12.errorAccessibilityLabel = r13
            r13 = 7
            boolean r14 = r1.OooOO0(r13)
            if (r14 == 0) goto L_0x00fe
            int r13 = r1.OooO0O0(r13, r11)
            r12.setCheckedState(r13)
        L_0x00fe:
            r1.OooOOO0()
            r12.Wja3o2vx62()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.Wja3o2vx62.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @NonNull
    private String getButtonStateDescription() {
        int i = this.checkedState;
        return i == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.materialThemeColorsTintList == null) {
            int[][] iArr = CHECKBOX_STATES;
            int[] iArr2 = new int[iArr.length];
            int Wja3o2vx62 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorControlActivated, this);
            int Wja3o2vx622 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorError, this);
            int Wja3o2vx623 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorSurface, this);
            int Wja3o2vx624 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorOnSurface, this);
            iArr2[0] = C5032HISPj7KHQ7.BsUTWEAMAI(1.0f, Wja3o2vx623, Wja3o2vx622);
            iArr2[1] = C5032HISPj7KHQ7.BsUTWEAMAI(1.0f, Wja3o2vx623, Wja3o2vx62);
            iArr2[2] = C5032HISPj7KHQ7.BsUTWEAMAI(0.54f, Wja3o2vx623, Wja3o2vx624);
            iArr2[3] = C5032HISPj7KHQ7.BsUTWEAMAI(0.38f, Wja3o2vx623, Wja3o2vx624);
            iArr2[4] = C5032HISPj7KHQ7.BsUTWEAMAI(0.38f, Wja3o2vx623, Wja3o2vx624);
            this.materialThemeColorsTintList = new ColorStateList(iArr, iArr2);
        }
        return this.materialThemeColorsTintList;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.o0000OO0;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void Wja3o2vx62() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C2662cWbN6pumKk cwbn6pumkk;
        Drawable drawable = this.buttonDrawable;
        ColorStateList colorStateList3 = this.o0000OO0;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        Drawable drawable2 = null;
        if (drawable == null) {
            drawable = null;
        } else if (colorStateList3 != null) {
            drawable = drawable.mutate();
            if (buttonTintMode != null) {
                drawable.setTintMode(buttonTintMode);
            }
        }
        this.buttonDrawable = drawable;
        Drawable drawable3 = this.buttonIconDrawable;
        ColorStateList colorStateList4 = this.o0000OO;
        PorterDuff.Mode mode = this.buttonIconTintMode;
        if (drawable3 != null) {
            if (colorStateList4 != null) {
                drawable3 = drawable3.mutate();
                if (mode != null) {
                    drawable3.setTintMode(mode);
                }
            }
            drawable2 = drawable3;
        }
        this.buttonIconDrawable = drawable2;
        if (this.usingMaterialButtonDrawable) {
            C2662cWbN6pumKk cwbn6pumkk2 = this.transitionToUnchecked;
            if (cwbn6pumkk2 != null) {
                cwbn6pumkk2.Wja3o2vx62(this.transitionToUncheckedCallback);
                this.transitionToUnchecked.HISPj7KHQ7(this.transitionToUncheckedCallback);
            }
            Drawable drawable4 = this.buttonDrawable;
            if ((drawable4 instanceof AnimatedStateListDrawable) && (cwbn6pumkk = this.transitionToUnchecked) != null) {
                ((AnimatedStateListDrawable) drawable4).addTransition(R.id.checked, R.id.unchecked, cwbn6pumkk, false);
                ((AnimatedStateListDrawable) this.buttonDrawable).addTransition(R.id.indeterminate, R.id.unchecked, this.transitionToUnchecked, false);
            }
        }
        Drawable drawable5 = this.buttonDrawable;
        if (!(drawable5 == null || (colorStateList2 = this.o0000OO0) == null)) {
            drawable5.setTintList(colorStateList2);
        }
        Drawable drawable6 = this.buttonIconDrawable;
        if (!(drawable6 == null || (colorStateList = this.o0000OO) == null)) {
            drawable6.setTintList(colorStateList);
        }
        Drawable drawable7 = this.buttonDrawable;
        Drawable drawable8 = this.buttonIconDrawable;
        if (drawable7 == null) {
            drawable7 = drawable8;
        } else if (drawable8 != null) {
            int intrinsicWidth = drawable8.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable7.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable8.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable7.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable7.getIntrinsicWidth() || intrinsicHeight > drawable7.getIntrinsicHeight()) {
                float f = ((float) intrinsicWidth) / ((float) intrinsicHeight);
                if (f >= ((float) drawable7.getIntrinsicWidth()) / ((float) drawable7.getIntrinsicHeight())) {
                    int intrinsicWidth2 = drawable7.getIntrinsicWidth();
                    intrinsicHeight = (int) (((float) intrinsicWidth2) / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable7.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * ((float) intrinsicHeight));
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable7, drawable8});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable7 = layerDrawable;
        }
        super.setButtonDrawable(drawable7);
        refreshDrawableState();
    }

    @Nullable
    public Drawable getButtonDrawable() {
        return this.buttonDrawable;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.buttonIconDrawable;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.o0000OO;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.buttonIconTintMode;
    }

    @Nullable
    public ColorStateList getButtonTintList() {
        return this.o0000OO0;
    }

    public int getCheckedState() {
        return this.checkedState;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.errorAccessibilityLabel;
    }

    public final boolean isChecked() {
        return this.checkedState == 1;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && this.o0000OO0 == null && this.o0000OO == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public final int[] onCreateDrawableState(int i) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, INDETERMINATE_STATE_SET);
        }
        if (this.errorShown) {
            View.mergeDrawableStates(onCreateDrawableState, ERROR_STATE_SET);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = onCreateDrawableState[i2];
            if (i3 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            } else if (i3 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i2] = 16842912;
                break;
            } else {
                i2++;
            }
        }
        this.currentStateChecked = copyOf;
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable2;
        if (!this.centerIfNoTextEnabled || !TextUtils.isEmpty(getText()) || (buttonDrawable2 = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable2.getIntrinsicWidth()) / 2) * (C8252OooO0OO.OooOOo(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate((float) width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable2.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.errorShown) {
            accessibilityNodeInfo.setText(accessibilityNodeInfo.getText() + ", " + this.errorAccessibilityLabel);
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof MaterialCheckBox$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        MaterialCheckBox$SavedState materialCheckBox$SavedState = (MaterialCheckBox$SavedState) parcelable;
        super.onRestoreInstanceState(materialCheckBox$SavedState.getSuperState());
        setCheckedState(materialCheckBox$SavedState.o0000OO0);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, com.google.android.material.checkbox.MaterialCheckBox$SavedState, android.os.Parcelable] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.o0000OO0 = getCheckedState();
        return baseSavedState;
    }

    public void setButtonDrawable(int i) {
        setButtonDrawable(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.buttonIconDrawable = drawable;
        Wja3o2vx62();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.o0000OO != colorStateList) {
            this.o0000OO = colorStateList;
            Wja3o2vx62();
        }
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.buttonIconTintMode != mode) {
            this.buttonIconTintMode = mode;
            Wja3o2vx62();
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.o0000OO0 != colorStateList) {
            this.o0000OO0 = colorStateList;
            Wja3o2vx62();
        }
    }

    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        Wja3o2vx62();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.centerIfNoTextEnabled = z;
    }

    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2;
        if (this.checkedState != i) {
            this.checkedState = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.customStateDescription == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (!this.broadcasting) {
                this.broadcasting = true;
                LinkedHashSet<Object> linkedHashSet = this.onCheckedStateChangedListeners;
                if (linkedHashSet != null) {
                    Iterator<Object> it2 = linkedHashSet.iterator();
                    if (it2.hasNext()) {
                        C2371HISPj7KHQ7.OooOo00(it2.next());
                        throw null;
                    }
                }
                if (!(this.checkedState == 2 || (onCheckedChangeListener2 = this.onCheckedChangeListener) == null)) {
                    onCheckedChangeListener2.onCheckedChanged(this, isChecked());
                }
                AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
                if (autofillManager != null) {
                    autofillManager.notifyValueChanged(this);
                }
                this.broadcasting = false;
            }
        }
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.errorAccessibilityLabel = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.errorShown != z) {
            this.errorShown = z;
            refreshDrawableState();
            Iterator<Object> it2 = this.onErrorChangedListeners.iterator();
            if (it2.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
    }

    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener2) {
        this.onCheckedChangeListener = onCheckedChangeListener2;
    }

    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.customStateDescription = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 30 && charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.useMaterialThemeColors = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList((ColorStateList) null);
        }
    }

    public final void toggle() {
        setChecked(!isChecked());
    }

    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.buttonDrawable = drawable;
        this.usingMaterialButtonDrawable = false;
        Wja3o2vx62();
    }
}
