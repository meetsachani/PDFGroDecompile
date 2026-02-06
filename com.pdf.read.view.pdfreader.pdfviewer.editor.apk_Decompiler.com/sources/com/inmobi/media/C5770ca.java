package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import com.facebook.AuthenticationTokenClaims;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Regex;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.ca  reason: case insensitive filesystem */
public abstract class C5770ca {
    public static int a = Integer.MIN_VALUE;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f4474b = null;
    public static String c = null;
    public static String d = null;
    public static String e = null;
    public static String f = null;
    public static String g = null;
    public static String h = null;
    public static int i = Integer.MIN_VALUE;
    public static String j;
    public static String k;
    public static String l;
    public static String m;
    public static Location n;

    public static void a(boolean z) {
        f4474b = Boolean.valueOf(z);
        Context d2 = Kb.d();
        if (d2 != null) {
            Kb.a((Runnable) new C2023OooOO0O(8, d2, z));
        }
    }

    public static Location b() {
        Location location = n;
        if (location != null) {
            return location;
        }
        Context d2 = Kb.d();
        Location location2 = null;
        if (d2 == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        String string = C5781d6.a(d2, "user_info_store").a.getString(AuthenticationTokenClaims.JSON_KEY_USER_LOCATION, (String) null);
        if (string == null) {
            return null;
        }
        Location location3 = new Location("");
        try {
            String[] strArr = (String[]) new Regex(",").split(string, 0).toArray(new String[0]);
            location3.setLatitude(Double.parseDouble(strArr[0]));
            location3.setLongitude(Double.parseDouble(strArr[1]));
            location3.setAccuracy(Float.parseFloat(strArr[2]));
            location3.setTime(Long.parseLong(strArr[3]));
            location2 = location3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
        }
        n = location2;
        return location2;
    }

    public static boolean c() {
        Boolean bool = f4474b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context d2 = Kb.d();
        if (d2 != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            f4474b = Boolean.valueOf(C5781d6.a(d2, "user_info_store").a.getBoolean("user_age_restricted", false));
        }
        Boolean bool2 = f4474b;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    public static final void a(Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "$it");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        C5796e6.a(C5781d6.a(context, "user_info_store"), "user_age_restricted", z, false, 4, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x028d  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x02a7  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x02b1  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x02cb  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x02d5  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0313  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x031d  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x0341  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x035b  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x0366  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0369  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap a() {
        /*
            r0 = 1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            int r2 = a
            java.lang.String r3 = "user_info_store"
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r4) goto L_0x000f
            goto L_0x0027
        L_0x000f:
            android.content.Context r2 = com.inmobi.media.Kb.d()
            if (r2 != 0) goto L_0x0017
            r2 = r4
            goto L_0x0025
        L_0x0017:
            java.util.concurrent.ConcurrentHashMap r5 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r2 = com.inmobi.media.C5781d6.a(r2, r3)
            java.lang.String r5 = "user_age"
            android.content.SharedPreferences r2 = r2.a
            int r2 = r2.getInt(r5, r4)
        L_0x0025:
            a = r2
        L_0x0027:
            if (r2 <= 0) goto L_0x0032
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "u-age"
            r1.put(r5, r2)
        L_0x0032:
            int r2 = i
            if (r2 == r4) goto L_0x0037
            goto L_0x004f
        L_0x0037:
            android.content.Context r2 = com.inmobi.media.Kb.d()
            if (r2 != 0) goto L_0x003e
            goto L_0x004c
        L_0x003e:
            java.util.concurrent.ConcurrentHashMap r5 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r2 = com.inmobi.media.C5781d6.a(r2, r3)
            java.lang.String r5 = "user_yob"
            android.content.SharedPreferences r2 = r2.a
            int r4 = r2.getInt(r5, r4)
        L_0x004c:
            i = r4
            r2 = r4
        L_0x004f:
            if (r2 <= 0) goto L_0x005a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r4 = "u-yearofbirth"
            r1.put(r4, r2)
        L_0x005a:
            java.lang.String r2 = f
            r4 = 0
            if (r2 == 0) goto L_0x0060
            goto L_0x0078
        L_0x0060:
            android.content.Context r2 = com.inmobi.media.Kb.d()
            if (r2 != 0) goto L_0x0068
            r2 = r4
            goto L_0x0076
        L_0x0068:
            java.util.concurrent.ConcurrentHashMap r5 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r2 = com.inmobi.media.C5781d6.a(r2, r3)
            java.lang.String r5 = "user_city_code"
            android.content.SharedPreferences r2 = r2.a
            java.lang.String r2 = r2.getString(r5, r4)
        L_0x0076:
            f = r2
        L_0x0078:
            java.lang.String r5 = g
            if (r5 == 0) goto L_0x007d
            goto L_0x0095
        L_0x007d:
            android.content.Context r5 = com.inmobi.media.Kb.d()
            if (r5 != 0) goto L_0x0085
            r5 = r4
            goto L_0x0093
        L_0x0085:
            java.util.concurrent.ConcurrentHashMap r6 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r5 = com.inmobi.media.C5781d6.a(r5, r3)
            java.lang.String r6 = "user_state_code"
            android.content.SharedPreferences r5 = r5.a
            java.lang.String r5 = r5.getString(r6, r4)
        L_0x0093:
            g = r5
        L_0x0095:
            java.lang.String r6 = h
            if (r6 == 0) goto L_0x009a
            goto L_0x00b2
        L_0x009a:
            android.content.Context r6 = com.inmobi.media.Kb.d()
            if (r6 != 0) goto L_0x00a2
            r6 = r4
            goto L_0x00b0
        L_0x00a2:
            java.util.concurrent.ConcurrentHashMap r7 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r6 = com.inmobi.media.C5781d6.a(r6, r3)
            java.lang.String r7 = "user_country_code"
            android.content.SharedPreferences r6 = r6.a
            java.lang.String r6 = r6.getString(r7, r4)
        L_0x00b0:
            h = r6
        L_0x00b2:
            r7 = 32
            r8 = 0
            if (r2 == 0) goto L_0x011d
            int r9 = r2.length()
            int r9 = r9 - r0
            r10 = r8
            r11 = r10
        L_0x00be:
            if (r10 > r9) goto L_0x00e0
            if (r11 != 0) goto L_0x00c4
            r12 = r10
            goto L_0x00c5
        L_0x00c4:
            r12 = r9
        L_0x00c5:
            char r12 = r2.charAt(r12)
            int r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r12, r7)
            if (r12 > 0) goto L_0x00d1
            r12 = r0
            goto L_0x00d2
        L_0x00d1:
            r12 = r8
        L_0x00d2:
            if (r11 != 0) goto L_0x00da
            if (r12 != 0) goto L_0x00d8
            r11 = r0
            goto L_0x00be
        L_0x00d8:
            int r10 = r10 + r0
            goto L_0x00be
        L_0x00da:
            if (r12 != 0) goto L_0x00dd
            goto L_0x00e0
        L_0x00dd:
            int r9 = r9 + -1
            goto L_0x00be
        L_0x00e0:
            int r9 = r9 + r0
            java.lang.CharSequence r9 = r2.subSequence(r10, r9)
            java.lang.String r9 = r9.toString()
            int r9 = r9.length()
            if (r9 <= 0) goto L_0x011d
            int r9 = r2.length()
            int r9 = r9 - r0
            r10 = r8
            r11 = r10
        L_0x00f6:
            if (r10 > r9) goto L_0x0118
            if (r11 != 0) goto L_0x00fc
            r12 = r10
            goto L_0x00fd
        L_0x00fc:
            r12 = r9
        L_0x00fd:
            char r12 = r2.charAt(r12)
            int r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r12, r7)
            if (r12 > 0) goto L_0x0109
            r12 = r0
            goto L_0x010a
        L_0x0109:
            r12 = r8
        L_0x010a:
            if (r11 != 0) goto L_0x0112
            if (r12 != 0) goto L_0x0110
            r11 = r0
            goto L_0x00f6
        L_0x0110:
            int r10 = r10 + r0
            goto L_0x00f6
        L_0x0112:
            if (r12 != 0) goto L_0x0115
            goto L_0x0118
        L_0x0115:
            int r9 = r9 + -1
            goto L_0x00f6
        L_0x0118:
            java.lang.String r2 = com.inmobi.media.C5857i7.a(r9, r0, r2, r10)
            goto L_0x011f
        L_0x011d:
            java.lang.String r2 = ""
        L_0x011f:
            r9 = 45
            if (r5 == 0) goto L_0x019f
            int r10 = r5.length()
            int r10 = r10 - r0
            r11 = r8
            r12 = r11
        L_0x012a:
            if (r11 > r10) goto L_0x014c
            if (r12 != 0) goto L_0x0130
            r13 = r11
            goto L_0x0131
        L_0x0130:
            r13 = r10
        L_0x0131:
            char r13 = r5.charAt(r13)
            int r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r13, r7)
            if (r13 > 0) goto L_0x013d
            r13 = r0
            goto L_0x013e
        L_0x013d:
            r13 = r8
        L_0x013e:
            if (r12 != 0) goto L_0x0146
            if (r13 != 0) goto L_0x0144
            r12 = r0
            goto L_0x012a
        L_0x0144:
            int r11 = r11 + r0
            goto L_0x012a
        L_0x0146:
            if (r13 != 0) goto L_0x0149
            goto L_0x014c
        L_0x0149:
            int r10 = r10 + -1
            goto L_0x012a
        L_0x014c:
            int r10 = r10 + r0
            java.lang.CharSequence r10 = r5.subSequence(r11, r10)
            java.lang.String r10 = r10.toString()
            int r10 = r10.length()
            if (r10 <= 0) goto L_0x019f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r2)
            r10.append(r9)
            int r2 = r5.length()
            int r2 = r2 - r0
            r11 = r8
            r12 = r11
        L_0x016d:
            if (r11 > r2) goto L_0x018f
            if (r12 != 0) goto L_0x0173
            r13 = r11
            goto L_0x0174
        L_0x0173:
            r13 = r2
        L_0x0174:
            char r13 = r5.charAt(r13)
            int r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r13, r7)
            if (r13 > 0) goto L_0x0180
            r13 = r0
            goto L_0x0181
        L_0x0180:
            r13 = r8
        L_0x0181:
            if (r12 != 0) goto L_0x0189
            if (r13 != 0) goto L_0x0187
            r12 = r0
            goto L_0x016d
        L_0x0187:
            int r11 = r11 + r0
            goto L_0x016d
        L_0x0189:
            if (r13 != 0) goto L_0x018c
            goto L_0x018f
        L_0x018c:
            int r2 = r2 + -1
            goto L_0x016d
        L_0x018f:
            int r2 = r2 + r0
            java.lang.CharSequence r2 = r5.subSequence(r11, r2)
            java.lang.String r2 = r2.toString()
            r10.append(r2)
            java.lang.String r2 = r10.toString()
        L_0x019f:
            if (r6 == 0) goto L_0x021d
            int r5 = r6.length()
            int r5 = r5 - r0
            r10 = r8
            r11 = r10
        L_0x01a8:
            if (r10 > r5) goto L_0x01ca
            if (r11 != 0) goto L_0x01ae
            r12 = r10
            goto L_0x01af
        L_0x01ae:
            r12 = r5
        L_0x01af:
            char r12 = r6.charAt(r12)
            int r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r12, r7)
            if (r12 > 0) goto L_0x01bb
            r12 = r0
            goto L_0x01bc
        L_0x01bb:
            r12 = r8
        L_0x01bc:
            if (r11 != 0) goto L_0x01c4
            if (r12 != 0) goto L_0x01c2
            r11 = r0
            goto L_0x01a8
        L_0x01c2:
            int r10 = r10 + r0
            goto L_0x01a8
        L_0x01c4:
            if (r12 != 0) goto L_0x01c7
            goto L_0x01ca
        L_0x01c7:
            int r5 = r5 + -1
            goto L_0x01a8
        L_0x01ca:
            int r5 = r5 + r0
            java.lang.CharSequence r5 = r6.subSequence(r10, r5)
            java.lang.String r5 = r5.toString()
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x021d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r5.append(r9)
            int r2 = r6.length()
            int r2 = r2 - r0
            r9 = r8
            r10 = r9
        L_0x01eb:
            if (r9 > r2) goto L_0x020d
            if (r10 != 0) goto L_0x01f1
            r11 = r9
            goto L_0x01f2
        L_0x01f1:
            r11 = r2
        L_0x01f2:
            char r11 = r6.charAt(r11)
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r7)
            if (r11 > 0) goto L_0x01fe
            r11 = r0
            goto L_0x01ff
        L_0x01fe:
            r11 = r8
        L_0x01ff:
            if (r10 != 0) goto L_0x0207
            if (r11 != 0) goto L_0x0205
            r10 = r0
            goto L_0x01eb
        L_0x0205:
            int r9 = r9 + r0
            goto L_0x01eb
        L_0x0207:
            if (r11 != 0) goto L_0x020a
            goto L_0x020d
        L_0x020a:
            int r2 = r2 + -1
            goto L_0x01eb
        L_0x020d:
            int r2 = r2 + r0
            java.lang.CharSequence r2 = r6.subSequence(r9, r2)
            java.lang.String r2 = r2.toString()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
        L_0x021d:
            int r5 = r2.length()
            int r5 = r5 - r0
            r6 = r8
            r9 = r6
        L_0x0224:
            if (r6 > r5) goto L_0x0246
            if (r9 != 0) goto L_0x022a
            r10 = r6
            goto L_0x022b
        L_0x022a:
            r10 = r5
        L_0x022b:
            char r10 = r2.charAt(r10)
            int r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r10, r7)
            if (r10 > 0) goto L_0x0237
            r10 = r0
            goto L_0x0238
        L_0x0237:
            r10 = r8
        L_0x0238:
            if (r9 != 0) goto L_0x0240
            if (r10 != 0) goto L_0x023e
            r9 = r0
            goto L_0x0224
        L_0x023e:
            int r6 = r6 + r0
            goto L_0x0224
        L_0x0240:
            if (r10 != 0) goto L_0x0243
            goto L_0x0246
        L_0x0243:
            int r5 = r5 + -1
            goto L_0x0224
        L_0x0246:
            int r5 = r5 + r0
            java.lang.CharSequence r0 = r2.subSequence(r6, r5)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x025a
            java.lang.String r0 = "u-location"
            r1.put(r0, r2)
        L_0x025a:
            java.lang.String r0 = c
            if (r0 == 0) goto L_0x025f
            goto L_0x0277
        L_0x025f:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x0267
            r0 = r4
            goto L_0x0275
        L_0x0267:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_age_group"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r2, r4)
        L_0x0275:
            c = r0
        L_0x0277:
            if (r0 == 0) goto L_0x0288
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r5 = "ENGLISH"
            java.lang.String r6 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o(r2, r5, r0, r2, r6)
            java.lang.String r2 = "u-agegroup"
            r1.put(r2, r0)
        L_0x0288:
            java.lang.String r0 = d
            if (r0 == 0) goto L_0x028d
            goto L_0x02a5
        L_0x028d:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x0295
            r0 = r4
            goto L_0x02a3
        L_0x0295:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_area_code"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r2, r4)
        L_0x02a3:
            d = r0
        L_0x02a5:
            if (r0 == 0) goto L_0x02ac
            java.lang.String r2 = "u-areacode"
            r1.put(r2, r0)
        L_0x02ac:
            java.lang.String r0 = e
            if (r0 == 0) goto L_0x02b1
            goto L_0x02c9
        L_0x02b1:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x02b9
            r0 = r4
            goto L_0x02c7
        L_0x02b9:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_post_code"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r2, r4)
        L_0x02c7:
            e = r0
        L_0x02c9:
            if (r0 == 0) goto L_0x02d0
            java.lang.String r2 = "u-postalcode"
            r1.put(r2, r0)
        L_0x02d0:
            java.lang.String r0 = j
            if (r0 == 0) goto L_0x02d5
            goto L_0x02ed
        L_0x02d5:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x02dd
            r0 = r4
            goto L_0x02eb
        L_0x02dd:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_gender"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r2, r4)
        L_0x02eb:
            j = r0
        L_0x02ed:
            if (r0 == 0) goto L_0x02f4
            java.lang.String r2 = "u-gender"
            r1.put(r2, r0)
        L_0x02f4:
            java.lang.String r0 = k
            if (r0 == 0) goto L_0x02f9
            goto L_0x0311
        L_0x02f9:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x0301
            r0 = r4
            goto L_0x030f
        L_0x0301:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_education"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r2, r4)
        L_0x030f:
            k = r0
        L_0x0311:
            if (r0 == 0) goto L_0x0318
            java.lang.String r2 = "u-education"
            r1.put(r2, r0)
        L_0x0318:
            java.lang.String r0 = l
            if (r0 == 0) goto L_0x031d
            goto L_0x0335
        L_0x031d:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x0325
            r0 = r4
            goto L_0x0333
        L_0x0325:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_language"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r2, r4)
        L_0x0333:
            l = r0
        L_0x0335:
            if (r0 == 0) goto L_0x033c
            java.lang.String r2 = "u-language"
            r1.put(r2, r0)
        L_0x033c:
            java.lang.String r0 = m
            if (r0 == 0) goto L_0x0341
            goto L_0x0359
        L_0x0341:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x0348
            goto L_0x0356
        L_0x0348:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r3)
            java.lang.String r2 = "user_interest"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r4 = r0.getString(r2, r4)
        L_0x0356:
            m = r4
            r0 = r4
        L_0x0359:
            if (r0 == 0) goto L_0x0360
            java.lang.String r2 = "u-interests"
            r1.put(r2, r0)
        L_0x0360:
            boolean r0 = c()
            if (r0 == 0) goto L_0x0369
            java.lang.String r0 = "1"
            goto L_0x036b
        L_0x0369:
            java.lang.String r0 = "0"
        L_0x036b:
            java.lang.String r2 = "u-age-restricted"
            r1.put(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5770ca.a():java.util.HashMap");
    }
}
