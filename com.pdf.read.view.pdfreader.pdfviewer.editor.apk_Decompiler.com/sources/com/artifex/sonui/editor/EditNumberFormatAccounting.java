package com.artifex.sonui.editor;

import android.content.Context;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EditNumberFormatAccounting {
    /* access modifiers changed from: private */
    public static String[] a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static String[] f3816b;

    private static void a(Context context) {
        int identifier;
        String c = a.c(context, "currencies.json");
        if (c != null) {
            try {
                JSONArray jSONArray = new JSONObject(c).getJSONArray("currencies");
                a = new String[jSONArray.length()];
                f3816b = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("description");
                    String string2 = jSONObject.getString(Document.META_FORMAT);
                    String string3 = jSONObject.getString("token");
                    if (!(string3 == null || string3.isEmpty() || (identifier = context.getResources().getIdentifier(string3, "string", context.getPackageName())) == 0)) {
                        string = context.getString(identifier);
                    }
                    a[i] = string;
                    f3816b[i] = string2;
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private static void b(SODoc sODoc, WheelView wheelView, CheckBox checkBox) {
        String selectedCellFormat = sODoc.getSelectedCellFormat();
        checkBox.setChecked(selectedCellFormat.contains("#,##0.00"));
        String replace = selectedCellFormat.replace("#,##0.00", "#,##0");
        int i = 0;
        while (true) {
            String[] strArr = f3816b;
            if (i >= strArr.length) {
                return;
            }
            if (replace.equals(strArr[i])) {
                wheelView.setCurrentItem(i);
                return;
            }
            i++;
        }
    }

    /* access modifiers changed from: private */
    public static void c(SODoc sODoc, WheelView wheelView, CheckBox checkBox) {
        String str = f3816b[wheelView.getCurrentItem()];
        if (checkBox.isChecked()) {
            str = str.replace("#,##0", "#,##0.00");
        }
        sODoc.setSelectedCellFormat(str);
    }

    public static void show(Context context, View view, final SODoc sODoc) {
        a(context);
        View inflate = View.inflate(context, R.layout.sodk_editor_number_format_accounting, (ViewGroup) null);
        final WheelView findViewById = inflate.findViewById(R.id.cur_wheel);
        c cVar = new c(context, a);
        cVar.b(18);
        cVar.a(context.getResources().getColor(R.color.sodk_editor_wheel_item_text_color));
        findViewById.setViewAdapter(cVar);
        findViewById.setVisibleItems(5);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.decimal_places_checkbox);
        b(sODoc, findViewById, checkBox);
        findViewById.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                EditNumberFormatAccounting.c(sODoc, findViewById, checkBox);
            }
        });
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                EditNumberFormatAccounting.c(sODoc, findViewById, checkBox);
            }
        });
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        nUIPopupWindow.setFocusable(true);
        nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            public void onDismiss() {
                findViewById.a();
                String[] unused = EditNumberFormatAccounting.a = null;
                String[] unused2 = EditNumberFormatAccounting.f3816b = null;
            }
        });
        nUIPopupWindow.showAsDropDown(view, 30, 30);
    }
}
