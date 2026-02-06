package io.ktor.http;

import com.ironsource.d9;
import java.util.Map;
import java.util.Set;
import kotlin.collections.HISPj7KHQ7;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOOoo.C8323cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final Regex clientCookieHeaderPattern = new Regex("(^|;)\\s*([^;=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");
    @NotNull
    private static final Set<Character> cookieCharsShouldBeEscaped = C8179OooO0oO.o00000O0(new Character[]{';', ',', '\"'});
    @NotNull
    private static final Set<String> loweredPartNames = C8179OooO0oO.o00000O0(new String[]{"max-age", "expires", d9.i.D, "path", "secure", "httponly", "$x-enc"});

    public static final Map HISPj7KHQ7(String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "cookiesHeader");
        return HISPj7KHQ7.OooO0o0(C8313OooO0Oo.cWbN6pumKk(new C8323cWbN6pumKk(C8313OooO0Oo.cWbN6pumKk(Regex.findAll$default(clientCookieHeaderPattern, str, 0, 2, (Object) null), CookieKt$parseClientCookiesHeader$1.INSTANCE), true, new CookieKt$parseClientCookiesHeader$2(z)), CookieKt$parseClientCookiesHeader$3.INSTANCE));
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0186  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final oOOO0O0O.oO0O0O.BsUTWEAMAI Wja3o2vx62(java.lang.String r15) {
        /*
            r0 = 1
            java.lang.String r1 = "cookiesHeader"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            r1 = 0
            java.util.Map r15 = HISPj7KHQ7(r15, r1)
            java.util.Set r2 = r15.entrySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01bb
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "$"
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r4, r5, r1)
            r4 = r4 ^ r0
            if (r4 == 0) goto L_0x0015
            java.lang.String r2 = "$x-enc"
            java.lang.Object r2 = r15.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x0043
            io.ktor.http.CookieEncoding r2 = io.ktor.http.CookieEncoding.valueOf(r2)
            if (r2 != 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r7 = r2
            goto L_0x0046
        L_0x0043:
            io.ktor.http.CookieEncoding r2 = io.ktor.http.CookieEncoding.RAW
            goto L_0x0041
        L_0x0046:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r4 = r15.size()
            int r4 = oOOO0O0O.oO0oO0.C8190OooOoO0.Wja3o2vx62(r4)
            r2.<init>(r4)
            java.util.Set r4 = r15.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x005d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x007b
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0O(r6)
            java.lang.Object r5 = r5.getValue()
            r2.put(r6, r5)
            goto L_0x005d
        L_0x007b:
            java.lang.Object r4 = r3.getKey()
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r3.getValue()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r6 = "encodedValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r6)
            java.lang.String r6 = "encoding"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r6)
            int[] r6 = oOOO0O0O.oO0O0O.cWbN6pumKk.HISPj7KHQ7
            int r8 = r7.ordinal()
            r6 = r6[r8]
            if (r6 == r0) goto L_0x00b9
            r8 = 2
            if (r6 == r8) goto L_0x00b9
            r8 = 3
            if (r6 == r8) goto L_0x00b4
            r8 = 4
            if (r6 != r8) goto L_0x00ae
            r6 = 11
            java.lang.String r0 = io.ktor.http.HISPj7KHQ7.SJowARcXwM(r4, r1, r1, r0, r6)
        L_0x00ab:
            r6 = r0
            goto L_0x011b
        L_0x00ae:
            kotlin.NoWhenBranchMatchedException r15 = new kotlin.NoWhenBranchMatchedException
            r15.<init>()
            throw r15
        L_0x00b4:
            java.lang.String r0 = oOOO0O0O.oO0O0o0O.eyd3OXAZgV.HISPj7KHQ7(r4)
            goto L_0x00ab
        L_0x00b9:
            int r6 = r4.length()
            r8 = r1
        L_0x00be:
            java.lang.String r9 = ""
            if (r8 >= r6) goto L_0x00d7
            char r10 = r4.charAt(r8)
            boolean r10 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOo(r10)
            if (r10 != 0) goto L_0x00d5
            int r6 = r4.length()
            java.lang.CharSequence r6 = r4.subSequence(r8, r6)
            goto L_0x00d8
        L_0x00d5:
            int r8 = r8 + r0
            goto L_0x00be
        L_0x00d7:
            r6 = r9
        L_0x00d8:
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = "\""
            boolean r6 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r6, r8, r1)
            if (r6 == 0) goto L_0x011a
            int r6 = r4.length()
            int r6 = r6 + -1
            if (r6 < 0) goto L_0x0103
        L_0x00ec:
            int r10 = r6 + -1
            char r11 = r4.charAt(r6)
            boolean r11 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOo(r11)
            if (r11 != 0) goto L_0x00fe
            int r6 = r6 + r0
            java.lang.CharSequence r9 = r4.subSequence(r1, r6)
            goto L_0x0103
        L_0x00fe:
            if (r10 >= 0) goto L_0x0101
            goto L_0x0103
        L_0x0101:
            r6 = r10
            goto L_0x00ec
        L_0x0103:
            java.lang.String r0 = r9.toString()
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r0, r8, r1)
            if (r0 == 0) goto L_0x011a
            java.lang.CharSequence r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000O0O(r0)
            goto L_0x00ab
        L_0x011a:
            r6 = r4
        L_0x011b:
            java.lang.String r0 = "max-age"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0133
            long r8 = java.lang.Long.parseLong(r0)
            r10 = 0
            r12 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO0O(r8, r10, r12)
            int r1 = (int) r0
        L_0x0133:
            r8 = r1
            java.lang.String r0 = "expires"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0153
            int r1 = oOOO0O0O.oO0O0O.SJowARcXwM.HISPj7KHQ7
            java.lang.CharSequence r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r0)
            java.lang.String r0 = r0.toString()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r0 = io.ktor.http.Wja3o2vx62.R7N8DF4OVS(r0)     // Catch:{ InvalidCookieDateException -> 0x014d }
            goto L_0x0151
        L_0x014d:
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r0 = oOOO0O0O.oO0O0O.SJowARcXwM.HISPj7KHQ7(r0)
        L_0x0151:
            r9 = r0
            goto L_0x0155
        L_0x0153:
            r0 = 0
            goto L_0x0151
        L_0x0155:
            java.lang.String r0 = "domain"
            java.lang.Object r0 = r2.get(r0)
            r10 = r0
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r0 = "path"
            java.lang.Object r0 = r2.get(r0)
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r0 = "secure"
            boolean r12 = r2.containsKey(r0)
            java.lang.String r0 = "httponly"
            boolean r13 = r2.containsKey(r0)
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.util.Set r15 = r15.entrySet()
            java.util.Iterator r15 = r15.iterator()
        L_0x0180:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x01b4
            java.lang.Object r0 = r15.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Set<java.lang.String> r2 = loweredPartNames
            java.lang.String r4 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0O(r1)
            boolean r2 = r2.contains(r4)
            if (r2 != 0) goto L_0x0180
            java.lang.Object r2 = r3.getKey()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0180
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r14.put(r1, r0)
            goto L_0x0180
        L_0x01b4:
            oOOO0O0O.oO0O0O.BsUTWEAMAI r15 = new oOOO0O0O.oO0O0O.BsUTWEAMAI
            r4 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r15
        L_0x01bb:
            java.util.NoSuchElementException r15 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.eyd3OXAZgV.Wja3o2vx62(java.lang.String):oOOO0O0O.oO0O0O.BsUTWEAMAI");
    }

    public static final boolean eyd3OXAZgV(char c) {
        return C8253OooO0Oo.OooOo(c) || C8255OooO0o0.OooOOo(c, 32) < 0 || cookieCharsShouldBeEscaped.contains(Character.valueOf(c));
    }
}
