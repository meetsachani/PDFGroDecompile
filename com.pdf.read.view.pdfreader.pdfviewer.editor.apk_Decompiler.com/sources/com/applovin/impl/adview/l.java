package com.applovin.impl.adview;

import android.content.Context;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.f0;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.z7;

public class l extends f0 {
    private final String c;

    public l(String str, b bVar, z7 z7Var, Context context) {
        super(context);
        this.c = str;
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        if (bVar.U0()) {
            applySettings(bVar);
        } else {
            settings.setAllowFileAccess(true);
            if (bVar.R0()) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
        }
        setWebViewClient(z7Var);
        setWebChromeClient(new WebChromeClient());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
    }

    public void a(String str) {
        loadDataWithBaseURL(this.c, str, "text/html", (String) null, "");
    }
}
