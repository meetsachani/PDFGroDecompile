package com.facebook.internal;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.FacebookDialogException;
import com.five_corp.ad.internal.n;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00ooOO.C3375BsUTWEAMAI;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0oO.Wja3o2vx62;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import zendesk.support.guide.ViewArticleActivity;

/* renamed from: com.facebook.internal.OooOOoo  reason: case insensitive filesystem */
public final class C3571OooOOoo extends WebViewClient {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C3571OooOOoo(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public void onPageFinished(WebView webView, String str) {
        ProgressDialog access$getSpinner$p;
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(webView, "view");
                C8255OooO0o0.OooOOO0(str, "url");
                super.onPageFinished(webView, str);
                WebDialog webDialog = (WebDialog) this.Wja3o2vx62;
                if (!webDialog.isDetached && (access$getSpinner$p = webDialog.spinner) != null) {
                    access$getSpinner$p.dismiss();
                }
                FrameLayout access$getContentFrameLayout$p = webDialog.contentFrameLayout;
                if (access$getContentFrameLayout$p != null) {
                    access$getContentFrameLayout$p.setBackgroundColor(0);
                }
                WebView Wja3o2vx622 = webDialog.Wja3o2vx62();
                if (Wja3o2vx622 != null) {
                    Wja3o2vx622.setVisibility(0);
                }
                ImageView access$getCrossImageView$p = webDialog.crossImageView;
                if (access$getCrossImageView$p != null) {
                    access$getCrossImageView$p.setVisibility(0);
                }
                webDialog.isPageFinished = true;
                return;
            default:
                super.onPageFinished(webView, str);
                return;
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ProgressDialog access$getSpinner$p;
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(webView, "view");
                C8255OooO0o0.OooOOO0(str, "url");
                Utility.logd("FacebookSDK.WebDialog", "Webview loading URL: ".concat(str));
                super.onPageStarted(webView, str, bitmap);
                WebDialog webDialog = (WebDialog) this.Wja3o2vx62;
                if (!webDialog.isDetached && (access$getSpinner$p = webDialog.spinner) != null) {
                    access$getSpinner$p.show();
                    return;
                }
                return;
            default:
                super.onPageStarted(webView, str, bitmap);
                return;
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(webView, "view");
                C8255OooO0o0.OooOOO0(str, "description");
                C8255OooO0o0.OooOOO0(str2, "failingUrl");
                super.onReceivedError(webView, i, str, str2);
                ((WebDialog) this.Wja3o2vx62).R7N8DF4OVS(new FacebookDialogException(str, i, str2));
                return;
            default:
                super.onReceivedError(webView, i, str, str2);
                return;
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(webView, "view");
                C8255OooO0o0.OooOOO0(sslErrorHandler, "handler");
                C8255OooO0o0.OooOOO0(sslError, "error");
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                sslErrorHandler.cancel();
                ((WebDialog) this.Wja3o2vx62).R7N8DF4OVS(new FacebookDialogException((String) null, -11, (String) null));
                return;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                return;
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.HISPj7KHQ7) {
            case 1:
                ((Wja3o2vx62) this.Wja3o2vx62).SJowARcXwM.a(new cWbN6pumKk(n.WEB_VIEW_HTML_PROMPT_VIEW_ON_RENDERER_PROCESS_GONE, "onRenderProcessGone, didCrash:" + renderProcessGoneDetail.didCrash() + ", rendererPriorityAtExit: " + renderProcessGoneDetail.rendererPriorityAtExit(), (Throwable) null));
                new Handler(Looper.getMainLooper()).post(new C3375BsUTWEAMAI(webView, 3));
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        String str2;
        InputStream inputStream;
        String str3;
        switch (this.HISPj7KHQ7) {
            case 2:
                ViewArticleActivity viewArticleActivity = (ViewArticleActivity) this.Wja3o2vx62;
                String eyd3OXAZgV = viewArticleActivity.o0000o0.eyd3OXAZgV();
                if (C7545DxDJysLV5r.eyd3OXAZgV(eyd3OXAZgV) || !str.startsWith(eyd3OXAZgV)) {
                    C7543eyd3OXAZgV.OyIbF7L6XB("ViewArticleActivity", C0810OooO0o.OooO0o("Will not intercept request because the url is not hosted by Zendesk", str), new Object[0]);
                    return super.shouldInterceptRequest(webView, str);
                }
                String str4 = null;
                try {
                    Response execute = viewArticleActivity.o0000oO0.newCall(new Request.Builder().url(str).build()).execute();
                    if (execute == null || !execute.isSuccessful() || execute.body() == null) {
                        str2 = null;
                        inputStream = null;
                        return new WebResourceResponse(str4, str2, inputStream);
                    }
                    inputStream = execute.body().byteStream();
                    try {
                        MediaType contentType = execute.body().contentType();
                        if (contentType != null) {
                            if (!C7545DxDJysLV5r.HISPj7KHQ7(contentType.type()) || !C7545DxDJysLV5r.HISPj7KHQ7(contentType.subtype())) {
                                str3 = null;
                            } else {
                                Locale locale = Locale.US;
                                str3 = contentType.type() + RemoteSettings.FORWARD_SLASH_STRING + contentType.subtype();
                            }
                            try {
                                Charset charset = contentType.charset();
                                if (charset != null) {
                                    str4 = charset.name();
                                }
                            } catch (Exception e) {
                                e = e;
                                C7543eyd3OXAZgV.eyd3OXAZgV("ViewArticleActivity", "Exception encountered when trying to intercept request", e, new Object[0]);
                                str2 = str4;
                                str4 = str3;
                                return new WebResourceResponse(str4, str2, inputStream);
                            }
                            str2 = str4;
                            str4 = str3;
                            return new WebResourceResponse(str4, str2, inputStream);
                        }
                        str2 = null;
                        return new WebResourceResponse(str4, str2, inputStream);
                    } catch (Exception e2) {
                        e = e2;
                        str3 = null;
                        C7543eyd3OXAZgV.eyd3OXAZgV("ViewArticleActivity", "Exception encountered when trying to intercept request", e, new Object[0]);
                        str2 = str4;
                        str4 = str3;
                        return new WebResourceResponse(str4, str2, inputStream);
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStream = null;
                    str3 = null;
                    C7543eyd3OXAZgV.eyd3OXAZgV("ViewArticleActivity", "Exception encountered when trying to intercept request", e, new Object[0]);
                    str2 = str4;
                    str4 = str3;
                    return new WebResourceResponse(str4, str2, inputStream);
                }
            default:
                return super.shouldInterceptRequest(webView, str);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r7, java.lang.String r8) {
        /*
            r6 = this;
            int r0 = r6.HISPj7KHQ7
            switch(r0) {
                case 0: goto L_0x0050;
                case 1: goto L_0x0005;
                case 2: goto L_0x000a;
                default: goto L_0x0005;
            }
        L_0x0005:
            boolean r7 = super.shouldOverrideUrlLoading(r7, r8)
            return r7
        L_0x000a:
            java.lang.Object r0 = r6.Wja3o2vx62
            zendesk.support.guide.ViewArticleActivity r0 = (zendesk.support.guide.ViewArticleActivity) r0
            oOOO0O0O.oOOOOooO.o00000O r1 = r0.o0000o0O
            zendesk.support.guide.ArticleUiConfig r0 = r0.config
            android.content.Context r2 = r7.getContext()
            boolean r0 = r1.HISPj7KHQ7(r8, r0, r2)
            r1 = 1
            if (r0 == 0) goto L_0x0020
            goto L_0x004f
        L_0x0020:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.VIEW"
            android.net.Uri r3 = android.net.Uri.parse(r8)
            r0.<init>(r2, r3)
            android.content.Context r2 = r7.getContext()
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.content.ComponentName r2 = r0.resolveActivity(r2)
            if (r2 == 0) goto L_0x0041
            android.content.Context r7 = r7.getContext()
            r7.startActivity(r0)
            goto L_0x004f
        L_0x0041:
            java.lang.String r7 = "No browser available to open url: "
            java.lang.String r7 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r7, r8)
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            java.lang.String r0 = "ViewArticleActivity"
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.Wja3o2vx62(r0, r7, r8)
        L_0x004f:
            return r1
        L_0x0050:
            java.lang.String r0 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r7 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r7)
            java.lang.String r7 = "Redirect URL: "
            java.lang.String r7 = r7.concat(r8)
            java.lang.String r0 = "FacebookSDK.WebDialog"
            com.facebook.internal.Utility.logd((java.lang.String) r0, (java.lang.String) r7)
            android.net.Uri r7 = android.net.Uri.parse(r8)
            java.lang.String r0 = r7.getPath()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x007f
            java.lang.String r0 = "^/(v\\d+\\.\\d+/)??dialog/.*"
            java.lang.String r7 = r7.getPath()
            boolean r7 = java.util.regex.Pattern.matches(r0, r7)
            if (r7 == 0) goto L_0x007f
            r7 = r1
            goto L_0x0080
        L_0x007f:
            r7 = r2
        L_0x0080:
            java.lang.Object r0 = r6.Wja3o2vx62
            com.facebook.internal.WebDialog r0 = (com.facebook.internal.WebDialog) r0
            java.lang.String r3 = r0.expectedRedirectUrl
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r8, r3, r2)
            if (r3 == 0) goto L_0x0109
            android.os.Bundle r7 = r0.parseResponseUri(r8)
            java.lang.String r8 = "error"
            java.lang.String r8 = r7.getString(r8)
            if (r8 != 0) goto L_0x00a0
            java.lang.String r8 = "error_type"
            java.lang.String r8 = r7.getString(r8)
        L_0x00a0:
            java.lang.String r2 = "error_msg"
            java.lang.String r2 = r7.getString(r2)
            if (r2 != 0) goto L_0x00ae
            java.lang.String r2 = "error_message"
            java.lang.String r2 = r7.getString(r2)
        L_0x00ae:
            if (r2 != 0) goto L_0x00b6
            java.lang.String r2 = "error_description"
            java.lang.String r2 = r7.getString(r2)
        L_0x00b6:
            java.lang.String r3 = "error_code"
            java.lang.String r3 = r7.getString(r3)
            r4 = -1
            if (r3 == 0) goto L_0x00ca
            boolean r5 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r3)
            if (r5 != 0) goto L_0x00ca
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x00ca }
            goto L_0x00cb
        L_0x00ca:
            r3 = r4
        L_0x00cb:
            boolean r5 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r8)
            if (r5 == 0) goto L_0x00dd
            boolean r5 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r2)
            if (r5 == 0) goto L_0x00dd
            if (r3 != r4) goto L_0x00dd
            r0.cWbN6pumKk(r7)
            goto L_0x0134
        L_0x00dd:
            if (r8 == 0) goto L_0x00f3
            java.lang.String r7 = "access_denied"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x00ef
            java.lang.String r7 = "OAuthAccessDeniedException"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x00f3
        L_0x00ef:
            r0.cancel()
            goto L_0x0134
        L_0x00f3:
            r7 = 4201(0x1069, float:5.887E-42)
            if (r3 != r7) goto L_0x00fb
            r0.cancel()
            goto L_0x0134
        L_0x00fb:
            com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
            r7.<init>(r3, r8, r2)
            com.facebook.FacebookServiceException r8 = new com.facebook.FacebookServiceException
            r8.<init>(r7, r2)
            r0.R7N8DF4OVS(r8)
            goto L_0x0134
        L_0x0109:
            java.lang.String r3 = "fbconnect://cancel"
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r8, r3, r2)
            if (r3 == 0) goto L_0x0115
            r0.cancel()
            goto L_0x0134
        L_0x0115:
            if (r7 != 0) goto L_0x0133
            java.lang.String r7 = "touch"
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r8, r7, r2)
            if (r7 == 0) goto L_0x0120
            goto L_0x0133
        L_0x0120:
            android.content.Context r7 = r0.getContext()     // Catch:{ ActivityNotFoundException -> 0x0133 }
            android.content.Intent r0 = new android.content.Intent     // Catch:{ ActivityNotFoundException -> 0x0133 }
            java.lang.String r3 = "android.intent.action.VIEW"
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch:{ ActivityNotFoundException -> 0x0133 }
            r0.<init>(r3, r8)     // Catch:{ ActivityNotFoundException -> 0x0133 }
            r7.startActivity(r0)     // Catch:{ ActivityNotFoundException -> 0x0133 }
            goto L_0x0134
        L_0x0133:
            r1 = r2
        L_0x0134:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.C3571OooOOoo.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }
}
