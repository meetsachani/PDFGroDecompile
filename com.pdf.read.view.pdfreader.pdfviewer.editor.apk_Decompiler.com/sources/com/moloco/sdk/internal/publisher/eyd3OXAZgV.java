package com.moloco.sdk.internal.publisher;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.error.HISPj7KHQ7;
import com.moloco.sdk.internal.error.Wja3o2vx62;
import com.moloco.sdk.internal.services.OooO0o;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MolocoAdError;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;

public final class eyd3OXAZgV {
    public final kotlinx.coroutines.eyd3OXAZgV BsUTWEAMAI = C8374OooOooO.HISPj7KHQ7();
    public final Function1 DxDJysLV5r;
    public final C8501OooooOo HISPj7KHQ7;
    public final OooO0o Wja3o2vx62;
    public final BsUTWEAMAI eyd3OXAZgV;

    public eyd3OXAZgV(C8492OoooOOO ooooOOO, OooO0o oooO0o, BsUTWEAMAI bsUTWEAMAI, Function1 function1) {
        C8255OooO0o0.OooOOO0(ooooOOO, "initializationState");
        C8255OooO0o0.OooOOO0(oooO0o, "timeProviderService");
        this.HISPj7KHQ7 = ooooOOO;
        this.Wja3o2vx62 = oooO0o;
        this.eyd3OXAZgV = bsUTWEAMAI;
        this.DxDJysLV5r = function1;
    }

