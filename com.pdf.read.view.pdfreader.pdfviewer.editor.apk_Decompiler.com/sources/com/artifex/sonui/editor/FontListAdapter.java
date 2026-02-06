package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.artifex.solib.SODoc;
import java.util.Arrays;
import java.util.List;

public class FontListAdapter extends BaseAdapter {
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f3834b;

    public FontListAdapter(Context context) {
        this.a = context;
    }

    public void enumerateFonts(SODoc sODoc) {
        this.f3834b = Arrays.asList(sODoc.getFontList().split(","));
    }

    public int getCount() {
        return this.f3834b.size();
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        String str = this.f3834b.get(i);
        if (view == null) {
            view = LayoutInflater.from(this.a).inflate(R.layout.sodk_editor_font_list_entry, (ViewGroup) null);
        }
        SOTextView sOTextView = (SOTextView) view.findViewById(R.id.name);
        sOTextView.setText(str);
        sOTextView.setTypeface(Typeface.create(str.toLowerCase(), 0));
        return view;
    }

    public String getItem(int i) {
        return this.f3834b.get(i);
    }
}
