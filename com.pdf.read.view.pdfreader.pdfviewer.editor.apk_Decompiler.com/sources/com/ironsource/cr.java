package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;

public class cr {
    private final ArrayList<String> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f4675b = new ArrayList<>();
    private final ArrayList<String> c = new ArrayList<>();
    private final ArrayList<String> d = new ArrayList<>();

    public ArrayList<String> a() {
        return this.c;
    }

    public ArrayList<String> b() {
        return this.f4675b;
    }

    public ArrayList<String> c() {
        return this.d;
    }

    public ArrayList<String> d() {
        return this.a;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.c.add(str);
        }
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f4675b.add(str);
        }
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d.add(str);
        }
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.add(str);
        }
    }
}
