package com.bytedance.sdk.openadsdk.ySz.Is;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.common.vDE;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.VH;
import com.bytedance.sdk.openadsdk.core.widget.nO;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.bytedance.sdk.openadsdk.ySz.Da;
import com.bytedance.sdk.openadsdk.ySz.EM;
import com.bytedance.sdk.openadsdk.ySz.Eq;
import com.bytedance.sdk.openadsdk.ySz.bTR;
import com.bytedance.sdk.openadsdk.ySz.eV;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.z8;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private volatile boolean Bm;
    /* access modifiers changed from: private */
    public String Da;
    private C0093Is Dv;
    private final int EM;
    /* access modifiers changed from: private */
    public final feP Eq;
    private com.bytedance.sdk.openadsdk.core.vDE.Is ID;
    protected rJU Is;
    /* access modifiers changed from: private */
    @Nullable
    public com.bytedance.sdk.openadsdk.eAq.rJU PLq;
    /* access modifiers changed from: private */
    public final String VH;
    private AtomicBoolean YWK;
    /* access modifiers changed from: private */
    public vW bTR;
    /* access modifiers changed from: private */
    public boolean eAq;
    private final FrameLayout eV;
    /* access modifiers changed from: private */
    public Da nO;
    /* access modifiers changed from: private */
    @Nullable
    public nO rJU;
    /* access modifiers changed from: private */
    public AtomicBoolean sWS;
    /* access modifiers changed from: private */
    public VH uQ;
    private final Context vDE;
    /* access modifiers changed from: private */
    public volatile boolean vZ;
    private boolean ySz;

    /* renamed from: com.bytedance.sdk.openadsdk.ySz.Is.Is$Is  reason: collision with other inner class name */
    public interface C0093Is {
        void Is();
    }

    public Is(Context context, feP fep, int i, boolean z, FrameLayout frameLayout) {
        this(context, fep, i, z, frameLayout, false);
    }

    public Is(Context context, feP fep, int i, boolean z, FrameLayout frameLayout, boolean z2) {
        this.eAq = true;
        this.sWS = new AtomicBoolean(false);
        this.YWK = new AtomicBoolean(false);
        this.vDE = context;
        this.Eq = fep;
        this.EM = i;
        String Eq2 = sp.Eq(fep.yy().getDurationSlotType());
        this.Da = Eq2;
        int Is2 = sp.Is(Eq2);
        this.ySz = z2;
        if (z2) {
            this.Da = sp.vDE(Is2);
        }
        this.VH = SSI.vZ(fep);
        this.eV = frameLayout;
        Is(frameLayout);
        Is(Is2);
        Eq(z);
        bTR();
    }

    private void Eq(boolean z) {
        uQ vDE2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.Eq.GVh());
            jSONObject.put("log_extra", this.Eq.TO());
        } catch (Throwable unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.VH.vDE().Dv()) {
            bTR.Is(new bTR.Is() {
            });
        }
        Da Is2 = Da.Is(com.bytedance.sdk.openadsdk.core.uQ.Is(), this.Is.getWebView(), new Eq() {
            public void Is(String str, JSONObject jSONObject) {
                if (Is.this.bTR != null) {
                    Is.this.bTR.Is(str, jSONObject);
                }
            }
        }, new com.bytedance.sdk.openadsdk.ySz.Is() {
            public void Eq() {
                if (Is.this.bTR.Bm() != null) {
                    Is.this.bTR.Bm().Is(true);
                }
            }

            public EM Is() {
                String rJU = vDE.rJU();
                rJU.getClass();
                char c = 65535;
                switch (rJU.hashCode()) {
                    case 1653:
                        if (rJU.equals("2g")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1684:
                        if (rJU.equals(z8.a)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1715:
                        if (rJU.equals("4g")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1746:
                        if (rJU.equals("5g")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 3649301:
                        if (rJU.equals(z8.f5374b)) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return EM.TYPE_2G;
                    case 1:
                        return EM.TYPE_3G;
                    case 2:
                        return EM.TYPE_4G;
                    case 3:
                        return EM.TYPE_5G;
                    case 4:
                        return EM.TYPE_WIFI;
                    default:
                        return EM.TYPE_UNKNOWN;
                }
            }

            public void vDE() {
                Is.this.bTR.Eq(true);
                if (Is.this.PLq != null) {
                    Is.this.PLq.Is();
                }
            }

            public void Is(JSONObject jSONObject) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("is_new_playable", 1);
                    if (Is.this.Eq.BRw()) {
                        jSONObject2.put("is_pre_render", 1);
                    }
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                } catch (JSONException e) {
                    ySz.Eq("PlayableManager", e.getMessage());
                }
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(Is.this.Eq, Is.this.Da, "playable_track", jSONObject);
            }

            public void Is(int i, String str) {
                boolean unused = Is.this.eAq = false;
                if (i == 2 || i == 3 || i == 4) {
                    Is.this.Is(2, i);
                } else if (i == 5) {
                    Is.this.Is(3, i);
                } else {
                    Is.this.Is(1, 0);
                }
            }
        });
        this.nO = Is2;
        Is2.bTR(this.VH).eV(vDE.Is(com.bytedance.sdk.openadsdk.core.uQ.Is())).vDE(vDE.eV()).Is(vDE.Is()).EM(vDE.EM()).Eq(jSONObject).Eq(SSI.PLq(this.Eq)).EM(true).Is(z).Eq(false).Is(SSI.Dv(this.Eq)).vDE(SSI.Dv(this.Eq)).Is("sdkEdition", vDE.Eq()).eV(SSI.rJU(this.Eq)).rJU(this.Da);
        this.nO.Is(eV.vDE(this.vDE));
        Set<String> PLq2 = this.nO.PLq();
        final WeakReference weakReference = new WeakReference(this.nO);
        for (String next : PLq2) {
            if (!"subscribe_app_ad".equals(next) && !"adInfo".equals(next) && !"webview_time_track".equals(next) && !"download_app_ad".equals(next) && (vDE2 = this.bTR.vDE()) != null) {
                vDE2.Is(next, (com.bytedance.sdk.component.Is.eV<?, ?>) new com.bytedance.sdk.component.Is.eV<JSONObject, JSONObject>() {
                    public JSONObject Is(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.Is.rJU rju) {
                        try {
                            Da da = (Da) weakReference.get();
                            if (da == null) {
                                return null;
                            }
                            return da.EM(Is(), jSONObject);
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    private void bTR() {
        this.Is.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Is.eV(com.bytedance.sdk.openadsdk.core.uQ.Is(), this.bTR, this.Eq.GVh(), (PLq) null, true) {
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (Is.this.nO != null) {
                    Is.this.nO.VH(str);
                }
                if (Is.this.eAq) {
                    Is.this.Is(0, 0);
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), Is.this.Eq, Is.this.Da, "py_loading_success");
                }
            }

            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                boolean unused = Is.this.eAq = false;
                if (Is.this.nO != null) {
                    Is.this.nO.rJU(com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(Is.this.Eq));
                    Is.this.nO.Is(i, str, str2);
                }
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    boolean unused = Is.this.eAq = false;
                    if (Is.this.nO != null) {
                        Is.this.nO.rJU(com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(Is.this.Eq));
                        Is.this.nO.Is(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (Is.this.Eq.Zs() != null) {
                        if (!TextUtils.isEmpty(Is.this.Eq.Zs().OooOoOO())) {
                            if (Is.this.nO != null) {
                                Is.this.nO.nO(str);
                            }
                            String vZ = SSI.vZ(Is.this.Eq);
                            WebResourceResponse Is2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(Is.this.Eq.Zs().OooOoOO(), vZ, str);
                            if (Is2 == null) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            if (Is.this.nO != null) {
                                Is.this.nO.PLq(str);
                            }
                            return Is2;
                        }
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    boolean unused = Is.this.eAq = false;
                    if (Is.this.nO != null && webResourceError != null) {
                        Is.this.nO.rJU(com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(Is.this.Eq));
                        Is.this.nO.Is(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                    }
                }
            }
        });
        this.Is.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.bTR) {
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (Is.this.rJU != null && Is.this.rJU.getVisibility() == 0) {
                    Is.this.rJU.setProgress(i);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is(this.vDE).Is(false).vDE(false).Is(this.Is.getWebView());
        rJU rju = this.Is;
        rju.setUserAgentString(Dv.Is(rju.getWebView(), (int) BuildConfig.VERSION_CODE));
        this.Is.setMixedContentMode(0);
    }

    public void EM() {
        Da da = this.nO;
        if (da != null) {
            da.Zgl();
        }
        rJU rju = this.Is;
        if (rju != null) {
            rju.YWK();
        }
        vW vWVar = this.bTR;
        if (vWVar != null) {
            vWVar.eAq();
        }
        this.Is = null;
    }

    public boolean eV() {
        return this.vZ;
    }

    public boolean rJU() {
        vW vWVar = this.bTR;
        if (vWVar != null) {
            return vWVar.rJU();
        }
        return false;
    }

    public void vDE() {
        if (this.sWS.get() && this.nO != null) {
            ySz.Is("PlayableManager", "onResume() called");
            this.nO.Eq(true);
        }
    }

    public static void Is(feP fep, JSONObject jSONObject) {
        if (jSONObject != null && fep != null && SSI.vDE(fep) && fep.QnE()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
            } catch (JSONException unused) {
            }
        }
    }

    public void vDE(boolean z) {
        Da da = this.nO;
        if (da != null) {
            da.eV(z);
        }
    }

    private void Is(FrameLayout frameLayout) {
        rJU rju = new rJU(this.vDE);
        this.Is = rju;
        rju.eV();
        this.Is.setLayerType(2, (Paint) null);
        this.Is.setVisibility(4);
        this.Is.setBackgroundColor(-16777216);
        this.Is.setEnabled(true);
        this.Is.setTag(this.Da);
        this.Is.setMaterialMeta(this.Eq.rIP());
        this.Is.setLandingPage(true);
        frameLayout.addView(this.Is, new FrameLayout.LayoutParams(-1, -1));
        VH vh = new VH(this.vDE);
        this.uQ = vh;
        vh.Is(this.Eq, this.Da, this.ID, this.ySz);
        frameLayout.addView(this.uQ, new FrameLayout.LayoutParams(-1, -1));
        if (this.Eq.EHB()) {
            nO nOVar = new nO(this.vDE);
            this.rJU = nOVar;
            nOVar.vDE();
            frameLayout.addView(this.rJU, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private void Is(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 3);
        this.bTR = new vW(this.vDE);
        this.bTR.vDE(this.Is).Is(this.Eq).Is(com.bytedance.sdk.openadsdk.core.Da.Is.vDE.Is(this.Eq)).Eq(this.Eq.GVh()).EM(this.Eq.TO()).vDE(i).eV(this.Eq.pUl()).Is(this.Is).vDE(this.Da).Is((Map<String, Object>) hashMap).Is((com.bytedance.sdk.openadsdk.EM.EM.eV) new com.bytedance.sdk.openadsdk.EM.uQ(3, this.Da, this.Eq));
    }

    public void Eq() {
        if (this.sWS.get() && this.nO != null) {
            ySz.Is("PlayableManager", "onPause() called");
            this.nO.Eq(false);
        }
    }

    public void Is(boolean z, com.bytedance.sdk.openadsdk.eAq.rJU rju) {
        this.PLq = rju;
        this.nO.vDE(z);
        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().vDE(this.Eq);
        this.Is.a_(this.VH);
        Da da = this.nO;
        if (da != null) {
            da.rJU(com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(this.Eq));
            this.nO.Da(this.VH);
        }
    }

    public void Is() {
        boolean z;
        nO nOVar;
        if (!this.sWS.getAndSet(true)) {
            FrameLayout frameLayout = this.eV;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            ySz.Is("PlayableManager", "showPlayable() called with: hasLoading = [false], loadingViewIsHide = [" + this.Bm + d9.i.e);
            if (this.Bm || (nOVar = this.rJU) == null) {
                this.nO.Eq(true);
                vW vWVar = this.bTR;
                if (!(vWVar == null || vWVar.Bm() == null)) {
                    this.bTR.Bm().bTR();
                }
                z = false;
            } else {
                nOVar.vDE(this.Eq, this.EM);
                Da da = this.nO;
                if (da != null) {
                    da.vW();
                }
                z = true;
            }
            if (this.nO != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("webview_state", this.nO.Vf());
                    jSONObject2.put("has_loading", z);
                    jSONObject2.put("is_new_playable", 1);
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                    jSONObject.put("playable_event", "start_show_plb");
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.Eq, this.Da, "playable_track", jSONObject);
                this.nO.rJU(com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(this.Eq));
            }
            this.Is.setVisibility(0);
        }
    }

    public void Is(final int i, final int i2) {
        Da da;
        C0093Is is;
        if (!this.Bm) {
            this.Bm = true;
            ySz.Is("PlayableManager", C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "onHidePlayableLoading() called with: hideReason = [", "], errorDetail = [", d9.i.e));
            if (i == 2) {
                this.vZ = true;
                this.nO.Is(3);
            } else if (i == 1) {
                this.vZ = true;
                this.nO.Is(2);
            } else if (i == 3) {
                this.vZ = true;
                this.nO.Is(4);
            } else if (i == 0) {
                this.nO.Is(1);
            }
            if (this.vZ && (is = this.Dv) != null) {
                is.Is();
            }
            if (this.sWS.get() && (da = this.nO) != null) {
                da.Eq(true);
            }
            vW vWVar = this.bTR;
            if (!(vWVar == null || vWVar.Bm() == null)) {
                this.bTR.Bm().bTR();
            }
            nO nOVar = this.rJU;
            if (nOVar != null) {
                nOVar.post(new Runnable() {
                    public void run() {
                        if (Is.this.vZ) {
                            Is.this.uQ.setVisibility(0);
                            Is.this.Is(true);
                        }
                        Is.this.rJU.Eq();
                        if (Is.this.sWS.get()) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("remove_loading_page_type", i);
                                jSONObject2.put("remove_loading_page_reason", i2);
                                jSONObject2.put("playable_url", Is.this.VH);
                                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, Is.this.rJU.getDisplayDuration());
                                jSONObject2.put("is_new_playable", 1);
                                jSONObject.put("pag_json_data", jSONObject2.toString());
                                jSONObject.put("playable_event", "remove_loading_page");
                            } catch (Throwable unused) {
                            }
                            com.bytedance.sdk.openadsdk.EM.Eq.vDE(Is.this.Eq, Is.this.Da, "playable_track", jSONObject);
                        }
                    }
                });
            }
        }
    }

    public void Is(boolean z) {
        Da da = this.nO;
        if (da != null) {
            da.Is(z);
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.Is is) {
        this.ID = is;
        nO nOVar = this.rJU;
        if (!(nOVar == null || nOVar.getDownloadButton() == null)) {
            com.bytedance.sdk.openadsdk.core.eV.Da downloadButton = this.rJU.getDownloadButton();
            downloadButton.setOnClickListener(is);
            downloadButton.setOnTouchListener(is);
        }
        VH vh = this.uQ;
        if (vh != null) {
            vh.setClickListener(is);
        }
    }

    public void Is(C0093Is is) {
        this.Dv = is;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        vW vWVar = this.bTR;
        if (vWVar != null) {
            vWVar.Is(vde);
        }
    }
}
