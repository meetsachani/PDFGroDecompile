package com.moloco.sdk.internal.services.bidtoken;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import kotlinx.coroutines.sync.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;

public final class OooO00o {
    public final OooOO0 HISPj7KHQ7;
    public final OooO0o Wja3o2vx62;
    public final Wja3o2vx62 eyd3OXAZgV = C8596eyd3OXAZgV.HISPj7KHQ7();

    public OooO00o(OooOO0 oooOO0, OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooOO0, "serverBidTokenService");
        this.HISPj7KHQ7 = oooOO0;
        this.Wja3o2vx62 = oooO0o;
    }

    public static void Wja3o2vx62(SJowARcXwM sJowARcXwM, String str) {
        if (str != null) {
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.BidTokenFetch.b());
            c cVar = c.Result;
            dxDJysLV5r.BsUTWEAMAI(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            c cVar2 = c.Reason;
            dxDJysLV5r.BsUTWEAMAI(cVar2.b(), str);
            HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            sJowARcXwM.R7N8DF4OVS(cVar.b(), LoginLogger.EVENT_EXTRAS_FAILURE);
            sJowARcXwM.R7N8DF4OVS(cVar2.b(), str);
            HISPj7KHQ7.OooO0oo(sJowARcXwM);
            return;
        }
        HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(a.BidTokenFetch.b());
        c cVar3 = c.Result;
        dxDJysLV5r2.BsUTWEAMAI(cVar3.b(), "success");
        HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
        sJowARcXwM.R7N8DF4OVS(cVar3.b(), "success");
        HISPj7KHQ7.OooO0oo(sJowARcXwM);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b6 A[Catch:{ all -> 0x0066 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d6 A[Catch:{ all -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00df A[Catch:{ all -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f4 A[Catch:{ all -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            boolean r2 = r0 instanceof com.moloco.sdk.internal.services.bidtoken.m$a
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.moloco.sdk.internal.services.bidtoken.m$a r2 = (com.moloco.sdk.internal.services.bidtoken.m$a) r2
            int r3 = r2.g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.g = r3
            goto L_0x001c
        L_0x0017:
            com.moloco.sdk.internal.services.bidtoken.m$a r2 = new com.moloco.sdk.internal.services.bidtoken.m$a
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.e
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.g
            r5 = 3
            r6 = 2
            r7 = 1
            java.lang.String r8 = ""
            r9 = 0
            if (r4 == 0) goto L_0x0075
            if (r4 == r7) goto L_0x0069
            if (r4 == r6) goto L_0x0056
            if (r4 != r5) goto L_0x004e
            java.lang.Object r3 = r2.d
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r2.c
            com.moloco.sdk.acm.SJowARcXwM r4 = (com.moloco.sdk.acm.SJowARcXwM) r4
            java.lang.Object r5 = r2.f6369b
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r5 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r5
            java.lang.Object r2 = r2.a
            com.moloco.sdk.internal.services.bidtoken.OooO00o r2 = (com.moloco.sdk.internal.services.bidtoken.OooO00o) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x004b }
            kotlin.Result r0 = (kotlin.Result) r0     // Catch:{ all -> 0x004b }
            java.lang.Object r0 = r0.m4400unboximpl()     // Catch:{ all -> 0x004b }
            goto L_0x00d0
        L_0x004b:
            r0 = move-exception
            goto L_0x0118
        L_0x004e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0056:
            java.lang.Object r4 = r2.c
            com.moloco.sdk.acm.SJowARcXwM r4 = (com.moloco.sdk.acm.SJowARcXwM) r4
            java.lang.Object r6 = r2.f6369b
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r6 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r6
            java.lang.Object r7 = r2.a
            com.moloco.sdk.internal.services.bidtoken.OooO00o r7 = (com.moloco.sdk.internal.services.bidtoken.OooO00o) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0066 }
            goto L_0x00ac
        L_0x0066:
            r0 = move-exception
            goto L_0x011c
        L_0x0069:
            java.lang.Object r4 = r2.f6369b
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r4 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r4
            java.lang.Object r7 = r2.a
            com.moloco.sdk.internal.services.bidtoken.OooO00o r7 = (com.moloco.sdk.internal.services.bidtoken.OooO00o) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x0089
        L_0x0075:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r2.a = r1
            kotlinx.coroutines.sync.Wja3o2vx62 r0 = r1.eyd3OXAZgV
            r2.f6369b = r0
            r2.g = r7
            java.lang.Object r4 = r0.Wja3o2vx62(r9, r2)
            if (r4 != r3) goto L_0x0087
            return r3
        L_0x0087:
            r4 = r0
            r7 = r1
        L_0x0089:
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ all -> 0x011a }
            com.moloco.sdk.internal.client_metrics_data.d r0 = com.moloco.sdk.internal.client_metrics_data.d.BidTokenFetch     // Catch:{ all -> 0x011a }
            java.lang.String r0 = r0.b()     // Catch:{ all -> 0x011a }
            com.moloco.sdk.acm.SJowARcXwM r0 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r0)     // Catch:{ all -> 0x011a }
            com.moloco.sdk.internal.services.bidtoken.OooOO0 r10 = r7.HISPj7KHQ7     // Catch:{ all -> 0x011a }
            r2.a = r7     // Catch:{ all -> 0x011a }
            r2.f6369b = r4     // Catch:{ all -> 0x011a }
            r2.c = r0     // Catch:{ all -> 0x011a }
            r2.g = r6     // Catch:{ all -> 0x011a }
            java.lang.Object r6 = r10.Wja3o2vx62(r2)     // Catch:{ all -> 0x011a }
            if (r6 != r3) goto L_0x00a6
            return r3
        L_0x00a6:
            r17 = r4
            r4 = r0
            r0 = r6
            r6 = r17
        L_0x00ac:
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r0 = (com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB) r0     // Catch:{ all -> 0x0066 }
            java.lang.String r10 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0066 }
            int r11 = r10.length()     // Catch:{ all -> 0x0066 }
            if (r11 <= 0) goto L_0x010b
            java.lang.String r11 = r0.Wja3o2vx62     // Catch:{ all -> 0x0066 }
            com.moloco.sdk.internal.services.bidtoken.DxDJysLV5r r0 = r0.eyd3OXAZgV     // Catch:{ all -> 0x0066 }
            com.moloco.sdk.internal.services.bidtoken.OooO0o r12 = r7.Wja3o2vx62     // Catch:{ all -> 0x0066 }
            r2.a = r7     // Catch:{ all -> 0x0066 }
            r2.f6369b = r6     // Catch:{ all -> 0x0066 }
            r2.c = r4     // Catch:{ all -> 0x0066 }
            r2.d = r10     // Catch:{ all -> 0x0066 }
            r2.g = r5     // Catch:{ all -> 0x0066 }
            java.lang.Object r0 = r12.HISPj7KHQ7(r11, r0, r2)     // Catch:{ all -> 0x0066 }
            if (r0 != r3) goto L_0x00cd
            return r3
        L_0x00cd:
            r5 = r6
            r2 = r7
            r3 = r10
        L_0x00d0:
            boolean r6 = kotlin.Result.m4397isFailureimpl(r0)     // Catch:{ all -> 0x004b }
            if (r6 == 0) goto L_0x00d7
            r0 = r8
        L_0x00d7:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x004b }
            int r6 = r0.length()     // Catch:{ all -> 0x004b }
            if (r6 != 0) goto L_0x00f4
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ all -> 0x004b }
            r2.getClass()     // Catch:{ all -> 0x004b }
            java.lang.String r11 = "BidTokenServiceImpl"
            java.lang.String r12 = "CBT has error"
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x004b }
            java.lang.String r0 = "client"
            goto L_0x0109
        L_0x00f4:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x004b }
            r6.<init>()     // Catch:{ all -> 0x004b }
            r6.append(r3)     // Catch:{ all -> 0x004b }
            r3 = 58
            r6.append(r3)     // Catch:{ all -> 0x004b }
            r6.append(r0)     // Catch:{ all -> 0x004b }
            java.lang.String r8 = r6.toString()     // Catch:{ all -> 0x004b }
            r0 = r9
        L_0x0109:
            r7 = r2
            goto L_0x010e
        L_0x010b:
            java.lang.String r0 = "server"
            r5 = r6
        L_0x010e:
            r7.getClass()     // Catch:{ all -> 0x004b }
            Wja3o2vx62(r4, r0)     // Catch:{ all -> 0x004b }
            r5.OyIbF7L6XB(r9)
            return r8
        L_0x0118:
            r6 = r5
            goto L_0x011c
        L_0x011a:
            r0 = move-exception
            r6 = r4
        L_0x011c:
            r6.OyIbF7L6XB(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.OooO00o.HISPj7KHQ7(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
