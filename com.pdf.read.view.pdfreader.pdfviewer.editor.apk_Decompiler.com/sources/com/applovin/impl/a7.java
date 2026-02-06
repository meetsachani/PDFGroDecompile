package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.c;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.facebook.OooO0OO;
import com.ironsource.d9;
import com.ironsource.dc;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public abstract class a7 {
    private static final int[] a = {60, 60, 24, 7, 4, 12};

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f3261b = {" second", " minute", " hour", " day", " week", " month"};
    private static final String[] c = {"s", "m", "h", "d", "w", "mth"};
    private static final DecimalFormat d = new DecimalFormat();
    private static final Random e = new Random();
    private static Boolean f;
    private static Boolean g;
    private static String h;
    private static Boolean i;

    public class a implements Comparator {
        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    public class b extends h4 {
        final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        public Map a() {
            return CollectionUtils.hashMap("name", "Utils:" + this.a);
        }
    }

    public static double a(long j) {
        return ((double) j) / 1024.0d;
    }

    public static float b(float f2) {
        return f2 * 1000.0f;
    }

    public static void c() {
    }

    public static double d(long j) {
        return ((double) j) / 1000.0d;
    }

    public static long e(String str) {
        if (!StringUtils.isValidString(str)) {
            return Long.MAX_VALUE;
        }
        try {
            return (long) Color.parseColor(str);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    public static String f(String str) {
        if (str == null || str.length() <= 4) {
            return "NOKEY";
        }
        return str.substring(str.length() - 4);
    }

    public static boolean g() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        try {
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
        } catch (Throwable th) {
            o.c("Utils", "Exception thrown while getting memory state.", th);
        }
        int i2 = runningAppProcessInfo.importance;
        return i2 == 100 || i2 == 200;
    }

    public static boolean h() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean i() {
        return !a("com.applovin.sdk.AppLovinSdk");
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x000a A[Catch:{ all -> 0x002d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean j() {
        /*
            java.util.Enumeration r0 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch:{ all -> 0x002d }
        L_0x0004:
            boolean r1 = r0.hasMoreElements()     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x0038
            java.lang.Object r1 = r0.nextElement()     // Catch:{ all -> 0x002d }
            java.net.NetworkInterface r1 = (java.net.NetworkInterface) r1     // Catch:{ all -> 0x002d }
            java.lang.String r1 = r1.getDisplayName()     // Catch:{ all -> 0x002d }
            java.lang.String r2 = "tun"
            boolean r2 = r1.contains(r2)     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x002f
            java.lang.String r2 = "ppp"
            boolean r2 = r1.contains(r2)     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x002f
            java.lang.String r2 = "ipsec"
            boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x0004
            goto L_0x002f
        L_0x002d:
            r0 = move-exception
            goto L_0x0031
        L_0x002f:
            r0 = 1
            return r0
        L_0x0031:
            java.lang.String r1 = "Utils"
            java.lang.String r2 = "Unable to check Network Interfaces"
            com.applovin.impl.sdk.o.c(r1, r2, r0)
        L_0x0038:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.a7.j():boolean");
    }

    public static boolean k() {
        Context o = k.o();
        if (o != null) {
            return x.a(o).a("applovin.sdk.verbose_logging");
        }
        return false;
    }

    public static int a(int i2, int i3) {
        return (i2 < 0 || i2 > 100) ? i3 : i2;
    }

    public static int b(int i2) {
        return i2 * 1024;
    }

    public static long c(float f2) {
        return a(b(f2));
    }

    public static String d() {
        try {
            return Build.VERSION.RELEASE + " (" + e() + " - API " + Build.VERSION.SDK_INT + ")";
        } catch (Throwable th) {
            o.c("Utils", "Unable to get Android OS info", th);
            return "";
        }
    }

    public static boolean h(Context context) {
        if (g == null) {
            g = Boolean.valueOf("com.applovin.apps.playables".equals(context.getPackageName()));
        }
        return g.booleanValue();
    }

    public static boolean i(Context context) {
        String packageName = context.getPackageName();
        return "com.revolverolver.fliptrickster".equals(packageName) || "com.mindstormstudios.idlemakeover".equals(packageName);
    }

    public static void a() {
    }

    public static long b(long j) {
        return j * 8;
    }

    public static double c(long j) {
        return a(b(j));
    }

    public static String e() {
        try {
            for (Field field : Build.VERSION_CODES.class.getFields()) {
                if (field.getInt((Object) null) == Build.VERSION.SDK_INT) {
                    return field.getName();
                }
            }
            return "";
        } catch (Throwable th) {
            o.c("Utils", "Unable to get Android SDK codename", th);
            return "";
        }
    }

    public static boolean k(Context context) {
        if (context == null) {
            context = k.o();
        }
        if (context != null) {
            return x.a(context).a("applovin.sdk.verbose_logging", false);
        }
        return false;
    }

    public static boolean a(long j, long j2) {
        return (j & j2) != 0;
    }

    public static void b() {
    }

    public static int c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        return windowManager.getDefaultDisplay().getRotation();
    }

    public static boolean f(Context context) {
        if (f == null) {
            f = Boolean.valueOf("com.applovin.apps.dspdemo".equals(context.getPackageName()));
        }
        return f.booleanValue();
    }

    public static String a(Map map, boolean z) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            TreeMap treeMap = new TreeMap(new a());
            treeMap.putAll(map);
            map = treeMap;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(d9.i.c);
            }
            Object value = entry.getValue();
            if (value instanceof String) {
                String str = (String) value;
                if (str.contains(d9.i.c)) {
                    value = str.replace(d9.i.c, "%26");
                }
            }
            sb.append(entry.getKey());
            sb.append(dc.T);
            sb.append(value);
        }
        return sb.toString();
    }

    public static void b(String str, String str2) {
        if (str != null && str.length() > b(8)) {
            o.j(str2, "Provided custom data parameter longer than supported (" + str.length() + " bytes, " + b(8) + " maximum)");
        }
    }

    public static byte[] d(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || !b(bArr)) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static int g(String str) {
        int i2 = 0;
        for (String str2 : str.replaceAll("-beta", ".").split("\\.")) {
            if (str2.length() > 2) {
                o.h("Utils", "Version number components cannot be longer than two digits -> ".concat(str));
                return i2;
            }
            i2 = (i2 * 100) + Integer.parseInt(str2);
        }
        return !str.contains("-beta") ? (i2 * 100) + 99 : i2;
    }

    public static boolean c(k kVar) {
        String str = kVar.n0().getExtraParameters().get("run_in_release_mode");
        if ((!StringUtils.isValidString(str) || !Boolean.parseBoolean(str)) && (k.o().getApplicationInfo().flags & 2) != 0) {
            return true;
        }
        return false;
    }

    public static String b(Class cls, String str) {
        try {
            Field a2 = a(cls, str);
            a2.setAccessible(true);
            return (String) a2.get((Object) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int f() {
        if (!k0.b()) {
            return 0;
        }
        return WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
    }

    public static boolean e(Context context) {
        return x.a(context).a("applovin.sdk.is_test_environment");
    }

    public static boolean j(Context context) {
        if (context == null) {
            return false;
        }
        try {
            context.getResources();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static long c(byte[] bArr) {
        return a(bArr, 0);
    }

    public static boolean e(k kVar) {
        if (((Boolean) kVar.a(l4.g2)).booleanValue()) {
            return kVar.n0().isMuted();
        }
        return ((Boolean) kVar.a(l4.e2)).booleanValue();
    }

    public static void b(AppLovinAd appLovinAd, k kVar) {
        if (appLovinAd instanceof AppLovinAdBase) {
            AppLovinAdBase appLovinAdBase = (AppLovinAdBase) appLovinAd;
            String i0 = kVar.i0();
            String i02 = appLovinAdBase.getSdk().i0();
            if (!i0.equals(i02)) {
                String str = "Ad was loaded from sdk with key: " + i02 + ", but is being rendered from sdk with key: " + i0;
                o.h("AppLovinAd", str);
                a(str, appLovinAdBase, "AppLovinAd", kVar);
            }
        }
    }

    public static String c(String str) {
        return str.replace("ALPlayableAnalytics.trackEvent = ", "ALPlayableAnalytics.trackEvent = function (eventName) {const SDK_URL = 'applovin://com.applovin.sdk/playable_event';if (!Object.values(ALPlayableEvent).includes(eventName)) {var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=0&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();return;}var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=1&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();}; ALPlayableAnalytics.trackEvent_ignore = ");
    }

    public static Boolean g(Context context) {
        if (context == null) {
            return null;
        }
        Boolean bool = i;
        if (bool != null) {
            return bool;
        }
        try {
            String a2 = x.a(context).a();
            String b2 = b(context);
            if (b2 == null) {
                return null;
            }
            if (b2.equals(a2)) {
                Boolean bool2 = Boolean.TRUE;
                i = bool2;
                return bool2;
            } else if (!TextUtils.isEmpty(a2) || !b2.equals(context.getPackageName())) {
                Boolean bool3 = Boolean.FALSE;
                i = bool3;
                return bool3;
            } else {
                Boolean bool4 = Boolean.TRUE;
                i = bool4;
                return bool4;
            }
        } catch (Throwable th) {
            o.b("Utils", "Unable to determine if the current process is the main process", th);
            return null;
        }
    }

    public static String d(String str) {
        return a(str, str.split("\\.").length);
    }

    public static boolean d(k kVar) {
        String str = kVar.n0().getExtraParameters().get("user_agent_collection_enabled");
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return true;
    }

    public static Context d(Context context) {
        return j(context) ? context : k.o();
    }

    private static long b(String str) {
        if (str == null) {
            return 0;
        }
        return new File(str).length();
    }

    public static boolean b(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    public static Map a(Map map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return hashMap;
    }

    public static boolean b(k kVar) {
        try {
            JSONObject.wrap(JSONObject.NULL);
            return true;
        } catch (Throwable th) {
            kVar.O();
            if (!o.a()) {
                return false;
            }
            kVar.O().d("Utils", "Failed to wrap JSONObject with exception", th);
            return false;
        }
    }

    public static boolean b(List list) {
        Context o = k.o();
        if (o != null) {
            return list.contains(o.getPackageName());
        }
        o.h("Utils", "Failed to check whether or not app is member of package names");
        return false;
    }

    public static boolean a(String str, List list) {
        return StringUtils.startsWithAtLeastOnePrefix(str, list);
    }

    public static int a(int i2) {
        return a(i2, 95);
    }

    public static WebView b(Context context, String str) {
        return a(context, str, false);
    }

    public static long a(k kVar) {
        long longValue = ((Long) kVar.a(l4.h5)).longValue();
        long longValue2 = ((Long) kVar.a(l4.i5)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        return (longValue <= 0 || longValue2 <= 0) ? currentTimeMillis : (longValue - longValue2) + currentTimeMillis;
    }

    public static String b(Context context) {
        if (context == null) {
            return null;
        }
        if (StringUtils.isValidString(h)) {
            return h;
        }
        try {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                o.c("Utils", "No running app processes. Unable to determine process name");
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
                if (myPid == next.pid) {
                    String str = next.processName;
                    h = str;
                    return str;
                }
            }
            return null;
        } catch (Throwable th) {
            o.b("Utils", "Unable to determine process name", th);
        }
    }

    public static void a(String str, String str2, Map map) {
        if (map.containsKey(str)) {
            map.put(str2, map.get(str));
            map.remove(str);
        }
    }

    private static long a(float f2) {
        return (long) Math.round(f2);
    }

    public static String a(long j, boolean z) {
        String[] strArr = z ? f3261b : c;
        long currentTimeMillis = (System.currentTimeMillis() - j) / 1000;
        int i2 = 0;
        while (i2 < strArr.length) {
            long j2 = (long) a[i2];
            if (currentTimeMillis >= j2) {
                currentTimeMillis /= j2;
                i2++;
            } else if (currentTimeMillis <= 0) {
                return z ? "just now" : "now";
            } else {
                String str = "";
                String str2 = (!z || currentTimeMillis <= 1) ? str : "s";
                if (z) {
                    str = " ago";
                }
                return String.format("%d%s%s%s", new Object[]{Long.valueOf(currentTimeMillis), strArr[i2], str2, str});
            }
        }
        return z ? "just now" : "now";
    }

    public static double a(String str, double d2) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            o.c("Utils", "Failed to parse double from String: " + str, th);
            return d2;
        }
    }

    public static String a(Uri uri, String str, k kVar) {
        List c2 = kVar.c(l4.H0);
        String lastPathSegment = uri.getLastPathSegment();
        if (c2.contains(lastPathSegment)) {
            return lastPathSegment;
        }
        ArrayList arrayList = new ArrayList();
        for (String queryParameter : uri.getQueryParameterNames()) {
            String queryParameter2 = uri.getQueryParameter(queryParameter);
            if (StringUtils.isValidString(queryParameter2)) {
                arrayList.add(queryParameter2);
            }
        }
        arrayList.addAll(uri.getPathSegments());
        String encodeUriString = StringUtils.encodeUriString(TextUtils.join("_", arrayList));
        Integer num = (Integer) kVar.a(l4.I0);
        int length = StringUtils.emptyIfNull(str).length() + StringUtils.emptyIfNull(encodeUriString).length();
        if (length > num.intValue() && StringUtils.isValidString(encodeUriString)) {
            encodeUriString = encodeUriString.substring(length - num.intValue());
        }
        return (!StringUtils.isValidString(encodeUriString) || !StringUtils.isValidString(str)) ? encodeUriString : C2371HISPj7KHQ7.OyIbF7L6XB(str, encodeUriString);
    }

    public static void a(String str, MaxAdFormat maxAdFormat, JSONObject jSONObject, k kVar) {
        if (jSONObject.has("no_fill_reason")) {
            Object object = JsonUtils.getObject(jSONObject, "no_fill_reason", new Object());
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("\n**************************************************\nNO FILL received:\n..ID: \"", str, "\"\n..FORMAT: \"");
            OooOOO0.append(maxAdFormat != null ? maxAdFormat.getLabel() : "None");
            OooOOO0.append("\"\n..SDK KEY: \"");
            OooOOO0.append(kVar.i0());
            OooOOO0.append("\"\n..PACKAGE NAME: \"");
            OooOOO0.append(k.o().getPackageName());
            OooOOO0.append("\"\n..Reason: ");
            OooOOO0.append(object);
            OooOOO0.append("\n**************************************************\n");
            String sb = OooOOO0.toString();
            kVar.O();
            if (o.a()) {
                kVar.O().b("AppLovinSdk", sb);
            }
        }
    }

    public static AppLovinAd a(AppLovinAd appLovinAd, k kVar) {
        if (!(appLovinAd instanceof c)) {
            return appLovinAd;
        }
        c cVar = (c) appLovinAd;
        AppLovinAd dequeueAd = kVar.k().dequeueAd(cVar.getAdZone());
        kVar.O();
        if (o.a()) {
            o O = kVar.O();
            O.a("Utils", "Dequeued ad for dummy ad: " + dequeueAd);
        }
        if (dequeueAd == null) {
            return cVar.f();
        }
        cVar.a(dequeueAd);
        ((AppLovinAdImpl) dequeueAd).setDummyAd(cVar);
        return dequeueAd;
    }

    public static t a(JSONObject jSONObject, k kVar) {
        return t.a(AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", (String) null)), AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", (String) null)), JsonUtils.getString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, (String) null), true, JsonUtils.getBoolean(jSONObject, "is_direct_sold", Boolean.FALSE).booleanValue());
    }

    public static Field a(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                return null;
            }
            return a(superclass, str);
        }
    }

    public static List a(JSONObject jSONObject, String str, String str2, k kVar) {
        return a(jSONObject, str, (Map) null, str2, (Map) null, false, kVar);
    }

    public static List a(JSONObject jSONObject, String str, Map map, String str2, Map map2, boolean z, k kVar) {
        if (map == null) {
            map = new HashMap(1);
        }
        Map map3 = map;
        map3.put("{CLCODE}", str);
        return a(jSONObject, map3, str2, map2, z, kVar);
    }

    public static List a(JSONObject jSONObject, Map map, String str, Map map2, boolean z, k kVar) {
        ArrayList arrayList = new ArrayList(jSONObject.length() + 1);
        if (StringUtils.isValidString(str)) {
            arrayList.add(new e(str, (String) null, map2, z));
        }
        if (jSONObject.length() <= 0) {
            return arrayList;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                if (!TextUtils.isEmpty(next)) {
                    String optString = jSONObject.optString(next);
                    String replace = StringUtils.replace(next, map);
                    if (AppLovinSdkUtils.isValidString(optString)) {
                        optString = StringUtils.replace(optString, map);
                    }
                    arrayList.add(new e(replace, optString, map2, z));
                }
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("Utils", "Failed to create and add postback url.", th);
                }
            }
        }
        return arrayList;
    }

    public static void a(k kVar, String str) {
        String i0 = kVar.i0();
        if (((Boolean) kVar.a(l4.y)).booleanValue()) {
            if (i0 == null || i0.length() != 86) {
                a(TextUtils.isEmpty(i0) ? "Empty SDK key" : "Invalid SDK key length", str, kVar);
            }
        }
    }

    private static void a(String str, String str2, k kVar) {
        a(str, (AppLovinAdBase) null, str2, kVar);
    }

    private static void a(String str, AppLovinAdBase appLovinAdBase, String str2, k kVar) {
        StringBuilder sb = new StringBuilder("sdkKey=");
        sb.append(kVar.i0());
        if (appLovinAdBase != null) {
            sb.append(",adSdkKey=");
            sb.append(appLovinAdBase.getSdk().i0());
        }
        HashMap hashMap = new HashMap();
        CollectionUtils.putStringIfValid("details", sb.toString(), hashMap);
        CollectionUtils.putStringIfValid("error_message", str, hashMap);
        kVar.E().a(y1.w0, str2, (Map) hashMap);
    }

    public static Map a(Map map, k kVar) {
        Map map2 = CollectionUtils.map(map);
        for (String str : map2.keySet()) {
            String str2 = (String) map2.get(str);
            if (str2 != null) {
                map2.put(str, StringUtils.encodeUriString(str2));
            }
        }
        return map2;
    }

    public static String a(Context context, String str, k kVar) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (!queryIntentActivities.isEmpty()) {
                return queryIntentActivities.get(0).activityInfo.name;
            }
            return null;
        } catch (Throwable th) {
            kVar.E().a(str, th);
            return null;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (a((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static void a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        thread.start();
    }

    public static void a(Closeable closeable, k kVar) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                if (kVar != null) {
                    kVar.O();
                    if (o.a()) {
                        o O = kVar.O();
                        O.a("Utils", "Unable to close stream: " + closeable, th);
                    }
                }
            }
        }
    }

    public static void a(HttpURLConnection httpURLConnection, k kVar) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                if (kVar != null) {
                    kVar.O();
                    if (o.a()) {
                        o O = kVar.O();
                        O.a("Utils", "Unable to disconnect connection: " + httpURLConnection, th);
                    }
                }
            }
        }
    }

    public static void a(String str, Context context) {
        AppLovinSdkUtils.runOnUiThread(new OooO0OO(context, str, 1));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Context context, String str) {
        Toast makeText = Toast.makeText(context, str, 0);
        makeText.setMargin(0.0f, 0.1f);
        makeText.show();
    }

    public static void a(String str, MaxAd maxAd, Context context) {
        Toast.makeText(context, maxAd.getFormat().getLabel() + ": " + str, 1).show();
    }

    public static boolean a(AppLovinAdSize appLovinAdSize) {
        return appLovinAdSize == AppLovinAdSize.BANNER || appLovinAdSize == AppLovinAdSize.MREC || appLovinAdSize == AppLovinAdSize.LEADER;
    }

    public static String a(Object obj) {
        if (obj instanceof q2) {
            return ((q2) obj).O();
        }
        if (l3.a(obj)) {
            return ((com.applovin.impl.sdk.ad.b) obj).M();
        }
        return null;
    }

    public static List a(boolean z, com.applovin.impl.sdk.ad.b bVar, k kVar, Context context) {
        boolean z2;
        if (bVar instanceof b7) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(bVar.l()).iterator();
        while (true) {
            z2 = false;
            if (!it2.hasNext()) {
                break;
            }
            Uri uri = (Uri) it2.next();
            boolean c2 = kVar.H().c(uri.getLastPathSegment(), context);
            if (((Boolean) kVar.a(l4.t5)).booleanValue() && b(uri.getPath()) == 0) {
                z2 = true;
            }
            if (!c2 || z2) {
                kVar.O();
                if (o.a()) {
                    kVar.O().b("Utils", "Cached HTML asset missing: " + uri);
                }
                arrayList.add(uri);
            }
        }
        Uri w0 = bVar.w0();
        if (z && w0 != null) {
            boolean c3 = kVar.H().c(w0.getLastPathSegment(), context);
            if (((Boolean) kVar.a(l4.t5)).booleanValue() && b(w0.getPath()) == 0) {
                z2 = true;
            }
            if (!c3 || z2) {
                kVar.O();
                if (o.a()) {
                    kVar.O().b("Utils", "Cached video missing: " + w0);
                }
                arrayList.add(w0);
            }
        }
        return arrayList;
    }

    public static void a(MaxError maxError, String str, Context context) {
        StringBuilder sb = new StringBuilder();
        if (maxError.getCode() == -5001) {
            for (MaxNetworkResponseInfo next : maxError.getWaterfall().getNetworkResponses()) {
                MaxError error = next.getError();
                String name = next.getMediatedNetwork().getName();
                sb.append(C2371HISPj7KHQ7.OooO00o("\nFailed to load ", str, " from ", name, ":\n"));
                sb.append("\nMAX Error " + error.getCode() + ": " + error.getMessage() + "\n");
                StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("\n", name, " Error ");
                OooOOO0.append(error.getMediatedNetworkErrorCode());
                OooOOO0.append(": ");
                OooOOO0.append(error.getMediatedNetworkErrorMessage());
                OooOOO0.append("\n\n");
                sb.append(OooOOO0.toString());
            }
        } else {
            StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0("Failed to load ", str, " with error ");
            OooOOO02.append(maxError.getCode());
            OooOOO02.append(": ");
            OooOOO02.append(maxError.getMessage());
            sb.append(OooOOO02.toString());
        }
        a("", sb.toString(), context);
    }

    public static void a(String str, String str2, Context context) {
        new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setNegativeButton(17039370, (DialogInterface.OnClickListener) null).create().show();
    }

    public static boolean a(double d2) {
        if (d2 >= 100.0d) {
            return true;
        }
        if (d2 <= 0.0d) {
            return false;
        }
        return ((double) e.nextFloat()) < d2 / 100.0d;
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static long a(byte[] bArr, int i2) {
        int i3 = i2 + 8;
        if (bArr.length >= i3) {
            long j = 0;
            while (i2 < i3) {
                j |= (((long) bArr[i2]) & 255) << (i2 * 8);
                i2++;
            }
            return j;
        }
        throw new IllegalArgumentException("byte array must be at least 8 bytes long");
    }

    public static int a(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "always_finish_activities", 0);
    }

    public static String a(String str, int i2) {
        String[] split = StringUtils.toDigitsOnlyVersionString(str).split("\\.");
        if (split.length == i2) {
            return String.join(".", split);
        }
        if (split.length > i2) {
            return String.join(".", new ArrayList(Arrays.asList(split)).subList(0, i2));
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(split));
        arrayList.addAll(Collections.nCopies(i2 - arrayList.size(), "0"));
        return String.join(".", arrayList);
    }

    public static int a(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        String digitsOnlyVersionString = StringUtils.toDigitsOnlyVersionString(str);
        String digitsOnlyVersionString2 = StringUtils.toDigitsOnlyVersionString(str2);
        try {
            String[] split = digitsOnlyVersionString.split("\\.");
            String[] split2 = digitsOnlyVersionString2.split("\\.");
            int max = Math.max(split.length, split2.length);
            int i2 = 0;
            while (i2 < max) {
                String str3 = "0";
                String str4 = i2 < split.length ? split[i2] : str3;
                if (i2 < split2.length) {
                    str3 = split2[i2];
                }
                int parseInt = Integer.parseInt(str4);
                int parseInt2 = Integer.parseInt(str3);
                if (parseInt < parseInt2) {
                    return -1;
                }
                if (parseInt > parseInt2) {
                    return 1;
                }
                i2++;
            }
            return 0;
        } catch (Throwable th) {
            o.c("Utils", "Failed to process version string.", th);
            return 0;
        }
    }

    public static WebView a(Context context, String str, boolean z) {
        try {
            WebView webView = new WebView(context);
            if (z) {
                webView.setWebViewClient(new b(str));
            }
            return webView;
        } catch (Throwable th) {
            o.c("Utils", "Failed to initialize WebView for " + str + ".", th);
            return null;
        }
    }

    public static void a(Uri uri, Activity activity, k kVar) {
        if (activity == null) {
            activity = kVar.u0();
        }
        Intent intent = new Intent(activity, AppLovinWebViewActivity.class);
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, kVar.i0());
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, uri.toString());
        activity.startActivity(intent);
    }

    public static String a(int i2, Context context, k kVar) {
        if (i2 == 0) {
            return "";
        }
        try {
            InputStream openRawResource = context.getResources().openRawResource(i2);
            try {
                byte[] bArr = new byte[openRawResource.available()];
                openRawResource.read(bArr);
                return new String(bArr);
            } catch (IOException e2) {
                if (kVar != null) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().a("Utils", "Opening raw resource file threw exception", e2);
                    }
                }
                return "";
            } finally {
                a((Closeable) openRawResource, kVar);
            }
        } catch (Throwable th) {
            if (kVar != null) {
                kVar.O();
                if (o.a()) {
                    o O = kVar.O();
                    O.a("Utils", "Failed to retrieve resource " + i2, th);
                }
            }
            return "";
        }
    }

    public static boolean a(MaxAdFormat maxAdFormat, MaxAdFormat maxAdFormat2) {
        return (maxAdFormat == null || maxAdFormat2 == null || (maxAdFormat != maxAdFormat2 && ((!maxAdFormat.isAdViewAd() || !maxAdFormat2.isAdViewAd()) && (!maxAdFormat.isFullscreenAd() || !maxAdFormat2.isFullscreenAd())))) ? false : true;
    }

    public static boolean a(String str, k kVar) {
        if (str == null) {
            return false;
        }
        return StringUtils.containsAtLeastOneSubstring(str, kVar.c(l4.x0));
    }

    public static ActivityManager.MemoryInfo a(ActivityManager activityManager) {
        if (activityManager == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (Throwable th) {
            o.b("Utils", "Unable to collect memory info.", th);
            return null;
        }
    }

    public static String a(AppLovinSdkSettings appLovinSdkSettings) {
        String emptyIfNull = StringUtils.emptyIfNull(appLovinSdkSettings.getExtraParameters().get("applovin_unity_metadata"));
        if (TextUtils.isEmpty(emptyIfNull)) {
            return null;
        }
        Map<String, String> tryToStringMap = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(emptyIfNull, new JSONObject()));
        if (CollectionUtils.isEmpty(tryToStringMap)) {
            return null;
        }
        return tryToStringMap.get("UnityVersion");
    }

    public static void a(String str, int i2, int i3, m1 m1Var) {
        if (i2 > i3) {
            m1Var.a(y1.y0, str, (Map) CollectionUtils.hashMap("details", i2 + " Leaking Instances"));
        }
    }

    public static void a(float f2, long j, o oVar) {
        Vibrator vibrator = (Vibrator) k.o().getSystemService("vibrator");
        if (vibrator != null && vibrator.hasVibrator()) {
            try {
                if (o.a()) {
                    oVar.a("Utils", "Vibrating with intensity: " + f2 + " for duration: " + j + "ms");
                }
                if (k0.g()) {
                    vibrator.vibrate(VibrationEffect.createOneShot(j, Math.max(1, Math.min(255, (int) (f2 * 255.0f)))));
                } else {
                    vibrator.vibrate(j);
                }
            } catch (Throwable th) {
                if (o.a()) {
                    oVar.a("Utils", "Failed to vibrate", th);
                }
            }
        }
    }
}
