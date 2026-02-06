package com.artifex.sonui.editor;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.c;
import kankan.wheel.widget.d;

public class EditNumberFormatCustom {
    /* access modifiers changed from: private */
    public static String[] a;

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f3820b;
    /* access modifiers changed from: private */
    public static String[] c;
    /* access modifiers changed from: private */
    public static String[] d;
    /* access modifiers changed from: private */
    public static LinearLayout e = null;
    /* access modifiers changed from: private */
    public static SOTextView f = null;
    /* access modifiers changed from: private */
    public static c<String> g = null;
    /* access modifiers changed from: private */
    public static WheelView h = null;
    private static SODoc i;

    public interface TextListener {
        void setText(String str);
    }

    static {
        String[] strArr = {"General", "0", "[$£-809]#,##0", "yyyy-mm-dd;@", "# ?/?"};
        f3820b = strArr;
        d = (String[]) strArr.clone();
    }

    /* access modifiers changed from: private */
    public static int b(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = d;
            if (i2 >= strArr.length) {
                return -1;
            }
            if (str.equals(strArr[i2])) {
                return i2;
            }
            i2++;
        }
    }

    public static void show(final Context context, View view, final SODoc sODoc) {
        String[] strArr = {context.getString(R.string.sodk_editor_format_category_general), context.getString(R.string.sodk_editor_format_category_number), context.getString(R.string.sodk_editor_format_category_currency), context.getString(R.string.sodk_editor_format_category_date_and_time), context.getString(R.string.sodk_editor_format_category_fraction)};
        a = strArr;
        c = (String[]) strArr.clone();
        i = sODoc;
        View inflate = View.inflate(context, R.layout.sodk_editor_number_format_custom, (ViewGroup) null);
        h = inflate.findViewById(R.id.custom_wheel);
        c<String> cVar = new c<>(context, c);
        g = cVar;
        cVar.b(18);
        g.a(context.getResources().getColor(R.color.sodk_editor_wheel_item_text_color));
        h.setViewAdapter(g);
        h.setVisibleItems(5);
        e = (LinearLayout) inflate.findViewById(R.id.edit_function_wrapper);
        f = (SOTextView) inflate.findViewById(R.id.edit_function_indicator);
        ((LinearLayout) inflate.findViewById(R.id.create_new_wrapper)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Context context = context;
                EditNumberFormatCustom.b(context, context.getString(R.string.sodk_editor_create_new), "", (TextListener) new TextListener() {
                    public void setText(String str) {
                        if (str != null && !str.isEmpty()) {
                            int a2 = EditNumberFormatCustom.b(str);
                            if (a2 >= 0) {
                                EditNumberFormatCustom.h.setCurrentItem(a2);
                            } else {
                                String[] unused = EditNumberFormatCustom.c = EditNumberFormatCustom.b(EditNumberFormatCustom.c, str);
                                String[] unused2 = EditNumberFormatCustom.d = EditNumberFormatCustom.b(EditNumberFormatCustom.d, str);
                                EditNumberFormatCustom.g.a(EditNumberFormatCustom.c);
                                EditNumberFormatCustom.h.a(true);
                                EditNumberFormatCustom.h.setCurrentItem(EditNumberFormatCustom.d.length - 1);
                                EditNumberFormatCustom.b(context, true, EditNumberFormatCustom.e, EditNumberFormatCustom.f);
                            }
                            EditNumberFormatCustom.b(sODoc, EditNumberFormatCustom.h);
                        }
                    }
                });
            }
        });
        e.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                final int currentItem = EditNumberFormatCustom.h.getCurrentItem();
                if (currentItem >= EditNumberFormatCustom.a.length) {
                    String str = EditNumberFormatCustom.c[currentItem];
                    Context context = context;
                    EditNumberFormatCustom.b(context, context.getString(R.string.sodk_editor_edit_function), str, (TextListener) new TextListener() {
                        public void setText(String str) {
                            WheelView wheelView;
                            if (str != null && !str.isEmpty()) {
                                int a2 = EditNumberFormatCustom.b(str);
                                if (a2 >= 0) {
                                    wheelView = EditNumberFormatCustom.h;
                                } else {
                                    EditNumberFormatCustom.c[currentItem] = str;
                                    EditNumberFormatCustom.d[currentItem] = str;
                                    EditNumberFormatCustom.g.a(EditNumberFormatCustom.c);
                                    EditNumberFormatCustom.h.a(true);
                                    wheelView = EditNumberFormatCustom.h;
                                    a2 = currentItem;
                                }
                                wheelView.setCurrentItem(a2);
                                EditNumberFormatCustom.b(sODoc, EditNumberFormatCustom.h);
                            }
                        }
                    });
                }
            }
        });
        b(context, false, e, f);
        a(context, sODoc, h);
        h.a(new d() {
            public void a(WheelView wheelView) {
            }

            public void b(WheelView wheelView) {
                EditNumberFormatCustom.b(context, EditNumberFormatCustom.h.getCurrentItem() >= EditNumberFormatCustom.a.length, EditNumberFormatCustom.e, EditNumberFormatCustom.f);
                EditNumberFormatCustom.b(sODoc, EditNumberFormatCustom.h);
            }
        });
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        nUIPopupWindow.setFocusable(true);
        nUIPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            public void onDismiss() {
                EditNumberFormatCustom.h.a();
            }
        });
        nUIPopupWindow.showAsDropDown(view, 30, 30);
    }

    /* access modifiers changed from: private */
    public static void b(final Context context, String str, String str2, final TextListener textListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.sodk_editor_alert_dialog_style);
        builder.setTitle(str);
        View inflate = LayoutInflater.from(context).inflate(R.layout.sodk_editor_number_format_prompt, (ViewGroup) null);
        final SOEditText sOEditText = (SOEditText) inflate.findViewById(R.id.editTextDialogUserInput);
        sOEditText.setText(str2);
        builder.setView(inflate);
        builder.setPositiveButton(R.string.sodk_editor_OK, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                Utilities.hideKeyboard(context, sOEditText);
                textListener.setText(sOEditText.getText().toString());
            }
        });
        builder.setNegativeButton(R.string.sodk_editor_cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                Utilities.hideKeyboard(context, sOEditText);
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    private static void a(Context context, SODoc sODoc, WheelView wheelView) {
        String selectedCellFormat = sODoc.getSelectedCellFormat();
        int i2 = 0;
        while (true) {
            String[] strArr = d;
            if (i2 >= strArr.length) {
                c = b(c, selectedCellFormat);
                d = b(d, selectedCellFormat);
                g.a(c);
                h.a(true);
                h.setCurrentItem(d.length - 1);
                b(context, true, e, f);
                b(i, h);
                return;
            } else if (selectedCellFormat.equals(strArr[i2])) {
                wheelView.setCurrentItem(i2);
                if (i2 + 1 > f3820b.length) {
                    b(context, true, e, f);
                    return;
                }
                return;
            } else {
                i2++;
            }
        }
    }

    /* access modifiers changed from: private */
    public static void b(Context context, boolean z, LinearLayout linearLayout, SOTextView sOTextView) {
        linearLayout.setEnabled(z);
        sOTextView.setTextColor(context.getColor(z ? R.color.sodk_editor_xls_custom_num_edit_enabled_color : R.color.sodk_editor_xls_custom_num_edit_disabled_color));
    }

    /* access modifiers changed from: private */
    public static void b(SODoc sODoc, WheelView wheelView) {
        sODoc.setSelectedCellFormat(d[wheelView.getCurrentItem()]);
    }

    /* access modifiers changed from: private */
    public static String[] b(String[] strArr, String str) {
        String[] strArr2 = new String[(strArr.length + 1)];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr.length] = str;
        return strArr2;
    }
}
