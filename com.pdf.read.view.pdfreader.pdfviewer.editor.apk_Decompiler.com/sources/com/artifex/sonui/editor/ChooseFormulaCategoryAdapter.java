package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.artifex.solib.k;

public class ChooseFormulaCategoryAdapter extends BaseAdapter {
    private final String[] a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3780b;

    public ChooseFormulaCategoryAdapter(Activity activity) {
        this.f3780b = activity.getBaseContext();
        this.a = k.b(activity).getFormulaeCategories();
    }

    public int getCount() {
        return this.a.length;
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        String str = this.a[i];
        if (view == null) {
            view = LayoutInflater.from(this.f3780b).inflate(R.layout.sodk_editor_formula_category_view, (ViewGroup) null);
        }
        ((SOTextView) view.findViewById(R.id.name)).setText(str);
        return view;
    }

    public String getItem(int i) {
        return this.a[i];
    }
}
