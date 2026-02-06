package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class t0 {
    @NotNull
    public static final a q = new a((C8263OyIbF7L6XB) null);
    public static final int r = -1;
    @NotNull
    private final IronSource.AD_UNIT a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f5228b;
    @Nullable
    private final List<NetworkSettings> c;
    @NotNull
    private final o5 d;
    private int e;
    private final int f;
    private boolean g;
    private final int h;
    private final int i;
    @NotNull
    private final m2 j;
    @NotNull
    private final g2 k;
    private final long l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private boolean p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public t0(@NotNull IronSource.AD_UNIT ad_unit, @Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull o5 o5Var, int i2, int i3, boolean z, int i4, int i5, @NotNull m2 m2Var, @NotNull g2 g2Var, long j2, boolean z2, boolean z3, boolean z4, boolean z5) {
        m2 m2Var2 = m2Var;
        g2 g2Var2 = g2Var;
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        C8255OooO0o0.OooOOO0(o5Var, "auctionSettings");
        C8255OooO0o0.OooOOO0(m2Var2, "loadingData");
        C8255OooO0o0.OooOOO0(g2Var2, "interactionData");
        this.a = ad_unit;
        this.f5228b = str;
        this.c = list;
        this.d = o5Var;
        this.e = i2;
        this.f = i3;
        this.g = z;
        this.h = i4;
        this.i = i5;
        this.j = m2Var2;
        this.k = g2Var2;
        this.l = j2;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
    }

    public final int a() {
        return this.i;
    }

    @NotNull
    public final IronSource.AD_UNIT b() {
        return this.a;
    }

    public final boolean c() {
        return this.g;
    }

    @NotNull
    public final o5 d() {
        return this.d;
    }

    public final long e() {
        return this.l;
    }

    public final int f() {
        return this.h;
    }

    @NotNull
    public final g2 g() {
        return this.k;
    }

    @NotNull
    public final m2 h() {
        return this.j;
    }

    public final int i() {
        return this.e;
    }

    @Nullable
    public List<NetworkSettings> j() {
        return this.c;
    }

    public final boolean k() {
        return this.m;
    }

    public final boolean l() {
        return this.o;
    }

    public final boolean m() {
        return this.p;
    }

    public final int n() {
        return this.f;
    }

    @Nullable
    public String o() {
        return this.f5228b;
    }

    public final boolean p() {
        return this.n;
    }

    public final boolean q() {
        return this.d.g() > 0;
    }

    @NotNull
    public final String r() {
        return String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", new Object[]{d.x, Integer.valueOf(this.e), d.y, Boolean.valueOf(this.g), d.z, Boolean.valueOf(this.p)});
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0(IronSource.AD_UNIT ad_unit, String str, List list, o5 o5Var, int i2, int i3, boolean z, int i4, int i5, m2 m2Var, g2 g2Var, long j2, boolean z2, boolean z3, boolean z4, boolean z5, int i6, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ad_unit, str, list, o5Var, i2, i3, z, i4, i5, m2Var, g2Var, j2, z2, z3, z4, (i6 & 32768) != 0 ? false : z5);
    }

    @Nullable
    public final NetworkSettings a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "instanceName");
        List<NetworkSettings> j2 = j();
        T t = null;
        if (j2 == null) {
            return null;
        }
        Iterator<T> it2 = j2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            T next = it2.next();
            if (((NetworkSettings) next).getProviderInstanceName().equals(str)) {
                t = next;
                break;
            }
        }
        return (NetworkSettings) t;
    }

    public final void b(boolean z) {
        this.p = z;
    }

    public final void a(int i2) {
        this.e = i2;
    }

    public final void a(boolean z) {
        this.g = z;
    }
}
