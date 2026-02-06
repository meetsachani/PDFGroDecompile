package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.OooO0o;

public final class OooO {
    public final HISPj7KHQ7 HISPj7KHQ7;
    public final OooO0o Wja3o2vx62;
    public OyIbF7L6XB eyd3OXAZgV = new OyIbF7L6XB("", "", eyd3OXAZgV.HISPj7KHQ7);

    public OooO(HISPj7KHQ7 hISPj7KHQ7, OooO0o oooO0o) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = oooO0o;
    }

    public static void eyd3OXAZgV(String str) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debugBuildLog$default(molocoLogger, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, false, 4, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Enum HISPj7KHQ7(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r26) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            boolean r2 = r1 instanceof com.moloco.sdk.internal.services.bidtoken.w$b
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.moloco.sdk.internal.services.bidtoken.w$b r2 = (com.moloco.sdk.internal.services.bidtoken.w$b) r2
            int r3 = r2.d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.d = r3
            goto L_0x001c
        L_0x0017:
            com.moloco.sdk.internal.services.bidtoken.w$b r2 = new com.moloco.sdk.internal.services.bidtoken.w$b
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f6371b
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.d
            r5 = 1
            java.lang.String r6 = "[Thread: "
            if (r4 == 0) goto L_0x0039
            if (r4 != r5) goto L_0x0031
            java.lang.Object r2 = r2.a
            com.moloco.sdk.internal.services.bidtoken.OooO r2 = (com.moloco.sdk.internal.services.bidtoken.OooO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x008b
        L_0x0031:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0039:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r1 = r0.eyd3OXAZgV
            java.lang.String r1 = r1.HISPj7KHQ7
            int r1 = r1.length()
            if (r1 != 0) goto L_0x006e
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r2 = "] cached bidToken is empty, needs refresh"
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            r10 = 0
            r11 = 0
            java.lang.String r8 = "ServerBidTokenCache"
            r12 = 12
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r7, r8, r9, r10, r11, r12, r13)
            com.moloco.sdk.internal.services.bidtoken.b0 r1 = com.moloco.sdk.internal.services.bidtoken.b0.NEEDS_REFRESH
            return r1
        L_0x006e:
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r1 = r0.eyd3OXAZgV
            java.lang.String r1 = r1.HISPj7KHQ7
            r2.a = r0
            r2.d = r5
            com.moloco.sdk.acm.db.HISPj7KHQ7 r4 = r0.HISPj7KHQ7
            r4.getClass()
            kotlinx.coroutines.eyd3OXAZgV r4 = com.moloco.sdk.internal.bidtoken.Wja3o2vx62.HISPj7KHQ7
            com.moloco.sdk.internal.bidtoken.c$a r7 = new com.moloco.sdk.internal.bidtoken.c$a
            r8 = 0
            r7.<init>(r1, r8)
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r4, r7, r2)
            if (r1 != r3) goto L_0x008a
            return r3
        L_0x008a:
            r2 = r0
        L_0x008b:
            com.moloco.sdk.internal.OooOOO0 r1 = (com.moloco.sdk.internal.OooOOO0) r1
            boolean r3 = r1 instanceof com.moloco.sdk.internal.OooOO0O
            if (r3 == 0) goto L_0x00b9
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r2 = "] Failed to parse cached token for expiration, needs refresh"
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            r10 = 0
            r11 = 0
            java.lang.String r8 = "ServerBidTokenCache"
            r12 = 12
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r7, r8, r9, r10, r11, r12, r13)
            com.moloco.sdk.internal.services.bidtoken.b0 r1 = com.moloco.sdk.internal.services.bidtoken.b0.NEEDS_REFRESH
            return r1
        L_0x00b9:
            boolean r3 = r1 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r3 == 0) goto L_0x018c
            com.moloco.sdk.internal.OooOO0o r1 = (com.moloco.sdk.internal.C6861OooOO0o) r1
            java.lang.Object r1 = r1.HISPj7KHQ7
            com.moloco.sdk.internal.bidtoken.HISPj7KHQ7 r1 = (com.moloco.sdk.internal.bidtoken.HISPj7KHQ7) r1
            com.moloco.sdk.internal.services.OooO0o r2 = r2.Wja3o2vx62
            r2.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0Oo(r1, r2)
            if (r4 == 0) goto L_0x00fa
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r2 = "] Bid token expired, needs refresh"
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            r10 = 0
            r11 = 0
            java.lang.String r8 = "ServerBidTokenCache"
            r12 = 12
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r7, r8, r9, r10, r11, r12, r13)
            com.moloco.sdk.internal.services.bidtoken.b0 r1 = com.moloco.sdk.internal.services.bidtoken.b0.NEEDS_REFRESH
            return r1
        L_0x00fa:
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
            long r7 = r1.HISPj7KHQ7
            long r7 = r4.toMillis(r7)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MINUTES
            r9 = 15
            long r9 = r4.toMillis(r9)
            boolean r1 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0Oo(r1, r2)
            if (r1 != 0) goto L_0x0117
            long r11 = r7 - r2
            int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r1 > 0) goto L_0x0117
            goto L_0x0118
        L_0x0117:
            r5 = 0
        L_0x0118:
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r4 = "[sbt] currentTimeInMillis: "
            java.lang.String r11 = ", expiryTimeMillis: "
            java.lang.StringBuilder r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r4, r11, r2)
            r2.append(r7)
            java.lang.String r3 = ", nearExpiryThresholdMillis: "
            java.lang.String r4 = ", expiring: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOo(r2, r3, r9, r4)
            r2.append(r5)
            java.lang.String r13 = r2.toString()
            r15 = 4
            r16 = 0
            java.lang.String r12 = "ServerBidTokenCache"
            r14 = 0
            r11 = r1
            com.moloco.sdk.internal.MolocoLogger.debugBuildLog$default(r11, r12, r13, r14, r15, r16)
            if (r5 == 0) goto L_0x0167
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = "] Bid token is near expiry. It will expire soon"
            r2.append(r3)
            java.lang.String r13 = r2.toString()
            r14 = 0
            r15 = 0
            java.lang.String r12 = "ServerBidTokenCache"
            r16 = 12
            r17 = 0
            r11 = r1
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            com.moloco.sdk.internal.services.bidtoken.b0 r1 = com.moloco.sdk.internal.services.bidtoken.b0.EXPIRING
            return r1
        L_0x0167:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = "] Bid token has not expired"
            r2.append(r3)
            java.lang.String r13 = r2.toString()
            r14 = 0
            r15 = 0
            java.lang.String r12 = "ServerBidTokenCache"
            r16 = 12
            r17 = 0
            r11 = r1
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
        L_0x018c:
            com.moloco.sdk.internal.MolocoLogger r18 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r2 = "] Bid token doesn't need refresh"
            r1.append(r2)
            java.lang.String r20 = r1.toString()
            r21 = 0
            r22 = 0
            java.lang.String r19 = "ServerBidTokenCache"
            r23 = 12
            r24 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r18, r19, r20, r21, r22, r23, r24)
            com.moloco.sdk.internal.services.bidtoken.b0 r1 = com.moloco.sdk.internal.services.bidtoken.b0.NO_REFRESH_NEEDED
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.OooO.HISPj7KHQ7(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Enum");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.moloco.sdk.internal.services.bidtoken.w$c
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.moloco.sdk.internal.services.bidtoken.w$c r0 = (com.moloco.sdk.internal.services.bidtoken.w$c) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.services.bidtoken.w$c r0 = new com.moloco.sdk.internal.services.bidtoken.w$c
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f
            r3 = 0
            r4 = 2
            r5 = 1
            java.lang.String r6 = "[Thread: "
            if (r2 == 0) goto L_0x004e
            if (r2 == r5) goto L_0x0042
            if (r2 != r4) goto L_0x003a
            java.lang.Object r9 = r0.c
            com.moloco.sdk.internal.bidtoken.HISPj7KHQ7 r9 = (com.moloco.sdk.internal.bidtoken.HISPj7KHQ7) r9
            java.lang.Object r1 = r0.f6372b
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r1 = (com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB) r1
            java.lang.Object r0 = r0.a
            com.moloco.sdk.internal.services.bidtoken.OooO r0 = (com.moloco.sdk.internal.services.bidtoken.OooO) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00e5
        L_0x003a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0042:
            java.lang.Object r9 = r0.f6372b
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r9 = (com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB) r9
            java.lang.Object r2 = r0.a
            com.moloco.sdk.internal.services.bidtoken.OooO r2 = (com.moloco.sdk.internal.services.bidtoken.OooO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00b6
        L_0x004e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r6)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            r10.append(r2)
            java.lang.String r2 = "] Acquired lock, checking for new token expiry"
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            eyd3OXAZgV(r10)
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r10 = r8.eyd3OXAZgV
            java.lang.String r10 = r10.HISPj7KHQ7
            java.lang.String r2 = ""
            boolean r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r10, r2)
            if (r10 == 0) goto L_0x009a
            r8.eyd3OXAZgV = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "] Updated cache with new bidToken as existing token was empty"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            eyd3OXAZgV(r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x009a:
            java.lang.String r10 = r9.HISPj7KHQ7
            r0.a = r8
            r0.f6372b = r9
            r0.f = r5
            com.moloco.sdk.acm.db.HISPj7KHQ7 r2 = r8.HISPj7KHQ7
            r2.getClass()
            kotlinx.coroutines.eyd3OXAZgV r2 = com.moloco.sdk.internal.bidtoken.Wja3o2vx62.HISPj7KHQ7
            com.moloco.sdk.internal.bidtoken.c$a r5 = new com.moloco.sdk.internal.bidtoken.c$a
            r5.<init>(r10, r3)
            java.lang.Object r10 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r5, r0)
            if (r10 != r1) goto L_0x00b5
            return r1
        L_0x00b5:
            r2 = r8
        L_0x00b6:
            com.moloco.sdk.internal.OooOOO0 r10 = (com.moloco.sdk.internal.OooOOO0) r10
            boolean r5 = r10 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x0157
            com.moloco.sdk.internal.OooOO0o r10 = (com.moloco.sdk.internal.C6861OooOO0o) r10
            java.lang.Object r10 = r10.HISPj7KHQ7
            com.moloco.sdk.internal.bidtoken.HISPj7KHQ7 r10 = (com.moloco.sdk.internal.bidtoken.HISPj7KHQ7) r10
            com.moloco.sdk.acm.db.HISPj7KHQ7 r5 = r2.HISPj7KHQ7
            com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB r7 = r2.eyd3OXAZgV
            java.lang.String r7 = r7.HISPj7KHQ7
            r0.a = r2
            r0.f6372b = r9
            r0.c = r10
            r0.f = r4
            r5.getClass()
            kotlinx.coroutines.eyd3OXAZgV r4 = com.moloco.sdk.internal.bidtoken.Wja3o2vx62.HISPj7KHQ7
            com.moloco.sdk.internal.bidtoken.c$a r5 = new com.moloco.sdk.internal.bidtoken.c$a
            r5.<init>(r7, r3)
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r4, r5, r0)
            if (r0 != r1) goto L_0x00e1
            return r1
        L_0x00e1:
            r1 = r9
            r9 = r10
            r10 = r0
            r0 = r2
        L_0x00e5:
            com.moloco.sdk.internal.OooOOO0 r10 = (com.moloco.sdk.internal.OooOOO0) r10
            boolean r2 = r10 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r2 == 0) goto L_0x0138
            com.moloco.sdk.internal.OooOO0o r10 = (com.moloco.sdk.internal.C6861OooOO0o) r10
            java.lang.Object r10 = r10.HISPj7KHQ7
            com.moloco.sdk.internal.bidtoken.HISPj7KHQ7 r10 = (com.moloco.sdk.internal.bidtoken.HISPj7KHQ7) r10
            long r2 = r9.HISPj7KHQ7
            long r9 = r10.HISPj7KHQ7
            int r9 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x0118
            r0.eyd3OXAZgV = r1
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "] Updated cache with new bidToken"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            eyd3OXAZgV(r9)
            goto L_0x0176
        L_0x0118:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "] New token's expiration is not greater than the existing token's expiration. Cache not updated."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r0.getClass()
            eyd3OXAZgV(r9)
            goto L_0x0176
        L_0x0138:
            r0.eyd3OXAZgV = r1
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "] Current token parsing failed. Updated cache with new bidToken"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            eyd3OXAZgV(r9)
            goto L_0x0176
        L_0x0157:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "] New token parsing failed. Cache not updated."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r2.getClass()
            eyd3OXAZgV(r9)
        L_0x0176:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.OooO.Wja3o2vx62(com.moloco.sdk.internal.services.bidtoken.OyIbF7L6XB, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
