package com.ironsource;

import com.ironsource.b8;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import oOOO0O0O.o0oo0OoO.C6590OooOO0o;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class p4 {
    /* access modifiers changed from: private */
    @NotNull
    public final u2 a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final u1 f5052b;
    @NotNull
    private final Map<String, g0> c = a();
    @NotNull
    private final e5 d;
    @NotNull
    private final List<y7> e;
    private final boolean f;

    public static final class a extends ks {
        final /* synthetic */ b8 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p4 f5053b;
        final /* synthetic */ b8.b c;

        public a(b8 b8Var, p4 p4Var, b8.b bVar) {
            this.a = b8Var;
            this.f5053b = p4Var;
            this.c = bVar;
        }

        public void a() {
            this.a.a(this.f5053b.e(), this.c, this.f5053b.f5052b.f(), TimeUnit.MILLISECONDS);
        }
    }

    public static final class b implements z7 {
        final /* synthetic */ p4 a;

        public b(p4 p4Var) {
            this.a = p4Var;
        }

        public void a(@Nullable NetworkSettings networkSettings) {
            AdapterBaseInterface adapterBaseInterface;
            if (this.a.h()) {
                adapterBaseInterface = null;
                BaseAdAdapter a2 = this.a.b(networkSettings != null ? networkSettings.getProviderName() : null);
                if (a2 != null) {
                    adapterBaseInterface = a2.getNetworkAdapter();
                }
            } else {
                adapterBaseInterface = this.a.a(networkSettings);
            }
            if (adapterBaseInterface != null) {
                this.a.a.e().g().a((Map<String, Object>) this.a.a(networkSettings, adapterBaseInterface));
            }
        }

        public void a(@Nullable String str) {
            this.a.a.e().h().g(str);
        }
    }

    public static final class c implements b8.b {
        final /* synthetic */ p4 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f5054b;

        public c(p4 p4Var, d dVar) {
            this.a = p4Var;
            this.f5054b = dVar;
        }

        /* access modifiers changed from: private */
        public static final void a(p4 p4Var, long j, List list, List list2, d dVar) {
            C8255OooO0o0.OooOOO0(p4Var, "this$0");
            C8255OooO0o0.OooOOO0(list, "$biddingDataList");
            C8255OooO0o0.OooOOO0(list2, "$reachedTimeout");
            C8255OooO0o0.OooOOO0(dVar, "$biddingDataListener");
            p4Var.a(j, list, list2, dVar);
        }

        public void onFailure(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "error");
            this.a.a.a((Runnable) new C6610SJowARcXwM(this.a, 5, str, this.f5054b));
        }

        /* access modifiers changed from: private */
        public static final void a(p4 p4Var, String str, d dVar) {
            C8255OooO0o0.OooOOO0(p4Var, "this$0");
            C8255OooO0o0.OooOOO0(str, "$error");
            C8255OooO0o0.OooOOO0(dVar, "$biddingDataListener");
            p4Var.a.e().g().a(str);
            dVar.a(p4Var, str);
        }

        public void a(@NotNull List<? extends c8> list, long j, @NotNull List<String> list2) {
            C8255OooO0o0.OooOOO0(list, "biddingDataList");
            C8255OooO0o0.OooOOO0(list2, "reachedTimeout");
            this.a.a.a((Runnable) new C6590OooOO0o(this.a, j, list, list2, this.f5054b));
        }
    }

    public interface d {
        void a(@NotNull p4 p4Var);

        void a(@NotNull p4 p4Var, @NotNull String str);
    }

    public p4(@NotNull u2 u2Var, @NotNull u1 u1Var) {
        StringBuilder sb;
        String str;
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.a = u2Var;
        this.f5052b = u1Var;
        this.d = new e5(u1Var);
        this.e = new ArrayList();
        this.f = u1Var.e().q();
        b b2 = b();
        jv g = u1Var.b().g();
        for (NetworkSettings next : u1Var.m()) {
            if (g == null || g.a(next, this.f5052b.b().a())) {
                AdData a2 = this.f5052b.a(next);
                if (next.isBidder(this.f5052b.b().a())) {
                    Object b3 = this.f ? b(next.getProviderName()) : a(next);
                    if (b3 instanceof a8) {
                        this.e.add(new y7(next.getInstanceType(this.f5052b.b().a()), next.getProviderInstanceName(), a2, (a8) b3, b2, next));
                    } else {
                        if (b3 == null) {
                            sb = new StringBuilder("prepareAuctionCandidates - could not load network adapter ");
                            str = next.getProviderName();
                        } else {
                            sb = new StringBuilder("network adapter ");
                            sb.append(next.getProviderName());
                            str = " does not implementing BiddingDataInterface";
                        }
                        sb.append(str);
                        this.a.e().h().g(sb.toString());
                    }
                } else {
                    this.d.a(next);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final AdapterBaseInterface a(NetworkSettings networkSettings) {
        return com.ironsource.mediationsdk.c.b().b(networkSettings, this.f5052b.b().a(), this.f5052b.b().b());
    }

    private final b8.b b(d dVar) {
        return new c(this, dVar);
    }

    @NotNull
    public final Map<String, g0> c() {
        return this.c;
    }

    @NotNull
    public final e5 d() {
        return this.d;
    }

    @NotNull
    public final List<y7> e() {
        return this.e;
    }

    public final boolean f() {
        return !this.e.isEmpty();
    }

    public final boolean g() {
        return this.d.d();
    }

    public final boolean h() {
        return this.f;
    }

    /* access modifiers changed from: private */
    public final BaseAdAdapter<?, ?> b(String str) {
        g0 g0Var = this.c.get(str);
        if (g0Var != null) {
            return g0Var.b();
        }
        return null;
    }

    private final b b() {
        return new b(this);
    }

    private final Map<String, g0> a() {
        List<NetworkSettings> m = this.f5052b.m();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(m, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (NetworkSettings g0Var : m) {
            g0 g0Var2 = new g0(this.a, this.f5052b, g0Var);
            Pair pair = new Pair(g0Var2.c(), g0Var2);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: private */
    public final Map<String, Object> a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        String str;
        HashMap hashMap = new HashMap();
        String str2 = null;
        if (networkSettings != null) {
            try {
                str = networkSettings.getProviderDefaultInstance();
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                StringBuilder sb = new StringBuilder("getProviderEventData ");
                if (networkSettings != null) {
                    str2 = networkSettings.getProviderDefaultInstance();
                }
                sb.append(str2);
                logger.logException(ironSourceTag, sb.toString(), e2);
            }
        } else {
            str = null;
        }
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, str);
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getAdapterVersion() : null);
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getNetworkSDKVersion() : null);
        hashMap.put("spId", networkSettings != null ? networkSettings.getSubProviderId() : null);
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        hashMap.put("instanceType", networkSettings != null ? Integer.valueOf(networkSettings.getInstanceType(this.f5052b.b().a())) : null);
        return hashMap;
    }

    private final Map<String, Object> a(String str) {
        AdapterBaseInterface adapterBaseInterface;
        NetworkSettings a2 = this.f5052b.a(str);
        if (this.f) {
            BaseAdAdapter b2 = b(str);
            adapterBaseInterface = b2 != null ? b2.getNetworkAdapter() : null;
        } else {
            adapterBaseInterface = a(a2);
        }
        return a(a2, adapterBaseInterface);
    }

    /* access modifiers changed from: private */
    public final void a(long j, List<? extends c8> list, List<String> list2, d dVar) {
        this.a.e().g().a(j);
        for (c8 c8Var : list) {
            String c2 = c8Var.c();
            C8255OooO0o0.OooOO0o(c2, "biddingResponse.instanceName");
            Map<String, Object> a2 = a(c2);
            if (c8Var.a() != null) {
                this.d.a(c8Var);
                this.a.e().g().a(a2, c8Var.e());
            } else {
                this.a.e().g().a(a2, c8Var.e(), c8Var.b());
            }
        }
        for (String a3 : list2) {
            this.a.e().g().b(a(a3), j);
        }
        dVar.a(this);
    }

    public final void a(@NotNull d dVar) {
        C8255OooO0o0.OooOOO0(dVar, "biddingDataListener");
        b8 b8Var = new b8();
        b8.b b2 = b(dVar);
        this.a.e().g().a();
        this.a.c(new a(b8Var, this, b2));
    }
}
