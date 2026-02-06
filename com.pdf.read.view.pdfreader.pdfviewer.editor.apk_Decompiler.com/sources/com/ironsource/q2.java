package com.ironsource;

import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class q2 extends h {
    @NotNull
    private final Map<String, j0> e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q2(@NotNull List<? extends NetworkSettings> list, int i) {
        super(list, i);
        C8255OooO0o0.OooOOO0(list, "providers");
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62 < 16 ? 16 : Wja3o2vx62);
        for (NetworkSettings providerName : list) {
            Pair pair = new Pair(providerName.getProviderName(), new j0(i));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.e = linkedHashMap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r2 = r2.d();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String a(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "instanceName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.util.Map<java.lang.String, com.ironsource.j0> r0 = r1.e
            java.lang.Object r2 = r0.get(r2)
            com.ironsource.j0 r2 = (com.ironsource.j0) r2
            if (r2 == 0) goto L_0x0015
            java.lang.String r2 = r2.d()
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            java.lang.String r2 = ""
        L_0x0017:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.q2.a(java.lang.String):java.lang.String");
    }

    public final void a(@NotNull jx jxVar) {
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
        List<z> b2 = jxVar.b();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(b2, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (z zVar : b2) {
            Pair pair = new Pair(zVar.o(), zVar.r());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        a((Map<String, h0>) linkedHashMap);
    }

    private final void a(Map<String, h0> map) {
        for (Map.Entry next : this.e.entrySet()) {
            ((j0) next.getValue()).a(map.get((String) next.getKey()));
        }
    }
}
