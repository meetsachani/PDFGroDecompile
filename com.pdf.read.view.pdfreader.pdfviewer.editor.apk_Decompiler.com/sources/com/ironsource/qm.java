package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.pm;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.UUID;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6595OooOOo;
import oOOO0O0O.o0oo0OoO.C6596OooOOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class qm extends il implements yn {
    @NotNull
    private final UUID d;
    @NotNull
    private final om e;
    private vn f;
    @NotNull
    private String g;
    private Placement h;
    @Nullable
    private sm i;
    @Nullable
    private AdapterNativeAdData j;
    @Nullable
    private AdapterNativeAdViewBinder k;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public qm(@org.jetbrains.annotations.NotNull java.util.UUID r4, @org.jetbrains.annotations.NotNull com.ironsource.om r5) {
        /*
            r3 = this;
            java.lang.String r0 = "adId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "nativeAd"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            com.ironsource.m1 r0 = new com.ironsource.m1
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD
            com.ironsource.c2$b r2 = com.ironsource.c2.b.MEDIATION
            r0.<init>((com.ironsource.mediationsdk.IronSource.AD_UNIT) r1, (com.ironsource.c2.b) r2)
            r3.<init>(r0)
            r3.d = r4
            r3.e = r5
            java.lang.String r5 = ""
            r3.g = r5
            com.ironsource.m1 r5 = r3.a()
            com.ironsource.bc r5 = r5.e()
            com.ironsource.n r0 = new com.ironsource.n
            java.lang.String r2 = r3.b()
            r0.<init>(r1, r4, r2)
            r5.a((com.ironsource.b2) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qm.<init>(java.util.UUID, com.ironsource.om):void");
    }

    /* access modifiers changed from: private */
    public static final void a(qm qmVar) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        IronLog.API.info(String.valueOf(qmVar));
        try {
            vn vnVar = qmVar.f;
            if (vnVar != null) {
                vnVar.p();
                qmVar.i = null;
                return;
            }
            C8255OooO0o0.Ooooo00("nativeAdController");
            throw null;
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    /* access modifiers changed from: private */
    public static final void b(qm qmVar) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        if (qmVar.c()) {
            IronLog.INTERNAL.warning(m1.a(qmVar.a(), "Native ad load already called", (String) null, 2, (Object) null));
            return;
        }
        qmVar.a(true);
        if (qmVar.d()) {
            vn vnVar = qmVar.f;
            if (vnVar != null) {
                vnVar.q();
            } else {
                C8255OooO0o0.Ooooo00("nativeAdController");
                throw null;
            }
        }
    }

    private final vn e() {
        this.h = a().d(this.g);
        UUID uuid = this.d;
        String b2 = b();
        Placement placement = this.h;
        if (placement != null) {
            fo foVar = new fo(uuid, b2, placement);
            a((e1) foVar);
            return new vn(this, a(), foVar);
        }
        C8255OooO0o0.Ooooo00("placement");
        throw null;
    }

    public boolean d() {
        this.f = e();
        return true;
    }

    public final void f() {
        a((Runnable) new C6595OooOOo(this, 0));
    }

    @NotNull
    public final UUID g() {
        return this.d;
    }

    @Nullable
    public final String h() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    @Nullable
    public final String i() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    @Nullable
    public final String j() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    @Nullable
    public final pm.a k() {
        NativeAdDataInterface.Image icon;
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData == null || (icon = adapterNativeAdData.getIcon()) == null) {
            return null;
        }
        return new pm.a(icon.getDrawable(), icon.getUri());
    }

    @Nullable
    public final AdapterNativeAdViewBinder l() {
        return this.k;
    }

    @Nullable
    public final String m() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    public final void n() {
        a((Runnable) new C6595OooOOo(this, 1));
    }

    public void onNativeAdLoadFailed(@Nullable IronSourceError ironSourceError) {
        String uuid = this.d.toString();
        C8255OooO0o0.OooOO0o(uuid, "adId.toString()");
        b(new C6585OooO0o0(12, this, new LevelPlayAdError(ironSourceError, uuid, b())));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qm(UUID uuid, om omVar, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? tf.a.a() : uuid, omVar);
    }

    /* access modifiers changed from: private */
    public static final void a(qm qmVar, sm smVar) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        qmVar.i = smVar;
    }

    /* access modifiers changed from: private */
    public static final void b(qm qmVar, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        sm smVar = qmVar.i;
        if (smVar != null) {
            smVar.c(qmVar.e, levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(qm qmVar, LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$levelPlayError");
        sm smVar = qmVar.i;
        if (smVar != null) {
            smVar.a(qmVar.e, levelPlayAdError);
        }
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        b(new C6596OooOOo0(this, levelPlayAdInfo, 1));
    }

    /* access modifiers changed from: private */
    public static final void a(qm qmVar, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        sm smVar = qmVar.i;
        if (smVar != null) {
            smVar.b(qmVar.e, levelPlayAdInfo);
        }
    }

    public final void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        a((Runnable) new C6585OooO0o0(11, this, str));
    }

    /* access modifiers changed from: private */
    public static final void a(qm qmVar, String str) {
        C8255OooO0o0.OooOOO0(qmVar, "this$0");
        C8255OooO0o0.OooOOO0(str, "$placementName");
        qmVar.g = str;
    }

    public final void a(@Nullable sm smVar) {
        a((Runnable) new C6585OooO0o0(13, this, smVar));
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        IronLog.CALLBACK.info(String.valueOf(this));
        sn snVar = new sn();
        vn vnVar = this.f;
        if (vnVar != null) {
            vnVar.a(snVar);
            this.j = snVar.a();
            this.k = snVar.b();
            b(new C6596OooOOo0(this, levelPlayAdInfo, 0));
            return;
        }
        C8255OooO0o0.Ooooo00("nativeAdController");
        throw null;
    }
}
