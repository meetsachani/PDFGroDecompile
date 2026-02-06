package io.ktor.client.plugins.cookies;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.ironsource.d9;
import java.io.Closeable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8390OoooO0O;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOoo0.C9940HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV implements Closeable {
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("HttpCookies");
    public static final Wja3o2vx62 o0000OO0 = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public final List<Function2<C9940HISPj7KHQ7, C9872eyd3OXAZgV<? super Unit>, Object>> defaults;
    @NotNull
    private final C8395OoooOoO initializer = HISPj7KHQ7.SJowARcXwM(C8390OoooO0O.o0000OO0, C8374OooOooO.eyd3OXAZgV(), (CoroutineStart) null, new HttpCookies$initializer$1(this, (C9872eyd3OXAZgV<? super HttpCookies$initializer$1>) null), 2);
    /* access modifiers changed from: private */
    @NotNull
    public final C9940HISPj7KHQ7 storage;

    public eyd3OXAZgV(C9940HISPj7KHQ7 hISPj7KHQ7, List list) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, d9.a.k);
        C8255OooO0o0.OooOOO0(list, RemoteConfigComponent.DEFAULTS_FILE_NAME);
        this.storage = hISPj7KHQ7;
        this.defaults = list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0063 A[PHI: r7 
      PHI: (r7v2 java.lang.Object) = (r7v5 java.lang.Object), (r7v1 java.lang.Object) binds: [B:19:0x0060, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0O0(io.ktor.http.SJowARcXwM r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.client.plugins.cookies.HttpCookies$get$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.client.plugins.cookies.HttpCookies$get$1 r0 = (io.ktor.client.plugins.cookies.HttpCookies$get$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.cookies.HttpCookies$get$1 r0 = new io.ktor.client.plugins.cookies.HttpCookies$get$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0063
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$1
            io.ktor.http.SJowARcXwM r6 = (io.ktor.http.SJowARcXwM) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.client.plugins.cookies.eyd3OXAZgV r2 = (io.ktor.client.plugins.cookies.eyd3OXAZgV) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0051
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oO0oOoO0.OoooOoO r7 = r5.initializer
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r7.OoooOoO(r0)
            if (r7 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r2 = r5
        L_0x0051:
            oOOO0O0O.oOoo0.HISPj7KHQ7 r7 = r2.storage
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            io.ktor.client.plugins.cookies.HISPj7KHQ7 r7 = (io.ktor.client.plugins.cookies.HISPj7KHQ7) r7
            java.io.Serializable r7 = r7.eyd3OXAZgV(r6, r0)
            if (r7 != r1) goto L_0x0063
            return r1
        L_0x0063:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.eyd3OXAZgV.OooO0O0(io.ktor.http.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v25, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: kotlin.collections.EmptyList} */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0143, code lost:
        if (r5 >= r7.length()) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0145, code lost:
        r0 = r7.substring(r5);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "this as java.lang.String).substring(startIndex)");
        r12.add(r0);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0oo(oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r21) {
        /*
            r19 = this;
            r0 = r21
            boolean r1 = r0 instanceof io.ktor.client.plugins.cookies.HttpCookies$saveCookiesFrom$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            io.ktor.client.plugins.cookies.HttpCookies$saveCookiesFrom$1 r1 = (io.ktor.client.plugins.cookies.HttpCookies$saveCookiesFrom$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r19
            goto L_0x001e
        L_0x0017:
            io.ktor.client.plugins.cookies.HttpCookies$saveCookiesFrom$1 r1 = new io.ktor.client.plugins.cookies.HttpCookies$saveCookiesFrom$1
            r2 = r19
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.label
            r5 = 1
            if (r4 == 0) goto L_0x0043
            if (r4 != r5) goto L_0x003b
            java.lang.Object r4 = r1.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r6 = r1.L$1
            io.ktor.http.SJowARcXwM r6 = (io.ktor.http.SJowARcXwM) r6
            java.lang.Object r7 = r1.L$0
            io.ktor.client.plugins.cookies.eyd3OXAZgV r7 = (io.ktor.client.plugins.cookies.eyd3OXAZgV) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r8 = r5
            goto L_0x018d
        L_0x003b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0043:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r0 = io.ktor.client.statement.HISPj7KHQ7.DxDJysLV5r(r20)
            io.ktor.http.SJowARcXwM r0 = r0.getUrl()
            oOOO0O0O.oO0O0O.OooO0oO r4 = r20.HISPj7KHQ7()
            java.lang.String r6 = oOOO0O0O.oO0O0O.OooOO0.OooOOOo()
            java.util.List r4 = r4.Wja3o2vx62(r6)
            if (r4 == 0) goto L_0x0091
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0062:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0091
            java.lang.Object r6 = r4.next()
            java.lang.String r6 = (java.lang.String) r6
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r7 = oOOO0O0O.oOoo0.C9942eyd3OXAZgV.LOGGER
            java.lang.String r8 = "Received cookie "
            java.lang.String r9 = " in response for "
            java.lang.StringBuilder r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r8, r6, r9)
            io.ktor.client.call.HISPj7KHQ7 r8 = r20.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r8 = r8.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r8 = r8.getUrl()
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r7.trace(r6)
            goto L_0x0062
        L_0x0091:
            oOOO0O0O.oO0O0O.OooO0oO r4 = r20.HISPj7KHQ7()
            java.lang.String r6 = oOOO0O0O.oO0O0O.OooOO0.OooOOOo()
            java.util.List r4 = r4.Wja3o2vx62(r6)
            if (r4 == 0) goto L_0x017f
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
        L_0x00aa:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x015a
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r8)
            r8 = 6
            r9 = 44
            r10 = 0
            int r8 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r9, r10, r10, r8)
            r11 = -1
            if (r8 != r11) goto L_0x00ce
            java.util.List r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r7)
            r17 = r0
            goto L_0x0150
        L_0x00ce:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r13 = 61
            r14 = 4
            int r15 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r13, r8, r10, r14)
            r5 = 59
            int r16 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r5, r8, r10, r14)
            r5 = r10
            r11 = r16
        L_0x00e3:
            int r9 = r7.length()
            java.lang.String r10 = "this as java.lang.String).substring(startIndex)"
            if (r5 >= r9) goto L_0x013d
            if (r8 <= 0) goto L_0x013d
            r9 = 0
            if (r15 >= r8) goto L_0x00f4
            int r15 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r13, r8, r9, r14)
        L_0x00f4:
            int r13 = r8 + 1
            r17 = r0
            r0 = 44
            int r13 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r0, r13, r9, r14)
        L_0x00fe:
            r18 = r13
            r13 = r8
            r8 = r18
            if (r8 < 0) goto L_0x010e
            if (r8 >= r15) goto L_0x010e
            int r13 = r8 + 1
            int r13 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r0, r13, r9, r14)
            goto L_0x00fe
        L_0x010e:
            r0 = 59
            if (r11 >= r13) goto L_0x0116
            int r11 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r0, r13, r9, r14)
        L_0x0116:
            if (r15 >= 0) goto L_0x0124
            java.lang.String r0 = r7.substring(r5)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r10)
            r12.add(r0)
        L_0x0122:
            r7 = r12
            goto L_0x0150
        L_0x0124:
            r10 = -1
            if (r11 == r10) goto L_0x0129
            if (r11 <= r15) goto L_0x0137
        L_0x0129:
            java.lang.String r5 = r7.substring(r5, r13)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r0)
            r12.add(r5)
            int r5 = r13 + 1
        L_0x0137:
            r10 = r9
            r0 = r17
            r13 = 61
            goto L_0x00e3
        L_0x013d:
            r17 = r0
            int r0 = r7.length()
            if (r5 >= r0) goto L_0x0122
            java.lang.String r0 = r7.substring(r5)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r10)
            r12.add(r0)
            goto L_0x0122
        L_0x0150:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0OOO0o(r7, r6)
            r0 = r17
            r5 = 1
            goto L_0x00aa
        L_0x015a:
            r17 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 10
            int r4 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r6, r4)
            r0.<init>(r4)
            java.util.Iterator r4 = r6.iterator()
        L_0x016b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0183
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            oOOO0O0O.oO0O0O.BsUTWEAMAI r5 = io.ktor.http.eyd3OXAZgV.Wja3o2vx62(r5)
            r0.add(r5)
            goto L_0x016b
        L_0x017f:
            r17 = r0
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE
        L_0x0183:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r4 = r0
            r7 = r2
            r6 = r17
        L_0x018d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x01ad
            java.lang.Object r0 = r4.next()
            oOOO0O0O.oO0O0O.BsUTWEAMAI r0 = (oOOO0O0O.oO0O0O.BsUTWEAMAI) r0
            oOOO0O0O.oOoo0.HISPj7KHQ7 r5 = r7.storage
            r1.L$0 = r7
            r1.L$1 = r6
            r1.L$2 = r4
            r8 = 1
            r1.label = r8
            io.ktor.client.plugins.cookies.HISPj7KHQ7 r5 = (io.ktor.client.plugins.cookies.HISPj7KHQ7) r5
            java.lang.Object r0 = r5.Wja3o2vx62(r6, r0, r1)
            if (r0 != r3) goto L_0x018d
            return r3
        L_0x01ad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.eyd3OXAZgV.OooO0oo(oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOOO(io.ktor.client.request.Wja3o2vx62 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.client.plugins.cookies.HttpCookies$sendCookiesWith$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.client.plugins.cookies.HttpCookies$sendCookiesWith$1 r0 = (io.ktor.client.plugins.cookies.HttpCookies$sendCookiesWith$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.cookies.HttpCookies$sendCookiesWith$1 r0 = new io.ktor.client.plugins.cookies.HttpCookies$sendCookiesWith$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r8 = r0.L$0
            io.ktor.client.request.Wja3o2vx62 r8 = (io.ktor.client.request.Wja3o2vx62) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0056
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            io.ktor.http.R7N8DF4OVS r9 = r8.OyIbF7L6XB()
            java.lang.String r2 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r2)
            io.ktor.http.R7N8DF4OVS r2 = new io.ktor.http.R7N8DF4OVS
            r2.<init>()
            oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOoo(r2, r9)
            io.ktor.http.SJowARcXwM r9 = r2.Wja3o2vx62()
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r7.OooO0O0(r9, r0)
            if (r9 != r1) goto L_0x0056
            return r1
        L_0x0056:
            java.util.List r9 = (java.util.List) r9
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r3
            if (r0 == 0) goto L_0x0099
            int r0 = oOOO0O0O.oOoo0.C9942eyd3OXAZgV.HISPj7KHQ7
            r1 = r9
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            io.ktor.client.plugins.cookies.HttpCookiesKt$renderClientCookies$1 r5 = io.ktor.client.plugins.cookies.HttpCookiesKt$renderClientCookies$1.INSTANCE
            r3 = 0
            r4 = 0
            java.lang.String r2 = "; "
            r6 = 30
            java.lang.String r9 = oOOO0O0O.oO0oO0.OooOO0.o0000O0O(r1, r2, r3, r4, r5, r6)
            oOOO0O0O.oO0O0O.OooO0oo r0 = r8.HISPj7KHQ7()
            java.lang.String r1 = oOOO0O0O.oO0O0O.OooOO0.OooO00o()
            r0.OooO0O0(r1, r9)
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r0 = oOOO0O0O.oOoo0.C9942eyd3OXAZgV.LOGGER
            java.lang.String r1 = "Sending cookie "
            java.lang.String r2 = " for "
            java.lang.StringBuilder r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r1, r9, r2)
            io.ktor.http.R7N8DF4OVS r8 = r8.OyIbF7L6XB()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r0.trace(r8)
            goto L_0x00a4
        L_0x0099:
            oOOO0O0O.oO0O0O.OooO0oo r8 = r8.HISPj7KHQ7()
            java.lang.String r9 = oOOO0O0O.oO0O0O.OooOO0.OooO00o()
            r8.OooO00o(r9)
        L_0x00a4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.eyd3OXAZgV.OooOOO(io.ktor.client.request.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OyIbF7L6XB(io.ktor.client.request.Wja3o2vx62 r21, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r22) {
        /*
            r20 = this;
            r0 = r22
            boolean r1 = r0 instanceof io.ktor.client.plugins.cookies.HttpCookies$captureHeaderCookies$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            io.ktor.client.plugins.cookies.HttpCookies$captureHeaderCookies$1 r1 = (io.ktor.client.plugins.cookies.HttpCookies$captureHeaderCookies$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r20
            goto L_0x001e
        L_0x0017:
            io.ktor.client.plugins.cookies.HttpCookies$captureHeaderCookies$1 r1 = new io.ktor.client.plugins.cookies.HttpCookies$captureHeaderCookies$1
            r2 = r20
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.label
            r5 = 1
            if (r4 == 0) goto L_0x0042
            if (r4 != r5) goto L_0x003a
            java.lang.Object r4 = r1.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r6 = r1.L$1
            io.ktor.http.SJowARcXwM r6 = (io.ktor.http.SJowARcXwM) r6
            java.lang.Object r7 = r1.L$0
            io.ktor.client.plugins.cookies.eyd3OXAZgV r7 = (io.ktor.client.plugins.cookies.eyd3OXAZgV) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00d3
        L_0x003a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            io.ktor.http.R7N8DF4OVS r0 = r21.OyIbF7L6XB()
            java.lang.String r4 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            io.ktor.http.R7N8DF4OVS r4 = new io.ktor.http.R7N8DF4OVS
            r4.<init>()
            oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOoo(r4, r0)
            io.ktor.http.SJowARcXwM r0 = r4.Wja3o2vx62()
            oOOO0O0O.oO0O0O.OooO0oo r4 = r21.HISPj7KHQ7()
            java.lang.String r6 = oOOO0O0O.oO0O0O.OooOO0.OooO00o()
            java.lang.String r4 = r4.SJowARcXwM(r6)
            if (r4 == 0) goto L_0x00ca
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r6 = oOOO0O0O.oOoo0.C9942eyd3OXAZgV.LOGGER
            java.lang.String r7 = "Saving cookie "
            java.lang.String r8 = " for "
            java.lang.StringBuilder r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r7, r4, r8)
            io.ktor.http.R7N8DF4OVS r8 = r21.OyIbF7L6XB()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.trace(r7)
            java.util.Map r4 = io.ktor.http.eyd3OXAZgV.HISPj7KHQ7(r4, r5)
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r4.size()
            r6.<init>(r7)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x0097:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x00cb
            java.lang.Object r7 = r4.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            r10 = r8
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r7 = r7.getValue()
            r11 = r7
            java.lang.String r11 = (java.lang.String) r11
            oOOO0O0O.oO0O0O.BsUTWEAMAI r7 = new oOOO0O0O.oO0O0O.BsUTWEAMAI
            io.ktor.http.CookieEncoding r12 = io.ktor.http.CookieEncoding.URI_ENCODING
            java.util.Map r19 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
            r17 = 0
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r6.add(r7)
            goto L_0x0097
        L_0x00ca:
            r6 = 0
        L_0x00cb:
            if (r6 == 0) goto L_0x00f2
            java.util.Iterator r4 = r6.iterator()
            r6 = r0
            r7 = r2
        L_0x00d3:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x00f2
            java.lang.Object r0 = r4.next()
            oOOO0O0O.oO0O0O.BsUTWEAMAI r0 = (oOOO0O0O.oO0O0O.BsUTWEAMAI) r0
            oOOO0O0O.oOoo0.HISPj7KHQ7 r8 = r7.storage
            r1.L$0 = r7
            r1.L$1 = r6
            r1.L$2 = r4
            r1.label = r5
            io.ktor.client.plugins.cookies.HISPj7KHQ7 r8 = (io.ktor.client.plugins.cookies.HISPj7KHQ7) r8
            java.lang.Object r0 = r8.Wja3o2vx62(r6, r0, r1)
            if (r0 != r3) goto L_0x00d3
            return r3
        L_0x00f2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.eyd3OXAZgV.OyIbF7L6XB(io.ktor.client.request.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void close() {
        this.storage.close();
    }
}
