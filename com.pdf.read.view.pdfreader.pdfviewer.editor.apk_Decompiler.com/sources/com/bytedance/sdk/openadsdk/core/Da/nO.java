package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.EM.VH;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.utils.Bm;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.core.Da.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.aW;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.Eq;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.slf4j.Marker;

public class nO extends eV {
    private vZ Eq;
    public ArrayList<Integer> Is = new ArrayList<>();
    private boolean PLq = false;
    private final feP vDE;

    public nO(Context context, vW vWVar, feP fep, PLq pLq, vZ vZVar) {
        super(context, vWVar, fep.GVh(), pLq, false);
        boolean z = false;
        this.vDE = fep;
        this.Eq = vZVar;
        this.PLq = Is.Is("inject_data_normal_open", 0) == 1 ? true : z;
    }

    private WebResourceResponse EM(String str, VH.Is is) {
        InputStream vDE2;
        if (TextUtils.isEmpty(str) || (vDE2 = Bm.vDE(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(is.Is(), C.UTF8_NAME, vDE2);
        Is(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.Is.vDE.Is Eq(String str, VH.Is is) {
        aW.Is rJU;
        JSONArray Eq2;
        aW YOp = this.vDE.YOp();
        if (YOp == null || (rJU = YOp.rJU()) == null || (Eq2 = rJU.Eq()) == null || Eq2.length() <= 0) {
            return null;
        }
        return Is(Eq2, str, is);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.webkit.WebResourceResponse eV() {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.VH r0 = com.bytedance.sdk.openadsdk.core.VH.vDE()
            int r0 = r0.VH()
            r1 = 0
            if (r0 != 0) goto L_0x000c
            return r1
        L_0x000c:
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()
            android.content.res.Resources r2 = r2.getResources()
            if (r2 == 0) goto L_0x0025
            java.io.InputStream r0 = r2.openRawResource(r0)     // Catch:{ NotFoundException -> 0x001b }
            goto L_0x0026
        L_0x001b:
            r0 = move-exception
            java.lang.String r2 = "ExpressClient"
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r2, (java.lang.String) r0)
        L_0x0025:
            r0 = r1
        L_0x0026:
            if (r0 == 0) goto L_0x0035
            android.webkit.WebResourceResponse r1 = new android.webkit.WebResourceResponse
            com.bytedance.sdk.component.adexpress.EM.VH$Is r2 = com.bytedance.sdk.component.adexpress.EM.VH.Is.IMAGE
            java.lang.String r2 = r2.Is()
            java.lang.String r3 = "UTF-8"
            r1.<init>(r2, r3, r0)
        L_0x0035:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.nO.eV():android.webkit.WebResourceResponse");
    }

    private com.bytedance.sdk.component.adexpress.Is.vDE.Is vDE(String str, VH.Is is) {
        aW.Is rJU;
        JSONArray vDE2;
        aW YOp = this.vDE.YOp();
        if (YOp == null || (rJU = YOp.rJU()) == null || (vDE2 = rJU.vDE()) == null || vDE2.length() <= 0) {
            return null;
        }
        return Is(vDE2, str, is);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int Is() {
        /*
            r5 = this;
            java.util.ArrayList<java.lang.Integer> r0 = r5.Is
            java.util.Iterator r0 = r0.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            r2 = -1
            if (r1 == 0) goto L_0x002c
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r3 = r1.intValue()
            r4 = 3
            if (r3 == r4) goto L_0x0027
            int r3 = r1.intValue()
            r4 = 2
            if (r3 == r4) goto L_0x0027
            int r3 = r1.intValue()
            if (r3 != r2) goto L_0x0006
        L_0x0027:
            int r0 = r1.intValue()
            return r0
        L_0x002c:
            java.lang.String r0 = r5.EM()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0037
            return r2
        L_0x0037:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.nO.Is():int");
    }

    public void onPageFinished(WebView webView, String str) {
        this.Da = false;
        super.onPageFinished(webView, str);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.VH = false;
        super.onPageStarted(webView, str, bitmap);
        vZ vZVar = this.Eq;
        if (vZVar != null && vZVar.iEF() && this.PLq) {
            this.Eq.Eq();
            Bm.Is(webView, "javascript:window.SDK_INJECT_DATA=" + this.Eq.Eq());
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            ySz.Is("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.Is.vDE.Is Is2 = Is(webView, str);
            Is(currentTimeMillis, System.currentTimeMillis(), str, (Is2 == null || Is2.Is() == null) ? 2 : 1);
            if (!(Is2 == null || Is2.vDE() == 5)) {
                Is2.vDE();
                this.Is.add(Integer.valueOf(Is2.vDE()));
            }
            if (!(Is2 == null || Is2.Is() == null)) {
                return Is2.Is();
            }
        } catch (Throwable th) {
            ySz.Is("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private String EM() {
        feP fep = this.vDE;
        if (fep == null) {
            return null;
        }
        if (fep.RP() != null) {
            return this.vDE.RP().vZ();
        }
        if (this.vDE.YOp() != null) {
            return "v3";
        }
        return null;
    }

    private WebResourceResponse eV(String str) {
        InputStream Is2;
        if (TextUtils.isEmpty(str) || (Is2 = com.bytedance.sdk.openadsdk.core.EM.Is.Is().Is(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", C.UTF8_NAME, Is2);
        Is(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.Is.vDE.Is Is(WebView webView, String str) {
        YWK ywk = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("local://pag_open_icon_id") || str.equals(vDE.Is)) {
            com.bytedance.sdk.component.adexpress.Is.vDE.Is is = new com.bytedance.sdk.component.adexpress.Is.vDE.Is();
            is.Is(5);
            is.Is(eV());
            return is;
        }
        feP.Is RP = this.vDE.RP();
        if (RP == null || TextUtils.isEmpty(str) || !str.equals(RP.EM())) {
            VH.Is Is2 = VH.Is(str);
            if (Bm.vDE(this.vDE)) {
                com.bytedance.sdk.component.adexpress.Is.vDE.Is Is3 = Is(str, Is2);
                if (Is3 != null) {
                    return Is3;
                }
                com.bytedance.sdk.component.adexpress.Is.vDE.Is vDE2 = vDE(str, Is2);
                if (vDE2 != null) {
                    Log.d("ExpressClient", "interceptTemplate: hit fetch file cache url=".concat(str));
                    return vDE2;
                }
                com.bytedance.sdk.component.adexpress.Is.vDE.Is Eq2 = Eq(str, Is2);
                if (Eq2 != null) {
                    return Eq2;
                }
            }
            if (Is2 != VH.Is.IMAGE) {
                Iterator<YWK> it2 = this.vDE.ki().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    YWK next = it2.next();
                    if (!TextUtils.isEmpty(next.Is()) && !TextUtils.isEmpty(str)) {
                        String Is4 = next.Is();
                        if (Is4.startsWith(TournamentShareDialogURIBuilder.scheme)) {
                            Is4 = Is4.replaceFirst(TournamentShareDialogURIBuilder.scheme, "http");
                        }
                        if ((str.startsWith(TournamentShareDialogURIBuilder.scheme) ? str.replaceFirst(TournamentShareDialogURIBuilder.scheme, "http") : str).equals(Is4)) {
                            ywk = next;
                            break;
                        }
                    }
                }
            }
            if (Is2 != VH.Is.IMAGE && ywk == null) {
                return com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Is(str, Is2, "", EM());
            }
            com.bytedance.sdk.component.adexpress.Is.vDE.Is is2 = new com.bytedance.sdk.component.adexpress.Is.vDE.Is();
            is2.Is(5);
            is2.Is(Is(str, vDE.Is(this.vDE, str)));
            return is2;
        }
        com.bytedance.sdk.component.adexpress.Is.vDE.Is is3 = new com.bytedance.sdk.component.adexpress.Is.vDE.Is();
        is3.Is(5);
        WebResourceResponse eV = eV(str);
        is3.Is(eV);
        com.bytedance.sdk.openadsdk.core.EM.Is.Is().Is(eV != null);
        return is3;
    }

    private com.bytedance.sdk.component.adexpress.Is.vDE.Is Is(String str, VH.Is is) {
        aW.Is rJU;
        JSONArray Is2;
        aW YOp = this.vDE.YOp();
        if (!(YOp == null || (rJU = YOp.rJU()) == null || (Is2 = rJU.Is()) == null || Is2.length() <= 0)) {
            int i = 0;
            while (i < Is2.length()) {
                if (!TextUtils.equals(Eq.Is(Is2.optString(i), com.bytedance.sdk.openadsdk.core.settings.vZ.eC().AE()), str) || is != VH.Is.IMAGE) {
                    i++;
                } else {
                    com.bytedance.sdk.component.adexpress.Is.vDE.Is is2 = new com.bytedance.sdk.component.adexpress.Is.vDE.Is();
                    is2.Is(5);
                    is2.Is(Is(str, com.bytedance.sdk.component.utils.eV.Is(str)));
                    return is2;
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.Is.vDE.Is Is(JSONArray jSONArray, String str, VH.Is is) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (TextUtils.equals(Eq.Is(jSONArray.optString(i), com.bytedance.sdk.openadsdk.core.settings.vZ.eC().AE()), str)) {
                    com.bytedance.sdk.component.adexpress.Is.vDE.Is is2 = new com.bytedance.sdk.component.adexpress.Is.vDE.Is();
                    is2.Is(5);
                    is2.Is(EM(str, is));
                    return is2;
                }
            }
        }
        return null;
    }

    private WebResourceResponse Is(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream Is2 = EM.Is(str, str2);
            if (Is2 == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(VH.Is.IMAGE.Is(), dc.N, Is2);
            try {
                Is(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
                ySz.Is("ExpressClient", "get image WebResourceResponse error", th);
                return webResourceResponse;
            }
        } catch (Throwable th2) {
            th = th2;
            ySz.Is("ExpressClient", "get image WebResourceResponse error", th);
            return webResourceResponse;
        }
    }

    private void Is(long j, long j2, String str, int i) {
        PLq pLq = this.bTR;
        if (pLq != null && pLq.vDE() != null) {
            VH.Is Is2 = VH.Is(str);
            if (Is2 == VH.Is.HTML) {
                this.bTR.vDE().Is(str, j, j2, i);
            } else if (Is2 == VH.Is.JS) {
                this.bTR.vDE().vDE(str, j, j2, i);
            }
        }
    }

    private void Is(WebResourceResponse webResourceResponse) {
        if (webResourceResponse != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("Access-Control-Allow-Origin", Marker.ANY_MARKER);
            webResourceResponse.setResponseHeaders(hashMap);
        }
    }
}
