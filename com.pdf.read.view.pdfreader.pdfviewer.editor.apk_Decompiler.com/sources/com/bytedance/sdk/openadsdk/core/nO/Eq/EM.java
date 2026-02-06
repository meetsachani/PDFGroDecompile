package com.bytedance.sdk.openadsdk.core.nO.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.PLq;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Da.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.sWS;
import com.bytedance.sdk.openadsdk.core.nO.bTR.Eq;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.Vf;
import java.util.List;
import org.json.JSONObject;

public class EM implements PLq, Eq<rJU> {
    private vW EM;
    private rJU Eq;
    private Context Is;
    private int bTR = 1;
    private String eV;
    private Is rJU;
    private feP vDE;

    public EM(Context context, feP fep) {
        boolean z = true;
        this.Is = context;
        this.vDE = fep;
        this.bTR = fep.rXH();
        this.eV = sWS.vDE(this.vDE).Is(this.bTR != 1 ? false : z);
    }

    private void Da() {
        vW vWVar = new vW(this.Is);
        this.EM = vWVar;
        vWVar.vDE(this.Eq).Is(this.vDE).Eq(this.vDE.GVh()).EM(this.vDE.TO()).eV(this.vDE.pUl()).Is(vDE.Is(0.0f, 0.0f, false, this.vDE, (String) null, (Eq) null)).Is((PLq) this).Is(this.Eq);
    }

    private void bTR() {
        this.Eq.setBackgroundColor(0);
        this.Eq.setBackgroundResource(17170445);
        this.Eq.setVisibility(8);
        Is(this.Eq);
        if (this.vDE != null) {
            this.Eq.setWebViewClient(new eV(this.Is, this.EM, this.vDE.GVh(), (com.bytedance.sdk.openadsdk.EM.PLq) null, false));
        }
        com.bytedance.sdk.component.adexpress.eV.eV.Is().Is(this.Eq, (com.bytedance.sdk.component.adexpress.eV.vDE) this.EM);
        this.Eq.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.EM));
    }

    public void Eq() {
        vW vWVar = this.EM;
        if (vWVar != null) {
            vWVar.Eq();
        }
        this.EM = null;
        try {
            rJU rju = this.Eq;
            if (rju != null) {
                ViewGroup viewGroup = (ViewGroup) rju.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.Eq);
                }
                this.Eq.YWK();
            }
        } catch (Throwable unused) {
        }
    }

    public void Is(View view, int i, com.bytedance.sdk.component.adexpress.Eq eq) {
    }

    public vW eV() {
        return this.EM;
    }

    /* renamed from: rJU */
    public rJU EM() {
        return this.Eq;
    }

    public void vDE() {
        if (TextUtils.isEmpty(this.eV)) {
            this.Eq.setVisibility(8);
        } else {
            this.Eq.a_(this.eV);
        }
    }

    public void Is(Bm bm) {
    }

    public void Is() {
        this.Eq = new rJU(this.Is);
        bTR();
        Da();
        Vf.Is(this.Eq, false, this.vDE.sYD(), false, new Vf.vDE() {
            public void Is(View view, boolean z) {
            }

            public void vDE() {
                EM.this.Is(false);
            }

            public void Is(boolean z) {
                EM.this.Is(z);
            }

            public void Is() {
                EM.this.Is(true);
            }
        }, (List<ViewGroup>) null);
    }

    public void Is(Is is) {
        this.rJU = is;
    }

    private void Is(rJU rju) {
        if (rju != null) {
            try {
                com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is(this.Is).Is(false).Is(rju.getWebView());
                rju.setVerticalScrollBarEnabled(false);
                rju.setHorizontalScrollBarEnabled(false);
                com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is(rju);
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
            } catch (Exception unused) {
            }
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.Da.sWS sws) {
        vW vWVar = this.EM;
        if (vWVar != null) {
            vWVar.Is(sws);
        }
    }

    public void Is(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", z ^ true ? 1 : 0);
        } catch (Exception e) {
            e.getMessage();
        }
        this.EM.Is("visibleStateChange", jSONObject);
    }
}
