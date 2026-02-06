package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

public class ChooseNumberFormatAdapter extends BaseAdapter {
    public static final int NUMBER_FORMATS_ACCOUNTING = 6;
    public static final int NUMBER_FORMATS_CURRENCY = 4;
    public static final int NUMBER_FORMATS_CUSTOM = 7;
    public static final int NUMBER_FORMATS_DATETIME = 1;
    public static final int NUMBER_FORMATS_FRACTION = 3;
    public static final int NUMBER_FORMATS_GENERAL = 0;
    public static final int NUMBER_FORMATS_NUMBER = 2;
    public static final int NUMBER_FORMATS_PERCENTAGE = 5;
    public static final int NUM_CATEGORIES = 8;
    private String[] a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3781b;
    private int c = 0;
    private int d;
    private int e;

    public ChooseNumberFormatAdapter(Activity activity, int i) {
        Context baseContext = activity.getBaseContext();
        this.f3781b = baseContext;
        String[] strArr = new String[8];
        this.a = strArr;
        strArr[0] = activity.getString(R.string.sodk_editor_format_category_general);
        this.a[1] = activity.getString(R.string.sodk_editor_format_category_date_and_time);
        this.a[2] = activity.getString(R.string.sodk_editor_format_category_number);
        this.a[3] = activity.getString(R.string.sodk_editor_format_category_fraction);
        this.a[4] = activity.getString(R.string.sodk_editor_format_category_currency);
        this.a[5] = activity.getString(R.string.sodk_editor_format_category_percentage);
        this.a[6] = activity.getString(R.string.sodk_editor_format_category_accounting);
        this.a[7] = activity.getString(R.string.sodk_editor_format_category_custom);
        View inflate = LayoutInflater.from(baseContext).inflate(R.layout.sodk_editor_number_formats_view, (ViewGroup) null);
        SOTextView sOTextView = (SOTextView) inflate.findViewById(R.id.name);
        for (int i2 = 0; i2 < 8; i2++) {
            sOTextView.setText(this.a[i2]);
            sOTextView.measure(0, 0);
            int measuredWidth = sOTextView.getMeasuredWidth();
            if (measuredWidth > this.c) {
                this.c = measuredWidth;
            }
        }
        SOTextView sOTextView2 = (SOTextView) inflate.findViewById(R.id.arrow);
        sOTextView2.measure(0, 0);
        int measuredWidth2 = sOTextView2.getMeasuredWidth();
        this.e = measuredWidth2;
        this.d = (this.c + measuredWidth2) * i;
    }

    public int getCount() {
        return this.a.length;
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        viewGroup.getLayoutParams().width = this.d;
        String str = this.a[i];
        if (view == null) {
            view = LayoutInflater.from(this.f3781b).inflate(R.layout.sodk_editor_number_formats_view, (ViewGroup) null);
        }
        SOTextView sOTextView = (SOTextView) view.findViewById(R.id.name);
        if (sOTextView != null) {
            sOTextView.setText(str);
            sOTextView.getLayoutParams().width = this.c;
        }
        SOTextView sOTextView2 = (SOTextView) view.findViewById(R.id.arrow);
        if (sOTextView2 != null) {
            sOTextView2.getLayoutParams().width = this.e;
            if (str.equals(this.a[0])) {
                sOTextView2.setText("");
            }
        }
        return view;
    }

    public String getItem(int i) {
        return this.a[i];
    }
}
