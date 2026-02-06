package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.applovin.impl.a7;
import com.applovin.impl.a8;
import com.applovin.impl.c5;
import com.applovin.impl.e4;
import com.applovin.impl.f6;
import com.applovin.impl.i;
import com.applovin.impl.i4;
import com.applovin.impl.k0;
import com.applovin.impl.l0;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.m0;
import com.applovin.impl.n0;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u;
import com.applovin.impl.w4;
import com.applovin.impl.x6;
import com.applovin.impl.z6;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.artifex.mupdf.fitz.Document;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.oO0OooOO.C8027R7N8DF4OVS;
import org.json.JSONArray;
import org.json.JSONObject;

public class l {
    private static String j;
    private static String k;
    /* access modifiers changed from: private */
    public static final AtomicReference l = new AtomicReference();
    private static final AtomicReference m = new AtomicReference();
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3510b;
    private final Context c;
    private final Map d;
    private final Object e = new Object();
    private final Map f;
    private boolean g;
    private Long h;
    private final AtomicReference i = new AtomicReference();

    public class a implements c5.a {
        public a() {
        }

        public void a(u.a aVar) {
            l.l.set(aVar);
        }
    }

    public static class b {
        public final String a;

        /* renamed from: b  reason: collision with root package name */
        public final int f3511b;

        public b(String str, int i) {
            this.a = str;
            this.f3511b = i;
        }
    }

    public static class c {
        public int a = -1;

        /* renamed from: b  reason: collision with root package name */
        public int f3512b = -1;
        public Boolean c = null;
    }

