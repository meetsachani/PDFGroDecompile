package com.inmobi.media;

import com.ironsource.qt;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: com.inmobi.media.i  reason: case insensitive filesystem */
public final class C5849i {
    public final int a = (new Random().nextInt() & Integer.MAX_VALUE);

    /* renamed from: b  reason: collision with root package name */
    public int f4509b;
    public String c;
    public String d;
    public final long e = System.currentTimeMillis();
    public final long f = System.currentTimeMillis();
    public long g;
    public long h;

    public final C5849i a(String str, String str2, C5919m9 m9Var, int i, long j) {
        long j2;
        int i2;
        long j3;
        int i3;
        long j4;
        long j5;
        String[] strArr;
        String[] strArr2;
        String str3 = str;
        String str4 = str2;
        C5919m9 m9Var2 = m9Var;
        C8255OooO0o0.OooOOO0(str3, "url");
        C8255OooO0o0.OooOOO0(str4, "locationOnDisk");
        C8255OooO0o0.OooOOO0(m9Var2, qt.n);
        Map map = m9Var2.e;
        long currentTimeMillis = System.currentTimeMillis();
        List list = map != null ? (List) map.get("Date") : null;
        int i4 = 0;
        long a2 = (list == null || list.isEmpty()) ? 0 : a((String) list.get(0));
        List list2 = map != null ? (List) map.get("Cache-Control") : null;
        if (list2 != null && !list2.isEmpty()) {
            String[] strArr3 = (String[]) OooOO0.o0000OO((String) list2.get(0), new String[]{","}, 0, 6).toArray(new String[0]);
            int length = strArr3.length;
            int i5 = 0;
            i2 = 0;
            j3 = 0;
            j2 = 0;
            while (true) {
                i3 = 1;
                if (i5 >= length) {
                    break;
                }
                String str5 = strArr[i5];
                int length2 = str5.length() - 1;
                int i6 = i4;
                while (true) {
                    if (i4 > length2) {
                        strArr2 = strArr;
                        break;
                    }
                    strArr2 = strArr;
                    boolean z = C8255OooO0o0.OooOOo(str5.charAt(i6 == 0 ? i4 : length2), 32) <= 0;
                    if (i6 == 0) {
                        if (!z) {
                            strArr = strArr2;
                            i3 = 1;
                            i6 = 1;
                        } else {
                            i4++;
                        }
                    } else if (!z) {
                        i3 = 1;
                        break;
                    } else {
                        length2--;
                    }
                    strArr = strArr2;
                    i3 = 1;
                }
                String a3 = C5857i7.a(length2, i3, str5, i4);
                if (!"no-cache".equals(a3) && !"no-store".equals(a3)) {
                    if (C8337OooOOo0.o0ooOOo(a3, "max-age=", false)) {
                        try {
                            String substring = a3.substring(8);
                            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                            j3 = Long.parseLong(substring);
                        } catch (Exception unused) {
                        }
                    } else if (C8337OooOOo0.o0ooOOo(a3, "stale-while-revalidate=", false)) {
                        String substring2 = a3.substring(23);
                        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                        j2 = Long.parseLong(substring2);
                    } else if ("must-revalidate".equals(a3) || "proxy-revalidate".equals(a3)) {
                        i2 = i3;
                    }
                }
                i5++;
                strArr3 = strArr2;
                i4 = 0;
            }
        } else {
            i3 = 0;
            j3 = 0;
            i2 = 0;
            j2 = 0;
        }
        List list3 = map != null ? (List) map.get("Expires") : null;
        long a4 = (list3 == null || list3.isEmpty()) ? 0 : a((String) list3.get(0));
        if (i3 != 0) {
            long j6 = (long) 1000;
            j4 = (j3 * j6) + currentTimeMillis;
            if (i2 == 0) {
                long j7 = (j2 * j6) + j4;
                j5 = j4;
                j4 = j7;
                this.c = str3;
                this.d = str4;
                this.f4509b = i;
                long j8 = (((long) 1000) * j) + currentTimeMillis;
                this.g = j8;
                this.h = j5;
                this.g = Math.min(j8, j4);
                return this;
            }
        } else if (1 > a2 || a2 > a4) {
            j5 = 0;
            j4 = 0;
            this.c = str3;
            this.d = str4;
            this.f4509b = i;
            long j82 = (((long) 1000) * j) + currentTimeMillis;
            this.g = j82;
            this.h = j5;
            this.g = Math.min(j82, j4);
            return this;
        } else {
            j4 = (a4 - a2) + currentTimeMillis;
        }
        j5 = j4;
        this.c = str3;
        this.d = str4;
        this.f4509b = i;
        long j822 = (((long) 1000) * j) + currentTimeMillis;
        this.g = j822;
        this.h = j5;
        this.g = Math.min(j822, j4);
        return this;
    }

    public static long a(String str) {
        try {
            Date parse = new SimpleDateFormat("EEE,dd MMM yyyy HH:mm:ss z", Locale.ENGLISH).parse(str);
            if (parse != null) {
                return parse.getTime();
            }
            return 0;
        } catch (ParseException e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            return 0;
        }
    }
}
