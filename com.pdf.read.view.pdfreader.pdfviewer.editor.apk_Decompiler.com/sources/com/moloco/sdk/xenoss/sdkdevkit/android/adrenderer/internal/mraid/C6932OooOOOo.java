package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00o00o0.C2757OyIbF7L6XB;
import oOOO0O0O.o00o00o0.C2758R7N8DF4OVS;
import oOOO0O0O.o00o00o0.C2761cWbN6pumKk;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOOOo  reason: case insensitive filesystem */
public final class C6932OooOOOo extends WebViewClientCompat {
    public final C2757OyIbF7L6XB o0000OO;
    public final eyd3OXAZgV o0000OO0;
    public final C7031OooOo0o o0000OOO;
    public final C7031OooOo0o o0000OOo;
    public final C8492OoooOOO o0000Oo;
    public final C7031OooOo0o o0000Oo0;

    public C6932OooOOOo(Context context, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.o0000OO0 = eyd3oxazgv;
        C2761cWbN6pumKk cwbn6pumkk = new C2761cWbN6pumKk();
        cwbn6pumkk.HISPj7KHQ7(new C2758R7N8DF4OVS(context.getApplicationContext()));
        this.o0000OO = cwbn6pumkk.Wja3o2vx62();
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this.o0000OOO = HISPj7KHQ7;
        this.o0000OOo = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7((Object) null);
        this.o0000Oo0 = HISPj7KHQ72;
        this.o0000Oo = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ72);
    }

    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        Boolean bool = Boolean.TRUE;
        C7031OooOo0o oooOo0o = this.o0000OOO;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
    }

    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o oooOo0o = this.o0000OOO;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
    }

    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.o0000Oo0.OooO0Oo(d.MRAID_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidWebViewClient", C0810OooO0o.OooO0o("onReceivedError ", str), (Throwable) null, false, 12, (Object) null);
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.o0000Oo0.OooO0Oo(d.MRAID_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidWebViewClient", "onRenderProcessGone", (Throwable) null, false, 12, (Object) null);
        return true;
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        C8255OooO0o0.OooOOO0(webResourceRequest, "request");
        Uri url = webResourceRequest.getUrl();
        if (url == null || (str = url.toString()) == null) {
            str = "";
        }
        Uri parse = Uri.parse(C8337OooOOo0.o00oO0o(str, C7804OooO0Oo.AD_MRAID_JS_FILE_NAME, "com.moloco.sdk.xenoss.sdkdevkit.mraid.js", true));
        C8255OooO0o0.OooOO0o(parse, "parse(\n            (requ…e\n            )\n        )");
        return this.o0000OO.HISPj7KHQ7(parse);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r8, java.lang.String r9) {
        /*
            r7 = this;
            r8 = 0
            if (r9 != 0) goto L_0x0004
            return r8
        L_0x0004:
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r0 = r7.o0000OO0
            r0.getClass()
            java.lang.Object r0 = r0.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.R7N8DF4OVS r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.R7N8DF4OVS) r0
            r0.getClass()
            android.net.Uri r1 = android.net.Uri.parse(r9)     // Catch:{ all -> 0x0019 }
            java.lang.Object r1 = kotlin.Result.m4391constructorimpl(r1)     // Catch:{ all -> 0x0019 }
            goto L_0x0022
        L_0x0019:
            r1 = move-exception
            kotlin.Result$Failure r1 = kotlin.Wja3o2vx62.HISPj7KHQ7(r1)
            java.lang.Object r1 = kotlin.Result.m4391constructorimpl(r1)
        L_0x0022:
            boolean r2 = kotlin.Result.m4397isFailureimpl(r1)
            r3 = 0
            if (r2 == 0) goto L_0x002a
            r1 = r3
        L_0x002a:
            android.net.Uri r1 = (android.net.Uri) r1
            r2 = 1
            if (r1 != 0) goto L_0x0041
            com.moloco.sdk.internal.OooOO0O r1 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo
            java.lang.String r5 = "Invalid url: "
            java.lang.String r9 = r5.concat(r9)
            r4.<init>(r8, r9)
            r1.<init>(r4)
            goto L_0x0194
        L_0x0041:
            java.lang.String r4 = r1.getScheme()
            java.lang.String r5 = "mraid"
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 != 0) goto L_0x005f
            com.moloco.sdk.internal.OooOO0O r1 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo
            java.lang.String r5 = "Non-mraid url scheme: "
            java.lang.String r9 = r5.concat(r9)
            r4.<init>(r8, r9)
            r1.<init>(r4)
            goto L_0x0194
        L_0x005f:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            java.util.Set r9 = r1.getQueryParameterNames()
            java.util.Iterator r9 = r9.iterator()
        L_0x006c:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x0090
            java.lang.Object r4 = r9.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "queryParam"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            java.util.List r5 = r1.getQueryParameters(r4)
            java.lang.String r6 = ","
            java.lang.String r5 = android.text.TextUtils.join(r6, r5)
            java.lang.String r6 = "join(\",\", getQueryParameters(queryParam))"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            r8.put(r4, r5)
            goto L_0x006c
        L_0x0090:
            java.lang.String r9 = r1.getHost()
            if (r9 == 0) goto L_0x0139
            int r4 = r9.hashCode()
            java.lang.String r5 = "url"
            switch(r4) {
                case -1289167206: goto L_0x013b;
                case -934437708: goto L_0x0133;
                case 3417674: goto L_0x00fa;
                case 94756344: goto L_0x00ed;
                case 133423073: goto L_0x00a1;
                default: goto L_0x009f;
            }
        L_0x009f:
            goto L_0x0139
        L_0x00a1:
            java.lang.String r4 = "setOrientationProperties"
            boolean r9 = r9.equals(r4)
            if (r9 != 0) goto L_0x00ab
            goto L_0x0139
        L_0x00ab:
            java.lang.String r9 = "allowOrientationChange"
            java.lang.Object r9 = r8.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L_0x0139
            java.lang.String r4 = "true"
            boolean r4 = r9.equals(r4)
            if (r4 == 0) goto L_0x00c0
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            goto L_0x00cc
        L_0x00c0:
            java.lang.String r4 = "false"
            boolean r9 = r9.equals(r4)
            if (r9 == 0) goto L_0x00cb
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            goto L_0x00cc
        L_0x00cb:
            r9 = r3
        L_0x00cc:
            if (r9 == 0) goto L_0x0139
            boolean r9 = r9.booleanValue()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p.a
            java.lang.String r5 = "forceOrientation"
            java.lang.Object r8 = r8.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            r4.getClass()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO.HISPj7KHQ7(r8)
            if (r8 != 0) goto L_0x00e6
            goto L_0x0139
        L_0x00e6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0oO r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0oO
            r4.<init>(r9, r8)
            goto L_0x016e
        L_0x00ed:
            java.lang.String r8 = "close"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00f6
            goto L_0x0139
        L_0x00f6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0OO r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0OO.Wja3o2vx62
            goto L_0x016e
        L_0x00fa:
            java.lang.String r4 = "open"
            boolean r9 = r9.equals(r4)
            if (r9 != 0) goto L_0x0103
            goto L_0x0139
        L_0x0103:
            java.lang.Object r8 = r8.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L_0x010c
            goto L_0x0139
        L_0x010c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0o r9 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0o     // Catch:{ all -> 0x011f }
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch:{ all -> 0x011f }
            java.lang.String r4 = "parse(rawOpenUrl)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x011f }
            r9.<init>(r8)     // Catch:{ all -> 0x011f }
            java.lang.Object r8 = kotlin.Result.m4391constructorimpl(r9)     // Catch:{ all -> 0x011f }
            goto L_0x0128
        L_0x011f:
            r8 = move-exception
            kotlin.Result$Failure r8 = kotlin.Wja3o2vx62.HISPj7KHQ7(r8)
            java.lang.Object r8 = kotlin.Result.m4391constructorimpl(r8)
        L_0x0128:
            boolean r9 = kotlin.Result.m4397isFailureimpl(r8)
            if (r9 == 0) goto L_0x012f
            r8 = r3
        L_0x012f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0o r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0o) r8
            r4 = r8
            goto L_0x016e
        L_0x0133:
            java.lang.String r8 = "resize"
            boolean r8 = r9.equals(r8)
        L_0x0139:
            r4 = r3
            goto L_0x016e
        L_0x013b:
            java.lang.String r4 = "expand"
            boolean r9 = r9.equals(r4)
            if (r9 != 0) goto L_0x0144
            goto L_0x0139
        L_0x0144:
            java.lang.Object r8 = r8.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L_0x014e
            r8 = r3
            goto L_0x0169
        L_0x014e:
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch:{ all -> 0x0157 }
            java.lang.Object r8 = kotlin.Result.m4391constructorimpl(r8)     // Catch:{ all -> 0x0157 }
            goto L_0x0160
        L_0x0157:
            r8 = move-exception
            kotlin.Result$Failure r8 = kotlin.Wja3o2vx62.HISPj7KHQ7(r8)
            java.lang.Object r8 = kotlin.Result.m4391constructorimpl(r8)
        L_0x0160:
            boolean r9 = kotlin.Result.m4397isFailureimpl(r8)
            if (r9 == 0) goto L_0x0167
            r8 = r3
        L_0x0167:
            android.net.Uri r8 = (android.net.Uri) r8
        L_0x0169:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0o0 r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0o0
            r4.<init>(r8)
        L_0x016e:
            if (r4 == 0) goto L_0x0177
            com.moloco.sdk.internal.OooOO0o r8 = new com.moloco.sdk.internal.OooOO0o
            r8.<init>(r4)
        L_0x0175:
            r1 = r8
            goto L_0x0194
        L_0x0177:
            com.moloco.sdk.internal.OooOO0O r8 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo r9 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unknown/unsupported mraid command "
            r4.<init>(r5)
            java.lang.String r1 = r1.getHost()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r9.<init>(r2, r1)
            r8.<init>(r9)
            goto L_0x0175
        L_0x0194:
            boolean r8 = r1 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r8 == 0) goto L_0x01a4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.g$b r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.g$b
            r8.<init>(r1, r0, r3)
            r9 = 3
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r0 = r0.o0000OO
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r0, r3, r3, r8, r9)
            goto L_0x01b0
        L_0x01a4:
            boolean r8 = r1 instanceof com.moloco.sdk.internal.OooOO0O
            if (r8 == 0) goto L_0x01b1
            com.moloco.sdk.internal.OooOO0O r1 = (com.moloco.sdk.internal.OooOO0O) r1
            java.lang.Object r8 = r1.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0Oo r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.C6927OooO0Oo) r8
            boolean r2 = r8.HISPj7KHQ7
        L_0x01b0:
            return r2
        L_0x01b1:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.C6932OooOOOo.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }
}
