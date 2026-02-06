package com.box.androidsdk.content.utils;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000o.C3581DxDJysLV5r;
import oOOO0O0O.o0O000o.C3583OooO0Oo;
import oOOO0O0O.o0O000o.C3584OooO0o0;
import oOOO0O0O.o0O000o.C3591Wja3o2vx62;
import oOOO0O0O.o0O000o.C3592cWbN6pumKk;
import oOOO0O0O.o0O000o.C3593eyd3OXAZgV;

public class FastDateFormat extends Format {
    private static final Map a = new HashMap(7);

    /* renamed from: b  reason: collision with root package name */
    private static final Map f3978b = new HashMap(7);
    private static final Map c = new HashMap(7);
    private static final Map d = new HashMap(7);
    private static final Map e = new HashMap(7);
    private static final long serialVersionUID = 1;
    private transient C3581DxDJysLV5r[] f;
    private transient int g;
    private final Locale mLocale;
    private final boolean mLocaleForced;
    private final String mPattern;
    private final TimeZone mTimeZone;
    private final boolean mTimeZoneForced;

    public FastDateFormat(String str, TimeZone timeZone, Locale locale) {
        if (str != null) {
            this.mPattern = str;
            boolean z = true;
            this.mTimeZoneForced = timeZone != null;
            this.mTimeZone = timeZone == null ? TimeZone.getDefault() : timeZone;
            this.mLocaleForced = locale == null ? false : z;
            this.mLocale = locale == null ? Locale.getDefault() : locale;
            return;
        }
        throw new IllegalArgumentException("The pattern must not be null");
    }

    public static FastDateFormat a(String str) {
        return a(str, (TimeZone) null, (Locale) null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        a();
    }

    public StringBuffer b(Calendar calendar, StringBuffer stringBuffer) {
        for (C3581DxDJysLV5r Wja3o2vx62 : this.f) {
            Wja3o2vx62.Wja3o2vx62(calendar, stringBuffer);
        }
        return stringBuffer;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0020, code lost:
        r0 = r3.mLocale;
        r2 = r4.mLocale;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0014, code lost:
        r0 = r3.mTimeZone;
        r2 = r4.mTimeZone;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.box.androidsdk.content.utils.FastDateFormat
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.box.androidsdk.content.utils.FastDateFormat r4 = (com.box.androidsdk.content.utils.FastDateFormat) r4
            java.lang.String r0 = r3.mPattern
            java.lang.String r2 = r4.mPattern
            if (r0 == r2) goto L_0x0014
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x003a
        L_0x0014:
            java.util.TimeZone r0 = r3.mTimeZone
            java.util.TimeZone r2 = r4.mTimeZone
            if (r0 == r2) goto L_0x0020
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x003a
        L_0x0020:
            java.util.Locale r0 = r3.mLocale
            java.util.Locale r2 = r4.mLocale
            if (r0 == r2) goto L_0x002c
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x003a
        L_0x002c:
            boolean r0 = r3.mTimeZoneForced
            boolean r2 = r4.mTimeZoneForced
            if (r0 != r2) goto L_0x003a
            boolean r0 = r3.mLocaleForced
            boolean r4 = r4.mLocaleForced
            if (r0 != r4) goto L_0x003a
            r4 = 1
            return r4
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.utils.FastDateFormat.equals(java.lang.Object):boolean");
    }

    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (obj instanceof Date) {
            return a((Date) obj, stringBuffer);
        }
        if (obj instanceof Calendar) {
            return a((Calendar) obj, stringBuffer);
        }
        if (obj instanceof Long) {
            return a(((Long) obj).longValue(), stringBuffer);
        }
        throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
    }

    public int hashCode() {
        return this.mLocale.hashCode() + this.mTimeZone.hashCode() + this.mPattern.hashCode() + (this.mTimeZoneForced ? 1 : 0) + (this.mLocaleForced ? 1 : 0);
    }

