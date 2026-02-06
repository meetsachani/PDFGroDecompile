package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.ArrayList;
import oOOO0O0O.o000Oooo.C1531OooOoo0;
import oOOO0O0O.o0OoOOoO.C5068OooO0OO;
import oOOO0O0O.o0OoOOoO.C5082eyd3OXAZgV;

public interface DateSelector<S> extends Parcelable {
    static void OoooO00(EditText... editTextArr) {
        if (editTextArr.length != 0) {
            C5082eyd3OXAZgV eyd3oxazgv = new C5082eyd3OXAZgV(editTextArr, 0);
            for (EditText onFocusChangeListener : editTextArr) {
                onFocusChangeListener.setOnFocusChangeListener(eyd3oxazgv);
            }
            EditText editText = editTextArr[0];
            editText.postDelayed(new C1531OooOoo0(1, editText), 100);
        }
    }

    String OooO0O0(Context context);

    int OooO0oo(Context context);

    String OooOo0o(Context context);

    ArrayList OooOoOO();

    ArrayList OoooOoO();

    boolean o000oOoO();

    Object o00ooo();

    void o0OOO0o(long j);

    View o0Oo0oo(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, C5068OooO0OO oooO0OO);
}
