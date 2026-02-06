package oOOO0O0O.o00000;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    public static final DxDJysLV5r HISPj7KHQ7 = new Object();

    public final boolean BsUTWEAMAI(AutofillValue autofillValue) {
        C8255OooO0o0.OooOOO0(autofillValue, "value");
        return autofillValue.isToggle();
    }

    public final boolean DxDJysLV5r(AutofillValue autofillValue) {
        C8255OooO0o0.OooOOO0(autofillValue, "value");
        return autofillValue.isText();
    }

    public final AutofillId HISPj7KHQ7(ViewStructure viewStructure) {
        C8255OooO0o0.OooOOO0(viewStructure, "structure");
        return viewStructure.getAutofillId();
    }

    public final CharSequence OyIbF7L6XB(AutofillValue autofillValue) {
        C8255OooO0o0.OooOOO0(autofillValue, "value");
        CharSequence textValue = autofillValue.getTextValue();
        C8255OooO0o0.OooOO0o(textValue, "value.textValue");
        return textValue;
    }

    public final void R7N8DF4OVS(ViewStructure viewStructure, String[] strArr) {
        C8255OooO0o0.OooOOO0(viewStructure, "structure");
        C8255OooO0o0.OooOOO0(strArr, "hints");
        viewStructure.setAutofillHints(strArr);
    }

    public final void SJowARcXwM(ViewStructure viewStructure, int i) {
        C8255OooO0o0.OooOOO0(viewStructure, "structure");
        viewStructure.setAutofillType(i);
    }

    public final boolean Wja3o2vx62(AutofillValue autofillValue) {
        C8255OooO0o0.OooOOO0(autofillValue, "value");
        return autofillValue.isDate();
    }

    public final void cWbN6pumKk(ViewStructure viewStructure, AutofillId autofillId, int i) {
        C8255OooO0o0.OooOOO0(viewStructure, "structure");
        C8255OooO0o0.OooOOO0(autofillId, "parent");
        viewStructure.setAutofillId(autofillId, i);
    }

    public final boolean eyd3OXAZgV(AutofillValue autofillValue) {
        C8255OooO0o0.OooOOO0(autofillValue, "value");
        return autofillValue.isList();
    }
}
