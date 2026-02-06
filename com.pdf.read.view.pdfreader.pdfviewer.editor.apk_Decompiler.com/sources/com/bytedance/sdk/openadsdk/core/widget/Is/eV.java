package com.bytedance.sdk.openadsdk.core.widget.Is;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.common.EM;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.HO;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

public class eV extends rJU.Is {
    private static final HashSet<String> feP;
    private String Bm;
    protected boolean Da;
    private JSONObject Dv;
    protected final vW EM;
    private nO Eq;
    private vDE ID;
    private final boolean Is;
    private Map<String, Object> PLq;
    protected boolean VH;
    private boolean YWK;
    protected PLq bTR;
    private boolean eAq;
    protected final Context eV;
    protected boolean nO;
    protected final String rJU;
    private final Stack<String> sWS;
    private TTCeilingLandingPageActivity.Is uQ;
    private String vDE;
    private EM vZ;
    private feP ySz;

    static {
        HashSet<String> hashSet = new HashSet<>();
        feP = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public eV(Context context, vW vWVar, String str, EM em, PLq pLq, boolean z, boolean z2, TTCeilingLandingPageActivity.Is is) {
        this(context, vWVar, str, em, pLq, z);
        this.YWK = z2;
        this.uQ = is;
    }

    public static String EM(String str) {
        int lastIndexOf;
        String substring;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf == str.length() - 1 || (substring = str.substring(lastIndexOf)) == null || !feP.contains(substring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(substring);
    }

    private boolean eV(String str) {
        if (!ID.Da(this.ySz)) {
            return false;
        }
        return TextUtils.equals(this.ySz.Ls(), str);
    }

    public void Eq() {
        if (!TextUtils.isEmpty(this.vDE) && ID.bTR(this.ySz) && !this.eAq) {
            nO nOVar = this.Eq;
            if (nOVar != null) {
                Eq.Is("click", this.ySz, nOVar, this.vDE, true, this.PLq, 1);
                this.eAq = true;
                return;
            }
            JSONObject jSONObject = this.Dv;
            if (jSONObject != null) {
                Eq.Is(this.ySz, this.vDE, "click", jSONObject);
                this.eAq = true;
            }
        }
    }

    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    public void onPageFinished(WebView webView, String str) {
        PLq pLq = this.bTR;
        if (pLq != null) {
            pLq.Is(webView, str, this.Is);
        }
        EM em = this.vZ;
        if (em != null) {
            em.vDE(webView, str, this.Is);
        }
        super.onPageFinished(webView, str);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        feP fep;
        super.onPageStarted(webView, str, bitmap);
        feP fep2 = this.ySz;
        int Is2 = (fep2 == null || !fep2.rmy() || !Is.Is("opt_web_index", false)) ? -1 : sp.Is(webView);
        PLq pLq = this.bTR;
        if (pLq != null) {
            pLq.Is(webView, str, bitmap, this.Is, Is2);
        }
        EM em = this.vZ;
        if (em != null) {
            em.Eq(webView, str, this.Is);
        }
        if (this.Is && (fep = this.ySz) != null && fep.rmy() && this.ySz.Dv().Is() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.Bm)) {
                if (this.sWS.contains(str)) {
                    while (!str.equals(this.sWS.peek())) {
                        this.sWS.pop();
                    }
                } else {
                    this.sWS.push(str);
                }
            }
            this.Bm = str;
        }
        if (this.VH && !this.nO) {
            this.nO = true;
            Eq.Is(this.eV).Is(true).vDE(webView.getSettings().getBuiltInZoomControls()).Is(webView);
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.bTR != null && webResourceResponse != null) {
            Uri url = webResourceRequest.getUrl();
            String str = "";
            String uri = url != null ? url.toString() : str;
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders.containsKey("accept")) {
                str = requestHeaders.get("accept");
            }
            WebView webView2 = webView;
            this.bTR.Is(webView2, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), uri, str, webResourceRequest.isForMainFrame());
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.bTR != null) {
            int i = 0;
            String str = "SslError: unknown";
            String str2 = null;
            if (sslError != null) {
                try {
                    i = sslError.getPrimaryError();
                    str = "SslError: ".concat(String.valueOf(sslError));
                    str2 = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str3 = str2;
            this.bTR.Is(webView, i, str, str3, EM(str3), true);
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.eV.eV.Is().vDE();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public boolean shouldOverrideUrlLoading(WebView webView, final String str) {
        final String lowerCase;
        Intent intent;
        PLq pLq = this.bTR;
        if (pLq != null) {
            pLq.Is(str, this.Is);
        }
        EM em = this.vZ;
        if (em != null) {
            em.Is(webView, str, this.Is);
        }
        if (Is(webView, str)) {
            return true;
        }
        feP fep = this.ySz;
        if (fep != null && fep.eAq() == 1 && ((com.bytedance.sdk.openadsdk.Dv.Is.Is.eV.Is(str, this.ySz) || com.bytedance.sdk.openadsdk.Dv.Is.Is.eV.Is(this.ySz, str)) && com.bytedance.sdk.openadsdk.Dv.Is.Is.eV.vDE(this.ySz, this.eV, true))) {
            return true;
        }
        try {
            Uri parse = Uri.parse(str);
            lowerCase = parse.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                Dv.Is(parse, this.EM);
                return true;
            } else if (Eq(str)) {
                return true;
            } else {
                if (!com.bytedance.sdk.component.utils.ID.Is(str)) {
                    if (ID.Da(this.ySz)) {
                        Is(lowerCase, str);
                        return true;
                    }
                    if (str.startsWith("intent:")) {
                        intent = Intent.parseUri(str, 1);
                    } else if (str.startsWith("android-app:")) {
                        intent = Intent.parseUri(str, 2);
                    } else {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        intent2.setData(parse);
                        intent = intent2;
                    }
                    intent.addFlags(268435456);
                    com.bytedance.sdk.component.utils.vDE.Is(this.eV, intent, new vDE.C0060vDE() {
                        public void Is() {
                            eV.this.Is(lowerCase, true, 0, "", str);
                        }

                        public void Is(Throwable th) {
                            eV.this.Is(lowerCase, false, 2, th.getMessage(), str);
                        }
                    });
                    com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = this.ID;
                    if (vde != null) {
                        vde.YWK();
                    }
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        } catch (Throwable unused) {
            vW vWVar = this.EM;
            if (vWVar != null && vWVar.eV()) {
                return true;
            }
        }
    }

    public PLq vDE() {
        return this.bTR;
    }

    public void Is(nO nOVar) {
        this.Eq = nOVar;
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.bTR != null && webResourceError != null) {
            Uri url = webResourceRequest.getUrl();
            String str = "";
            String uri = url != null ? url.toString() : str;
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders.containsKey("accept")) {
                str = requestHeaders.get("accept");
            }
            WebView webView2 = webView;
            this.bTR.Is(webView2, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), uri, str, webResourceRequest.isForMainFrame());
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        PLq pLq = this.bTR;
        if (pLq != null) {
            pLq.vDE(webView, str, this.Is);
        }
        EM em = this.vZ;
        if (em != null) {
            em.Is(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public boolean vDE(String str) {
        String str2;
        String str3;
        if (this.eV == null) {
            return false;
        }
        feP fep = this.ySz;
        if (fep == null || fep.Ucx() == null) {
            str3 = "";
            str2 = str3;
        } else {
            str3 = this.ySz.Ucx().Eq();
            str2 = this.ySz.Ucx().Is();
        }
        if (com.bytedance.sdk.openadsdk.Dv.Is.Is.Eq.Is()) {
            Context context = this.eV;
            feP fep2 = this.ySz;
            if (com.bytedance.sdk.openadsdk.Dv.Is.Is.Eq.Is(context, str, fep2, sp.vDE(fep2), (Map<String, Object>) null, true) || com.bytedance.sdk.openadsdk.Dv.Is.Is.eV.Is(this.ySz, str3, this.eV, this.vDE, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.Dv.Is.Is.eV.Is(this.eV, str2, str3, this.vDE, this.ySz)) {
                return true;
            }
            return false;
        } else if (com.bytedance.sdk.openadsdk.Dv.Is.Is.Is.Is(str, this.eV, this.vDE, this.ySz, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.Dv.Is.Is.Is.Is(this.ySz, str3, this.eV, this.vDE, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.Dv.Is.Is.EM.Is(this.eV, str2, str3, this.vDE, this.ySz)) {
            return true;
        } else {
            return false;
        }
    }

    public void Is(Map<String, Object> map) {
        this.PLq = map;
    }

    public eV(Context context, vW vWVar, String str, EM em, PLq pLq, boolean z) {
        this(context, vWVar, str, pLq, z);
        this.vZ = em;
    }

    public void Is(JSONObject jSONObject) {
        this.Dv = jSONObject;
    }

    public void Is(String str) {
        this.vDE = str;
    }

    public eV(Context context, vW vWVar, String str, PLq pLq, boolean z) {
        this.Da = true;
        this.VH = true;
        this.nO = false;
        this.eV = context;
        this.EM = vWVar;
        this.rJU = str;
        this.bTR = pLq;
        this.Is = z;
        this.sWS = new Stack<>();
    }

    public void Is(feP fep) {
        this.ySz = fep;
    }

    private void Is(String str, String str2) {
        if ((eV(str) || "market".equals(str)) && (!(this.Eq == null && this.Dv == null) && vDE(str2))) {
            Eq();
        }
        this.Eq = null;
        this.Dv = null;
    }

    public boolean Eq(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if ("play.google.com".equals(parse.getHost())) {
                if (ID.Da(this.ySz) && this.Dv == null && this.Eq == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.eV instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(parse);
                intent.setPackage("com.android.vending");
                this.eV.startActivity(intent);
                Eq();
                this.Dv = null;
                this.Eq = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean Is(WebView webView, String str) {
        if (!sp.EM(this.ySz) || this.ySz.Dv() == null || webView == null) {
            return false;
        }
        int Is2 = this.ySz.Dv().Is();
        int size = this.sWS.size();
        if (this.YWK) {
            size++;
        }
        if (size + 1 != Is2) {
            return false;
        }
        HO.Is(this.eV, str, this.ySz, vDE.Is.EM);
        TTCeilingLandingPageActivity.Is is = this.uQ;
        if (is != null) {
            is.Is();
        }
        return true;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        this.ID = vde;
    }

    /* access modifiers changed from: private */
    public void Is(String str, boolean z, int i, String str2, String str3) {
        final String str4 = str;
        final String str5 = str3;
        final boolean z2 = z;
        final int i2 = i;
        final String str6 = str2;
        Eq.Is(System.currentTimeMillis(), this.ySz, this.vDE, "lp_not_http_open", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("schema", str4);
                    jSONObject3.put("jump_url", str5);
                    jSONObject3.put("success", z2);
                    jSONObject3.put("error_type", i2);
                    jSONObject3.put("error_reason", str6);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Is("WebChromeClient", "onLpNotHttpLpOpen", th);
                }
                return jSONObject;
            }
        });
    }
}
