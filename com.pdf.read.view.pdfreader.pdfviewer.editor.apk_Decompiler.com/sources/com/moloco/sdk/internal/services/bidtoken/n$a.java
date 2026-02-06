package com.moloco.sdk.internal.services.bidtoken;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class n$a extends Lambda implements Function0<OooO00o> {
    public static final n$a a = new n$a();

    public n$a() {
        super(0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.moloco.sdk.internal.services.bidtoken.providers.OooO00o[]} */
    /* JADX WARNING: type inference failed for: r9v0, types: [com.moloco.sdk.internal.services.bidtoken.providers.OooOOO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v0, types: [com.moloco.sdk.internal.services.bidtoken.OooO0oO, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.moloco.sdk.internal.services.bidtoken.OooO00o invoke() {
        /*
            r20 = this;
            r0 = 1
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r4 = 0
            r5 = 0
            java.lang.String r2 = "BidTokenService"
            java.lang.String r3 = "Creating BidTokenService instance"
            r6 = 12
            r7 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r1, r2, r3, r4, r5, r6, r7)
            com.moloco.sdk.internal.services.bidtoken.OooO00o r1 = new com.moloco.sdk.internal.services.bidtoken.OooO00o
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.moloco.sdk.internal.services.bidtoken.HISPj7KHQ7.HISPj7KHQ7
            java.lang.Object r2 = r2.getValue()
            com.moloco.sdk.internal.services.bidtoken.OooOO0 r2 = (com.moloco.sdk.internal.services.bidtoken.OooOO0) r2
            com.moloco.sdk.internal.services.bidtoken.OooO0o r3 = new com.moloco.sdk.internal.services.bidtoken.OooO0o
            com.moloco.sdk.internal.services.OooO0o r4 = com.moloco.sdk.service_locator.SJowARcXwM.Wja3o2vx62()
            com.moloco.sdk.internal.services.bidtoken.OooO0o0 r5 = new com.moloco.sdk.internal.services.bidtoken.OooO0o0
            com.moloco.sdk.internal.services.OooO0o0 r6 = com.moloco.sdk.service_locator.BsUTWEAMAI.Wja3o2vx62()
            oOOO0O0O.oO0oO00o.SJowARcXwM r7 = com.moloco.sdk.service_locator.BsUTWEAMAI.DxDJysLV5r
            java.lang.Object r8 = r7.getValue()
            com.moloco.sdk.internal.services.OooO0OO r8 = (com.moloco.sdk.internal.services.OooO0OO) r8
            r5.<init>(r6, r8)
            com.moloco.sdk.internal.publisher.OooOOOo r6 = new com.moloco.sdk.internal.publisher.OooOOOo
            r6.<init>(r0)
            com.moloco.sdk.internal.services.bidtoken.providers.OooO0Oo r8 = new com.moloco.sdk.internal.services.bidtoken.providers.OooO0Oo
            com.moloco.sdk.internal.services.bidtoken.providers.OooOOO r9 = new com.moloco.sdk.internal.services.bidtoken.providers.OooOOO
            r9.<init>()
            boolean r10 = com.moloco.sdk.publisher.Moloco.isInitialized()
            r9.HISPj7KHQ7 = r10
            com.moloco.sdk.internal.services.bidtoken.providers.OooOOO0 r10 = new com.moloco.sdk.internal.services.bidtoken.providers.OooOOO0
            com.moloco.sdk.internal.services.bidtoken.OooO0oO r11 = new com.moloco.sdk.internal.services.bidtoken.OooO0oO
            r11.<init>()
            r10.<init>(r11)
            com.moloco.sdk.internal.services.bidtoken.providers.OooOO0 r11 = new com.moloco.sdk.internal.services.bidtoken.providers.OooOO0
            oOOO0O0O.oO0oO00o.SJowARcXwM r12 = com.moloco.sdk.service_locator.SJowARcXwM.BsUTWEAMAI
            java.lang.Object r12 = r12.getValue()
            android.app.ActivityManager r12 = (android.app.ActivityManager) r12
            r11.<init>(r12)
            com.moloco.sdk.internal.services.bidtoken.providers.BsUTWEAMAI r12 = new com.moloco.sdk.internal.services.bidtoken.providers.BsUTWEAMAI
            r13 = 0
            android.content.Context r13 = oOOO0O0O.o0000O0.DxDJysLV5r.eyd3OXAZgV(r13)
            r12.<init>(r13)
            com.moloco.sdk.internal.services.bidtoken.providers.OooOO0o r13 = new com.moloco.sdk.internal.services.bidtoken.providers.OooOO0o
            oOOO0O0O.oO0oO00o.SJowARcXwM r14 = com.moloco.sdk.service_locator.OyIbF7L6XB.Wja3o2vx62
            java.lang.Object r14 = r14.getValue()
            com.moloco.sdk.internal.services.cWbN6pumKk r14 = (com.moloco.sdk.internal.services.cWbN6pumKk) r14
            r13.<init>(r14)
            com.moloco.sdk.internal.services.bidtoken.providers.OyIbF7L6XB r14 = new com.moloco.sdk.internal.services.bidtoken.providers.OyIbF7L6XB
            oOOO0O0O.oO0oO00o.SJowARcXwM r15 = com.moloco.sdk.service_locator.BsUTWEAMAI.R7N8DF4OVS
            java.lang.Object r15 = r15.getValue()
            com.moloco.sdk.internal.services.OooOO0O r15 = (com.moloco.sdk.internal.services.OooOO0O) r15
            r14.<init>(r15)
            com.moloco.sdk.internal.services.bidtoken.providers.eyd3OXAZgV r15 = new com.moloco.sdk.internal.services.bidtoken.providers.eyd3OXAZgV
            oOOO0O0O.oO0oO00o.SJowARcXwM r16 = com.moloco.sdk.service_locator.SJowARcXwM.eyd3OXAZgV
            java.lang.Object r16 = r16.getValue()
            r0 = r16
            com.moloco.sdk.internal.services.OyIbF7L6XB r0 = (com.moloco.sdk.internal.services.OyIbF7L6XB) r0
            r15.<init>(r0)
            com.moloco.sdk.internal.services.bidtoken.providers.OooO0o r0 = new com.moloco.sdk.internal.services.bidtoken.providers.OooO0o
            r16 = r1
            com.moloco.sdk.internal.services.OooO0o0 r1 = com.moloco.sdk.service_locator.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r7 = r7.getValue()
            com.moloco.sdk.internal.services.OooO0OO r7 = (com.moloco.sdk.internal.services.OooO0OO) r7
            r0.<init>(r1, r7)
            com.moloco.sdk.internal.services.bidtoken.providers.cWbN6pumKk r1 = new com.moloco.sdk.internal.services.bidtoken.providers.cWbN6pumKk
            oOOO0O0O.oO0oO00o.SJowARcXwM r7 = com.moloco.sdk.service_locator.BsUTWEAMAI.eyd3OXAZgV
            java.lang.Object r7 = r7.getValue()
            com.moloco.sdk.internal.services.OooOO0 r7 = (com.moloco.sdk.internal.services.OooOO0) r7
            r1.<init>(r7)
            com.moloco.sdk.internal.services.bidtoken.providers.Wja3o2vx62 r7 = new com.moloco.sdk.internal.services.bidtoken.providers.Wja3o2vx62
            oOOO0O0O.oO0oO00o.SJowARcXwM r17 = com.moloco.sdk.service_locator.BsUTWEAMAI.cWbN6pumKk
            java.lang.Object r17 = r17.getValue()
            r18 = r2
            r2 = r17
            com.moloco.sdk.internal.services.DxDJysLV5r r2 = (com.moloco.sdk.internal.services.DxDJysLV5r) r2
            r7.<init>(r2)
            com.moloco.sdk.internal.services.bidtoken.providers.OooO0oo r2 = new com.moloco.sdk.internal.services.bidtoken.providers.OooO0oo
            r17 = r3
            com.moloco.sdk.internal.services.bidtoken.providers.l$a$a r3 = com.moloco.sdk.internal.services.bidtoken.providers.l$a$a.a
            r2.<init>(r3)
            r3 = 11
            com.moloco.sdk.internal.services.bidtoken.providers.OooO00o[] r3 = new com.moloco.sdk.internal.services.bidtoken.providers.OooO00o[r3]
            r19 = 0
            r3[r19] = r9
            r9 = 1
            r3[r9] = r10
            r9 = 2
            r3[r9] = r11
            r9 = 3
            r3[r9] = r12
            r9 = 4
            r3[r9] = r13
            r9 = 5
            r3[r9] = r14
            r9 = 6
            r3[r9] = r15
            r9 = 7
            r3[r9] = r0
            r0 = 8
            r3[r0] = r1
            r0 = 9
            r3[r0] = r7
            r0 = 10
            r3[r0] = r2
            java.util.List r0 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r3)
            r8.<init>(r0)
            r0 = r17
            r0.<init>(r4, r5, r6, r8)
            r1 = r16
            r2 = r18
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.n$a.invoke():com.moloco.sdk.internal.services.bidtoken.OooO00o");
    }
}
