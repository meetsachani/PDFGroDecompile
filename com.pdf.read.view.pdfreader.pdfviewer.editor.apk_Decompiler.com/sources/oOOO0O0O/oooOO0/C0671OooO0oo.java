package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.OoooO0.OooO0oo  reason: case insensitive filesystem */
public class C0671OooO0oo extends AutoCompleteTextView {
    private static final int[] TINT_ATTRS = {16843126};
    private final C0680OooOOo0 mAppCompatEmojiEditTextHelper;
    private final C0663OooO mBackgroundTintHelper;
    private final C0702Oooo0oo mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0671OooO0oo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        o00000OO.HISPj7KHQ7(context);
        o00000O.HISPj7KHQ7(this, getContext());
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(getContext(), attributeSet, TINT_ATTRS, R.attr.autoCompleteTextViewStyle, 0);
        if (OooOO0O.OooOO0(0)) {
            setDropDownBackgroundDrawable(OooOO0O.cWbN6pumKk(0));
        }
        OooOO0O.OooOOO0();
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, R.attr.autoCompleteTextViewStyle);
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, R.attr.autoCompleteTextViewStyle);
        oooo0oo.Wja3o2vx62();
        C0680OooOOo0 oooOOo0 = new C0680OooOOo0(this);
        this.mAppCompatEmojiEditTextHelper = oooOOo0;
        oooOOo0.Wja3o2vx62(attributeSet, R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener HISPj7KHQ7 = oooOOo0.HISPj7KHQ7(keyListener);
            if (HISPj7KHQ7 != keyListener) {
                super.setKeyListener(HISPj7KHQ7);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.DxDJysLV5r();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.BsUTWEAMAI();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        DxDJysLV5r.OooOOo0(onCreateInputConnection, editorInfo, this);
        return this.mAppCompatEmojiEditTextHelper.eyd3OXAZgV(onCreateInputConnection, editorInfo);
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

    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.mAppCompatEmojiEditTextHelper.DxDJysLV5r(z);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.HISPj7KHQ7(keyListener));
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
}
