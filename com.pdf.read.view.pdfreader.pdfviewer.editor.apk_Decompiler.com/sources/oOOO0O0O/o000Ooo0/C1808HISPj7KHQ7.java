package oOOO0O0O.o000ooO0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* renamed from: oOOO0O0O.o000ooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1808HISPj7KHQ7 extends C1818Wja3o2vx62 {
    private final EditText mEditText;
    private final C1813OooO0oO mTextWatcher;

    public C1808HISPj7KHQ7(EditText editText) {
        this.mEditText = editText;
        C1813OooO0oO oooO0oO = new C1813OooO0oO(editText);
        this.mTextWatcher = oooO0oO;
        editText.addTextChangedListener(oooO0oO);
        editText.setEditableFactory(C1807DxDJysLV5r.getInstance());
    }

    public final KeyListener HISPj7KHQ7(KeyListener keyListener) {
        if (keyListener instanceof C1809OooO00o) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C1809OooO00o(keyListener);
    }

    public final InputConnection Wja3o2vx62(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection instanceof C1816R7N8DF4OVS ? inputConnection : new C1816R7N8DF4OVS(this.mEditText, inputConnection, editorInfo);
    }

    public final void eyd3OXAZgV(boolean z) {
        this.mTextWatcher.Wja3o2vx62(z);
    }
}
