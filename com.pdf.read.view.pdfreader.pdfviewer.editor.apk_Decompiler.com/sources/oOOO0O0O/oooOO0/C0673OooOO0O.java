package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.OoooO0.OooOO0O  reason: case insensitive filesystem */
public final class C0673OooOO0O extends CheckedTextView {
    private C0679OooOOo mAppCompatEmojiTextHelper;
    private final C0663OooO mBackgroundTintHelper;
    private final C0674OooOO0o mCheckedHelper;
    private final C0702Oooo0oo mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0673OooOO0O(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        o00000OO.HISPj7KHQ7(context);
        o00000O.HISPj7KHQ7(this, getContext());
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, R.attr.checkedTextViewStyle);
        oooo0oo.Wja3o2vx62();
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, R.attr.checkedTextViewStyle);
        C0674OooOO0o oooOO0o = new C0674OooOO0o(this);
        this.mCheckedHelper = oooOO0o;
        oooOO0o.DxDJysLV5r(attributeSet);
        getEmojiTextViewHelper().eyd3OXAZgV(attributeSet, R.attr.checkedTextViewStyle);
    }

    private C0679OooOOo getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C0679OooOOo(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.HISPj7KHQ7();
        }
        C0674OooOO0o oooOO0o = this.mCheckedHelper;
        if (oooOO0o != null) {
            oooOO0o.HISPj7KHQ7();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return SJowARcXwM.Oooo0o0(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        C0674OooOO0o oooOO0o = this.mCheckedHelper;
        if (oooOO0o != null) {
            return oooOO0o.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0674OooOO0o oooOO0o = this.mCheckedHelper;
        if (oooOO0o != null) {
            return oooOO0o.eyd3OXAZgV();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.DxDJysLV5r();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.BsUTWEAMAI();
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        DxDJysLV5r.OooOOo0(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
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

    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0674OooOO0o oooOO0o = this.mCheckedHelper;
        if (oooOO0o != null) {
            oooOO0o.BsUTWEAMAI();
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

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().BsUTWEAMAI(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0674OooOO0o oooOO0o = this.mCheckedHelper;
        if (oooOO0o != null) {
            oooOO0o.R7N8DF4OVS(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0674OooOO0o oooOO0o = this.mCheckedHelper;
        if (oooOO0o != null) {
            oooOO0o.cWbN6pumKk(mode);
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

    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.SJowARcXwM(i, context);
        }
    }

    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(Wja3o2vx62.OooOoo0(getContext(), i));
    }
}
