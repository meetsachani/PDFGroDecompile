package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.OooOo00;
import com.moloco.sdk.internal.services.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements R7N8DF4OVS {
    public final OooO00o HISPj7KHQ7;
    public final OooOo00 Wja3o2vx62;
    public final OooO0o eyd3OXAZgV;

    public cWbN6pumKk(OooO00o oooO00o, OooOo00 oooOo00, OooO0o oooO0o) {
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oooO00o, "bidTokenService");
        C8255OooO0o0.OooOOO0(oooOo00, "initializationHandler");
        C8255OooO0o0.OooOOO0(oooO0o, "timeProviderService");
        this.HISPj7KHQ7 = oooO00o;
        this.Wja3o2vx62 = oooOo00;
        this.eyd3OXAZgV = oooO0o;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01fa  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(com.moloco.sdk.publisher.MolocoBidTokenListener r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            boolean r3 = r2 instanceof com.moloco.sdk.internal.services.bidtoken.i$a
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.moloco.sdk.internal.services.bidtoken.i$a r3 = (com.moloco.sdk.internal.services.bidtoken.i$a) r3
            int r4 = r3.f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f = r4
            goto L_0x001e
        L_0x0019:
            com.moloco.sdk.internal.services.bidtoken.i$a r3 = new com.moloco.sdk.internal.services.bidtoken.i$a
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.f
            r7 = 1
            java.lang.String r8 = "failure"
            if (r5 == 0) goto L_0x0042
            if (r5 != r7) goto L_0x003a
            long r4 = r3.c
            java.lang.Object r1 = r3.f6368b
            com.moloco.sdk.publisher.MolocoBidTokenListener r1 = (com.moloco.sdk.publisher.MolocoBidTokenListener) r1
            java.lang.Object r3 = r3.a
            com.moloco.sdk.internal.services.bidtoken.cWbN6pumKk r3 = (com.moloco.sdk.internal.services.bidtoken.cWbN6pumKk) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x00fc
        L_0x003a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r2 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r5 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenGetRequest
            java.lang.String r5 = r5.b()
            r2.<init>(r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r2)
            com.moloco.sdk.internal.publisher.OooOo00 r2 = r0.Wja3o2vx62
            r2.getClass()
            com.moloco.sdk.service_locator.OyIbF7L6XB.Wja3o2vx62()     // Catch:{ IllegalStateException -> 0x005f }
            r5 = r7
            goto L_0x0060
        L_0x005f:
            r5 = 0
        L_0x0060:
            java.lang.String r9 = ""
            if (r5 != 0) goto L_0x009d
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r2 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.SDK_PERSISTENT_HTTP_REQUEST_FAILED_TO_INIT
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r13 = 0
            r14 = 0
            java.lang.String r11 = "BidTokenHandlerImpl"
            java.lang.String r12 = "Bid token cannot be fetched because SDK initialization cannot happen due to WM issue"
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)
            com.moloco.sdk.acm.DxDJysLV5r r3 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r4 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenGetResponse
            java.lang.String r4 = r4.b()
            r3.<init>(r4)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r4 = r4.b()
            r3.BsUTWEAMAI(r4, r8)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r4 = r4.b()
            java.lang.String r5 = "sdk_cannot_initialize"
            r3.BsUTWEAMAI(r4, r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r3)
            r1.onBidTokenResult(r9, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x009d:
            oOOO0O0O.oO0oOoo0.OoooOOO r2 = r2.eyd3OXAZgV
            java.lang.Object r2 = r2.getValue()
            com.moloco.sdk.publisher.Initialization r5 = com.moloco.sdk.publisher.Initialization.FAILURE
            if (r2 != r5) goto L_0x00e0
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r13 = 0
            r14 = 0
            java.lang.String r11 = "BidTokenHandlerImpl"
            java.lang.String r12 = "Bid token cannot be fetched because SDK initialization has failed"
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)
            com.moloco.sdk.acm.DxDJysLV5r r2 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenGetResponse
            java.lang.String r3 = r3.b()
            r2.<init>(r3)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r3 = r3.b()
            r2.BsUTWEAMAI(r3, r8)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r3 = r3.b()
            java.lang.String r4 = "sdk_init_failed"
            r2.BsUTWEAMAI(r3, r4)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r2)
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r2 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.SDK_INIT_ERROR
            r1.onBidTokenResult(r9, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x00e0:
            com.moloco.sdk.internal.services.OooO0o r2 = r0.eyd3OXAZgV
            r2.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            r3.a = r0
            r3.f6368b = r1
            r3.c = r9
            r3.f = r7
            com.moloco.sdk.internal.services.bidtoken.OooO00o r2 = r0.HISPj7KHQ7
            java.lang.Object r2 = r2.HISPj7KHQ7(r3)
            if (r2 != r4) goto L_0x00fa
            return r4
        L_0x00fa:
            r3 = r0
            r4 = r9
        L_0x00fc:
            java.lang.String r2 = (java.lang.String) r2
            com.moloco.sdk.internal.services.OooO0o r3 = r3.eyd3OXAZgV
            r3.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r4
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r4 = "Bid token fetched in "
            java.lang.String r5 = " ms"
            java.lang.String r13 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oO(r4, r5, r9)
            r14 = 0
            r15 = 0
            java.lang.String r12 = "BidTokenHandlerImpl"
            r16 = 12
            r17 = 0
            r11 = r3
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            int r4 = r2.length()
            r11 = 3
            r13 = 1
            if (r4 != 0) goto L_0x0199
            com.moloco.sdk.acm.HISPj7KHQ7 r4 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r4 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r5 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenGetResponse
            java.lang.String r5 = r5.b()
            r4.<init>(r5)
            com.moloco.sdk.internal.client_metrics_data.c r5 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r15 = r5.b()
            r4.BsUTWEAMAI(r15, r8)
            com.moloco.sdk.internal.client_metrics_data.c r15 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r6 = r15.b()
            java.lang.String r7 = "bid_token_fetch_failed"
            r4.BsUTWEAMAI(r6, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r4)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
            long r13 = r4.toMillis(r13)
            int r6 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x0172
            com.moloco.sdk.acm.DxDJysLV5r r6 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r13 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenDurationTimeoutOneSecond
            java.lang.String r13 = r13.b()
            r6.<init>(r13)
            java.lang.String r13 = r5.b()
            r6.BsUTWEAMAI(r13, r8)
            java.lang.String r13 = r15.b()
            r6.BsUTWEAMAI(r13, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r6)
        L_0x0172:
            long r11 = r4.toMillis(r11)
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r4 < 0) goto L_0x0196
            com.moloco.sdk.acm.DxDJysLV5r r4 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r6 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenDurationTimeoutThreeSecond
            java.lang.String r6 = r6.b()
            r4.<init>(r6)
            java.lang.String r5 = r5.b()
            r4.BsUTWEAMAI(r5, r8)
            java.lang.String r5 = r15.b()
            r4.BsUTWEAMAI(r5, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r4)
        L_0x0196:
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r4 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_SIGNAL_COLLECTION_FAILED
            goto L_0x01f1
        L_0x0199:
            com.moloco.sdk.acm.HISPj7KHQ7 r4 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r4 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r5 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenGetResponse
            java.lang.String r5 = r5.b()
            r4.<init>(r5)
            com.moloco.sdk.internal.client_metrics_data.c r5 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r6 = r5.b()
            java.lang.String r7 = "success"
            r4.BsUTWEAMAI(r6, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r4)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
            long r13 = r4.toMillis(r13)
            int r6 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x01d3
            com.moloco.sdk.acm.DxDJysLV5r r6 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r8 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenDurationTimeoutOneSecond
            java.lang.String r8 = r8.b()
            r6.<init>(r8)
            java.lang.String r8 = r5.b()
            r6.BsUTWEAMAI(r8, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r6)
        L_0x01d3:
            long r11 = r4.toMillis(r11)
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r4 < 0) goto L_0x01f0
            com.moloco.sdk.acm.DxDJysLV5r r4 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r6 = com.moloco.sdk.internal.client_metrics_data.a.BidTokenDurationTimeoutThreeSecond
            java.lang.String r6 = r6.b()
            r4.<init>(r6)
            java.lang.String r5 = r5.b()
            r4.BsUTWEAMAI(r5, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r4)
        L_0x01f0:
            r4 = 0
        L_0x01f1:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Returning bid token result, hasError: "
            r5.<init>(r6)
            if (r4 == 0) goto L_0x01fc
            r6 = 1
            goto L_0x01fd
        L_0x01fc:
            r6 = 0
        L_0x01fd:
            r5.append(r6)
            java.lang.String r6 = ", SDK init complete: "
            r5.append(r6)
            boolean r6 = com.moloco.sdk.publisher.Moloco.isInitialized()
            r5.append(r6)
            java.lang.String r13 = r5.toString()
            r14 = 0
            r15 = 0
            java.lang.String r12 = "BidTokenHandlerImpl"
            r16 = 12
            r17 = 0
            r11 = r3
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            r1.onBidTokenResult(r2, r4)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.cWbN6pumKk.HISPj7KHQ7(com.moloco.sdk.publisher.MolocoBidTokenListener, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
