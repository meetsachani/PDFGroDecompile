package oOOO0O0O.o00o00o;

import android.content.Context;
import android.net.Uri;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.List;

/* renamed from: oOOO0O0O.o00o00o.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C2745OyIbF7L6XB {
    public static void BsUTWEAMAI(SafeBrowsingResponse safeBrowsingResponse, boolean z) {
        safeBrowsingResponse.showInterstitial(z);
    }

    public static void DxDJysLV5r(List<String> list, ValueCallback<Boolean> valueCallback) {
        WebView.setSafeBrowsingWhitelist(list, valueCallback);
    }

    public static void HISPj7KHQ7(SafeBrowsingResponse safeBrowsingResponse, boolean z) {
        safeBrowsingResponse.backToSafety(z);
    }

    public static void R7N8DF4OVS(Context context, ValueCallback<Boolean> valueCallback) {
        WebView.startSafeBrowsing(context, valueCallback);
    }

    public static Uri Wja3o2vx62() {
        return WebView.getSafeBrowsingPrivacyPolicyUrl();
    }

    public static void eyd3OXAZgV(SafeBrowsingResponse safeBrowsingResponse, boolean z) {
        safeBrowsingResponse.proceed(z);
    }
}
