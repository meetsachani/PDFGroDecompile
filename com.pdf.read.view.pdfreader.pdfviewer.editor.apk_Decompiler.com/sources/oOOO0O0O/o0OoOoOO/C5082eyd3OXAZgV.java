package oOOO0O0O.o0OoOOoO;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0oOoOoo.C5642OyIbF7L6XB;
import oOOO0O0O.o0oOoOoo.C5647eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OoOOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C5082eyd3OXAZgV implements View.OnFocusChangeListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C5082eyd3OXAZgV(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onFocusChange(View view, boolean z) {
        switch (this.HISPj7KHQ7) {
            case 0:
                EditText[] editTextArr = (EditText[]) this.Wja3o2vx62;
                int length = editTextArr.length;
                int i = 0;
                while (i < length) {
                    if (!editTextArr[i].hasFocus()) {
                        i++;
                    } else {
                        return;
                    }
                }
                InputMethodManager inputMethodManager = (InputMethodManager) Wja3o2vx62.getSystemService(view.getContext(), InputMethodManager.class);
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                return;
            case 1:
                C5647eyd3OXAZgV eyd3oxazgv = (C5647eyd3OXAZgV) this.Wja3o2vx62;
                eyd3oxazgv.OooOO0o(eyd3oxazgv.OooOOO0());
                return;
            default:
                C5642OyIbF7L6XB.OooOOO0((C5642OyIbF7L6XB) this.Wja3o2vx62, z);
                return;
        }
    }
}
