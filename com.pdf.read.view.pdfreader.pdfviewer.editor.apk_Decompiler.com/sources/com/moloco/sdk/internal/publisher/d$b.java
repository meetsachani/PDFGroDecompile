package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.AdLoad;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$load$2", f = "AdLoad.kt", l = {96}, m = "invokeSuspend")
public final class d$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f6310b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AdLoad.Listener d;
    public final /* synthetic */ long e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$b(SJowARcXwM sJowARcXwM, String str, AdLoad.Listener listener, long j, C9872eyd3OXAZgV<? super d$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6310b = sJowARcXwM;
        this.c = str;
        this.d = listener;
        this.e = j;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d$b(this.f6310b, this.c, this.d, this.e, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0114, code lost:
        r0 = r0.DxDJysLV5r;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.a
            r2 = 1
            if (r1 == 0) goto L_0x0015
            if (r1 != r2) goto L_0x000d
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0025
        L_0x000d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0015:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            com.moloco.sdk.internal.publisher.SJowARcXwM r14 = r13.f6310b
            java.lang.String r1 = r13.c
            r13.a = r2
            java.lang.Object r14 = com.moloco.sdk.internal.publisher.SJowARcXwM.Wja3o2vx62(r14, r1, r13)
            if (r14 != r0) goto L_0x0025
            return r0
        L_0x0025:
            r5 = r14
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x00c2
            com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r9 = 0
            r10 = 0
            java.lang.String r7 = "AdLoadImpl"
            java.lang.String r8 = "Could not pre-process the bid response. Failing the load() call."
            r11 = 12
            r12 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r6, r7, r8, r9, r10, r11, r12)
            com.moloco.sdk.publisher.AdLoad$Listener r14 = r13.d
            if (r14 == 0) goto L_0x0049
            com.moloco.sdk.internal.publisher.SJowARcXwM r0 = r13.f6310b
            java.lang.String r0 = r0.o0000OO
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r1 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_BID_PARSE_ERROR
            com.moloco.sdk.publisher.MolocoAdError r0 = com.moloco.sdk.publisher.MolocoAdErrorKt.createAdErrorInfo(r0, r1)
            r14.onAdLoadFailed(r0)
        L_0x0049:
            com.moloco.sdk.acm.HISPj7KHQ7 r14 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.SJowARcXwM r14 = r13.f6310b
            com.moloco.sdk.acm.SJowARcXwM r14 = r14.o0000oO0
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r0 = r0.b()
            java.lang.String r1 = "failure"
            r14.R7N8DF4OVS(r0, r1)
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r1 = r0.b()
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r2 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_BID_PARSE_ERROR
            int r3 = r2.getErrorCode()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r14.R7N8DF4OVS(r1, r3)
            com.moloco.sdk.internal.client_metrics_data.c r1 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r3 = r1.b()
            com.moloco.sdk.internal.publisher.SJowARcXwM r4 = r13.f6310b
            com.moloco.sdk.publisher.AdFormatType r4 = r4.o0000Oo
            java.lang.String r4 = r4.name()
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r5)
            java.lang.String r6 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r6)
            r14.R7N8DF4OVS(r3, r4)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r14)
            com.moloco.sdk.acm.DxDJysLV5r r14 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.LoadAdFailed
            java.lang.String r3 = r3.b()
            r14.<init>(r3)
            java.lang.String r0 = r0.b()
            int r2 = r2.getErrorCode()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r14.BsUTWEAMAI(r0, r2)
            java.lang.String r0 = r1.b()
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r13.f6310b
            com.moloco.sdk.publisher.AdFormatType r1 = r1.o0000Oo
            java.lang.String r1 = r1.name()
            java.lang.String r1 = r1.toLowerCase(r5)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)
            r14.BsUTWEAMAI(r0, r1)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r14)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x00c2:
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r9 = 0
            r10 = 0
            java.lang.String r7 = "AdLoad"
            java.lang.String r8 = "Processed the bidResponse, proceeding with the load() call."
            r11 = 12
            r12 = 0
            r6 = r0
            com.moloco.sdk.internal.MolocoLogger.info$default(r6, r7, r8, r9, r10, r11, r12)
            com.moloco.sdk.publisher.AdLoad$Listener r14 = r13.d
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r13.f6310b
            com.moloco.sdk.acm.SJowARcXwM r3 = r1.o0000oO0
            java.lang.String r4 = "acmLoadTimerEvent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r4)
            java.lang.String r4 = "adFormatType"
            com.moloco.sdk.publisher.AdFormatType r1 = r1.o0000Oo
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            com.moloco.sdk.internal.publisher.OooO0O0 r8 = new com.moloco.sdk.internal.publisher.OooO0O0
            oOOO0O0O.oO0oO00o.SJowARcXwM r4 = com.moloco.sdk.internal.OooOOOO.HISPj7KHQ7
            java.lang.Object r4 = r4.getValue()
            com.moloco.sdk.internal.OooOOO r4 = (com.moloco.sdk.internal.OooOOO) r4
            r8.<init>(r14, r4, r3, r1)
            com.moloco.sdk.internal.publisher.SJowARcXwM r14 = r13.f6310b
            java.lang.String r14 = r14.o0000o0o
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r14, r5)
            r1 = 0
            if (r14 == 0) goto L_0x0169
            com.moloco.sdk.internal.publisher.SJowARcXwM r14 = r13.f6310b
            boolean r3 = r14.o0000o0O
            if (r3 == 0) goto L_0x0135
            r0 = 2
            java.lang.String r14 = r14.o0000OO
            com.moloco.sdk.publisher.MolocoAd r14 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r14, r1, r0, r1)
            long r2 = r13.e
            com.moloco.sdk.internal.publisher.SJowARcXwM r0 = r13.f6310b
            com.moloco.sdk.internal.ortb.model.OooO00o r4 = r0.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r0 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x011b
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x011b
            com.moloco.sdk.internal.ortb.model.OooOo0o r0 = r0.DxDJysLV5r
            goto L_0x011c
        L_0x011b:
            r0 = r1
        L_0x011c:
            r8.Wja3o2vx62(r14, r2, r0)
            com.moloco.sdk.internal.publisher.SJowARcXwM r0 = r13.f6310b
            com.moloco.sdk.internal.ortb.model.OooO00o r2 = r0.o0000o
            com.moloco.sdk.internal.ortb.model.R7N8DF4OVS r0 = com.moloco.sdk.internal.publisher.SJowARcXwM.HISPj7KHQ7(r0, r2)
            if (r0 == 0) goto L_0x012f
            com.moloco.sdk.internal.ortb.model.SJowARcXwM r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x012f
            com.moloco.sdk.internal.ortb.model.OooOo0o r1 = r0.DxDJysLV5r
        L_0x012f:
            r8.eyd3OXAZgV(r14, r1)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0135:
            oOOO0O0O.oO0oOoO0.o0ooOOo r14 = r14.o0000oOO
            if (r14 == 0) goto L_0x0169
            boolean r14 = r14.isActive()
            if (r14 != r2) goto L_0x0169
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "Already loading ad "
            r14.<init>(r1)
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r13.f6310b
            com.moloco.sdk.publisher.AdFormatType r1 = r1.o0000Oo
            r14.append(r1)
            r1 = 32
            r14.append(r1)
            com.moloco.sdk.internal.publisher.SJowARcXwM r1 = r13.f6310b
            java.lang.String r1 = r1.o0000OO
            java.lang.String r2 = ". Returning"
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r14, r1, r2)
            r3 = 0
            r4 = 0
            java.lang.String r1 = "AdLoad"
            r5 = 12
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0169:
            com.moloco.sdk.internal.publisher.SJowARcXwM r14 = r13.f6310b
            long r6 = r13.e
            oOOO0O0O.oO0oOoO0.o0ooOOo r0 = r14.o0000oOO
            if (r0 == 0) goto L_0x0174
            r0.Wja3o2vx62(r1)
        L_0x0174:
            com.moloco.sdk.internal.publisher.d$d r0 = new com.moloco.sdk.internal.publisher.d$d
            r9 = 0
            r3 = r0
            r4 = r14
            r3.<init>(r4, r5, r6, r8, r9)
            r2 = 3
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = r14.o0000o0
            oOOO0O0O.oO0oOoO0.o0ooOOo r0 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r3, r1, r1, r0, r2)
            r14.o0000oOO = r0
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.d$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
