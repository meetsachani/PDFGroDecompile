package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.facebook.gamingservices.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OoooO0.C0663OooO;
import oOOO0O0O.OoooO0.C0678OooOOOo;
import oOOO0O0O.OoooO0.C0680OooOOo0;
import oOOO0O0O.OoooO0.C0687OooOoO;
import oOOO0O0O.OoooO0.C0702Oooo0oo;
import oOOO0O0O.OoooO0.Oooo0;
import oOOO0O0O.OoooO0.o00000O;
import oOOO0O0O.OoooO0.o00000OO;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000Oooo.C1514OooO0Oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1563R7N8DF4OVS;
import oOOO0O0O.o000Oooo.OooOo;
import oOOO0O0O.o000o00.C1576HISPj7KHQ7;
import oOOO0O0O.o000o00.C1577Wja3o2vx62;
import oOOO0O0O.o000o00O.C1587OooO0O0;
import oOOO0O0O.o00O0O.SJowARcXwM;

public class AppCompatEditText extends EditText implements OooOo {
    private final C0680OooOOo0 mAppCompatEmojiEditTextHelper;
    private final C0663OooO mBackgroundTintHelper;
    private final C1587OooO0O0 mDefaultOnReceiveContentListener;
    private C0678OooOOOo mSuperCaller;
    private final Oooo0 mTextClassifierHelper;
    private final C0702Oooo0oo mTextHelper;

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private C0678OooOOOo getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new C0678OooOOOo(this);
        }
        return this.mSuperCaller;
    }

    public final C1514OooO0Oo HISPj7KHQ7(C1514OooO0Oo oooO0Oo) {
        this.mDefaultOnReceiveContentListener.getClass();
        return C1587OooO0O0.HISPj7KHQ7(this, oooO0Oo);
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

    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] cWbN6pumKk;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 && onCreateInputConnection != null) {
            C1576HISPj7KHQ7.HISPj7KHQ7(editorInfo, getText());
        }
        DxDJysLV5r.OooOOo0(onCreateInputConnection, editorInfo, this);
        if (!(onCreateInputConnection == null || i > 30 || (cWbN6pumKk = C1550OoooOo0.cWbN6pumKk(this)) == null)) {
            editorInfo.contentMimeTypes = cWbN6pumKk;
            onCreateInputConnection = new C1577Wja3o2vx62(onCreateInputConnection, new Wja3o2vx62(this, 4));
        }
        return this.mAppCompatEmojiEditTextHelper.eyd3OXAZgV(onCreateInputConnection, editorInfo);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i < 33) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && C1550OoooOo0.cWbN6pumKk(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = C0687OooOoO.HISPj7KHQ7(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    public final boolean onTextContextMenuItem(int i) {
        if (Build.VERSION.SDK_INT >= 31 || C1550OoooOo0.cWbN6pumKk(this) == null || (i != 16908322 && i != 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C1563R7N8DF4OVS r7n8df4ovs = new C1563R7N8DF4OVS(primaryClip, 1);
            r7n8df4ovs.eyd3OXAZgV(i == 16908322 ? 0 : 1);
            C1550OoooOo0.OooO00o(this, r7n8df4ovs.HISPj7KHQ7());
        }
        return true;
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

    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [java.lang.Object, oOOO0O0O.o000o00O.OooO0O0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.editTextStyle);
        o00000OO.HISPj7KHQ7(context);
        o00000O.HISPj7KHQ7(this, getContext());
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, R.attr.editTextStyle);
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, R.attr.editTextStyle);
        oooo0oo.Wja3o2vx62();
        this.mTextClassifierHelper = new Oooo0(this);
        this.mDefaultOnReceiveContentListener = new Object();
        C0680OooOOo0 oooOOo0 = new C0680OooOOo0(this);
        this.mAppCompatEmojiEditTextHelper = oooOOo0;
        oooOOo0.Wja3o2vx62(attributeSet, R.attr.editTextStyle);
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

    public Editable getText() {
        return super.getText();
    }
}
