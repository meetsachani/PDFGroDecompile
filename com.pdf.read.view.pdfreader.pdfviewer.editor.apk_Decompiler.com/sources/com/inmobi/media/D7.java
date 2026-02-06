package com.inmobi.media;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class D7 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4341b;
    public final String c;
    public final E7 d;
    public Object e;
    public boolean f;
    public String g;
    public String h;
    public boolean i;
    public byte j;
    public byte k;
    public byte l;
    public byte m;
    public int n;
    public int o;
    public String p;
    public String q;
    public H7 r;
    public final ArrayList s;
    public final HashMap t;
    public Object u;
    public int v;
    public D7 w;

    public D7(String str, String str2, String str3, E7 e7, List list) {
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(str3, "assetType");
        C8255OooO0o0.OooOOO0(e7, "assetStyle");
        C8255OooO0o0.OooOOO0(list, "trackers");
        this.a = str;
        this.f4341b = str2;
        this.c = str3;
        this.d = e7;
        this.g = "NO_ACTION";
        this.h = "";
        this.m = 2;
        this.n = -1;
        this.p = "";
        this.q = "";
        ArrayList arrayList = new ArrayList();
        this.s = arrayList;
        this.t = new HashMap();
        arrayList.addAll(list);
    }

    public static void a(C6033u8 u8Var, HashMap hashMap, C5902l7 l7Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(u8Var, "tracker");
        C6027u2.a.a(C5964p9.a(u8Var.d, hashMap), u8Var.c, true, l7Var, V9.f4431b, f5Var);
    }

    public static void d(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
    }

    public final void b(byte b2) {
        this.m = b2;
    }

    public final void c(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
    }

    public final void b(int i2) {
        this.n = i2;
    }

    public final void b(String str) {
        String str2;
        if (str != null) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            str2 = str.subSequence(i2, length + 1).toString();
        } else {
            str2 = null;
        }
        this.p = str2;
    }

    public final void a(byte b2) {
        this.j = b2;
    }

    public final void a(int i2) {
        this.o = i2;
    }

    public final void a(H7 h7) {
        this.r = h7;
    }

    public final HashMap a() {
        return this.t;
    }

    public final void a(String str, HashMap hashMap, C5902l7 l7Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "eventType");
        Iterator it2 = this.s.iterator();
        while (it2.hasNext()) {
            C6033u8 u8Var = (C6033u8) it2.next();
            if (str.equals(u8Var.f4576b)) {
                a(u8Var, hashMap, l7Var, f5Var);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D7(String str, String str2, String str3, E7 e7, int i2) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "root" : str2, (i2 & 4) != 0 ? "CONTAINER" : str3, (i2 & 8) != 0 ? new E7() : e7, (List) new LinkedList());
    }

    public final void a(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        this.q = str.subSequence(i2, length + 1).toString();
    }
}
