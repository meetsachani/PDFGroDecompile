package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.C4988OooooOO;
import com.moloco.sdk.internal.services.OooO0o;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MolocoInitStatus;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;

public final class OooOo00 {
    public static final MolocoInitStatus R7N8DF4OVS;
    public static final MolocoInitStatus cWbN6pumKk;
    public final C7031OooOo0o BsUTWEAMAI = C8503Oooooo0.HISPj7KHQ7((Object) null);
    public C4988OooooOO DxDJysLV5r;
    public final OooO0o HISPj7KHQ7;
    public final C7031OooOo0o Wja3o2vx62;
    public final C8492OoooOOO eyd3OXAZgV;

    static {
        Initialization initialization = Initialization.SUCCESS;
        R7N8DF4OVS = new MolocoInitStatus(initialization, "Already Initialized");
        cWbN6pumKk = new MolocoInitStatus(initialization, "Initialized");
    }

    public OooOo00(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "timeProviderService");
        this.HISPj7KHQ7 = oooO0o;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7((Object) null);
        this.Wja3o2vx62 = HISPj7KHQ72;
        this.eyd3OXAZgV = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ72);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x02a1  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(com.moloco.sdk.internal.publisher.OooOo00 r19, com.moloco.sdk.internal.OooOOO0 r20, long r21, com.moloco.sdk.internal.services.init.OyIbF7L6XB r23, com.moloco.sdk.acm.SJowARcXwM r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r25) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            r4 = r23
            r5 = r24
            r6 = r25
            r19.getClass()
            boolean r7 = r6 instanceof com.moloco.sdk.internal.publisher.v$d
            if (r7 == 0) goto L_0x0022
            r7 = r6
            com.moloco.sdk.internal.publisher.v$d r7 = (com.moloco.sdk.internal.publisher.v$d) r7
            int r8 = r7.h
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r8 & r9
            if (r10 == 0) goto L_0x0022
            int r8 = r8 - r9
            r7.h = r8
            goto L_0x0027
        L_0x0022:
            com.moloco.sdk.internal.publisher.v$d r7 = new com.moloco.sdk.internal.publisher.v$d
            r7.<init>(r0, r6)
        L_0x0027:
            java.lang.Object r6 = r7.f
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r9 = r7.h
            r10 = 0
            r11 = 5
            r12 = 4
            r13 = 3
            r14 = 2
            r15 = 1
            if (r9 == 0) goto L_0x00a1
            if (r9 == r15) goto L_0x0088
            if (r9 == r14) goto L_0x007b
            if (r9 == r13) goto L_0x005d
            if (r9 == r12) goto L_0x004c
            if (r9 != r11) goto L_0x0044
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x02d8
        L_0x0044:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004c:
            java.lang.Object r0 = r7.c
            com.moloco.sdk.OooooOO r0 = (com.moloco.sdk.C4988OooooOO) r0
            java.lang.Object r1 = r7.f6356b
            com.moloco.sdk.acm.SJowARcXwM r1 = (com.moloco.sdk.acm.SJowARcXwM) r1
            java.lang.Object r2 = r7.a
            com.moloco.sdk.internal.publisher.OooOo00 r2 = (com.moloco.sdk.internal.publisher.OooOo00) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0259
        L_0x005d:
            long r0 = r7.e
            java.lang.Object r2 = r7.d
            com.moloco.sdk.acm.SJowARcXwM r2 = (com.moloco.sdk.acm.SJowARcXwM) r2
            java.lang.Object r3 = r7.c
            com.moloco.sdk.internal.services.init.OyIbF7L6XB r3 = (com.moloco.sdk.internal.services.init.OyIbF7L6XB) r3
            java.lang.Object r4 = r7.f6356b
            com.moloco.sdk.internal.OooOOO0 r4 = (com.moloco.sdk.internal.OooOOO0) r4
            java.lang.Object r5 = r7.a
            com.moloco.sdk.internal.publisher.OooOo00 r5 = (com.moloco.sdk.internal.publisher.OooOo00) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r6 = r2
            r18 = r4
            r4 = r3
            r2 = r0
            r1 = r18
            goto L_0x01a4
        L_0x007b:
            java.lang.Object r0 = r7.f6356b
            com.moloco.sdk.acm.SJowARcXwM r0 = (com.moloco.sdk.acm.SJowARcXwM) r0
            java.lang.Object r1 = r7.a
            com.moloco.sdk.internal.OooOOO0 r1 = (com.moloco.sdk.internal.OooOOO0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x00f5
        L_0x0088:
            long r0 = r7.e
            java.lang.Object r2 = r7.c
            com.moloco.sdk.acm.SJowARcXwM r2 = (com.moloco.sdk.acm.SJowARcXwM) r2
            java.lang.Object r3 = r7.f6356b
            com.moloco.sdk.internal.services.init.OyIbF7L6XB r3 = (com.moloco.sdk.internal.services.init.OyIbF7L6XB) r3
            java.lang.Object r4 = r7.a
            com.moloco.sdk.internal.OooOOO0 r4 = (com.moloco.sdk.internal.OooOOO0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r5 = r2
            r18 = r4
            r4 = r3
            r2 = r0
            r1 = r18
            goto L_0x00bf
        L_0x00a1:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            boolean r6 = r1 instanceof com.moloco.sdk.internal.OooOO0O
            if (r6 == 0) goto L_0x0185
            kotlinx.coroutines.flow.OooOo0o r0 = r0.Wja3o2vx62
            com.moloco.sdk.publisher.Initialization r6 = com.moloco.sdk.publisher.Initialization.FAILURE
            r7.a = r1
            r7.f6356b = r4
            r7.c = r5
            r7.e = r2
            r7.h = r15
            r0.OooO0Oo(r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r8) goto L_0x00bf
            goto L_0x02da
        L_0x00bf:
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r6 = "InitializationHandler"
            java.lang.String r9 = "sdk init failed"
            r11 = 12
            r12 = 0
            r13 = 0
            r15 = 0
            r19 = r0
            r20 = r6
            r21 = r9
            r22 = r13
            r23 = r15
            r24 = r11
            r25 = r12
            com.moloco.sdk.internal.MolocoLogger.info$default(r19, r20, r21, r22, r23, r24, r25)
            r0 = r1
            com.moloco.sdk.internal.OooOO0O r0 = (com.moloco.sdk.internal.OooOO0O) r0
            java.lang.Object r0 = r0.HISPj7KHQ7
            com.moloco.sdk.internal.services.init.cWbN6pumKk r0 = (com.moloco.sdk.internal.services.init.cWbN6pumKk) r0
            r7.a = r1
            r7.f6356b = r5
            r7.c = r10
            r7.h = r14
            com.moloco.sdk.internal.services.init.OooO0O0 r4 = (com.moloco.sdk.internal.services.init.OooO0O0) r4
            kotlin.Unit r0 = r4.HISPj7KHQ7(r0, r2)
            if (r0 != r8) goto L_0x00f4
            goto L_0x02da
        L_0x00f4:
            r0 = r5
        L_0x00f5:
            com.moloco.sdk.internal.OooOO0O r1 = (com.moloco.sdk.internal.OooOO0O) r1
            java.lang.Object r1 = r1.HISPj7KHQ7
            com.moloco.sdk.internal.services.init.cWbN6pumKk r1 = (com.moloco.sdk.internal.services.init.cWbN6pumKk) r1
            boolean r2 = r1 instanceof com.moloco.sdk.internal.services.init.BsUTWEAMAI
            if (r2 == 0) goto L_0x013d
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r2 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.SDKInitFailure
            java.lang.String r3 = r3.b()
            r2.<init>(r3)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r4 = r3.b()
            com.moloco.sdk.internal.services.init.BsUTWEAMAI r1 = (com.moloco.sdk.internal.services.init.BsUTWEAMAI) r1
            com.moloco.sdk.internal.services.init.b r5 = r1.HISPj7KHQ7
            java.lang.String r5 = r5.name()
            r2.BsUTWEAMAI(r4, r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r2)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r2 = r2.b()
            java.lang.String r4 = "failure"
            r0.R7N8DF4OVS(r2, r4)
            java.lang.String r2 = r3.b()
            com.moloco.sdk.internal.services.init.b r1 = r1.HISPj7KHQ7
            java.lang.String r1 = r1.name()
            r0.R7N8DF4OVS(r2, r1)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r0)
            goto L_0x02d8
        L_0x013d:
            boolean r2 = r1 instanceof com.moloco.sdk.internal.services.init.R7N8DF4OVS
            if (r2 == 0) goto L_0x017f
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r2 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.SDKInitFailure
            java.lang.String r3 = r3.b()
            r2.<init>(r3)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r4 = r3.b()
            com.moloco.sdk.internal.services.init.R7N8DF4OVS r1 = (com.moloco.sdk.internal.services.init.R7N8DF4OVS) r1
            int r5 = r1.HISPj7KHQ7
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r2.BsUTWEAMAI(r4, r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r2)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r2 = r2.b()
            java.lang.String r4 = "failure"
            r0.R7N8DF4OVS(r2, r4)
            java.lang.String r2 = r3.b()
            int r1 = r1.HISPj7KHQ7
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.R7N8DF4OVS(r2, r1)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r0)
            goto L_0x02d8
        L_0x017f:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L_0x0185:
            boolean r6 = r1 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r6 == 0) goto L_0x02db
            kotlinx.coroutines.flow.OooOo0o r6 = r0.Wja3o2vx62
            com.moloco.sdk.publisher.Initialization r9 = com.moloco.sdk.publisher.Initialization.SUCCESS
            r7.a = r0
            r7.f6356b = r1
            r7.c = r4
            r7.d = r5
            r7.e = r2
            r7.h = r13
            r6.OooO0Oo(r9)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            if (r6 != r8) goto L_0x01a2
            goto L_0x02da
        L_0x01a2:
            r6 = r5
            r5 = r0
        L_0x01a4:
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r9 = "InitializationHandler"
            java.lang.String r13 = "sdk init success"
            r14 = 12
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = r0
            r20 = r9
            r21 = r13
            r22 = r16
            r23 = r17
            r24 = r14
            r25 = r15
            com.moloco.sdk.internal.MolocoLogger.info$default(r19, r20, r21, r22, r23, r24, r25)
            com.moloco.sdk.internal.OooOO0o r1 = (com.moloco.sdk.internal.C6861OooOO0o) r1
            java.lang.Object r1 = r1.HISPj7KHQ7
            com.moloco.sdk.OooooOO r1 = (com.moloco.sdk.C4988OooooOO) r1
            r5.DxDJysLV5r = r1
            r7.a = r5
            r7.f6356b = r6
            r7.c = r1
            r7.d = r10
            r7.h = r12
            com.moloco.sdk.internal.services.init.OooO0O0 r4 = (com.moloco.sdk.internal.services.init.OooO0O0) r4
            r4.getClass()
            java.lang.String r9 = "https://sdkopmetrics-us.dsp-api.moloco.com/v1/tracking/init"
            java.lang.String r12 = "InitTrackingApi"
            java.lang.String r13 = "Reporting InitTracking success"
            r14 = 4
            r15 = 0
            r16 = 0
            r19 = r0
            r20 = r12
            r21 = r13
            r22 = r16
            r23 = r14
            r24 = r15
            com.moloco.sdk.internal.MolocoLogger.debug$default(r19, r20, r21, r22, r23, r24)     // Catch:{ Exception -> 0x0234 }
            android.net.Uri r0 = android.net.Uri.parse(r9)     // Catch:{ Exception -> 0x0234 }
            android.net.Uri$Builder r0 = r0.buildUpon()     // Catch:{ Exception -> 0x0234 }
            android.net.Uri r0 = r0.build()     // Catch:{ Exception -> 0x0234 }
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.eyd3OXAZgV r4 = r4.HISPj7KHQ7     // Catch:{ Exception -> 0x0234 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0234 }
            java.lang.String r9 = "preparedUrl.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)     // Catch:{ Exception -> 0x0234 }
            com.moloco.sdk.o0ooOO0 r9 = com.moloco.sdk.o0ooOOo.BsUTWEAMAI()     // Catch:{ Exception -> 0x0234 }
            r9.Wja3o2vx62(r2)     // Catch:{ Exception -> 0x0234 }
            com.moloco.sdk.o00oO0o r2 = com.moloco.sdk.o00oO0O.Wja3o2vx62()     // Catch:{ Exception -> 0x0234 }
            com.google.protobuf.OooOooO r2 = r2.build()     // Catch:{ Exception -> 0x0234 }
            com.moloco.sdk.o00oO0O r2 = (com.moloco.sdk.o00oO0O) r2     // Catch:{ Exception -> 0x0234 }
            r9.eyd3OXAZgV(r2)     // Catch:{ Exception -> 0x0234 }
            com.google.protobuf.OooOooO r2 = r9.build()     // Catch:{ Exception -> 0x0234 }
            com.moloco.sdk.o0ooOOo r2 = (com.moloco.sdk.o0ooOOo) r2     // Catch:{ Exception -> 0x0234 }
            byte[] r2 = r2.toByteArray()     // Catch:{ Exception -> 0x0234 }
            java.lang.String r3 = "newBuilder().apply {\n   …  }.build().toByteArray()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ Exception -> 0x0234 }
            oOOO0O0O.oO0O0O.DxDJysLV5r r3 = oOOO0O0O.oO0O0O.Wja3o2vx62.Wja3o2vx62()     // Catch:{ Exception -> 0x0234 }
            r4.HISPj7KHQ7(r0, r2, r3, r10)     // Catch:{ Exception -> 0x0234 }
            goto L_0x0250
        L_0x0234:
            r0 = move-exception
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r3 = "InitTrackingApi"
            java.lang.String r4 = "Failed to send notifySuccess post request"
            r9 = 0
            r12 = 0
            r13 = 8
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r0
            r23 = r12
            r24 = r13
            r25 = r9
            com.moloco.sdk.internal.MolocoLogger.error$default(r19, r20, r21, r22, r23, r24, r25)
        L_0x0250:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r8) goto L_0x0256
            goto L_0x02da
        L_0x0256:
            r0 = r1
            r2 = r5
            r1 = r6
        L_0x0259:
            com.moloco.sdk.acm.HISPj7KHQ7 r3 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r3 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r4 = com.moloco.sdk.internal.client_metrics_data.a.SDKInitSuccess
            java.lang.String r4 = r4.b()
            r3.<init>(r4)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.Country
            java.lang.String r5 = r4.b()
            java.lang.String r6 = r0.BsUTWEAMAI()
            java.lang.String r9 = "countryIso2Code"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r9)
            r3.BsUTWEAMAI(r5, r6)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r3)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r3 = r3.b()
            java.lang.String r5 = "success"
            r1.R7N8DF4OVS(r3, r5)
            java.lang.String r3 = r4.b()
            java.lang.String r4 = r0.BsUTWEAMAI()
            java.lang.String r5 = "countryIso2Code"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            r1.R7N8DF4OVS(r3, r4)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r1)
            kotlinx.coroutines.flow.OooOo0o r1 = r2.BsUTWEAMAI
            com.moloco.sdk.service_locator.R7N8DF4OVS r2 = com.moloco.sdk.service_locator.R7N8DF4OVS.HISPj7KHQ7
            com.moloco.sdk.internal.SJowARcXwM r3 = com.moloco.sdk.service_locator.R7N8DF4OVS.Wja3o2vx62
            if (r3 != 0) goto L_0x02c5
            monitor-enter(r2)
            com.moloco.sdk.internal.SJowARcXwM r3 = com.moloco.sdk.service_locator.R7N8DF4OVS.Wja3o2vx62     // Catch:{ all -> 0x02bf }
            if (r3 != 0) goto L_0x02c1
            com.moloco.sdk.internal.SJowARcXwM r3 = new com.moloco.sdk.internal.SJowARcXwM     // Catch:{ all -> 0x02bf }
            com.moloco.sdk.internal.services.events.HISPj7KHQ7 r4 = com.moloco.sdk.service_locator.OooO0O0.HISPj7KHQ7()     // Catch:{ all -> 0x02bf }
            com.moloco.sdk.internal.services.OooOOO0 r5 = new com.moloco.sdk.internal.services.OooOOO0     // Catch:{ all -> 0x02bf }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOo r6 = com.moloco.sdk.service_locator.SJowARcXwM.HISPj7KHQ7()     // Catch:{ all -> 0x02bf }
            com.moloco.sdk.internal.services.events.HISPj7KHQ7 r9 = com.moloco.sdk.service_locator.OooO0O0.HISPj7KHQ7()     // Catch:{ all -> 0x02bf }
            r5.<init>(r6, r9)     // Catch:{ all -> 0x02bf }
            r3.<init>(r0, r4, r5)     // Catch:{ all -> 0x02bf }
            com.moloco.sdk.service_locator.R7N8DF4OVS.Wja3o2vx62 = r3     // Catch:{ all -> 0x02bf }
            goto L_0x02c1
        L_0x02bf:
            r0 = move-exception
            goto L_0x02c3
        L_0x02c1:
            monitor-exit(r2)
            goto L_0x02c5
        L_0x02c3:
            monitor-exit(r2)
            throw r0
        L_0x02c5:
            r7.a = r10
            r7.f6356b = r10
            r7.c = r10
            r7.h = r11
            r1.getClass()
            r1.OooO0o0(r10, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r8) goto L_0x02d8
            goto L_0x02da
        L_0x02d8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x02da:
            return r8
        L_0x02db:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.OooOo00.HISPj7KHQ7(com.moloco.sdk.internal.publisher.OooOo00, com.moloco.sdk.internal.OooOOO0, long, com.moloco.sdk.internal.services.init.OyIbF7L6XB, com.moloco.sdk.acm.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(java.lang.String r17, com.moloco.sdk.publisher.MediationInfo r18, com.moloco.sdk.internal.services.init.OyIbF7L6XB r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r16 = this;
            r6 = r16
            r0 = r20
            boolean r1 = r0 instanceof com.moloco.sdk.internal.publisher.v$e
            if (r1 == 0) goto L_0x0018
            r1 = r0
            com.moloco.sdk.internal.publisher.v$e r1 = (com.moloco.sdk.internal.publisher.v$e) r1
            int r2 = r1.e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0018
            int r2 = r2 - r3
            r1.e = r2
        L_0x0016:
            r7 = r1
            goto L_0x001e
        L_0x0018:
            com.moloco.sdk.internal.publisher.v$e r1 = new com.moloco.sdk.internal.publisher.v$e
            r1.<init>(r6, r0)
            goto L_0x0016
        L_0x001e:
            java.lang.Object r0 = r7.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.e
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0050
            if (r1 == r4) goto L_0x0044
            if (r1 == r3) goto L_0x003b
            if (r1 != r2) goto L_0x0033
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x0091
        L_0x0033:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003b:
            java.lang.Object r1 = r7.a
            com.moloco.sdk.internal.services.init.BsUTWEAMAI r1 = (com.moloco.sdk.internal.services.init.BsUTWEAMAI) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00ed
        L_0x0044:
            java.lang.Object r1 = r7.f6357b
            com.moloco.sdk.internal.services.init.BsUTWEAMAI r1 = (com.moloco.sdk.internal.services.init.BsUTWEAMAI) r1
            java.lang.Object r2 = r7.a
            com.moloco.sdk.internal.publisher.OooOo00 r2 = (com.moloco.sdk.internal.publisher.OooOo00) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00bb
        L_0x0050:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r12 = 0
            r13 = 0
            java.lang.String r10 = "InitializationHandler"
            java.lang.String r11 = "initialize()"
            r14 = 12
            r15 = 0
            r9 = r0
            com.moloco.sdk.internal.MolocoLogger.info$default(r9, r10, r11, r12, r13, r14, r15)
            com.moloco.sdk.acm.HISPj7KHQ7 r1 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r1 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r5 = com.moloco.sdk.internal.client_metrics_data.a.SDKInitAttempt
            java.lang.String r5 = r5.b()
            r1.<init>(r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r1)
            com.moloco.sdk.service_locator.OyIbF7L6XB.Wja3o2vx62()     // Catch:{ IllegalStateException -> 0x0092 }
            r7.e = r2
            kotlinx.coroutines.eyd3OXAZgV r9 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.internal.publisher.v$f r10 = new com.moloco.sdk.internal.publisher.v$f
            r5 = 0
            r0 = r10
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r9, r10, r7)
            if (r0 != r8) goto L_0x0091
            return r8
        L_0x0091:
            return r0
        L_0x0092:
            r12 = 0
            r13 = 0
            java.lang.String r10 = "InitializationHandler"
            java.lang.String r11 = "PersistentHttpRequest is not available, failing to initialize"
            r14 = 12
            r15 = 0
            r9 = r0
            com.moloco.sdk.internal.MolocoLogger.error$default(r9, r10, r11, r12, r13, r14, r15)
            com.moloco.sdk.internal.services.init.BsUTWEAMAI r0 = new com.moloco.sdk.internal.services.init.BsUTWEAMAI
            com.moloco.sdk.internal.services.init.b r1 = com.moloco.sdk.internal.services.init.b.PersistentHttpUnavailableError
            r0.<init>(r1)
            r7.a = r6
            r7.f6357b = r0
            r7.e = r4
            r1 = 0
            r4 = r19
            com.moloco.sdk.internal.services.init.OooO0O0 r4 = (com.moloco.sdk.internal.services.init.OooO0O0) r4
            kotlin.Unit r1 = r4.HISPj7KHQ7(r0, r1)
            if (r1 != r8) goto L_0x00b9
            return r8
        L_0x00b9:
            r1 = r0
            r2 = r6
        L_0x00bb:
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r0 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r4 = com.moloco.sdk.internal.client_metrics_data.a.SDKInitFailure
            java.lang.String r4 = r4.b()
            r0.<init>(r4)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r4 = r4.b()
            com.moloco.sdk.internal.services.init.b r5 = r1.HISPj7KHQ7
            java.lang.String r5 = r5.name()
            r0.BsUTWEAMAI(r4, r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r0)
            kotlinx.coroutines.flow.OooOo0o r0 = r2.Wja3o2vx62
            com.moloco.sdk.publisher.Initialization r2 = com.moloco.sdk.publisher.Initialization.FAILURE
            r7.a = r1
            r4 = 0
            r7.f6357b = r4
            r7.e = r3
            r0.OooO0Oo(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r8) goto L_0x00ed
            return r8
        L_0x00ed:
            com.moloco.sdk.internal.OooOO0O r0 = new com.moloco.sdk.internal.OooOO0O
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.OooOo00.Wja3o2vx62(java.lang.String, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.internal.services.init.OyIbF7L6XB, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.moloco.sdk.internal.publisher.v$b
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.moloco.sdk.internal.publisher.v$b r0 = (com.moloco.sdk.internal.publisher.v$b) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.c = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.publisher.v$b r0 = new com.moloco.sdk.internal.publisher.v$b
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0051
        L_0x0027:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r7 = 0
            r8 = 0
            java.lang.String r5 = "InitializationHandler"
            java.lang.String r6 = "Moloco SDK awaiting init to receive AdFactory"
            r9 = 12
            r10 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r4, r5, r6, r7, r8, r9, r10)
            com.moloco.sdk.internal.publisher.v$c r12 = new com.moloco.sdk.internal.publisher.v$c
            r2 = 0
            r12.<init>(r2)
            r0.c = r3
            kotlinx.coroutines.flow.OooOo0o r2 = r11.BsUTWEAMAI
            java.lang.Object r12 = kotlinx.coroutines.flow.BsUTWEAMAI.OooO00o(r2, r12, r0)
            if (r12 != r1) goto L_0x0051
            return r1
        L_0x0051:
            java.lang.String r0 = "null cannot be cast to non-null type com.moloco.sdk.internal.AdFactory"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r12, r0)
            com.moloco.sdk.internal.BsUTWEAMAI r12 = (com.moloco.sdk.internal.BsUTWEAMAI) r12
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r3 = 0
            r4 = 0
            java.lang.String r1 = "InitializationHandler"
            java.lang.String r2 = "Moloco SDK init completed, AdFactory received"
            r5 = 12
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r0, r1, r2, r3, r4, r5, r6)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.OooOo00.eyd3OXAZgV(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
