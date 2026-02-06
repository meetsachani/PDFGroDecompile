package com.ironsource;

import android.content.Context;
import com.ironsource.av;
import com.ironsource.c2;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.ISContainerParams;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.l;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class j1 extends xm {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final bc f4848b;
    @NotNull
    private final av.b c;
    @NotNull
    private final ei d = on.s.d().t();

    public j1() {
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.f4848b = new bc(ad_unit, c2.b.MEDIATION, (List) null, (u7) null, 12, (C8263OyIbF7L6XB) null);
        av.b a = av.a(ad_unit);
        C8255OooO0o0.OooOO0o(a, "createLogFactory(IronSource.AD_UNIT.BANNER)");
        this.c = a;
    }

    private final Float c() {
        fm a = this.d.a();
        Float valueOf = a != null ? Float.valueOf(a.i()) : null;
        if (valueOf != null) {
            return valueOf;
        }
        this.f4848b.h().f("MaxScreenSizePercentageForBannerHeight is null: Error getting sdk configurations");
        return null;
    }

    public final int a(int i) {
        return l.a(i);
    }

    @NotNull
    public final ISBannerSize b(@NotNull LevelPlayAdSize levelPlayAdSize) {
        C8255OooO0o0.OooOOO0(levelPlayAdSize, "size");
        boolean isAdaptive = levelPlayAdSize.isAdaptive();
        if (isAdaptive) {
            return a(levelPlayAdSize);
        }
        if (!isAdaptive) {
            return c(levelPlayAdSize);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean d() {
        return on.s.d().t().c();
    }

    private final ISBannerSize a(LevelPlayAdSize levelPlayAdSize) {
        LevelPlayAdSize fallbackAdSize$mediationsdk_release = levelPlayAdSize.getFallbackAdSize$mediationsdk_release();
        if (fallbackAdSize$mediationsdk_release == null) {
            fallbackAdSize$mediationsdk_release = LevelPlayAdSize.BANNER;
        }
        ISBannerSize b2 = b(fallbackAdSize$mediationsdk_release);
        b2.setAdaptive(true);
        b2.containerParams = new ISContainerParams(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        return b2;
    }

    private final ISBannerSize c(LevelPlayAdSize levelPlayAdSize) {
        if (C8255OooO0o0.OooO0o(levelPlayAdSize, LevelPlayAdSize.LARGE)) {
            return new ISBannerSize(l.f4958b, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        if (C8255OooO0o0.OooO0o(levelPlayAdSize, LevelPlayAdSize.MEDIUM_RECTANGLE)) {
            return new ISBannerSize(l.c, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        }
        if (C8255OooO0o0.OooO0o(levelPlayAdSize, LevelPlayAdSize.LEADERBOARD)) {
            return new ISBannerSize(l.e, 0, 0);
        }
        return levelPlayAdSize.equals(LevelPlayAdSize.Companion.createCustomSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight())) ? new ISBannerSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()) : new ISBannerSize(l.a, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
    }

    @Nullable
    public final Integer b(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Float c2 = c();
        if (c2 != null) {
            return Integer.valueOf(C8275HISPj7KHQ7.OoooOO0(c2.floatValue() * ((float) bb.a.a(context))));
        }
        return null;
    }

    public static /* synthetic */ String a(j1 j1Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return j1Var.a(str, str2);
    }

    @NotNull
    public final List<LevelPlayAdSize> b() {
        fm a = this.d.a();
        if (a != null) {
            return a.h();
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @NotNull
    public final String a(@Nullable String str, @Nullable String str2) {
        String a = this.c.a(str, str2);
        C8255OooO0o0.OooOO0o(a, "logFactory.createLogMessage(message, suffix)");
        return a;
    }
}
