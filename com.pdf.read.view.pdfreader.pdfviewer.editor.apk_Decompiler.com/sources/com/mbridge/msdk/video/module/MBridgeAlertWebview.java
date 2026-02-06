package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.videocommon.download.d;
import com.mbridge.msdk.videocommon.download.f;
import com.mbridge.msdk.videocommon.setting.b;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class MBridgeAlertWebview extends MBridgeH5EndCardView {
    /* access modifiers changed from: private */
    public String P;

    public MBridgeAlertWebview(Context context) {
        super(context);
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    public String getURL() {
        if (TextUtils.isEmpty(this.unitId)) {
            return "";
        }
        String c = b.b().a(c.m().b(), this.unitId, false).c();
        this.P = c;
        return !TextUtils.isEmpty(c) ? d.a().a(this.P) : "";
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        String url = getURL();
        if (!this.e || this.f6106b == null || TextUtils.isEmpty(url)) {
            this.notifyListener.a(101, "");
            return;
        }
        com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(this.f6106b);
        aVar.a(this.f6106b.getAppName());
        this.p.setDownloadListener(aVar);
        this.p.setCampaignId(this.f6106b.getId());
        setCloseVisible(8);
        this.p.setApiManagerJSFactory(bVar);
        this.p.setWebViewListener(new a());
        setHtmlSource(f.a().a(url));
        this.t = false;
        if (TextUtils.isEmpty(this.s)) {
            C5436HISPj7KHQ7.OooO("load url:", url, MBridgeBaseView.TAG);
            this.p.loadUrl(url);
        } else {
            o0.a(MBridgeBaseView.TAG, "load html...");
            this.p.loadDataWithBaseURL(url, this.s, "text/html", C.UTF8_NAME, (String) null);
        }
        this.p.setBackgroundColor(0);
        setBackgroundColor(0);
    }

    public void webviewshow() {
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(0);
        }
        super.webviewshow();
        j.a(this.a, this.f6106b, this.P, this.unitId, 2, 1);
    }

    public MBridgeAlertWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public a() {
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            o0.b("MBridgeAlertWebview", "finish+" + str);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            o0.b("MBridgeAlertWebview", "onReceivedError");
            if (!MBridgeAlertWebview.this.u) {
                C5436HISPj7KHQ7.OooO("onReceivedError,url:", str2, MBridgeBaseView.TAG);
                MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
                j.a(mBridgeAlertWebview.a, mBridgeAlertWebview.f6106b, mBridgeAlertWebview.P, MBridgeAlertWebview.this.unitId, 2, str, 1);
                MBridgeAlertWebview.this.u = true;
            }
        }

        public void a(WebView webView, int i) {
            String str;
            super.a(webView, i);
            o0.b("MBridgeAlertWebview", "readyState  :  " + i);
            MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
            if (!mBridgeAlertWebview.u) {
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                mBridgeAlertWebview.t = z;
                if (z) {
                    str = C2371HISPj7KHQ7.cWbN6pumKk(i, "readyState state is ");
                } else {
                    str = "";
                }
                String str2 = str;
                MBridgeAlertWebview mBridgeAlertWebview2 = MBridgeAlertWebview.this;
                j.a(mBridgeAlertWebview2.a, mBridgeAlertWebview2.f6106b, mBridgeAlertWebview2.P, MBridgeAlertWebview.this.unitId, i, str2, 1);
            }
        }
    }
}
