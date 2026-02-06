package com.inmobi.media;

import android.content.ComponentName;
import android.net.Uri;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.o3  reason: case insensitive filesystem */
public final class C5943o3 extends C1651OooO {
    public final /* synthetic */ C5973q3 a;

    public C5943o3(C5973q3 q3Var) {
        this.a = q3Var;
    }

    public final void onBindingDied(ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        this.a.a = null;
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, C1653OooO0O0 oooO0O0) {
        C1656OooO0o oooO0o;
        C8255OooO0o0.OooOOO0(componentName, "name");
        C8255OooO0o0.OooOOO0(oooO0O0, "client");
        C5973q3 q3Var = this.a;
        q3Var.a = oooO0O0;
        C5837h2 h2Var = q3Var.c;
        if (h2Var != null) {
            Uri parse = Uri.parse(h2Var.a);
            C8255OooO0o0.OooOO0o(parse, "parse(...)");
            C5822g2 g2Var = h2Var.f4505b;
            C1662OooOO0o oooOO0o = null;
            if (g2Var != null) {
                try {
                    oooO0o = h2Var.a(g2Var);
                } catch (Error unused) {
                    C5973q3 q3Var2 = h2Var.g;
                    C1653OooO0O0 oooO0O02 = q3Var2.a;
                    if (oooO0O02 != null) {
                        oooOO0o = oooO0O02.eyd3OXAZgV(new C5958p3(q3Var2));
                    }
                    oooO0o = new C1656OooO0o(oooOO0o);
                    oooO0o.OooO(true);
                }
            } else {
                C5973q3 q3Var3 = h2Var.g;
                C1653OooO0O0 oooO0O03 = q3Var3.a;
                if (oooO0O03 != null) {
                    oooOO0o = oooO0O03.eyd3OXAZgV(new C5958p3(q3Var3));
                }
                oooO0o = new C1656OooO0o(oooOO0o);
                oooO0o.OooO(true);
            }
            C5928n3.a(h2Var.h, oooO0o.HISPj7KHQ7(), parse, h2Var.c, h2Var.e, h2Var.d, h2Var.f);
        }
    }

    public final void onNullBinding(ComponentName componentName) {
        C5973q3 q3Var = this.a;
        q3Var.a = null;
        C5837h2 h2Var = q3Var.c;
        if (h2Var != null) {
            C6017t6 t6Var = h2Var.e;
            if (t6Var != null) {
                t6Var.g = "IN_NATIVE";
            }
            C5762c2 c2Var = h2Var.c;
            if (c2Var != null) {
                c2Var.a(C5841h6.LPBrowserOpenFailed, t6Var, (Integer) 8009);
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        this.a.a = null;
    }
}
