package com.applovin.impl;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

public class i2 {
    public TextView a;

    /* renamed from: b  reason: collision with root package name */
    public TextView f3321b;
    public ImageView c;
    public ImageView d;
    private j2 e;
    private int f;

    public void a(int i) {
        this.f = i;
    }

    public j2 b() {
        return this.e;
    }

    public int a() {
        return this.f;
    }

    public void a(j2 j2Var) {
        this.e = j2Var;
        this.a.setText(j2Var.k());
        this.a.setTextColor(j2Var.l());
        if (this.f3321b != null) {
            if (!TextUtils.isEmpty(j2Var.f())) {
                this.f3321b.setTypeface((Typeface) null, 0);
                this.f3321b.setVisibility(0);
                this.f3321b.setText(j2Var.f());
                this.f3321b.setTextColor(j2Var.g());
                if (j2Var.p()) {
                    this.f3321b.setTypeface((Typeface) null, 1);
                }
            } else {
                this.f3321b.setVisibility(8);
            }
        }
        if (this.c != null) {
            if (j2Var.h() > 0) {
                this.c.setImageResource(j2Var.h());
                this.c.setColorFilter(j2Var.i());
                this.c.setVisibility(0);
            } else {
                this.c.setVisibility(8);
            }
        }
        if (this.d == null) {
            return;
        }
        if (j2Var.d() > 0) {
            this.d.setImageResource(j2Var.d());
            this.d.setColorFilter(j2Var.e());
            this.d.setVisibility(0);
            return;
        }
        this.d.setVisibility(8);
    }
}
