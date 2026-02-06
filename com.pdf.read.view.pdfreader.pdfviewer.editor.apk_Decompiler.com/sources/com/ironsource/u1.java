package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public abstract class u1 {
    @NotNull
    public static final a r = new a((C8263OyIbF7L6XB) null);
    public static final int s = -1;
    @NotNull
    private final e1 a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5267b;
    @Nullable
    private final String c;
    @NotNull
    private final List<NetworkSettings> d;
    @NotNull
    private final xk e;
    @NotNull
    private final o5 f;
    private int g;
    private final int h;
    private boolean i;
    private final int j;
    private final int k;
    @NotNull
    private final m2 l;
    private final long m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private boolean q;

    public static final class a {
        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
            r0 = r4.d();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final <AdFormatConfig, AdUnitData> AdUnitData a(@org.jetbrains.annotations.NotNull com.ironsource.e1 r3, @org.jetbrains.annotations.Nullable com.ironsource.fm r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.ironsource.u8, ? extends AdFormatConfig> r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super com.ironsource.t1, ? super AdFormatConfig, ? extends AdUnitData> r6) {
            /*
                r2 = this;
                java.lang.String r0 = "adProperties"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
                java.lang.String r0 = "getAdFormatConfig"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                java.lang.String r0 = "createAdUnitData"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
                if (r4 == 0) goto L_0x001c
                com.ironsource.qt r0 = r4.d()
                if (r0 == 0) goto L_0x001c
                com.ironsource.u8 r0 = r0.c()
                goto L_0x001d
            L_0x001c:
                r0 = 0
            L_0x001d:
                java.lang.Object r5 = r5.invoke(r0)
                if (r5 == 0) goto L_0x0071
                if (r4 == 0) goto L_0x0033
                com.unity3d.mediation.LevelPlay$AdFormat r0 = r3.e()
                java.lang.String r3 = r3.c()
                java.util.List r3 = r4.d(r0, r3)
                if (r3 != 0) goto L_0x0035
            L_0x0033:
                kotlin.collections.EmptyList r3 = kotlin.collections.EmptyList.INSTANCE
            L_0x0035:
                java.lang.String r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getUserIdForNetworks()
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 10
                int r1 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r3, r1)
                r0.<init>(r1)
                java.util.Iterator r3 = r3.iterator()
            L_0x004a:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L_0x005e
                java.lang.Object r1 = r3.next()
                com.ironsource.bp r1 = (com.ironsource.bp) r1
                com.ironsource.mediationsdk.model.NetworkSettings r1 = r1.f()
                r0.add(r1)
                goto L_0x004a
            L_0x005e:
                com.ironsource.xk r3 = com.ironsource.xk.b()
                java.lang.String r1 = "getInstance()"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r1)
                com.ironsource.t1 r1 = new com.ironsource.t1
                r1.<init>(r4, r0, r3)
                java.lang.Object r3 = r6.invoke(r1, r5)
                return r3
            L_0x0071:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Error getting "
                r5.<init>(r6)
                com.ironsource.mediationsdk.IronSource$AD_UNIT r3 = r3.a()
                r5.append(r3)
                java.lang.String r3 = " configurations"
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                r4.<init>(r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.u1.a.a(com.ironsource.e1, com.ironsource.fm, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2):java.lang.Object");
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public u1(@NotNull e1 e1Var, boolean z, @Nullable String str, @NotNull List<? extends NetworkSettings> list, @NotNull xk xkVar, @NotNull o5 o5Var, int i2, int i3, boolean z2, int i4, int i5, @NotNull m2 m2Var, long j2, boolean z3, boolean z4, boolean z5, boolean z6) {
        m2 m2Var2 = m2Var;
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        C8255OooO0o0.OooOOO0(list, "providerList");
        C8255OooO0o0.OooOOO0(xkVar, "publisherDataHolder");
        C8255OooO0o0.OooOOO0(o5Var, "auctionSettings");
        C8255OooO0o0.OooOOO0(m2Var2, "loadingData");
        this.a = e1Var;
        this.f5267b = z;
        this.c = str;
        this.d = list;
        this.e = xkVar;
        this.f = o5Var;
        this.g = i2;
        this.h = i3;
        this.i = z2;
        this.j = i4;
        this.k = i5;
        this.l = m2Var2;
        this.m = j2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        this.q = z6;
    }

    public final int a() {
        return this.k;
    }

    @NotNull
    public e1 b() {
        return this.a;
    }

    @NotNull
    public abstract JSONObject b(@NotNull NetworkSettings networkSettings);

    @NotNull
    public abstract String c();

    public final boolean d() {
        return this.i;
    }

    @NotNull
    public final o5 e() {
        return this.f;
    }

    public final long f() {
        return this.m;
    }

    public final int g() {
        return this.j;
    }

    public final int h() {
        return this.h;
    }

    @NotNull
    public final m2 i() {
        return this.l;
    }

    @NotNull
    public abstract String j();

    public final int k() {
        return this.g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r0.getPlacementName();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String l() {
        /*
            r1 = this;
            com.ironsource.e1 r0 = r1.b()
            com.ironsource.mediationsdk.model.Placement r0 = r0.f()
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getPlacementName()
            if (r0 != 0) goto L_0x0012
        L_0x0010:
            java.lang.String r0 = ""
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.u1.l():java.lang.String");
    }

    @NotNull
    public final List<NetworkSettings> m() {
        return this.d;
    }

    public final boolean n() {
        return this.n;
    }

    @NotNull
    public final xk o() {
        return this.e;
    }

    public final boolean p() {
        return this.p;
    }

    public final boolean q() {
        return this.q;
    }

    @Nullable
    public final String r() {
        return this.c;
    }

    public final boolean s() {
        return this.o;
    }

    public final boolean t() {
        return this.f.g() > 0;
    }

    public boolean u() {
        return this.f5267b;
    }

    @NotNull
    public final String v() {
        return String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", new Object[]{d.x, Integer.valueOf(this.g), d.y, Boolean.valueOf(this.i), d.z, Boolean.valueOf(this.q)});
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(e1 e1Var, boolean z, String str, List list, xk xkVar, o5 o5Var, int i2, int i3, boolean z2, int i4, int i5, m2 m2Var, long j2, boolean z3, boolean z4, boolean z5, boolean z6, int i6, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(e1Var, z, str, list, xkVar, o5Var, i2, i3, z2, i4, i5, m2Var, j2, z3, z4, z5, (i6 & 65536) != 0 ? false : z6);
    }

    @NotNull
    public AdData a(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(networkSettings), b().a(), this.c);
        C8255OooO0o0.OooOO0o(createAdDataForNetworkAdapter, "createAdDataForNetworkAd…perties.adFormat, userId)");
        return createAdDataForNetworkAdapter;
    }

    public final void b(boolean z) {
        this.q = z;
    }

    @Nullable
    public final NetworkSettings a(@NotNull String str) {
        T t;
        C8255OooO0o0.OooOOO0(str, "instanceName");
        Iterator<T> it2 = this.d.iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (((NetworkSettings) t).getProviderInstanceName().equals(str)) {
                break;
            }
        }
        return (NetworkSettings) t;
    }

    public final void a(int i2) {
        this.g = i2;
    }

    public final void a(boolean z) {
        this.i = z;
    }
}
