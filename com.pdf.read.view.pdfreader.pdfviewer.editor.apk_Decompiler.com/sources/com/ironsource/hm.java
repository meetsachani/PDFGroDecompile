package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.c2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.h1;
import com.ironsource.hd;
import com.ironsource.m1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.UUID;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.o00ooOO.C3400OooOooo;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OoO.C6580OooO00o;
import oOOO0O0O.o0oo0OoO.C6581OooO0O0;
import oOOO0O0O.o0oo0OoO.C6608OyIbF7L6XB;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class hm implements gd {
    @NotNull
    public static final a n = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String o = "Fullscreen Ad Internal";
    @NotNull
    private final LevelPlay.AdFormat a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4820b;
    @NotNull
    private final b c;
    @NotNull
    private final m1 d;
    @NotNull
    private final fd e;
    @NotNull
    private final v1 f;
    @NotNull
    private final fg g;
    @NotNull
    private final s9 h;
    @NotNull
    private final C8218SJowARcXwM i;
    @Nullable
    private im j;
    @NotNull
    private final UUID k;
    @NotNull
    private pd l;
    @Nullable
    private ib m;

    public static final class a {
        private a() {
        }

        public final boolean a(@NotNull String str, @NotNull LevelPlay.AdFormat adFormat) {
            C8255OooO0o0.OooOOO0(str, uq.d);
            C8255OooO0o0.OooOOO0(adFormat, "adFormat");
            m1 a = m1.a.a(com.unity3d.mediation.a.a(adFormat), c2.b.MEDIATION);
            if (!a.g()) {
                a.e().a().a(str, "SDK is not initialized", false);
                return false;
            }
            n8 a2 = on.s.d().y().a(str, adFormat);
            boolean d = a2.d();
            a.e().a().a(str, a2.e(), d);
            return d;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public interface b {
        @Nullable
        Double getBidFloor();
    }

    public static final class c {
        @NotNull
        private final m1 a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final fd f4821b;
        @NotNull
        private final fg c;
        @NotNull
        private final s9 d;
        @NotNull
        private final tf e;
        @NotNull
        private final b f;

        public c(@NotNull m1 m1Var, @NotNull fd fdVar, @NotNull fg fgVar, @NotNull s9 s9Var, @NotNull tf tfVar, @NotNull b bVar) {
            C8255OooO0o0.OooOOO0(m1Var, "adTools");
            C8255OooO0o0.OooOOO0(fdVar, "adControllerFactory");
            C8255OooO0o0.OooOOO0(fgVar, IronSourceConstants.EVENTS_PROVIDER);
            C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
            C8255OooO0o0.OooOOO0(tfVar, "idFactory");
            C8255OooO0o0.OooOOO0(bVar, "config");
            this.a = m1Var;
            this.f4821b = fdVar;
            this.c = fgVar;
            this.d = s9Var;
            this.e = tfVar;
            this.f = bVar;
        }

        @NotNull
        public final fd a() {
            return this.f4821b;
        }

        @NotNull
        public final m1 b() {
            return this.a;
        }

        @NotNull
        public final b c() {
            return this.f;
        }

        @NotNull
        public final s9 d() {
            return this.d;
        }

        @NotNull
        public final tf e() {
            return this.e;
        }

        @NotNull
        public final fg f() {
            return this.c;
        }
    }

    public static final class d extends Lambda implements Function0<ed> {
        final /* synthetic */ hm a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(hm hmVar) {
            super(0);
            this.a = hmVar;
        }

        @NotNull
        /* renamed from: a */
        public final ed invoke() {
            return this.a.c();
        }
    }

    public static final class e implements rd {
        final /* synthetic */ hm a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e1 f4822b;

        public e(hm hmVar, e1 e1Var) {
            this.a = hmVar;
            this.f4822b = e1Var;
        }

        @NotNull
        public qd a(boolean z, @NotNull td tdVar) {
            C8255OooO0o0.OooOOO0(tdVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            u1 a2 = this.a.h().a(z, this.f4822b);
            return new qd(on.s.c(), new u2(this.a.g(), a2, c2.b.MEDIATION), a2, tdVar, (gx) null, (Function3) null, (zu) null, (s9) null, PsExtractor.VIDEO_STREAM_MASK, (C8263OyIbF7L6XB) null);
        }
    }

    public hm(@NotNull LevelPlay.AdFormat adFormat, @NotNull String str, @NotNull b bVar, @NotNull m1 m1Var, @NotNull fd fdVar, @NotNull v1 v1Var, @NotNull fg fgVar, @NotNull s9 s9Var, @NotNull tf tfVar) {
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(bVar, "config");
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(fdVar, "fullscreenAdControllerFactory");
        C8255OooO0o0.OooOOO0(v1Var, "adUnitDataFactory");
        C8255OooO0o0.OooOOO0(fgVar, "mediationServicesProvider");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        C8255OooO0o0.OooOOO0(tfVar, "idFactory");
        this.a = adFormat;
        this.f4820b = str;
        this.c = bVar;
        this.d = m1Var;
        this.e = fdVar;
        this.f = v1Var;
        this.g = fgVar;
        this.h = s9Var;
        this.i = HISPj7KHQ7.Wja3o2vx62(new d(this));
        UUID a2 = tfVar.a();
        this.k = a2;
        this.l = new hd(this, (hd.a) null, 2, (C8263OyIbF7L6XB) null);
        m1Var.e().a((b2) new n(com.unity3d.mediation.a.a(adFormat), a2, str));
        q();
    }

    /* access modifiers changed from: private */
    public final ed c() {
        e1 e1Var = new e1(com.unity3d.mediation.a.a(this.a), this.k, this.f4820b, (Placement) null, this.g.o().a(), this.c.getBidFloor(), 8, (C8263OyIbF7L6XB) null);
        e eVar = new e(this, e1Var);
        bc e2 = this.d.e();
        m1 m1Var = this.d;
        e2.a((b2) new a2(m1Var, e1Var, m1Var.b(this.a, this.f4820b).b().b()));
        return this.e.a(this, this.d, e1Var, eVar);
    }

    private final void q() {
        Double bidFloor = this.c.getBidFloor();
        if (bidFloor != null) {
            this.d.e().f().a(bidFloor.doubleValue());
        }
    }

    public void b() {
        this.d.d(new C6580OooO00o(this, 1));
    }

    @NotNull
    public final ed d() {
        return (ed) this.i.getValue();
    }

    @NotNull
    public final LevelPlay.AdFormat e() {
        return this.a;
    }

    @NotNull
    public final UUID f() {
        return this.k;
    }

    @NotNull
    public final m1 g() {
        return this.d;
    }

    @NotNull
    public final v1 h() {
        return this.f;
    }

    @NotNull
    public final String i() {
        return this.f4820b;
    }

    @NotNull
    public final b j() {
        return this.c;
    }

    @NotNull
    public final s9 k() {
        return this.h;
    }

    @Nullable
    public final im l() {
        return this.j;
    }

    @NotNull
    public final fg m() {
        return this.g;
    }

    public final boolean n() {
        h1 d2 = this.l.d();
        this.d.e().e().a(Boolean.valueOf(d2.a()), d2 instanceof h1.a ? ((h1.a) d2).c() : null);
        return d2.a();
    }

    public final void o() {
        this.m = new ib();
        this.d.d(new C6580OooO00o(this, 2));
    }

    public void onAdClicked() {
        this.d.d(new C6580OooO00o(this, 0));
    }

    public void onAdClosed() {
        this.d.d(new C6580OooO00o(this, 4));
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.d.d(new C6581OooO0O0(this, levelPlayAdInfo, 0));
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        this.d.d(new C6608OyIbF7L6XB(this, levelPlayAdError, 3));
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.d.d(new C6581OooO0O0(this, levelPlayAdInfo, 1));
    }

    public final void p() {
        a((pd) new md(this, this.h));
        d().o();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(LevelPlay.AdFormat adFormat, String str, b bVar, m1 m1Var, fd fdVar, v1 v1Var, fg fgVar, s9 s9Var, tf tfVar, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(adFormat, str, bVar, m1Var, fdVar, v1Var, (i2 & 64) != 0 ? on.s.d() : fgVar, s9Var, tfVar);
    }

    /* access modifiers changed from: private */
    public static final void b(hm hmVar) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        hmVar.d.e().f().a();
        hmVar.l.loadAd();
    }

    /* access modifiers changed from: private */
    public static final void c(hm hmVar) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        hmVar.l.onAdClicked();
    }

    /* access modifiers changed from: private */
    public static final void d(hm hmVar) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        hmVar.l.onAdClosed();
    }

    /* access modifiers changed from: private */
    public static final void e(hm hmVar) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        hmVar.l.b();
    }

    /* access modifiers changed from: private */
    public static final void f(hm hmVar) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        hmVar.l.a();
    }

    public void a() {
        this.d.d(new C6580OooO00o(this, 3));
    }

    /* access modifiers changed from: private */
    public static final void a(Activity activity, hm hmVar, String str) {
        C8255OooO0o0.OooOOO0(activity, "$activity");
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        ContextProvider.getInstance().updateActivity(activity);
        hmVar.d.e().h().d();
        hmVar.l.a(activity, str);
    }

    /* access modifiers changed from: private */
    public static final void b(hm hmVar, LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$error");
        hmVar.l.a(levelPlayAdError);
    }

    /* access modifiers changed from: private */
    public static final void c(hm hmVar, LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$error");
        hmVar.l.onAdLoadFailed(levelPlayAdError);
    }

    /* access modifiers changed from: private */
    public static final void b(hm hmVar, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        hmVar.l.onAdInfoChanged(levelPlayAdInfo);
    }

    /* access modifiers changed from: private */
    public static final void c(hm hmVar, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        hmVar.l.onAdLoaded(levelPlayAdInfo);
    }

    public final void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.d.d(new C6610SJowARcXwM(activity, 3, this, str));
    }

    public final void a(@NotNull hd.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "status");
        this.l = new hd(this, aVar);
    }

    /* access modifiers changed from: private */
    public static final void a(hm hmVar, long j2) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        hmVar.d.e().f().a(j2);
    }

    /* access modifiers changed from: private */
    public static final void a(hm hmVar, long j2, LevelPlayAdError levelPlayAdError) {
        String str;
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        xp f2 = hmVar.d.e().f();
        int errorCode = levelPlayAdError != null ? levelPlayAdError.getErrorCode() : 0;
        if (levelPlayAdError == null || (str = levelPlayAdError.getErrorMessage()) == null) {
            str = "";
        }
        f2.a(j2, errorCode, str);
    }

    /* access modifiers changed from: private */
    public static final void a(hm hmVar, LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$error");
        hmVar.d.e().h().a(levelPlayAdError);
    }

    public static /* synthetic */ void a(hm hmVar, LevelPlayAdError levelPlayAdError, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        hmVar.a(levelPlayAdError, j2);
    }

    /* access modifiers changed from: private */
    public static final void a(hm hmVar, LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$error");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        im imVar = hmVar.j;
        if (imVar != null) {
            imVar.onAdDisplayFailed(levelPlayAdError, levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(hm hmVar, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        im imVar = hmVar.j;
        if (imVar != null) {
            imVar.onAdLoaded(levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(hm hmVar, LevelPlayReward levelPlayReward) {
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayReward, "$reward");
        im imVar = hmVar.j;
        if (imVar != null) {
            imVar.onAdRewarded(levelPlayReward, hmVar.l.c());
        }
    }

    public final void a(@Nullable im imVar) {
        this.j = imVar;
    }

    public final void a(@NotNull pd pdVar) {
        C8255OooO0o0.OooOOO0(pdVar, "state");
        this.l = pdVar;
    }

    public void a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        this.d.d(new C6608OyIbF7L6XB(this, levelPlayAdError, 2));
    }

    public final void a(@Nullable LevelPlayAdError levelPlayAdError, long j2) {
        IronLog ironLog = IronLog.INTERNAL;
        m1 m1Var = this.d;
        ironLog.verbose(m1.a(m1Var, "onAdLoadFailed error: " + levelPlayAdError, (String) null, 2, (Object) null));
        this.d.d(new C3400OooOooo(this, j2, levelPlayAdError));
        this.d.e(new C6608OyIbF7L6XB(this, levelPlayAdError));
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayAdError levelPlayAdError, hm hmVar) {
        im imVar;
        C8255OooO0o0.OooOOO0(hmVar, "this$0");
        if (levelPlayAdError != null && (imVar = hmVar.j) != null) {
            imVar.onAdLoadFailed(levelPlayAdError);
        }
    }

    public final void a(@NotNull LevelPlayAdError levelPlayAdError, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        IronLog ironLog = IronLog.INTERNAL;
        m1 m1Var = this.d;
        ironLog.verbose(m1.a(m1Var, "onAdDisplayFailed error: " + levelPlayAdError + ", adInfo: " + levelPlayAdInfo, (String) null, 2, (Object) null));
        this.d.d(new C6608OyIbF7L6XB(this, levelPlayAdError, 0));
        this.d.e(new C6610SJowARcXwM(this, 2, levelPlayAdError, levelPlayAdInfo));
    }

    public final void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        IronLog ironLog = IronLog.INTERNAL;
        m1 m1Var = this.d;
        ironLog.verbose(m1.a(m1Var, "onAdLoaded adInfo: " + levelPlayAdInfo, (String) null, 2, (Object) null));
        this.d.d(new C2013OooO(this, ib.a(this.m), 5));
        this.d.e(new C6581OooO0O0(this, levelPlayAdInfo, 2));
    }

    public void a(@NotNull LevelPlayReward levelPlayReward) {
        C8255OooO0o0.OooOOO0(levelPlayReward, s.j);
        IronLog ironLog = IronLog.INTERNAL;
        m1 m1Var = this.d;
        ironLog.verbose(m1.a(m1Var, "onAdRewarded adInfo: " + this.l.c() + " reward: " + levelPlayReward, (String) null, 2, (Object) null));
        this.d.e(new C6530OooOO0o(29, (Object) this, (Object) levelPlayReward));
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "message");
        this.d.e().h().f("Fullscreen Ad Internal - ".concat(str));
    }
}
