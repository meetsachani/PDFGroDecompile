package com.ironsource;

import android.text.TextUtils;
import java.util.HashSet;

public class d4 {
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private HashSet<String> f4684b = new HashSet<>();
    private String c;
    private String d;
    private boolean e = false;
    private int f;
    private boolean g = true;

    public int a() {
        return this.f;
    }

    public HashSet<String> b() {
        return this.f4684b;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.a;
    }

    public boolean g() {
        return this.g;
    }

    public void a(int i) {
        this.f = i;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f4684b.add(str);
        }
    }

    public void b(boolean z) {
        this.g = z;
    }

    public void c(boolean z) {
        this.e = z;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
