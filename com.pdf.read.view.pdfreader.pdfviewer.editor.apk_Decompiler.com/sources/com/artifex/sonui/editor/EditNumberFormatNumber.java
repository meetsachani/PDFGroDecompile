package com.artifex.sonui.editor;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import com.google.firebase.crashlytics.internal.common.IdManager;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.c;
import kankan.wheel.widget.d;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.ooOOoOO0.C9976HISPj7KHQ7;

public class EditNumberFormatNumber {
    private static final String[] a;

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f3832b = {"DEC", "DEC;[Red]DEC", "DEC;[Red]\\-DEC", "DEC_);(DEC)", "DEC_);[Red](DEC)"};
    private static final String[] c;
    private static final String[] d = {"0", IdManager.DEFAULT_VERSION_NAME, "0.00", "0.000", "0.0000", "0.00000", "0.000000", "0.0000000", "0.00000000", "0.000000000", "0.0000000000"};
    private static WheelView e;
    private static WheelView f;
    private static CheckBox g;
    private static CheckBox h;
    private static SODoc i;

    static {
        Double valueOf = Double.valueOf(-1234.1d);
        String format = String.format("%.2f", new Object[]{valueOf});
        Double valueOf2 = Double.valueOf(1234.1d);
        a = new String[]{format, String.format("%.2f (red)", new Object[]{valueOf2}), String.format("%.2f (red)", new Object[]{valueOf}), String.format("(%.2f)", new Object[]{valueOf2}), String.format("(%.2f) (red)", new Object[]{valueOf2})};
        String format2 = String.format("%d", new Object[]{0});
        String format3 = String.format("%.1f", new Object[]{Double.valueOf(0.1d)});
        String format4 = String.format("%.2f", new Object[]{Double.valueOf(0.12d)});
        String format5 = String.format("%.3f", new Object[]{Double.valueOf(0.123d)});
        String format6 = String.format("%.4f", new Object[]{Double.valueOf(0.1234d)});
        String format7 = String.format("%.5f", new Object[]{Double.valueOf(0.12345d)});
        String format8 = String.format("%.6f", new Object[]{Double.valueOf(0.123456d)});
        String format9 = String.format("%.7f", new Object[]{Double.valueOf(0.1234567d)});
        String format10 = String.format("%.8f", new Object[]{Double.valueOf(0.12345678d)});
        Double valueOf3 = Double.valueOf(0.123456789d);
        c = new String[]{format2, format3, format4, format5, format6, format7, format8, format9, format10, String.format("%.9f", new Object[]{valueOf3}), String.format("%.10f", new Object[]{valueOf3})};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0053, code lost:
        r2 = r2 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void c() {
        /*
            com.artifex.solib.SODoc r0 = i
            java.lang.String r0 = r0.getSelectedCellFormat()
            android.widget.CheckBox r1 = g
            java.lang.String r2 = "#,##"
            boolean r3 = r0.contains(r2)
            r1.setChecked(r3)
            java.lang.String r1 = ""
            java.lang.String r0 = r0.replace(r2, r1)
            android.widget.CheckBox r2 = h
            java.lang.String r3 = "E+00"
            boolean r4 = r0.contains(r3)
            r2.setChecked(r4)
            java.lang.String r0 = r0.replace(r3, r1)
            r1 = 0
            r2 = r1
        L_0x0028:
            java.lang.String[] r3 = d
            int r3 = r3.length
            if (r2 >= r3) goto L_0x0056
            r3 = r1
        L_0x002e:
            java.lang.String[] r4 = f3832b
            int r5 = r4.length
            if (r3 >= r5) goto L_0x0053
            r4 = r4[r3]
            java.lang.String[] r5 = d
            r5 = r5[r2]
            java.lang.String r6 = "DEC"
            java.lang.String r4 = r4.replace(r6, r5)
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0050
            kankan.wheel.widget.WheelView r0 = e
            r0.setCurrentItem(r3)
            kankan.wheel.widget.WheelView r0 = f
            r0.setCurrentItem(r2)
            return
        L_0x0050:
            int r3 = r3 + 1
            goto L_0x002e
        L_0x0053:
            int r2 = r2 + 1
            goto L_0x0028
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.EditNumberFormatNumber.c():void");
    }

    /* access modifiers changed from: private */
    public static void d() {
        String str = d[f.getCurrentItem()];
        if (g.isChecked()) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, "#,##");
        }
        if (h.isChecked()) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, "E+00");
        }
        i.setSelectedCellFormat(f3832b[e.getCurrentItem()].replace("DEC", str));
    }

    /* access modifiers changed from: private */
    public static void e() {
        e.a();
        f.a();
        e = null;
        f = null;
        g = null;
        h = null;
        i = null;
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [oOOO0O0O.ooOOoOO0.HISPj7KHQ7, kankan.wheel.widget.apps.e] */
    public static void show(Context context, View view, SODoc sODoc) {
        View inflate = View.inflate(context, R.layout.sodk_editor_number_format_number, (ViewGroup) null);
        i = sODoc;
        e = inflate.findViewById(R.id.left_wheel);
        ? hISPj7KHQ7 = new C9976HISPj7KHQ7(context, a);
        hISPj7KHQ7.b(18);
        Resources resources = context.getResources();
        int i2 = R.color.sodk_editor_wheel_item_text_color;
        hISPj7KHQ7.a(resources.getColor(i2));
        e.setViewAdapter(hISPj7KHQ7);
        e.setVisibleItems(5);
        f = inflate.findViewById(R.id.right_wheel);
        c cVar = new c(context, c);
        cVar.b(18);
        cVar.a(context.getResources().getColor(i2));
        f.setViewAdapter(cVar);
        f.setVisibleItems(5);
        g = (CheckBox) inflate.findViewById(R.id.thousand_sep_checkbox);
        h = (CheckBox) inflate.findViewById(R.id.scientific_checkbox);
        c();
        f.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                EditNumberFormatNumber.d();
            }
        });
        e.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                EditNumberFormatNumber.d();
            }
        });
        h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                EditNumberFormatNumber.d();
            }
        });
        g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                EditNumberFormatNumber.d();
            }
        });
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        nUIPopupWindow.setFocusable(true);
        nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            public void onDismiss() {
                EditNumberFormatNumber.e();
            }
        });
        nUIPopupWindow.showAsDropDown(view, 30, 30);
    }
}
