package com.inmobi.media;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f2  reason: case insensitive filesystem */
public abstract class C5807f2 {
    public static HashMap a() {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        String str2;
        HashMap hashMap = new HashMap();
        Context d = Kb.d();
        if (d == null) {
            return hashMap;
        }
        String b2 = Kb.b();
        LinkedHashMap linkedHashMap = K2.a;
        String str3 = null;
        Config a = I2.a("signals", b2, (J2) null);
        C8255OooO0o0.OooOO0O(a, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
        int cellOperatorFlag = ((SignalsConfig) a).getIceConfig().getCellOperatorFlag();
        boolean z = (cellOperatorFlag & 2) == 2;
        boolean z2 = (cellOperatorFlag & 1) == 1;
        Object systemService = d.getSystemService("phone");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (!z) {
            int[] a2 = a(telephonyManager.getNetworkOperator());
            i = a2[0];
            i2 = a2[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                Locale locale = Locale.ENGLISH;
                str = OooOOO0.OooO0o(locale, ViewHierarchyConstants.ENGLISH, networkCountryIso, locale, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
        } else {
            str = null;
            i2 = -1;
            i = -1;
        }
        if (!z2) {
            int[] a3 = a(telephonyManager.getSimOperator());
            i3 = a3[0];
            i4 = a3[1];
        } else {
            i4 = -1;
            i3 = -1;
        }
        if (i3 == -1 && i4 == -1) {
            str2 = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(i3);
            sb.append('_');
            sb.append(i4);
            str2 = sb.toString();
        }
        if (str2 != null) {
            hashMap.put("s-ho", str2);
        }
        if (!(i == -1 && i2 == -1)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            sb2.append('_');
            sb2.append(i2);
            str3 = sb2.toString();
        }
        if (str3 != null) {
            hashMap.put("s-co", str3);
        }
        if (str != null) {
            hashMap.put("s-iso", str);
        }
        hashMap.put("s-cn", E3.a.a(d));
        return hashMap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0021, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r1).getIceConfig().isConnectedCellTowerEnabled() != false) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap b() {
        /*
            r0 = 1
            com.inmobi.media.Kb r1 = com.inmobi.media.Kb.a
            java.lang.String r1 = r1.h()
            r2 = 0
            if (r1 == 0) goto L_0x0023
            java.util.LinkedHashMap r3 = com.inmobi.media.K2.a
            java.lang.String r3 = "signals"
            com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r3, r1, r2)
            java.lang.String r3 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r3)
            com.inmobi.commons.core.configs.SignalsConfig r1 = (com.inmobi.commons.core.configs.SignalsConfig) r1
            com.inmobi.commons.core.configs.SignalsConfig$IceConfig r1 = r1.getIceConfig()
            boolean r1 = r1.isConnectedCellTowerEnabled()
            if (r1 == 0) goto L_0x0118
        L_0x0023:
            boolean r1 = d()
            if (r1 == 0) goto L_0x0118
            boolean r1 = e()
            if (r1 != 0) goto L_0x0031
            goto L_0x0118
        L_0x0031:
            android.content.Context r1 = com.inmobi.media.Kb.d()
            if (r1 != 0) goto L_0x0039
            goto L_0x0118
        L_0x0039:
            java.lang.String r3 = "phone"
            java.lang.Object r1 = r1.getSystemService(r3)
            java.lang.String r3 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r3)
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            java.lang.String r3 = r1.getNetworkOperator()
            int[] r3 = a(r3)
            r4 = 0
            r5 = r3[r4]
            java.lang.String r6 = java.lang.String.valueOf(r5)
            r5 = r3[r0]
            java.lang.String r7 = java.lang.String.valueOf(r5)
            java.util.List r5 = r1.getAllCellInfo()
            r8 = 30
            if (r5 == 0) goto L_0x0090
            int r9 = r5.size()
            r11 = r2
            r10 = r4
        L_0x0069:
            if (r10 >= r9) goto L_0x007a
            java.lang.Object r11 = r5.get(r10)
            android.telephony.CellInfo r11 = (android.telephony.CellInfo) r11
            boolean r12 = r11.isRegistered()
            if (r12 == 0) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            int r10 = r10 + r0
            goto L_0x0069
        L_0x007a:
            if (r11 == 0) goto L_0x0090
            com.inmobi.media.e2 r2 = new com.inmobi.media.e2
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r8) goto L_0x0087
            int r0 = r1.getDataNetworkType()
            goto L_0x008b
        L_0x0087:
            int r0 = r1.getNetworkType()
        L_0x008b:
            r2.<init>(r11, r6, r7, r0)
            goto L_0x0118
        L_0x0090:
            android.telephony.CellLocation r0 = r1.getCellLocation()
            if (r0 == 0) goto L_0x0118
            r3 = r3[r4]
            r4 = -1
            if (r3 != r4) goto L_0x009d
            goto L_0x0118
        L_0x009d:
            com.inmobi.media.e2 r2 = new com.inmobi.media.e2
            r2.<init>()
            boolean r3 = r0 instanceof android.telephony.cdma.CdmaCellLocation
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L_0x00f0
            r2.f4486b = r4
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r8) goto L_0x00b4
            int r1 = r1.getDataNetworkType()
            goto L_0x00b8
        L_0x00b4:
            int r1 = r1.getNetworkType()
        L_0x00b8:
            r2.c = r1
            android.telephony.cdma.CdmaCellLocation r0 = (android.telephony.cdma.CdmaCellLocation) r0
            int r1 = r0.getSystemId()
            int r3 = r0.getNetworkId()
            int r0 = r0.getBaseStationId()
            java.lang.String r4 = "mcc"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r6)
            r5 = 35
            r4.append(r5)
            r4.append(r1)
            r4.append(r5)
            r4.append(r3)
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r2.a = r0
            goto L_0x0118
        L_0x00f0:
            android.telephony.gsm.GsmCellLocation r0 = (android.telephony.gsm.GsmCellLocation) r0
            r2.f4486b = r4
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r8) goto L_0x00fd
            int r1 = r1.getDataNetworkType()
            goto L_0x0101
        L_0x00fd:
            int r1 = r1.getNetworkType()
        L_0x0101:
            r2.c = r1
            int r8 = r0.getLac()
            int r9 = r0.getCid()
            int r10 = r0.getPsc()
            r11 = 2147483647(0x7fffffff, float:NaN)
            java.lang.String r0 = com.inmobi.media.C5792e2.a(r6, r7, r8, r9, r10, r11)
            r2.a = r0
        L_0x0118:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r2 == 0) goto L_0x0131
            org.json.JSONObject r1 = r2.a()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            java.lang.String r2 = "c-sc"
            r0.put(r2, r1)
        L_0x0131:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5807f2.b():java.util.HashMap");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r0).getIceConfig().isVisibleCellTowerEnabled() != false) goto L_0x0035;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap c() {
        /*
            boolean r0 = com.inmobi.media.Kb.q()
            r1 = 1
            if (r0 == 0) goto L_0x009e
            boolean r0 = d()
            if (r0 == 0) goto L_0x009e
            boolean r0 = e()
            if (r0 == 0) goto L_0x009e
            com.inmobi.media.Kb r0 = com.inmobi.media.Kb.a
            java.lang.String r0 = r0.h()
            if (r0 == 0) goto L_0x0035
            java.util.LinkedHashMap r2 = com.inmobi.media.K2.a
            java.lang.String r2 = "signals"
            r3 = 0
            com.inmobi.commons.core.configs.Config r0 = com.inmobi.media.I2.a(r2, r0, r3)
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r2)
            com.inmobi.commons.core.configs.SignalsConfig r0 = (com.inmobi.commons.core.configs.SignalsConfig) r0
            com.inmobi.commons.core.configs.SignalsConfig$IceConfig r0 = r0.getIceConfig()
            boolean r0 = r0.isVisibleCellTowerEnabled()
            if (r0 == 0) goto L_0x009e
        L_0x0035:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x0041
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L_0x00a3
        L_0x0041:
            java.lang.String r2 = "phone"
            java.lang.Object r0 = r0.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r2)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r3 = r0.getNetworkOperator()
            int[] r3 = a(r3)
            r4 = 0
            r4 = r3[r4]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r3 = r3[r1]
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.util.List r5 = r0.getAllCellInfo()
            if (r5 == 0) goto L_0x009c
            java.util.Iterator r5 = r5.iterator()
        L_0x0072:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x009c
            java.lang.Object r6 = r5.next()
            android.telephony.CellInfo r6 = (android.telephony.CellInfo) r6
            boolean r7 = r6.isRegistered()
            if (r7 != 0) goto L_0x0072
            com.inmobi.media.e2 r7 = new com.inmobi.media.e2
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 30
            if (r8 < r9) goto L_0x0091
            int r8 = r0.getDataNetworkType()
            goto L_0x0095
        L_0x0091:
            int r8 = r0.getNetworkType()
        L_0x0095:
            r7.<init>(r6, r4, r3, r8)
            r2.add(r7)
            goto L_0x0072
        L_0x009c:
            r0 = r2
            goto L_0x00a3
        L_0x009e:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x00a3:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x00d3
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            int r4 = r0.size()
            int r4 = r4 - r1
            java.lang.Object r0 = r0.get(r4)
            com.inmobi.media.e2 r0 = (com.inmobi.media.C5792e2) r0
            org.json.JSONObject r0 = r0.a()
            r3.put(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r1 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r1 = "v-sc"
            r2.put(r1, r0)
        L_0x00d3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5807f2.c():java.util.HashMap");
    }

    public static boolean d() {
        if (!Kb.q()) {
            return false;
        }
        boolean a = P9.a(Kb.d(), "android.permission.READ_PHONE_STATE");
        boolean a2 = P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION");
        int i = Build.VERSION.SDK_INT;
        return i == 29 ? a2 : i >= 30 ? a2 && a : P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION") || a2;
    }

    public static boolean e() {
        Context d = Kb.d();
        LocationManager locationManager = null;
        Object systemService = d != null ? d.getSystemService(FirebaseAnalytics.Param.LOCATION) : null;
        if (systemService instanceof LocationManager) {
            locationManager = (LocationManager) systemService;
        }
        return locationManager != null && locationManager.isLocationEnabled();
    }

    public static int[] a(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !"".equals(str)) {
            try {
                String substring = str.substring(0, 3);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                String substring2 = str.substring(3);
                C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                int parseInt2 = Integer.parseInt(substring2);
                iArr[0] = parseInt;
                iArr[1] = parseInt2;
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            }
        }
        return iArr;
    }
}
