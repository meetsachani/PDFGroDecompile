package com.artifex.sonui.editor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;

public class PageMenu implements PopupWindow.OnDismissListener {
    private static PageMenu e;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final View f3861b;
    /* access modifiers changed from: private */
    public ActionListener c;
    private boolean d;
    private NUIPopupWindow f;

    public interface ActionListener {
        void onDelete();

        void onDuplicate();
    }

    public PageMenu(Context context, View view, boolean z, ActionListener actionListener) {
        this.a = context;
        this.f3861b = view;
        this.c = actionListener;
        this.d = z;
    }

    /* access modifiers changed from: private */
    public void a() {
        this.f.dismiss();
        e = null;
    }

    public void onDismiss() {
        a();
    }

    public void show() {
        View findViewById;
        e = this;
        View inflate = LayoutInflater.from(this.a).inflate(R.layout.sodk_editor_page_menu, (ViewGroup) null);
        ((Button) inflate.findViewById(R.id.delete_button)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                PageMenu.this.a();
                PageMenu.this.c.onDelete();
            }
        });
        ((Button) inflate.findViewById(R.id.duplicate_button)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                PageMenu.this.a();
                PageMenu.this.c.onDuplicate();
            }
        });
        if (!this.d && (findViewById = inflate.findViewById(R.id.delete_button_wrapper)) != null) {
            findViewById.setVisibility(8);
        }
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        this.f = nUIPopupWindow;
        nUIPopupWindow.setFocusable(true);
        this.f.setOnDismissListener(this);
        inflate.measure(0, 0);
        int height = this.f3861b.getHeight();
        this.f.showAsDropDown(this.f3861b, 0, (-height) - inflate.getMeasuredHeight());
    }
}
