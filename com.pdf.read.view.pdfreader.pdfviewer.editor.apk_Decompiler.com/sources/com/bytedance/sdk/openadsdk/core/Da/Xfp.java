package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.eV.Is;
import com.bytedance.sdk.component.adexpress.eV.vDE;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.sWS;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.EM;
import com.bytedance.sdk.openadsdk.core.widget.Is.Eq;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.JB;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONException;
import org.json.JSONObject;

public class Xfp extends Is {
    private PLq Bm;
    private Context Da;
    /* access modifiers changed from: private */
    public volatile int Dv = 0;
    /* access modifiers changed from: private */
    public final Runnable HO = new Runnable() {
        public void run() {
            if (!Xfp.this.rJU.get() && Xfp.this.uQ != null) {
                Xfp.this.eAq();
                Xfp xfp = Xfp.this;
                Xfp.super.Is(xfp.uQ);
            }
        }
    };
    private feP.Is ID;
    /* access modifiers changed from: private */
    public JSONObject PLq;
    private String VH;
    private vW YWK;
    com.bytedance.sdk.openadsdk.utils.Is bTR;
    private eV eAq;
    private final Da feP = new Da("webviewrender_template") {
        public void run() {
            if (!Xfp.this.rJU.get()) {
                if (Xfp.this.nO != null && Xfp.this.nO.lP()) {
                    Xfp.this.vDE(true);
                }
                Xfp xfp = Xfp.this;
                JSONObject unused = xfp.PLq = xfp.PLq().Eq();
                Xfp xfp2 = Xfp.this;
                xfp2.Is(xfp2.PLq);
                if (Xfp.this.Dv == 0) {
                    Xfp.this.uQ();
                }
                Bm.Eq().post(Xfp.this.HO);
            }
        }
    };
    /* access modifiers changed from: private */
    public feP nO;
    private final Map<String, rJU> sWS = C0810OooO0o.OooOOO0();
    /* access modifiers changed from: private */
    public bTR uQ;
    private String vZ;
    private nO ySz;

    public Xfp(Context context, vZ vZVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, eV eVVar, feP fep) {
        super(context, vZVar, themeStatusBroadcastReceiver);
        if (this.EM != null) {
            this.Da = context;
            this.VH = vZVar.EM();
            this.nO = fep;
            this.eAq = eVVar;
            themeStatusBroadcastReceiver.Is(this);
            uQ();
        }
    }

    /* access modifiers changed from: private */
    public void ID() {
        com.bytedance.sdk.component.VH.rJU rju = this.EM;
        if (rju != null && rju.getWebView() != null && this.Dv != 2) {
            this.vZ = Is(this.nO);
            this.EM.setDisplayZoomControls(false);
            Is(JB.Is(this.vZ));
            vZ();
            vW vWVar = new vW(this.Da);
            this.YWK = vWVar;
            vWVar.EM(true);
            Bm();
            this.Dv = 2;
        }
    }

