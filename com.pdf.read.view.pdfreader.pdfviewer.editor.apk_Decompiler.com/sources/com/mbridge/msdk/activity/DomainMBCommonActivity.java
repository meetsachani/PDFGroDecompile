package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;
import com.mbridge.msdk.out.NativeListener;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class DomainMBCommonActivity extends Activity {
    String a = "";

    /* renamed from: b  reason: collision with root package name */
    private final BrowserView.e f5395b = new a();
    protected BrowserView browserView;
    private CampaignEx c;

    public class a implements BrowserView.e {
        public a() {
        }

        public void a(WebView webView, int i, String str, String str2) {
        }

        public boolean b(WebView webView, String str) {
            o0.b("MBCommonActivity", "shouldOverrideUrlLoading  " + str);
            if (s0.a.b(str) && s0.a.a(DomainMBCommonActivity.this, str, (NativeListener.NativeTrackingListener) null)) {
                DomainMBCommonActivity.this.finish();
            }
            return DomainMBCommonActivity.this.a(webView, str);
        }

        public void c(WebView webView, String str) {
        }

        public void a() {
            DomainMBCommonActivity.this.finish();
        }

        public void a(WebView webView, String str, Bitmap bitmap) {
            C5436HISPj7KHQ7.OooOOo("onPageStarted  ", str, "MBCommonActivity");
        }

        public void a(WebView webView, String str) {
            C5436HISPj7KHQ7.OooOOo("onPageFinished  ", str, "MBCommonActivity");
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            o0.b("MBCommonActivity", th.getMessage());
        }
        if (c.m().d() == null) {
            c.m().b(getApplicationContext());
        }
        c.m().a((Context) this);
        a();
    }

    private void a() {
        String stringExtra = getIntent().getStringExtra("url");
        this.a = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.c = (CampaignEx) getIntent().getSerializableExtra("mvcommon");
            if (b.a.containsKey(this.a)) {
                BrowserView browserView2 = b.a.get(this.a);
                this.browserView = browserView2;
                if (browserView2 != null) {
                    browserView2.setListener(this.f5395b);
                }
            } else {
                BrowserView browserView3 = new BrowserView((Context) this, this.c);
                this.browserView = browserView3;
                browserView3.setListener(this.f5395b);
                this.browserView.loadUrl(this.a);
            }
            BrowserView browserView4 = this.browserView;
            if (browserView4 != null) {
                c1.a((View) browserView4);
                setContentView(this.browserView);
                return;
            }
            return;
        }
        Toast.makeText(this, "Error: no data", 0).show();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00db A[Catch:{ all -> 0x0073, all -> 0x0042 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00e4 A[Catch:{ all -> 0x0073, all -> 0x0042 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(android.webkit.WebView r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "intent"
            java.lang.String r1 = "https"
            java.lang.String r2 = "http"
            java.lang.String r3 = "MBCommonActivity"
            r4 = 0
            boolean r5 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x0042 }
            if (r5 == 0) goto L_0x0010
            return r4
        L_0x0010:
            android.net.Uri r5 = android.net.Uri.parse(r11)     // Catch:{ all -> 0x0042 }
            java.lang.String r6 = r5.getScheme()     // Catch:{ all -> 0x0042 }
            boolean r6 = r6.equals(r2)     // Catch:{ all -> 0x0042 }
            if (r6 != 0) goto L_0x00fa
            java.lang.String r6 = r5.getScheme()     // Catch:{ all -> 0x0042 }
            boolean r6 = r6.equals(r1)     // Catch:{ all -> 0x0042 }
            if (r6 == 0) goto L_0x002a
            goto L_0x00fa
        L_0x002a:
            java.lang.String r6 = r5.getScheme()     // Catch:{ all -> 0x0042 }
            boolean r6 = r6.equals(r0)     // Catch:{ all -> 0x0042 }
            java.lang.String r7 = "android-app"
            r8 = 1
            if (r6 != 0) goto L_0x0045
            java.lang.String r6 = r5.getScheme()     // Catch:{ all -> 0x0042 }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r6 == 0) goto L_0x00d5
            goto L_0x0045
        L_0x0042:
            r10 = move-exception
            goto L_0x00fb
        L_0x0045:
            java.lang.String r6 = r5.getScheme()     // Catch:{ all -> 0x0042 }
            boolean r0 = r6.equals(r0)     // Catch:{ all -> 0x0042 }
            r6 = 0
            if (r0 == 0) goto L_0x0055
            android.content.Intent r0 = android.content.Intent.parseUri(r11, r8)     // Catch:{ all -> 0x0042 }
            goto L_0x0066
        L_0x0055:
            java.lang.String r0 = r5.getScheme()     // Catch:{ all -> 0x0042 }
            boolean r0 = r0.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0065
            r0 = 2
            android.content.Intent r0 = android.content.Intent.parseUri(r11, r0)     // Catch:{ all -> 0x0042 }
            goto L_0x0066
        L_0x0065:
            r0 = r6
        L_0x0066:
            if (r0 == 0) goto L_0x006e
            r0.setComponent(r6)     // Catch:{ all -> 0x0042 }
            r0.setSelector(r6)     // Catch:{ all -> 0x0042 }
        L_0x006e:
            if (r0 != 0) goto L_0x0075
            java.lang.String r5 = ""
            goto L_0x0079
        L_0x0073:
            r5 = move-exception
            goto L_0x0097
        L_0x0075:
            java.lang.String r5 = r0.getPackage()     // Catch:{ all -> 0x0073 }
        L_0x0079:
            boolean r7 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0073 }
            if (r7 != 0) goto L_0x009e
            android.content.pm.PackageManager r7 = r9.getPackageManager()     // Catch:{ all -> 0x0073 }
            android.content.Intent r5 = r7.getLaunchIntentForPackage(r5)     // Catch:{ all -> 0x0073 }
            if (r5 == 0) goto L_0x009e
            if (r0 == 0) goto L_0x0090
            r5 = 268435456(0x10000000, float:2.5243549E-29)
            r0.setFlags(r5)     // Catch:{ all -> 0x0073 }
        L_0x0090:
            r9.startActivityForResult(r0, r4)     // Catch:{ all -> 0x0073 }
            r9.finish()     // Catch:{ all -> 0x0073 }
            return r8
        L_0x0097:
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x0042 }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r5)     // Catch:{ all -> 0x0042 }
        L_0x009e:
            if (r0 == 0) goto L_0x00a9
            java.lang.String r5 = "browser_fallback_url"
            java.lang.String r6 = r0.getStringExtra(r5)     // Catch:{ all -> 0x00a7 }
            goto L_0x00a9
        L_0x00a7:
            r10 = move-exception
            goto L_0x00ce
        L_0x00a9:
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x00a7 }
            if (r0 != 0) goto L_0x00d5
            android.net.Uri r0 = android.net.Uri.parse(r11)     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = r0.getScheme()     // Catch:{ all -> 0x00a7 }
            boolean r5 = r5.equals(r2)     // Catch:{ all -> 0x00a7 }
            if (r5 != 0) goto L_0x00ca
            java.lang.String r0 = r0.getScheme()     // Catch:{ all -> 0x00a7 }
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x00a7 }
            if (r0 == 0) goto L_0x00c8
            goto L_0x00ca
        L_0x00c8:
            r11 = r6
            goto L_0x00d5
        L_0x00ca:
            r10.loadUrl(r6)     // Catch:{ all -> 0x00a7 }
            return r4
        L_0x00ce:
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x0042 }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r10)     // Catch:{ all -> 0x0042 }
        L_0x00d5:
            boolean r10 = com.mbridge.msdk.click.c.d(r9, r11)     // Catch:{ all -> 0x0042 }
            if (r10 == 0) goto L_0x00e4
            java.lang.String r10 = "openDeepLink"
            com.mbridge.msdk.foundation.tools.o0.b(r3, r10)     // Catch:{ all -> 0x0042 }
            r9.finish()     // Catch:{ all -> 0x0042 }
            return r8
        L_0x00e4:
            boolean r10 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x0042 }
            if (r10 != 0) goto L_0x00fa
            boolean r10 = r11.startsWith(r2)     // Catch:{ all -> 0x0042 }
            if (r10 != 0) goto L_0x00f6
            boolean r10 = r11.startsWith(r1)     // Catch:{ all -> 0x0042 }
            if (r10 == 0) goto L_0x00f7
        L_0x00f6:
            r4 = r8
        L_0x00f7:
            r10 = r4 ^ 1
            return r10
        L_0x00fa:
            return r4
        L_0x00fb:
            java.lang.String r10 = r10.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.activity.DomainMBCommonActivity.a(android.webkit.WebView, java.lang.String):boolean");
    }
}
