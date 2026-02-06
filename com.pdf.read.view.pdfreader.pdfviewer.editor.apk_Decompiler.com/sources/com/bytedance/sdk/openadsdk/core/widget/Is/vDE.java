package com.bytedance.sdk.openadsdk.core.widget.Is;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.adexpress.eV.eV;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.utils.Dv;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class vDE implements Is {
    /* access modifiers changed from: private */
    public final MessageQueue EM;
    /* access modifiers changed from: private */
    public final AtomicInteger Eq;
    vW Is;
    /* access modifiers changed from: private */
    public final boolean eV;
    private rJU vDE;

    public vDE(int i, boolean z, MessageQueue messageQueue) {
        this.Eq = new AtomicInteger(i);
        this.eV = z;
        this.EM = messageQueue;
    }

    private void Is(rJU rju) {
        if (rju != null && rju.getWebView() != null) {
            try {
                Eq.Is(uQ.Is()).Is(false).Is(rju.getWebView());
                rju.setVerticalScrollBarEnabled(false);
                rju.setHorizontalScrollBarEnabled(false);
                Eq.Is(rju);
                rju.Bm();
                rju.setUserAgentString(Dv.Is(rju.getWebView(), (int) BuildConfig.VERSION_CODE));
                rju.setMixedContentMode(0);
                rju.setJavaScriptEnabled(true);
                rju.setJavaScriptCanOpenWindowsAutomatically(true);
                rju.setDomStorageEnabled(true);
                rju.setDatabaseEnabled(true);
                rju.setCacheMode(-1);
                rju.setAllowFileAccess(false);
                rju.setSupportZoom(true);
                rju.setBuiltInZoomControls(true);
                rju.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
                rju.setUseWideViewPort(true);
            } catch (Throwable th) {
                ySz.Eq("WebViewPool", th.toString());
            }
        }
    }

    public void vDE() {
        if (this.Eq.get() > 0) {
            Objects.toString(this.Eq);
            String EM2 = com.bytedance.sdk.component.adexpress.Is.vDE.vDE.EM((String) null);
            if (this.eV) {
                String EM3 = com.bytedance.sdk.component.adexpress.Is.vDE.vDE.EM("v3");
                if (EM2 == null || !EM2.equals(EM3)) {
                    EM2 = EM3;
                } else {
                    return;
                }
            }
            if (!TextUtils.isEmpty(EM2)) {
                try {
                    rJU rju = new rJU(new MutableContextWrapper(uQ.Is()));
                    this.vDE = rju;
                    if (rju.getWebView() != null) {
                        this.vDE.setWebViewClient(new WebViewClient() {
                            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                                return true;
                            }
                        });
                        Is(this.vDE);
                        Uri build = Uri.parse(EM2).buildUpon().appendQueryParameter("isPreLoad", "1").build();
                        vW vWVar = new vW(this.vDE.getContext());
                        this.Is = vWVar;
                        vWVar.vDE(this.vDE).Is((Is) this).Is(this.vDE);
                        eV.Is().Is(this.vDE, (com.bytedance.sdk.component.adexpress.eV.vDE) this.Is);
                        this.vDE.a_(build.toString());
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void Is() {
        MessageQueue messageQueue;
        if (this.eV) {
            eV.Is().vDE(this.vDE);
        } else {
            eV.Is().Eq(this.vDE);
        }
        try {
            this.Eq.get();
            this.Eq.decrementAndGet();
            if (this.Eq.get() > 0 && (messageQueue = this.EM) != null) {
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() {
                    public boolean queueIdle() {
                        new vDE(vDE.this.Eq.get(), vDE.this.eV, vDE.this.EM).vDE();
                        return false;
                    }
                });
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
