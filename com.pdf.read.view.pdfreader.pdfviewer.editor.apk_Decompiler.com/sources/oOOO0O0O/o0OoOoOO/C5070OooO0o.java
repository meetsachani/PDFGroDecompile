package oOOO0O0O.o0OoOOoO;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.RangeDateSelector;
import com.google.android.material.datepicker.cWbN6pumKk;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* renamed from: oOOO0O0O.o0OoOOoO.OooO0o  reason: case insensitive filesystem */
public final class C5070OooO0o extends cWbN6pumKk {
    public final /* synthetic */ TextInputLayout o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ TextInputLayout o0000OOO;
    public final /* synthetic */ C5068OooO0OO o0000OOo;
    public final /* synthetic */ RangeDateSelector o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5070OooO0o(RangeDateSelector rangeDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, C5068OooO0OO oooO0OO, int i) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.o0000OO0 = i;
        this.o0000Oo0 = rangeDateSelector;
        this.o0000OO = textInputLayout2;
        this.o0000OOO = textInputLayout3;
        this.o0000OOo = oooO0OO;
    }

    public final void DxDJysLV5r(Long l) {
        switch (this.o0000OO0) {
            case 0:
                RangeDateSelector rangeDateSelector = this.o0000Oo0;
                rangeDateSelector.proposedTextStart = l;
                RangeDateSelector.eyd3OXAZgV(rangeDateSelector, this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                RangeDateSelector rangeDateSelector2 = this.o0000Oo0;
                rangeDateSelector2.proposedTextEnd = l;
                RangeDateSelector.eyd3OXAZgV(rangeDateSelector2, this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }

    public final void eyd3OXAZgV() {
        switch (this.o0000OO0) {
            case 0:
                RangeDateSelector rangeDateSelector = this.o0000Oo0;
                rangeDateSelector.proposedTextStart = null;
                RangeDateSelector.eyd3OXAZgV(rangeDateSelector, this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                RangeDateSelector rangeDateSelector2 = this.o0000Oo0;
                rangeDateSelector2.proposedTextEnd = null;
                RangeDateSelector.eyd3OXAZgV(rangeDateSelector2, this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
