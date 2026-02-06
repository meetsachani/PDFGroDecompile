package com.moloco.sdk.acm.http;

import io.ktor.client.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV {
    public final HISPj7KHQ7 HISPj7KHQ7;
    public final String Wja3o2vx62;

    public eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, String str) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "httpClient");
        C8255OooO0o0.OooOOO0(str, "apiUrl");
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: com.moloco.sdk.acm.http.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f3 A[Catch:{ Exception -> 0x0119 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0100 A[Catch:{ Exception -> 0x0119 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x011b A[Catch:{ Exception -> 0x0119 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0032  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(long r16, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r18, kotlin.jvm.functions.Function1 r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r15 = this;
            r1 = r15
            r0 = r18
            r2 = r20
            java.lang.Class<byte[]> r3 = byte[].class
            java.lang.String r4 = "PostMetricsRequest Error: "
            java.lang.String r5 = "Post Metrics Request Error: "
            java.lang.String r6 = "Post Metrics Request Success: "
            boolean r7 = r2 instanceof com.moloco.sdk.acm.http.f$b
            if (r7 == 0) goto L_0x0020
            r7 = r2
            com.moloco.sdk.acm.http.f$b r7 = (com.moloco.sdk.acm.http.f$b) r7
            int r8 = r7.e
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r8 & r9
            if (r10 == 0) goto L_0x0020
            int r8 = r8 - r9
            r7.e = r8
            goto L_0x0025
        L_0x0020:
            com.moloco.sdk.acm.http.f$b r7 = new com.moloco.sdk.acm.http.f$b
            r7.<init>(r15, r2)
        L_0x0025:
            java.lang.Object r2 = r7.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r9 = r7.e
            r10 = 0
            java.lang.String r11 = "PostMetricsRequest"
            r12 = 2
            r13 = 1
            if (r9 == 0) goto L_0x0055
            if (r9 == r13) goto L_0x004b
            if (r9 != r12) goto L_0x0043
            java.lang.Object r0 = r7.f4154b
            oOOO0O0O.oO0O0O.OooOOOO r0 = (oOOO0O0O.oO0O0O.OooOOOO) r0
            java.lang.Object r3 = r7.a
            com.moloco.sdk.acm.http.eyd3OXAZgV r3 = (com.moloco.sdk.acm.http.eyd3OXAZgV) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ Exception -> 0x0119 }
            goto L_0x00f4
        L_0x0043:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004b:
            java.lang.Object r0 = r7.a
            r3 = r0
            com.moloco.sdk.acm.http.eyd3OXAZgV r3 = (com.moloco.sdk.acm.http.eyd3OXAZgV) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ Exception -> 0x0119 }
            goto L_0x00de
        L_0x0055:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            io.ktor.client.HISPj7KHQ7 r2 = r1.HISPj7KHQ7     // Catch:{ Exception -> 0x00ab }
            java.lang.String r9 = r1.Wja3o2vx62     // Catch:{ Exception -> 0x00ab }
            io.ktor.client.request.Wja3o2vx62 r14 = new io.ktor.client.request.Wja3o2vx62     // Catch:{ Exception -> 0x00ab }
            r14.<init>()     // Catch:{ Exception -> 0x00ab }
            io.ktor.client.request.eyd3OXAZgV.Wja3o2vx62(r14, r9)     // Catch:{ Exception -> 0x00ab }
            com.moloco.sdk.acm.http.f$c r9 = new com.moloco.sdk.acm.http.f$c     // Catch:{ Exception -> 0x00ab }
            r12 = r16
            r9.<init>(r12)     // Catch:{ Exception -> 0x00ab }
            oOOO0O0O.oO0O00o0.OooOo.eyd3OXAZgV(r14, r9)     // Catch:{ Exception -> 0x00ab }
            oOOO0O0O.oO0O0O.DxDJysLV5r r9 = oOOO0O0O.oO0O0O.Wja3o2vx62.Wja3o2vx62()     // Catch:{ Exception -> 0x00ab }
            oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOOo(r14, r9)     // Catch:{ Exception -> 0x00ab }
            r9 = r19
            io.ktor.client.request.eyd3OXAZgV.HISPj7KHQ7(r14, r9)     // Catch:{ Exception -> 0x00ab }
            com.moloco.sdk.Oooooo0 r9 = com.moloco.sdk.C5005ooOO.DxDJysLV5r()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r12 = r0.o0000OO     // Catch:{ Exception -> 0x00ab }
            java.util.List r12 = (java.util.List) r12     // Catch:{ Exception -> 0x00ab }
            r9.HISPj7KHQ7(r12)     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r0 = r0.o0000OOO     // Catch:{ Exception -> 0x00ab }
            java.util.List r0 = (java.util.List) r0     // Catch:{ Exception -> 0x00ab }
            r9.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x00ab }
            com.google.protobuf.OooOooO r0 = r9.build()     // Catch:{ Exception -> 0x00ab }
            java.lang.String r9 = "newBuilder()\n           …ers)\n            .build()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)     // Catch:{ Exception -> 0x00ab }
            com.moloco.sdk.ooOO r0 = (com.moloco.sdk.C5005ooOO) r0     // Catch:{ Exception -> 0x00ab }
            byte[] r0 = r0.toByteArray()     // Catch:{ Exception -> 0x00ab }
            java.lang.String r9 = "metricsRequest.toByteArray()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)     // Catch:{ Exception -> 0x00ab }
            boolean r9 = r0 instanceof oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS     // Catch:{ Exception -> 0x00ab }
            if (r9 == 0) goto L_0x00af
            r14.OooO00o(r0)     // Catch:{ Exception -> 0x00ab }
            r14.OooO0O0(r10)     // Catch:{ Exception -> 0x00ab }
            goto L_0x00c5
        L_0x00ab:
            r0 = move-exception
            r3 = r1
            goto L_0x014b
        L_0x00af:
            r14.OooO00o(r0)     // Catch:{ Exception -> 0x00ab }
            oOOO0O0O.oO0oOO0O.OooOOO r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r3)     // Catch:{ Exception -> 0x00ab }
            java.lang.reflect.Type r9 = kotlin.reflect.TypesJVMKt.getJavaType((kotlin.reflect.KType) r0)     // Catch:{ Exception -> 0x00ab }
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r3)     // Catch:{ Exception -> 0x00ab }
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r0 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(r9, r3, r0)     // Catch:{ Exception -> 0x00ab }
            r14.OooO0O0(r0)     // Catch:{ Exception -> 0x00ab }
        L_0x00c5:
            oOOO0O0O.oO0O0O.OooOOO0 r0 = oOOO0O0O.oO0O0O.OooOOO0.Post     // Catch:{ Exception -> 0x00ab }
            r14.OooO0o0(r0)     // Catch:{ Exception -> 0x00ab }
            io.ktor.client.statement.Wja3o2vx62 r0 = new io.ktor.client.statement.Wja3o2vx62     // Catch:{ Exception -> 0x00ab }
            r0.<init>(r14, r2)     // Catch:{ Exception -> 0x00ab }
            r7.a = r1     // Catch:{ Exception -> 0x00ab }
            r2 = 1
            r7.e = r2     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r2 = r0.eyd3OXAZgV(r7)     // Catch:{ Exception -> 0x00ab }
            if (r2 != r8) goto L_0x00dd
            return r8
        L_0x00dd:
            r3 = r1
        L_0x00de:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r2 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r2     // Catch:{ Exception -> 0x0119 }
            oOOO0O0O.oO0O0O.OooOOOO r0 = r2.R7N8DF4OVS()     // Catch:{ Exception -> 0x0119 }
            r7.a = r3     // Catch:{ Exception -> 0x0119 }
            r7.f4154b = r0     // Catch:{ Exception -> 0x0119 }
            r9 = 2
            r7.e = r9     // Catch:{ Exception -> 0x0119 }
            java.nio.charset.Charset r9 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x0119 }
            java.lang.Object r2 = io.ktor.client.statement.HISPj7KHQ7.Wja3o2vx62(r2, r9, r7)     // Catch:{ Exception -> 0x0119 }
            if (r2 != r8) goto L_0x00f4
            return r8
        L_0x00f4:
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x0119 }
            oOOO0O0O.oO0O0O.OooOOOO r7 = oOOO0O0O.oO0O0O.OooOOOO.OK     // Catch:{ Exception -> 0x0119 }
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r7)     // Catch:{ Exception -> 0x0119 }
            if (r7 == 0) goto L_0x011b
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r0 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7     // Catch:{ Exception -> 0x0119 }
            r3.getClass()     // Catch:{ Exception -> 0x0119 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0119 }
            r0.<init>(r6)     // Catch:{ Exception -> 0x0119 }
            r0.append(r2)     // Catch:{ Exception -> 0x0119 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0119 }
            com.moloco.sdk.acm.services.DxDJysLV5r.cWbN6pumKk(r11, r0)     // Catch:{ Exception -> 0x0119 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r2)     // Catch:{ Exception -> 0x0119 }
            goto L_0x015f
        L_0x0119:
            r0 = move-exception
            goto L_0x014b
        L_0x011b:
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r6 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7     // Catch:{ Exception -> 0x0119 }
            r3.getClass()     // Catch:{ Exception -> 0x0119 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0119 }
            r6.<init>(r5)     // Catch:{ Exception -> 0x0119 }
            r6.append(r2)     // Catch:{ Exception -> 0x0119 }
            java.lang.String r2 = r6.toString()     // Catch:{ Exception -> 0x0119 }
            r5 = 12
            com.moloco.sdk.acm.services.DxDJysLV5r.eyd3OXAZgV(r11, r2, r10, r5)     // Catch:{ Exception -> 0x0119 }
            java.lang.Exception r2 = new java.lang.Exception     // Catch:{ Exception -> 0x0119 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0119 }
            r5.<init>(r4)     // Catch:{ Exception -> 0x0119 }
            r5.append(r0)     // Catch:{ Exception -> 0x0119 }
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x0119 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0119 }
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r2)     // Catch:{ Exception -> 0x0119 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ Exception -> 0x0119 }
            goto L_0x015f
        L_0x014b:
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r2 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7
            r3.getClass()
            r2 = 8
            java.lang.String r3 = "Post Metrics Request Exception"
            com.moloco.sdk.acm.services.DxDJysLV5r.eyd3OXAZgV(r11, r3, r0, r2)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x015f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.http.eyd3OXAZgV.HISPj7KHQ7(long, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r8, kotlin.jvm.functions.Function1 r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.moloco.sdk.acm.http.f$a
            if (r0 == 0) goto L_0x0014
            r0 = r10
            com.moloco.sdk.acm.http.f$a r0 = (com.moloco.sdk.acm.http.f$a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.c = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            com.moloco.sdk.acm.http.f$a r0 = new com.moloco.sdk.acm.http.f$a
            r0.<init>(r7, r10)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r10 = r6.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.c
            r2 = 1
            if (r1 == 0) goto L_0x0037
            if (r1 != r2) goto L_0x002f
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r8 = r10.m4400unboximpl()
            goto L_0x0048
        L_0x002f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r6.c = r2
            r2 = 5000(0x1388, double:2.4703E-320)
            r1 = r7
            r4 = r8
            r5 = r9
            java.lang.Object r8 = r1.HISPj7KHQ7(r2, r4, r5, r6)
            if (r8 != r0) goto L_0x0048
            return r0
        L_0x0048:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.http.eyd3OXAZgV.Wja3o2vx62(com.moloco.sdk.acm.eventprocessing.Wja3o2vx62, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