    /* access modifiers changed from: private */
    public void uQ() {
        if (this.EM.getWebView() == null || !jT.rJU()) {
            this.Dv = 1;
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Xfp.this.ID();
                }
            });
        } else {
            ID();
        }
        if (Bm.vDE(this.nO) && !this.vDE) {
            Bm.Is(this.nO);
        }
    }

    public void Bm() {
        com.bytedance.sdk.component.VH.rJU rju = this.EM;
        if (rju != null && rju.getWebView() != null) {
            this.EM.setBackgroundColor(0);
            this.EM.setBackgroundResource(17170445);
            Is(this.EM);
            if (Is() != null) {
                this.Bm = new PLq(this.nO, Is().getWebView()).vDE(false);
            }
            this.Bm.Is(this.eAq);
            nO nOVar = new nO(this.Da, this.YWK, this.nO, this.Bm, PLq());
            this.ySz = nOVar;
            this.EM.setWebViewClient(nOVar);
            this.EM.setWebChromeClient(new EM(this.YWK, this.Bm));
            com.bytedance.sdk.component.adexpress.eV.eV.Is().Is(this.EM, (vDE) this.YWK);
        }
    }

    public vW YWK() {
        return this.YWK;
    }

    public void eAq() {
        vW vWVar;
        com.bytedance.sdk.component.VH.rJU rju = this.EM;
        if (rju != null && rju.getWebView() != null && (vWVar = this.YWK) != null) {
            vWVar.vDE(this.EM).Is(this.nO).Eq(this.nO.GVh()).EM(this.nO.TO()).vDE(sp.Is(this.VH)).eV(this.nO.pUl()).Is((com.bytedance.sdk.component.adexpress.vDE.PLq) this).Is(this.PLq).Is(this.EM).Is(this.eAq);
        }
    }

    public void onThemeChanged(int i) {
        if (this.YWK != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", i);
            } catch (JSONException unused) {
            }
            this.YWK.Is("themeChange", jSONObject);
        }
    }

    public nO sWS() {
        return this.ySz;
    }

    public void vZ() {
        feP fep = this.nO;
        if (fep != null && fep.RP() != null) {
            this.ID = this.nO.RP();
        }
    }

    public void Da() {
        super.Da();
        if (this.YWK != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("expressShow", true);
                this.YWK.Is("expressShow", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public void EM() {
        if (!this.rJU.get()) {
            super.EM();
            vW vWVar = this.YWK;
            if (vWVar != null) {
                vWVar.Eq();
                this.YWK.eAq();
                this.YWK = null;
            }
            PLq pLq = this.Bm;
            if (pLq != null) {
                pLq.EM(false);
            }
            Bm.Eq().removeCallbacks(this.HO);
            this.sWS.clear();
        }
    }

    public int Eq() {
        return this.nO.mKm();
    }

    public void VH() {
        super.VH();
        com.bytedance.sdk.openadsdk.utils.Is eV = sWS.Is().eV();
        this.bTR = eV;
        eV.Is((com.bytedance.sdk.component.adexpress.Is) this);
    }

    public void bTR() {
        vW vWVar = this.YWK;
        if (vWVar != null) {
            vWVar.Is("expressWebviewRecycle", (JSONObject) null);
        }
    }

    public void nO() {
        super.nO();
        com.bytedance.sdk.openadsdk.utils.Is is = this.bTR;
        if (is != null) {
            is.vDE((com.bytedance.sdk.component.adexpress.Is) this);
        }
    }

    public void rJU() {
        if (Is() != null) {
            try {
                Is().getWebView().resumeTimers();
            } catch (Exception unused) {
            }
        }
    }

    public void vDE(int i) {
        if (this.YWK != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("zoom_type", i);
                this.YWK.Is("expressAdViewWillZoom", jSONObject);
            } catch (JSONException e) {
                ySz.Eq("TTAD.WebViewRender", e.getMessage());
            }
        }
    }

    private void Eq(boolean z) {
        if (this.YWK != null && this.EM != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adVisible", z);
                this.YWK.Is("expressAdShow", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public static String Is(feP fep) {
        return com.bytedance.sdk.component.adexpress.Is.vDE.vDE.EM((fep == null || !fep.Gj()) ? null : "v3");
    }

    public static boolean vDE(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    public void Is(bTR btr) {
        this.uQ = btr;
        jT.vDE(this.feP);
    }

    private void Is(com.bytedance.sdk.component.VH.rJU rju) {
        if (rju != null) {
            try {
                Eq.Is(this.Da).Is(false).Is(rju.getWebView());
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
                rju.setAllowFileAccess(false);
                rju.setSupportZoom(true);
                rju.setBuiltInZoomControls(true);
                rju.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
                rju.setUseWideViewPort(true);
                rju.setCacheMode(-1);
            } catch (Exception e) {
                ySz.Eq("TTAD.WebViewRender", e.toString());
            }
        }
    }

    public com.bytedance.sdk.component.VH.rJU Is() {
        return this.EM;
    }

    public void Is(int i) {
        if (i != this.eV) {
            this.eV = i;
            Eq(i == 0);
        }
    }

    public void Is(com.bytedance.sdk.component.adexpress.vDE.Bm bm) {
        super.Is(bm);
        if (this.Eq) {
            VH.vDE().postDelayed(new Runnable() {
                public void run() {
                    WebView webView = Xfp.this.EM.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000);
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        vW vWVar = this.YWK;
        if (vWVar != null) {
            vWVar.Is(vde);
        }
    }
}
