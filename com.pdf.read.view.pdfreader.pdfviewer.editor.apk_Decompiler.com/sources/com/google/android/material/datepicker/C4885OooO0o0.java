package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1540Oooo0o0;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: com.google.android.material.datepicker.OooO0o0  reason: case insensitive filesystem */
public final class C4885OooO0o0 extends C0372OooOO0o {
    public final TextView Wja3o2vx62;
    public final MaterialCalendarGridView eyd3OXAZgV;

    public C4885OooO0o0(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.Wja3o2vx62 = textView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        new C1540Oooo0o0(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).DxDJysLV5r(textView, Boolean.TRUE);
        this.eyd3OXAZgV = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (!z) {
            textView.setVisibility(8);
        }
    }
}
