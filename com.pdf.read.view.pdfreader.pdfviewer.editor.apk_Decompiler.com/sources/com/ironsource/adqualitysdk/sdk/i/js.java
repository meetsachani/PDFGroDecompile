package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;

public final class js {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static boolean f2793 = true;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f2794 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2795 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static boolean f2796 = true;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f2797 = {142, 156, 153, 141, 160, 174, '|', 175, 171, 165, 170, 166, 169, 'W', 158, 'z', 163, 159, 164};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2798 = 55;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private WeakReference<bb.e> f2799;

    /* renamed from: ｋ  reason: contains not printable characters */
    private boolean f2800;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private WeakReference<WebView> f2801;

    public js(WebView webView) {
        this.f2801 = new WeakReference<>(webView);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m3756(bb.e eVar) {
        new WeakReference(eVar);
        f2795 = (f2794 + 53) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m3757(bb.e eVar) {
        this.f2799 = new WeakReference<>(eVar);
        f2794 = (f2795 + 99) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final bb.e m3758() {
        WeakReference<bb.e> weakReference = this.f2799;
        if (weakReference == null) {
            return null;
        }
        f2795 = (f2794 + 61) % 128;
        bb.e eVar = weakReference.get();
        int i = f2795 + 21;
        f2794 = i % 128;
        if (i % 2 == 0) {
            return eVar;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final boolean m3760() {
        int i = f2795;
        boolean z = this.f2800;
        f2794 = (i + 41) % 128;
        return z;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final WebView m3761() {
        WebView webView;
        int i = f2794 + 21;
        f2795 = i % 128;
        if (i % 2 == 0) {
            webView = this.f2801.get();
            int i2 = 90 / 0;
        } else {
            webView = this.f2801.get();
        }
        int i3 = f2794 + 59;
        f2795 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 16 / 0;
        }
        return webView;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3762(WebChromeClient webChromeClient) {
        WebView r0 = m3761();
        if (r0 != null) {
            f2795 = (f2794 + 85) % 128;
            try {
                WebChromeClient r1 = kh.m3914(r0);
                if (r1 != null) {
                    f2794 = (f2795 + 73) % 128;
                    if (!(r1 instanceof WebChromeClient)) {
                        hl hlVar = new hl(r1, webChromeClient);
                        m3756(hlVar);
                        r0.setWebChromeClient(hlVar);
                        f2795 = (f2794 + 45) % 128;
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                kb.m3855(m3755((String) null, (int[]) null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "").intern(), m3755((String) null, (int[]) null, (ViewConfiguration.getEdgeSlop() >> 16) + 127, "").intern(), (Throwable) e, false);
            }
        }
        f2795 = (f2794 + 111) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3759(WebViewClient webViewClient) {
        int i = f2795 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2794 = i % 128;
        if (i % 2 == 0) {
            WebView r0 = m3761();
            if (r0 != null) {
                try {
                    hh hhVar = new hh(kh.m3919(r0), webViewClient);
                    m3757((bb.e) hhVar);
                    r0.setWebViewClient(hhVar);
                    this.f2800 = true;
                    int i2 = f2794 + 69;
                    f2795 = i2 % 128;
                    if (i2 % 2 == 0) {
                        throw null;
                    }
                    return;
                } catch (Exception e) {
                    kb.m3855(m3755((String) null, (int[]) null, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 126, "").intern(), m3755((String) null, (int[]) null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "").intern(), (Throwable) e, false);
                }
            }
            this.f2800 = false;
            return;
        }
        m3761();
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3755(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f2797     // Catch:{ all -> 0x0042 }
            int r2 = f2798     // Catch:{ all -> 0x0042 }
            boolean r3 = f2793     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f2796     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.js.m3755(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }
}
