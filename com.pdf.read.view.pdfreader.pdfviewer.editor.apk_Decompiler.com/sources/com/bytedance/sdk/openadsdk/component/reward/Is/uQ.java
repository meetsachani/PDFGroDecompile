package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.adexpress.EM.VH;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.EM.nO;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.common.vZ;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.bytedance.sdk.openadsdk.eAq.VH;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONException;
import org.json.JSONObject;

public class uQ implements VH {
    private boolean Ayh;
    private int Bm;
    protected eV Da;
    /* access modifiers changed from: private */
    public float DaZ;
    /* access modifiers changed from: private */
    public ILoader Dr;
    /* access modifiers changed from: private */
    public final AtomicBoolean Dv = new AtomicBoolean(true);
    protected String EM;
    protected boolean Eq = true;
    private boolean HO;
    private String Hnc;
    /* access modifiers changed from: private */
    public boolean ID = false;
    vW Is;
    /* access modifiers changed from: private */
    public boolean JB;
    private boolean Ki;
    /* access modifiers changed from: private */
    public boolean Lv;
    private long OD;
    private final String PLq;
    /* access modifiers changed from: private */
    public volatile int SFV = 0;
    /* access modifiers changed from: private */
    public float SSI;
    /* access modifiers changed from: private */
    public vZ Tf;
    /* access modifiers changed from: private */
    public boolean UJ;
    /* access modifiers changed from: private */
    public volatile int UYW = 0;
    boolean VH = false;
    private boolean Vf;
    /* access modifiers changed from: private */
    public View Xfp;
    /* access modifiers changed from: private */
    public rJU YWK;
    /* access modifiers changed from: private */
    public volatile int Zc = 0;
    /* access modifiers changed from: private */
    public boolean Zgl = false;
    /* access modifiers changed from: private */
    public boolean aW = true;
    String bTR = "";
    /* access modifiers changed from: private */
    public float by = -1.0f;
    /* access modifiers changed from: private */
    public int cW = -1;
    private int eAq;
    PLq eV;
    /* access modifiers changed from: private */
    public boolean feP;
    /* access modifiers changed from: private */
    public long hi;
    /* access modifiers changed from: private */
    public View iEF;
    /* access modifiers changed from: private */
    public final Is jT;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.common.EM lc;
    public boolean nO = false;
    /* access modifiers changed from: private */
    public boolean oGK;
    /* access modifiers changed from: private */
    public rJU.Is pM;
    private long qE = -1;
    /* access modifiers changed from: private */
    public String qeX;
    int rJU = 0;
    private long sIi = 0;
    /* access modifiers changed from: private */
    public int sO;
    private int sWS;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.widget.Is.eV sp;
    private com.bytedance.sdk.component.VH.rJU uQ;
    vW vDE;
    private boolean vH;
    private int vNj = -1;
    /* access modifiers changed from: private */
    public float vW = -1.0f;
    /* access modifiers changed from: private */
    public final boolean vZ;
    /* access modifiers changed from: private */
    public boolean ySz;
    /* access modifiers changed from: private */
    public SparseArray<Eq.Is> zN = new SparseArray<>();

    public interface EM {
        void Is(WebView webView, int i);

        void Is(WebView webView, String str);

        void Is(WebView webView, String str, Bitmap bitmap);
    }

    public static class Eq implements com.bytedance.sdk.openadsdk.eAq.PLq {
        private final com.bytedance.sdk.component.VH.rJU Is;

        public void Is() {
            com.bytedance.sdk.component.VH.rJU rju = this.Is;
            if (rju != null) {
                rju.sWS();
            }
        }

        public void vDE() {
            com.bytedance.sdk.component.VH.rJU rju = this.Is;
            if (rju != null) {
                rju.ID();
            }
        }

        private Eq(com.bytedance.sdk.component.VH.rJU rju) {
            this.Is = rju;
        }
    }

    public static class vDE implements com.bytedance.sdk.openadsdk.eAq.Is {
        private final View Is;

        public vDE(View view) {
            this.Is = view;
        }

        public int Is() {
            View view = this.Is;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? Ayh.eV(com.bytedance.sdk.openadsdk.core.uQ.Is()) : measuredHeight;
        }

        public int vDE() {
            View view = this.Is;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? Ayh.Eq(com.bytedance.sdk.openadsdk.core.uQ.Is()) : measuredWidth;
        }
    }

    public uQ(Is is) {
        this.jT = is;
        this.PLq = is.eV;
        this.vZ = is.EM;
    }

    /* access modifiers changed from: private */
    public void OD() {
        this.Ayh = true;
        this.vH = false;
        this.jT.qE.removeMessages(600);
        this.jT.qE.removeMessages(700);
        this.jT.qE.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        this.jT.jT.EM(false);
        this.jT.Dv.set(true);
        this.jT.fbV.sWS();
        feP fep = this.jT.vDE;
        fep.nQz();
        if (!fep.nQz() && sp.Da(SSI.Is(fep))) {
            View nO2 = this.jT.sp.nO();
            View.OnClickListener onClickListener = (View.OnClickListener) nO2.getTag(nO2.getId());
            if (onClickListener != null) {
                Is is = new Is(this.jT, nO2, onClickListener);
                nO2.setOnClickListener(is);
                nO2.setOnTouchListener(is);
            }
        }
    }

    private void UYW() {
        this.vDE.Is("showPlayableEndCardOverlay", (JSONObject) null);
        this.jT.qE.sendEmptyMessageDelayed(600, 1000);
        this.jT.qE.postDelayed(new Runnable() {
            public void run() {
                uQ.this.OD();
            }
        }, 1000);
        Bm bm = this.jT.mKm;
        if (bm != null) {
            bm.Is(0);
        }
    }

    public static /* synthetic */ int YWK(uQ uQVar) {
        int i = uQVar.UYW;
        uQVar.UYW = i + 1;
        return i;
    }

    private eV sO() {
        feP fep = this.jT.vDE;
        return new com.bytedance.sdk.openadsdk.EM.uQ(SSI.bTR(fep) ? 3 : 2, this.vZ ? "rewarded_video" : "fullscreen_interstitial_ad", fep);
    }

    public static /* synthetic */ int sWS(uQ uQVar) {
        int i = uQVar.Zc;
        uQVar.Zc = i + 1;
        return i;
    }

    public static /* synthetic */ int vZ(uQ uQVar) {
        int i = uQVar.SFV;
        uQVar.SFV = i + 1;
        return i;
    }

    public boolean Ayh() {
        return this.vH;
    }

    public boolean JB() {
        vW vWVar = this.Is;
        if (vWVar == null) {
            return false;
        }
        return vWVar.VH();
    }

    public void Ki() {
        PLq pLq = this.eV;
        if (pLq != null) {
            pLq.eV();
        }
    }

    public void Tf() {
        eV eVVar = this.Da;
        if (eVVar != null) {
            eVVar.nO();
        }
    }

    public boolean Vf() {
        com.bytedance.sdk.component.VH.rJU rju = this.YWK;
        return rju == null || rju.getWebView() == null;
    }

    public void Zgl() {
        Ayh.Is((View) this.uQ, 8);
    }

    public void jT() {
        Ayh.Is((View) this.YWK, 0);
        Ayh.Is((View) this.uQ, 8);
    }

    public boolean oGK() {
        return this.Ayh;
    }

    public boolean qE() {
        return this.nO;
    }

    public boolean sp() {
        return this.ySz && this.Dv.get();
    }

    public PLq Bm() {
        return this.eV;
    }

    public String DaZ() {
        return this.EM;
    }

    public boolean Dv() {
        return this.ySz;
    }

