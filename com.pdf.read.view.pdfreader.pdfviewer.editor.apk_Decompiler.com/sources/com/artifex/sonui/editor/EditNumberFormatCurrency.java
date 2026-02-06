package com.artifex.sonui.editor;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import com.artifex.mupdf.fitz.Document;
import com.artifex.solib.SODoc;
import com.artifex.solib.a;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.c;
import kankan.wheel.widget.d;
import oOOO0O0O.ooOOoOO0.C9976HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EditNumberFormatCurrency {
    private static String[] a;

    /* renamed from: b  reason: collision with root package name */
    private static String[] f3819b;
    private static final String[] c;
    private static final String[] d = {"DEC", "DEC;[Red]DEC", "DEC;[Red]\\-DEC", "DEC_);(DEC)", "DEC_);[Red](DEC)"};
    private static WheelView e;
    private static WheelView f;
    private static CheckBox g;
    private static SODoc h;

    static {
        Double valueOf = Double.valueOf(-1234.1d);
        String format = String.format("%.2f", new Object[]{valueOf});
        Double valueOf2 = Double.valueOf(1234.1d);
        c = new String[]{format, String.format("%.2f (red)", new Object[]{valueOf2}), String.format("%.2f (red)", new Object[]{valueOf}), String.format("(%.2f)", new Object[]{valueOf2}), String.format("(%.2f) (red)", new Object[]{valueOf2})};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0044, code lost:
        r2 = r2 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void c() {
        /*
            com.artifex.solib.SODoc r0 = h
            java.lang.String r0 = r0.getSelectedCellFormat()
            android.widget.CheckBox r1 = g
            java.lang.String r2 = "#,##0.00"
            boolean r3 = r0.contains(r2)
            r1.setChecked(r3)
            java.lang.String r1 = "#,##0"
            java.lang.String r0 = r0.replace(r2, r1)
            r1 = 0
            r2 = r1
        L_0x0019:
            java.lang.String[] r3 = f3819b
            int r3 = r3.length
            if (r2 >= r3) goto L_0x0047
            r3 = r1
        L_0x001f:
            java.lang.String[] r4 = d
            int r5 = r4.length
            if (r3 >= r5) goto L_0x0044
            r4 = r4[r3]
            java.lang.String[] r5 = f3819b
            r5 = r5[r2]
            java.lang.String r6 = "DEC"
            java.lang.String r4 = r4.replace(r6, r5)
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0041
            kankan.wheel.widget.WheelView r0 = e
            r0.setCurrentItem(r2)
            kankan.wheel.widget.WheelView r0 = f
            r0.setCurrentItem(r3)
            return
        L_0x0041:
            int r3 = r3 + 1
            goto L_0x001f
        L_0x0044:
            int r2 = r2 + 1
            goto L_0x0019
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.EditNumberFormatCurrency.c():void");
    }

    /* access modifiers changed from: private */
    public static void d() {
        String str = f3819b[e.getCurrentItem()];
        if (g.isChecked()) {
            str = str.replace("#,##0", "#,##0.00");
        }
        h.setSelectedCellFormat(d[f.getCurrentItem()].replace("DEC", str));
    }

    /* access modifiers changed from: private */
    public static void e() {
        e.a();
        f.a();
        e = null;
        f = null;
        g = null;
        h = null;
        a = null;
        f3819b = null;
    }

    /* JADX WARNING: type inference failed for: r7v9, types: [oOOO0O0O.ooOOoOO0.HISPj7KHQ7, kankan.wheel.widget.apps.e] */
    public static void show(Context context, View view, SODoc sODoc) {
        a(context);
        View inflate = View.inflate(context, R.layout.sodk_editor_number_format_currency, (ViewGroup) null);
        h = sODoc;
        e = inflate.findViewById(R.id.left_wheel);
        c cVar = new c(context, a);
        cVar.b(18);
        Resources resources = context.getResources();
        int i = R.color.sodk_editor_wheel_item_text_color;
        cVar.a(resources.getColor(i));
        e.setViewAdapter(cVar);
        e.setVisibleItems(5);
        f = inflate.findViewById(R.id.right_wheel);
        ? hISPj7KHQ7 = new C9976HISPj7KHQ7(context, c);
        hISPj7KHQ7.b(18);
        hISPj7KHQ7.a(context.getResources().getColor(i));
        f.setViewAdapter(hISPj7KHQ7);
        f.setVisibleItems(5);
        g = (CheckBox) inflate.findViewById(R.id.decimal_places_checkbox);
        c();
        f.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                EditNumberFormatCurrency.d();
            }
        });
        e.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                EditNumberFormatCurrency.d();
            }
        });
        g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                EditNumberFormatCurrency.d();
            }
        });
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        nUIPopupWindow.setFocusable(true);
        nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            public void onDismiss() {
                EditNumberFormatCurrency.e();
            }
        });
        nUIPopupWindow.showAsDropDown(view, 30, 30);
    }

    private static void a(Context context) {
        int identifier;
        String c2 = a.c(context, "currencies.json");
        if (c2 != null) {
            try {
                JSONArray jSONArray = new JSONObject(c2).getJSONArray("currencies");
                a = new String[jSONArray.length()];
                f3819b = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("description");
                    String string2 = jSONObject.getString(Document.META_FORMAT);
                    String string3 = jSONObject.getString("token");
                    if (!(string3 == null || string3.isEmpty() || (identifier = context.getResources().getIdentifier(string3, "string", context.getPackageName())) == 0)) {
                        string = context.getString(identifier);
                    }
                    a[i] = string;
                    f3819b[i] = string2;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }
}
