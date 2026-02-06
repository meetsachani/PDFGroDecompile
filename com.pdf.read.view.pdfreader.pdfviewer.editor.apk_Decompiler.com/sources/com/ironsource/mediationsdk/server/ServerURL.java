package com.ironsource.mediationsdk.server;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.a9;
import com.ironsource.b4;
import com.ironsource.i1;
import com.ironsource.mb;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.a;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ne;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.vf;
import com.ironsource.xk;
import com.ironsource.z8;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.unity3d.mediation.LevelPlay;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

@Deprecated
public class ServerURL {
    private static final String AMPERSAND = "&";
    private static final String ANDROID = "android";
    private static final String APPLICATION_KEY = "applicationKey";
    private static final String APPLICATION_USER_ID = "applicationUserId";
    private static final String APPLICATION_VERSION = "appVer";
    private static final String AUID = "auid";
    private static String BASE_URL_PREFIX = "https://i-sdk.mediation.unity3d.com/sdk/v";
    private static final String BASE_URL_SUFFIX = "?request=";
    private static final String BROWSER_USER_AGENT = "browserUserAgent";
    private static final String BUNDLE_ID = "bundleId";
    private static final String CONNECTION_TYPE = "connType";
    private static final String COPPA = "coppa";
    private static final String DEVICE_LANG = "deviceLang";
    private static final String DEVICE_MAKE = "devMake";
    private static final String DEVICE_MODEL = "devModel";
    private static final String EQUAL = "=";
    private static final String FIRST_SESSION = "fs";
    private static final String GAID = "advId";
    private static final String GOOGLE_FAMILY_SUPPORT = "dff";
    private static final String IMPRESSION = "impression";
    private static final String ISO_COUNTRY_CODE = "icc";
    private static final String IS_DEMAND_ONLY = "isDemandOnly";
    private static final String MEDIATION_TYPE = "mt";
    private static final String MOBILE_CARRIER = "mCar";
    private static final String MOBILE_COUNTRY_CODE = "mcc";
    private static final String MOBILE_NETWORK_CODE = "mnc";
    private static final String OS_VERSION = "osVer";
    private static final String PLACEMENT = "placementId";
    private static final String PLATFORM_KEY = "platform";
    private static final String PLUGIN_FW_VERSION = "plugin_fw_v";
    private static final String PLUGIN_TYPE = "pluginType";
    private static final String PLUGIN_VERSION = "pluginVersion";
    private static final String RAW_CONNECTION_TYPE = "rawConnType";
    private static final String REWARDED_VIDEO_MANUAL_MODE = "rvManual";
    private static final String SDK_VERSION = "sdkVersion";
    private static final String SERR = "serr";
    private static final String TEST_SUITE = "ts";
    private static final String TIME_ZONE_ID = "tz";
    private static final String TIME_ZONE_OFFSET = "tzOff";

