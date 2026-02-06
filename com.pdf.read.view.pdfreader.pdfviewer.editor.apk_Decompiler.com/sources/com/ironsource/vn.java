package com.ironsource;

import com.artifex.sonui.editor.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import kotlin.NotImplementedError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class vn extends m implements jo, k2, w1 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final yn f5300b;
    @NotNull
    private final m1 c;
    @NotNull
    private final fo d;
    private ho e;
    @NotNull
    private LevelPlayAdInfo f = o();

    public vn(@NotNull yn ynVar, @NotNull m1 m1Var, @NotNull fo foVar) {
        C8255OooO0o0.OooOOO0(ynVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(foVar, "nativeAdProperties");
        this.f5300b = ynVar;
        this.c = m1Var;
        this.d = foVar;
    }

    private final ho a(m1 m1Var, fo foVar) {
        IronLog.INTERNAL.verbose();
        return new ho(m1Var, io.y.a(foVar, n().a()), this);
    }

    private final LevelPlayAdInfo o() {
        String uuid = this.d.b().toString();
        C8255OooO0o0.OooOO0o(uuid, "nativeAdProperties.adId.toString()");
        String c2 = this.d.c();
        String ad_unit = this.d.a().toString();
        C8255OooO0o0.OooOO0o(ad_unit, "nativeAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(uuid, c2, ad_unit, (ImpressionData) null, (cn) null, (LevelPlayAdSize) null, (String) null, R.styleable.AppCompatTheme_windowNoTitle, (C8263OyIbF7L6XB) null);
    }

    public void b() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        LevelPlayAdInfo c2 = r1Var.c();
        if (c2 != null) {
            this.f = c2;
            this.f5300b.a(c2);
        }
    }

    public void h() {
        this.f5300b.b(this.f);
    }

    public final void p() {
        this.f = o();
        ho hoVar = this.e;
        if (hoVar != null) {
            hoVar.a(true);
        } else {
            C8255OooO0o0.Ooooo00("nativeAdUnit");
            throw null;
        }
    }

    public final void q() {
        ho a = a(this.c, this.d);
        this.e = a;
        if (a != null) {
            a.a((k2) this);
        } else {
            C8255OooO0o0.Ooooo00("nativeAdUnit");
            throw null;
        }
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.f5300b.onNativeAdLoadFailed(ironSourceError);
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    public final void a(@NotNull sn snVar) {
        C8255OooO0o0.OooOOO0(snVar, "nativeAdBinder");
        ho hoVar = this.e;
        if (hoVar != null) {
            hoVar.a((i0) new ao(snVar), (w1) this);
        } else {
            C8255OooO0o0.Ooooo00("nativeAdUnit");
            throw null;
        }
    }
}
