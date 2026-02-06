package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000o00O.OooO0OO;

/* renamed from: oOOO0O0O.OoooO0.OooOo  reason: case insensitive filesystem */
public class C0682OooOo extends RadioButton implements OooO0OO {
    private C0679OooOOo mAppCompatEmojiTextHelper;
    private final C0663OooO mBackgroundTintHelper;
    private final C0676OooOOO0 mCompoundButtonHelper;
    private final C0702Oooo0oo mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0682OooOo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        o00000OO.HISPj7KHQ7(context);
        o00000O.HISPj7KHQ7(this, getContext());
        C0676OooOOO0 oooOOO0 = new C0676OooOOO0(this);
        this.mCompoundButtonHelper = oooOOO0;
        oooOOO0.DxDJysLV5r(attributeSet, R.attr.radioButtonStyle);
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, R.attr.radioButtonStyle);
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().eyd3OXAZgV(attributeSet, R.attr.radioButtonStyle);
    }

    private C0679OooOOo getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C0679OooOOo(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.HISPj7KHQ7();
        }
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.eyd3OXAZgV();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C0676OooOOO0 oooOOO0 = this.mCompoundButtonHelper;
        if (oooOOO0 != null) {
            return oooOOO0.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0676OooOOO0 oooOOO0 = this.mCompoundButtonHelper;
        if (oooOOO0 != null) {
            return oooOOO0.eyd3OXAZgV();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.DxDJysLV5r();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.BsUTWEAMAI();
    }

    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().DxDJysLV5r(z);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.R7N8DF4OVS(i);
        }
    }

    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0676OooOOO0 oooOOO0 = this.mCompoundButtonHelper;
        if (oooOOO0 != null) {
            oooOOO0.BsUTWEAMAI();
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().BsUTWEAMAI(z);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().HISPj7KHQ7(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.OyIbF7L6XB(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0676OooOOO0 oooOOO0 = this.mCompoundButtonHelper;
        if (oooOOO0 != null) {
            oooOOO0.R7N8DF4OVS(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0676OooOOO0 oooOOO0 = this.mCompoundButtonHelper;
        if (oooOOO0 != null) {
            oooOOO0.cWbN6pumKk(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.OooO00o(colorStateList);
        this.mTextHelper.Wja3o2vx62();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.OooO0O0(mode);
        this.mTextHelper.Wja3o2vx62();
    }

    public void setButtonDrawable(int i) {
        setButtonDrawable(Wja3o2vx62.OooOoo0(getContext(), i));
    }
}
