package oOOO0O0O.OoooO0;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000ooO0.C1820eyd3OXAZgV;

/* renamed from: oOOO0O0O.OoooO0.OooOOo0  reason: case insensitive filesystem */
public final class C0680OooOOo0 {
    private final C1820eyd3OXAZgV mEmojiEditTextHelper;
    private final EditText mView;

    public C0680OooOOo0(EditText editText) {
        this.mView = editText;
        this.mEmojiEditTextHelper = new C1820eyd3OXAZgV(editText);
    }

    public final void DxDJysLV5r(boolean z) {
        this.mEmojiEditTextHelper.eyd3OXAZgV(z);
    }

    public final KeyListener HISPj7KHQ7(KeyListener keyListener) {
        return (keyListener instanceof NumberKeyListener) ^ true ? this.mEmojiEditTextHelper.HISPj7KHQ7(keyListener) : keyListener;
    }

    /* JADX INFO: finally extract failed */
    public final void Wja3o2vx62(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.OyIbF7L6XB, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            DxDJysLV5r(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final InputConnection eyd3OXAZgV(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.mEmojiEditTextHelper.Wja3o2vx62(inputConnection, editorInfo);
    }
}
