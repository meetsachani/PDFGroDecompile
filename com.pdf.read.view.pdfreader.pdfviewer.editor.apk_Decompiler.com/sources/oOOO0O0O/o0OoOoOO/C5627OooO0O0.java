package oOOO0O0O.o0oOoOoo;

import android.view.View;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO0O0  reason: case insensitive filesystem */
public final class C5627OooO0O0 implements C5641OooOOo0 {
    public final /* synthetic */ C5629OooO0Oo HISPj7KHQ7;

    public C5627OooO0O0(C5629OooO0Oo oooO0Oo) {
        this.HISPj7KHQ7 = oooO0Oo;
    }

    public final void HISPj7KHQ7(TextInputLayout textInputLayout) {
        C5629OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        if (oooO0Oo.editText != textInputLayout.getEditText()) {
            if (oooO0Oo.editText != null) {
                oooO0Oo.editText.removeTextChangedListener(oooO0Oo.editTextWatcher);
                if (oooO0Oo.editText.getOnFocusChangeListener() == oooO0Oo.OyIbF7L6XB().BsUTWEAMAI()) {
                    oooO0Oo.editText.setOnFocusChangeListener((View.OnFocusChangeListener) null);
                }
            }
            oooO0Oo.editText = textInputLayout.getEditText();
            if (oooO0Oo.editText != null) {
                oooO0Oo.editText.addTextChangedListener(oooO0Oo.editTextWatcher);
            }
            oooO0Oo.OyIbF7L6XB().OooO0Oo(oooO0Oo.editText);
            oooO0Oo.Oooo0o(oooO0Oo.OyIbF7L6XB());
        }
    }
}
