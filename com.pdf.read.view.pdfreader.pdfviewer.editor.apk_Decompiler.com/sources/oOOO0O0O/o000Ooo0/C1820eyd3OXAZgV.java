package oOOO0O0O.o000ooO0;

import android.text.method.KeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000ooO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1820eyd3OXAZgV {
    private int mEmojiReplaceStrategy = 0;
    private final C1818Wja3o2vx62 mHelper;
    private int mMaxEmojiCount = Integer.MAX_VALUE;

    public C1820eyd3OXAZgV(EditText editText) {
        eyd3OXAZgV.OooO0Oo(editText, "editText cannot be null");
        this.mHelper = new C1808HISPj7KHQ7(editText);
    }

    public final KeyListener HISPj7KHQ7(KeyListener keyListener) {
        return this.mHelper.HISPj7KHQ7(keyListener);
    }

    public final InputConnection Wja3o2vx62(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.mHelper.Wja3o2vx62(inputConnection, editorInfo);
    }

    public final void eyd3OXAZgV(boolean z) {
        this.mHelper.eyd3OXAZgV(z);
    }
}