    public void HO() {
        com.bytedance.sdk.component.VH.rJU rju = this.YWK;
        if (rju != null) {
            rju.vZ();
        }
        com.bytedance.sdk.component.VH.rJU rju2 = this.uQ;
        if (rju2 != null) {
            rju2.vZ();
        }
        if (this.qE == 0) {
            this.qE = SystemClock.elapsedRealtime();
        }
        feP fep = this.jT.vDE;
        vW vWVar = this.Is;
        if (vWVar != null) {
            vWVar.PLq();
            com.bytedance.sdk.component.VH.rJU rju3 = this.YWK;
            if (rju3 != null) {
                if (rju3.getVisibility() == 0) {
                    this.Is.vDE(true);
                    vDE(this.Is, true);
                    Is(this.Is, false, true);
                    if (SSI.nO(fep) && !this.Ayh && this.jT.vDE.nQz()) {
                        VH();
                    }
                } else {
                    this.Is.vDE(false);
                    vDE(this.Is, false);
                    Is(this.Is, true, false);
                }
            }
        }
        if (this.vDE != null && SSI.Da(fep)) {
            this.vDE.PLq();
            com.bytedance.sdk.component.VH.rJU rju4 = this.uQ;
            if (rju4 != null) {
                if (rju4.getVisibility() == 0) {
                    this.vDE.vDE(true);
                    vDE(this.vDE, true);
                    Is(this.vDE, false, true);
                    if (!this.Ayh && this.jT.vDE.nQz()) {
                        UYW();
                    }
                } else {
                    this.vDE.vDE(false);
                    vDE(this.vDE, false);
                    Is(this.vDE, true, false);
                }
            }
        }
        PLq pLq = this.eV;
        if (pLq != null) {
            pLq.bTR();
        }
    }

    public boolean ID() {
        return this.Dv.get();
    }

    public com.bytedance.sdk.component.VH.rJU PLq() {
        return this.uQ;
    }

    public boolean SSI() {
        return feP.Eq(this.jT.vDE) ? this.Vf && !this.Ki && this.jT.JB.eAq() : this.Vf && !this.Ki && this.Dv.get() && this.ySz;
    }

    public void VH() {
        this.Is.Is("showPlayableEndCardOverlay", (JSONObject) null);
        this.jT.qE.sendEmptyMessageDelayed(600, 1000);
        this.jT.qE.postDelayed(new Runnable() {
            public void run() {
                uQ.this.OD();
            }
        }, 1000);
        Bm bm = this.jT.mKm;
        if (bm != null) {
            bm.Is(0);
        }
    }

    public String Xfp() {
        return this.bTR;
    }

