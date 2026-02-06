package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.artifex.solib.k;

public class ChooseFormulaAdapter extends BaseAdapter {
    private final String[] a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3779b;

    public ChooseFormulaAdapter(Activity activity, String str) {
        this.f3779b = activity.getBaseContext();
        this.a = k.b(activity).getFormulae(str);
    }

    public int getCount() {
        return this.a.length;
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        String[] split = this.a[i].split("\\|");
        if (view == null) {
            view = LayoutInflater.from(this.f3779b).inflate(R.layout.sodk_editor_formula_view, (ViewGroup) null);
        }
        ((SOTextView) view.findViewById(R.id.formula)).setText(split[0]);
        ((SOTextView) view.findViewById(R.id.description)).setText(split[1]);
        return view;
    }

    public String getItem(int i) {
        return this.a[i].split("\\|")[0];
    }
}
