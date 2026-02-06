package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.vW;

public class Dv {
    public static void Is(Uri uri, vW vWVar) {
        if (vWVar != null && vWVar.Is(uri)) {
            try {
                vWVar.vDE(uri);
            } catch (Exception e) {
                e.toString();
            }
        }
    }

    public static String Is(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
