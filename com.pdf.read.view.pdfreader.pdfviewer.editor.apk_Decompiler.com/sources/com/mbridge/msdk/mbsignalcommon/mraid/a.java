package com.mbridge.msdk.mbsignalcommon.mraid;

import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public class a {

    /* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.a$a  reason: collision with other inner class name */
    public static class C0202a {
        /* access modifiers changed from: private */
        public static final a a = new a();
    }

    public static a a() {
        return C0202a.a;
    }

    public void b(WebView webView, float f, float f2) {
        a(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", new Object[]{Float.valueOf(f), Float.valueOf(f2)}));
    }

    public void c(WebView webView, float f, float f2) {
        a(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.notifySizeChangeEvent(%.1f, %.1f);", new Object[]{Float.valueOf(f), Float.valueOf(f2)}));
    }

    public void a(WebView webView) {
        a(webView, "javascript:window.mraidbridge.fireReadyEvent();");
    }

    public void a(WebView webView, Map<String, Object> map) {
        if (map != null && map.size() != 0) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry next : map.entrySet()) {
                try {
                    jSONObject.put((String) next.getKey(), next.getValue());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String jSONObject2 = jSONObject.toString();
            try {
                jSONObject2 = URLEncoder.encode(jSONObject2, C.UTF8_NAME);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            a(webView, OooOOO0.OooO00o("javascript:window.mraidbridge.fireChangeEvent(", jSONObject2, ");"));
        }
    }

    public void b(WebView webView, float f, float f2, float f3, float f4) {
        a(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", new Object[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)}));
    }

    public void c(WebView webView, String str) {
        try {
            str = URLEncoder.encode(str, C.UTF8_NAME);
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(webView, OooOOO0.OooO00o("javascript:window.mraidbridge.setIsViewable(", str, ");"));
    }

    public void b(WebView webView, String str) {
        try {
            str = URLEncoder.encode(str, C.UTF8_NAME);
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(webView, OooOOO0.OooO00o("javascript:window.mraidbridge.nativeCallComplete('", str, "');"));
    }

    public void a(WebView webView, String str, String str2) {
        try {
            str2 = URLEncoder.encode(str2, C.UTF8_NAME);
            str = URLEncoder.encode(str, C.UTF8_NAME);
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(webView, String.format("javascript:window.mraidbridge.fireErrorEvent('%1s', '%2s');", new Object[]{str2, str}));
    }

    public void a(WebView webView, double d) {
        Locale locale = Locale.CHINA;
        a(webView, "javascript:window.mraidbridge.audioVolumeChange(" + d + ");");
    }

    public void a(WebView webView, float f, float f2) {
        a(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", new Object[]{Float.valueOf(f), Float.valueOf(f2)}));
    }

    public void a(WebView webView, float f, float f2, float f3, float f4) {
        a(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", new Object[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)}));
    }

    private void a(WebView webView, String str) {
        if (webView != null) {
            try {
                webView.loadUrl(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
