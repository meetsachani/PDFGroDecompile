package com.applovin.impl;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.login.LoginLogger;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOO.C3375BsUTWEAMAI;
import oOOO0O0O.o00ooOO.C3376DxDJysLV5r;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class b8 {
    /* access modifiers changed from: private */
    public static /* synthetic */ void a(WebView webView) {
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(webView);
        }
        webView.removeAllViews();
        webView.loadUrl("about:blank");
        webView.onPause();
        webView.destroyDrawingCache();
        webView.destroy();
    }

    public static void b(WebView webView) {
        if (webView != null) {
            AppLovinSdkUtils.runOnUiThread(new C3375BsUTWEAMAI(webView, 0));
        }
    }

    public static String c(String str, Map map) {
        String str2;
        str.getClass();
        if (str.equals("com.applovin.external_redirect_success")) {
            str2 = "success";
        } else if (!str.equals("com.applovin.external_redirect_failure")) {
            return null;
        } else {
            str2 = LoginLogger.EVENT_EXTRAS_FAILURE;
        }
        return a("al_onExternalRedirectEvent", str2, map);
    }

    public static String d(String str, Map map) {
        String str2;
        str.getClass();
        if (str.equals("com.applovin.preload_success")) {
            str2 = "success";
        } else if (!str.equals("com.applovin.preload_failure")) {
            return null;
        } else {
            str2 = LoginLogger.EVENT_EXTRAS_FAILURE;
        }
        return a("al_onPreloadEvent", str2, map);
    }

    public static String b(String str, Map map) {
        String str2;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -859884819:
                if (str.equals("com.applovin.custom_tabs_failure")) {
                    c = 0;
                    break;
                }
                break;
            case -794532889:
                if (str.equals("com.applovin.custom_tabs_hidden")) {
                    c = 1;
                    break;
                }
                break;
            case -292584652:
                if (str.equals("com.applovin.custom_tabs_shown")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                str2 = LoginLogger.EVENT_EXTRAS_FAILURE;
                break;
            case 1:
                str2 = "hidden";
                break;
            case 2:
                str2 = "shown";
                break;
            default:
                return null;
        }
        return a("al_onInAppBrowserEvent", str2, map);
    }

    public static String a(String str, Map map) {
        String str2;
        str.getClass();
        if (str.equals("com.applovin.custom_intent_launch_failure")) {
            str2 = LoginLogger.EVENT_EXTRAS_FAILURE;
        } else if (!str.equals("com.applovin.custom_intent_launch_success")) {
            return null;
        } else {
            str2 = "success";
        }
        return a("al_onCustomIntentLaunchEvent", str2, map);
    }

    private static String a(String str, String str2, Map map) {
        JSONObject jSONObject;
        try {
            jSONObject = CollectionUtils.toJson(map);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        StringBuilder OooO0oo = OooOOO0.OooO0oo("javascript:", str, "('", str2, "',");
        OooO0oo.append(jSONObject);
        OooO0oo.append(");");
        return OooO0oo.toString();
    }

    public static void a(WebView webView, String str, String str2, k kVar) {
        if (webView != null) {
            try {
                kVar.O();
                if (o.a()) {
                    o O = kVar.O();
                    O.a(str2, "Forwarding \"" + str + "\" to WebView");
                }
                AppLovinSdkUtils.runOnUiThread(new C3376DxDJysLV5r(webView, str, 0));
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a(str2, "Unable to forward to WebView", th);
                }
                kVar.E().a(str2, th, (Map) CollectionUtils.hashMap("operation", str));
            }
        }
    }

    public static void a(WebView webView, String str) {
        if (webView != null) {
            AppLovinSdkUtils.runOnUiThread(new C3376DxDJysLV5r(webView, str, 1));
        }
    }
}
