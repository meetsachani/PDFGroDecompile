package oOOO0O0O.o0OoOOoO;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.datepicker.MaterialCalendar;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0OoOOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5080Wja3o2vx62 {
    public final C5064HISPj7KHQ7 BsUTWEAMAI;
    public final C5064HISPj7KHQ7 DxDJysLV5r;
    public final C5064HISPj7KHQ7 HISPj7KHQ7;
    public final C5064HISPj7KHQ7 R7N8DF4OVS;
    public final Paint SJowARcXwM;
    public final C5064HISPj7KHQ7 Wja3o2vx62;
    public final C5064HISPj7KHQ7 cWbN6pumKk;
    public final C5064HISPj7KHQ7 eyd3OXAZgV;

    public C5080Wja3o2vx62(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C8255OooO0o0.OoooOO0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, C5011HISPj7KHQ7.OooO0oo);
        this.HISPj7KHQ7 = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(4, 0), context);
        this.cWbN6pumKk = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(2, 0), context);
        this.Wja3o2vx62 = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(3, 0), context);
        this.eyd3OXAZgV = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(5, 0), context);
        ColorStateList HISPj7KHQ72 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 7);
        this.DxDJysLV5r = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(9, 0), context);
        this.BsUTWEAMAI = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(8, 0), context);
        this.R7N8DF4OVS = C5064HISPj7KHQ7.HISPj7KHQ7(obtainStyledAttributes.getResourceId(10, 0), context);
        Paint paint = new Paint();
        this.SJowARcXwM = paint;
        paint.setColor(HISPj7KHQ72.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
