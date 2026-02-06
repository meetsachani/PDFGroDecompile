package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class c8 {
    public static final c8 f = new c8();
    private final c8 a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3291b;
    private final Map c;
    protected String d;
    protected final List e;

    public c8(String str, Map map, c8 c8Var) {
        this.a = c8Var;
        this.f3291b = str;
        this.c = Collections.unmodifiableMap(map);
        this.e = new ArrayList();
    }

    public Map a() {
        return this.c;
    }

    public List b() {
        return Collections.unmodifiableList(this.e);
    }

    public String c() {
        return this.f3291b;
    }

    public String d() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmlNode{elementName='");
        sb.append(this.f3291b);
        sb.append("', text='");
        sb.append(this.d);
        sb.append("', attributes=");
        return C3038OoooO.OooO0oO(sb, this.c, '}');
    }

    public List a(String str) {
        if (str != null) {
            ArrayList arrayList = new ArrayList(this.e.size());
            for (c8 c8Var : this.e) {
                if (str.equalsIgnoreCase(c8Var.c())) {
                    arrayList.add(c8Var);
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("No name specified.");
    }

    public c8 b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        } else if (this.e.size() <= 0) {
            return null;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this);
            while (!arrayList.isEmpty()) {
                c8 c8Var = (c8) arrayList.get(0);
                arrayList.remove(0);
                if (str.equalsIgnoreCase(c8Var.c())) {
                    return c8Var;
                }
                arrayList.addAll(c8Var.b());
            }
            return null;
        }
    }

    public c8 c(String str) {
        if (str != null) {
            for (c8 c8Var : this.e) {
                if (str.equalsIgnoreCase(c8Var.c())) {
                    return c8Var;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("No name specified.");
    }

    private c8() {
        this.a = null;
        this.f3291b = "";
        this.c = Collections.emptyMap();
        this.d = "";
        this.e = Collections.emptyList();
    }
}