    public void YWK() {
        com.bytedance.sdk.component.VH.rJU rju = this.YWK;
        if (rju != null) {
            JB.Is(rju.getWebView());
        }
        com.bytedance.sdk.component.VH.rJU rju2 = this.uQ;
        if (rju2 != null) {
            JB.Is(rju2.getWebView());
        }
        feP fep = this.jT.vDE;
        long j = this.OD;
        boolean z = false;
        if (j > 0) {
            if (this.qE > 0) {
                this.OD = (SystemClock.elapsedRealtime() - this.qE) + j;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", feP.Eq(fep) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.EM.Eq.Is(this.jT.vDE, this.PLq, "second_endcard_duration", jSONObject, this.OD);
        }
        this.YWK = null;
        if (this.Da != null && !ID.EM(fep) && !ID.eV(fep) && !feP.Eq(fep)) {
            this.Da.Is(true);
            this.Da.eAq();
        }
        vW vWVar = this.Is;
        if (vWVar != null) {
            vWVar.eAq();
        }
        vW vWVar2 = this.vDE;
        if (vWVar2 != null) {
            vWVar2.eAq();
        }
        PLq pLq = this.eV;
        if (pLq != null) {
            if (fep.uiI() || SSI.bTR(fep)) {
                z = true;
            }
            pLq.EM(z);
        }
        DeviceUtils.AudioInfoReceiver.vDE((VH) this);
    }

    public void aW() {
        PLq pLq = this.eV;
        if (pLq != null) {
            pLq.Is(System.currentTimeMillis());
        }
    }

    public void by() {
        eV eVVar = this.Da;
        if (eVVar != null) {
            eVVar.Eq();
            this.Da.EM();
        }
    }

    public vW eAq() {
        return this.Is;
    }

    public void feP() {
        com.bytedance.sdk.component.VH.rJU rju = this.YWK;
        if (rju != null) {
            rju.sWS();
        }
        com.bytedance.sdk.component.VH.rJU rju2 = this.uQ;
        if (rju2 != null) {
            rju2.sWS();
        }
        if (this.qE > 0) {
            this.OD = (SystemClock.elapsedRealtime() - this.qE) + this.OD;
            this.qE = 0;
        }
        vW vWVar = this.Is;
        if (vWVar != null) {
            vWVar.vDE(false);
            vDE(this.Is, false);
            Is(this.Is, true, false);
        }
        if (this.vDE != null && SSI.Da(this.jT.vDE)) {
            this.vDE.vDE(false);
            vDE(this.vDE, false);
            Is(this.vDE, true, false);
        }
    }

    public void hi() {
        eV eVVar = this.Da;
        if (eVVar != null) {
            eVVar.Da();
        }
    }

    public int iEF() {
        return this.rJU;
    }

    public com.bytedance.sdk.component.VH.rJU nO() {
        return this.YWK;
    }

    public void sWS() {
        Da da;
        feP fep = this.jT.vDE;
        String eV2 = fep.eV();
        if (!TextUtils.isEmpty(eV2) && (da = this.jT.Pal) != null && (da.Ayh() || this.jT.Pal.Vf().HO())) {
            this.EM = eV2;
        } else if (SSI.eV(fep)) {
            Wja3o2vx62 Zs = fep.Zs();
            if (Zs != null) {
                this.EM = Zs.OooOOO0();
            }
        } else {
            this.EM = SSI.vZ(fep);
        }
        String Is2 = Is(this.EM, fep, this.eAq, this.sWS, this.Bm);
        this.EM = Is2;
        if (!TextUtils.isEmpty(Is2)) {
            this.Vf = this.EM.contains("use_second_endcard=1");
        }
    }

    public boolean uQ() {
        String str = this.EM;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean vW() {
        return this.VH;
    }

    public vW vZ() {
        return this.vDE;
    }

    public void ySz() {
        eV eVVar = this.Da;
        if (eVVar != null) {
            eVVar.VH();
        }
        PLq pLq = this.eV;
        if (pLq != null) {
            pLq.Da();
        }
    }

    public void zN() {
        eV eVVar = this.Da;
        if (eVVar != null) {
            eVVar.bTR();
        }
    }

    public void Da() {
        if (this.YWK != null) {
            this.Dv.set(this.feP);
            if (this.uQ.getVisibility() != 0 || !this.feP) {
                this.jT.jT.Eq(false);
                this.jT.DaZ.bTR(Da.Eq);
                Is(this.Is, true, false);
                vDE(this.Is, false);
                Is(this.Is, false);
                this.YWK.YWK();
                if (this.feP) {
                    this.uQ.setVisibility(0);
                    Is(this.vDE, this.jT.sO, true);
                    vDE(this.vDE, true);
                    Is(this.vDE, true);
                    this.jT.qE.removeMessages(600);
                    Is is = this.jT;
                    if (!is.Zgl.Eq(is.fbV)) {
                        this.jT.fbV.Xfp();
                    }
                } else {
                    if (this.jT.DaZ.Is()) {
                        this.jT.DaZ.Is(5);
                    }
                    this.jT.Zgl.EM();
                    Is is2 = this.jT;
                    is2.mKm.Is((long) is2.Da);
                }
                this.vH = true;
                return;
            }
            UYW();
        }
    }

    public void bTR() {
        feP fep = this.jT.vDE;
        Wja3o2vx62 Zs = fep.Zs();
        if (Zs != null) {
            String OooOOO0 = Zs.OooOOO0();
            this.Hnc = OooOOO0;
            if (!TextUtils.isEmpty(OooOOO0)) {
                this.Hnc = Is(this.Hnc, fep, this.eAq, this.sWS, this.Bm);
                this.uQ.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Is.eV(com.bytedance.sdk.openadsdk.core.uQ.Is(), this.vDE, fep.GVh(), this.eV, fep.uiI() || SSI.bTR(fep)) {
                    public void onPageFinished(WebView webView, String str) {
                        super.onPageFinished(webView, str);
                        eV eVVar = uQ.this.Da;
                        if (eVVar != null) {
                            eVVar.rJU();
                        }
                    }

                    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                        super.onPageStarted(webView, str, bitmap);
                        eV eVVar = uQ.this.Da;
                        if (eVVar != null) {
                            eVVar.eV();
                        }
                    }

                    public void onReceivedError(WebView webView, int i, String str, String str2) {
                        if (!uQ.this.Is(str2)) {
                            boolean unused = uQ.this.feP = false;
                            uQ uQVar = uQ.this;
                            uQVar.rJU = i;
                            uQVar.bTR = str;
                            if (uQVar.Da != null) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("code", i);
                                    jSONObject.put("msg", str);
                                    uQ.this.Da.Is(jSONObject);
                                } catch (JSONException unused2) {
                                }
                            }
                            super.onReceivedError(webView, i, str, str2);
                        }
                    }

                    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                            boolean unused = uQ.this.feP = false;
                            if (webResourceResponse != null) {
                                uQ.this.rJU = webResourceResponse.getStatusCode();
                                uQ.this.bTR = "onReceivedHttpError";
                            }
                        }
                        if (uQ.this.Da != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (webResourceResponse != null) {
                                    jSONObject.put("code", webResourceResponse.getStatusCode());
                                    jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                                }
                                uQ.this.Da.Is(jSONObject);
                            } catch (JSONException unused2) {
                            }
                        }
                        if (webResourceRequest != null) {
                            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                        }
                    }

                    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        if (webResourceRequest == null || webResourceRequest.getUrl() == null || !uQ.this.Is(webResourceRequest.getUrl().toString())) {
                            boolean unused = uQ.this.feP = false;
                            if (uQ.this.Da != null) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    if (webResourceError != null) {
                                        jSONObject.put("code", webResourceError.getErrorCode());
                                        jSONObject.put("msg", webResourceError.getDescription());
                                    }
                                    uQ.this.Da.Is(jSONObject);
                                } catch (JSONException unused2) {
                                }
                            }
                            if (webResourceError != null) {
                                uQ.this.rJU = webResourceError.getErrorCode();
                                uQ.this.bTR = String.valueOf(webResourceError.getDescription());
                            }
                            if (webResourceRequest != null) {
                                super.onReceivedError(webView, webResourceRequest, webResourceError);
                            }
                        }
                    }
                });
                this.uQ.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.vDE, this.eV) {
                    public void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                        if (uQ.this.jT.bTR && uQ.this.jT.vH != null) {
                            uQ.this.jT.vH.Is(webView, i, uQ.this.pM);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.utils.feP.Is(this.uQ, this.Hnc);
                this.feP = true;
            }
        }
    }

    public void eV() {
        if (!SSI.eV(this.jT.vDE) || !this.jT.yy) {
            rJU();
        }
    }

    public void rJU() {
        Is is = this.jT;
        feP fep = is.vDE;
        if (TextUtils.isEmpty(feP.Is(is.oGK, fep))) {
            if (fep != null && !fep.SSI() && this.Dr == null && uQ()) {
                this.qeX = fep.kGI();
                this.Dr = com.bytedance.sdk.openadsdk.bTR.vDE.Is().vDE();
                int Is2 = com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.Dr, this.qeX);
                this.sO = Is2;
                this.vNj = Is2 > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.qeX)) {
                    PLq pLq = this.eV;
                    if (pLq != null) {
                        pLq.Is(this.vNj);
                    }
                    Eq.Is.Is(this.sIi, fep, "landingpage_endcard", this.Dr, this.qeX);
                }
            }
            if ((TextUtils.isEmpty(this.EM) || !this.EM.contains("play.google.com/store")) && !ID.rJU(fep) && !ID.eV(fep)) {
                Log.d("TTAD.RFWVM", "preLoadEndCardForce: return mShouldPreloadEndCard " + this.Eq + ",webViewIsLoading " + this.Lv);
                if (this.Eq) {
                    boolean z = this.jT.ZFE;
                    if (this.YWK == null || ((!z && TextUtils.isEmpty(this.EM)) || !feP.vDE(fep))) {
                        if (feP.Eq(fep)) {
                            this.jT.JB.Eq();
                        }
                    } else if (!this.Lv) {
                        String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.EM, "&is_pre_render=1");
                        PLq pLq2 = this.eV;
                        if (pLq2 != null) {
                            pLq2.EM();
                        }
                        if (SSI.bTR(fep)) {
                            com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().vDE(fep);
                        }
                        com.bytedance.sdk.openadsdk.utils.feP.Is(this.YWK, OooO0oO);
                        this.jT.DaZ.Is(OooO0oO);
                        this.Lv = true;
                    }
                }
            } else {
                this.VH = true;
            }
        }
    }

    public boolean EM() {
        return this.Ki;
    }

    public boolean Eq() {
        return this.oGK;
    }

    public void vDE() {
        vZ vZVar;
        this.iEF = this.jT.Vf.findViewById(16908290);
        Is is = this.jT;
        boolean z = is.bTR;
        this.JB = z;
        if (!z || (vZVar = this.Tf) == null) {
            com.bytedance.sdk.component.VH.rJU rju = (com.bytedance.sdk.component.VH.rJU) is.Ayh.findViewById(YWK.Bm);
            this.YWK = rju;
            if (rju == null || !feP.vDE(this.jT.vDE)) {
                Ayh.Is((View) this.YWK, 8);
            } else {
                this.YWK.eV();
            }
        } else {
            this.YWK = vZVar.EM();
        }
        com.bytedance.sdk.component.VH.rJU rju2 = (com.bytedance.sdk.component.VH.rJU) this.jT.Ayh.findViewById(YWK.YWK);
        this.uQ = rju2;
        if (rju2 == null || !SSI.bTR(this.jT.vDE) || !SSI.Da(this.jT.vDE)) {
            Ayh.Is((View) this.uQ, 8);
        } else {
            this.uQ.eV();
            this.uQ.setDisplayZoomControls(false);
        }
        com.bytedance.sdk.component.VH.rJU rju3 = this.YWK;
        if (rju3 != null) {
            rju3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    if (uQ.this.YWK != null && uQ.this.YWK.getViewTreeObserver() != null) {
                        uQ.this.YWK.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        int measuredWidth = uQ.this.YWK.getMeasuredWidth();
                        int measuredHeight = uQ.this.YWK.getMeasuredHeight();
                        if (uQ.this.YWK.getVisibility() == 0) {
                            uQ.this.Is(measuredWidth, measuredHeight);
                        }
                    }
                }
            });
        }
        com.bytedance.sdk.component.VH.rJU rju4 = this.uQ;
        if (rju4 != null) {
            rju4.setLandingPage(true);
            this.uQ.setTag(SSI.bTR(this.jT.vDE) ? this.PLq : "landingpage_endcard");
            this.uQ.setWebViewClient(new rJU.Is());
            this.uQ.setMaterialMeta(this.jT.vDE.rIP());
        }
    }

    public void EM(boolean z) {
        if (!SSI.vDE(this.jT.vDE)) {
            eV(z);
        }
    }

    public void Eq(boolean z) {
        vDE(this.Is, z);
    }

    public void eV(boolean z) {
        if (this.Is != null && !this.jT.Vf.isFinishing()) {
            this.jT.DaZ.eV(z);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("endcard_mute", z);
                this.Is.Is("volumeChange", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public static class Is extends com.bytedance.sdk.openadsdk.core.vDE.Is implements vDE.Is {
        private final View.OnClickListener Eq;
        private final Is Is;
        private final View vDE;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public Is(Is is, View view, View.OnClickListener onClickListener) {
            super(is.Vf, is.vDE, is.eV, is.EM ? 7 : 5);
            this.Is = is;
            this.vDE = view;
            this.Eq = onClickListener;
            HashMap hashMap = new HashMap();
            hashMap.put("close_auto_click", Boolean.TRUE);
            hashMap.put("click_scence", 2);
            Is((Map<String, Object>) hashMap);
            Is(is.Xfp.Eq());
            Is((vDE.Is) this);
        }

        public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
            if (this.Is.vDE.nQz()) {
                this.Eq.onClick(view);
                this.vDE.setOnTouchListener((View.OnTouchListener) null);
                this.vDE.setOnClickListener(this.Eq);
                return;
            }
            super.Is(view, f, f2, f3, f4, sparseArray, z);
            this.Is.Ki.e_();
        }

        public void Is(View view, int i) {
            this.vDE.setOnTouchListener((View.OnTouchListener) null);
            this.vDE.setOnClickListener(this.Eq);
        }
    }

    public void Is() {
        if (!this.HO) {
            this.HO = true;
            Is is = this.jT;
            this.eAq = is.SFV;
            this.Bm = is.sIi;
            this.sWS = is.UJ;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            vDE();
            this.sIi = SystemClock.elapsedRealtime() - elapsedRealtime;
        }
    }

    public void bTR(boolean z) {
        this.vH = z;
    }

    public void Is(String str, final com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        Is(str, (EM) new EM() {
            public void Is(WebView webView, String str) {
                if (!uQ.this.jT.Vf.isFinishing()) {
                    uQ.this.jT.DaZ.vDE(uQ.this.ID());
                }
            }

            public void Is(WebView webView, String str, Bitmap bitmap) {
                if (!uQ.this.Zgl && SSI.uQ(uQ.this.jT.vDE)) {
                    boolean unused = uQ.this.Zgl = true;
                    uQ.this.jT.DaZ.Is(uQ.this.jT.rJU, uQ.this.jT.vDE, uQ.this.jT.vDE.hD());
                    if (!SSI.Da(uQ.this.jT.vDE)) {
                        uQ.this.jT.qE.sendEmptyMessageDelayed(600, uQ.this.jT.DaZ.VH() * 1000);
                    }
                    uQ.this.jT.DaZ.nO();
                    uQ.this.jT.Ki.YWK();
                }
            }

            public void Is(WebView webView, int i) {
                try {
                    if (SSI.uQ(uQ.this.jT.vDE) && uQ.this.jT.vDE.EHB() && !uQ.this.jT.Vf.isFinishing()) {
                        uQ.this.jT.DaZ.Eq(i);
                    } else if (uQ.this.jT.bTR && uQ.this.jT.vH != null) {
                        uQ.this.jT.vH.Is(webView, i, uQ.this.pM);
                    }
                } catch (Exception unused) {
                }
            }
        });
        if (SSI.uQ(this.jT.vDE)) {
            Is(this.uQ);
            this.jT.DaZ.Is((DownloadListener) new DownloadListener() {
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    uQ.this.jT.Xfp.vDE();
                    com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = vde;
                    if (vde != null) {
                        vde.rJU();
                    }
                }
            });
        }
        Is is = this.jT;
        is.DaZ.Eq(is.Lv);
        Is((DownloadListener) new DownloadListener() {
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                uQ.this.jT.Xfp.vDE();
                com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = vde;
                if (vde != null) {
                    vde.rJU();
                }
            }
        });
    }

    public void Is(com.bytedance.sdk.openadsdk.eAq.rJU rju, String str, final com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        if (this.YWK != null) {
            HashMap hashMap = new HashMap();
            final feP fep = this.jT.vDE;
            if (SSI.bTR(fep)) {
                hashMap.put("click_scence", 3);
            } else {
                hashMap.put("click_scence", 2);
            }
            this.Da = sO();
            vW vWVar = new vW(this.jT.Vf);
            this.Is = vWVar;
            vWVar.Is(this.jT.Ki);
            String pUl = fep.pUl();
            int i = 5;
            this.Is.vDE(this.YWK).Is(fep).Is(com.bytedance.sdk.openadsdk.core.Da.Is.vDE.Is(fep)).Eq(fep.GVh()).EM(fep.TO()).vDE(fep.hD() ? 7 : 5).Is((com.bytedance.sdk.openadsdk.eAq.Is) new vDE(this.YWK)).eV(pUl).Is(this.YWK).vDE(uQ() ? "landingpage_endcard" : str).Is((Map<String, Object>) hashMap).Is(this.Da).Is((com.bytedance.sdk.openadsdk.core.widget.eV) new com.bytedance.sdk.openadsdk.core.widget.eV() {
                public void Is() {
                    if (uQ.this.sp != null) {
                        uQ.this.sp.Eq();
                    }
                    com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = vde;
                    if (vde != null) {
                        vde.rJU();
                    }
                }
            }).Is((vW.Is) new vW.Is() {
                public void Is() {
                    uQ.this.OD();
                }
            });
            HashMap hashMap2 = new HashMap();
            if (SSI.Da(fep)) {
                hashMap2.put("click_scence", 2);
            }
            vW vWVar2 = new vW(this.jT.Vf);
            this.vDE = vWVar2;
            vWVar2.Is(this.jT.Ki);
            vW EM2 = this.vDE.vDE(this.uQ).Is(fep).Is(com.bytedance.sdk.openadsdk.core.Da.Is.vDE.Is(fep)).Eq(fep.GVh()).EM(fep.TO());
            if (fep.hD()) {
                i = 7;
            }
            vW eV2 = EM2.vDE(i).Is((com.bytedance.sdk.openadsdk.eAq.Is) new vDE(this.uQ)).Is(this.uQ).eV(pUl);
            if (uQ()) {
                str = "landingpage_endcard";
            }
            eV2.vDE(str).Is((Map<String, Object>) hashMap2).Is(this.Da).Is((com.bytedance.sdk.openadsdk.core.widget.eV) new com.bytedance.sdk.openadsdk.core.widget.eV() {
                public void Is() {
                    if (uQ.this.sp != null) {
                        uQ.this.sp.Eq();
                    }
                }
            }).Is((vW.Is) new vW.Is() {
                public void Is() {
                    uQ.this.OD();
                }
            });
            this.Is.Is((com.bytedance.sdk.openadsdk.eAq.PLq) new Eq(this.YWK));
            this.vDE.Is((com.bytedance.sdk.openadsdk.eAq.PLq) new Eq(this.uQ));
            this.Is.Is(this.jT.sp.nO()).Is(this.jT.Lv).Is(rju).Is(this.jT.DaZ.PLq()).Is((com.bytedance.sdk.openadsdk.eAq.Eq) new com.bytedance.sdk.openadsdk.eAq.Eq() {
                public void Is(boolean z, int i, String str) {
                    if (z) {
                        uQ uQVar = uQ.this;
                        uQVar.nO = true;
                        if (uQVar.UJ) {
                            boolean unused = uQ.this.UJ = false;
                            uQ uQVar2 = uQ.this;
                            uQVar2.Is(uQVar2.jT.sO, true);
                        }
                    }
                    if (feP.EM(fep) && !SSI.bTR(fep)) {
                        uQ.this.Is(z, i, str);
                    }
                }

                public void Is() {
                    boolean unused = uQ.this.oGK = true;
                    uQ.this.jT.sp.nO().performClick();
                }
            });
            this.Is.eV(this.Vf);
            this.vDE.Is(this.jT.sp.nO()).Is((com.bytedance.sdk.openadsdk.eAq.Eq) new com.bytedance.sdk.openadsdk.eAq.Eq() {
                public void Is(boolean z, int i, String str) {
                }

                public void Is() {
                    boolean unused = uQ.this.oGK = true;
                    uQ.this.jT.sp.nO().performClick();
                }
            });
        }
    }

    public void vDE(boolean z) {
        Is(this.Is, z);
    }

    public void vDE(vW vWVar, boolean z) {
        try {
            this.jT.DaZ.EM(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            vWVar.Is(d9.g.V, jSONObject);
        } catch (Exception unused) {
        }
    }

    public void vDE(int i) {
        int i2 = this.cW;
        if (i2 <= 0 && i > 0) {
            EM(false);
        } else if (i2 > 0 && i == 0) {
            EM(true);
        }
        this.cW = i;
    }

    public void rJU(boolean z) {
        this.Ki = true;
        JSONObject jSONObject = new JSONObject();
        feP fep = this.jT.vDE;
        try {
            jSONObject.put("endcard_overlay_render_type", feP.Eq(fep) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.vDE(fep, this.PLq, "use_second_endcard", jSONObject);
        this.qE = SystemClock.elapsedRealtime();
        try {
            if (!feP.Eq(fep)) {
                this.Is.Is("click_endcard_close", (JSONObject) null);
            } else if (z) {
                this.jT.JB.Da();
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(fep, this.PLq, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        Is is = this.jT;
        is.mKm.Is((long) is.Da);
    }

    public void Is(int i, int i2) {
        if (this.Is != null && !this.jT.Vf.isFinishing()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", i);
                jSONObject.put("height", i2);
                this.Is.Is("resize", jSONObject);
            } catch (Exception e) {
                Log.e("TTAD.RFWVM", "", e);
            }
        }
    }

    public void Is(boolean z) {
        this.Eq = z;
    }

    private static String Is(String str, feP fep, int i, int i2, int i3) {
        String str2;
        String str3;
        float DDX = fep.DDX();
        if (!TextUtils.isEmpty(str)) {
            if (i == 1) {
                if (str.contains("?")) {
                    str3 = str.concat(d9.i.c);
                } else {
                    str3 = str.concat("?");
                }
                str = C2371HISPj7KHQ7.OyIbF7L6XB(str3, "orientation=portrait");
            }
            if (str.contains("?")) {
                str2 = str.concat(d9.i.c);
            } else {
                str2 = str.concat("?");
            }
            str = str2 + "height=" + i2 + "&width=" + i3 + "&aspect_ratio=" + DDX;
        }
        return !SSI.bTR(fep) ? com.bytedance.sdk.openadsdk.utils.rJU.Is(str) : str;
    }

    public void Is(int i) {
        Ayh.Is((View) this.YWK, i);
        com.bytedance.sdk.component.VH.rJU rju = this.YWK;
        if (rju != null) {
            Ayh.Is((View) rju.getWebView(), i);
        }
        feP fep = this.jT.vDE;
        if (this.YWK != null && (fep.uiI() || SSI.bTR(fep))) {
            this.YWK.setLandingPage(true);
            this.YWK.setTag(SSI.bTR(fep) ? this.PLq : "landingpage_endcard");
            this.YWK.setMaterialMeta(fep.rIP());
        }
        if (i == 0 && SSI.Da(fep)) {
            bTR();
        }
    }

    public void Is(vZ vZVar) {
        this.Tf = vZVar;
    }

    public void Is(float f) {
        Ayh.Is((View) this.YWK, f);
    }

    public void Is(vW vWVar, boolean z) {
        if (this.Is != null && !this.jT.Vf.isFinishing()) {
            vWVar.vDE(z);
        }
    }

    private void Is(String str, EM em) {
        com.bytedance.sdk.component.VH.rJU rju;
        final feP fep = this.jT.vDE;
        com.bytedance.sdk.component.VH.rJU rju2 = this.YWK;
        if (rju2 != null && rju2.getWebView() != null) {
            PLq vDE2 = new PLq(fep, this.YWK.getWebView(), new nO() {
                public void Is(int i) {
                    if (!TextUtils.isEmpty(uQ.this.qeX)) {
                        Eq.Is.Is(uQ.this.sO, uQ.this.UYW, uQ.this.Zc, uQ.this.SFV - uQ.this.Zc, fep, "landingpage_endcard", i);
                    }
                }
            }, this.vNj).vDE(true);
            this.eV = vDE2;
            this.pM = vDE2.Is;
            vDE2.Is(uQ() ? "landingpage_endcard" : str);
            this.eV.vDE(this.PLq);
            this.eV.Eq(true);
            this.YWK.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() {
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    PLq pLq = uQ.this.eV;
                    if (pLq != null) {
                        pLq.vDE(i2);
                    }
                }
            });
            Da da = this.jT.DaZ;
            if (da != null) {
                this.eV.Is(da.EM());
            }
            com.bytedance.sdk.openadsdk.common.EM Is2 = sp.Is(fep, this.YWK, this.jT.Vf, this.PLq);
            this.lc = Is2;
            if (Is2 != null) {
                if (uQ()) {
                    str = "landingpage_endcard";
                }
                Is2.Is(str);
            }
            if (uQ()) {
                sp.Is(fep, this.YWK);
            }
            final feP fep2 = fep;
            final EM em2 = em;
            AnonymousClass9 r1 = new com.bytedance.sdk.openadsdk.core.widget.Is.eV(this, com.bytedance.sdk.openadsdk.core.uQ.Is(), this.Is, fep.GVh(), this.lc, this.eV, fep.uiI() || SSI.bTR(fep)) {
                final /* synthetic */ uQ Eq;

                {
                    this.Eq = r9;
                }

                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    boolean unused = this.Eq.Lv = false;
                    boolean unused2 = this.Eq.ySz = true;
                    if (this.Eq.jT.Tf.SSI()) {
                        View nO = this.Eq.jT.sp.nO();
                        if (nO instanceof com.bytedance.sdk.openadsdk.core.eV.EM) {
                            ((com.bytedance.sdk.openadsdk.core.eV.EM) nO).setImageResource(iEF.EM(this.Eq.jT.oGK, "tt_skip_btn"));
                        }
                    }
                    DeviceUtils.AudioInfoReceiver.Is((VH) this.Eq);
                    int unused3 = this.Eq.cW = DeviceUtils.bTR();
                    eV eVVar = this.Eq.Da;
                    if (eVVar != null) {
                        eVVar.rJU();
                    }
                    this.Eq.jT.DaZ.vDE(str);
                    EM em = em2;
                    if (em != null) {
                        em.Is(webView, str);
                    }
                }

                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    eV eVVar = this.Eq.Da;
                    if (eVVar != null) {
                        eVVar.eV();
                    }
                    EM em = em2;
                    if (em != null) {
                        em.Is(webView, str, bitmap);
                    }
                }

                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                }

                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    this.Eq.jT.DaZ.Is(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    if (webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest.isForMainFrame()) {
                        this.Eq.Dv.set(false);
                        boolean unused = this.Eq.Lv = false;
                        this.Eq.rJU = webResourceResponse.getStatusCode();
                        this.Eq.bTR = "onReceivedHttpError";
                    }
                    if (this.Eq.Da != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                            this.Eq.Da.Is(jSONObject);
                        } catch (JSONException unused2) {
                        }
                    }
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    int i = 2;
                    if (SSI.bTR(fep2)) {
                        long currentTimeMillis = System.currentTimeMillis();
                        String vZ = SSI.vZ(fep2);
                        WebResourceResponse Is2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(fep2.Zs().OooOoOO(), vZ, str);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (this.Eq.Da != null) {
                            VH.Is Is3 = com.bytedance.sdk.component.adexpress.EM.VH.Is(str);
                            if (Is2 != null) {
                                i = 1;
                            }
                            int i2 = i;
                            if (Is3 == VH.Is.HTML) {
                                this.Eq.Da.Is(str, currentTimeMillis, currentTimeMillis2, i2);
                            } else if (Is3 == VH.Is.JS) {
                                this.Eq.Da.vDE(str, currentTimeMillis, currentTimeMillis2, i2);
                            }
                        }
                        if (Is2 != null) {
                            return Is2;
                        }
                        return super.shouldInterceptRequest(webView, str);
                    }
                    try {
                        if (TextUtils.isEmpty(this.Eq.qeX)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        uQ.vZ(this.Eq);
                        WebResourceResponseModel Is4 = com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.Eq.Dr, this.Eq.qeX, str);
                        if (Is4 == null || Is4.getWebResourceResponse() == null) {
                            if (Is4 != null && Is4.getMsg() == 2) {
                                uQ.YWK(this.Eq);
                            }
                            return super.shouldInterceptRequest(webView, str);
                        }
                        uQ.sWS(this.Eq);
                        return Is4.getWebResourceResponse();
                    } catch (Throwable th) {
                        ySz.Is("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    if (!(webResourceError == null || webResourceRequest == null || webResourceRequest.getUrl() == null)) {
                        Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + webResourceError.getDescription() + "  url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !this.Eq.Is(webResourceRequest.getUrl().toString())) {
                        if (!(webResourceError == null || webResourceRequest == null || !webResourceRequest.isForMainFrame())) {
                            this.Eq.jT.DaZ.Is(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                        }
                        if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                            this.Eq.Dv.set(false);
                            boolean unused = this.Eq.Lv = false;
                        }
                        if (this.Eq.Da != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (webResourceError != null) {
                                    jSONObject.put("code", webResourceError.getErrorCode());
                                    jSONObject.put("msg", webResourceError.getDescription());
                                }
                                this.Eq.Da.Is(jSONObject);
                            } catch (JSONException unused2) {
                            }
                        }
                        if (webResourceError != null) {
                            this.Eq.rJU = webResourceError.getErrorCode();
                            this.Eq.bTR = String.valueOf(webResourceError.getDescription());
                        }
                    }
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        ySz.Is("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }
            };
            this.sp = r1;
            this.YWK.setWebViewClient(r1);
            this.sp.Is(fep);
            this.sp.Is(this.vZ ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (!(!fep.uiI() || (rju = this.YWK) == null || rju.getWebView() == null)) {
                this.YWK.getWebView().setOnTouchListener(new View.OnTouchListener() {
                    private final int Eq = com.bytedance.sdk.openadsdk.core.uQ.vDE();

                    /* JADX WARNING: Can't wrap try/catch for region: R(6:42|43|44|(1:48)|49|50) */
                    /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x014f */
                    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c7 A[Catch:{ all -> 0x0066 }] */
                    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c9 A[Catch:{ all -> 0x0066 }] */
                    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d2 A[Catch:{ all -> 0x0066 }] */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public boolean onTouch(android.view.View r20, android.view.MotionEvent r21) {
                        /*
                            r19 = this;
                            r1 = r19
                            r0 = r21
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r2 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this
                            com.bytedance.sdk.openadsdk.EM.PLq r2 = r2.eV
                            if (r2 == 0) goto L_0x000d
                            r2.Is((android.view.MotionEvent) r0)
                        L_0x000d:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r2 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this
                            com.bytedance.sdk.openadsdk.common.EM r2 = r2.lc
                            if (r2 == 0) goto L_0x001e
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r2 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this
                            com.bytedance.sdk.openadsdk.common.EM r2 = r2.lc
                            r2.Is((android.view.MotionEvent) r0)
                        L_0x001e:
                            r2 = 0
                            int r3 = r21.getActionMasked()     // Catch:{ all -> 0x0066 }
                            r4 = -1
                            r6 = 0
                            r8 = 2
                            r9 = 1
                            if (r3 == 0) goto L_0x00ff
                            r10 = 3
                            if (r3 == r9) goto L_0x0033
                            if (r3 == r8) goto L_0x0038
                            if (r3 == r10) goto L_0x0036
                            r10 = -1
                        L_0x0033:
                            r12 = r10
                            goto L_0x015c
                        L_0x0036:
                            r10 = 4
                            goto L_0x0033
                        L_0x0038:
                            float r3 = r21.getRawX()     // Catch:{ all -> 0x0066 }
                            float r10 = r21.getRawY()     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r11 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r11 = r11.DaZ     // Catch:{ all -> 0x0066 }
                            float r3 = r3 - r11
                            float r3 = java.lang.Math.abs(r3)     // Catch:{ all -> 0x0066 }
                            int r11 = r1.Eq     // Catch:{ all -> 0x0066 }
                            float r11 = (float) r11     // Catch:{ all -> 0x0066 }
                            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                            if (r3 >= 0) goto L_0x0069
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r3 = r3.SSI     // Catch:{ all -> 0x0066 }
                            float r3 = r10 - r3
                            float r3 = java.lang.Math.abs(r3)     // Catch:{ all -> 0x0066 }
                            int r11 = r1.Eq     // Catch:{ all -> 0x0066 }
                            float r11 = (float) r11     // Catch:{ all -> 0x0066 }
                            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                            if (r3 < 0) goto L_0x006e
                            goto L_0x0069
                        L_0x0066:
                            r0 = move-exception
                            goto L_0x0352
                        L_0x0069:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean unused = r3.aW = r2     // Catch:{ all -> 0x0066 }
                        L_0x006e:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r11 = r3.vW     // Catch:{ all -> 0x0066 }
                            float r12 = r21.getX()     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r13 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r13 = r13.DaZ     // Catch:{ all -> 0x0066 }
                            float r12 = r12 - r13
                            float r12 = java.lang.Math.abs(r12)     // Catch:{ all -> 0x0066 }
                            float r11 = r11 + r12
                            float unused = r3.vW = r11     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r11 = r3.by     // Catch:{ all -> 0x0066 }
                            float r12 = r21.getY()     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r13 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r13 = r13.SSI     // Catch:{ all -> 0x0066 }
                            float r12 = r12 - r13
                            float r12 = java.lang.Math.abs(r12)     // Catch:{ all -> 0x0066 }
                            float r11 = r11 + r12
                            float unused = r3.by = r11     // Catch:{ all -> 0x0066 }
                            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            long r13 = r3.hi     // Catch:{ all -> 0x0066 }
                            long r11 = r11 - r13
                            r13 = 200(0xc8, double:9.9E-322)
                            int r3 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                            r11 = 1090519040(0x41000000, float:8.0)
                            if (r3 <= 0) goto L_0x00c9
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r3 = r3.vW     // Catch:{ all -> 0x0066 }
                            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                            if (r3 > 0) goto L_0x00c7
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r3 = r3.by     // Catch:{ all -> 0x0066 }
                            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                            if (r3 <= 0) goto L_0x00c9
                        L_0x00c7:
                            r3 = r9
                            goto L_0x00ca
                        L_0x00c9:
                            r3 = r8
                        L_0x00ca:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r12 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r12 = r12.JB     // Catch:{ all -> 0x0066 }
                            if (r12 == 0) goto L_0x00fd
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r12 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r12 = r12.SSI     // Catch:{ all -> 0x0066 }
                            float r12 = r10 - r12
                            int r11 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
                            if (r11 <= 0) goto L_0x00e7
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r11 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.common.vZ r11 = r11.Tf     // Catch:{ all -> 0x0066 }
                            r11.Is()     // Catch:{ all -> 0x0066 }
                        L_0x00e7:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r11 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r11 = r11.SSI     // Catch:{ all -> 0x0066 }
                            float r10 = r10 - r11
                            r11 = -1056964608(0xffffffffc1000000, float:-8.0)
                            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
                            if (r10 >= 0) goto L_0x00fd
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r10 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.common.vZ r10 = r10.Tf     // Catch:{ all -> 0x0066 }
                            r10.vDE()     // Catch:{ all -> 0x0066 }
                        L_0x00fd:
                            r12 = r3
                            goto L_0x015c
                        L_0x00ff:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean unused = r3.aW = r9     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.util.SparseArray r10 = new android.util.SparseArray     // Catch:{ all -> 0x0066 }
                            r10.<init>()     // Catch:{ all -> 0x0066 }
                            android.util.SparseArray unused = r3.zN = r10     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r10 = r21.getRawX()     // Catch:{ all -> 0x0066 }
                            float unused = r3.DaZ = r10     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r10 = r21.getRawY()     // Catch:{ all -> 0x0066 }
                            float unused = r3.SSI = r10     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0066 }
                            long unused = r3.hi = r10     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ Exception -> 0x014f }
                            com.bytedance.sdk.component.VH.rJU r3 = r3.YWK     // Catch:{ Exception -> 0x014f }
                            long r10 = r3.getLandingPageClickBegin()     // Catch:{ Exception -> 0x014f }
                            int r3 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                            if (r3 <= 0) goto L_0x014f
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ Exception -> 0x014f }
                            long r12 = r3.hi     // Catch:{ Exception -> 0x014f }
                            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                            if (r3 >= 0) goto L_0x014f
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ Exception -> 0x014f }
                            long unused = r3.hi = r10     // Catch:{ Exception -> 0x014f }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ Exception -> 0x014f }
                            com.bytedance.sdk.component.VH.rJU r3 = r3.YWK     // Catch:{ Exception -> 0x014f }
                            r3.setLandingPageClickBegin(r4)     // Catch:{ Exception -> 0x014f }
                        L_0x014f:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
                            float unused = r3.vW = r10     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float unused = r3.by = r10     // Catch:{ all -> 0x0066 }
                            r12 = r2
                        L_0x015c:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.util.SparseArray r3 = r3.zN     // Catch:{ all -> 0x0066 }
                            int r10 = r21.getActionMasked()     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.core.vDE.Eq$Is r15 = new com.bytedance.sdk.openadsdk.core.vDE.Eq$Is     // Catch:{ all -> 0x0066 }
                            float r11 = r21.getSize()     // Catch:{ all -> 0x0066 }
                            double r13 = (double) r11     // Catch:{ all -> 0x0066 }
                            float r11 = r21.getPressure()     // Catch:{ all -> 0x0066 }
                            double r4 = (double) r11     // Catch:{ all -> 0x0066 }
                            long r17 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0066 }
                            r11 = r15
                            r2 = r15
                            r15 = r4
                            r11.<init>(r12, r13, r15, r17)     // Catch:{ all -> 0x0066 }
                            r3.put(r10, r2)     // Catch:{ all -> 0x0066 }
                            int r2 = r21.getAction()     // Catch:{ all -> 0x0066 }
                            if (r2 != r9) goto L_0x0350
                            int r2 = r20.getVisibility()     // Catch:{ all -> 0x0066 }
                            if (r2 != 0) goto L_0x0350
                            float r2 = r20.getAlpha()     // Catch:{ all -> 0x0066 }
                            java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch:{ all -> 0x0066 }
                            int r2 = r2.intValue()     // Catch:{ all -> 0x0066 }
                            if (r2 != r9) goto L_0x0350
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r2 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r2 = r2.ID     // Catch:{ all -> 0x0066 }
                            if (r2 == 0) goto L_0x01a9
                            com.bytedance.sdk.openadsdk.core.model.feP r2 = r0     // Catch:{ all -> 0x0066 }
                            boolean r2 = com.bytedance.sdk.openadsdk.core.model.ID.Da((com.bytedance.sdk.openadsdk.core.model.feP) r2)     // Catch:{ all -> 0x0066 }
                            if (r2 == 0) goto L_0x0350
                        L_0x01a9:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r2 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r2 = r2.aW     // Catch:{ all -> 0x0066 }
                            if (r2 == 0) goto L_0x0350
                            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x0066 }
                            r2.<init>()     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "down_x"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r4 = r4.DaZ     // Catch:{ all -> 0x0066 }
                            double r4 = (double) r4     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "down_y"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            float r4 = r4.SSI     // Catch:{ all -> 0x0066 }
                            double r4 = (double) r4     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "down_time"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            long r4 = r4.hi     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "up_x"
                            float r4 = r21.getRawX()     // Catch:{ all -> 0x0066 }
                            double r4 = (double) r4     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "up_y"
                            float r4 = r21.getRawY()     // Catch:{ all -> 0x0066 }
                            double r4 = (double) r4     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r5 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ Exception -> 0x020f }
                            com.bytedance.sdk.component.VH.rJU r5 = r5.YWK     // Catch:{ Exception -> 0x020f }
                            long r10 = r5.getLandingPageClickEnd()     // Catch:{ Exception -> 0x020f }
                            int r5 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                            if (r5 <= 0) goto L_0x020f
                            int r5 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
                            if (r5 >= 0) goto L_0x020f
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ Exception -> 0x020e }
                            com.bytedance.sdk.component.VH.rJU r3 = r3.YWK     // Catch:{ Exception -> 0x020e }
                            r4 = -1
                            r3.setLandingPageClickEnd(r4)     // Catch:{ Exception -> 0x020e }
                        L_0x020e:
                            r3 = r10
                        L_0x020f:
                            java.lang.String r5 = "up_time"
                            r2.put(r5, r3)     // Catch:{ all -> 0x0066 }
                            int[] r3 = new int[r8]     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r4 = r4.JB     // Catch:{ all -> 0x0066 }
                            if (r4 == 0) goto L_0x0230
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r4.jT     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.view.VH r5 = r5.Ayh     // Catch:{ all -> 0x0066 }
                            int r6 = com.bytedance.sdk.openadsdk.utils.YWK.mKm     // Catch:{ all -> 0x0066 }
                            android.view.View r5 = r5.findViewById(r6)     // Catch:{ all -> 0x0066 }
                            android.view.View unused = r4.Xfp = r5     // Catch:{ all -> 0x0066 }
                            goto L_0x0242
                        L_0x0230:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r4.jT     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.view.VH r5 = r5.Ayh     // Catch:{ all -> 0x0066 }
                            r6 = 520093713(0x1f000011, float:2.710511E-20)
                            android.view.View r5 = r5.findViewById(r6)     // Catch:{ all -> 0x0066 }
                            android.view.View unused = r4.Xfp = r5     // Catch:{ all -> 0x0066 }
                        L_0x0242:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.Xfp     // Catch:{ all -> 0x0066 }
                            if (r4 == 0) goto L_0x0280
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.Xfp     // Catch:{ all -> 0x0066 }
                            r4.getLocationOnScreen(r3)     // Catch:{ all -> 0x0066 }
                            java.lang.String r4 = "button_x"
                            r5 = 0
                            r6 = r3[r5]     // Catch:{ all -> 0x0066 }
                            r2.put(r4, r6)     // Catch:{ all -> 0x0066 }
                            java.lang.String r4 = "button_y"
                            r3 = r3[r9]     // Catch:{ all -> 0x0066 }
                            r2.put(r4, r3)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "button_width"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.Xfp     // Catch:{ all -> 0x0066 }
                            int r4 = r4.getWidth()     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "button_height"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.Xfp     // Catch:{ all -> 0x0066 }
                            int r4 = r4.getHeight()     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                        L_0x0280:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r3 = r3.iEF     // Catch:{ all -> 0x0066 }
                            if (r3 == 0) goto L_0x02c0
                            int[] r3 = new int[r8]     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.iEF     // Catch:{ all -> 0x0066 }
                            r4.getLocationOnScreen(r3)     // Catch:{ all -> 0x0066 }
                            java.lang.String r4 = "ad_x"
                            r5 = 0
                            r6 = r3[r5]     // Catch:{ all -> 0x0066 }
                            r2.put(r4, r6)     // Catch:{ all -> 0x0066 }
                            java.lang.String r4 = "ad_y"
                            r3 = r3[r9]     // Catch:{ all -> 0x0066 }
                            r2.put(r4, r3)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "width"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.iEF     // Catch:{ all -> 0x0066 }
                            int r4 = r4.getWidth()     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "height"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r4 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.view.View r4 = r4.iEF     // Catch:{ all -> 0x0066 }
                            int r4 = r4.getHeight()     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                        L_0x02c0:
                            java.lang.String r3 = "toolType"
                            r4 = 0
                            int r5 = r0.getToolType(r4)     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r5)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "deviceId"
                            int r4 = r21.getDeviceId()     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r4)     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "source"
                            int r0 = r21.getSource()     // Catch:{ all -> 0x0066 }
                            r2.put(r3, r0)     // Catch:{ all -> 0x0066 }
                            java.lang.String r0 = "ft"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            android.util.SparseArray r3 = r3.zN     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.core.VH r4 = com.bytedance.sdk.openadsdk.core.VH.vDE()     // Catch:{ all -> 0x0066 }
                            boolean r4 = r4.Is()     // Catch:{ all -> 0x0066 }
                            if (r4 == 0) goto L_0x02f0
                            r4 = r9
                            goto L_0x02f1
                        L_0x02f0:
                            r4 = r8
                        L_0x02f1:
                            org.json.JSONObject r3 = com.bytedance.sdk.openadsdk.core.model.nO.Is(r3, r4)     // Catch:{ all -> 0x0066 }
                            r2.put(r0, r3)     // Catch:{ all -> 0x0066 }
                            java.lang.String r0 = "user_behavior_type"
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r3 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r3 = r3.aW     // Catch:{ all -> 0x0066 }
                            if (r3 == 0) goto L_0x0304
                            r3 = r9
                            goto L_0x0305
                        L_0x0304:
                            r3 = r8
                        L_0x0305:
                            r2.put(r0, r3)     // Catch:{ all -> 0x0066 }
                            java.lang.String r0 = "click_scence"
                            r2.put(r0, r8)     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.core.widget.Is.eV r0 = r0.sp     // Catch:{ all -> 0x0066 }
                            if (r0 == 0) goto L_0x031e
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            com.bytedance.sdk.openadsdk.core.widget.Is.eV r0 = r0.sp     // Catch:{ all -> 0x0066 }
                            r0.Is((org.json.JSONObject) r2)     // Catch:{ all -> 0x0066 }
                        L_0x031e:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r0 = r0.ID     // Catch:{ all -> 0x0066 }
                            if (r0 != 0) goto L_0x032e
                            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0     // Catch:{ all -> 0x0066 }
                            boolean r0 = com.bytedance.sdk.openadsdk.core.model.ID.bTR((com.bytedance.sdk.openadsdk.core.model.feP) r0)     // Catch:{ all -> 0x0066 }
                            if (r0 == 0) goto L_0x0330
                        L_0x032e:
                            r2 = 0
                            goto L_0x034f
                        L_0x0330:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean r0 = r0.vZ     // Catch:{ all -> 0x0066 }
                            java.lang.String r3 = "click"
                            if (r0 == 0) goto L_0x0342
                            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0     // Catch:{ all -> 0x0066 }
                            java.lang.String r4 = "rewarded_video"
                            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (java.lang.String) r4, (java.lang.String) r3, (org.json.JSONObject) r2)     // Catch:{ all -> 0x0066 }
                            goto L_0x0349
                        L_0x0342:
                            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0     // Catch:{ all -> 0x0066 }
                            java.lang.String r4 = "fullscreen_interstitial_ad"
                            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (java.lang.String) r4, (java.lang.String) r3, (org.json.JSONObject) r2)     // Catch:{ all -> 0x0066 }
                        L_0x0349:
                            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = com.bytedance.sdk.openadsdk.component.reward.Is.uQ.this     // Catch:{ all -> 0x0066 }
                            boolean unused = r0.ID = r9     // Catch:{ all -> 0x0066 }
                            goto L_0x0350
                        L_0x034f:
                            return r2
                        L_0x0350:
                            r2 = 0
                            goto L_0x035a
                        L_0x0352:
                            java.lang.String r2 = "TTAD.RFWVM"
                            java.lang.String r3 = "TouchRecordTool onTouch error"
                            android.util.Log.e(r2, r3, r0)
                            goto L_0x0350
                        L_0x035a:
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.uQ.AnonymousClass10.onTouch(android.view.View, android.view.MotionEvent):boolean");
                    }
                });
            }
            com.bytedance.sdk.component.VH.rJU rju3 = this.YWK;
            if (rju3 != null) {
                final EM em3 = em;
                rju3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.Is, this.eV, this.lc) {
                    public void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                        EM em = em3;
                        if (em != null) {
                            em.Is(webView, i);
                        }
                    }
                });
            }
            Is(this.YWK);
            this.YWK.setLayerType(1, (Paint) null);
            this.YWK.setBackgroundColor(-1);
            this.YWK.setDisplayZoomControls(false);
        }
    }

    /* access modifiers changed from: private */
    public boolean Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!this.jT.vDE.uiI() || !str.endsWith(".mp4")) {
            return false;
        }
        return true;
    }

    public void Is(DownloadListener downloadListener) {
        com.bytedance.sdk.component.VH.rJU rju = this.YWK;
        if (rju != null && downloadListener != null) {
            rju.setDownloadListener(downloadListener);
        }
    }

    public void Is(com.bytedance.sdk.component.VH.rJU rju) {
        if (rju != null) {
            com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is((Context) this.jT.Vf).Is(false).vDE(false).Is(rju.getWebView());
            rju.setUserAgentString(Dv.Is(rju.getWebView(), (int) BuildConfig.VERSION_CODE));
            rju.setMixedContentMode(0);
        }
    }

    public void Is(boolean z, boolean z2) {
        Is(this.Is, z, z2);
    }

    public void Is(vW vWVar, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z2);
            Da da = this.jT.Pal;
            if (da != null) {
                jSONObject.put("multi_ads_show", da.Vf().bTR());
            }
            vWVar.Is("endcard_control_event", jSONObject);
            if (!z2) {
                this.UJ = false;
            } else if (!this.ySz) {
                this.UJ = true;
            }
        } catch (Exception unused) {
        }
    }

    public void Is(boolean z, int i, String str) {
        eV eVVar = this.Da;
        if (eVVar != null) {
            if (z) {
                eVVar.vDE();
            } else {
                eVVar.Is(i, str);
            }
        }
    }
}
