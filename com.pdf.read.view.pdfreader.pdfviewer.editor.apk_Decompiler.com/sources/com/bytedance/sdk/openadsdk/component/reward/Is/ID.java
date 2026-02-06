package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.VH.vDE;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.PLq.Eq;
import com.bytedance.sdk.openadsdk.core.PLq.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.bTR;
import com.bytedance.sdk.openadsdk.eAq.VH;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class ID implements VH {
    private volatile boolean Da;
    private ImageView EM;
    private rJU Eq;
    private final Activity Is;
    private final Is VH;
    private final AtomicBoolean bTR = new AtomicBoolean(false);
    private boolean eV;
    private int nO;
    private bTR rJU;
    /* access modifiers changed from: private */
    public final feP vDE;

    public ID(Is is) {
        this.VH = is;
        this.vDE = is.vDE;
        this.Is = is.Vf;
    }

    private void EM() {
        this.Eq.eV();
        Is(this.Eq);
        this.Eq.setDisplayZoomControls(false);
        this.Eq.setWebChromeClient(new WebChromeClient() {
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (i == 100) {
                    ID.this.Eq();
                }
            }
        });
        this.Eq.setWebViewClient(new rJU.Is() {
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                ID.this.Eq();
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    ID.this.Is(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (ID.this.Is(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    /* access modifiers changed from: private */
    public void Eq() {
        Is(Integer.MAX_VALUE, (String) null);
    }

    public void vDE() {
        DeviceUtils.AudioInfoReceiver.vDE((VH) this);
        rJU rju = this.Eq;
        if (rju != null) {
            JB.Is(rju.getWebView());
        }
    }

    public void Is() {
        DeviceUtils.AudioInfoReceiver.Is((VH) this);
        this.nO = DeviceUtils.bTR();
        if (this.vDE.LCB() != null) {
            this.rJU = new bTR("VAST_END_CARD", this.vDE.LCB()) {
            };
            Eq Eq2 = this.vDE.LCB().Eq();
            if (Eq2 != null) {
                String eV2 = Eq2.eV();
                if (!TextUtils.isEmpty(eV2)) {
                    this.eV = true;
                    this.EM = (ImageView) this.VH.Ayh.findViewById(YWK.Da);
                    Is(Eq2.vDE(), Eq2.Eq());
                    EM.Is(eV2).Is(Eq2.vDE()).vDE(Eq2.Eq()).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).Eq(1).Is((com.bytedance.sdk.component.eV.YWK) new vDE(this.vDE, eV2, new Is(this.EM, eV2, this, this.bTR)));
                    return;
                }
                rJU rju = (rJU) this.VH.Ayh.findViewById(YWK.VH);
                this.Eq = rju;
                if (rju != null) {
                    EM();
                    String EM2 = Eq2.EM();
                    if (EM2 != null) {
                        this.eV = true;
                        if (EM2.startsWith("http")) {
                            this.Eq.a_(EM2);
                            return;
                        }
                        String Is2 = eV.Is(EM2);
                        String str = TextUtils.isEmpty(Is2) ? EM2 : Is2;
                        this.Eq.setDefaultTextEncodingName("UTF -8");
                        this.Eq.Is((String) null, str, "text/html", C.UTF8_NAME, (String) null);
                    }
                }
            }
        }
    }

    public void vDE(int i) {
        int i2 = this.nO;
        if (i2 == 0 && i > 0) {
            this.vDE.LCB().Is().VH(this.VH.iEF.eAq());
        } else if (i2 > 0 && i == 0) {
            this.vDE.LCB().Is().Da(this.VH.iEF.eAq());
        }
        this.nO = i;
    }

    public static class Is implements com.bytedance.sdk.component.eV.YWK {
        private final AtomicBoolean EM;
        private final WeakReference<ID> Eq;
        private final WeakReference<ImageView> Is;
        private final String vDE;

        public Is(ImageView imageView, String str, ID id, AtomicBoolean atomicBoolean) {
            this.Is = new WeakReference<>(imageView);
            this.vDE = str;
            this.Eq = new WeakReference<>(id);
            this.EM = atomicBoolean;
        }

        public void Is(PLq pLq) {
            ID id;
            ImageView imageView = this.Is.get();
            if (imageView != null && (id = this.Eq.get()) != null && pLq != null) {
                Object vDE2 = pLq.vDE();
                if (vDE2 == null) {
                    id.Is(-1, this.vDE);
                    return;
                }
                if (vDE2 instanceof Bitmap) {
                    imageView.setImageBitmap((Bitmap) vDE2);
                } else if (vDE2 instanceof Drawable) {
                    if (vDE2 instanceof AnimatedImageDrawable) {
                        ((AnimatedImageDrawable) vDE2).start();
                    }
                    imageView.setImageDrawable((Drawable) vDE2);
                }
                this.EM.set(true);
                id.Eq();
            }
        }

        public void Is(int i, String str, @Nullable Throwable th) {
            ID id;
            ImageView imageView = this.Is.get();
            if (imageView != null && (id = this.Eq.get()) != null) {
                imageView.setVisibility(8);
                id.Is(-2, this.vDE);
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(int i, String str) {
        String str2;
        if (!this.Da) {
            this.Da = true;
            if (this.vDE.LCB() != null) {
                str2 = this.vDE.LCB().PLq();
            } else {
                str2 = "";
            }
            final String str3 = str2;
            if (i == Integer.MAX_VALUE) {
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.vDE, str3, "load_vast_endcard_success", (JSONObject) null);
                return;
            }
            final int i2 = i;
            final String str4 = str;
            com.bytedance.sdk.openadsdk.EM.Eq.Is((Da) new Da("load_vast_endcard_fail") {
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i2);
                        jSONObject.put("error_code", i2);
                        String str = str4;
                        if (str != null) {
                            jSONObject.put("url", str);
                        }
                        com.bytedance.sdk.openadsdk.EM.Eq.vDE(ID.this.vDE, str3, "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void Is(rJU rju) {
        rju.setVerticalScrollBarEnabled(false);
        rju.setHorizontalScrollBarEnabled(false);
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
    }

    /* access modifiers changed from: private */
    public boolean Is(String str) {
        feP fep;
        if (str == null || (fep = this.vDE) == null || fep.LCB() == null || this.rJU == null) {
            return false;
        }
        this.vDE.LCB().bTR(str);
        this.rJU.onClick(this.Eq);
        return true;
    }

    private void Is(int i, int i2) {
        if (i != 0 && i2 != 0 && this.EM != null) {
            int Eq2 = Ayh.Eq((Context) this.Is);
            int eV2 = Ayh.eV((Context) this.Is);
            float f = ((float) i) / ((float) i2);
            float f2 = (float) Eq2;
            if (f <= f2 / ((float) eV2)) {
                Eq2 = (int) Math.ceil((double) (f2 * f));
            } else {
                eV2 = (int) Math.ceil((double) (f2 / f));
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.EM.getLayoutParams();
            layoutParams.width = Eq2;
            layoutParams.height = eV2;
            layoutParams.gravity = 17;
            this.EM.setLayoutParams(layoutParams);
            this.EM.setOnClickListener(this.rJU);
            this.EM.setOnTouchListener(this.rJU);
        }
    }

    public boolean Is(YWK ywk) {
        Eq Eq2;
        if (!this.eV) {
            return false;
        }
        if (this.EM == null || !this.bTR.get()) {
            rJU rju = this.Eq;
            if (rju != null) {
                rju.setVisibility(0);
                if (this.Eq.getWebView() != null) {
                    this.Eq.getWebView().setOnTouchListener(this.rJU);
                }
            }
        } else {
            this.EM.setVisibility(0);
        }
        feP fep = this.vDE;
        if (fep == null || fep.LCB() == null || (Eq2 = this.vDE.LCB().Eq()) == null) {
            return true;
        }
        Eq2.vDE(ywk != null ? ywk.eAq() : -1);
        return true;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.eV eVVar) {
        bTR btr = this.rJU;
        if (btr != null) {
            btr.Is(eVVar);
        }
    }
}
