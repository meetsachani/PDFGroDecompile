package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.BsUTWEAMAI;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.C6901OooO0oo;
import com.moloco.sdk.internal.services.OooOO0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.service_locator.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdCreator$createNativeAd$2", f = "AdCreator.kt", l = {205}, m = "invokeSuspend")
public final class b$i extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6308b;
    public Object c;
    public long d;
    public int e;
    public final /* synthetic */ eyd3OXAZgV f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$i(eyd3OXAZgV eyd3oxazgv, String str, String str2, C9872eyd3OXAZgV<? super b$i> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f = eyd3oxazgv;
        this.g = str;
        this.h = str2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((b$i) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$i(this.f, this.g, this.h, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        s sVar;
        String str;
        SJowARcXwM sJowARcXwM;
        Object obj2;
        long j;
        long j2;
        String str2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.e;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            s sVar2 = s.NATIVE_AD_MEDIATION;
            this.f.Wja3o2vx62.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(this.f);
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            SJowARcXwM OooO = HISPj7KHQ7.OooO(d.CreateAd.b());
            OooO.R7N8DF4OVS(c.AdType.b(), sVar2.name());
            OooO.R7N8DF4OVS("initial_sdk_init_state", eyd3OXAZgV);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.g, (Throwable) null, false, 12, (Object) null);
            eyd3OXAZgV eyd3oxazgv = this.f;
            Function1 function1 = eyd3oxazgv.DxDJysLV5r;
            this.a = sVar2;
            this.f6308b = eyd3OXAZgV;
            this.c = OooO;
            this.d = currentTimeMillis;
            this.e = 1;
            obj2 = eyd3OXAZgV.Wja3o2vx62(eyd3oxazgv, function1, sVar2, this);
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            String str3 = eyd3OXAZgV;
            sJowARcXwM = OooO;
            j = currentTimeMillis;
            sVar = sVar2;
            str = str3;
        } else if (i == 1) {
            j = this.d;
            Wja3o2vx62.Wja3o2vx62(obj);
            sVar = (s) this.a;
            str = (String) this.f6308b;
            sJowARcXwM = (SJowARcXwM) this.c;
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj2;
        if (bsUTWEAMAI != null) {
            Context eyd3OXAZgV2 = DxDJysLV5r.eyd3OXAZgV((Context) null);
            C6898OooO0Oo HISPj7KHQ7 = com.moloco.sdk.service_locator.Wja3o2vx62.HISPj7KHQ7();
            OooOO0 oooOO0 = (OooOO0) com.moloco.sdk.service_locator.BsUTWEAMAI.eyd3OXAZgV.getValue();
            String str4 = this.g;
            com.moloco.sdk.acm.db.HISPj7KHQ7 hISPj7KHQ72 = new com.moloco.sdk.acm.db.HISPj7KHQ7(7);
            C6920OooOOOo HISPj7KHQ72 = com.moloco.sdk.service_locator.SJowARcXwM.HISPj7KHQ7();
            R7N8DF4OVS Wja3o2vx62 = OyIbF7L6XB.Wja3o2vx62();
            com.moloco.sdk.internal.DxDJysLV5r dxDJysLV5r = (com.moloco.sdk.internal.DxDJysLV5r) com.moloco.sdk.service_locator.SJowARcXwM.DxDJysLV5r.getValue();
            String str5 = " ad with adUnitId: ";
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 hISPj7KHQ73 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7(this.h);
            AdFormatType adFormatType = AdFormatType.NATIVE;
            MediationInfo mediationInfo$moloco_sdk_release = Moloco.INSTANCE.getMediationInfo$moloco_sdk_release();
            if (mediationInfo$moloco_sdk_release != null) {
                j2 = j;
                str2 = mediationInfo$moloco_sdk_release.getName();
            } else {
                j2 = j;
                str2 = null;
            }
            com.moloco.sdk.internal.publisher.nativead.Wja3o2vx62 R7N8DF4OVS = bsUTWEAMAI.R7N8DF4OVS(eyd3OXAZgV2, HISPj7KHQ7, oooOO0, str4, hISPj7KHQ72, HISPj7KHQ72, Wja3o2vx62, dxDJysLV5r, hISPj7KHQ73, new HISPj7KHQ7(adFormatType, C8255OooO0o0.OooO0o(str2, "MAX") ? C8328eyd3OXAZgV.cWbN6pumKk(8, DurationUnit.SECONDS) : C8255OooO0o0.OooO0o(str2, MolocoMediationAdapter.MEDIATION_PLATFORM_NAME) ? C8328eyd3OXAZgV.cWbN6pumKk(58, DurationUnit.SECONDS) : C8328eyd3OXAZgV.cWbN6pumKk(60, DurationUnit.SECONDS)), com.moloco.sdk.service_locator.SJowARcXwM.Wja3o2vx62(), (C6901OooO0oo) com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7.getValue());
            HISPj7KHQ7 hISPj7KHQ74 = HISPj7KHQ7.HISPj7KHQ7;
            com.moloco.sdk.acm.DxDJysLV5r dxDJysLV5r2 = new com.moloco.sdk.acm.DxDJysLV5r(a.CreateAd.b());
            c cVar = c.Result;
            dxDJysLV5r2.BsUTWEAMAI(cVar.b(), "success");
            dxDJysLV5r2.BsUTWEAMAI(c.AdType.b(), sVar.name());
            dxDJysLV5r2.BsUTWEAMAI("initial_sdk_init_state", str.toString());
            HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
            sJowARcXwM.R7N8DF4OVS(cVar.b(), "success");
            HISPj7KHQ7.OooO0oo(sJowARcXwM);
            R7N8DF4OVS.setCreateAdObjectStartTime(j2);
            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger2, "AdCreator", "Created " + sVar + str5 + this.g, (Throwable) null, false, 12, (Object) null);
            return new C6861OooOO0o(R7N8DF4OVS);
        }
        MolocoAdError.AdCreateError HISPj7KHQ73 = eyd3OXAZgV.HISPj7KHQ7(this.f, this.g, str, sJowARcXwM, sVar);
        MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
        MolocoLogger.warn$default(molocoLogger3, "AdCreator", "Failed to create " + sVar + " with reason: " + HISPj7KHQ73, (Throwable) null, false, 12, (Object) null);
        return new OooOO0O(HISPj7KHQ73);
    }
}
