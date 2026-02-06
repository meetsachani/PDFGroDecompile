package com.moloco.sdk.acm.eventprocessing;

import com.moloco.sdk.acm.db.SJowARcXwM;
import com.moloco.sdk.acm.http.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    public final Function1 DxDJysLV5r;
    public final eyd3OXAZgV HISPj7KHQ7;
    public final SJowARcXwM Wja3o2vx62;
    public final eyd3OXAZgV eyd3OXAZgV;

    public R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv2, Function1 function1) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "metricsRequest");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "metricsDAO");
        C8255OooO0o0.OooOOO0(function1, "headers");
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = sJowARcXwM;
        this.eyd3OXAZgV = eyd3oxazgv2;
        this.DxDJysLV5r = function1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            boolean r3 = r1 instanceof com.moloco.sdk.acm.eventprocessing.k$a
            if (r3 == 0) goto L_0x0018
            r3 = r1
            com.moloco.sdk.acm.eventprocessing.k$a r3 = (com.moloco.sdk.acm.eventprocessing.k$a) r3
            int r4 = r3.d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0018
            int r4 = r4 - r5
            r3.d = r4
            goto L_0x001d
        L_0x0018:
            com.moloco.sdk.acm.eventprocessing.k$a r3 = new com.moloco.sdk.acm.eventprocessing.k$a
            r3.<init>(r0, r1)
        L_0x001d:
            java.lang.Object r1 = r3.f4147b
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.d
            java.lang.String r6 = "RequestAndPurgeDB"
            r7 = 2
            if (r5 == 0) goto L_0x004b
            if (r5 == r2) goto L_0x0043
            if (r5 != r7) goto L_0x003b
            java.lang.Object r2 = r3.a
            com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS r2 = (com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r1 = r1.m4400unboximpl()
            goto L_0x0142
        L_0x003b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0043:
            java.lang.Object r5 = r3.a
            com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS r5 = (com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x0067
        L_0x004b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r3.a = r0
            r3.d = r2
            com.moloco.sdk.acm.db.SJowARcXwM r1 = r0.Wja3o2vx62
            r1.getClass()
            com.moloco.sdk.acm.db.eyd3OXAZgV r5 = new com.moloco.sdk.acm.db.eyd3OXAZgV
            r8 = 0
            r5.<init>(r1, r8)
            androidx.room.BsUTWEAMAI r1 = r1.HISPj7KHQ7
            java.lang.Object r1 = androidx.room.R7N8DF4OVS.HISPj7KHQ7(r1, r5, r3)
            if (r1 != r4) goto L_0x0066
            return r4
        L_0x0066:
            r5 = r0
        L_0x0067:
            java.util.List r1 = (java.util.List) r1
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r8 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7
            r5.getClass()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r9 = r1.size()
            r8.append(r9)
            java.lang.String r9 = " events processed."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.moloco.sdk.acm.services.DxDJysLV5r.cWbN6pumKk(r6, r8)
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r8 = r5.eyd3OXAZgV
            java.lang.String r9 = "dataAgeChecker"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x009b:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L_0x011a
            java.lang.Object r11 = r1.next()
            com.moloco.sdk.acm.db.b r11 = (com.moloco.sdk.acm.db.b) r11
            java.lang.String r12 = "eventEntity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r12)
            java.lang.Object r12 = r8.o0000OO
            com.moloco.sdk.acm.db.HISPj7KHQ7 r12 = (com.moloco.sdk.acm.db.HISPj7KHQ7) r12
            r12.getClass()
            long r12 = java.lang.System.currentTimeMillis()
            long r14 = r11.eyd3OXAZgV
            long r12 = r12 - r14
            r14 = 1000(0x3e8, float:1.401E-42)
            long r14 = (long) r14
            r16 = 720(0x2d0, double:3.557E-321)
            long r16 = r16 * r14
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 < 0) goto L_0x00c6
            goto L_0x009b
        L_0x00c6:
            int[] r12 = com.moloco.sdk.acm.eventprocessing.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.db.c r13 = r11.DxDJysLV5r
            int r13 = r13.ordinal()
            r12 = r12[r13]
            java.lang.String r13 = "metric.build()"
            java.lang.Long r14 = r11.BsUTWEAMAI
            java.util.List r15 = r11.R7N8DF4OVS
            java.lang.String r11 = r11.Wja3o2vx62
            if (r12 == r2) goto L_0x00fb
            if (r12 == r7) goto L_0x00dd
            goto L_0x009b
        L_0x00dd:
            com.moloco.sdk.Ooooooo r12 = com.moloco.sdk.o0OoOo0.BsUTWEAMAI()
            r12.eyd3OXAZgV(r11)
            r12.HISPj7KHQ7(r15)
            if (r14 == 0) goto L_0x00f0
            long r14 = r14.longValue()
            r12.Wja3o2vx62(r14)
        L_0x00f0:
            com.google.protobuf.OooOooO r11 = r12.build()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r13)
            r9.add(r11)
            goto L_0x009b
        L_0x00fb:
            com.moloco.sdk.Oooooo r12 = com.moloco.sdk.C4992OoooooO.BsUTWEAMAI()
            r12.eyd3OXAZgV(r11)
            r12.HISPj7KHQ7(r15)
            if (r14 == 0) goto L_0x010f
            long r14 = r14.longValue()
            int r11 = (int) r14
            r12.Wja3o2vx62(r11)
        L_0x010f:
            com.google.protobuf.OooOooO r11 = r12.build()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r13)
            r10.add(r11)
            goto L_0x009b
        L_0x011a:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r1 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r1.<init>((int) r2, (java.lang.Object) r10, (java.lang.Object) r9)
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L_0x0132
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L_0x0132
            java.lang.String r1 = "No metrics to process"
            java.lang.Object r1 = kotlin.Result.m4391constructorimpl(r1)
            return r1
        L_0x0132:
            r3.a = r5
            r3.d = r7
            com.moloco.sdk.acm.http.eyd3OXAZgV r2 = r5.HISPj7KHQ7
            kotlin.jvm.functions.Function1 r7 = r5.DxDJysLV5r
            java.lang.Object r1 = r2.Wja3o2vx62(r1, r7, r3)
            if (r1 != r4) goto L_0x0141
            return r4
        L_0x0141:
            r2 = r5
        L_0x0142:
            boolean r3 = kotlin.Result.m4398isSuccessimpl(r1)
            if (r3 == 0) goto L_0x0155
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7
            r2.getClass()
            java.lang.String r3 = "Request Success"
            com.moloco.sdk.acm.services.DxDJysLV5r.cWbN6pumKk(r6, r3)
        L_0x0155:
            java.lang.Throwable r3 = kotlin.Result.m4394exceptionOrNullimpl(r1)
            if (r3 == 0) goto L_0x0178
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r4 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7
            r2.getClass()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Request failure: "
            r2.<init>(r4)
            java.lang.String r3 = r3.getMessage()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 12
            r4 = 0
            com.moloco.sdk.acm.services.DxDJysLV5r.eyd3OXAZgV(r6, r2, r4, r3)
        L_0x0178:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS.HISPj7KHQ7(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
