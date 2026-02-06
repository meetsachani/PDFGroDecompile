package com.ironsource;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

public final class fc {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4757b;
    private String c;
    private dg d;
    private boolean e = false;
    private ArrayList<Pair<String, String>> f;

    public static class a {
        /* access modifiers changed from: private */
        public String a = "";
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f4758b = false;
        /* access modifiers changed from: private */
        public String c = ko.f4878b;
        /* access modifiers changed from: private */
        public dg d;
        /* access modifiers changed from: private */
        public boolean e = false;
        /* access modifiers changed from: private */
        public ArrayList<Pair<String, String>> f = new ArrayList<>();

        public a(String str) {
            if (str != null && !str.isEmpty()) {
                this.a = str;
            }
        }

        public a a(Pair<String, String> pair) {
            this.f.add(pair);
            return this;
        }

        public a b() {
            this.c = ko.a;
            return this;
        }

        public a c() {
            this.c = ko.f4878b;
            return this;
        }

        public a a(dg dgVar) {
            this.d = dgVar;
            return this;
        }

        public a b(boolean z) {
            this.f4758b = z;
            return this;
        }

        public a a(List<Pair<String, String>> list) {
            this.f.addAll(list);
            return this;
        }

        public a a(boolean z) {
            this.e = z;
            return this;
        }

        public fc a() {
            return new fc(this);
        }
    }

    public fc(a aVar) {
        this.a = aVar.a;
        this.f4757b = aVar.f4758b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        if (aVar.f != null) {
            this.f = new ArrayList<>(aVar.f);
        }
    }

    public boolean a() {
        return this.f4757b;
    }

    public String b() {
        return this.a;
    }

    public dg c() {
        return this.d;
    }

    public ArrayList<Pair<String, String>> d() {
        return new ArrayList<>(this.f);
    }

    public String e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }
}
