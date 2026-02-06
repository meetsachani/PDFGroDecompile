package com.applovin.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public abstract class k2 extends BaseAdapter implements View.OnClickListener {
    /* access modifiers changed from: protected */
    public Context a;

    /* renamed from: b  reason: collision with root package name */
    private List f3341b = new ArrayList();
    private Map c = new HashMap();
    private a d;

    public interface a {
        void a(d2 d2Var, j2 j2Var);
    }

    public k2(Context context) {
        this.a = context.getApplicationContext();
    }

    public j2 a() {
        return null;
    }

    public boolean areAllItemsEnabled() {
        return false;
    }

    public abstract int b();

    /* renamed from: b */
    public j2 getItem(int i) {
        return (j2) this.f3341b.get(i);
    }

    public abstract List c(int i);

    public void c() {
        AppLovinSdkUtils.runOnUiThread(new C3381OooO0Oo(this, 0));
    }

    public abstract int d(int i);

    public abstract j2 e(int i);

    public int getCount() {
        return this.f3341b.size();
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public int getItemViewType(int i) {
        return getItem(i).m();
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        i2 i2Var;
        j2 b2 = getItem(i);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(b2.j(), viewGroup, false);
            i2Var = new i2();
            i2Var.a = (TextView) view.findViewById(16908308);
            i2Var.f3321b = (TextView) view.findViewById(16908309);
            i2Var.c = (ImageView) view.findViewById(R.id.imageView);
            i2Var.d = (ImageView) view.findViewById(R.id.detailImageView);
            view.setTag(i2Var);
            view.setOnClickListener(this);
            view.setBackground(a(view));
        } else {
            i2Var = (i2) view.getTag();
        }
        i2Var.a(i);
        i2Var.a(b2);
        view.setEnabled(b2.o());
        return view;
    }

    public int getViewTypeCount() {
        return j2.n();
    }

    public boolean isEnabled(int i) {
        return getItem(i).o();
    }

    public void notifyDataSetChanged() {
        int i;
        this.f3341b = new ArrayList();
        int b2 = b();
        this.c = new HashMap(b2);
        j2 a2 = a();
        if (a2 != null) {
            this.f3341b.add(a2);
            i = 1;
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < b2; i2++) {
            int d2 = d(i2);
            if (d2 != 0) {
                this.f3341b.add(e(i2));
                this.f3341b.addAll(c(i2));
                this.c.put(Integer.valueOf(i2), Integer.valueOf(i));
                i = d2 + 1 + i;
            }
        }
        this.f3341b.add(new j4(""));
        super.notifyDataSetChanged();
    }

    public void onClick(View view) {
        i2 i2Var = (i2) view.getTag();
        j2 b2 = i2Var.b();
        d2 a2 = a(i2Var.a());
        a aVar = this.d;
        if (aVar != null && a2 != null) {
            aVar.a(a2, b2);
        }
    }

    public void a(a aVar) {
        this.d = aVar;
    }

    private d2 a(int i) {
        for (int i2 = 0; i2 < b(); i2++) {
            Integer num = (Integer) this.c.get(Integer.valueOf(i2));
            if (num != null) {
                if (i <= num.intValue() + d(i2)) {
                    return new d2(i2, i - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    private Drawable a(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i0.a(R.color.applovin_sdk_highlightListItemColor, this.a));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }
}
