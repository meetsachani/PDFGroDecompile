package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.dc;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.internal.http.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class j {
    private static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5972b;
    private final long c;
    private final String d;
    private final String e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    private j(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.f5972b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.i = z3;
        this.h = z4;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.f5972b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.a.equals(this.a) && jVar.f5972b.equals(this.f5972b) && jVar.d.equals(this.d) && jVar.e.equals(this.e) && jVar.c == this.c && jVar.f == this.f && jVar.g == this.g && jVar.h == this.h && jVar.i == this.i;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.a), 31, this.f5972b), 31, this.d), 31, this.e);
        long j2 = this.c;
        return ((((((((HISPj7KHQ7 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ^ true ? 1 : 0)) * 31) + (this.g ^ true ? 1 : 0)) * 31) + (this.h ^ true ? 1 : 0)) * 31) + (this.i ^ true ? 1 : 0);
    }

    public String toString() {
        return a(false);
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (!str.endsWith(str2) || str.charAt((str.length() - str2.length()) - 1) != '.' || c.d(str)) {
            return false;
        }
        return true;
    }

    private static long b(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e2) {
            if (!str.matches("-?\\d+")) {
                throw e2;
            } else if (str.startsWith("-")) {
                return Long.MIN_VALUE;
            } else {
                return Long.MAX_VALUE;
            }
        }
    }

    public static j a(q qVar, String str) {
        return a(System.currentTimeMillis(), qVar, str);
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x010f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.mbridge.msdk.thrid.okhttp.j a(long r23, com.mbridge.msdk.thrid.okhttp.q r25, java.lang.String r26) {
        /*
            r0 = r26
            int r1 = r26.length()
            r2 = 0
            r3 = 59
            int r4 = com.mbridge.msdk.thrid.okhttp.internal.c.a((java.lang.String) r0, (int) r2, (int) r1, (char) r3)
            r5 = 61
            int r6 = com.mbridge.msdk.thrid.okhttp.internal.c.a((java.lang.String) r0, (int) r2, (int) r4, (char) r5)
            r7 = 0
            if (r6 != r4) goto L_0x0017
            return r7
        L_0x0017:
            java.lang.String r9 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r0, r2, r6)
            boolean r8 = r9.isEmpty()
            if (r8 != 0) goto L_0x0028
            int r8 = com.mbridge.msdk.thrid.okhttp.internal.c.c(r9)
            r10 = -1
            if (r8 == r10) goto L_0x002b
        L_0x0028:
            r0 = r7
            goto L_0x0135
        L_0x002b:
            r8 = 1
            int r6 = r6 + r8
            java.lang.String r6 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r0, r6, r4)
            int r11 = com.mbridge.msdk.thrid.okhttp.internal.c.c(r6)
            if (r11 == r10) goto L_0x0038
            return r7
        L_0x0038:
            int r4 = r4 + r8
            r10 = -1
            r12 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
            r15 = r2
            r16 = r15
            r18 = r16
            r14 = r7
            r17 = r8
            r19 = r10
            r21 = r12
            r8 = r14
        L_0x004d:
            if (r4 >= r1) goto L_0x00bb
            int r7 = com.mbridge.msdk.thrid.okhttp.internal.c.a((java.lang.String) r0, (int) r4, (int) r1, (char) r3)
            int r3 = com.mbridge.msdk.thrid.okhttp.internal.c.a((java.lang.String) r0, (int) r4, (int) r7, (char) r5)
            java.lang.String r4 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r0, r4, r3)
            if (r3 >= r7) goto L_0x0064
            int r3 = r3 + 1
            java.lang.String r3 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r0, r3, r7)
            goto L_0x0066
        L_0x0064:
            java.lang.String r3 = ""
        L_0x0066:
            java.lang.String r5 = "expires"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x0077
            int r4 = r3.length()     // Catch:{ IllegalArgumentException -> 0x00b3 }
            long r21 = a((java.lang.String) r3, (int) r2, (int) r4)     // Catch:{ IllegalArgumentException -> 0x00b3 }
            goto L_0x0083
        L_0x0077:
            java.lang.String r5 = "max-age"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x0086
            long r19 = b(r3)     // Catch:{  }
        L_0x0083:
            r18 = 1
            goto L_0x00b3
        L_0x0086:
            java.lang.String r5 = "domain"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x0095
            java.lang.String r14 = a((java.lang.String) r3)     // Catch:{ IllegalArgumentException -> 0x00b3 }
            r17 = r2
            goto L_0x00b3
        L_0x0095:
            java.lang.String r5 = "path"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x009f
            r8 = r3
            goto L_0x00b3
        L_0x009f:
            java.lang.String r3 = "secure"
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x00a9
            r15 = 1
            goto L_0x00b3
        L_0x00a9:
            java.lang.String r3 = "httponly"
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x00b3
            r16 = 1
        L_0x00b3:
            int r4 = r7 + 1
            r3 = 59
            r5 = 61
            r7 = 0
            goto L_0x004d
        L_0x00bb:
            r0 = -9223372036854775808
            int r3 = (r19 > r0 ? 1 : (r19 == r0 ? 0 : -1))
            if (r3 != 0) goto L_0x00c3
        L_0x00c1:
            r11 = r0
            goto L_0x00e8
        L_0x00c3:
            int r0 = (r19 > r10 ? 1 : (r19 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x00e6
            r0 = 9223372036854775(0x20c49ba5e353f7, double:4.663754807431093E-308)
            int r0 = (r19 > r0 ? 1 : (r19 == r0 ? 0 : -1))
            if (r0 > 0) goto L_0x00d5
            r0 = 1000(0x3e8, double:4.94E-321)
            long r19 = r19 * r0
            goto L_0x00da
        L_0x00d5:
            r19 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x00da:
            long r0 = r23 + r19
            int r3 = (r0 > r23 ? 1 : (r0 == r23 ? 0 : -1))
            if (r3 < 0) goto L_0x00e4
            int r3 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r3 <= 0) goto L_0x00c1
        L_0x00e4:
            r11 = r12
            goto L_0x00e8
        L_0x00e6:
            r11 = r21
        L_0x00e8:
            java.lang.String r0 = r25.g()
            if (r14 != 0) goto L_0x00f1
            r13 = r0
            r1 = 0
            goto L_0x00fb
        L_0x00f1:
            boolean r1 = a((java.lang.String) r0, (java.lang.String) r14)
            if (r1 != 0) goto L_0x00f9
            r1 = 0
            return r1
        L_0x00f9:
            r1 = 0
            r13 = r14
        L_0x00fb:
            int r0 = r0.length()
            int r3 = r13.length()
            if (r0 == r3) goto L_0x0110
            com.mbridge.msdk.thrid.okhttp.internal.publicsuffix.PublicSuffixDatabase r0 = com.mbridge.msdk.thrid.okhttp.internal.publicsuffix.PublicSuffixDatabase.a()
            java.lang.String r0 = r0.a((java.lang.String) r13)
            if (r0 != 0) goto L_0x0110
            return r1
        L_0x0110:
            java.lang.String r0 = "/"
            if (r8 == 0) goto L_0x011d
            boolean r1 = r8.startsWith(r0)
            if (r1 != 0) goto L_0x011b
            goto L_0x011d
        L_0x011b:
            r14 = r8
            goto L_0x012e
        L_0x011d:
            java.lang.String r1 = r25.c()
            r3 = 47
            int r3 = r1.lastIndexOf(r3)
            if (r3 == 0) goto L_0x012d
            java.lang.String r0 = r1.substring(r2, r3)
        L_0x012d:
            r14 = r0
        L_0x012e:
            com.mbridge.msdk.thrid.okhttp.j r0 = new com.mbridge.msdk.thrid.okhttp.j
            r8 = r0
            r10 = r6
            r8.<init>(r9, r10, r11, r13, r14, r15, r16, r17, r18)
        L_0x0135:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.j.a(long, com.mbridge.msdk.thrid.okhttp.q, java.lang.String):com.mbridge.msdk.thrid.okhttp.j");
    }

    private static long a(String str, int i2, int i3) {
        int a2 = a(str, i2, i3, false);
        Matcher matcher = m.matcher(str);
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        while (a2 < i3) {
            int a3 = a(str, a2 + 1, i3, true);
            matcher.region(a2, a3);
            if (i5 == -1 && matcher.usePattern(m).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
                i8 = Integer.parseInt(matcher.group(2));
                i9 = Integer.parseInt(matcher.group(3));
            } else if (i6 != -1 || !matcher.usePattern(l).matches()) {
                if (i7 == -1) {
                    Pattern pattern = k;
                    if (matcher.usePattern(pattern).matches()) {
                        i7 = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                    }
                }
                if (i4 == -1 && matcher.usePattern(j).matches()) {
                    i4 = Integer.parseInt(matcher.group(1));
                }
            } else {
                i6 = Integer.parseInt(matcher.group(1));
            }
            a2 = a(str, a3 + 1, i3, false);
        }
        if (i4 >= 70 && i4 <= 99) {
            i4 += 1900;
        }
        if (i4 >= 0 && i4 <= 69) {
            i4 += 2000;
        }
        if (i4 < 1601) {
            throw new IllegalArgumentException();
        } else if (i7 == -1) {
            throw new IllegalArgumentException();
        } else if (i6 < 1 || i6 > 31) {
            throw new IllegalArgumentException();
        } else if (i5 < 0 || i5 > 23) {
            throw new IllegalArgumentException();
        } else if (i8 < 0 || i8 > 59) {
            throw new IllegalArgumentException();
        } else if (i9 < 0 || i9 > 59) {
            throw new IllegalArgumentException();
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(c.p);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i4);
            gregorianCalendar.set(2, i7 - 1);
            gregorianCalendar.set(5, i6);
            gregorianCalendar.set(11, i5);
            gregorianCalendar.set(12, i8);
            gregorianCalendar.set(13, i9);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    private static int a(String str, int i2, int i3, boolean z) {
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (((charAt < ' ' && charAt != 9) || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    private static String a(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String a2 = c.a(str);
            if (a2 != null) {
                return a2;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static List<j> a(q qVar, p pVar) {
        List<String> c2 = pVar.c("Set-Cookie");
        int size = c2.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            j a2 = a(qVar, c2.get(i2));
            if (a2 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(a2);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public String a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(dc.T);
        sb.append(this.f5972b);
        if (this.h) {
            if (this.c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(d.a(new Date(this.c)));
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
