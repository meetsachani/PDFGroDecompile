package com.ironsource;

import com.ironsource.av;
import com.ironsource.c2;
import com.ironsource.d9;
import com.ironsource.i7;
import com.ironsource.lifecycle.b;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.vd;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class m1 extends xm {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final IronSource.AD_UNIT f4906b;
    @NotNull
    private final av.b c;
    @NotNull
    private final bc d;
    @NotNull
    private final ei e = on.s.d().t();
    private final long f = TimeUnit.HOURS.toMillis(1);

    public static final class a {
        @NotNull
        public static final a a = new a();

        private a() {
        }

        @NotNull
        public static final m1 a(@NotNull IronSource.AD_UNIT ad_unit, @NotNull c2.b bVar) {
            C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
            C8255OooO0o0.OooOOO0(bVar, "level");
            return new m1(ad_unit, bVar);
        }
    }

    public m1(@NotNull m1 m1Var, @NotNull c2.b bVar) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(bVar, "level");
        IronSource.AD_UNIT ad_unit = m1Var.f4906b;
        this.f4906b = ad_unit;
        this.c = m1Var.c;
        this.d = new bc(ad_unit, bVar, m1Var.d.c(), (u7) null, 8, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final ISBannerSize a(@NotNull LevelPlayAdSize levelPlayAdSize) {
        C8255OooO0o0.OooOOO0(levelPlayAdSize, d9.h.O);
        return new j1().b(levelPlayAdSize);
    }

    public final long b(@NotNull LevelPlay.AdFormat adFormat) {
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        fm a2 = this.e.a();
        return a2 != null ? a2.b(adFormat) : this.f;
    }

    @NotNull
    public final String c() {
        return a(this, (String) null, (String) null, 3, (Object) null);
    }

    @NotNull
    public final IronSource.AD_UNIT d() {
        return this.f4906b;
    }

    @NotNull
    public final bc e() {
        return this.d;
    }

    public final int f() {
        return on.s.d().k().a(this.f4906b);
    }

    public final boolean g() {
        return on.s.d().t().c();
    }

    public m1(@NotNull IronSource.AD_UNIT ad_unit, @NotNull c2.b bVar) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        C8255OooO0o0.OooOOO0(bVar, "level");
        this.f4906b = ad_unit;
        this.d = new bc(ad_unit, bVar, (List) null, (u7) null, 12, (C8263OyIbF7L6XB) null);
        av.b a2 = av.a(ad_unit);
        C8255OooO0o0.OooOO0o(a2, "createLogFactory(adFormat)");
        this.c = a2;
    }

    @Nullable
    public final Placement a(@NotNull LevelPlay.AdFormat adFormat, @Nullable String str) {
        fm a2;
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        if (str == null || (a2 = this.e.a()) == null) {
            return null;
        }
        return a2.c(adFormat, str);
    }

    @NotNull
    public final i7.b b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        fm a2 = this.e.a();
        if (a2 != null) {
            return a2.a(str);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @NotNull
    public final String c(@Nullable String str) {
        return a(this, str, (String) null, 2, (Object) null);
    }

    @NotNull
    public final Placement d(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        fm a2 = this.e.a();
        if (a2 != null) {
            Placement c2 = a2.c(LevelPlay.AdFormat.NATIVE_AD, str);
            if (c2 != null) {
                return c2;
            }
            throw new IllegalStateException("Error getting sdk configurations");
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @NotNull
    public final Placement a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        fm a2 = this.e.a();
        if (a2 != null) {
            Placement c2 = a2.c(LevelPlay.AdFormat.BANNER, str);
            if (c2 != null) {
                return c2;
            }
            throw new IllegalStateException("Error getting placement");
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @NotNull
    public final b b() {
        b d2 = b.d();
        C8255OooO0o0.OooOO0o(d2, "getInstance()");
        return d2;
    }

    public static /* synthetic */ String a(m1 m1Var, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return m1Var.a(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
    }

    @NotNull
    public final vd.a b(@NotNull LevelPlay.AdFormat adFormat, @NotNull String str) {
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        fm a2 = this.e.a();
        if (a2 != null) {
            return a2.b(adFormat, str);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @NotNull
    public final String a(@Nullable String str, @Nullable String str2) {
        String a2 = this.c.a(str, str2);
        C8255OooO0o0.OooOO0o(a2, "logFactory.createLogMessage(message, suffix)");
        return a2;
    }

    public final void a(@NotNull Map<String, Object> map, @NotNull ISBannerSize iSBannerSize) {
        C8255OooO0o0.OooOOO0(map, "data");
        C8255OooO0o0.OooOOO0(iSBannerSize, "size");
        l.a(map, iSBannerSize);
    }
}
