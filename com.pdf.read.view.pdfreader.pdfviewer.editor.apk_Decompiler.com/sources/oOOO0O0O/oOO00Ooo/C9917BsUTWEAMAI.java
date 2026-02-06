package oOOO0O0O.oOo00ooo;

import android.content.Context;
import android.util.AndroidRuntimeException;
import android.webkit.WebSettings;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9917BsUTWEAMAI {
    @NotNull
    public static final C9917BsUTWEAMAI INSTANCE = new C9917BsUTWEAMAI();
    @NotNull
    private static final String TAG = "WebViewUtil";

    private C9917BsUTWEAMAI() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0024, code lost:
        r2 = r5.getAllowFileAccessFromFileUrls();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void applyWebSettings(@org.jetbrains.annotations.NotNull android.webkit.WebView r4, @org.jetbrains.annotations.Nullable oOOO0O0O.oO00oO0.C7448OooOOoo r5) {
        /*
            r3 = this;
            java.lang.String r0 = "webView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            android.webkit.WebSettings r0 = r4.getSettings()
            java.lang.String r1 = "webView.settings"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r1 = 0
            r0.setBuiltInZoomControls(r1)
            r2 = 1
            r0.setJavaScriptEnabled(r2)
            r0.setLoadWithOverviewMode(r2)
            r0.setSaveFormData(r2)
            r0.setUseWideViewPort(r1)
            r0.setAllowFileAccess(r2)
            if (r5 == 0) goto L_0x002f
            java.lang.Boolean r2 = r5.getAllowFileAccessFromFileUrls()
            if (r2 == 0) goto L_0x002f
            boolean r2 = r2.booleanValue()
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            r0.setAllowFileAccessFromFileURLs(r2)
            if (r5 == 0) goto L_0x0040
            java.lang.Boolean r5 = r5.getAllowUniversalAccessFromFileUrls()
            if (r5 == 0) goto L_0x0040
            boolean r5 = r5.booleanValue()
            goto L_0x0041
        L_0x0040:
            r5 = r1
        L_0x0041:
            r0.setAllowUniversalAccessFromFileURLs(r5)
            r5 = 4
            r4.setVisibility(r5)
            r0.setMediaPlaybackRequiresUserGesture(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo00ooo.C9917BsUTWEAMAI.applyWebSettings(android.webkit.WebView, oOOO0O0O.oO00oO0.OooOOoo):void");
    }

    public final void getUserAgent(@NotNull Context context, @NotNull C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "consumer");
        try {
            wja3o2vx62.accept(WebSettings.getDefaultUserAgent(context));
        } catch (Exception e) {
            if (e instanceof AndroidRuntimeException) {
                OooO.Companion.e(TAG, "WebView could be missing here");
            }
            wja3o2vx62.accept((Object) null);
        }
    }
}
