package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new C5063DxDJysLV5r(3);
    /* access modifiers changed from: private */
    @Nullable
    public CharSequence error;
    /* access modifiers changed from: private */
    @Nullable
    public Long selectedItem;
    @Nullable
    private SimpleDateFormat textInputFormat;

    public static void HISPj7KHQ7(SingleDateSelector singleDateSelector) {
        singleDateSelector.selectedItem = null;
    }

    public final String OooO0O0(Context context) {
        Resources resources = context.getResources();
        Long l = this.selectedItem;
        return resources.getString(R.string.mtrl_picker_announce_current_selection, new Object[]{l == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : C6676OooO0o.o0ooOO0(l.longValue(), Locale.getDefault())});
    }

    public final int OooO0oo(Context context) {
        return C8255OooO0o0.OoooOO0(context, R.attr.materialCalendarTheme, OooO00o.class.getCanonicalName()).data;
    }

    public final String OooOo0o(Context context) {
        Resources resources = context.getResources();
        Long l = this.selectedItem;
        return l == null ? resources.getString(R.string.mtrl_picker_date_header_unselected) : resources.getString(R.string.mtrl_picker_date_header_selected, new Object[]{C6676OooO0o.o0ooOO0(l.longValue(), Locale.getDefault())});
    }

    public final ArrayList OooOoOO() {
        return new ArrayList();
    }

    public final ArrayList OoooOoO() {
        ArrayList arrayList = new ArrayList();
        Long l = this.selectedItem;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    public final Long R7N8DF4OVS() {
        return this.selectedItem;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean o000oOoO() {
        return this.selectedItem != null;
    }

    public final Object o00ooo() {
        return this.selectedItem;
    }

    public final void o0OOO0o(long j) {
        this.selectedItem = Long.valueOf(j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003a, code lost:
        if (r2.equals("samsung") != false) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View o0Oo0oo(android.view.LayoutInflater r11, android.view.ViewGroup r12, com.google.android.material.datepicker.CalendarConstraints r13, oOOO0O0O.o0OoOOoO.C5068OooO0OO r14) {
        /*
            r10 = this;
            r0 = 2131558793(0x7f0d0189, float:1.8742912E38)
            r1 = 0
            android.view.View r11 = r11.inflate(r0, r12, r1)
            r12 = 2131363120(0x7f0a0530, float:1.834604E38)
            android.view.View r12 = r11.findViewById(r12)
            r9 = r12
            com.google.android.material.textfield.TextInputLayout r9 = (com.google.android.material.textfield.TextInputLayout) r9
            android.widget.EditText r12 = r9.getEditText()
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x0023
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r3 = r0.toLowerCase(r3)
            goto L_0x0024
        L_0x0023:
            r3 = r2
        L_0x0024:
            java.lang.String r4 = "lge"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x003c
            if (r0 == 0) goto L_0x0034
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r2 = r0.toLowerCase(r2)
        L_0x0034:
            java.lang.String r0 = "samsung"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0041
        L_0x003c:
            r0 = 17
            r12.setInputType(r0)
        L_0x0041:
            java.text.SimpleDateFormat r0 = r10.textInputFormat
            if (r0 == 0) goto L_0x0046
            r1 = 1
        L_0x0046:
            if (r1 == 0) goto L_0x004a
        L_0x0048:
            r5 = r0
            goto L_0x004f
        L_0x004a:
            java.text.SimpleDateFormat r0 = oOOO0O0O.o0OoOOoO.C5075OooOO0O.DxDJysLV5r()
            goto L_0x0048
        L_0x004f:
            if (r1 == 0) goto L_0x0057
            java.lang.String r0 = r5.toPattern()
        L_0x0055:
            r4 = r0
            goto L_0x0060
        L_0x0057:
            android.content.res.Resources r0 = r11.getResources()
            java.lang.String r0 = oOOO0O0O.o0OoOOoO.C5075OooOO0O.BsUTWEAMAI(r0, r5)
            goto L_0x0055
        L_0x0060:
            r9.setPlaceholderText(r4)
            java.lang.Long r0 = r10.selectedItem
            if (r0 == 0) goto L_0x006e
            java.lang.String r0 = r5.format(r0)
            r12.setText(r0)
        L_0x006e:
            oOOO0O0O.o0OoOOoO.OooO0oO r0 = new oOOO0O0O.o0OoOOoO.OooO0oO
            r2 = r0
            r3 = r10
            r6 = r9
            r7 = r13
            r8 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r12.addTextChangedListener(r0)
            android.widget.EditText[] r12 = new android.widget.EditText[]{r12}
            com.google.android.material.datepicker.DateSelector.OoooO00(r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.SingleDateSelector.o0Oo0oo(android.view.LayoutInflater, android.view.ViewGroup, com.google.android.material.datepicker.CalendarConstraints, oOOO0O0O.o0OoOOoO.OooO0OO):android.view.View");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.selectedItem);
    }
}
