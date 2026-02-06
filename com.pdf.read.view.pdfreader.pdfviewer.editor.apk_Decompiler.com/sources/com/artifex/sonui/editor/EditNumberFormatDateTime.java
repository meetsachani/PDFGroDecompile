package com.artifex.sonui.editor;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import com.artifex.solib.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import java.util.HashMap;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.c;
import kankan.wheel.widget.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EditNumberFormatDateTime {
    /* access modifiers changed from: private */
    public static HashMap<String, String[]> a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static String[] f3827b;
    private static String[] c;
    /* access modifiers changed from: private */
    public static String[] d;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r3 = r3.getString(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String a(android.content.Context r3, java.lang.String r4) {
        /*
            android.content.res.Resources r0 = r3.getResources()
            java.lang.String r1 = "string"
            java.lang.String r2 = r3.getPackageName()
            int r0 = r0.getIdentifier(r4, r1, r2)
            if (r0 == 0) goto L_0x001d
            java.lang.String r3 = r3.getString(r0)
            if (r3 == 0) goto L_0x001d
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x001d
            return r3
        L_0x001d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.EditNumberFormatDateTime.a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: private */
    public static String[] d(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            int lastIndexOf = str.lastIndexOf(d9.i.e);
            if (lastIndexOf >= 0 && str.indexOf("[h]") != 0) {
                str = str.substring(lastIndexOf + 1);
            }
            int indexOf = str.indexOf(";@");
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
            strArr2[i] = str;
        }
        return strArr2;
    }

    public static void show(Context context, View view, final SODoc sODoc) {
        a(context);
        View inflate = View.inflate(context, R.layout.sodk_editor_number_format_datetime, (ViewGroup) null);
        final WheelView findViewById = inflate.findViewById(R.id.country_wheel);
        c cVar = new c(context, c);
        cVar.b(18);
        Resources resources = context.getResources();
        int i = R.color.sodk_editor_wheel_item_text_color;
        cVar.a(resources.getColor(i));
        findViewById.setViewAdapter(cVar);
        findViewById.setVisibleItems(5);
        final WheelView findViewById2 = inflate.findViewById(R.id.format_wheel);
        final c cVar2 = new c(context, d);
        cVar2.b(18);
        cVar2.a(context.getResources().getColor(i));
        findViewById2.setViewAdapter(cVar2);
        findViewById2.setVisibleItems(5);
        a(sODoc, findViewById, findViewById2);
        findViewById.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                String[] unused = EditNumberFormatDateTime.d = (String[]) EditNumberFormatDateTime.a.get(EditNumberFormatDateTime.f3827b[findViewById.getCurrentItem()]);
                cVar2.a(EditNumberFormatDateTime.d(EditNumberFormatDateTime.d));
                findViewById2.a(true);
                findViewById2.setCurrentItem(0);
                sODoc.setSelectedCellFormat(EditNumberFormatDateTime.d[0]);
            }
        });
        findViewById2.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                sODoc.setSelectedCellFormat(EditNumberFormatDateTime.d[findViewById2.getCurrentItem()]);
            }
        });
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        nUIPopupWindow.setFocusable(true);
        nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            public void onDismiss() {
                findViewById.a();
                findViewById2.a();
                String[] unused = EditNumberFormatDateTime.f3827b = null;
                String[] unused2 = EditNumberFormatDateTime.d = null;
                HashMap unused3 = EditNumberFormatDateTime.a = null;
            }
        });
        nUIPopupWindow.showAsDropDown(view, 30, 30);
    }

    private static void a(Context context) {
        String c2 = a.c(context, "date_time.json");
        if (c2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(c2);
                JSONArray jSONArray = jSONObject.getJSONArray("countries");
                f3827b = new String[jSONArray.length()];
                c = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    f3827b[i] = string;
                    c[i] = a(context, string.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_"));
                }
                a = new HashMap<>();
                JSONObject jSONObject2 = jSONObject.getJSONObject("formats");
                int i2 = 0;
                while (true) {
                    String[] strArr = f3827b;
                    if (i2 < strArr.length) {
                        JSONArray jSONArray2 = jSONObject2.getJSONArray(strArr[i2]);
                        String[] strArr2 = new String[jSONArray2.length()];
                        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                            strArr2[i3] = jSONArray2.getString(i3);
                        }
                        a.put(f3827b[i2], strArr2);
                        i2++;
                    } else {
                        d = a.get(strArr[0]);
                        return;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private static void a(SODoc sODoc, WheelView wheelView, WheelView wheelView2) {
        String selectedCellFormat = sODoc.getSelectedCellFormat();
        int i = 0;
        while (true) {
            String[] strArr = f3827b;
            if (i < strArr.length) {
                String[] strArr2 = a.get(strArr[i]);
                for (int i2 = 0; i2 < strArr2.length; i2++) {
                    if (strArr2[i2].equals(selectedCellFormat)) {
                        wheelView.setCurrentItem(i);
                        wheelView2.setCurrentItem(i2);
                        return;
                    }
                }
                i++;
            } else {
                wheelView.setCurrentItem(0);
                wheelView2.setCurrentItem(0);
                return;
            }
        }
    }
}