    public static final MolocoAdError.AdCreateError HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, String str, String str2, SJowARcXwM sJowARcXwM, s sVar) {
        eyd3oxazgv.getClass();
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.CreateAd.b());
        c cVar = c.Result;
        dxDJysLV5r.BsUTWEAMAI(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
        dxDJysLV5r.BsUTWEAMAI("initial_sdk_init_state", str2);
        dxDJysLV5r.BsUTWEAMAI(c.AdType.b(), sVar.name());
        Initialization initialization = (Initialization) eyd3oxazgv.HISPj7KHQ7.getValue();
        int i = initialization == null ? -1 : Wja3o2vx62.HISPj7KHQ7[initialization.ordinal()];
        if (i == -1) {
            Wja3o2vx62 Wja3o2vx622 = com.moloco.sdk.service_locator.Wja3o2vx62.Wja3o2vx62();
            StringBuilder sb = new StringBuilder("CREATE_");
            String upperCase = sVar.name().toUpperCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            sb.append(upperCase);
            sb.append("_AD_FAILED_SDK_INIT_NOT_COMPLETED");
            Wja3o2vx622.HISPj7KHQ7(sb.toString(), new HISPj7KHQ7((String) null));
            com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ7 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
            sJowARcXwM.R7N8DF4OVS(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar2 = c.Reason;
            sJowARcXwM.R7N8DF4OVS(cVar2.b(), "sdk_init_not_completed");
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
            dxDJysLV5r.BsUTWEAMAI(cVar2.b(), "sdk_init_not_completed");
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Cannot retrieve AdFactory as SDK init was not called or not completed", (Throwable) null, false, 12, (Object) null);
            return MolocoAdError.AdCreateError.SDK_INIT_WAS_NOT_COMPLETED;
        } else if (i == 1) {
            com.moloco.sdk.service_locator.Wja3o2vx62.Wja3o2vx62().HISPj7KHQ7("UNABLE_TO_CREATE_AD", new HISPj7KHQ7((String) null));
            com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ72 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
            sJowARcXwM.R7N8DF4OVS(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar3 = c.Reason;
            sJowARcXwM.R7N8DF4OVS(cVar3.b(), "unable_to_create_ad");
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
            dxDJysLV5r.BsUTWEAMAI(cVar3.b(), "unable_to_create_ad");
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", C0810OooO0o.OooO0o("Could not find the adUnitId that was requested for load: ", str), (Throwable) null, false, 12, (Object) null);
            return MolocoAdError.AdCreateError.UNABLE_TO_CREATE_AD;
        } else if (i == 2) {
            Wja3o2vx62 Wja3o2vx623 = com.moloco.sdk.service_locator.Wja3o2vx62.Wja3o2vx62();
            StringBuilder sb2 = new StringBuilder("CREATE_");
            String upperCase2 = sVar.name().toUpperCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            sb2.append(upperCase2);
            sb2.append("_AD_FAILED_SDK_INIT_FAILED");
            Wja3o2vx623.HISPj7KHQ7(sb2.toString(), new HISPj7KHQ7((String) null));
            com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ73 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
            sJowARcXwM.R7N8DF4OVS(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar4 = c.Reason;
            sJowARcXwM.R7N8DF4OVS(cVar4.b(), "sdk_init_failed");
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
            dxDJysLV5r.BsUTWEAMAI(cVar4.b(), "sdk_init_failed");
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Cannot create AdFactory as SDK init was failure", (Throwable) null, false, 12, (Object) null);
            return MolocoAdError.AdCreateError.SDK_INIT_FAILED;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(com.moloco.sdk.internal.publisher.eyd3OXAZgV r17, kotlin.jvm.functions.Function1 r18, com.moloco.sdk.internal.publisher.s r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r0 = r17
            r1 = r19
            r2 = r20
            r17.getClass()
            boolean r3 = r2 instanceof com.moloco.sdk.internal.publisher.b$c
            if (r3 == 0) goto L_0x001c
            r3 = r2
            com.moloco.sdk.internal.publisher.b$c r3 = (com.moloco.sdk.internal.publisher.b$c) r3
            int r4 = r3.e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001c
            int r4 = r4 - r5
            r3.e = r4
            goto L_0x0021
        L_0x001c:
            com.moloco.sdk.internal.publisher.b$c r3 = new com.moloco.sdk.internal.publisher.b$c
            r3.<init>(r0, r2)
        L_0x0021:
            java.lang.Object r2 = r3.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.e
            r6 = 1
            if (r5 == 0) goto L_0x0040
            if (r5 != r6) goto L_0x0038
            java.lang.Object r0 = r3.f6302b
            com.moloco.sdk.acm.SJowARcXwM r0 = (com.moloco.sdk.acm.SJowARcXwM) r0
            java.lang.Object r1 = r3.a
            com.moloco.sdk.internal.publisher.s r1 = (com.moloco.sdk.internal.publisher.s) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x009a
        L_0x0038:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0040:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.d r2 = com.moloco.sdk.internal.client_metrics_data.d.CreateAdAwaitAdFactory
            java.lang.String r2 = r2.b()
            com.moloco.sdk.acm.SJowARcXwM r2 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r2)
            com.moloco.sdk.internal.publisher.BsUTWEAMAI r0 = r0.eyd3OXAZgV
            java.util.Map r5 = r0.HISPj7KHQ7
            java.lang.Object r5 = r5.get(r1)
            oOOO0O0O.oO0oOo0.HISPj7KHQ7 r5 = (oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7) r5
            if (r5 == 0) goto L_0x0060
            long r7 = r5.OooO0OO()
            goto L_0x0062
        L_0x0060:
            long r7 = r0.Wja3o2vx62
        L_0x0062:
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "Waiting for AdFactory with timeout: "
            r0.<init>(r5)
            java.lang.String r5 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.OooO0O0(r7)
            r0.append(r5)
            java.lang.String r11 = r0.toString()
            r14 = 12
            r15 = 0
            java.lang.String r10 = "AdCreator"
            r12 = 0
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r9, r10, r11, r12, r13, r14, r15)
            com.moloco.sdk.internal.publisher.b$d r0 = new com.moloco.sdk.internal.publisher.b$d
            r5 = 0
            r9 = r18
            r0.<init>(r9, r5)
            r3.a = r1
            r3.f6302b = r2
            r3.e = r6
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0oO(r7, r0, r3)
            if (r0 != r4) goto L_0x0095
            goto L_0x00de
        L_0x0095:
            r16 = r2
            r2 = r0
            r0 = r16
        L_0x009a:
            r3 = r2
            com.moloco.sdk.internal.BsUTWEAMAI r3 = (com.moloco.sdk.internal.BsUTWEAMAI) r3
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "AdFactory received: "
            r4.<init>(r5)
            if (r3 == 0) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r6 = 0
        L_0x00aa:
            r4.append(r6)
            java.lang.String r9 = r4.toString()
            r12 = 12
            r13 = 0
            java.lang.String r8 = "AdCreator"
            r10 = 0
            r11 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r7, r8, r9, r10, r11, r12, r13)
            com.moloco.sdk.acm.HISPj7KHQ7 r4 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r4 = r4.b()
            java.lang.String r1 = r1.name()
            r0.R7N8DF4OVS(r4, r1)
            com.moloco.sdk.internal.client_metrics_data.c r1 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r1 = r1.b()
            if (r3 == 0) goto L_0x00d5
            java.lang.String r3 = "success"
            goto L_0x00d7
        L_0x00d5:
            java.lang.String r3 = "failure"
        L_0x00d7:
            r0.R7N8DF4OVS(r1, r3)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r0)
            r4 = r2
        L_0x00de:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.eyd3OXAZgV.Wja3o2vx62(com.moloco.sdk.internal.publisher.eyd3OXAZgV, kotlin.jvm.functions.Function1, com.moloco.sdk.internal.publisher.s, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final String eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv) {
        String name;
        Initialization initialization = (Initialization) eyd3oxazgv.HISPj7KHQ7.getValue();
        if (initialization == null || (name = initialization.name()) == null) {
            return "not_invoked_or_in_progress";
        }
        String lowerCase = name.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }
}
