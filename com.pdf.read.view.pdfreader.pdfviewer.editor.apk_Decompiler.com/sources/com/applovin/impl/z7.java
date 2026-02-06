package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import com.applovin.impl.adview.l;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import java.lang.ref.WeakReference;
import java.util.Map;

public class z7 extends h4 {
    private final o a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference f3593b;

    public interface a {
        void a(Uri uri, l lVar);

        void a(l lVar);

        void a(l lVar, Bundle bundle);

        void b(Uri uri, l lVar);

        void b(l lVar);

        void c(l lVar);

        void d(l lVar);
    }

    public z7(k kVar) {
        this.a = kVar.O();
    }

    public void a(WeakReference weakReference) {
        this.f3593b = weakReference;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        a(webView, str);
        return true;
    }

    public Map a() {
        return CollectionUtils.hashMap("name", "WebViewButtonClient");
    }

    private void a(WebView webView, String str) {
        if (o.a()) {
            o oVar = this.a;
            oVar.d("WebViewButtonClient", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof l)) {
            l lVar = (l) webView;
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            String path = parse.getPath();
            a aVar = (a) this.f3593b.get();
            if ("applovin".equalsIgnoreCase(scheme) && AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN.equalsIgnoreCase(host) && aVar != null) {
                if ("/track_click".equals(path)) {
                    aVar.b(lVar);
                } else if ("/close_ad".equals(path)) {
                    aVar.a(lVar);
                } else if ("/skip_ad".equals(path)) {
                    aVar.d(lVar);
                } else if ("/direct_download".equals(path)) {
                    aVar.a(lVar, x6.a(parse));
                } else if ("/load_url".equals(path)) {
                    aVar.a(parse, lVar);
                } else if ("/template_error".equals(path)) {
                    aVar.b(parse, lVar);
                } else if ("/fully_watched".equals(path)) {
                    aVar.c(lVar);
                } else {
                    if (o.a()) {
                        this.a.k("WebViewButtonClient", "Unknown URL: ".concat(str));
                    }
                    if (o.a()) {
                        o oVar2 = this.a;
                        oVar2.k("WebViewButtonClient", "Path: " + path);
                    }
                }
            }
        }
    }
}