    public Object parseObject(String str, ParsePosition parsePosition) {
        parsePosition.setIndex(0);
        parsePosition.setErrorIndex(0);
        return null;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("FastDateFormat["), this.mPattern, d9.i.e);
    }

    public static FastDateFormat a(String str, TimeZone timeZone, Locale locale) {
        FastDateFormat fastDateFormat;
        synchronized (FastDateFormat.class) {
            try {
                fastDateFormat = new FastDateFormat(str, timeZone, locale);
                Map map = a;
                FastDateFormat fastDateFormat2 = (FastDateFormat) map.get(fastDateFormat);
                if (fastDateFormat2 == null) {
                    fastDateFormat.a();
                    map.put(fastDateFormat, fastDateFormat);
                } else {
                    fastDateFormat = fastDateFormat2;
                }
            } catch (Throwable th) {
                Class<FastDateFormat> cls = FastDateFormat.class;
                throw th;
            }
        }
        return fastDateFormat;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List b() {
        /*
            r16 = this;
            r0 = r16
            java.text.DateFormatSymbols r1 = new java.text.DateFormatSymbols
            java.util.Locale r2 = r0.mLocale
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String[] r3 = r1.getEras()
            java.lang.String[] r4 = r1.getMonths()
            java.lang.String[] r5 = r1.getShortMonths()
            java.lang.String[] r6 = r1.getWeekdays()
            java.lang.String[] r7 = r1.getShortWeekdays()
            java.lang.String[] r1 = r1.getAmPmStrings()
            java.lang.String r8 = r0.mPattern
            int r8 = r8.length()
            r9 = 0
            r10 = r9
        L_0x002e:
            if (r10 >= r8) goto L_0x0124
            int[] r10 = new int[]{r10}
            java.lang.String r11 = r0.mPattern
            java.lang.String r11 = r0.a((java.lang.String) r11, (int[]) r10)
            r10 = r10[r9]
            int r12 = r11.length()
            if (r12 != 0) goto L_0x0044
            goto L_0x0124
        L_0x0044:
            char r13 = r11.charAt(r9)
            r14 = 121(0x79, float:1.7E-43)
            r15 = 4
            if (r13 == r14) goto L_0x0114
            r14 = 122(0x7a, float:1.71E-43)
            if (r13 == r14) goto L_0x00f6
            r14 = 3
            switch(r13) {
                case 39: goto L_0x00da;
                case 75: goto L_0x00d2;
                case 77: goto L_0x00b9;
                case 83: goto L_0x00b6;
                case 87: goto L_0x00d5;
                case 90: goto L_0x00ad;
                case 97: goto L_0x00a5;
                case 100: goto L_0x00a3;
                case 104: goto L_0x0097;
                case 107: goto L_0x008b;
                case 109: goto L_0x0088;
                case 115: goto L_0x0085;
                case 119: goto L_0x0083;
                default: goto L_0x0055;
            }
        L_0x0055:
            switch(r13) {
                case 68: goto L_0x0081;
                case 69: goto L_0x0074;
                case 70: goto L_0x0070;
                case 71: goto L_0x0068;
                case 72: goto L_0x0064;
                default: goto L_0x0058;
            }
        L_0x0058:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Illegal pattern component: "
            java.lang.String r2 = r2.concat(r11)
            r1.<init>(r2)
            throw r1
        L_0x0064:
            r15 = 11
            goto L_0x00d5
        L_0x0068:
            oOOO0O0O.o0O000o.R7N8DF4OVS r11 = new oOOO0O0O.o0O000o.R7N8DF4OVS
            r11.<init>(r9, r3)
        L_0x006d:
            r12 = r11
            goto L_0x00ee
        L_0x0070:
            r15 = 8
            goto L_0x00d5
        L_0x0074:
            if (r12 >= r15) goto L_0x0078
            r11 = r7
            goto L_0x0079
        L_0x0078:
            r11 = r6
        L_0x0079:
            oOOO0O0O.o0O000o.R7N8DF4OVS r12 = new oOOO0O0O.o0O000o.R7N8DF4OVS
            r13 = 7
            r12.<init>(r13, r11)
            goto L_0x00ee
        L_0x0081:
            r15 = 6
            goto L_0x00d5
        L_0x0083:
            r15 = r14
            goto L_0x00d5
        L_0x0085:
            r15 = 13
            goto L_0x00d5
        L_0x0088:
            r15 = 12
            goto L_0x00d5
        L_0x008b:
            oOOO0O0O.o0O000o.OooO0O0 r11 = new oOOO0O0O.o0O000o.OooO0O0
            r13 = 11
            oOOO0O0O.o0O000o.Wja3o2vx62 r12 = r0.a((int) r13, (int) r12)
            r11.<init>(r12)
            goto L_0x006d
        L_0x0097:
            oOOO0O0O.o0O000o.OooO00o r11 = new oOOO0O0O.o0O000o.OooO00o
            r13 = 10
            oOOO0O0O.o0O000o.Wja3o2vx62 r12 = r0.a((int) r13, (int) r12)
            r11.<init>(r12)
            goto L_0x006d
        L_0x00a3:
            r15 = 5
            goto L_0x00d5
        L_0x00a5:
            oOOO0O0O.o0O000o.R7N8DF4OVS r11 = new oOOO0O0O.o0O000o.R7N8DF4OVS
            r12 = 9
            r11.<init>(r12, r1)
            goto L_0x006d
        L_0x00ad:
            r11 = 1
            if (r12 != r11) goto L_0x00b3
            oOOO0O0O.o0O000o.OyIbF7L6XB r11 = oOOO0O0O.o0O000o.C3588OyIbF7L6XB.eyd3OXAZgV
            goto L_0x006d
        L_0x00b3:
            oOOO0O0O.o0O000o.OyIbF7L6XB r11 = oOOO0O0O.o0O000o.C3588OyIbF7L6XB.Wja3o2vx62
            goto L_0x006d
        L_0x00b6:
            r15 = 14
            goto L_0x00d5
        L_0x00b9:
            r11 = 2
            if (r12 < r15) goto L_0x00c2
            oOOO0O0O.o0O000o.R7N8DF4OVS r12 = new oOOO0O0O.o0O000o.R7N8DF4OVS
            r12.<init>(r11, r4)
            goto L_0x00ee
        L_0x00c2:
            if (r12 != r14) goto L_0x00ca
            oOOO0O0O.o0O000o.R7N8DF4OVS r12 = new oOOO0O0O.o0O000o.R7N8DF4OVS
            r12.<init>(r11, r5)
            goto L_0x00ee
        L_0x00ca:
            if (r12 != r11) goto L_0x00cf
            oOOO0O0O.o0O000o.OooO0OO r11 = oOOO0O0O.o0O000o.OooO0OO.Wja3o2vx62
            goto L_0x006d
        L_0x00cf:
            oOOO0O0O.o0O000o.OooO0OO r11 = oOOO0O0O.o0O000o.OooO0OO.DxDJysLV5r
            goto L_0x006d
        L_0x00d2:
            r13 = 10
            r15 = r13
        L_0x00d5:
            oOOO0O0O.o0O000o.Wja3o2vx62 r11 = r0.a((int) r15, (int) r12)
            goto L_0x006d
        L_0x00da:
            r12 = 1
            java.lang.String r11 = r11.substring(r12)
            int r13 = r11.length()
            if (r13 != r12) goto L_0x00f0
            oOOO0O0O.o0O000o.HISPj7KHQ7 r12 = new oOOO0O0O.o0O000o.HISPj7KHQ7
            char r11 = r11.charAt(r9)
            r12.<init>(r11)
        L_0x00ee:
            r11 = 1
            goto L_0x011e
        L_0x00f0:
            oOOO0O0O.o0O000o.BsUTWEAMAI r12 = new oOOO0O0O.o0O000o.BsUTWEAMAI
            r12.<init>(r11)
            goto L_0x00ee
        L_0x00f6:
            if (r12 < r15) goto L_0x0107
            oOOO0O0O.o0O000o.SJowARcXwM r11 = new oOOO0O0O.o0O000o.SJowARcXwM
            java.util.TimeZone r12 = r0.mTimeZone
            boolean r13 = r0.mTimeZoneForced
            java.util.Locale r14 = r0.mLocale
            r15 = 1
            r11.<init>(r12, r13, r15, r14)
        L_0x0104:
            r12 = r11
            r11 = r15
            goto L_0x011e
        L_0x0107:
            r15 = 1
            oOOO0O0O.o0O000o.SJowARcXwM r11 = new oOOO0O0O.o0O000o.SJowARcXwM
            java.util.TimeZone r12 = r0.mTimeZone
            boolean r13 = r0.mTimeZoneForced
            java.util.Locale r14 = r0.mLocale
            r11.<init>(r12, r13, r9, r14)
            goto L_0x0104
        L_0x0114:
            r11 = 1
            if (r12 < r15) goto L_0x011c
            oOOO0O0O.o0O000o.Wja3o2vx62 r12 = r0.a((int) r11, (int) r12)
            goto L_0x011e
        L_0x011c:
            oOOO0O0O.o0O000o.OooO0OO r12 = oOOO0O0O.o0O000o.OooO0OO.eyd3OXAZgV
        L_0x011e:
            r2.add(r12)
            int r10 = r10 + r11
            goto L_0x002e
        L_0x0124:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.utils.FastDateFormat.b():java.util.List");
    }

    public String a(String str, int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = iArr[0];
        int length = str.length();
        char charAt = str.charAt(i);
        if ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z')) {
            stringBuffer.append(charAt);
            while (true) {
                int i2 = i + 1;
                if (i2 >= length || str.charAt(i2) != charAt) {
                    break;
                }
                stringBuffer.append(charAt);
                i = i2;
            }
        } else {
            stringBuffer.append('\'');
            boolean z = false;
            while (true) {
                if (i >= length) {
                    break;
                }
                char charAt2 = str.charAt(i);
                if (charAt2 == '\'') {
                    int i3 = i + 1;
                    if (i3 >= length || str.charAt(i3) != '\'') {
                        z = !z;
                    } else {
                        stringBuffer.append(charAt2);
                        i = i3;
                    }
                } else if (z || ((charAt2 < 'A' || charAt2 > 'Z') && (charAt2 < 'a' || charAt2 > 'z'))) {
                    stringBuffer.append(charAt2);
                }
                i++;
            }
            i--;
        }
        iArr[0] = i;
        return stringBuffer.toString();
    }

    public String a(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.mTimeZone);
        gregorianCalendar.setTime(date);
        return b(gregorianCalendar, new StringBuffer(this.g)).toString();
    }

    public static String a(TimeZone timeZone, boolean z, int i, Locale locale) {
        String str;
        synchronized (FastDateFormat.class) {
            try {
                C3592cWbN6pumKk cwbn6pumkk = new C3592cWbN6pumKk(timeZone, z, i, locale);
                Map map = e;
                str = (String) map.get(cwbn6pumkk);
                if (str == null) {
                    str = timeZone.getDisplayName(z, i, locale);
                    map.put(cwbn6pumkk, str);
                }
            } catch (Throwable th) {
                Class<FastDateFormat> cls = FastDateFormat.class;
                throw th;
            }
        }
        return str;
    }

    public StringBuffer a(long j, StringBuffer stringBuffer) {
        return a(new Date(j), stringBuffer);
    }

    public StringBuffer a(Calendar calendar, StringBuffer stringBuffer) {
        if (this.mTimeZoneForced) {
            calendar.getTime();
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.mTimeZone);
        }
        return b(calendar, stringBuffer);
    }

    public StringBuffer a(Date date, StringBuffer stringBuffer) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.mTimeZone);
        gregorianCalendar.setTime(date);
        return b(gregorianCalendar, stringBuffer);
    }

    public C3591Wja3o2vx62 a(int i, int i2) {
        if (i2 != 1) {
            return i2 != 2 ? new C3593eyd3OXAZgV(i, i2) : new C3583OooO0Oo(i);
        }
        return new C3584OooO0o0(i);
    }

    public void a() {
        List b2 = b();
        C3581DxDJysLV5r[] dxDJysLV5rArr = (C3581DxDJysLV5r[]) b2.toArray(new C3581DxDJysLV5r[b2.size()]);
        this.f = dxDJysLV5rArr;
        int length = dxDJysLV5rArr.length;
        int i = 0;
        while (true) {
            length--;
            if (length >= 0) {
                i += this.f[length].a();
            } else {
                this.g = i;
                return;
            }
        }
    }
}
