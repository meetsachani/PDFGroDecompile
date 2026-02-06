package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.openadsdk.core.Da.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class eV extends rJU implements Eq.C0072Eq {
    private vDE Bm;
    /* access modifiers changed from: private */
    public iEF Da;
    protected boolean EM = false;
    /* access modifiers changed from: private */
    public String PLq;
    private Eq VH;
    private long YWK;
    AtomicBoolean bTR = new AtomicBoolean(false);
    private int eAq = 0;
    protected boolean eV = false;
    /* access modifiers changed from: private */
    public feP nO;
    AtomicBoolean rJU = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public int sWS;
    /* access modifiers changed from: private */
    public List<String> vZ;

    public static class Is extends rJU.Is {
        public static final Set<String> Is = new HashSet<String>() {
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };
        Eq.C0072Eq vDE;

        public Is(Eq.C0072Eq eq) {
            this.vDE = eq;
        }

        private void Is(String str) {
            int lastIndexOf;
            Eq.C0072Eq eq;
            if (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf(".")) > 0) {
                if (Is.contains(str.substring(lastIndexOf).toLowerCase()) && (eq = this.vDE) != null) {
                    eq.vDE(str);
                }
            }
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            Eq.C0072Eq eq = this.vDE;
            if (eq != null) {
                eq.Is();
            }
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest != null && webResourceResponse != null && webResourceRequest.getUrl() != null) {
                if (webResourceRequest.isForMainFrame()) {
                    Is(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
                }
                Is(webResourceRequest.getUrl().toString());
            }
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.vDE.Is(str);
            return true;
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                Is(webResourceRequest.getUrl().toString());
            }
        }

        private void Is(String str, int i, String str2) {
            Eq.C0072Eq eq = this.vDE;
            if (eq != null) {
                eq.Is(106, i);
            }
        }
    }

    public interface vDE {
        View Is();

        void Is(int i, int i2);

        void Is(View view, int i);

        void k_();

        View vDE();
    }

    public eV(Context context) {
        super(context);
    }

    private void feP() {
        if (this.vZ == null) {
            com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.nO, this.PLq, "dsp_html_success_url", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.EM.Eq.Is((Da) new Da("dsp_html_error_url") {
                public void run() {
                    try {
                        if (eV.this.vZ != null && eV.this.bTR.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            for (String put : eV.this.vZ) {
                                jSONArray.put(put);
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.EM.Eq.vDE(eV.this.nO, eV.this.PLq, "dsp_html_error_url", jSONObject);
                            List unused = eV.this.vZ = null;
                        }
                    } catch (Exception unused2) {
                    }
                }
            });
        }
    }

    public void Dv() {
        vDE vde = this.Bm;
        if (vde != null) {
            vde.k_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.YWK);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.nO, this.PLq, "render_html_success", jSONObject);
    }

    public void YWK() {
        this.VH.vDE();
        super.YWK();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.EM) {
            this.VH.Is(getWebView());
        }
    }

    public void onDetachedFromWindow() {
        this.VH.Is();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", (double) (((float) this.sWS) / 100.0f));
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.nO, this.PLq, "load_rate", jSONObject);
    }

    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        this.eV = z;
        this.VH.Is(z);
    }

    public void ySz() {
        this.rJU.set(false);
        String wY = this.nO.wY();
        if (!TextUtils.isEmpty(wY)) {
            String Is2 = com.bytedance.sdk.openadsdk.core.PLq.eV.Is(wY);
            String str = TextUtils.isEmpty(Is2) ? wY : Is2;
            this.eAq = 0;
            Is((String) null, str, "text/html", C.UTF8_NAME, (String) null);
            this.YWK = SystemClock.elapsedRealtime();
        }
    }

    public void vDE(String str) {
        if (this.vZ == null) {
            this.vZ = new ArrayList();
        }
        this.vZ.add(str);
    }

    public void Is(feP fep, vDE vde, String str) {
        this.Bm = vde;
        this.nO = fep;
        this.PLq = str;
        this.VH = new Eq();
        this.Da = new iEF(getContext());
        setWebViewClient(new Is(this));
        setWebChromeClient(new WebChromeClient() {
            public void onProgressChanged(WebView webView, int i) {
                int unused = eV.this.sWS = i;
                super.onProgressChanged(webView, i);
                if (i >= 100) {
                    eV.this.Is();
                }
            }
        });
        VH.vDE().post(new Runnable() {
            public void run() {
                WebView webView = eV.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() {
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            eV.this.Da.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    public static class Eq {
        protected int Is = 0;
        private com.bytedance.sdk.openadsdk.core.PLq.rJU vDE = com.bytedance.sdk.openadsdk.core.PLq.rJU.Is();

        public void Is(WebView webView) {
            if (webView != null && this.Is == 0) {
                if (this.vDE == null) {
                    this.vDE = com.bytedance.sdk.openadsdk.core.PLq.rJU.Is();
                }
                this.vDE.Is(webView);
                this.vDE.vDE();
                this.Is = 1;
            }
        }

        public void vDE() {
            Is();
        }

        public void Is(boolean z) {
            com.bytedance.sdk.openadsdk.core.PLq.rJU rju;
            if (this.Is == 1 && z && (rju = this.vDE) != null) {
                rju.Eq();
                this.Is = 3;
            }
        }

        public void Is(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.PLq.rJU rju = this.vDE;
            if (rju != null) {
                rju.Is(view, friendlyObstructionPurpose);
            }
        }

        public void Is() {
            com.bytedance.sdk.openadsdk.core.PLq.rJU rju;
            int i = this.Is;
            if (!(i == 0 || i == 4 || (rju = this.vDE) == null)) {
                rju.EM();
            }
            this.Is = 4;
            this.vDE = null;
        }
    }

    public void Is(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.VH.Is(view, friendlyObstructionPurpose);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.lang.String r21) {
        /*
            r20 = this;
            r0 = r20
            boolean r1 = android.text.TextUtils.isEmpty(r21)
            if (r1 != 0) goto L_0x011d
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r0.nO
            if (r1 != 0) goto L_0x000e
            goto L_0x011d
        L_0x000e:
            com.bytedance.sdk.openadsdk.core.Da.iEF r1 = r0.Da
            boolean r1 = r1.vDE()
            if (r1 != 0) goto L_0x0017
            return
        L_0x0017:
            java.lang.String r1 = r0.PLq
            int r1 = com.bytedance.sdk.openadsdk.utils.sp.Is((java.lang.String) r1)
            boolean r2 = com.bytedance.sdk.component.utils.ID.Is((java.lang.String) r21)
            r10 = 0
            if (r2 != 0) goto L_0x003d
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r0.nO
            com.bytedance.sdk.openadsdk.core.model.PLq r2 = r2.iek()
            if (r2 == 0) goto L_0x0040
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r0.nO
            com.bytedance.sdk.openadsdk.core.model.PLq r2 = r2.iek()
            java.lang.String r2 = r2.Is()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x003d
            goto L_0x0040
        L_0x003d:
            r3 = r21
            goto L_0x0051
        L_0x0040:
            com.bytedance.sdk.openadsdk.core.model.PLq r2 = new com.bytedance.sdk.openadsdk.core.model.PLq
            r2.<init>()
            r3 = r21
            r2.Is((java.lang.String) r3)
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.nO
            r3.Is((com.bytedance.sdk.openadsdk.core.model.PLq) r2)
            r8 = r10
            goto L_0x0052
        L_0x0051:
            r8 = r3
        L_0x0052:
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r0.nO
            r11 = 1
            r2.Eq((boolean) r11)
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r0.nO
            if (r2 == 0) goto L_0x00aa
            com.bytedance.sdk.openadsdk.core.model.PLq r2 = r2.iek()
            if (r2 == 0) goto L_0x00aa
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r0.nO
            com.bytedance.sdk.openadsdk.core.model.PLq r2 = r2.iek()
            java.lang.String r2 = r2.Is()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x00aa
            android.content.Context r2 = r20.getContext()
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.nO
            java.lang.String r5 = r0.PLq
            r6 = 1
            r7 = 0
            r4 = r1
            boolean r2 = com.bytedance.sdk.openadsdk.core.Tf.Is((android.content.Context) r2, (com.bytedance.sdk.openadsdk.core.model.feP) r3, (int) r4, (java.lang.String) r5, (boolean) r6, (java.util.Map<java.lang.String, java.lang.Object>) r7)
            if (r2 != 0) goto L_0x00a8
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.nO
            com.bytedance.sdk.openadsdk.core.model.PLq r3 = r3.iek()
            java.lang.String r3 = r3.vDE()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x00a8
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.nO
            com.bytedance.sdk.openadsdk.core.model.PLq r3 = r3.iek()
            java.lang.String r3 = r3.vDE()
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r0.nO
            java.lang.String r5 = r0.PLq
            java.lang.String r6 = "open_fallback_url"
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r4, (java.lang.String) r5, (java.lang.String) r6, (java.util.Map<java.lang.String, java.lang.Object>) r10)
            r9 = r3
            goto L_0x00ac
        L_0x00a8:
            r9 = r8
            goto L_0x00ac
        L_0x00aa:
            r2 = 0
            goto L_0x00a8
        L_0x00ac:
            if (r2 != 0) goto L_0x00c5
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto L_0x00c4
            android.content.Context r2 = r20.getContext()
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.nO
            java.lang.String r7 = r0.PLq
            r8 = 1
            r5 = 0
            r6 = 0
            r4 = r1
            com.bytedance.sdk.openadsdk.core.Tf.Is((android.content.Context) r2, (com.bytedance.sdk.openadsdk.core.model.feP) r3, (int) r4, (com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd) r5, (com.bytedance.sdk.openadsdk.core.Eq.Is) r6, (java.lang.String) r7, (boolean) r8, (java.lang.String) r9)
            goto L_0x00c5
        L_0x00c4:
            return
        L_0x00c5:
            com.bytedance.sdk.openadsdk.core.Da.iEF r1 = r0.Da
            if (r1 == 0) goto L_0x0116
            com.bytedance.sdk.openadsdk.core.Da.eV$vDE r1 = r0.Bm
            r2 = 2
            if (r1 == 0) goto L_0x00e3
            android.view.View r10 = r1.Is()
            com.bytedance.sdk.openadsdk.core.Da.eV$vDE r1 = r0.Bm
            android.view.View r1 = r1.vDE()
            com.bytedance.sdk.openadsdk.core.Da.eV$vDE r3 = r0.Bm
            r3.Is((android.view.View) r0, (int) r2)
            r19 = r10
            r10 = r1
            r1 = r19
            goto L_0x00e4
        L_0x00e3:
            r1 = r10
        L_0x00e4:
            com.bytedance.sdk.openadsdk.core.Da.iEF r3 = r0.Da
            android.content.Context r4 = r20.getContext()
            com.bytedance.sdk.openadsdk.core.model.nO r14 = r3.Is(r4, r10, r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            java.lang.String r4 = "click_scence"
            r1.put(r4, r3)
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r0.nO
            java.lang.String r15 = r0.PLq
            com.bytedance.sdk.openadsdk.core.Da.iEF r3 = r0.Da
            boolean r3 = r3.vDE()
            if (r3 == 0) goto L_0x010b
            r18 = r11
            goto L_0x010d
        L_0x010b:
            r18 = r2
        L_0x010d:
            java.lang.String r12 = "click"
            r16 = 1
            r17 = r1
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r12, (com.bytedance.sdk.openadsdk.core.model.feP) r13, (com.bytedance.sdk.openadsdk.core.model.nO) r14, (java.lang.String) r15, (boolean) r16, (java.util.Map<java.lang.String, java.lang.Object>) r17, (int) r18)
        L_0x0116:
            com.bytedance.sdk.openadsdk.core.Da.iEF r1 = r0.Da
            if (r1 == 0) goto L_0x011d
            r1.Is()
        L_0x011d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.eV.Is(java.lang.String):void");
    }

    public void Is(int i, int i2) {
        vDE vde = this.Bm;
        if (vde != null) {
            vde.Is(i, i2);
        }
        this.eAq = i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i2);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.YWK);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.nO, this.PLq, "render_html_fail", jSONObject);
    }

    public void Is() {
        if (this.rJU.compareAndSet(false, true)) {
            this.EM = true;
            this.VH.Is(getWebView());
            this.VH.Is(this.eV);
            Dv();
            feP();
        }
    }
}
