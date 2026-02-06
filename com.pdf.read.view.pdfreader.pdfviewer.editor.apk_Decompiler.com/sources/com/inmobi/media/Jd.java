package com.inmobi.media;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class Jd {
    public static boolean a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, String str) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "source");
        LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair("source", str), new Pair("isCrashed", Boolean.valueOf(renderProcessGoneDetail != null ? renderProcessGoneDetail.didCrash() : false)));
        C5862ic icVar = C5862ic.a;
        C5862ic.b("WebViewRenderProcessGoneEvent", OyIbF7L6XB, C5922mc.SDK);
        webView.destroy();
        return true;
    }
}
