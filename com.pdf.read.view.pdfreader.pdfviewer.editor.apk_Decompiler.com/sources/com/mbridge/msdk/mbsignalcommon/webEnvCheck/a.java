package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.mbsignalcommon.base.b;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

public final class a {
    /* access modifiers changed from: private */
    public static volatile Boolean a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile Handler f5748b;
    private static Boolean c;

    /* renamed from: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a$a  reason: collision with other inner class name */
    public class C0203a implements Runnable {
        final /* synthetic */ Context a;

        public C0203a(Context context) {
            this.a = context;
        }

        public void run() {
            if (a.a == null) {
                try {
                    Boolean unused = a.a = Boolean.valueOf(a.a(this.a));
                } catch (Exception unused2) {
                    Boolean unused3 = a.a = Boolean.FALSE;
                }
            }
        }
    }

    public static boolean b(Context context) {
        g gVar;
        try {
            gVar = h.b().b(c.m().b());
        } catch (Exception unused) {
            gVar = null;
        }
        if (gVar != null) {
            c = Boolean.valueOf(gVar.C0());
        } else {
            c = Boolean.FALSE;
        }
        Boolean bool = c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (a == null) {
                try {
                    a = Boolean.valueOf(a(context));
                } catch (Exception unused2) {
                    a = Boolean.FALSE;
                }
            }
            if (a == null) {
                a = new Boolean(false);
            }
            return a.booleanValue();
        }
        if (a == null && f5748b == null) {
            f5748b = new Handler(Looper.getMainLooper());
            f5748b.post(new C0203a(context));
        }
        if (a == null) {
            return true;
        }
        return a.booleanValue();
    }

    public static boolean a(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
            webView.setWebViewClient(new b());
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        a(webView);
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0006, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0009, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L_0x000b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000b, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("MBWebViewChecker", "destroy webview error", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(android.webkit.WebView r2) {
        /*
            r2.destroy()     // Catch:{ Exception -> 0x0006, all -> 0x0004 }
            goto L_0x0012
        L_0x0004:
            r2 = move-exception
            throw r2
        L_0x0006:
            r2 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = "MBWebViewChecker"
            java.lang.String r1 = "destroy webview error"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1, r2)
        L_0x0012:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.a(android.webkit.WebView):void");
    }
}
