package io.ktor.client.plugins.cookies;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0O0O.BsUTWEAMAI;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOoo0.C9940HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements C9940HISPj7KHQ7 {
    @NotNull
    private final List<BsUTWEAMAI> container = new ArrayList();
    @NotNull
    private final C8593HISPj7KHQ7 mutex = C8596eyd3OXAZgV.HISPj7KHQ7();
    @NotNull
    private volatile /* synthetic */ long oldestCookie = 0;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0063 A[Catch:{ all -> 0x00bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(io.ktor.http.SJowARcXwM r8, oOOO0O0O.oO0O0O.BsUTWEAMAI r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1 r0 = (io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1 r0 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 != r4) goto L_0x003a
            java.lang.Object r8 = r0.L$3
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            java.lang.Object r9 = r0.L$2
            oOOO0O0O.oO0O0O.BsUTWEAMAI r9 = (oOOO0O0O.oO0O0O.BsUTWEAMAI) r9
            java.lang.Object r1 = r0.L$1
            io.ktor.http.SJowARcXwM r1 = (io.ktor.http.SJowARcXwM) r1
            java.lang.Object r0 = r0.L$0
            io.ktor.client.plugins.cookies.HISPj7KHQ7 r0 = (io.ktor.client.plugins.cookies.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = r8
            r8 = r1
            goto L_0x0059
        L_0x003a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r10 = r7.mutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.label = r4
            java.lang.Object r0 = r10.Wja3o2vx62(r3, r0)
            if (r0 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r0 = r7
        L_0x0059:
            java.lang.String r1 = r9.BsUTWEAMAI()     // Catch:{ all -> 0x00bb }
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r1)     // Catch:{ all -> 0x00bb }
            if (r1 != 0) goto L_0x00bd
            java.util.List<oOOO0O0O.oO0O0O.BsUTWEAMAI> r1 = r0.container     // Catch:{ all -> 0x00bb }
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$2$2 r2 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$2$2     // Catch:{ all -> 0x00bb }
            r2.<init>(r9, r8)     // Catch:{ all -> 0x00bb }
            oOOO0O0O.oO0oO0.C8182OooOOOo.oo0o0Oo(r2, r1)     // Catch:{ all -> 0x00bb }
            java.util.List<oOOO0O0O.oO0O0O.BsUTWEAMAI> r1 = r0.container     // Catch:{ all -> 0x00bb }
            java.lang.String r2 = "requestUrl"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r2)     // Catch:{ all -> 0x00bb }
            java.lang.String r2 = r9.R7N8DF4OVS()     // Catch:{ all -> 0x00bb }
            if (r2 == 0) goto L_0x0085
            java.lang.String r5 = "/"
            r6 = 0
            boolean r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r2, r5, r6)     // Catch:{ all -> 0x00bb }
            if (r2 != r4) goto L_0x0085
            r2 = r9
            goto L_0x008f
        L_0x0085:
            java.lang.String r2 = r8.DxDJysLV5r()     // Catch:{ all -> 0x00bb }
            r4 = 959(0x3bf, float:1.344E-42)
            oOOO0O0O.oO0O0O.BsUTWEAMAI r2 = oOOO0O0O.oO0O0O.BsUTWEAMAI.HISPj7KHQ7(r9, r3, r2, r4)     // Catch:{ all -> 0x00bb }
        L_0x008f:
            java.lang.String r4 = r2.Wja3o2vx62()     // Catch:{ all -> 0x00bb }
            if (r4 == 0) goto L_0x009b
            boolean r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r4)     // Catch:{ all -> 0x00bb }
            if (r4 == 0) goto L_0x00a5
        L_0x009b:
            java.lang.String r8 = r8.cWbN6pumKk()     // Catch:{ all -> 0x00bb }
            r4 = 991(0x3df, float:1.389E-42)
            oOOO0O0O.oO0O0O.BsUTWEAMAI r2 = oOOO0O0O.oO0O0O.BsUTWEAMAI.HISPj7KHQ7(r2, r8, r3, r4)     // Catch:{ all -> 0x00bb }
        L_0x00a5:
            r1.add(r2)     // Catch:{ all -> 0x00bb }
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r8 = r9.DxDJysLV5r()     // Catch:{ all -> 0x00bb }
            if (r8 == 0) goto L_0x00bd
            long r8 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x00bb }
            long r1 = r0.oldestCookie     // Catch:{ all -> 0x00bb }
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 <= 0) goto L_0x00bd
            r0.oldestCookie = r8     // Catch:{ all -> 0x00bb }
            goto L_0x00bd
        L_0x00bb:
            r8 = move-exception
            goto L_0x00c5
        L_0x00bd:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00bb }
            r10.OyIbF7L6XB(r3)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x00c5:
            r10.OyIbF7L6XB(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.HISPj7KHQ7.Wja3o2vx62(io.ktor.http.SJowARcXwM, oOOO0O0O.oO0O0O.BsUTWEAMAI, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void close() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005f A[Catch:{ all -> 0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a6 A[Catch:{ all -> 0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.Serializable eyd3OXAZgV(io.ktor.http.SJowARcXwM r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1 r0 = (io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1 r0 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r8 = r0.L$2
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            java.lang.Object r1 = r0.L$1
            io.ktor.http.SJowARcXwM r1 = (io.ktor.http.SJowARcXwM) r1
            java.lang.Object r0 = r0.L$0
            io.ktor.client.plugins.cookies.HISPj7KHQ7 r0 = (io.ktor.client.plugins.cookies.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0053
        L_0x0034:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r9 = r7.mutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r0 = r9.Wja3o2vx62(r4, r0)
            if (r0 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r0 = r7
            r1 = r8
            r8 = r9
        L_0x0053:
            int r9 = oOOO0O0O.oOo0o0oO.C9925HISPj7KHQ7.HISPj7KHQ7     // Catch:{ all -> 0x00b7 }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00b7 }
            long r5 = r0.oldestCookie     // Catch:{ all -> 0x00b7 }
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 < 0) goto L_0x0093
            java.util.List<oOOO0O0O.oO0O0O.BsUTWEAMAI> r9 = r0.container     // Catch:{ all -> 0x00b7 }
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$cleanup$1 r5 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$cleanup$1     // Catch:{ all -> 0x00b7 }
            r5.<init>(r2)     // Catch:{ all -> 0x00b7 }
            oOOO0O0O.oO0oO0.C8182OooOOOo.oo0o0Oo(r5, r9)     // Catch:{ all -> 0x00b7 }
            java.util.List<oOOO0O0O.oO0O0O.BsUTWEAMAI> r9 = r0.container     // Catch:{ all -> 0x00b7 }
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch:{ all -> 0x00b7 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x00b7 }
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x0076:
            boolean r5 = r9.hasNext()     // Catch:{ all -> 0x00b7 }
            if (r5 == 0) goto L_0x0091
            java.lang.Object r5 = r9.next()     // Catch:{ all -> 0x00b7 }
            oOOO0O0O.oO0O0O.BsUTWEAMAI r5 = (oOOO0O0O.oO0O0O.BsUTWEAMAI) r5     // Catch:{ all -> 0x00b7 }
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r5 = r5.DxDJysLV5r()     // Catch:{ all -> 0x00b7 }
            if (r5 == 0) goto L_0x0076
            long r5 = r5.HISPj7KHQ7()     // Catch:{ all -> 0x00b7 }
            long r2 = java.lang.Math.min(r2, r5)     // Catch:{ all -> 0x00b7 }
            goto L_0x0076
        L_0x0091:
            r0.oldestCookie = r2     // Catch:{ all -> 0x00b7 }
        L_0x0093:
            java.util.List<oOOO0O0O.oO0O0O.BsUTWEAMAI> r9 = r0.container     // Catch:{ all -> 0x00b7 }
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch:{ all -> 0x00b7 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x00b7 }
            r0.<init>()     // Catch:{ all -> 0x00b7 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x00b7 }
        L_0x00a0:
            boolean r2 = r9.hasNext()     // Catch:{ all -> 0x00b7 }
            if (r2 == 0) goto L_0x00b9
            java.lang.Object r2 = r9.next()     // Catch:{ all -> 0x00b7 }
            r3 = r2
            oOOO0O0O.oO0O0O.BsUTWEAMAI r3 = (oOOO0O0O.oO0O0O.BsUTWEAMAI) r3     // Catch:{ all -> 0x00b7 }
            boolean r3 = oOOO0O0O.o00oo000.OooO0O0.OooOOoo(r3, r1)     // Catch:{ all -> 0x00b7 }
            if (r3 == 0) goto L_0x00a0
            r0.add(r2)     // Catch:{ all -> 0x00b7 }
            goto L_0x00a0
        L_0x00b7:
            r9 = move-exception
            goto L_0x00bd
        L_0x00b9:
            r8.OyIbF7L6XB(r4)
            return r0
        L_0x00bd:
            r8.OyIbF7L6XB(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.HISPj7KHQ7.eyd3OXAZgV(io.ktor.http.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.io.Serializable");
    }
}
