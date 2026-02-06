package com.ironsource;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.c2;
import com.ironsource.ei;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.hg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.p;
import com.ironsource.on;
import com.ironsource.sj;
import com.ironsource.vr;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayInitError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.segment.LevelPlaySegment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6601OooOo0O;
import oOOO0O0O.o0oo0OoO.C6602OooOo0o;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class wm {
    @NotNull
    public static final wm a = new wm();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final xm f5321b = new xm();
    private static final boolean c = false;

    public static final class a implements ts {
        final /* synthetic */ LevelPlayInitRequest a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f5322b;
        final /* synthetic */ ib c;
        final /* synthetic */ LevelPlayInitListener d;

        public a(LevelPlayInitRequest levelPlayInitRequest, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
            this.a = levelPlayInitRequest;
            this.f5322b = context;
            this.c = ibVar;
            this.d = levelPlayInitListener;
        }

        public void a(@NotNull ns nsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
            wm.f5321b.a((Runnable) new C6602OooOo0o(this.a, nsVar, this.f5322b, this.c, this.d, 0));
        }

        public void a(@NotNull ps psVar) {
            C8255OooO0o0.OooOOO0(psVar, "error");
            wm.f5321b.a((Runnable) new C6601OooOo0O(this.d, this.c, psVar, 0));
        }

        /* access modifiers changed from: private */
        public static final void a(LevelPlayInitListener levelPlayInitListener, ib ibVar, ps psVar) {
            C8255OooO0o0.OooOOO0(ibVar, "$initDuration");
            C8255OooO0o0.OooOOO0(psVar, "$error");
            wm.a.a(levelPlayInitListener, ibVar, psVar);
        }

        /* access modifiers changed from: private */
        public static final void a(LevelPlayInitRequest levelPlayInitRequest, ns nsVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
            C8255OooO0o0.OooOOO0(levelPlayInitRequest, "$initRequest");
            C8255OooO0o0.OooOOO0(nsVar, "$sdkConfig");
            C8255OooO0o0.OooOOO0(context, "$context");
            C8255OooO0o0.OooOOO0(ibVar, "$initDuration");
            wm.a.a(levelPlayInitRequest, nsVar, context, ibVar, levelPlayInitListener);
        }
    }

    public static final class b implements ts {
        final /* synthetic */ LevelPlayInitRequest a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f5323b;
        final /* synthetic */ ib c;
        final /* synthetic */ LevelPlayInitListener d;

        public b(LevelPlayInitRequest levelPlayInitRequest, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
            this.a = levelPlayInitRequest;
            this.f5323b = context;
            this.c = ibVar;
            this.d = levelPlayInitListener;
        }

        public void a(@NotNull ns nsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
            wm.f5321b.a((Runnable) new C6602OooOo0o(this.a, nsVar, this.f5323b, this.c, this.d, 1));
        }

        public void a(@NotNull ps psVar) {
            C8255OooO0o0.OooOOO0(psVar, "error");
            wm.f5321b.a((Runnable) new C6601OooOo0O(this.d, this.c, psVar, 1));
        }

        /* access modifiers changed from: private */
        public static final void a(LevelPlayInitListener levelPlayInitListener, ib ibVar, ps psVar) {
            C8255OooO0o0.OooOOO0(ibVar, "$initDuration");
            C8255OooO0o0.OooOOO0(psVar, "$error");
            wm.a.a(levelPlayInitListener, ibVar, psVar);
        }

        /* access modifiers changed from: private */
        public static final void a(LevelPlayInitRequest levelPlayInitRequest, ns nsVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
            C8255OooO0o0.OooOOO0(levelPlayInitRequest, "$initRequest");
            C8255OooO0o0.OooOOO0(nsVar, "$sdkConfig");
            C8255OooO0o0.OooOOO0(context, "$context");
            C8255OooO0o0.OooOOO0(ibVar, "$initDuration");
            wm.a.a(levelPlayInitRequest, nsVar, context, ibVar, levelPlayInitListener);
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ fm a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ib f5324b;
        final /* synthetic */ long c;
        final /* synthetic */ LevelPlayInitListener d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(fm fmVar, ib ibVar, long j, LevelPlayInitListener levelPlayInitListener) {
            super(0);
            this.a = fmVar;
            this.f5324b = ibVar;
            this.c = j;
            this.d = levelPlayInitListener;
        }

        public final void a() {
            wm.a.a(this.a, this.f5324b, this.c, this.d);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    private wm() {
    }

    private final IronSourceSegment a(LevelPlaySegment levelPlaySegment) {
        IronSourceSegment ironSourceSegment = new IronSourceSegment();
        ironSourceSegment.setLevel(levelPlaySegment.getLevel());
        ironSourceSegment.setIAPTotal(levelPlaySegment.getIapTotal());
        ironSourceSegment.setIsPaying(levelPlaySegment.isPaying());
        ironSourceSegment.setUserCreationDate(levelPlaySegment.getUserCreationDate());
        ironSourceSegment.setSegmentName(levelPlaySegment.getSegmentName());
        for (Pair pair : levelPlaySegment.getCustoms$mediationsdk_release()) {
            ironSourceSegment.setCustom((String) pair.getFirst(), (String) pair.getSecond());
        }
        return ironSourceSegment;
    }

    /* access modifiers changed from: private */
    public static final void b(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(levelPlayInitRequest, "$initRequest");
        a.c(context, levelPlayInitRequest, levelPlayInitListener);
    }

    private final void c(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlay.init() appkey: " + levelPlayInitRequest.getAppKey() + ", userId: " + levelPlayInitRequest.getUserId() + ", legacyAdFormats: " + levelPlayInitRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        ib ibVar = new ib();
        xm xmVar = f5321b;
        LevelPlay.AdFormat[] adFormatArr = (LevelPlay.AdFormat[]) levelPlayInitRequest.getLegacyAdFormats().toArray(new LevelPlay.AdFormat[0]);
        vs vsVar = new vs(levelPlayInitRequest.getAppKey(), levelPlayInitRequest.getUserId(), C8179OooO0oO.o00000(xmVar.a((LevelPlay.AdFormat[]) Arrays.copyOf(adFormatArr, adFormatArr.length))));
        vsVar.e().isEmpty();
        ct.a.a(context, vsVar, (ts) new a(levelPlayInitRequest, context, ibVar, levelPlayInitListener));
    }

    public final void b(@NotNull LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        C8255OooO0o0.OooOOO0(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        p.j().a((ImpressionDataListener) new jm(levelPlayImpressionDataListener));
    }

    private final void a(long j, Function0<Unit> function0) {
        if (on.s.d().t().c() || j <= 0) {
            function0.invoke();
        } else {
            f5321b.a(function0, j);
        }
    }

    public final void b(@NotNull LevelPlaySegment levelPlaySegment) {
        C8255OooO0o0.OooOOO0(levelPlaySegment, a4.i);
        p.j().a(a(levelPlaySegment));
    }

    public final void a(@NotNull Context context, @NotNull LevelPlayInitRequest levelPlayInitRequest, @Nullable LevelPlayInitListener levelPlayInitListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(levelPlayInitRequest, "initRequest");
        f5321b.d(new C6610SJowARcXwM(context, 7, levelPlayInitRequest, levelPlayInitListener));
    }

    /* access modifiers changed from: private */
    public final void a(fm fmVar, ib ibVar, long j, LevelPlayInitListener levelPlayInitListener) {
        on.s.a().E().d();
        long a2 = ib.a(ibVar);
        xm xmVar = f5321b;
        xmVar.a(a2, fmVar.f(), j);
        xmVar.e(new C6585OooO0o0(20, levelPlayInitListener, fmVar));
    }

    /* access modifiers changed from: private */
    public static final void a(ps psVar, LevelPlayInitListener levelPlayInitListener) {
        C8255OooO0o0.OooOOO0(psVar, "$error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayInitListener.LevelPlayInitError() error: " + psVar);
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitFailed(new LevelPlayInitError(psVar));
        }
    }

    public static /* synthetic */ void a(wm wmVar, Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener, int i, Object obj) {
        if ((i & 4) != 0) {
            levelPlayInitListener = null;
        }
        wmVar.a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayInitListener levelPlayInitListener, fm fmVar) {
        C8255OooO0o0.OooOOO0(fmVar, "$levelPlayConfig");
        IronLog.CALLBACK.info("LevelPlayInitListener.onInitSuccess()");
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitSuccess(new LevelPlayConfiguration(fmVar.j()));
        }
    }

    /* access modifiers changed from: private */
    public final void a(LevelPlayInitListener levelPlayInitListener, ib ibVar, ps psVar) {
        long a2 = ib.a(ibVar);
        xm xmVar = f5321b;
        xmVar.a(psVar, a2);
        xmVar.e(new C6585OooO0o0(19, psVar, levelPlayInitListener));
    }

    private final void a(LevelPlayInitRequest levelPlayInitRequest, fm fmVar) {
        LevelPlayInitRequest levelPlayInitRequest2 = levelPlayInitRequest;
        fm fmVar2 = fmVar;
        LevelPlay.AdFormat adFormat = LevelPlay.AdFormat.REWARDED;
        if (a(levelPlayInitRequest2, adFormat) && fmVar.d().c().f() != null) {
            vr.a aVar = vr.z;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            vr a2 = aVar.a(new e1(ad_unit, tf.a.a(), "", (Placement) null, (jv) null, (Double) null, 56, (C8263OyIbF7L6XB) null), fmVar2, true);
            List<bp> c2 = fmVar2.c(adFormat);
            c2.b bVar = c2.b.MEDIATION;
            new zq(new u2(new m1(ad_unit, bVar), a2, bVar), adFormat, c2, a2).a();
        }
        LevelPlay.AdFormat adFormat2 = LevelPlay.AdFormat.INTERSTITIAL;
        if (a(levelPlayInitRequest2, adFormat2) && fmVar.d().c().d() != null) {
            sj.a aVar2 = sj.z;
            IronSource.AD_UNIT ad_unit2 = IronSource.AD_UNIT.INTERSTITIAL;
            sj a3 = aVar2.a(new e1(ad_unit2, tf.a.a(), "", (Placement) null, (jv) null, (Double) null, 56, (C8263OyIbF7L6XB) null), fmVar2, true);
            List<bp> c3 = fmVar2.c(adFormat2);
            c2.b bVar2 = c2.b.MEDIATION;
            new zq(new u2(new m1(ad_unit2, bVar2), a3, bVar2), adFormat2, c3, a3).a();
        }
        LevelPlay.AdFormat adFormat3 = LevelPlay.AdFormat.BANNER;
        if (a(levelPlayInitRequest2, adFormat3) && fmVar.d().c().c() != null) {
            m6 a4 = m6.z.a(new j6(), fmVar2, true);
            List<bp> c4 = fmVar2.c(adFormat3);
            IronSource.AD_UNIT ad_unit3 = IronSource.AD_UNIT.BANNER;
            c2.b bVar3 = c2.b.MEDIATION;
            new zq(new u2(new m1(ad_unit3, bVar3), a4, bVar3), adFormat3, c4, a4).a();
        }
    }

    /* access modifiers changed from: private */
    public final void a(LevelPlayInitRequest levelPlayInitRequest, ns nsVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
        Context context2 = context;
        on.b bVar = on.s;
        ei.a E = bVar.a().E();
        fm fmVar = new fm(nsVar);
        if (fmVar.k()) {
            f5321b.a(context2);
        }
        hg.a a2 = bVar.a().a();
        xm xmVar = f5321b;
        fmVar.b(xmVar).a(a2);
        fmVar.a(xmVar).a(bVar.a().w());
        fmVar.c(xmVar).a(bVar.a().B());
        wm wmVar = a;
        LevelPlayInitRequest levelPlayInitRequest2 = levelPlayInitRequest;
        wmVar.a(levelPlayInitRequest, fmVar);
        long b2 = bVar.d().d().b();
        wmVar.a(b2, (Function0<Unit>) new c(fmVar, ibVar, b2, levelPlayInitListener));
        E.a(fmVar);
        if (nsVar.a().e()) {
            new gr((zf) null, (Function0) null, (fg) null, IronSourceThreadManager.INSTANCE.getThreadPoolExecutor(), 7, (C8263OyIbF7L6XB) null).c(context2);
        }
    }

    public final void a(@NotNull LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        C8255OooO0o0.OooOOO0(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        p.j().b((ImpressionDataListener) new jm(levelPlayImpressionDataListener));
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        p.j().a(str, (List<String>) arrayList);
    }

    private final boolean a(LevelPlayInitRequest levelPlayInitRequest, LevelPlay.AdFormat adFormat) {
        return !levelPlayInitRequest.getLegacyAdFormats().contains(adFormat);
    }
}
