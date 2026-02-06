package oOOO0O0O.o0oOoOoo;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o0oOoOoo.OooOOO  reason: case insensitive filesystem */
public final class C5637OooOOO implements TextWatcher {
    public final /* synthetic */ EditText o0000OO;
    public int o0000OO0;
    public final /* synthetic */ TextInputLayout o0000OOO;

    public C5637OooOOO(TextInputLayout textInputLayout, EditText editText) {
        this.o0000OOO = textInputLayout;
        this.o0000OO = editText;
        this.o0000OO0 = editText.getLineCount();
    }

    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.o0000OOO;
        textInputLayout.OooOo0(!textInputLayout.restoringSavedState, false);
        if (textInputLayout.o0000OO) {
            textInputLayout.OooOOO(editable);
        }
        if (textInputLayout.placeholderEnabled) {
            textInputLayout.OooOo0O(editable);
        }
        EditText editText = this.o0000OO;
        int lineCount = editText.getLineCount();
        int i = this.o0000OO0;
        if (lineCount != i) {
            if (lineCount < i) {
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                int minimumHeight = editText.getMinimumHeight();
                int i3 = textInputLayout.o0000OOO;
                if (minimumHeight != i3) {
                    editText.setMinimumHeight(i3);
                }
            }
            this.o0000OO0 = lineCount;
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