    public static String buildInitURL(Context context, String str, String str2, String str3, String str4, boolean z, List<Pair<String, String>> list, boolean z2) throws UnsupportedEncodingException {
        String str5;
        List list2;
        vf f = on.U().f();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("platform", "android"));
        arrayList.add(new Pair("applicationKey", str));
        if (!TextUtils.isEmpty(str2)) {
            OooOOO0.OooOOOO("applicationUserId", str2, arrayList);
        }
        arrayList.add(new Pair("sdkVersion", LevelPlay.getSdkVersion()));
        if (z) {
            OooOOO0.OooOOOO(REWARDED_VIDEO_MANUAL_MODE, "1", arrayList);
        }
        if (!IronSourceUtils.isEncryptedResponse()) {
            OooOOO0.OooOOOO(SERR, "0", arrayList);
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginType())) {
            arrayList.add(new Pair(PLUGIN_TYPE, ConfigFile.getConfigFile().getPluginType()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginVersion())) {
            arrayList.add(new Pair(PLUGIN_VERSION, ConfigFile.getConfigFile().getPluginVersion()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginFrameworkVersion())) {
            arrayList.add(new Pair(PLUGIN_FW_VERSION, ConfigFile.getConfigFile().getPluginFrameworkVersion()));
        }
        if (!TextUtils.isEmpty(str3)) {
            OooOOO0.OooOOOO(GAID, str3, arrayList);
        }
        if (!TextUtils.isEmpty(str4)) {
            OooOOO0.OooOOOO("mt", str4, arrayList);
        }
        String b2 = b4.b(context, context.getPackageName());
        if (!TextUtils.isEmpty(b2)) {
            OooOOO0.OooOOOO(APPLICATION_VERSION, b2, arrayList);
        }
        arrayList.add(new Pair(OS_VERSION, OooOOO0.DxDJysLV5r(Build.VERSION.SDK_INT, "")));
        OooOOO0.OooOOOO(DEVICE_MAKE, Build.MANUFACTURER, arrayList);
        arrayList.add(new Pair(DEVICE_MODEL, Build.MODEL));
        arrayList.add(new Pair("fs", OooOOO0.DxDJysLV5r(IronSourceUtils.getFirstSession(context) ? 1 : 0, "")));
        ConcurrentHashMap<String, List<String>> c = xk.b().c();
        if (c.containsKey(a.f4966b)) {
            arrayList.add(new Pair("coppa", (String) c.get(a.f4966b).get(0)));
        }
        if (c.containsKey(a.f)) {
            String str6 = (String) c.get(a.f).get(0);
            if (!TextUtils.isEmpty(str6) && str6.equalsIgnoreCase(a.j)) {
                OooOOO0.OooOOOO("ts", "1", arrayList);
            }
        }
        if (c.containsKey(a.d)) {
            String str7 = (String) c.get(a.d).get(0);
            if (!TextUtils.isEmpty(str7) && str7.equalsIgnoreCase("true")) {
                OooOOO0.OooOOOO(GOOGLE_FAMILY_SUPPORT, "1", arrayList);
            }
        }
        if (c.containsKey(a.e) && (list2 = c.get(a.e)) != null) {
            arrayList.add(new Pair(a.e, (String) list2.get(0)));
        }
        String connectionType = IronSourceUtils.getConnectionType(context);
        if (!TextUtils.isEmpty(connectionType)) {
            OooOOO0.OooOOOO(CONNECTION_TYPE, connectionType, arrayList);
        }
        String d = a9.d(context);
        if (!TextUtils.isEmpty(d)) {
            OooOOO0.OooOOOO(RAW_CONNECTION_TYPE, d, arrayList);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        String t = f.t();
        if (t.length() != 0) {
            OooOOO0.OooOOOO(BROWSER_USER_AGENT, t, arrayList);
        }
        try {
            str5 = f.b(context) + "-" + f.I(context);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            str5 = null;
        }
        if (!(str5 == null || str5.length() == 0)) {
            OooOOO0.OooOOOO(DEVICE_LANG, str5, arrayList);
        }
        arrayList.add(new Pair("bundleId", context.getPackageName()));
        arrayList.add(new Pair("mcc", "" + z8.b(context)));
        arrayList.add(new Pair("mnc", "" + z8.c(context)));
        String n = f.n(context);
        if (!TextUtils.isEmpty(n)) {
            OooOOO0.OooOOOO("icc", n, arrayList);
        }
        String j = f.j(context);
        if (!TextUtils.isEmpty(j)) {
            OooOOO0.OooOOOO(MOBILE_CARRIER, j, arrayList);
        }
        String b3 = f.b();
        if (!TextUtils.isEmpty(b3)) {
            OooOOO0.OooOOOO("tz", b3, arrayList);
        }
        arrayList.add(new Pair(TIME_ZONE_OFFSET, "" + f.q()));
        String t2 = f.t(context);
        if (!TextUtils.isEmpty(t2)) {
            OooOOO0.OooOOOO("auid", t2, arrayList);
        }
        if (z2) {
            OooOOO0.OooOOOO("isDemandOnly", "1", arrayList);
        }
        OooOOO0.OooOOOO(ne.h0, String.valueOf(i1.a()), arrayList);
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), getBaseUrl(LevelPlay.getSdkVersion()), URLEncoder.encode(IronSourceAES.encode(mb.b().c(), createURLParams(arrayList)), C.UTF8_NAME));
    }

    private static String createURLParams(List<Pair<String, String>> list) throws UnsupportedEncodingException {
        String str = "";
        for (Pair next : list) {
            if (str.length() > 0) {
                str = str.concat("&");
            }
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append((String) next.first);
            OooOO0O.append("=");
            OooOO0O.append(URLEncoder.encode((String) next.second, C.UTF8_NAME));
            str = OooOO0O.toString();
        }
        return str;
    }

    private static String getBaseUrl(String str) {
        return C0810OooO0o.OooOO0O(new StringBuilder(), BASE_URL_PREFIX, str, BASE_URL_SUFFIX);
    }

    public static String getRequestURL(String str, boolean z, int i) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("impression", Boolean.toString(z)));
        arrayList.add(new Pair("placementId", Integer.toString(i)));
        return C0810OooO0o.OooO0oo(str, "&", createURLParams(arrayList));
    }

    private static void setBaseUrlPrefix(String str) {
        BASE_URL_PREFIX = str;
    }
}
