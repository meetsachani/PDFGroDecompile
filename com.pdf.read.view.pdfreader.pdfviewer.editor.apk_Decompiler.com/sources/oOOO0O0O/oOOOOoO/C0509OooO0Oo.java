package oOOO0O0O.OooOooo;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import oOOO0O0O.OooOo.eyd3OXAZgV;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.OooO0Oo  reason: case insensitive filesystem */
public final class C0509OooO0Oo {
    private ColorStateList mButtonTintList = null;
    private PorterDuff.Mode mButtonTintMode = null;
    private boolean mHasButtonTint = false;
    private boolean mHasButtonTintMode = false;
    private boolean mSkipNextApply;
    private final CompoundButton mView;

    public C0509OooO0Oo(CompoundButton compoundButton) {
        this.mView = compoundButton;
    }

    public final void BsUTWEAMAI() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return;
        }
        this.mSkipNextApply = true;
        HISPj7KHQ7();
    }

    public final void DxDJysLV5r(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, R.styleable.CompoundButton, i, 0);
        try {
            if (obtainStyledAttributes.hasValue(R.styleable.CompoundButton_android_button) && (resourceId = obtainStyledAttributes.getResourceId(R.styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton = this.mView;
                compoundButton.setButtonDrawable(C0460HISPj7KHQ7.Wja3o2vx62(compoundButton.getContext(), resourceId));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.CompoundButton_buttonTint)) {
                eyd3OXAZgV.HISPj7KHQ7(this.mView, obtainStyledAttributes.getColorStateList(R.styleable.CompoundButton_buttonTint));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.CompoundButton_buttonTintMode)) {
                eyd3OXAZgV.Wja3o2vx62(this.mView, C0533Oooo00o.Wja3o2vx62(obtainStyledAttributes.getInt(R.styleable.CompoundButton_buttonTintMode, -1), (PorterDuff.Mode) null));
            }
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void HISPj7KHQ7() {
        Drawable buttonDrawable = this.mView.getButtonDrawable();
        if (buttonDrawable == null) {
            return;
        }
        if (this.mHasButtonTint || this.mHasButtonTintMode) {
            Drawable mutate = buttonDrawable.mutate();
            if (this.mHasButtonTint) {
                mutate.setTintList(this.mButtonTintList);
            }
            if (this.mHasButtonTintMode) {
                mutate.setTintMode(this.mButtonTintMode);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.mView.getDrawableState());
            }
            this.mView.setButtonDrawable(mutate);
        }
    }

    public final void R7N8DF4OVS(ColorStateList colorStateList) {
        this.mButtonTintList = colorStateList;
        this.mHasButtonTint = true;
        HISPj7KHQ7();
    }

    public final ColorStateList Wja3o2vx62() {
        return this.mButtonTintList;
    }

    public final void cWbN6pumKk(PorterDuff.Mode mode) {
        this.mButtonTintMode = mode;
        this.mHasButtonTintMode = true;
        HISPj7KHQ7();
    }

    public final PorterDuff.Mode eyd3OXAZgV() {
        return this.mButtonTintMode;
    }
}
