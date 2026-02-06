package com.artifex.sonui.editor;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import kankan.wheel.widget.WheelView;
import kankan.wheel.widget.apps.c;

public class ListWheelDialog {
    /* access modifiers changed from: private */
    public static boolean a;

    public interface a {
        void a();

        void a(String str);
    }

    public static void show(Context context, final String[] strArr, String str, final a aVar) {
        View inflate = View.inflate(context, R.layout.sodk_editor_wheel_chooser_dialog, (ViewGroup) null);
        final WheelView findViewById = inflate.findViewById(R.id.wheel);
        findViewById.setViewAdapter(new c(context, strArr));
        findViewById.setVisibleItems(5);
        int i = 0;
        while (true) {
            if (i >= strArr.length) {
                i = -1;
                break;
            } else if (str.equals(strArr[i])) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            findViewById.setCurrentItem(i);
        }
        final AlertDialog create = new AlertDialog.Builder(context).setView(inflate).create();
        a = false;
        inflate.findViewById(R.id.sodk_editor_cancel_button).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                boolean unused = ListWheelDialog.a = true;
                create.dismiss();
                aVar.a();
            }
        });
        inflate.findViewById(R.id.sodk_editor_update_button).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                boolean unused = ListWheelDialog.a = true;
                create.dismiss();
                aVar.a(strArr[findViewById.getCurrentItem()]);
            }
        });
        create.setOnKeyListener(new DialogInterface.OnKeyListener() {
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 1 && (i == 61 || i == 66)) {
                    dialogInterface.dismiss();
                }
                return true;
            }
        });
        create.setOnDismissListener(new DialogInterface.OnDismissListener() {
            public void onDismiss(DialogInterface dialogInterface) {
                aVar.a();
            }
        });
        Window window = create.getWindow();
        window.setLayout(-2, -2);
        window.setGravity(17);
        create.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        create.show();
    }

    public static boolean wasDismissedWithButton() {
        return a;
    }
}
