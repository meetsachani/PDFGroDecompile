package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class e5 {
    @NotNull
    private final u1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f4722b = new HashMap();
    @NotNull
    private final List<String> c = new ArrayList();
    @NotNull
    private final StringBuilder d = new StringBuilder();

    public e5(@NotNull u1 u1Var) {
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.a = u1Var;
    }

    @NotNull
    public final Map<String, Object> a() {
        return this.f4722b;
    }

    @NotNull
    public final List<String> b() {
        return this.c;
    }

    @NotNull
    public final StringBuilder c() {
        return this.d;
    }

    public final boolean d() {
        return (this.f4722b.isEmpty() ^ true) || (this.c.isEmpty() ^ true);
    }

    public final void a(@NotNull c8 c8Var) {
        C8255OooO0o0.OooOOO0(c8Var, "biddingResponse");
        String c2 = c8Var.c();
        C8255OooO0o0.OooOO0o(c2, "biddingResponse.instanceName");
        int d2 = c8Var.d();
        Map<String, Object> a2 = c8Var.a();
        C8255OooO0o0.OooOO0o(a2, "biddingResponse.biddingData");
        a(c2, d2, a2);
    }

    public final void a(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        List<String> list = this.c;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        C8255OooO0o0.OooOO0o(providerInstanceName, "providerSettings.providerInstanceName");
        list.add(providerInstanceName);
        StringBuilder sb = this.d;
        sb.append(networkSettings.getInstanceType(this.a.b().a()));
        sb.append(networkSettings.getProviderInstanceName());
        sb.append(",");
    }

    public final void a(@NotNull NetworkSettings networkSettings, @NotNull Map<String, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        C8255OooO0o0.OooOOO0(map, "biddingData");
        String providerInstanceName = networkSettings.getProviderInstanceName();
        C8255OooO0o0.OooOO0o(providerInstanceName, "providerSettings.providerInstanceName");
        a(providerInstanceName, networkSettings.getInstanceType(this.a.b().a()), map);
    }

    private final void a(String str, int i, Map<String, ? extends Object> map) {
        this.f4722b.put(str, map);
        StringBuilder sb = this.d;
        sb.append(i);
        sb.append(str);
        sb.append(",");
    }
}