    public l(k kVar) {
        if (kVar != null) {
            this.a = kVar;
            this.f3510b = kVar.O();
            this.c = k.o();
            this.d = A();
            this.f = z();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private Map A() {
        HashMap hashMap = new HashMap(35);
        hashMap.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("brand_name", Build.BRAND);
        hashMap.put("hardware", Build.HARDWARE);
        hashMap.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        hashMap.put("aida", Boolean.valueOf(u.a()));
        hashMap.put("locale", Locale.getDefault().toString());
        hashMap.put("model", Build.MODEL);
        hashMap.put(ne.E, Build.VERSION.RELEASE);
        hashMap.put(ne.G, x());
        hashMap.put("revision", Build.DEVICE);
        hashMap.put("tz_offset", Double.valueOf(B()));
        hashMap.put("gy", Boolean.valueOf(r()));
        hashMap.put("country_code", k());
        hashMap.put("mcc", v());
        hashMap.put("mnc", w());
        hashMap.put(ne.O0, i());
        hashMap.put(C8027R7N8DF4OVS.o0000Oo, Boolean.valueOf(AppLovinSdkUtils.isTv(this.c)));
        hashMap.put("pc", Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        hashMap.put("hdr", Q());
        hashMap.put("supported_abis", M());
        DisplayMetrics displayMetrics = this.c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            hashMap.put("adns", Float.valueOf(displayMetrics.density));
            hashMap.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            hashMap.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            hashMap.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            k0.a a2 = k0.a(this.c, this.a);
            if (a2 != null) {
                hashMap.put("tl_cr", Integer.valueOf(a2.c()));
                hashMap.put("tr_cr", Integer.valueOf(a2.d()));
                hashMap.put("bl_cr", Integer.valueOf(a2.a()));
                hashMap.put("br_cr", Integer.valueOf(a2.b()));
            }
        }
        hashMap.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        hashMap.put("tbalsi_ms", Long.valueOf(this.a.L() - k.n()));
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(e4.e(this.c)), hashMap);
        CollectionUtils.putStringIfValid("process_name", a7.b(this.c), hashMap);
        CollectionUtils.putBooleanIfValid("is_main_process", a7.g(this.c), hashMap);
        try {
            PackageInfo packageInfo = this.c.getPackageManager().getPackageInfo("com.android.vending", 0);
            hashMap.put("ps_version", packageInfo.versionName);
            hashMap.put("ps_version_code", Integer.valueOf(packageInfo.versionCode));
        } catch (Throwable unused) {
            hashMap.put("ps_version", "");
            hashMap.put("ps_version_code", -1);
        }
        CollectionUtils.putBooleanIfValid("play_store_disabled", x6.a(this.c), hashMap);
        a((Map) hashMap);
        return hashMap;
    }

    private double B() {
        return ((double) Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d)) / 10.0d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x0209 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.json.JSONArray C() {
        /*
            r24 = this;
            r1 = r24
            java.lang.String r2 = ", MIME type: "
            java.lang.String r3 = "DataCollector"
            boolean r0 = com.applovin.impl.k0.d()
            if (r0 != 0) goto L_0x0012
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            return r0
        L_0x0012:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            android.media.MediaCodecList r0 = new android.media.MediaCodecList     // Catch:{ all -> 0x024d }
            r5 = 1
            r0.<init>(r5)     // Catch:{ all -> 0x024d }
            android.media.MediaCodecInfo[] r5 = r0.getCodecInfos()     // Catch:{ all -> 0x024d }
            int r6 = r5.length
            r8 = 0
        L_0x0023:
            if (r8 >= r6) goto L_0x0247
            r9 = r5[r8]
            boolean r0 = r9.isEncoder()
            if (r0 == 0) goto L_0x0035
            r16 = r5
            r17 = r6
            r21 = r8
            goto L_0x023f
        L_0x0035:
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.String r0 = r9.getName()
            java.lang.String r11 = "name"
            r10.put(r11, r0)
            boolean r0 = com.applovin.impl.k0.i()
            if (r0 == 0) goto L_0x0063
            boolean r0 = r9.isHardwareAccelerated()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r11 = "is_hardware_accelerated"
            r10.put(r11, r0)
            boolean r0 = r9.isSoftwareOnly()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r11 = "is_software_only"
            r10.put(r11, r0)
        L_0x0063:
            java.lang.String[] r11 = r9.getSupportedTypes()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            int r14 = r11.length
            r15 = 0
        L_0x0073:
            if (r15 >= r14) goto L_0x0219
            r7 = r11[r15]
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r7.toLowerCase(r0)
            r16 = r5
            java.lang.String r5 = "video/"
            boolean r0 = r0.startsWith(r5)
            if (r0 == 0) goto L_0x0090
            r12.add(r7)
            android.media.MediaCodecInfo$CodecCapabilities r5 = r9.getCapabilitiesForType(r7)     // Catch:{ all -> 0x01e0 }
            if (r5 != 0) goto L_0x009c
        L_0x0090:
            r23 = r4
            r17 = r6
            r21 = r8
            r18 = r11
            r20 = r14
            goto L_0x0209
        L_0x009c:
            android.media.MediaCodecInfo$VideoCapabilities r0 = r5.getVideoCapabilities()     // Catch:{ all -> 0x01e0 }
            if (r0 != 0) goto L_0x00a3
            goto L_0x0090
        L_0x00a3:
            r17 = r6
            java.util.HashMap r6 = new java.util.HashMap     // Catch:{ all -> 0x01d8 }
            r6.<init>()     // Catch:{ all -> 0x01d8 }
            r18 = r11
            java.lang.String r11 = "max_width"
            android.util.Range r19 = r0.getSupportedWidths()     // Catch:{ all -> 0x01d0 }
            r20 = r14
            java.lang.Comparable r14 = r19.getUpper()     // Catch:{ all -> 0x01ca }
            r6.put(r11, r14)     // Catch:{ all -> 0x01ca }
            java.lang.String r11 = "max_height"
            android.util.Range r14 = r0.getSupportedHeights()     // Catch:{ all -> 0x01ca }
            java.lang.Comparable r14 = r14.getUpper()     // Catch:{ all -> 0x01ca }
            r6.put(r11, r14)     // Catch:{ all -> 0x01ca }
            android.util.Range r11 = r0.getBitrateRange()     // Catch:{ all -> 0x01ca }
            java.lang.String r14 = "bitrate_range_bps"
            java.lang.Comparable r19 = r11.getLower()     // Catch:{ all -> 0x01ca }
            r21 = r8
            r8 = r19
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0170 }
            java.lang.Comparable r11 = r11.getUpper()     // Catch:{ all -> 0x0170 }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ all -> 0x0170 }
            java.lang.Integer[] r8 = new java.lang.Integer[]{r8, r11}     // Catch:{ all -> 0x0170 }
            java.util.List r8 = java.util.Arrays.asList(r8)     // Catch:{ all -> 0x0170 }
            r6.put(r14, r8)     // Catch:{ all -> 0x0170 }
            android.util.Range r8 = r0.getSupportedFrameRates()     // Catch:{ all -> 0x0170 }
            java.lang.String r11 = "overall_frame_rate_range"
            java.lang.Comparable r14 = r8.getLower()     // Catch:{ all -> 0x0170 }
            java.lang.Integer r14 = (java.lang.Integer) r14     // Catch:{ all -> 0x0170 }
            java.lang.Comparable r8 = r8.getUpper()     // Catch:{ all -> 0x0170 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0170 }
            java.lang.Integer[] r8 = new java.lang.Integer[]{r14, r8}     // Catch:{ all -> 0x0170 }
            java.util.List r8 = java.util.Arrays.asList(r8)     // Catch:{ all -> 0x0170 }
            r6.put(r11, r8)     // Catch:{ all -> 0x0170 }
            android.util.Range r8 = r0.getSupportedWidths()     // Catch:{ all -> 0x0170 }
            java.lang.Comparable r8 = r8.getUpper()     // Catch:{ all -> 0x0170 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0170 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x0170 }
            android.util.Range r11 = r0.getSupportedHeights()     // Catch:{ all -> 0x0170 }
            java.lang.Comparable r11 = r11.getUpper()     // Catch:{ all -> 0x0170 }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ all -> 0x0170 }
            int r11 = r11.intValue()     // Catch:{ all -> 0x0170 }
            boolean r14 = r0.isSizeSupported(r8, r11)     // Catch:{ all -> 0x0170 }
            if (r14 == 0) goto L_0x0175
            android.util.Range r0 = r0.getSupportedFrameRatesFor(r8, r11)     // Catch:{ all -> 0x0148 }
            if (r0 == 0) goto L_0x0175
            java.lang.String r8 = "frame_rate_range_for_max_res"
            java.lang.Comparable r11 = r0.getLower()     // Catch:{ all -> 0x0148 }
            java.lang.Double r11 = (java.lang.Double) r11     // Catch:{ all -> 0x0148 }
            java.lang.Comparable r0 = r0.getUpper()     // Catch:{ all -> 0x0148 }
            java.lang.Double r0 = (java.lang.Double) r0     // Catch:{ all -> 0x0148 }
            java.lang.Double[] r0 = new java.lang.Double[]{r11, r0}     // Catch:{ all -> 0x0148 }
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch:{ all -> 0x0148 }
            r6.put(r8, r0)     // Catch:{ all -> 0x0148 }
            goto L_0x0175
        L_0x0148:
            r0 = move-exception
            boolean r8 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0170 }
            if (r8 == 0) goto L_0x0175
            com.applovin.impl.sdk.o r8 = r1.f3510b     // Catch:{ all -> 0x0170 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0170 }
            r11.<init>()     // Catch:{ all -> 0x0170 }
            java.lang.String r14 = "Could not get frame rates for max resolution for codec: "
            r11.append(r14)     // Catch:{ all -> 0x0170 }
            java.lang.String r14 = r9.getName()     // Catch:{ all -> 0x0170 }
            r11.append(r14)     // Catch:{ all -> 0x0170 }
            r11.append(r2)     // Catch:{ all -> 0x0170 }
            r11.append(r7)     // Catch:{ all -> 0x0170 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0170 }
            r8.a(r3, r11, r0)     // Catch:{ all -> 0x0170 }
            goto L_0x0175
        L_0x0170:
            r0 = move-exception
            r23 = r4
            goto L_0x01e6
        L_0x0175:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0170 }
            r0.<init>()     // Catch:{ all -> 0x0170 }
            android.media.MediaCodecInfo$CodecProfileLevel[] r5 = r5.profileLevels     // Catch:{ all -> 0x0170 }
            if (r5 == 0) goto L_0x01be
            int r8 = r5.length     // Catch:{ all -> 0x0170 }
            if (r8 <= 0) goto L_0x01be
            int r8 = r5.length     // Catch:{ all -> 0x0170 }
            r11 = 0
        L_0x0183:
            if (r11 >= r8) goto L_0x01b6
            r14 = r5[r11]     // Catch:{ all -> 0x0170 }
            r19 = r5
            java.util.HashMap r5 = new java.util.HashMap     // Catch:{ all -> 0x0170 }
            r5.<init>()     // Catch:{ all -> 0x0170 }
            r22 = r8
            java.lang.String r8 = "profile"
            r23 = r4
            int r4 = r14.profile     // Catch:{ all -> 0x01b4 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x01b4 }
            r5.put(r8, r4)     // Catch:{ all -> 0x01b4 }
            java.lang.String r4 = "level"
            int r8 = r14.level     // Catch:{ all -> 0x01b4 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x01b4 }
            r5.put(r4, r8)     // Catch:{ all -> 0x01b4 }
            r0.add(r5)     // Catch:{ all -> 0x01b4 }
            int r11 = r11 + 1
            r5 = r19
            r8 = r22
            r4 = r23
            goto L_0x0183
        L_0x01b4:
            r0 = move-exception
            goto L_0x01e6
        L_0x01b6:
            r23 = r4
            java.lang.String r4 = "profile_levels"
            r6.put(r4, r0)     // Catch:{ all -> 0x01b4 }
            goto L_0x01c0
        L_0x01be:
            r23 = r4
        L_0x01c0:
            boolean r0 = r6.isEmpty()     // Catch:{ all -> 0x01b4 }
            if (r0 != 0) goto L_0x0209
            r13.put(r7, r6)     // Catch:{ all -> 0x01b4 }
            goto L_0x0209
        L_0x01ca:
            r0 = move-exception
            r23 = r4
            r21 = r8
            goto L_0x01e6
        L_0x01d0:
            r0 = move-exception
            r23 = r4
            r21 = r8
        L_0x01d5:
            r20 = r14
            goto L_0x01e6
        L_0x01d8:
            r0 = move-exception
            r23 = r4
        L_0x01db:
            r21 = r8
            r18 = r11
            goto L_0x01d5
        L_0x01e0:
            r0 = move-exception
            r23 = r4
            r17 = r6
            goto L_0x01db
        L_0x01e6:
            boolean r4 = com.applovin.impl.sdk.o.a()
            if (r4 == 0) goto L_0x0209
            com.applovin.impl.sdk.o r4 = r1.f3510b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to get capabilities for codec: "
            r5.<init>(r6)
            java.lang.String r6 = r9.getName()
            r5.append(r6)
            r5.append(r2)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r4.a(r3, r5, r0)
        L_0x0209:
            int r15 = r15 + 1
            r5 = r16
            r6 = r17
            r11 = r18
            r14 = r20
            r8 = r21
            r4 = r23
            goto L_0x0073
        L_0x0219:
            r23 = r4
            r16 = r5
            r17 = r6
            r21 = r8
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L_0x023d
            java.lang.String r0 = "supported_mime_types"
            r10.put(r0, r12)
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L_0x0237
            java.lang.String r0 = "capabilities_by_type"
            r10.put(r0, r13)
        L_0x0237:
            r4 = r23
            r4.add(r10)
            goto L_0x023f
        L_0x023d:
            r4 = r23
        L_0x023f:
            int r8 = r21 + 1
            r5 = r16
            r6 = r17
            goto L_0x0023
        L_0x0247:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>(r4)
            return r0
        L_0x024d:
            r0 = move-exception
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L_0x025b
            com.applovin.impl.sdk.o r2 = r1.f3510b
            java.lang.String r4 = "Failed to get MediaCodecList"
            r2.a(r3, r4, r0)
        L_0x025b:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.l.C():org.json.JSONArray");
    }

    public static String G() {
        return k;
    }

    private Map J() {
        return a7.a(a((Map) null, true, false));
    }

    private JSONArray M() {
        if (k0.d()) {
            return CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS);
        }
        JSONArray jSONArray = new JSONArray();
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI);
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI2);
        return jSONArray;
    }

    private boolean N() {
        try {
            return b() || c();
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean O() {
        ConnectivityManager connectivityManager;
        if (k0.f() && (connectivityManager = (ConnectivityManager) this.c.getSystemService("connectivity")) != null) {
            try {
                return connectivityManager.getRestrictBackgroundStatus() == 3;
            } catch (Throwable th) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("DataCollector", "Unable to collect constrained network info.", th);
                }
            }
        }
        return false;
    }

    private boolean P() {
        boolean z = this.c.getResources().getConfiguration().keyboard == 2;
        PackageManager packageManager = this.c.getPackageManager();
        boolean hasSystemFeature = packageManager.hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
        boolean hasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.type.pc");
        if (z) {
            return hasSystemFeature || hasSystemFeature2;
        }
        return false;
    }

    private Boolean Q() {
        if (!k0.g()) {
            return null;
        }
        return Boolean.valueOf(this.c.getResources().getConfiguration().isScreenHdr());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.i.set(p());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        try {
            String F = F();
            if (StringUtils.isValidString(F)) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("DataCollector", "Successfully retrieved bid token");
                }
                l2.a(appLovinBidTokenCollectionListener, F);
                return;
            }
            this.a.O();
            if (o.a()) {
                this.a.O().b("DataCollector", "Empty bid token");
            }
            l2.b(appLovinBidTokenCollectionListener, "Empty bid token");
        } catch (Throwable th) {
            if (o.a()) {
                this.f3510b.a("DataCollector", "Failed to collect bid token", th);
            }
            this.a.E().a("DataCollector", "collectBidToken", th);
            l2.b(appLovinBidTokenCollectionListener, "Failed to collect bid token");
        }
    }

    private boolean c() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i2 = 0; i2 < 9; i2++) {
            if (new File(c(strArr[i2])).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private long d() {
        /*
            r6 = this;
            android.content.Context r0 = r6.c
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "enabled_accessibility_services"
            java.lang.String r0 = android.provider.Settings.Secure.getString(r0, r1)
            java.lang.String r0 = com.applovin.impl.sdk.utils.StringUtils.emptyIfNull(r0)
            java.lang.String r1 = "AccessibilityMenuService"
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L_0x001b
            r1 = 256(0x100, double:1.265E-321)
            goto L_0x001d
        L_0x001b:
            r1 = 0
        L_0x001d:
            java.lang.String r3 = "SelectToSpeakService"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x0028
            r3 = 512(0x200, double:2.53E-321)
            long r1 = r1 | r3
        L_0x0028:
            java.lang.String r3 = "SoundAmplifierService"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x0033
            r3 = 2
            long r1 = r1 | r3
        L_0x0033:
            java.lang.String r3 = "SpeechToTextAccessibilityService"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x003e
            r3 = 128(0x80, double:6.32E-322)
            long r1 = r1 | r3
        L_0x003e:
            java.lang.String r3 = "SwitchAccessService"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L_0x0049
            r3 = 4
            long r1 = r1 | r3
        L_0x0049:
            android.content.Context r0 = r6.c
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & 48
            r3 = 32
            if (r0 != r3) goto L_0x005e
            r3 = 1024(0x400, double:5.06E-321)
            long r1 = r1 | r3
        L_0x005e:
            java.lang.String r0 = "accessibility_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0069
            r3 = 8
            long r1 = r1 | r3
        L_0x0069:
            java.lang.String r0 = "touch_exploration_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0074
            r3 = 16
            long r1 = r1 | r3
        L_0x0074:
            boolean r0 = com.applovin.impl.k0.d()
            if (r0 == 0) goto L_0x0090
            java.lang.String r0 = "accessibility_display_inversion_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0085
            r3 = 32
            long r1 = r1 | r3
        L_0x0085:
            java.lang.String r0 = "skip_first_use_hints"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0090
            r3 = 64
            long r1 = r1 | r3
        L_0x0090:
            java.lang.String r0 = "lock_screen_allow_remote_input"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x009b
            r3 = 2048(0x800, double:1.0118E-320)
            long r1 = r1 | r3
        L_0x009b:
            java.lang.String r0 = "enabled_accessibility_audio_description_by_default"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00a6
            r3 = 4096(0x1000, double:2.0237E-320)
            long r1 = r1 | r3
        L_0x00a6:
            java.lang.String r0 = "accessibility_shortcut_on_lock_screen"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00b1
            r3 = 8192(0x2000, double:4.0474E-320)
            long r1 = r1 | r3
        L_0x00b1:
            java.lang.String r0 = "wear_talkback_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00bc
            r3 = 16384(0x4000, double:8.0948E-320)
            long r1 = r1 | r3
        L_0x00bc:
            java.lang.String r0 = "hush_gesture_used"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00c8
            r3 = 32768(0x8000, double:1.61895E-319)
            long r1 = r1 | r3
        L_0x00c8:
            java.lang.String r0 = "high_text_contrast_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00d4
            r3 = 65536(0x10000, double:3.2379E-319)
            long r1 = r1 | r3
        L_0x00d4:
            java.lang.String r0 = "accessibility_display_magnification_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00e0
            r3 = 131072(0x20000, double:6.47582E-319)
            long r1 = r1 | r3
        L_0x00e0:
            java.lang.String r0 = "accessibility_display_magnification_navbar_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00ec
            r3 = 262144(0x40000, double:1.295163E-318)
            long r1 = r1 | r3
        L_0x00ec:
            java.lang.String r0 = "accessibility_captioning_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00f8
            r3 = 524288(0x80000, double:2.590327E-318)
            long r1 = r1 | r3
        L_0x00f8:
            java.lang.String r0 = "accessibility_display_daltonizer_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0104
            r3 = 1048576(0x100000, double:5.180654E-318)
            long r1 = r1 | r3
        L_0x0104:
            java.lang.String r0 = "accessibility_autoclick_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0110
            r3 = 2097152(0x200000, double:1.0361308E-317)
            long r1 = r1 | r3
        L_0x0110:
            java.lang.String r0 = "accessibility_large_pointer_icon"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x011c
            r3 = 4194304(0x400000, double:2.0722615E-317)
            long r1 = r1 | r3
        L_0x011c:
            java.lang.String r0 = "reduce_bright_colors_activated"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0128
            r3 = 8388608(0x800000, double:4.144523E-317)
            long r1 = r1 | r3
        L_0x0128:
            java.lang.String r0 = "reduce_bright_colors_persist_across_reboots"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0134
            r3 = 16777216(0x1000000, double:8.289046E-317)
            long r1 = r1 | r3
        L_0x0134:
            java.lang.String r0 = "tty_mode_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0140
            r3 = 33554432(0x2000000, double:1.6578092E-316)
            long r1 = r1 | r3
        L_0x0140:
            java.lang.String r0 = "rtt_calling_mode"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x014c
            r3 = 67108864(0x4000000, double:3.31561842E-316)
            long r1 = r1 | r3
        L_0x014c:
            java.lang.String r0 = "accessibility_floating_menu_fade_enabled"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0158
            r3 = 134217728(0x8000000, double:6.63123685E-316)
            long r1 = r1 | r3
        L_0x0158:
            java.lang.String r0 = "accessibility_show_window_magnification_prompt"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0164
            r3 = 268435456(0x10000000, double:1.32624737E-315)
            long r1 = r1 | r3
        L_0x0164:
            java.lang.String r0 = "accessibility_floating_menu_migration_tooltip_prompt"
            boolean r0 = r6.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0170
            r3 = 536870912(0x20000000, double:2.652494739E-315)
            long r1 = r1 | r3
        L_0x0170:
            java.lang.String r0 = "accessibility_magnification_mode"
            int r0 = r6.b((java.lang.String) r0)
            r3 = 1
            if (r0 != 0) goto L_0x017e
            r4 = 1073741824(0x40000000, double:5.304989477E-315)
        L_0x017c:
            long r1 = r1 | r4
            goto L_0x0198
        L_0x017e:
            if (r0 != r3) goto L_0x0186
            r4 = 2147483648(0x80000000, double:1.0609978955E-314)
            goto L_0x017c
        L_0x0186:
            r4 = 2
            if (r0 != r4) goto L_0x018f
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            goto L_0x017c
        L_0x018f:
            r4 = 3
            if (r0 != r4) goto L_0x0198
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L_0x017c
        L_0x0198:
            java.lang.String r0 = "accessibility_button_mode"
            int r0 = r6.b((java.lang.String) r0)
            if (r0 != 0) goto L_0x01a7
            r4 = 17179869184(0x400000000, double:8.4879831639E-314)
        L_0x01a5:
            long r1 = r1 | r4
            goto L_0x01af
        L_0x01a7:
            if (r0 != r3) goto L_0x01af
            r4 = 34359738368(0x800000000, double:1.69759663277E-313)
            goto L_0x01a5
        L_0x01af:
            java.lang.String r0 = "accessibility_floating_menu_size"
            int r0 = r6.b((java.lang.String) r0)
            if (r0 != 0) goto L_0x01be
            r4 = 68719476736(0x1000000000, double:3.39519326554E-313)
        L_0x01bc:
            long r1 = r1 | r4
            goto L_0x01c6
        L_0x01be:
            if (r0 != r3) goto L_0x01c6
            r4 = 137438953472(0x2000000000, double:6.7903865311E-313)
            goto L_0x01bc
        L_0x01c6:
            java.lang.String r0 = "accessibility_floating_menu_icon_type"
            int r0 = r6.b((java.lang.String) r0)
            if (r0 != 0) goto L_0x01d5
            r3 = 274877906944(0x4000000000, double:1.358077306218E-312)
        L_0x01d3:
            long r1 = r1 | r3
            goto L_0x01dd
        L_0x01d5:
            if (r0 != r3) goto L_0x01dd
            r3 = 549755813888(0x8000000000, double:2.716154612436E-312)
            goto L_0x01d3
        L_0x01dd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.l.d():long");
    }

    private String g() {
        int orientation = AppLovinSdkUtils.getOrientation(this.c);
        return orientation == 1 ? d9.h.D : orientation == 2 ? d9.h.C : "none";
    }

    private c h() {
        c cVar = new c();
        Intent registerReceiver = this.c.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
        int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra <= 0 || intExtra2 <= 0) {
            cVar.f3512b = -1;
        } else {
            cVar.f3512b = (int) ((((float) intExtra) / ((float) intExtra2)) * 100.0f);
        }
        cVar.a = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
        cVar.c = Boolean.valueOf(Settings.Global.getInt(this.c.getContentResolver(), "stay_on_while_plugged_in", -1) > 0);
        return cVar;
    }

    private String i() {
        TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f3510b.a("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    private String k() {
        TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    private String l() {
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://"));
        ResolveInfo resolveActivity = this.c.getPackageManager().resolveActivity(intent, 65536);
        if (!(resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null)) {
            k = activityInfo.packageName;
        }
        return k;
    }

    private String m() {
        Point b2 = k0.b(this.c);
        int i2 = b2.x;
        int i3 = b2.y;
        int c2 = a7.c(this.c);
        return ((i2 <= i3 || !(c2 == 0 || c2 == 2)) && (i3 <= i2 || !(c2 == 1 || c2 == 3))) ? b(c2) : a(c2);
    }

    private String o() {
        if (!k0.f()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            LocaleList locales = this.c.getResources().getConfiguration().getLocales();
            for (int i2 = 0; i2 < locales.size(); i2++) {
                sb.append(locales.get(i2));
                sb.append(",");
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    private Float p() {
        Float f2 = (Float) this.a.a(l4.Q3);
        Float b2 = this.a.q().b();
        if (b2 == null) {
            return null;
        }
        return Float.valueOf(f2.floatValue() * b2.floatValue());
    }

    private float q() {
        try {
            return Settings.System.getFloat(this.c.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e2) {
            if (!o.a()) {
                return -1.0f;
            }
            this.f3510b.a("DataCollector", "Error collecting font scale", e2);
            return -1.0f;
        }
    }

    private boolean r() {
        SensorManager sensorManager = (SensorManager) this.c.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    private Map s() {
        HashMap hashMap = new HashMap();
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.a.r0().g(), hashMap);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.a.r0().j(), hashMap);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.a.r0().c(), hashMap);
        return hashMap;
    }

    private Boolean t() {
        AudioManager audioManager = (AudioManager) this.c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isMusicActive());
    }

    private Boolean u() {
        AudioManager audioManager = (AudioManager) this.c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    private String v() {
        TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(0, Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f3510b.a("DataCollector", "Unable to collect mobile country code", th);
            return "";
        }
    }

    private String w() {
        TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f3510b.a("DataCollector", "Unable to collect mobile network code", th);
            return "";
        }
    }

    private String y() {
        AudioManager audioManager = (AudioManager) this.c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (k0.e()) {
            for (AudioDeviceInfo type : audioManager.getDevices(2)) {
                sb.append(type.getType());
                sb.append(",");
            }
        } else {
            if (audioManager.isWiredHeadsetOn()) {
                sb.append("3,");
            }
            if (audioManager.isBluetoothScoOn()) {
                sb.append("7,");
            }
            if (audioManager.isBluetoothA2dpOn()) {
                sb.append(8);
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2) && o.a()) {
            this.f3510b.a("DataCollector", "No sound outputs detected");
        }
        return sb2;
    }

    private Map z() {
        PackageInfo packageInfo;
        HashMap hashMap = new HashMap();
        PackageManager packageManager = this.c.getPackageManager();
        ApplicationInfo applicationInfo = this.c.getApplicationInfo();
        long lastModified = new File(applicationInfo.sourceDir).lastModified();
        try {
            packageInfo = packageManager.getPackageInfo(this.c.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        String a2 = a(applicationInfo.packageName, packageManager, this.a);
        hashMap.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, packageManager.getApplicationLabel(applicationInfo));
        Object obj = "";
        hashMap.put("app_version", packageInfo != null ? packageInfo.versionName : obj);
        hashMap.put("app_version_code", Integer.valueOf(packageInfo != null ? packageInfo.versionCode : -1));
        if (a2 == null) {
            a2 = obj;
        }
        hashMap.put("installer_name", a2);
        hashMap.put("tg", z6.a(this.a));
        hashMap.put("debug", Boolean.valueOf(a7.c(this.a)));
        hashMap.put("ia", Long.valueOf(lastModified));
        hashMap.put("alts_ms", Long.valueOf(k.n()));
        hashMap.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, this.a.m0().getSessionId());
        hashMap.put("j8", Boolean.valueOf(k.F0()));
        hashMap.put("ps_tpg", Boolean.valueOf(e4.d(this.c)));
        hashMap.put("ps_apg", Boolean.valueOf(e4.b(this.c)));
        hashMap.put("ps_capg", Boolean.valueOf(e4.c(this.c)));
        hashMap.put("ps_aipg", Boolean.valueOf(e4.a(this.c)));
        k kVar = this.a;
        n4 n4Var = n4.h;
        Long l2 = (Long) kVar.a(n4Var);
        if (l2 != null) {
            hashMap.put("ia_v2", l2);
        } else {
            this.a.b(n4Var, (Object) Long.valueOf(lastModified));
        }
        hashMap.put("sdk_version", AppLovinSdk.VERSION);
        hashMap.put("omid_sdk_version", this.a.d0().c());
        CollectionUtils.putStringIfValid("ad_review_sdk_version", i.b(), hashMap);
        hashMap.put("api_did", this.a.a(l4.f));
        if (packageInfo != null) {
            obj = Long.valueOf(packageInfo.firstInstallTime);
        }
        hashMap.put("first_install_v3_ms", obj);
        CollectionUtils.putLongIfValid("last_launch_ms", this.a.M(), hashMap);
        CollectionUtils.putLongIfValid("app_launch_count", Long.valueOf(this.a.N()), hashMap);
        hashMap.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        if (k0.f()) {
            hashMap.put("min_sdk", Integer.valueOf(applicationInfo.minSdkVersion));
        }
        if (this.a.H0()) {
            hashMap.put("unity_version", a7.a(this.a.n0()));
        }
        return hashMap;
    }

    public Map D() {
        Map map = CollectionUtils.map(this.f);
        String str = StringUtils.isValidString(j) ? j : this.c.getApplicationInfo().packageName;
        map.put("package_name", str);
        map.put("vz", StringUtils.toShortSHA1Hash(str));
        map.put("first_install", Boolean.valueOf(this.a.C0()));
        map.put("first_install_v2", Boolean.valueOf(!this.a.z0()));
        map.put("test_ads", Boolean.valueOf(this.g));
        map.put("test_mode", Integer.valueOf(this.a.s0().c() ? 1 : 0));
        map.put("muted", Boolean.valueOf(this.a.n0().isMuted()));
        if (((Boolean) this.a.a(l4.q3)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.a.w0().e(), map);
        }
        if (((Boolean) this.a.a(l4.t3)).booleanValue()) {
            map.put("compass_random_token", this.a.v());
        }
        if (((Boolean) this.a.a(l4.v3)).booleanValue()) {
            map.put("applovin_random_token", this.a.h0());
        }
        if (((Boolean) this.a.a(l4.z3)).booleanValue()) {
            map.put("art", this.a.s());
        }
        map.putAll(s());
        if (this.a.g0() != null) {
            CollectionUtils.putJsonArrayIfValid("ps_topics", this.a.g0().a(), map);
        }
        CollectionUtils.putStringIfValid("template_browser_package_name", (String) this.a.p0().a(n4.N, (Object) null), map);
        return map;
    }

    public b E() {
        return (b) m.get();
    }

    public String F() {
        String encodeToString = Base64.encodeToString(new JSONObject(J()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.a.a(l4.N4)).booleanValue() ? i4.b(encodeToString, a7.a(this.a), i4.a.a(((Integer) this.a.a(l4.O4)).intValue()), this.a.i0(), this.a) : encodeToString;
    }

    public Long H() {
        return this.h;
    }

    public String I() {
        ActivityManager activityManager = (ActivityManager) this.c.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        return activityManager.getDeviceConfigurationInfo().getGlEsVersion();
    }

    public Map K() {
        return CollectionUtils.map(this.f);
    }

    public Map L() {
        return CollectionUtils.map(this.d);
    }

    public boolean R() {
        return this.g;
    }

    public void T() {
        r5 q0 = this.a.q0();
        c5 c5Var = new c5(this.a, new a());
        r5.b bVar = r5.b.OTHER;
        q0.a((w4) c5Var, bVar);
        this.a.q0().a((w4) new f6(this.a, true, "setDeviceVolume", new C3381OooO0Oo(this, 16)), bVar);
    }

    public void U() {
        synchronized (this.e) {
            a(this.d);
        }
    }

    public Map e() {
        HashMap hashMap = new HashMap();
        hashMap.put("sc", this.a.a(l4.l));
        hashMap.put("sc2", this.a.a(l4.m));
        hashMap.put("sc3", this.a.a(l4.n));
        hashMap.put("server_installed_at", this.a.a(l4.o));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.a.a(n4.F), hashMap);
        return hashMap;
    }

    public u.a f() {
        u.a b2 = u.b(this.c);
        if (b2 == null) {
            return new u.a();
        }
        if (((Boolean) this.a.a(l4.o3)).booleanValue()) {
            if (b2.c() && !((Boolean) this.a.a(l4.n3)).booleanValue()) {
                b2.a("");
            }
            l.set(b2);
        } else {
            b2 = new u.a();
        }
        String str = null;
        List<String> testDeviceAdvertisingIds = this.a.K() != null ? this.a.K().getTestDeviceAdvertisingIds() : null;
        if (testDeviceAdvertisingIds != null) {
            String a2 = b2.a();
            if (StringUtils.isValidString(a2)) {
                this.g = testDeviceAdvertisingIds.contains(a2);
            }
            b E = E();
            if (E != null) {
                str = E.a;
            }
            if (StringUtils.isValidString(str)) {
                this.g = testDeviceAdvertisingIds.contains(str) | this.g;
            }
        } else {
            this.g = false;
        }
        return b2;
    }

    public Map j() {
        HashMap hashMap = new HashMap();
        CollectionUtils.putLongIfValid("network_throughput_kbps", H(), hashMap);
        m0.d a2 = this.a.x().a();
        if (a2 != null) {
            hashMap.put("lrm_ts_ms", String.valueOf(a2.c()));
            hashMap.put("lrm_url", a2.d());
            hashMap.put("lrm_ct_ms", String.valueOf(a2.a()));
            hashMap.put("lrm_rs", String.valueOf(a2.b()));
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    public Map n() {
        return a(false);
    }

    public String x() {
        return AppLovinSdkUtils.isFireOS(this.c) ? "fireos" : "android";
    }

    public void a(Long l2) {
        this.h = l2;
    }

    public void a(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        this.a.q0().a((w4) new f6(this.a, ((Boolean) this.a.a(l4.D3)).booleanValue(), "DataCollector", new C3419BsUTWEAMAI(4, this, appLovinBidTokenCollectionListener)), r5.b.CORE);
    }

    private String c(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = str.charAt(i2);
            for (int i3 = 9; i3 >= 0; i3--) {
                cArr[i2] = (char) (cArr[i2] ^ iArr[i3]);
            }
        }
        return new String(cArr);
    }

    public Map a(Map map, boolean z, boolean z2) {
        HashMap hashMap = new HashMap(64);
        Map a2 = a(z);
        Map D = D();
        Map j2 = j();
        Map k0 = this.a.k0();
        if (z2) {
            hashMap.put(DeviceRequestsHelper.DEVICE_INFO_PARAM, a2);
            hashMap.put("app_info", D);
            if (j2 != null) {
                hashMap.put("connection_info", j2);
            }
            if (map != null) {
                hashMap.put("ad_info", map);
            }
            if (!CollectionUtils.isEmpty(k0)) {
                hashMap.put("segments", k0);
            }
        } else {
            hashMap.putAll(a2);
            hashMap.putAll(D);
            if (j2 != null) {
                hashMap.putAll(j2);
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            if (!CollectionUtils.isEmpty(k0)) {
                hashMap.putAll(k0);
            }
        }
        hashMap.put("accept", "custom_size,launch_app,video");
        hashMap.put(Document.META_FORMAT, "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.a.V(), hashMap);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.a.D(), hashMap);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.a.a(l4.B3), hashMap);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.a.t0()), hashMap);
        if (!((Boolean) this.a.a(l4.L4)).booleanValue()) {
            hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.i0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.a.r(), hashMap);
        hashMap.putAll(e());
        hashMap.put("rid", UUID.randomUUID().toString());
        return hashMap;
    }

    private String b(int i2) {
        if (i2 == 0) {
            return d9.h.D;
        }
        if (i2 == 1) {
            return "landscape_right";
        }
        if (i2 == 2) {
            return "portrait_upside_down";
        }
        if (i2 != 3) {
            return "unknown";
        }
        return "landscape_left";
    }

    private int b(String str) {
        try {
            return Settings.Secure.getInt(this.c.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private boolean b() {
        String str = Build.TAGS;
        return str != null && str.contains(c("lz}$blpz"));
    }

    public Map a(boolean z) {
        Map map;
        synchronized (this.e) {
            map = CollectionUtils.map(this.d);
        }
        return a(map, z);
    }

    private void a(Map map) {
        JSONArray C;
        if (((Boolean) this.a.a(l4.K3)).booleanValue() && !map.containsKey("af")) {
            map.put("af", Long.valueOf(d()));
        }
        if (((Boolean) this.a.a(l4.L3)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(q()));
        }
        if (((Boolean) this.a.a(l4.S3)).booleanValue() && a7.d(this.a)) {
            a8.a(this.a);
        }
        if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
            a8.b(this.a);
        }
        if (((Boolean) this.a.a(l4.R3)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.a.a(l4.N3)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(O()));
        }
        map.put("is_pc", Boolean.valueOf(P()));
        if (((Boolean) this.a.a(l4.f4)).booleanValue()) {
            CollectionUtils.putStringIfValid("oglv", I(), map);
        }
        if (((Boolean) this.a.a(l4.g6)).booleanValue()) {
            CollectionUtils.putStringIfValid("dbpn", l(), map);
        }
        if (((Boolean) this.a.a(l4.h6)).booleanValue() && !map.containsKey("video_decoders") && (C = C()) != null && C.length() > 0) {
            map.put("video_decoders", C);
        }
    }

    private Map a(Map map, boolean z) {
        u.a aVar;
        PowerManager powerManager;
        Map map2 = CollectionUtils.map(map);
        Point b2 = k0.b(this.c);
        map2.put("dx", Integer.valueOf(b2.x));
        map2.put("dy", Integer.valueOf(b2.y));
        DisplayMetrics displayMetrics = this.c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map2.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow((double) b2.y, 2.0d) + Math.pow((double) b2.x, 2.0d)) / ((double) displayMetrics.xdpi)));
        }
        map2.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.c)));
        if (z) {
            aVar = (u.a) l.get();
            if (aVar != null) {
                T();
            } else if (a7.h()) {
                aVar = new u.a();
                map2.put("inc", Boolean.TRUE);
            } else {
                aVar = f();
            }
        } else {
            aVar = f();
        }
        String a2 = aVar.a();
        if (StringUtils.isValidString(a2)) {
            map2.put("idfa", a2);
        }
        map2.put("dnt", Boolean.valueOf(aVar.c()));
        map2.put("dnt_code", aVar.b().b());
        b bVar = (b) m.get();
        if (((Boolean) this.a.a(l4.p3)).booleanValue() && bVar != null) {
            map2.put("idfv", bVar.a);
            map2.put("idfv_scope", Integer.valueOf(bVar.f3511b));
        }
        Boolean b3 = l0.b().b(this.c);
        if (b3 != null) {
            map2.put("huc", b3);
        }
        Boolean b4 = l0.c().b(this.c);
        if (b4 != null) {
            map2.put("aru", b4);
        }
        Boolean b5 = l0.a().b(this.c);
        if (b5 != null) {
            map2.put("dns", b5);
        }
        if (((Boolean) this.a.a(l4.E3)).booleanValue()) {
            c h2 = h();
            CollectionUtils.putIntegerIfValid("act", Integer.valueOf(h2.a), map2);
            CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(h2.f3512b), map2);
            CollectionUtils.putBooleanIfValid("sowpie", h2.c, map2);
        }
        if (((Boolean) this.a.a(l4.M3)).booleanValue()) {
            map2.put("mtl", Integer.valueOf(this.a.m0().getLastTrimMemoryLevel()));
        }
        if (((Boolean) this.a.a(l4.P3)).booleanValue()) {
            map2.put("adr", Boolean.valueOf(N()));
        }
        Float p = z ? (Float) this.i.get() : p();
        if (p != null) {
            map2.put("volume", p);
        }
        CollectionUtils.putBooleanIfValid("ma", t(), map2);
        CollectionUtils.putBooleanIfValid("spo", u(), map2);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.a.m0().isApplicationPaused()), map2);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.a.m0().getAppEnteredForegroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.a.m0().getAppEnteredBackgroundTimeMillis()), map2);
        try {
            map2.put("sb", Integer.valueOf((int) ((((float) Settings.System.getInt(this.c.getContentResolver(), "screen_brightness")) / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e2) {
            if (o.a()) {
                this.f3510b.a("DataCollector", "Unable to collect screen brightness", e2);
            }
        }
        if (((Boolean) this.a.a(l4.S3)).booleanValue() && a7.d(this.a)) {
            a8.a(this.a);
            String a3 = a8.a();
            if (StringUtils.isValidString(a3)) {
                map2.put(ne.c0, a3);
            }
        }
        if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
            a8.b(this.a);
            CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(a8.d()), map2);
            CollectionUtils.putStringIfValid("wvv", a8.c(), map2);
            CollectionUtils.putStringIfValid("wvpn", a8.b(), map2);
        }
        if (((Boolean) this.a.a(l4.G3)).booleanValue()) {
            try {
                map2.put(ne.S0, Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put(ne.S0, -1);
                map2.put("tds", -1);
                if (o.a()) {
                    this.f3510b.a("DataCollector", "Unable to collect total & free space.", th);
                }
            }
        }
        if (((Boolean) this.a.a(l4.H3)).booleanValue()) {
            ActivityManager.MemoryInfo a4 = a7.a((ActivityManager) this.c.getSystemService("activity"));
            if (a4 != null) {
                map2.put("fm", Long.valueOf(a4.availMem));
                map2.put("tm", Long.valueOf(a4.totalMem));
                map2.put("lmt", Long.valueOf(a4.threshold));
                map2.put("lm", Boolean.valueOf(a4.lowMemory));
            } else {
                map2.put("fm", -1);
                map2.put("tm", -1);
                map2.put("lmt", -1);
            }
        }
        if (((Boolean) this.a.a(l4.I3)).booleanValue() && k0.a("android.permission.READ_PHONE_STATE", this.c) && k0.f()) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.c.getSystemService("phone")).getDataNetworkType()));
        }
        if (((Boolean) this.a.a(l4.F3)).booleanValue()) {
            String y = y();
            if (!TextUtils.isEmpty(y)) {
                map2.put("so", y);
            }
        }
        map2.put("device_orientation", m());
        map2.put("orientation_lock", g());
        if (((Boolean) this.a.a(l4.J3)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(a7.j()));
        }
        if (k0.d() && (powerManager = (PowerManager) this.c.getSystemService("power")) != null) {
            map2.put(ne.X0, Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.a.a(l4.U3)).booleanValue() && this.a.l0() != null) {
            map2.put("da", Float.valueOf(this.a.l0().a()));
        }
        if (((Boolean) this.a.a(l4.V3)).booleanValue() && this.a.l0() != null) {
            map2.put("dm", Float.valueOf(this.a.l0().b()));
        }
        map2.put("mute_switch", Integer.valueOf(this.a.q().c()));
        map2.put("network", n0.g(this.a));
        String o = o();
        if (StringUtils.isValidString(o)) {
            map2.put("kb", o);
        }
        ArrayService p2 = this.a.p();
        if (p2.isAppHubInstalled()) {
            if (p2.getIsDirectDownloadEnabled() != null) {
                map2.put("ah_dd_enabled", p2.getIsDirectDownloadEnabled());
            }
            map2.put("ah_sdk_version_code", Long.valueOf(p2.getAppHubVersionCode()));
            map2.put("ah_random_user_token", StringUtils.emptyIfNull(p2.getRandomUserToken()));
            map2.put("ah_sdk_package_name", StringUtils.emptyIfNull(p2.getAppHubPackageName()));
        }
        return map2;
    }

    private String a(int i2) {
        if (i2 == 0) {
            return "landscape_right";
        }
        if (i2 == 1) {
            return "portrait_upside_down";
        }
        if (i2 == 2) {
            return "landscape_left";
        }
        if (i2 != 3) {
            return "unknown";
        }
        return d9.h.D;
    }

    public static void a(u.a aVar) {
        l.set(aVar);
    }

    public static void a(b bVar) {
        m.set(bVar);
    }

    public static void a(String str, k kVar) {
        String a2 = a(k.o().getApplicationInfo().packageName, k.o().getPackageManager(), kVar);
        List c2 = kVar.c(l4.q6);
        if (!StringUtils.isValidString(a2) || c2.contains(a2)) {
            j = str;
        }
    }

    private boolean a(String str) {
        return b(str) == 1;
    }

    private static String a(String str, PackageManager packageManager, k kVar) {
        try {
            if (!((Boolean) kVar.a(l4.l4)).booleanValue() || !k0.b()) {
                return packageManager.getInstallerPackageName(str);
            }
            return packageManager.getInstallSourceInfo(str).getInstallingPackageName();
        } catch (Throwable th) {
            kVar.E().a("DataCollector", "getInstallerName", th);
            return null;
        }
    }
}
