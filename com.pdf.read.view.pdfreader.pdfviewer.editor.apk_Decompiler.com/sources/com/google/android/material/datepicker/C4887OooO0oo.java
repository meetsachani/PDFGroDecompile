package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o0OoOOoO.C5064HISPj7KHQ7;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;
import oOOO0O0O.o0OoOOoO.C5076OooOO0o;
import oOOO0O0O.o0OoOOoO.C5080Wja3o2vx62;

/* renamed from: com.google.android.material.datepicker.OooO0oo  reason: case insensitive filesystem */
public final class C4887OooO0oo extends OooO0OO {
    /* access modifiers changed from: private */
    public final MaterialCalendar<?> materialCalendar;

    public C4887OooO0oo(MaterialCalendar materialCalendar2) {
        this.materialCalendar = materialCalendar2;
    }

    public final int Wja3o2vx62(int i) {
        return i - this.materialCalendar.OooO0OO().OooO0o().o0000OO;
    }

    public final int getItemCount() {
        return this.materialCalendar.OooO0OO().OooO0oO();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C5076OooOO0o oooOO0o2 = (C5076OooOO0o) oooOO0o;
        int i2 = this.materialCalendar.OooO0OO().OooO0o().o0000OO + i;
        oooOO0o2.Wja3o2vx62.setText(String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf(i2)}));
        TextView textView = oooOO0o2.Wja3o2vx62;
        Context context = textView.getContext();
        textView.setContentDescription(C5075OooOO0O.R7N8DF4OVS().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), new Object[]{Integer.valueOf(i2)}) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), new Object[]{Integer.valueOf(i2)}));
        C5080Wja3o2vx62 OooO0Oo = this.materialCalendar.OooO0Oo();
        Calendar R7N8DF4OVS = C5075OooOO0O.R7N8DF4OVS();
        C5064HISPj7KHQ7 hISPj7KHQ7 = R7N8DF4OVS.get(1) == i2 ? OooO0Oo.R7N8DF4OVS : OooO0Oo.DxDJysLV5r;
        Iterator it2 = this.materialCalendar.OooO0o().OoooOoO().iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS.setTimeInMillis(((Long) it2.next()).longValue());
            if (R7N8DF4OVS.get(1) == i2) {
                hISPj7KHQ7 = OooO0Oo.BsUTWEAMAI;
            }
        }
        hISPj7KHQ7.DxDJysLV5r(textView);
        textView.setOnClickListener(new C4886OooO0oO(this, i2));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5076OooOO0o((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
