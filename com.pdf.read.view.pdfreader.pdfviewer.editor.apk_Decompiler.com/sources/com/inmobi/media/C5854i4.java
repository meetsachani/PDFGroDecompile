package com.inmobi.media;

import com.ironsource.ko;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.Pair;
import oOOO0O0O.o0oo0OOO.C6556Oooo0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.i4  reason: case insensitive filesystem */
public abstract class C5854i4 {
    public static final C8218SJowARcXwM a = HISPj7KHQ7.Wja3o2vx62(C5839h4.a);

    public static final void a(C5904l9 l9Var, C5824g4 g4Var, C5809f4 f4Var, int i, String str, int i2, long j, Kc kc, boolean z) {
        C5824g4 g4Var2 = g4Var;
        C5809f4 f4Var2 = f4Var;
        int i3 = i;
        C5904l9 l9Var2 = l9Var;
        C8255OooO0o0.OooOOO0(l9Var, "$request");
        C8255OooO0o0.OooOOO0(g4Var, "$listener");
        C8255OooO0o0.OooOOO0(f4Var, "$eventPayload");
        C5919m9 b2 = l9Var.b();
        C5764c4 c4Var = null;
        if (b2.b()) {
            boolean z2 = C5964p9.a;
            C5859i9 i9Var = b2.c;
            if (i9Var != null) {
                c4Var = i9Var.a;
            }
            if (C5964p9.a && (c4Var == C5764c4.q || c4Var == C5764c4.p || c4Var == C5764c4.o || c4Var == C5764c4.n || c4Var == C5764c4.r)) {
                g4Var.a(f4Var, false);
            } else if (i3 > 1) {
                b2.a();
                a(f4Var, str, i2, i3 - 1, j, kc, g4Var, z);
            } else {
                g4Var.a(f4Var, true);
            }
        } else {
            C8255OooO0o0.OooOO0o(g4Var2.d, "TAG");
            g4Var2.a.a(f4Var2.a);
            g4Var2.a.a(System.currentTimeMillis());
            if (g4Var2.c != null) {
                ArrayList arrayList = f4Var2.a;
                C8255OooO0o0.OooOOO0(arrayList, "eventIds");
                Integer num = C5937nc.c;
                if (num != null && arrayList.contains(Integer.valueOf(num.intValue()))) {
                    C5937nc.f4544b = 0;
                    C5796e6 e6Var = C5937nc.a;
                    if (e6Var != null) {
                        C5796e6.a(e6Var, "count", 0, false, 4, (Object) null);
                    }
                    C5937nc.c = null;
                }
            }
            g4Var2.e.set(false);
        }
    }

    public static void a(C5809f4 f4Var, String str, int i, int i2, long j, Kc kc, C5824g4 g4Var, boolean z) {
        long j2;
        long j3;
        C5809f4 f4Var2 = f4Var;
        int i3 = i;
        int i4 = i2;
        if (C5964p9.a(false) != null || !Kb.m()) {
            g4Var.a(f4Var, false);
            return;
        }
        C5904l9 l9Var = new C5904l9(ko.f4878b, str, kc, false, (C5810f5) null, (String) null, 104);
        HashMap cWbN6pumKk = kotlin.collections.HISPj7KHQ7.cWbN6pumKk(new Pair("payload", f4Var2.f4491b));
        HashMap hashMap = l9Var.k;
        if (hashMap != null) {
            hashMap.putAll(cWbN6pumKk);
        }
        int i5 = i3 - i4;
        if (i5 > 0) {
            l9Var.i.putAll(kotlin.collections.HISPj7KHQ7.cWbN6pumKk(new Pair("X-im-retry-count", String.valueOf(i5))));
        }
        l9Var.x = false;
        l9Var.t = false;
        l9Var.u = false;
        if (z) {
            if (i4 != i3) {
                j3 = ((long) Math.pow(2.0d, (double) i5)) * j;
            }
            j3 = 0;
        } else {
            if (i4 != i3) {
                j2 = j;
                Object value = a.getValue();
                C8255OooO0o0.OooOO0o(value, "getValue(...)");
                ((ScheduledExecutorService) value).schedule(new C6556Oooo0o(l9Var, g4Var, f4Var, i2, str, i, j, kc, z), j2, TimeUnit.SECONDS);
            }
            j3 = 0;
        }
        j2 = j3;
        Object value2 = a.getValue();
        C8255OooO0o0.OooOO0o(value2, "getValue(...)");
        ((ScheduledExecutorService) value2).schedule(new C6556Oooo0o(l9Var, g4Var, f4Var, i2, str, i, j, kc, z), j2, TimeUnit.SECONDS);
    }
}
