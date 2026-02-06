package io.ktor.client.plugins.cache;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: oOOO0O0O.oO0O0O.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oO0O0O.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: oOOO0O0O.oO0O0O.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: oOOO0O0O.oO0O0O.OooO0O0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final io.ktor.client.plugins.cache.ValidateStatus BsUTWEAMAI(oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62 r9, oOOO0O0O.oO0O0O.C7701OooO0oO r10, io.ktor.client.request.Wja3o2vx62 r11) {
        /*
            java.lang.String r0 = "cacheExpires"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "responseHeaders"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "request"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            oOOO0O0O.oO0O0O.OooO0oo r0 = r11.HISPj7KHQ7()
            java.lang.String r1 = oOOO0O0O.oO0O0O.OooOO0.DxDJysLV5r()
            java.util.List r10 = r10.Wja3o2vx62(r1)
            r1 = 0
            if (r10 == 0) goto L_0x002d
            r2 = r10
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r10 = oOOO0O0O.oO0oO0.OooOO0.o0000O0O(r2, r3, r4, r5, r6, r7)
            goto L_0x002e
        L_0x002d:
            r10 = r1
        L_0x002e:
            java.util.List r10 = io.ktor.http.Wja3o2vx62.cWbN6pumKk(r10)
            java.lang.String r2 = oOOO0O0O.oO0O0O.OooOO0.DxDJysLV5r()
            java.util.List r0 = r0.Wja3o2vx62(r2)
            if (r0 == 0) goto L_0x004b
            r2 = r0
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r0 = oOOO0O0O.oO0oO0.OooOO0.o0000O0O(r2, r3, r4, r5, r6, r7)
            goto L_0x004c
        L_0x004b:
            r0 = r1
        L_0x004c:
            java.util.List r0 = io.ktor.http.Wja3o2vx62.cWbN6pumKk(r0)
            oOOO0O0O.oO0O0O.OooO0O0 r2 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.Wja3o2vx62()
            boolean r2 = r0.contains(r2)
            java.lang.String r3 = "\"no-cache\" is set for "
            java.lang.String r4 = ", should validate cached response"
            if (r2 == 0) goto L_0x007b
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r3)
            io.ktor.http.R7N8DF4OVS r11 = r11.OyIbF7L6XB()
            r10.append(r11)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldValidate
            return r9
        L_0x007b:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r2 = r0.iterator()
        L_0x0081:
            boolean r5 = r2.hasNext()
            r6 = 0
            if (r5 == 0) goto L_0x009c
            java.lang.Object r5 = r2.next()
            r7 = r5
            oOOO0O0O.oO0O0O.OooO0O0 r7 = (oOOO0O0O.oO0O0O.OooO0O0) r7
            java.lang.String r7 = r7.Wja3o2vx62()
            java.lang.String r8 = "max-age="
            boolean r7 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r7, r8, r6)
            if (r7 == 0) goto L_0x0081
            goto L_0x009d
        L_0x009c:
            r5 = r1
        L_0x009d:
            oOOO0O0O.oO0O0O.OooO0O0 r5 = (oOOO0O0O.oO0O0O.OooO0O0) r5
            if (r5 == 0) goto L_0x00cc
            java.lang.String r2 = r5.Wja3o2vx62()
            if (r2 == 0) goto L_0x00cc
            java.lang.String r5 = "="
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r7 = 6
            java.util.List r2 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r2, r5, r6, r7)
            r5 = 1
            java.lang.Object r2 = r2.get(r5)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x00cc
            java.lang.Integer r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r2)
            if (r2 == 0) goto L_0x00c6
            int r2 = r2.intValue()
            goto L_0x00c7
        L_0x00c6:
            r2 = r6
        L_0x00c7:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x00cd
        L_0x00cc:
            r2 = r1
        L_0x00cd:
            if (r2 != 0) goto L_0x00d0
            goto L_0x00f5
        L_0x00d0:
            int r2 = r2.intValue()
            if (r2 != 0) goto L_0x00f5
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "\"max-age\" is not set for "
            r10.<init>(r0)
            io.ktor.http.R7N8DF4OVS r11 = r11.OyIbF7L6XB()
            r10.append(r11)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldValidate
            return r9
        L_0x00f5:
            oOOO0O0O.oO0O0O.OooO0O0 r2 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.Wja3o2vx62()
            boolean r2 = r10.contains(r2)
            if (r2 == 0) goto L_0x011c
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r3)
            io.ktor.http.R7N8DF4OVS r11 = r11.OyIbF7L6XB()
            r10.append(r11)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldValidate
            return r9
        L_0x011c:
            long r2 = r9.HISPj7KHQ7()
            long r7 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r7
            r7 = 0
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x014c
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Cached response is valid for "
            r10.<init>(r0)
            io.ktor.http.R7N8DF4OVS r11 = r11.OyIbF7L6XB()
            r10.append(r11)
            java.lang.String r11 = ", should not validate"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldNotValidate
            return r9
        L_0x014c:
            oOOO0O0O.oO0O0O.OooO0O0 r9 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.HISPj7KHQ7()
            boolean r9 = r10.contains(r9)
            if (r9 == 0) goto L_0x0175
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "\"must-revalidate\" is set for "
            r10.<init>(r0)
            io.ktor.http.R7N8DF4OVS r11 = r11.OyIbF7L6XB()
            r10.append(r11)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldValidate
            return r9
        L_0x0175:
            java.util.Iterator r9 = r0.iterator()
        L_0x0179:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x0193
            java.lang.Object r10 = r9.next()
            r0 = r10
            oOOO0O0O.oO0O0O.OooO0O0 r0 = (oOOO0O0O.oO0O0O.OooO0O0) r0
            java.lang.String r0 = r0.Wja3o2vx62()
            java.lang.String r5 = "max-stale="
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r5, r6)
            if (r0 == 0) goto L_0x0179
            r1 = r10
        L_0x0193:
            oOOO0O0O.oO0O0O.OooO0O0 r1 = (oOOO0O0O.oO0O0O.OooO0O0) r1
            if (r1 == 0) goto L_0x01b2
            java.lang.String r9 = r1.Wja3o2vx62()
            if (r9 == 0) goto L_0x01b2
            r10 = 10
            java.lang.String r9 = r9.substring(r10)
            java.lang.String r10 = "this as java.lang.String).substring(startIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r10)
            java.lang.Integer r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r9)
            if (r9 == 0) goto L_0x01b2
            int r6 = r9.intValue()
        L_0x01b2:
            long r9 = (long) r6
            r0 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 * r0
            long r9 = r9 + r2
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            java.lang.String r10 = "Cached response is stale for "
            if (r9 <= 0) goto L_0x01dc
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            io.ktor.http.R7N8DF4OVS r10 = r11.OyIbF7L6XB()
            r0.append(r10)
            java.lang.String r10 = " but less than max-stale, should warn"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldWarn
            return r9
        L_0x01dc:
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r9 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            io.ktor.http.R7N8DF4OVS r10 = r11.OyIbF7L6XB()
            r0.append(r10)
            r0.append(r4)
            java.lang.String r10 = r0.toString()
            r9.trace(r10)
            io.ktor.client.plugins.cache.ValidateStatus r9 = io.ktor.client.plugins.cache.ValidateStatus.ShouldValidate
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.oOo0o0oO.Wja3o2vx62, oOOO0O0O.oO0O0O.OooO0oO, io.ktor.client.request.Wja3o2vx62):io.ktor.client.plugins.cache.ValidateStatus");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV r16, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r17, io.ktor.client.plugins.cache.HISPj7KHQ7 r18, io.ktor.client.HISPj7KHQ7 r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r0 = r16
            r1 = r17
            r2 = r20
            boolean r3 = r2 instanceof io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1 r3 = (io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1 r3 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1
            r3.<init>(r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 0
            r7 = 3
            r8 = 2
            r9 = 1
            if (r5 == 0) goto L_0x0049
            if (r5 == r9) goto L_0x0041
            if (r5 == r8) goto L_0x003d
            if (r5 != r7) goto L_0x0035
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x0184
        L_0x0035:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x007b
        L_0x0041:
            java.lang.Object r0 = r3.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r0 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x006e
        L_0x0049:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            oOOO0O0O.oO0O0O.OooOOOO r2 = r17.R7N8DF4OVS()
            java.lang.String r5 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r5)
            int r2 = r2.OooO0oo()
            r5 = 200(0xc8, float:2.8E-43)
            if (r5 > r2) goto L_0x007e
            r5 = 300(0x12c, float:4.2E-43)
            if (r2 >= r5) goto L_0x007e
            r3.L$0 = r0
            r3.label = r9
            r2 = r18
            java.lang.Object r2 = eyd3OXAZgV(r2, r1, r3)
            if (r2 != r4) goto L_0x006e
            return r4
        L_0x006e:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r2 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r2
            r3.L$0 = r6
            r3.label = r8
            java.lang.Object r0 = r0.cWbN6pumKk(r2, r3)
            if (r0 != r4) goto L_0x007b
            return r4
        L_0x007b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x007e:
            r2 = r18
            oOOO0O0O.oO0O0O.OooOOOO r5 = r17.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooOOOO r8 = oOOO0O0O.oO0O0O.OooOOOO.NotModified
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r8)
            if (r5 == 0) goto L_0x0199
            io.ktor.client.statement.HISPj7KHQ7.eyd3OXAZgV(r17)
            io.ktor.client.call.HISPj7KHQ7 r5 = r17.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r5 = r5.BsUTWEAMAI()
            io.ktor.client.call.HISPj7KHQ7 r8 = r17.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r8 = r8.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r8 = r8.getUrl()
            java.util.List r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r17)
            oOOO0O0O.oO0O0O.OooO0O0 r11 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.BsUTWEAMAI()
            boolean r10 = r10.contains(r11)
            if (r10 == 0) goto L_0x00b8
            io.ktor.client.plugins.cache.storage.Wja3o2vx62 r10 = r18.R7N8DF4OVS()
            goto L_0x00bc
        L_0x00b8:
            io.ktor.client.plugins.cache.storage.Wja3o2vx62 r10 = r18.cWbN6pumKk()
        L_0x00bc:
            java.util.Map r11 = R7N8DF4OVS(r17)
            boolean r12 = r11.isEmpty()
            r9 = r9 ^ r12
            if (r9 == 0) goto L_0x00cd
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r5 = r10.HISPj7KHQ7(r8, r11)
            goto L_0x0145
        L_0x00cd:
            oOOO0O0O.oOo0oooO.R7N8DF4OVS r9 = r5.getContent()
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$requestHeaders$1 r12 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$requestHeaders$1
            oOOO0O0O.oO0O0O.OooO0oO r13 = r5.HISPj7KHQ7()
            r12.<init>(r13)
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$requestHeaders$2 r13 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$requestHeaders$2
            oOOO0O0O.oO0O0O.OooO0oO r5 = r5.HISPj7KHQ7()
            r13.<init>(r5)
            kotlin.jvm.functions.Function1 r5 = io.ktor.client.plugins.cache.eyd3OXAZgV.Wja3o2vx62(r9, r12, r13)
            java.util.Set r9 = r10.Wja3o2vx62(r8)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r12 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r13 = 26
            r12.<init>(r13)
            java.util.List r9 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r9, r12)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x00fe:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L_0x0141
            java.lang.Object r12 = r9.next()
            r13 = r12
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r13 = (oOOO0O0O.oO0O00oO.eyd3OXAZgV) r13
            java.util.Map r13 = r13.BsUTWEAMAI()
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L_0x0116
            goto L_0x0142
        L_0x0116:
            java.util.Set r13 = r13.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x011e:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0142
            java.lang.Object r14 = r13.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r15 = r14.getKey()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r14 = r14.getValue()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r5.invoke(r15)
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r14)
            if (r14 != 0) goto L_0x011e
            goto L_0x00fe
        L_0x0141:
            r12 = r6
        L_0x0142:
            r5 = r12
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r5 = (oOOO0O0O.oO0O00oO.eyd3OXAZgV) r5
        L_0x0145:
            if (r5 != 0) goto L_0x0148
            goto L_0x016e
        L_0x0148:
            boolean r6 = r11.isEmpty()
            if (r6 == 0) goto L_0x0152
            java.util.Map r11 = r5.BsUTWEAMAI()
        L_0x0152:
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r6 = new oOOO0O0O.oO0O00oO.eyd3OXAZgV
            boolean r2 = r18.SJowARcXwM()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r2 = Wja3o2vx62(r1, r2)
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r9 = r5.eyd3OXAZgV()
            byte[] r12 = r5.HISPj7KHQ7()
            r6.<init>(r2, r11, r9, r12)
            r10.eyd3OXAZgV(r8, r6)
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r6 = r5.R7N8DF4OVS()
        L_0x016e:
            if (r6 == 0) goto L_0x0187
            oOOO0O0O.oO0O0o.Wja3o2vx62 r1 = r19.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r2 = io.ktor.client.plugins.cache.HISPj7KHQ7.HttpResponseFromCache
            r1.HISPj7KHQ7(r2)
            r3.label = r7
            java.lang.Object r0 = r0.cWbN6pumKk(r6, r3)
            if (r0 != r4) goto L_0x0184
            return r4
        L_0x0184:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x0187:
            io.ktor.client.plugins.cache.InvalidCacheStateException r0 = new io.ktor.client.plugins.cache.InvalidCacheStateException
            io.ktor.client.call.HISPj7KHQ7 r1 = r17.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r1 = r1.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r1 = r1.getUrl()
            r0.<init>(r1)
            throw r0
        L_0x0199:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.Wja3o2vx62.DxDJysLV5r(oOOO0O0O.oO0O0oOo.eyd3OXAZgV, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, io.ktor.client.plugins.cache.HISPj7KHQ7, io.ktor.client.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(boolean r4, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.client.plugins.cache.HttpCacheEntryKt$HttpCacheEntry$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.client.plugins.cache.HttpCacheEntryKt$HttpCacheEntry$1 r0 = (io.ktor.client.plugins.cache.HttpCacheEntryKt$HttpCacheEntry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.cache.HttpCacheEntryKt$HttpCacheEntry$1 r0 = new io.ktor.client.plugins.cache.HttpCacheEntryKt$HttpCacheEntry$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            boolean r4 = r0.Z$0
            java.lang.Object r5 = r0.L$0
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r5 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x004e
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r6 = r5.Wja3o2vx62()
            r0.L$0 = r5
            r0.Z$0 = r4
            r0.label = r3
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r6 = r6.OooOo0(r2, r0)
            if (r6 != r1) goto L_0x004e
            return r1
        L_0x004e:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r6
            byte[] r6 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0(r6)
            io.ktor.client.statement.HISPj7KHQ7.eyd3OXAZgV(r5)
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r0 = new oOOO0O0O.oO0O00oO.eyd3OXAZgV
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r4 = Wja3o2vx62(r5, r4)
            java.util.Map r1 = R7N8DF4OVS(r5)
            r0.<init>(r4, r1, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.Wja3o2vx62.HISPj7KHQ7(boolean, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Map R7N8DF4OVS(C9972eyd3OXAZgV eyd3oxazgv) {
        ArrayList<String> arrayList;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        List<String> Wja3o2vx62 = eyd3oxazgv.HISPj7KHQ7().Wja3o2vx62(OooOO0.OooOo0());
        if (Wja3o2vx62 != null) {
            arrayList = new ArrayList<>();
            for (String o0000OO : Wja3o2vx62) {
                Iterable<String> o0000OO2 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(o0000OO, new String[]{","}, 0, 6);
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o0000OO2, 10));
                for (String o0000ooO : o0000OO2) {
                    arrayList2.add(oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(o0000ooO).toString());
                }
                C8182OooOOOo.o0OOO0o(arrayList2, arrayList);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return HISPj7KHQ7.BsUTWEAMAI();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C7701OooO0oO HISPj7KHQ7 = eyd3oxazgv.o0OOO0o().BsUTWEAMAI().HISPj7KHQ7();
        for (String str : arrayList) {
            String eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(str);
            if (eyd3OXAZgV == null) {
                eyd3OXAZgV = "";
            }
            linkedHashMap.put(str, eyd3OXAZgV);
        }
        return linkedHashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0062 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62 Wja3o2vx62(oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r7, boolean r8) {
        /*
            io.ktor.client.plugins.cache.HttpCacheEntryKt$cacheExpires$1 r0 = io.ktor.client.plugins.cache.HttpCacheEntryKt$cacheExpires$1.INSTANCE
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)
            java.lang.String r2 = "fallback"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            java.util.List r2 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r7)
            r3 = 0
            if (r8 == 0) goto L_0x0041
            r8 = r2
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r4 = r8 instanceof java.util.Collection
            if (r4 == 0) goto L_0x0024
            r4 = r8
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0024
            goto L_0x0041
        L_0x0024:
            java.util.Iterator r8 = r8.iterator()
        L_0x0028:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L_0x0041
            java.lang.Object r4 = r8.next()
            oOOO0O0O.oO0O0O.OooO0O0 r4 = (oOOO0O0O.oO0O0O.OooO0O0) r4
            java.lang.String r4 = r4.Wja3o2vx62()
            java.lang.String r5 = "s-maxage"
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r4, r5, r3)
            if (r4 == 0) goto L_0x0028
            goto L_0x0043
        L_0x0041:
            java.lang.String r5 = "max-age"
        L_0x0043:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r8 = r2.iterator()
        L_0x0049:
            boolean r2 = r8.hasNext()
            r4 = 0
            if (r2 == 0) goto L_0x0062
            java.lang.Object r2 = r8.next()
            r6 = r2
            oOOO0O0O.oO0O0O.OooO0O0 r6 = (oOOO0O0O.oO0O0O.OooO0O0) r6
            java.lang.String r6 = r6.Wja3o2vx62()
            boolean r6 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r6, r5, r3)
            if (r6 == 0) goto L_0x0049
            goto L_0x0063
        L_0x0062:
            r2 = r4
        L_0x0063:
            oOOO0O0O.oO0O0O.OooO0O0 r2 = (oOOO0O0O.oO0O0O.OooO0O0) r2
            if (r2 == 0) goto L_0x0085
            java.lang.String r8 = r2.Wja3o2vx62()
            if (r8 == 0) goto L_0x0085
            java.lang.String r2 = "="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r5 = 6
            java.util.List r8 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r8, r2, r3, r5)
            r2 = 1
            java.lang.Object r8 = r8.get(r2)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L_0x0085
            java.lang.Long r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0OOO0o(r8)
        L_0x0085:
            if (r4 == 0) goto L_0x00a3
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r7 = r7.DxDJysLV5r()
            long r2 = r4.longValue()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)
            long r7 = r7.HISPj7KHQ7()
            long r7 = r7 + r2
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r7 = oOOO0O0O.oOo0o0oO.C9925HISPj7KHQ7.Wja3o2vx62(r7)
            goto L_0x00d9
        L_0x00a3:
            oOOO0O0O.oO0O0O.OooO0oO r7 = r7.HISPj7KHQ7()
            java.lang.String r8 = oOOO0O0O.oO0O0O.OooOO0.OooO0Oo()
            java.lang.String r7 = r7.eyd3OXAZgV(r8)
            if (r7 == 0) goto L_0x00d3
            java.lang.String r8 = "0"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x00cc
            boolean r8 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r7)
            if (r8 == 0) goto L_0x00c0
            goto L_0x00cc
        L_0x00c0:
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r7 = oOOO0O0O.oO0O0O.SJowARcXwM.HISPj7KHQ7(r7)     // Catch:{ all -> 0x00c5 }
            goto L_0x00d9
        L_0x00c5:
            java.lang.Object r7 = r0.invoke()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r7 = (oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62) r7
            goto L_0x00d9
        L_0x00cc:
            java.lang.Object r7 = r0.invoke()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r7 = (oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62) r7
            goto L_0x00d9
        L_0x00d3:
            java.lang.Object r7 = r0.invoke()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r7 = (oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62) r7
        L_0x00d9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.Wja3o2vx62.Wja3o2vx62(oOOO0O0O.ooOOOoo0.eyd3OXAZgV, boolean):oOOO0O0O.oOo0o0oO.Wja3o2vx62");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(io.ktor.client.plugins.cache.HISPj7KHQ7 r7, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1 r0 = (io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1 r0 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x007b
        L_0x0027:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            io.ktor.client.call.HISPj7KHQ7 r9 = r8.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r9 = r9.BsUTWEAMAI()
            java.util.List r2 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r8)
            java.util.List r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r9)
            oOOO0O0O.oO0O0O.OooO0O0 r5 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.BsUTWEAMAI()
            boolean r5 = r2.contains(r5)
            if (r5 == 0) goto L_0x0051
            io.ktor.client.plugins.cache.storage.Wja3o2vx62 r5 = r7.R7N8DF4OVS()
            goto L_0x0055
        L_0x0051:
            io.ktor.client.plugins.cache.storage.Wja3o2vx62 r5 = r7.cWbN6pumKk()
        L_0x0055:
            oOOO0O0O.oO0O0O.OooO0O0 r6 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.eyd3OXAZgV()
            boolean r2 = r2.contains(r6)
            if (r2 != 0) goto L_0x0082
            oOOO0O0O.oO0O0O.OooO0O0 r2 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.eyd3OXAZgV()
            boolean r2 = r4.contains(r2)
            if (r2 == 0) goto L_0x006a
            goto L_0x0082
        L_0x006a:
            io.ktor.http.SJowARcXwM r9 = r9.getUrl()
            boolean r7 = r7.SJowARcXwM()
            r0.label = r3
            java.lang.Object r9 = io.ktor.client.plugins.cache.storage.eyd3OXAZgV.Wja3o2vx62(r5, r9, r8, r7, r0)
            if (r9 != r1) goto L_0x007b
            return r1
        L_0x007b:
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r9 = (oOOO0O0O.oO0O00oO.eyd3OXAZgV) r9
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r7 = r9.R7N8DF4OVS()
            return r7
        L_0x0082:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.Wja3o2vx62.eyd3OXAZgV(io.ktor.client.plugins.cache.HISPj7KHQ7, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
