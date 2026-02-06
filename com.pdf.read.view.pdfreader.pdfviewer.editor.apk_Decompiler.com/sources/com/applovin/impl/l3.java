package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.internal.ServerProtocol;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.google.android.gms.ads.AdSize;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0OOOo0.OooOO0O;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class l3 {
    private static final TreeMap a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map f3349b;
    private static final List c;
    private static JSONArray d;
    private static final Map e = new HashMap();
    private static final Object f = new Object();
    private static final Map g = Collections.synchronizedMap(new HashMap(1));

    static {
        TreeMap treeMap = new TreeMap();
        a = treeMap;
        treeMap.put("com.applovin.mediation.adapters.AdjoeAdsMediationAdapter", "adjoe Ads");
        treeMap.put("com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", "AppLovin");
        treeMap.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "BidMachine");
        treeMap.put("com.applovin.mediation.adapters.BigoAdsMediationAdapter", "Bigo Ads");
        treeMap.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "Chartboost");
        treeMap.put("com.applovin.mediation.adapters.CSJMediationAdapter", "CSJ");
        treeMap.put("com.applovin.mediation.adapters.DataseatMediationAdapter", "Dataseat");
        treeMap.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "Facebook");
        treeMap.put("com.applovin.mediation.adapters.GoogleMediationAdapter", MolocoMediationAdapter.MEDIATION_PLATFORM_NAME);
        treeMap.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "Google Ad Manager");
        treeMap.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "HyprMX");
        treeMap.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "InMobi");
        treeMap.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "Fyber");
        treeMap.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "ironSource");
        treeMap.put("com.applovin.mediation.adapters.LineMediationAdapter", "LINE");
        treeMap.put("com.applovin.mediation.adapters.MaioMediationAdapter", "Maio");
        treeMap.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "Mintegral");
        treeMap.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "MobileFuse");
        treeMap.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "Moloco");
        treeMap.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "myTarget");
        treeMap.put("com.applovin.mediation.adapters.OguryMediationAdapter", "Ogury");
        treeMap.put("com.applovin.mediation.adapters.OguryPresageMediationAdapter", "Ogury Presage");
        treeMap.put("com.applovin.mediation.adapters.PangleMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.PubMaticMediationAdapter", "PubMatic");
        treeMap.put("com.applovin.mediation.adapters.SayGamesMediationAdapter", "SayGames");
        treeMap.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "Smaato");
        treeMap.put("com.applovin.mediation.adapters.TencentMediationAdapter", "Tencent");
        treeMap.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "Unity Ads");
        treeMap.put("com.applovin.mediation.adapters.VerveMediationAdapter", "Verve");
        treeMap.put("com.applovin.mediation.adapters.VungleMediationAdapter", OooOO0O.OMSDK_PARTNER_NAME);
        treeMap.put("com.applovin.mediation.adapters.YandexMediationAdapter", "Yandex");
        treeMap.put("com.applovin.mediation.adapters.LinkedInDSPAdapter", "LinkedIn");
        treeMap.put("com.applovin.mediation.adapters.AdColonyMediationAdapter", "AdColony");
        treeMap.put("com.applovin.mediation.adapters.AmazonMediationAdapter", "Amazon");
        treeMap.put("com.applovin.mediation.adapters.AmazonPublisherServicesMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.CriteoMediationAdapter", "Criteo");
        treeMap.put("com.applovin.mediation.adapters.NendMediationAdapter", "Nend");
        treeMap.put("com.applovin.mediation.adapters.SnapMediationAdapter", "Snap");
        treeMap.put("com.applovin.mediation.adapters.TapjoyMediationAdapter", "Tapjoy");
        treeMap.put("com.applovin.mediation.adapters.VerizonAdsMediationAdapter", "Verizon");
        treeMap.put("com.applovin.mediation.adapters.YahooMediationAdapter", "Yahoo");
        treeMap.put("com.applovin.mediation.ALYsoNetworkMediationAdapter", "YSO Network");
        treeMap.put("com.applovin.mediation.adapters.YsoNetworkMediationAdapter", "YSO Network");
        c = new ArrayList(treeMap.keySet());
        HashMap hashMap = new HashMap();
        f3349b = hashMap;
        hashMap.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "3.0.1.1");
        hashMap.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "6.5.0.8.1");
        hashMap.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "9.7.0.3");
        hashMap.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "6.17.0.1");
        hashMap.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "23.3.0.1");
        hashMap.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "23.3.0.1");
        hashMap.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "6.4.2.1");
        hashMap.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "10.7.7.1");
        hashMap.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "8.3.6.1");
        hashMap.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "8.3.0.0.2");
        hashMap.put("com.applovin.mediation.adapters.LineMediationAdapter", "2024.8.27.1");
        hashMap.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "16.8.51.1");
        hashMap.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "1.7.6.1");
        hashMap.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "3.1.0.1");
        hashMap.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "5.22.1.1");
        hashMap.put("com.applovin.mediation.adapters.PubMaticMediationAdapter", "3.9.0.2");
        hashMap.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "22.7.0.1");
        hashMap.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "4.12.2.1");
        hashMap.put("com.applovin.mediation.adapters.VerveMediationAdapter", "3.0.4.1");
        hashMap.put("com.applovin.mediation.adapters.VungleMediationAdapter", "7.4.1.1");
        hashMap.put("com.applovin.mediation.adapters.YandexMediationAdapter", "7.4.0.1");
    }

    public static List a(k kVar) {
        HashSet hashSet;
        ArrayList arrayList = new ArrayList(kVar.c(g3.J6));
        if (!((Boolean) kVar.a(g3.K6)).booleanValue()) {
            return arrayList;
        }
        synchronized (f) {
            hashSet = new HashSet(e.keySet());
        }
        arrayList.retainAll(hashSet);
        return arrayList;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:15|16|17|18|19|20|29) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONArray b(com.applovin.impl.sdk.k r7) {
        /*
            java.lang.Object r0 = f
            monitor-enter(r0)
            org.json.JSONArray r1 = d     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0010
            c(r7)     // Catch:{ all -> 0x000e }
            org.json.JSONArray r7 = d     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return r7
        L_0x000e:
            r7 = move-exception
            goto L_0x0073
        L_0x0010:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ all -> 0x000e }
            r1.<init>()     // Catch:{ all -> 0x000e }
            d = r1     // Catch:{ all -> 0x000e }
            java.util.List r1 = c     // Catch:{ all -> 0x000e }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x000e }
        L_0x001d:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x000e }
            if (r2 == 0) goto L_0x006f
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x000e }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x000e }
            com.applovin.mediation.adapter.MaxAdapter r3 = a((java.lang.String) r2, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x000e }
            if (r3 == 0) goto L_0x001d
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x000e }
            r4.<init>()     // Catch:{ all -> 0x000e }
            java.lang.String r5 = "name"
            java.util.TreeMap r6 = a     // Catch:{ all -> 0x005f }
            java.lang.Object r6 = r6.get(r2)     // Catch:{ all -> 0x005f }
            r4.put(r5, r6)     // Catch:{ all -> 0x005f }
            java.lang.String r5 = "class"
            r4.put(r5, r2)     // Catch:{ all -> 0x005f }
            java.lang.String r5 = "sdk_version"
            java.lang.String r6 = a((com.applovin.mediation.adapter.MaxAdapter) r3)     // Catch:{ all -> 0x005f }
            r4.put(r5, r6)     // Catch:{ all -> 0x005f }
            java.lang.String r5 = "version"
            java.lang.String r6 = r3.getAdapterVersion()     // Catch:{ all -> 0x005f }
            r4.put(r5, r6)     // Catch:{ all -> 0x005f }
            java.lang.String r5 = "is_supported"
            boolean r3 = a((com.applovin.mediation.adapter.MaxAdapter) r3, (java.lang.String) r2)     // Catch:{ all -> 0x005f }
            r4.put(r5, r3)     // Catch:{ all -> 0x005f }
        L_0x005f:
            org.json.JSONArray r3 = d     // Catch:{ all -> 0x000e }
            r3.put(r4)     // Catch:{ all -> 0x000e }
            com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl r3 = new com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl     // Catch:{ all -> 0x000e }
            r3.<init>(r4)     // Catch:{ all -> 0x000e }
            java.util.Map r4 = e     // Catch:{ all -> 0x000e }
            r4.put(r2, r3)     // Catch:{ all -> 0x000e }
            goto L_0x001d
        L_0x006f:
            org.json.JSONArray r7 = d     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return r7
        L_0x0073:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.l3.b(com.applovin.impl.sdk.k):org.json.JSONArray");
    }

    private static void c(k kVar) {
        synchronized (f) {
            int i = 0;
            while (i < d.length()) {
                try {
                    JSONObject jSONObject = JsonUtils.getJSONObject(d, i, (JSONObject) null);
                    String string = JsonUtils.getString(jSONObject, "class", "");
                    b(jSONObject, string, kVar);
                    c(jSONObject, string, kVar);
                    i++;
                } finally {
                }
            }
        }
    }

    public static void d(k kVar) {
        JSONArray b2 = b(kVar);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b2.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(b2, i, (JSONObject) null);
            if (!JsonUtils.getBoolean(jSONObject, "is_supported", Boolean.TRUE).booleanValue()) {
                String string = JsonUtils.getString(jSONObject, "name", "unknown");
                String string2 = JsonUtils.getString(jSONObject, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "unknown");
                arrayList.add(string + " (" + string2 + ")");
            }
        }
        if (!arrayList.isEmpty()) {
            String join = StringUtils.join(", ", arrayList);
            String OooO0o = C0810OooO0o.OooO0o("Please update to the latest adapter versions. Incompatible adapter(s) found: ", join);
            if (!a7.c(kVar)) {
                o.h("MediationUtils", OooO0o);
                HashMap hashMap = new HashMap();
                CollectionUtils.putStringIfValid("details", join, hashMap);
                kVar.E().d(y1.w0, (Map) hashMap);
                return;
            }
            throw new IllegalArgumentException(OooO0o);
        }
    }

    public static String a(MaxAdapter maxAdapter) {
        try {
            return StringUtils.emptyIfNull(maxAdapter.getSdkVersion());
        } catch (Throwable th) {
            o.c("MediationUtils", "Failed to retrieve SDK version for adapter: " + maxAdapter, th);
            return "";
        }
    }

    private static void c(JSONObject jSONObject, String str, k kVar) {
        synchronized (f) {
            try {
                if (!StringUtils.isValidString(JsonUtils.getString(jSONObject, "sdk_version", ""))) {
                    MaxAdapter a2 = a(str, kVar);
                    if (a2 != null) {
                        String a3 = a(a2);
                        if (!TextUtils.isEmpty(a3)) {
                            JsonUtils.putString(jSONObject, "sdk_version", a3);
                            e.put(str, new MaxMediatedNetworkInfoImpl(jSONObject));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static MaxMediatedNetworkInfo a(String str) {
        MaxMediatedNetworkInfo maxMediatedNetworkInfo;
        synchronized (f) {
            maxMediatedNetworkInfo = (MaxMediatedNetworkInfo) e.get(str);
        }
        if (maxMediatedNetworkInfo != null) {
            return maxMediatedNetworkInfo;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "class", str);
        return new MaxMediatedNetworkInfoImpl(jSONObject);
    }

    public static boolean a(MaxAdapter maxAdapter, String str) {
        String str2 = (String) f3349b.get(str);
        if (!TextUtils.isEmpty(str2) && a7.a(maxAdapter.getAdapterVersion(), str2) < 0) {
            return false;
        }
        return true;
    }

    private static void b(JSONObject jSONObject, String str, k kVar) {
        synchronized (f) {
            try {
                Integer a2 = kVar.S().a(str);
                if (a2 != null) {
                    JsonUtils.putInt(jSONObject, "initialization_status", a2.intValue());
                    e.put(str, new MaxMediatedNetworkInfoImpl(jSONObject));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static MaxAdapter a(String str, k kVar) {
        Class<MaxAdapter> cls = MaxAdapter.class;
        if (TextUtils.isEmpty(str)) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("AppLovinSdk", "Failed to create adapter instance. No class name provided");
            }
            return null;
        }
        try {
            Class<?> cls2 = Class.forName(str);
            if (cls.isAssignableFrom(cls2)) {
                return (MaxAdapter) cls2.getConstructor(new Class[]{AppLovinSdk.class}).newInstance(new Object[]{kVar.y0()});
            }
            kVar.O();
            if (o.a()) {
                o O = kVar.O();
                O.b("AppLovinSdk", str + " error: not an instance of '" + cls.getName() + "'.");
            }
            return null;
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            kVar.O();
            if (o.a()) {
                o O2 = kVar.O();
                O2.a("AppLovinSdk", "Failed to load: " + str, th);
            }
        }
    }

    public static boolean b(Object obj) {
        return (obj instanceof q2) && "APPLOVIN".equals(((q2) obj).k());
    }

    public static AppLovinSdkUtils.Size b(int i, MaxAdFormat maxAdFormat, Context context) {
        Class<AdSize> cls = AdSize.class;
        try {
            int i2 = AdSize.FULL_WIDTH;
            Method method = cls.getMethod("getCurrentOrientationAnchoredAdaptiveBannerAdSize", new Class[]{Context.class, Integer.TYPE});
            Method method2 = cls.getMethod("getWidth", (Class[]) null);
            Method method3 = cls.getMethod("getHeight", (Class[]) null);
            Object invoke = method.invoke((Object) null, new Object[]{context, Integer.valueOf(i)});
            AppLovinSdkUtils.Size size = new AppLovinSdkUtils.Size(((Integer) method2.invoke(invoke, (Object[]) null)).intValue(), ((Integer) method3.invoke(invoke, (Object[]) null)).intValue());
            g.put(Integer.valueOf(i), size);
            return size;
        } catch (Throwable unused) {
            return maxAdFormat.getSize();
        }
    }

    public static boolean a(Object obj) {
        return (obj instanceof b) && StringUtils.isValidString(((b) obj).M());
    }

    public static AppLovinSdkUtils.Size a(int i, MaxAdFormat maxAdFormat, Context context) {
        if (i < 0) {
            i = AppLovinSdkUtils.pxToDp(context, k0.a(context).x);
        }
        Map map = g;
        if (map.containsKey(Integer.valueOf(i))) {
            return (AppLovinSdkUtils.Size) map.get(Integer.valueOf(i));
        }
        if (Boolean.TRUE.equals((Boolean) o4.a(n4.H, (Object) Boolean.FALSE, context))) {
            return a(i, context);
        }
        return b(i, maxAdFormat, context);
    }

    public static AppLovinSdkUtils.Size a(int i, Context context) {
        int i2;
        if (i >= 600) {
            i2 = Math.round(((float) i) / 8.088889f);
        } else if (i > 450) {
            i2 = Math.round(((float) i) / 7.8f);
        } else {
            i2 = Math.round(((float) i) / 6.4f);
        }
        AppLovinSdkUtils.Size size = new AppLovinSdkUtils.Size(i, Math.max(50, Math.min(i2, Math.min(90, Math.round(((float) AppLovinSdkUtils.pxToDp(context, k0.b(context).y)) * 0.15f)))));
        g.put(Integer.valueOf(i), size);
        return size;
    }

    public static boolean a(JSONObject jSONObject, String str, k kVar) {
        if (!JsonUtils.containsJSONObjectContainingInt(jSONObject.optJSONArray("no_fill_reason"), IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, "code")) {
            return false;
        }
        String OooO0o = C0810OooO0o.OooO0o("invalid_or_disabled_ad_unit_id", str);
        kVar.E().a(y1.w0, "invalid_or_disabled_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), OooO0o);
        return true;
    }
}
