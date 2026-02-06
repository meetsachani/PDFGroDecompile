package oOOO0O0O.OooOooo;

import android.view.View;
import android.widget.AdapterView;
import androidx.preference.DropDownPreference;
import oOOO0O0O.OoooO0.C0718Oooooo;
import oOOO0O0O.OoooO0.C0738o00oO0o;

/* renamed from: oOOO0O0O.OooOooo.OoooO0  reason: case insensitive filesystem */
public final class C0541OoooO0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0541OoooO0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    private final void HISPj7KHQ7(AdapterView adapterView) {
    }

    private final void Wja3o2vx62(AdapterView adapterView) {
    }

    private final void eyd3OXAZgV(AdapterView adapterView) {
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C0534Oooo0O0 oooo0O0;
        C0718Oooooo oooooo;
        switch (this.o0000OO0) {
            case 0:
                if (i != -1 && (oooo0O0 = ((C0545OoooOOO) this.o0000OO).HISPj7KHQ7) != null) {
                    oooo0O0.eyd3OXAZgV(false);
                    return;
                }
                return;
            case 1:
                if (i != -1 && (oooooo = ((C0738o00oO0o) this.o0000OO).o0000OO0) != null) {
                    oooooo.setListSelectionHidden(false);
                    return;
                }
                return;
            default:
                if (i >= 0) {
                    DropDownPreference dropDownPreference = (DropDownPreference) this.o0000OO;
                    String charSequence = dropDownPreference.OooOO0()[i].toString();
                    if (!charSequence.equals(dropDownPreference.OooOO0O())) {
                        dropDownPreference.getClass();
                        dropDownPreference.OooOO0o(charSequence);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.o0000OO0;
    }
}
