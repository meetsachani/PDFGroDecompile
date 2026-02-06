package oOOO0O0O.o0OoOOoO;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.datepicker.cWbN6pumKk;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* renamed from: oOOO0O0O.o0OoOOoO.OooO0oO  reason: case insensitive filesystem */
public final class C5072OooO0oO extends cWbN6pumKk {
    public final /* synthetic */ TextInputLayout o0000OO;
    public final /* synthetic */ C5068OooO0OO o0000OO0;
    public final /* synthetic */ SingleDateSelector o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5072OooO0oO(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, C5068OooO0OO oooO0OO, TextInputLayout textInputLayout2) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.o0000OOO = singleDateSelector;
        this.o0000OO0 = oooO0OO;
        this.o0000OO = textInputLayout2;
    }

    public final void DxDJysLV5r(Long l) {
        SingleDateSelector singleDateSelector = this.o0000OOO;
        if (l == null) {
            SingleDateSelector.HISPj7KHQ7(singleDateSelector);
        } else {
            singleDateSelector.o0OOO0o(l.longValue());
        }
        singleDateSelector.error = null;
        this.o0000OO0.Wja3o2vx62(singleDateSelector.R7N8DF4OVS());
    }

    public final void eyd3OXAZgV() {
        this.o0000OOO.error = this.o0000OO.getError();
        this.o0000OO0.HISPj7KHQ7();
    }
}
