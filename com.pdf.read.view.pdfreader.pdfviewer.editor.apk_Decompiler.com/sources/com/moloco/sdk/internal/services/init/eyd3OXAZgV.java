package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.internal.services.C6899OooO0o0;
import com.moloco.sdk.internal.services.OooO;
import com.moloco.sdk.internal.services.usertracker.Wja3o2vx62;
import io.ktor.client.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV {
    public final Uri BsUTWEAMAI = Uri.parse(BuildConfig.MOLOCO_ENDPOINT_INIT_CONFIG);
    public final HISPj7KHQ7 DxDJysLV5r;
    public final C6899OooO0o0 HISPj7KHQ7;
    public final OooO Wja3o2vx62;
    public final Wja3o2vx62 eyd3OXAZgV;

    public eyd3OXAZgV(C6899OooO0o0 oooO0o0, OooO oooO, Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oooO0o0, "deviceInfoService");
        C8255OooO0o0.OooOOO0(oooO, "appInfoService");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "userTrackerService");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "httpClient");
        this.HISPj7KHQ7 = oooO0o0;
        this.Wja3o2vx62 = oooO;
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = hISPj7KHQ7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0145 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0157 A[Catch:{ Exception -> 0x0193 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0197 A[SYNTHETIC, Splitter:B:53:0x0197] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0244  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(java.lang.String r24, com.moloco.sdk.publisher.MediationInfo r25, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r26) {
        /*
            r23 = this;
            r1 = r23
            r0 = r26
            java.lang.String r2 = "SDK Init failed with status code: "
            java.lang.String r3 = "http status "
            java.lang.String r4 = "Requesting Init with appKey: "
            boolean r5 = r0 instanceof com.moloco.sdk.internal.services.init.e$a
            if (r5 == 0) goto L_0x001d
            r5 = r0
            com.moloco.sdk.internal.services.init.e$a r5 = (com.moloco.sdk.internal.services.init.e$a) r5
            int r6 = r5.i
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L_0x001d
            int r6 = r6 - r7
            r5.i = r6
            goto L_0x0022
        L_0x001d:
            com.moloco.sdk.internal.services.init.e$a r5 = new com.moloco.sdk.internal.services.init.e$a
            r5.<init>(r1, r0)
        L_0x0022:
            java.lang.Object r0 = r5.g
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r7 = r5.i
            r8 = 3
            r9 = 2
            r10 = 1
            java.lang.String r11 = "failure"
            if (r7 == 0) goto L_0x0082
            if (r7 == r10) goto L_0x005d
            if (r7 == r9) goto L_0x004a
            if (r7 != r8) goto L_0x0042
            java.lang.Object r2 = r5.f6391b
            com.moloco.sdk.acm.SJowARcXwM r2 = (com.moloco.sdk.acm.SJowARcXwM) r2
            java.lang.Object r3 = r5.a
            com.moloco.sdk.internal.services.init.eyd3OXAZgV r3 = (com.moloco.sdk.internal.services.init.eyd3OXAZgV) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x018d }
            goto L_0x0181
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004a:
            java.lang.Object r4 = r5.f6391b
            com.moloco.sdk.acm.SJowARcXwM r4 = (com.moloco.sdk.acm.SJowARcXwM) r4
            java.lang.Object r7 = r5.a
            com.moloco.sdk.internal.services.init.eyd3OXAZgV r7 = (com.moloco.sdk.internal.services.init.eyd3OXAZgV) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x0058 }
            r13 = r4
            goto L_0x0147
        L_0x0058:
            r0 = move-exception
            r2 = r4
            r3 = r7
            goto L_0x018e
        L_0x005d:
            java.lang.Object r7 = r5.f
            com.moloco.sdk.internal.services.OooO0oO r7 = (com.moloco.sdk.internal.services.C6900OooO0oO) r7
            java.lang.Object r10 = r5.e
            com.moloco.sdk.internal.services.OooOOOO r10 = (com.moloco.sdk.internal.services.OooOOOO) r10
            java.lang.Object r13 = r5.d
            com.moloco.sdk.acm.SJowARcXwM r13 = (com.moloco.sdk.acm.SJowARcXwM) r13
            java.lang.Object r14 = r5.c
            com.moloco.sdk.publisher.MediationInfo r14 = (com.moloco.sdk.publisher.MediationInfo) r14
            java.lang.Object r15 = r5.f6391b
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r8 = r5.a
            com.moloco.sdk.internal.services.init.eyd3OXAZgV r8 = (com.moloco.sdk.internal.services.init.eyd3OXAZgV) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x007e }
            r22 = r15
            r15 = r14
            r14 = r22
            goto L_0x00bb
        L_0x007e:
            r0 = move-exception
            r5 = r0
            goto L_0x023d
        L_0x0082:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.d r0 = com.moloco.sdk.internal.client_metrics_data.d.SDKInitHttpRequest
            java.lang.String r0 = r0.b()
            com.moloco.sdk.acm.SJowARcXwM r13 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r0)
            com.moloco.sdk.internal.services.OooO0o0 r0 = r1.HISPj7KHQ7     // Catch:{ Exception -> 0x023a }
            com.moloco.sdk.internal.services.OooOOOO r0 = r0.HISPj7KHQ7()     // Catch:{ Exception -> 0x023a }
            com.moloco.sdk.internal.services.OooO r7 = r1.Wja3o2vx62     // Catch:{ Exception -> 0x023a }
            com.moloco.sdk.internal.services.OooO0oO r7 = r7.HISPj7KHQ7()     // Catch:{ Exception -> 0x023a }
            com.moloco.sdk.internal.services.usertracker.Wja3o2vx62 r8 = r1.eyd3OXAZgV     // Catch:{ Exception -> 0x023a }
            r5.a = r1     // Catch:{ Exception -> 0x023a }
            r14 = r24
            r5.f6391b = r14     // Catch:{ Exception -> 0x023a }
            r15 = r25
            r5.c = r15     // Catch:{ Exception -> 0x023a }
            r5.d = r13     // Catch:{ Exception -> 0x023a }
            r5.e = r0     // Catch:{ Exception -> 0x023a }
            r5.f = r7     // Catch:{ Exception -> 0x023a }
            r5.i = r10     // Catch:{ Exception -> 0x023a }
            java.lang.Object r8 = r8.HISPj7KHQ7(r5)     // Catch:{ Exception -> 0x023a }
            if (r8 != r6) goto L_0x00b8
            return r6
        L_0x00b8:
            r10 = r0
            r0 = r8
            r8 = r1
        L_0x00bb:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x007e }
            com.moloco.sdk.internal.MolocoLogger r16 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x007e }
            java.lang.String r17 = "InitApi"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x007e }
            r9.<init>(r4)     // Catch:{ Exception -> 0x007e }
            r9.append(r14)     // Catch:{ Exception -> 0x007e }
            java.lang.String r4 = ", mref: "
            r9.append(r4)     // Catch:{ Exception -> 0x007e }
            r9.append(r0)     // Catch:{ Exception -> 0x007e }
            java.lang.String r4 = ", url: "
            r9.append(r4)     // Catch:{ Exception -> 0x007e }
            android.net.Uri r4 = r8.BsUTWEAMAI     // Catch:{ Exception -> 0x007e }
            r9.append(r4)     // Catch:{ Exception -> 0x007e }
            java.lang.String r18 = r9.toString()     // Catch:{ Exception -> 0x007e }
            r21 = 0
            r19 = 0
            r20 = 4
            com.moloco.sdk.internal.MolocoLogger.debug$default(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x007e }
            io.ktor.client.HISPj7KHQ7 r4 = r8.DxDJysLV5r     // Catch:{ Exception -> 0x007e }
            android.net.Uri r9 = r8.BsUTWEAMAI     // Catch:{ Exception -> 0x007e }
            android.net.Uri$Builder r9 = r9.buildUpon()     // Catch:{ Exception -> 0x007e }
            java.lang.String r12 = "app_key"
            android.net.Uri$Builder r9 = r9.appendQueryParameter(r12, r14)     // Catch:{ Exception -> 0x007e }
            java.lang.String r12 = "rid"
            android.net.Uri$Builder r0 = r9.appendQueryParameter(r12, r0)     // Catch:{ Exception -> 0x007e }
            android.net.Uri r0 = r0.build()     // Catch:{ Exception -> 0x007e }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x007e }
            java.lang.String r9 = "endpointUri.buildUpon()\n…              .toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)     // Catch:{ Exception -> 0x007e }
            io.ktor.client.request.Wja3o2vx62 r9 = new io.ktor.client.request.Wja3o2vx62     // Catch:{ Exception -> 0x007e }
            r9.<init>()     // Catch:{ Exception -> 0x007e }
            io.ktor.client.request.eyd3OXAZgV.Wja3o2vx62(r9, r0)     // Catch:{ Exception -> 0x007e }
            com.moloco.sdk.internal.services.init.e$c r0 = new com.moloco.sdk.internal.services.init.e$c     // Catch:{ Exception -> 0x007e }
            r0.<init>(r8, r10, r15, r7)     // Catch:{ Exception -> 0x007e }
            io.ktor.client.request.eyd3OXAZgV.HISPj7KHQ7(r9, r0)     // Catch:{ Exception -> 0x007e }
            com.moloco.sdk.xenoss.sdkdevkit.android.core.a$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.core.a$a     // Catch:{ Exception -> 0x007e }
            r14 = 3000(0xbb8, double:1.482E-320)
            r0.<init>(r14)     // Catch:{ Exception -> 0x007e }
            oOOO0O0O.oO0O00o0.OooOo.eyd3OXAZgV(r9, r0)     // Catch:{ Exception -> 0x007e }
            oOOO0O0O.oO0O0O.OooOOO0 r0 = oOOO0O0O.oO0O0O.OooOOO0.Get     // Catch:{ Exception -> 0x007e }
            r9.OooO0o0(r0)     // Catch:{ Exception -> 0x007e }
            io.ktor.client.statement.Wja3o2vx62 r0 = new io.ktor.client.statement.Wja3o2vx62     // Catch:{ Exception -> 0x007e }
            r0.<init>(r9, r4)     // Catch:{ Exception -> 0x007e }
            r5.a = r8     // Catch:{ Exception -> 0x007e }
            r5.f6391b = r13     // Catch:{ Exception -> 0x007e }
            r4 = 0
            r5.c = r4     // Catch:{ Exception -> 0x007e }
            r5.d = r4     // Catch:{ Exception -> 0x007e }
            r5.e = r4     // Catch:{ Exception -> 0x007e }
            r5.f = r4     // Catch:{ Exception -> 0x007e }
            r4 = 2
            r5.i = r4     // Catch:{ Exception -> 0x007e }
            java.lang.Object r0 = r0.eyd3OXAZgV(r5)     // Catch:{ Exception -> 0x007e }
            if (r0 != r6) goto L_0x0146
            return r6
        L_0x0146:
            r7 = r8
        L_0x0147:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r0     // Catch:{ Exception -> 0x0193 }
            oOOO0O0O.oO0O0O.OooOOOO r4 = r0.R7N8DF4OVS()     // Catch:{ Exception -> 0x0193 }
            oOOO0O0O.oO0O0O.OooOOOO r8 = oOOO0O0O.oO0O0O.OooOOOO.OK     // Catch:{ Exception -> 0x0193 }
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r8)     // Catch:{ Exception -> 0x0193 }
            if (r8 == 0) goto L_0x0197
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Result     // Catch:{ Exception -> 0x0193 }
            java.lang.String r2 = r2.b()     // Catch:{ Exception -> 0x0193 }
            java.lang.String r3 = "success"
            r13.R7N8DF4OVS(r2, r3)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r13)     // Catch:{ Exception -> 0x0193 }
            kotlinx.coroutines.eyd3OXAZgV r2 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.services.init.e$b r3 = new com.moloco.sdk.internal.services.init.e$b     // Catch:{ Exception -> 0x0193 }
            r4 = 0
            r3.<init>(r0, r4)     // Catch:{ Exception -> 0x0193 }
            r5.a = r7     // Catch:{ Exception -> 0x0193 }
            r5.f6391b = r13     // Catch:{ Exception -> 0x0193 }
            r0 = 3
            r5.i = r0     // Catch:{ Exception -> 0x0193 }
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r3, r5)     // Catch:{ Exception -> 0x0193 }
            if (r0 != r6) goto L_0x017f
            return r6
        L_0x017f:
            r3 = r7
            r2 = r13
        L_0x0181:
            java.lang.String r4 = "response = httpClient.ge…                        }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r4)     // Catch:{ Exception -> 0x018d }
            com.moloco.sdk.internal.OooOO0o r4 = new com.moloco.sdk.internal.OooOO0o     // Catch:{ Exception -> 0x018d }
            r4.<init>(r0)     // Catch:{ Exception -> 0x018d }
            goto L_0x0239
        L_0x018d:
            r0 = move-exception
        L_0x018e:
            r5 = r0
            r13 = r2
            r8 = r3
            goto L_0x023d
        L_0x0193:
            r0 = move-exception
            r3 = r7
            r2 = r13
            goto L_0x018e
        L_0x0197:
            oOOO0O0O.oO0O0O.OooOOOO r0 = oOOO0O0O.oO0O0O.OooOOOO.NotFound     // Catch:{ Exception -> 0x0193 }
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r0)     // Catch:{ Exception -> 0x0193 }
            if (r0 == 0) goto L_0x01f0
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Result     // Catch:{ Exception -> 0x0193 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0193 }
            r13.R7N8DF4OVS(r0, r11)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Reason     // Catch:{ Exception -> 0x0193 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0193 }
            int r2 = r4.OooO0oo()     // Catch:{ Exception -> 0x0193 }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x0193 }
            r13.R7N8DF4OVS(r0, r2)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r13)     // Catch:{ Exception -> 0x0193 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0193 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x0193 }
            r0.append(r4)     // Catch:{ Exception -> 0x0193 }
            java.lang.String r2 = ": App not found or AppKey is not correct"
            r0.append(r2)     // Catch:{ Exception -> 0x0193 }
            java.lang.String r16 = r0.toString()     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.MolocoLogger r14 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0193 }
            java.lang.String r15 = "InitApi"
            r17 = 0
            r18 = 0
            r19 = 12
            r20 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.OooOO0O r0 = new com.moloco.sdk.internal.OooOO0O     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.services.init.R7N8DF4OVS r2 = new com.moloco.sdk.internal.services.init.R7N8DF4OVS     // Catch:{ Exception -> 0x0193 }
            int r3 = r4.OooO0oo()     // Catch:{ Exception -> 0x0193 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0193 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0193 }
        L_0x01ee:
            r4 = r0
            goto L_0x0239
        L_0x01f0:
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Result     // Catch:{ Exception -> 0x0193 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0193 }
            r13.R7N8DF4OVS(r0, r11)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.client_metrics_data.c r0 = com.moloco.sdk.internal.client_metrics_data.c.Reason     // Catch:{ Exception -> 0x0193 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0193 }
            int r3 = r4.OooO0oo()     // Catch:{ Exception -> 0x0193 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0193 }
            r13.R7N8DF4OVS(r0, r3)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r13)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.MolocoLogger r14 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0193 }
            java.lang.String r15 = "InitApi"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0193 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0193 }
            r0.append(r4)     // Catch:{ Exception -> 0x0193 }
            java.lang.String r16 = r0.toString()     // Catch:{ Exception -> 0x0193 }
            r17 = 0
            r18 = 0
            r19 = 12
            r20 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.OooOO0O r0 = new com.moloco.sdk.internal.OooOO0O     // Catch:{ Exception -> 0x0193 }
            com.moloco.sdk.internal.services.init.R7N8DF4OVS r2 = new com.moloco.sdk.internal.services.init.R7N8DF4OVS     // Catch:{ Exception -> 0x0193 }
            int r3 = r4.OooO0oo()     // Catch:{ Exception -> 0x0193 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0193 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0193 }
            goto L_0x01ee
        L_0x0239:
            return r4
        L_0x023a:
            r0 = move-exception
            r5 = r0
            r8 = r1
        L_0x023d:
            r8.getClass()
            boolean r0 = r5 instanceof io.ktor.client.plugins.HttpRequestTimeoutException
            if (r0 == 0) goto L_0x0247
            com.moloco.sdk.internal.services.init.b r0 = com.moloco.sdk.internal.services.init.b.RequestTimeout
            goto L_0x025e
        L_0x0247:
            boolean r0 = r5 instanceof javax.net.ssl.SSLHandshakeException
            if (r0 == 0) goto L_0x024e
            com.moloco.sdk.internal.services.init.b r0 = com.moloco.sdk.internal.services.init.b.HttpSslError
            goto L_0x025e
        L_0x024e:
            boolean r0 = r5 instanceof java.net.SocketException
            if (r0 == 0) goto L_0x0255
            com.moloco.sdk.internal.services.init.b r0 = com.moloco.sdk.internal.services.init.b.HttpSocketError
            goto L_0x025e
        L_0x0255:
            boolean r0 = r5 instanceof java.net.UnknownHostException
            if (r0 == 0) goto L_0x025c
            com.moloco.sdk.internal.services.init.b r0 = com.moloco.sdk.internal.services.init.b.UnknownHostHttpError
            goto L_0x025e
        L_0x025c:
            com.moloco.sdk.internal.services.init.b r0 = com.moloco.sdk.internal.services.init.b.Unknown
        L_0x025e:
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r7 = 8
            r8 = 0
            java.lang.String r3 = "InitApi"
            java.lang.String r4 = "SDK Init failed with client exception"
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r2, r3, r4, r5, r6, r7, r8)
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r2 = r2.b()
            r13.R7N8DF4OVS(r2, r11)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r2 = r2.b()
            java.lang.String r3 = r0.name()
            r13.R7N8DF4OVS(r2, r3)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r13)
            com.moloco.sdk.internal.OooOO0O r2 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.internal.services.init.BsUTWEAMAI r3 = new com.moloco.sdk.internal.services.init.BsUTWEAMAI
            r3.<init>(r0)
            r2.<init>(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.eyd3OXAZgV.HISPj7KHQ7(java.lang.String, com.moloco.sdk.publisher.MediationInfo, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
