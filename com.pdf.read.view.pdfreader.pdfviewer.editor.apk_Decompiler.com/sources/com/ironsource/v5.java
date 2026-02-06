package com.ironsource;

import com.artifex.sonui.editor.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class v5 extends m implements o6, l7 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m1 f5285b;
    @NotNull
    private final j6 c;
    @NotNull
    private final WeakReference<w5> d;
    @NotNull
    private LevelPlayAdInfo e = p();
    @NotNull
    private LevelPlayAdInfo f = p();
    @NotNull
    private final i7 g;

    public v5(@NotNull w5 w5Var, @NotNull m1 m1Var, @NotNull j6 j6Var, @NotNull w6 w6Var) {
        C8255OooO0o0.OooOOO0(w5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(j6Var, "bannerAdProperties");
        C8255OooO0o0.OooOOO0(w6Var, "bannerViewContainer");
        this.f5285b = m1Var;
        this.c = j6Var;
        this.d = new WeakReference<>(w5Var);
        this.g = i7.c.a(m1Var, w6Var, m1Var.b(j6Var.c()), j6Var, this, o());
    }

    private final l6 a(m1 m1Var, j6 j6Var, boolean z) {
        IronLog.INTERNAL.verbose();
        return new l6(m1Var, m6.z.a(j6Var, n().a(), z), this);
    }

    private final n6 o() {
        return new C4762BsUTWEAMAI(this, 18);
    }

    private final LevelPlayAdInfo p() {
        String uuid = this.c.b().toString();
        C8255OooO0o0.OooOO0o(uuid, "bannerAdProperties.adId.toString()");
        String c2 = this.c.c();
        String ad_unit = this.c.a().toString();
        C8255OooO0o0.OooOO0o(ad_unit, "bannerAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(uuid, c2, ad_unit, (ImpressionData) null, (cn) null, (LevelPlayAdSize) null, (String) null, R.styleable.AppCompatTheme_windowNoTitle, (C8263OyIbF7L6XB) null);
    }

    public final void c() {
        this.g.c();
    }

    public void d(@Nullable IronSourceError ironSourceError) {
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            LevelPlayAdInfo levelPlayAdInfo = this.e;
            String uuid = this.c.b().toString();
            C8255OooO0o0.OooOO0o(uuid, "bannerAdProperties.adId.toString()");
            w5Var.a(levelPlayAdInfo, new LevelPlayAdError(ironSourceError, uuid, this.c.c()));
        }
    }

    public final void e() {
        this.g.e();
    }

    public final void f() {
        this.g.f();
    }

    public final void g() {
        this.g.g();
    }

    public void h() {
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            w5Var.d(this.e);
        }
    }

    public /* bridge */ /* synthetic */ Unit j() {
        q();
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Unit k() {
        s();
        return Unit.INSTANCE;
    }

    public void l() {
        this.e = this.f;
        this.f = p();
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            w5Var.b(this.e);
        }
    }

    public /* bridge */ /* synthetic */ Unit m() {
        r();
        return Unit.INSTANCE;
    }

    public void q() {
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            w5Var.e(this.e);
        }
    }

    public void r() {
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            w5Var.c(this.e);
        }
    }

    public void s() {
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            w5Var.a(this.e);
        }
    }

    /* access modifiers changed from: private */
    public static final l6 a(v5 v5Var, boolean z) {
        C8255OooO0o0.OooOOO0(v5Var, "this$0");
        return v5Var.a(v5Var.f5285b, v5Var.c, z);
    }

    public void c(@Nullable IronSourceError ironSourceError) {
        w5 w5Var = this.d.get();
        if (w5Var != null) {
            String uuid = this.c.b().toString();
            C8255OooO0o0.OooOO0o(uuid, "bannerAdProperties.adId.toString()");
            w5Var.a(new LevelPlayAdError(ironSourceError, uuid, this.c.c()));
        }
    }

    public void a(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        LevelPlayAdInfo c2 = r1Var.c();
        if (c2 != null) {
            this.f = c2;
            w5 w5Var = this.d.get();
            if (w5Var != null) {
                w5Var.a(c2, false);
            }
        }
    }
}
