package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.o0OoOOoO.C5068OooO0OO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class RangeDateSelector implements DateSelector<C1506eyd3OXAZgV> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new C5063DxDJysLV5r(2);
    @Nullable
    private CharSequence error;
    private final String invalidRangeEndError = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
    private String invalidRangeStartError;
    /* access modifiers changed from: private */
    @Nullable
    public Long proposedTextEnd = null;
    /* access modifiers changed from: private */
    @Nullable
    public Long proposedTextStart = null;
    /* access modifiers changed from: private */
    @Nullable
    public Long selectedEndItem = null;
    /* access modifiers changed from: private */
    @Nullable
    public Long selectedStartItem = null;
    @Nullable
    private SimpleDateFormat textInputFormat;

    public static void eyd3OXAZgV(RangeDateSelector rangeDateSelector, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, C5068OooO0OO oooO0OO) {
        Long l = rangeDateSelector.proposedTextStart;
        if (l == null || rangeDateSelector.proposedTextEnd == null) {
            if (textInputLayout.getError() != null && rangeDateSelector.invalidRangeStartError.contentEquals(textInputLayout.getError())) {
                textInputLayout.setError((CharSequence) null);
            }
            if (textInputLayout2.getError() != null && MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.contentEquals(textInputLayout2.getError())) {
                textInputLayout2.setError((CharSequence) null);
            }
            oooO0OO.HISPj7KHQ7();
        } else if (l.longValue() <= rangeDateSelector.proposedTextEnd.longValue()) {
            Long l2 = rangeDateSelector.proposedTextStart;
            rangeDateSelector.selectedStartItem = l2;
            Long l3 = rangeDateSelector.proposedTextEnd;
            rangeDateSelector.selectedEndItem = l3;
            oooO0OO.Wja3o2vx62(new C1506eyd3OXAZgV(l2, l3));
        } else {
            textInputLayout.setError(rangeDateSelector.invalidRangeStartError);
            textInputLayout2.setError(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            oooO0OO.HISPj7KHQ7();
        }
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            rangeDateSelector.error = textInputLayout.getError();
        } else if (!TextUtils.isEmpty(textInputLayout2.getError())) {
            rangeDateSelector.error = textInputLayout2.getError();
        } else {
            rangeDateSelector.error = null;
        }
    }

    public final String OooO0O0(Context context) {
        Resources resources = context.getResources();
        C1506eyd3OXAZgV Ooooo00 = C6676OooO0o.Ooooo00(this.selectedStartItem, this.selectedEndItem);
        Object obj = Ooooo00.HISPj7KHQ7;
        String string = obj == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : (String) obj;
        Object obj2 = Ooooo00.Wja3o2vx62;
        return resources.getString(R.string.mtrl_picker_announce_current_range_selection, new Object[]{string, obj2 == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : (String) obj2});
    }

    public final int OooO0oo(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return C8255OooO0o0.OoooOO0(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R.attr.materialCalendarTheme : R.attr.materialCalendarFullscreenTheme, OooO00o.class.getCanonicalName()).data;
    }

    public final String OooOo0o(Context context) {
        Resources resources = context.getResources();
        Long l = this.selectedStartItem;
        if (l == null && this.selectedEndItem == null) {
            return resources.getString(R.string.mtrl_picker_range_header_unselected);
        }
        Long l2 = this.selectedEndItem;
        if (l2 == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_start_selected, new Object[]{C6676OooO0o.Ooooo0o(l.longValue())});
        }
        if (l == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_end_selected, new Object[]{C6676OooO0o.Ooooo0o(l2.longValue())});
        }
        C1506eyd3OXAZgV Ooooo00 = C6676OooO0o.Ooooo00(l, l2);
        return resources.getString(R.string.mtrl_picker_range_header_selected, new Object[]{Ooooo00.HISPj7KHQ7, Ooooo00.Wja3o2vx62});
    }

    public final ArrayList OooOoOO() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1506eyd3OXAZgV(this.selectedStartItem, this.selectedEndItem));
        return arrayList;
    }

    public final ArrayList OoooOoO() {
        ArrayList arrayList = new ArrayList();
        Long l = this.selectedStartItem;
        if (l != null) {
            arrayList.add(l);
        }
        Long l2 = this.selectedEndItem;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean o000oOoO() {
        Long l = this.selectedStartItem;
        return (l == null || this.selectedEndItem == null || l.longValue() > this.selectedEndItem.longValue()) ? false : true;
    }

    public final Object o00ooo() {
        return new C1506eyd3OXAZgV(this.selectedStartItem, this.selectedEndItem);
    }

    public final void o0OOO0o(long j) {
        Long l = this.selectedStartItem;
        if (l == null) {
            this.selectedStartItem = Long.valueOf(j);
        } else if (this.selectedEndItem != null || l.longValue() > j) {
            this.selectedEndItem = null;
            this.selectedStartItem = Long.valueOf(j);
        } else {
            this.selectedEndItem = Long.valueOf(j);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004e, code lost:
        if (r2.equals("samsung") != false) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View o0Oo0oo(android.view.LayoutInflater r21, android.view.ViewGroup r22, com.google.android.material.datepicker.CalendarConstraints r23, oOOO0O0O.o0OoOOoO.C5068OooO0OO r24) {
        /*
            r20 = this;
            r10 = r20
            r0 = 2131558794(0x7f0d018a, float:1.8742914E38)
            r1 = 0
            r2 = r21
            r3 = r22
            android.view.View r11 = r2.inflate(r0, r3, r1)
            r0 = 2131363122(0x7f0a0532, float:1.8346044E38)
            android.view.View r0 = r11.findViewById(r0)
            r12 = r0
            com.google.android.material.textfield.TextInputLayout r12 = (com.google.android.material.textfield.TextInputLayout) r12
            r0 = 2131363121(0x7f0a0531, float:1.8346042E38)
            android.view.View r0 = r11.findViewById(r0)
            r13 = r0
            com.google.android.material.textfield.TextInputLayout r13 = (com.google.android.material.textfield.TextInputLayout) r13
            android.widget.EditText r14 = r12.getEditText()
            android.widget.EditText r15 = r13.getEditText()
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x0037
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r3 = r0.toLowerCase(r3)
            goto L_0x0038
        L_0x0037:
            r3 = r2
        L_0x0038:
            java.lang.String r4 = "lge"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0050
            if (r0 == 0) goto L_0x0048
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r2 = r0.toLowerCase(r2)
        L_0x0048:
            java.lang.String r0 = "samsung"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0058
        L_0x0050:
            r0 = 17
            r14.setInputType(r0)
            r15.setInputType(r0)
        L_0x0058:
            android.content.res.Resources r0 = r11.getResources()
            r2 = 2131952778(0x7f13048a, float:1.9542008E38)
            java.lang.String r0 = r0.getString(r2)
            r10.invalidRangeStartError = r0
            java.text.SimpleDateFormat r0 = r10.textInputFormat
            if (r0 == 0) goto L_0x006a
            r1 = 1
        L_0x006a:
            if (r1 == 0) goto L_0x006e
        L_0x006c:
            r9 = r0
            goto L_0x0073
        L_0x006e:
            java.text.SimpleDateFormat r0 = oOOO0O0O.o0OoOOoO.C5075OooOO0O.DxDJysLV5r()
            goto L_0x006c
        L_0x0073:
            java.lang.Long r0 = r10.selectedStartItem
            if (r0 == 0) goto L_0x0082
            java.lang.String r0 = r9.format(r0)
            r14.setText(r0)
            java.lang.Long r0 = r10.selectedStartItem
            r10.proposedTextStart = r0
        L_0x0082:
            java.lang.Long r0 = r10.selectedEndItem
            if (r0 == 0) goto L_0x0091
            java.lang.String r0 = r9.format(r0)
            r15.setText(r0)
            java.lang.Long r0 = r10.selectedEndItem
            r10.proposedTextEnd = r0
        L_0x0091:
            if (r1 == 0) goto L_0x0099
            java.lang.String r0 = r9.toPattern()
        L_0x0097:
            r8 = r0
            goto L_0x00a2
        L_0x0099:
            android.content.res.Resources r0 = r11.getResources()
            java.lang.String r0 = oOOO0O0O.o0OoOOoO.C5075OooOO0O.BsUTWEAMAI(r0, r9)
            goto L_0x0097
        L_0x00a2:
            r12.setPlaceholderText(r8)
            r13.setPlaceholderText(r8)
            oOOO0O0O.o0OoOOoO.OooO0o r7 = new oOOO0O0O.o0OoOOoO.OooO0o
            r16 = 0
            r0 = r7
            r1 = r20
            r2 = r8
            r3 = r9
            r4 = r12
            r5 = r23
            r6 = r12
            r17 = r7
            r7 = r13
            r18 = r8
            r8 = r24
            r19 = r9
            r9 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r17
            r14.addTextChangedListener(r0)
            oOOO0O0O.o0OoOOoO.OooO0o r9 = new oOOO0O0O.o0OoOOoO.OooO0o
            r16 = 1
            r0 = r9
            r2 = r18
            r3 = r19
            r4 = r13
            r12 = r9
            r9 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r15.addTextChangedListener(r12)
            android.widget.EditText[] r0 = new android.widget.EditText[]{r14, r15}
            com.google.android.material.datepicker.DateSelector.OoooO00(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.RangeDateSelector.o0Oo0oo(android.view.LayoutInflater, android.view.ViewGroup, com.google.android.material.datepicker.CalendarConstraints, oOOO0O0O.o0OoOOoO.OooO0OO):android.view.View");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.selectedStartItem);
        parcel.writeValue(this.selectedEndItem);
    }
}
