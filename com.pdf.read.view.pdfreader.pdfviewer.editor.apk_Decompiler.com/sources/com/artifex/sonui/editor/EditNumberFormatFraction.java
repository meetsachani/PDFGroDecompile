package com.artifex.sonui.editor;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.c;
import kankan.wheel.widget.d;

public class EditNumberFormatFraction {
    private static String[] a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f3831b = {"# ?/?", "# ??/??", "#\\ ???/???", "#\\ ?/2", "#\\ ?/4", "#\\ ?/8", "#\\ ?/16", "#\\ ?/10", "#\\ ?/100"};

    public static void show(Context context, View view, final SODoc sODoc) {
        a = new String[]{context.getString(R.string.sodk_editor_up_to_one_digit), context.getString(R.string.sodk_editor_up_to_two_digits), context.getString(R.string.sodk_editor_up_to_three_digits), context.getString(R.string.sodk_editor_as_halves), context.getString(R.string.sodk_editor_as_quarters), context.getString(R.string.sodk_editor_as_eighths), context.getString(R.string.sodk_editor_as_sixteenths), context.getString(R.string.sodk_editor_as_tenths), context.getString(R.string.sodk_editor_as_hundredths)};
        String selectedCellFormat = sODoc.getSelectedCellFormat();
        View inflate = View.inflate(context, R.layout.sodk_editor_number_format_fractions, (ViewGroup) null);
        final WheelView findViewById = inflate.findViewById(R.id.wheel);
        c cVar = new c(context, a);
        cVar.b(18);
        cVar.a(context.getResources().getColor(R.color.sodk_editor_wheel_item_text_color));
        findViewById.setViewAdapter(cVar);
        findViewById.setVisibleItems(5);
        findViewById.setCurrentItem(0);
        int i = 0;
        while (true) {
            String[] strArr = f3831b;
            if (i < strArr.length) {
                if (strArr[i].equals(selectedCellFormat)) {
                    findViewById.setCurrentItem(0);
                }
                i++;
            } else {
                findViewById.a(new d() {
                    public void a(WheelView wheelView) {
                    }

                    public void b(WheelView wheelView) {
                        sODoc.setSelectedCellFormat(EditNumberFormatFraction.f3831b[wheelView.getCurrentItem()]);
                    }
                });
                NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
                nUIPopupWindow.setFocusable(true);
                nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    public void onDismiss() {
                        findViewById.a();
                    }
                });
                nUIPopupWindow.showAsDropDown(view, 30, 30);
                return;
            }
        }
    }
}
