package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.OooOOO0;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl$fetchBidToken$2", f = "BidTokenApi.kt", l = {80, 127}, m = "invokeSuspend")
public final class c$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6366b;
    public Object c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ Wja3o2vx62 h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$a(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super c$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.h = wja3o2vx62;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((c$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$a(this.h, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x01ee  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r0.g
            r4 = 2
            if (r3 == 0) goto L_0x004c
            if (r3 == r1) goto L_0x0031
            if (r3 != r4) goto L_0x0029
            int r3 = r0.e
            int r5 = r0.d
            java.lang.Object r6 = r0.f6366b
            com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62 r6 = (com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62) r6
            java.lang.Object r7 = r0.a
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r22)
            r19 = r4
            r4 = r1
            r1 = r19
            r20 = r7
            r7 = r5
            r5 = r20
            goto L_0x01f3
        L_0x0029:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0031:
            int r3 = r0.f
            int r5 = r0.e
            int r6 = r0.d
            java.lang.Object r7 = r0.c
            com.moloco.sdk.acm.SJowARcXwM r7 = (com.moloco.sdk.acm.SJowARcXwM) r7
            java.lang.Object r8 = r0.f6366b
            com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62 r8 = (com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62) r8
            java.lang.Object r9 = r0.a
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref$ObjectRef) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r22)
            r10 = r7
            r7 = r9
            r9 = r22
            goto L_0x00bd
        L_0x004c:
            kotlin.jvm.internal.Ref$ObjectRef r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r22)
            com.moloco.sdk.internal.OooOO0O r5 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.internal.OooO0o0 r6 = new com.moloco.sdk.internal.OooO0o0
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r7 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.UNKNOWN
            int r7 = r7.getErrorCode()
            java.lang.String r8 = "retry max parameter is 0"
            r6.<init>(r8, r7)
            r5.<init>(r6)
            r3.element = r5
            com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62 r5 = r0.h
            com.moloco.sdk.internal.services.bidtoken.SJowARcXwM r5 = r5.Wja3o2vx62
            r5.getClass()
            com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62 r5 = r0.h
            r6 = 3
            r7 = 0
            r19 = r5
            r5 = r3
            r3 = r7
            r7 = r6
            r6 = r19
        L_0x0076:
            if (r3 >= r7) goto L_0x01fb
            com.moloco.sdk.internal.MolocoLogger r8 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r6.getClass()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Fetching bidtoken, attempt #"
            r9.<init>(r10)
            r9.append(r3)
            java.lang.String r10 = r9.toString()
            r11 = 0
            r12 = 0
            java.lang.String r9 = "BidTokenApi"
            r13 = 12
            r14 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r8, r9, r10, r11, r12, r13, r14)
            com.moloco.sdk.acm.HISPj7KHQ7 r8 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.d r8 = com.moloco.sdk.internal.client_metrics_data.d.ServerBidTokenApiFetchTime
            java.lang.String r8 = r8.b()
            com.moloco.sdk.acm.SJowARcXwM r8 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r8)
            r0.a = r5
            r0.f6366b = r6
            r0.c = r8
            r0.d = r7
            r0.e = r3
            r0.f = r3
            r0.g = r1
            java.lang.String r9 = "https://sdkapi.dsp-api.moloco.com/v3/bidtoken"
            java.lang.Object r9 = com.moloco.sdk.internal.services.bidtoken.Wja3o2vx62.HISPj7KHQ7(r6, r9, r0)
            if (r9 != r2) goto L_0x00b8
            return r2
        L_0x00b8:
            r10 = r8
            r8 = r6
            r6 = r7
            r7 = r5
            r5 = r3
        L_0x00bd:
            com.moloco.sdk.internal.OooOOO0 r9 = (com.moloco.sdk.internal.OooOOO0) r9
            r7.element = r9
            com.moloco.sdk.internal.MolocoLogger r18 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r8.getClass()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Received bidtoken fetch result: "
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r13 = r11.toString()
            r14 = 0
            r15 = 0
            java.lang.String r12 = "BidTokenApi"
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            boolean r11 = r9 instanceof com.moloco.sdk.internal.OooOO0O
            if (r11 == 0) goto L_0x0179
            r11 = r9
            com.moloco.sdk.internal.OooOO0O r11 = (com.moloco.sdk.internal.OooOO0O) r11
            java.lang.Object r11 = r11.HISPj7KHQ7
            com.moloco.sdk.internal.OooO0o0 r11 = (com.moloco.sdk.internal.C6858OooO0o0) r11
            int r11 = r11.Wja3o2vx62
            com.moloco.sdk.acm.HISPj7KHQ7 r12 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.c r12 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r13 = r12.b()
            java.lang.String r14 = "failure"
            r10.R7N8DF4OVS(r13, r14)
            com.moloco.sdk.internal.client_metrics_data.c r13 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r15 = r13.b()
            java.lang.String r4 = java.lang.String.valueOf(r11)
            r10.R7N8DF4OVS(r15, r4)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.RetryAttempt
            java.lang.String r15 = r4.b()
            java.lang.String r1 = java.lang.String.valueOf(r3)
            r10.R7N8DF4OVS(r15, r1)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r10)
            com.moloco.sdk.acm.DxDJysLV5r r1 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r10 = com.moloco.sdk.internal.client_metrics_data.a.ServerBidTokenApiFetch
            java.lang.String r10 = r10.b()
            r1.<init>(r10)
            java.lang.String r10 = r12.b()
            r1.BsUTWEAMAI(r10, r14)
            java.lang.String r10 = r13.b()
            java.lang.String r12 = java.lang.String.valueOf(r11)
            r1.BsUTWEAMAI(r10, r12)
            java.lang.String r4 = r4.b()
            java.lang.String r10 = java.lang.String.valueOf(r3)
            r1.BsUTWEAMAI(r4, r10)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r1)
            r1 = 400(0x190, float:5.6E-43)
            if (r1 > r11) goto L_0x0163
            r1 = 500(0x1f4, float:7.0E-43)
            if (r11 >= r1) goto L_0x0163
            r1 = 429(0x1ad, float:6.01E-43)
            if (r11 == r1) goto L_0x0163
            java.lang.String r1 = "Received 4xx error: "
            java.lang.String r13 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r11, r1)
            r14 = 0
            r15 = 0
            java.lang.String r12 = "BidTokenApi"
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            return r9
        L_0x0163:
            java.lang.String r1 = "Received non-4xx or "
            java.lang.String r4 = " error: "
            java.lang.String r13 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.eyd3OXAZgV(r11, r11, r1, r4)
            r14 = 0
            r15 = 0
            java.lang.String r12 = "BidTokenApi"
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            goto L_0x01bb
        L_0x0179:
            boolean r1 = r9 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r1 == 0) goto L_0x01bb
            com.moloco.sdk.acm.HISPj7KHQ7 r1 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.c r1 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r2 = r1.b()
            java.lang.String r4 = "success"
            r10.R7N8DF4OVS(r2, r4)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.RetryAttempt
            java.lang.String r5 = r2.b()
            java.lang.String r6 = java.lang.String.valueOf(r3)
            r10.R7N8DF4OVS(r5, r6)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r10)
            com.moloco.sdk.acm.DxDJysLV5r r5 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r6 = com.moloco.sdk.internal.client_metrics_data.a.ServerBidTokenApiFetch
            java.lang.String r6 = r6.b()
            r5.<init>(r6)
            java.lang.String r1 = r1.b()
            r5.BsUTWEAMAI(r1, r4)
            java.lang.String r1 = r2.b()
            java.lang.String r2 = java.lang.String.valueOf(r3)
            r5.BsUTWEAMAI(r1, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r5)
            return r9
        L_0x01bb:
            com.moloco.sdk.internal.services.bidtoken.SJowARcXwM r1 = r8.Wja3o2vx62
            r1.getClass()
            r1 = 1
            int r3 = r3 + r1
            long r3 = (long) r3
            r9 = 200(0xc8, double:9.9E-322)
            long r9 = r9 * r3
            java.lang.String r1 = "Retrying after delay: "
            java.lang.String r13 = oOOO0O0O.o000ooo0.OooOOO0.BsUTWEAMAI(r9, r1)
            r14 = 0
            r15 = 0
            java.lang.String r12 = "BidTokenApi"
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            r0.a = r7
            r0.f6366b = r8
            r1 = 0
            r0.c = r1
            r0.d = r6
            r0.e = r5
            r1 = 2
            r0.g = r1
            java.lang.Object r3 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r9, r0)
            if (r3 != r2) goto L_0x01ee
            return r2
        L_0x01ee:
            r3 = r5
            r5 = r7
            r4 = 1
            r7 = r6
            r6 = r8
        L_0x01f3:
            int r3 = r3 + r4
            r19 = r4
            r4 = r1
            r1 = r19
            goto L_0x0076
        L_0x01fb:
            T r1 = r5.element
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.c$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
