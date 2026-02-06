package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;
import oOOO0O0O.o0OoOo00.C5116OooOOOO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public abstract class cWbN6pumKk extends C5116OooOOOO {
    private final CalendarConstraints constraints;
    private final DateFormat dateFormat;
    private final String formatHint;
    private int lastLength = 0;
    private final String outOfRange;
    private final Runnable setErrorCallback;
    private Runnable setRangeErrorCallback;
    @NonNull
    private final TextInputLayout textInputLayout;

    public cWbN6pumKk(String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout2, CalendarConstraints calendarConstraints) {
        this.formatHint = str;
        this.dateFormat = simpleDateFormat;
        this.textInputLayout = textInputLayout2;
        this.constraints = calendarConstraints;
        this.outOfRange = textInputLayout2.getContext().getString(R.string.mtrl_picker_out_of_range);
        this.setErrorCallback = new C4504eyd3OXAZgV(7, this, str);
    }

    public static void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, long j) {
        cwbn6pumkk.getClass();
        cwbn6pumkk.textInputLayout.setError(String.format(cwbn6pumkk.outOfRange, new Object[]{C6676OooO0o.Ooooo0o(j).replace(' ', 160)}));
        cwbn6pumkk.eyd3OXAZgV();
    }

    public static void Wja3o2vx62(cWbN6pumKk cwbn6pumkk, String str) {
        TextInputLayout textInputLayout2 = cwbn6pumkk.textInputLayout;
        DateFormat dateFormat2 = cwbn6pumkk.dateFormat;
        Context context = textInputLayout2.getContext();
        String string = context.getString(R.string.mtrl_picker_invalid_format);
        String format = String.format(context.getString(R.string.mtrl_picker_invalid_format_use), new Object[]{str.replace(' ', 160)});
        String format2 = String.format(context.getString(R.string.mtrl_picker_invalid_format_example), new Object[]{dateFormat2.format(new Date(C5075OooOO0O.R7N8DF4OVS().getTimeInMillis())).replace(' ', 160)});
        textInputLayout2.setError(string + "\n" + format + "\n" + format2);
        cwbn6pumkk.eyd3OXAZgV();
    }

    public abstract void DxDJysLV5r(Long l);

    public final void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.formatHint.length() && editable.length() >= this.lastLength) {
            char charAt = this.formatHint.charAt(editable.length());
            if (!Character.isLetterOrDigit(charAt)) {
                editable.append(charAt);
            }
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.lastLength = charSequence.length();
    }

    public abstract void eyd3OXAZgV();

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.textInputLayout.removeCallbacks(this.setErrorCallback);
        this.textInputLayout.removeCallbacks(this.setRangeErrorCallback);
        this.textInputLayout.setError((CharSequence) null);
        DxDJysLV5r((Long) null);
        if (!TextUtils.isEmpty(charSequence) && charSequence.length() >= this.formatHint.length()) {
            try {
                Date parse = this.dateFormat.parse(charSequence.toString());
                this.textInputLayout.setError((CharSequence) null);
                long time = parse.getTime();
                if (!this.constraints.OyIbF7L6XB().OooOOO(time) || !this.constraints.OooO(time)) {
                    C2013OooO oooO = new C2013OooO(this, time, 2);
                    this.setRangeErrorCallback = oooO;
                    this.textInputLayout.post(oooO);
                    return;
                }
                DxDJysLV5r(Long.valueOf(parse.getTime()));
            } catch (ParseException unused) {
                this.textInputLayout.post(this.setErrorCallback);
            }
        }
    }
}
