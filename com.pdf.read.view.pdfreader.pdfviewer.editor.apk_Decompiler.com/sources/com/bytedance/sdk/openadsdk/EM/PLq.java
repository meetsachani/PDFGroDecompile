package com.bytedance.sdk.openadsdk.EM;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.bTR.vDE.Eq;
import com.bytedance.sdk.component.utils.Bm;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.bTR;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.bytedance.sdk.openadsdk.rJU.vDE;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.bytedance.sdk.openadsdk.ySz.Da;
import com.google.logging.type.LogSeverity;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class PLq {
    private static final int[] Eq = {10, 30, 50, 75, 100};
    private eV Ayh;
    private String Bm;
    private final AtomicBoolean Da;
    /* access modifiers changed from: private */
    public final feP DaZ;
    private volatile long Dr;
    private Da Dv;
    private int EM;
    private long HO;
    private Da ID;
    public rJU.Is Is;
    private final boolean JB;
    private nO Ki;
    private final AtomicInteger OD;
    private int PLq;
    private volatile long SFV;
    /* access modifiers changed from: private */
    public String SSI;
    private boolean Tf;
    private long UJ;
    private final AtomicBoolean UYW;
    private final AtomicBoolean VH;
    private boolean Vf;
    /* access modifiers changed from: private */
    public int Xfp;
    private rJU YWK;
    private final AtomicBoolean Zc;
    private WeakReference<WebView> Zgl;
    private long aW;
    private final AtomicBoolean bTR;
    private long by;
    private boolean eAq;
    private long eV;
    /* access modifiers changed from: private */
    public int feP;
    private long hi;
    private long iEF;
    /* access modifiers changed from: private */
    public final AtomicInteger jT;
    private String lc;
    private final AtomicBoolean nO;
    private volatile long oGK;
    private final AtomicBoolean pM;
    private final AtomicInteger qE;
    private volatile long qeX;
    private int rJU;
    private String sIi;
    private volatile int sO;
    private final Context sWS;
    private boolean sp;
    private boolean uQ;
    AtomicBoolean vDE;
    private int vNj;
    private long vW;
    private String vZ;
    private boolean ySz;
    private long zN;

    public class Is {
        private Is() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int intValue = Float.valueOf(str).intValue();
                if (intValue > 100) {
                    i = 100;
                } else if (intValue >= 0) {
                    i = intValue;
                }
            } catch (Throwable unused) {
            }
            PLq.this.jT.set(i);
        }
    }

    public PLq(feP fep, WebView webView, nO nOVar, int i) {
        this(fep, webView);
        this.Ki = nOVar;
        this.vNj = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.DaZ;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean VH() {
        /*
            r1 = this;
            boolean r0 = r1.Vf
            if (r0 == 0) goto L_0x0010
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r1.DaZ
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.SSI()
            if (r0 == 0) goto L_0x0010
            r0 = 1
            return r0
        L_0x0010:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.EM.PLq.VH():boolean");
    }

    private int nO() {
        WeakReference<WebView> weakReference = this.Zgl;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                return (copyBackForwardList == null || copyBackForwardList.getCurrentIndex() != 0) ? 0 : 1;
            } catch (Throwable unused) {
            }
        }
    }

    public void Da() {
        if ((!"landingpage".equals(this.SSI) && !"landingpage_endcard".equals(this.SSI) && !"landingpage_split_screen".equals(this.SSI) && !"landingpage_direct".equals(this.SSI) && !"aggregate_page".equals(this.SSI) && !"landingpage_split_ceiling".equals(this.SSI)) || this.rJU != 2) {
            return;
        }
        if (this.zN > 0 || !Eq()) {
            long currentTimeMillis = System.currentTimeMillis() - Math.max(this.hi, this.zN);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.rJU);
                jSONObject.put("max_scroll_percent", this.jT.get());
                jSONObject.put("jump_times", this.qE.getAndSet(0));
                jSONObject.put("click_times", this.OD.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            this.nO.set(true);
            Is("stay_page", jSONObject, Math.min(currentTimeMillis, 600000));
            vDE.Is().Is("landingPause", this.DaZ, this.lc);
        }
    }

    public void bTR() {
        if (this.by == 0) {
            this.by = System.currentTimeMillis();
        }
        this.hi = System.currentTimeMillis();
        if ("landingpage".equals(this.SSI) || "landingpage_endcard".equals(this.SSI) || "landingpage_split_screen".equals(this.SSI) || "landingpage_direct".equals(this.SSI) || "aggregate_page".equals(this.SSI)) {
            if (this.pM.compareAndSet(false, true)) {
                vDE.Is().Is("landingStart", this.DaZ, this.lc);
            } else {
                vDE.Is().Is("landingContinue", this.DaZ, this.lc);
            }
        }
        if (ID.rJU(this.DaZ) || ID.vDE(this.DaZ)) {
            Is(true, SystemClock.elapsedRealtime());
        }
    }

    public void rJU() {
        if (VH() && this.Dr > 0 && this.SFV > 0 && !this.Zc.getAndSet(true)) {
            Eq.vDE(this.SFV - this.Dr, this.DaZ, this.sIi, (String) null);
        }
    }

    public void EM() {
        if (VH()) {
            this.qeX = SystemClock.elapsedRealtime();
            Eq.Is(this.DaZ, this.sIi);
        }
    }

    public boolean Eq() {
        return this.Vf;
    }

    public void eV() {
        if (VH()) {
            this.Dr = SystemClock.elapsedRealtime();
            rJU();
        }
    }

    public eV vDE() {
        return this.Ayh;
    }

    public void Eq(boolean z) {
        this.Vf = z;
    }

    public PLq vDE(boolean z) {
        this.sp = z;
        return this;
    }

    public PLq(feP fep, WebView webView) {
        this(fep, webView, false);
    }

    private String Eq(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public feP Is() {
        return this.DaZ;
    }

    public void vDE(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.sIi = str;
        }
    }

    public PLq(feP fep, WebView webView, boolean z) {
        this.EM = 0;
        this.eV = -1;
        this.rJU = 1;
        this.bTR = new AtomicBoolean(false);
        this.Da = new AtomicBoolean(false);
        this.VH = new AtomicBoolean(false);
        this.nO = new AtomicBoolean(false);
        this.PLq = -1;
        this.ySz = false;
        this.feP = 0;
        this.vDE = new AtomicBoolean(false);
        this.SSI = "landingpage";
        this.hi = 0;
        this.zN = 0;
        this.aW = 0;
        this.vW = 0;
        this.by = 0;
        this.Tf = false;
        this.JB = false;
        this.jT = new AtomicInteger(0);
        this.sp = false;
        this.Vf = false;
        this.oGK = 0;
        this.qE = new AtomicInteger(0);
        this.OD = new AtomicInteger(0);
        this.UYW = new AtomicBoolean(false);
        this.sO = 0;
        this.vNj = -1;
        this.Zc = new AtomicBoolean(false);
        this.pM = new AtomicBoolean(false);
        Context Is2 = uQ.Is();
        this.sWS = Is2;
        this.DaZ = fep;
        if (webView != null) {
            this.ySz = z;
            WeakReference<WebView> weakReference = new WeakReference<>(webView);
            this.Zgl = weakReference;
            WebView webView2 = weakReference.get();
            if (webView2 != null) {
                if (fep != null && fep.nr()) {
                    rJU rju = new rJU(webView2, fep, Is2, this.ySz);
                    this.YWK = rju;
                    this.Is = rju.Eq();
                }
                if (fep != null && fep.rmy() && vZ.eC().sJ()) {
                    this.Dv = new Da(fep, webView, this.ySz);
                }
                if (webView instanceof com.bytedance.sdk.component.VH.eV) {
                    this.UJ = ((com.bytedance.sdk.component.VH.eV) webView2).Is;
                } else {
                    this.UJ = System.currentTimeMillis();
                }
                try {
                    webView2.addJavascriptInterface(new Is(), "JS_LANDING_PAGE_LOG_OBJ");
                } catch (Exception e) {
                    ySz.Is("LandingPageLog", "addJavascriptInterface exception", e);
                }
                if (!(fep == null || fep.sgz() == null)) {
                    this.eV = fep.sgz().optLong("page_id", -1);
                }
                this.lc = String.valueOf(SystemClock.elapsedRealtime());
            }
        }
    }

    public void EM(boolean z) {
        WeakReference<WebView> weakReference = this.Zgl;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e) {
                ySz.Is("LandingPageLog", "removeJavascriptInterface exception", e);
            }
        }
        if (this.Da.compareAndSet(false, true)) {
            Is(z, "1");
            if (this.sp) {
                Eq.Is(this.DaZ, this.SSI, System.currentTimeMillis() - this.by, this.vNj, nO());
            }
        } else if (this.rJU == 2 && !this.nO.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.rJU);
                jSONObject.put("max_scroll_percent", this.jT.get());
                jSONObject.put("jump_times", this.qE.getAndSet(0));
                jSONObject.put("click_times", this.OD.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            Is("stay_page", jSONObject, 0);
        }
        if ("landingpage".equals(this.SSI) || "landingpage_endcard".equals(this.SSI) || "landingpage_split_screen".equals(this.SSI) || "landingpage_direct".equals(this.SSI) || "aggregate_page".equals(this.SSI) || "landingpage_split_ceiling".equals(this.SSI)) {
            vDE.Is().Is("landingFinish", this.DaZ, this.lc);
        }
    }

    public void Is(boolean z) {
        if (z) {
            this.feP = 1;
        }
    }

    public void Is(nO nOVar) {
        this.Ki = nOVar;
    }

    public void vDE(WebView webView, String str, boolean z) {
        Da da = this.Dv;
        if (da != null && z) {
            da.Is(webView, str);
        }
    }

    public void Is(long j) {
        this.zN = j;
    }

    public void Is(String str) {
        if (!TextUtils.isEmpty(str)) {
            rJU rju = this.YWK;
            if (rju != null) {
                rju.Is(str);
            }
            Da da = this.Dv;
            if (da != null) {
                da.Eq(str);
            }
            this.SSI = str;
        }
    }

    public void vDE(int i) {
        rJU rju = this.YWK;
        if (rju != null && this.uQ) {
            rju.Is(i);
        }
    }

    public void Is(int i) {
        this.vNj = i;
    }

    public void Is(eV eVVar) {
        this.Ayh = eVVar;
    }

    public void Is(Da da) {
        this.ID = da;
    }

    public void Is(WebView webView, int i) {
        if (webView != null) {
            if (this.oGK == 0) {
                this.oGK = SystemClock.elapsedRealtime();
            }
            if (this.aW == 0 && i > 0) {
                this.aW = System.currentTimeMillis();
            } else if (this.vW == 0 && i == 100) {
                this.vW = System.currentTimeMillis();
            }
            if (this.EM != Eq.length && ("landingpage".equals(this.SSI) || "landingpage_endcard".equals(this.SSI) || "landingpage_split_screen".equals(this.SSI) || "landingpage_direct".equals(this.SSI) || "aggregate_page".equals(this.SSI))) {
                int i2 = this.EM;
                while (true) {
                    int[] iArr = Eq;
                    if (i2 >= iArr.length || i < iArr[this.EM]) {
                        break;
                    }
                    int i3 = i2 + 1;
                    this.EM = i3;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("url", webView.getUrl());
                        long j = this.eV;
                        if (j != -1) {
                            jSONObject.put("page_id", j);
                        }
                        jSONObject.putOpt("render_type", "h5");
                        jSONObject.putOpt("render_type_2", 0);
                        jSONObject.put("pct", iArr[i2]);
                    } catch (Exception unused) {
                    }
                    Is("progress_load_finish", jSONObject);
                    i2 = i3;
                }
            }
            if (i == 100) {
                Is(false, SystemClock.elapsedRealtime());
                Is(webView.getUrl(), NotificationCompat.CATEGORY_PROGRESS, Math.min(this.vW - this.aW, 600000));
            }
        }
    }

    private void Is(String str, String str2, long j) {
        if (this.VH.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int indexOf = str.indexOf(38, 200);
                    int i = LogSeverity.NOTICE_VALUE;
                    if (indexOf == -1 || indexOf > 300) {
                        indexOf = str.indexOf(63);
                    }
                    if (indexOf != -1) {
                        if (indexOf <= 300) {
                            i = indexOf;
                        }
                    }
                    str = str.substring(0, i);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            Is("load_finish_progress", jSONObject, j);
        }
    }

    public void Is(WebView webView, String str, Bitmap bitmap, boolean z, int i) {
        this.uQ = z;
        this.Xfp++;
        rJU rju = this.YWK;
        if (rju != null && z) {
            rju.vDE(str);
            this.YWK.vDE();
        }
        Da da = this.Dv;
        if (da != null && z) {
            da.Is(str, i);
        }
        WeakReference<WebView> weakReference = this.Zgl;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList copyBackForwardList = webView2.copyBackForwardList();
                if (copyBackForwardList != null && copyBackForwardList.getCurrentIndex() > this.sO) {
                    this.qE.incrementAndGet();
                }
                this.sO = copyBackForwardList.getCurrentIndex();
            } catch (Exception e) {
                ySz.Is("LandingPageLog", "copyBackForwardList exception", e);
            }
        }
        if (this.oGK == 0) {
            this.oGK = SystemClock.elapsedRealtime();
        }
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.eV();
        }
        if (this.bTR.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.vNj;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            Is("load_start", jSONObject);
        }
    }

    public void Is(WebView webView, String str, boolean z) {
        WebView webView2 = webView;
        String str2 = str;
        boolean z2 = z;
        boolean z3 = false;
        Is(false, SystemClock.elapsedRealtime());
        rJU rju = this.YWK;
        if (rju != null && z2) {
            rju.Is();
        }
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.rJU();
        }
        Da da = this.Dv;
        if (da != null && z2) {
            da.Is(str2);
        }
        if (webView2 != null && !this.Tf && this.sp) {
            this.Tf = true;
            Bm.Is(webView2, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.Da.compareAndSet(false, true)) {
            if (this.rJU != 3) {
                this.rJU = 2;
            }
            this.hi = System.currentTimeMillis();
            if (this.rJU == 2) {
                z3 = true;
            }
            int nO2 = nO();
            if (z3) {
                String str3 = "preload_h5_type";
                String str4 = "url";
                long j = this.vW - this.aW;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.PLq);
                    jSONObject.put("error_msg", this.vZ);
                    jSONObject.put("error_url", this.Bm);
                    int i = this.vNj;
                    if (i >= 0) {
                        jSONObject.put("preload_status", i);
                    }
                    jSONObject.put("first_page", nO2);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put(str4, this.DaZ.iM());
                    jSONObject.put(str3, this.DaZ.aW());
                } catch (Exception unused) {
                }
                Is(z, "0");
                long min = Math.min(j, 600000);
                Is("load_finish", jSONObject, min);
                if (VH()) {
                    this.SFV = SystemClock.elapsedRealtime();
                    rJU();
                    Eq.Is(this.DaZ, this.sIi, this.SFV - this.qeX);
                }
                Is(str, "load_finish", min);
                nO nOVar = this.Ki;
                if (nOVar != null) {
                    nOVar.Is(nO2);
                    return;
                }
                return;
            }
            boolean z4 = z2;
            String str5 = "preload_h5_type";
            String str6 = "url";
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.PLq);
                jSONObject2.put("error_msg", this.vZ);
                jSONObject2.put("error_url", this.Bm);
                jSONObject2.put("first_page", nO2);
                int i2 = this.vNj;
                if (i2 >= 0) {
                    jSONObject2.put("preload_status", i2);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put(str6, this.DaZ.iM());
                jSONObject2.put(str5, this.DaZ.aW());
            } catch (Exception unused2) {
            }
            Is(z4, "2");
            Is("load_fail", jSONObject2);
            if (VH()) {
                Eq.Is(this.DaZ, this.sIi, SystemClock.elapsedRealtime() - this.qeX, this.PLq, this.vZ, this.Bm);
            }
            if (this.eAq) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                Is("load_fail_main", jSONObject2);
            }
        }
    }

    public void Is(WebView webView, int i, String str, String str2, String str3, boolean z) {
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.Is((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.rJU != 2) {
            this.rJU = 3;
        }
        this.PLq = i;
        this.vZ = str;
        this.Bm = str2;
        this.eAq = z;
    }

    public void Is(com.bytedance.sdk.component.VH.rJU rju) {
        int sIi2;
        Bitmap Is2;
        feP fep;
        if (("landingpage".equals(this.SSI) || "landingpage_endcard".equals(this.SSI) || "landingpage_split_screen".equals(this.SSI) || "landingpage_direct".equals(this.SSI) || "aggregate_page".equals(this.SSI)) && (sIi2 = uQ.EM().sIi()) != 0 && new Random().nextInt(100) + 1 <= sIi2 && rju != null && rju.getWebView() != null && rju.getVisibility() == 0 && (Is2 = Ayh.Is(rju)) != null && (fep = this.DaZ) != null) {
            Ayh.Is(fep, this.SSI, "landing_page_blank", Is2, rju.getUrl(), this.eV);
        }
    }

    private void Is(String str, JSONObject jSONObject) {
        Is(str, jSONObject, -1);
    }

    private void Is(String str, JSONObject jSONObject, long j) {
        if (this.sp && this.DaZ != null && !TextUtils.isEmpty(str)) {
            Da da = this.ID;
            final int sp2 = da != null ? da.sp() : -1;
            final JSONObject jSONObject2 = jSONObject;
            final String str2 = str;
            final long j2 = j;
            Eq.Is(System.currentTimeMillis(), this.DaZ, this.SSI, str, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                /* JADX WARNING: Can't wrap try/catch for region: R(12:2|3|(1:9)|10|(1:12)|13|(3:15|(1:17)(1:18)|19)|20|21|22|(3:23|24|(1:26))|27) */
                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x008e */
                /* JADX WARNING: Removed duplicated region for block: B:26:0x00a6 A[Catch:{ JSONException -> 0x00ab }] */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public org.json.JSONObject Is() {
                    /*
                        r8 = this;
                        org.json.JSONObject r0 = r2
                        r1 = 0
                        if (r0 == 0) goto L_0x00ac
                        com.bytedance.sdk.openadsdk.EM.PLq r0 = com.bytedance.sdk.openadsdk.EM.PLq.this     // Catch:{ JSONException -> 0x008e }
                        com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.DaZ     // Catch:{ JSONException -> 0x008e }
                        boolean r0 = com.bytedance.sdk.openadsdk.core.model.SSI.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r0)     // Catch:{ JSONException -> 0x008e }
                        org.json.JSONObject r2 = r2     // Catch:{ JSONException -> 0x008e }
                        java.lang.String r3 = "is_playable"
                        r4 = 0
                        r5 = 1
                        r2.put(r3, r0)     // Catch:{ JSONException -> 0x008e }
                        org.json.JSONObject r2 = r2     // Catch:{ JSONException -> 0x008e }
                        java.lang.String r3 = "usecache"
                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is r6 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is()     // Catch:{ JSONException -> 0x008e }
                        com.bytedance.sdk.openadsdk.EM.PLq r7 = com.bytedance.sdk.openadsdk.EM.PLq.this     // Catch:{ JSONException -> 0x008e }
                        com.bytedance.sdk.openadsdk.core.model.feP r7 = r7.DaZ     // Catch:{ JSONException -> 0x008e }
                        boolean r6 = r6.Is((com.bytedance.sdk.openadsdk.core.model.feP) r7)     // Catch:{ JSONException -> 0x008e }
                        r2.put(r3, r6)     // Catch:{ JSONException -> 0x008e }
                        if (r0 == 0) goto L_0x004c
                        java.lang.String r0 = "load_finish"
                        java.lang.String r2 = r3     // Catch:{ JSONException -> 0x008e }
                        boolean r0 = r0.equals(r2)     // Catch:{ JSONException -> 0x008e }
                        if (r0 != 0) goto L_0x0043
                        java.lang.String r0 = "load_fail"
                        java.lang.String r2 = r3     // Catch:{ JSONException -> 0x008e }
                        boolean r0 = r0.equals(r2)     // Catch:{ JSONException -> 0x008e }
                        if (r0 == 0) goto L_0x004c
                    L_0x0043:
                        org.json.JSONObject r0 = r2     // Catch:{ JSONException -> 0x008e }
                        java.lang.String r2 = "playable_has_show"
                        int r3 = r4     // Catch:{ JSONException -> 0x008e }
                        r0.put(r2, r3)     // Catch:{ JSONException -> 0x008e }
                    L_0x004c:
                        com.bytedance.sdk.openadsdk.EM.PLq r0 = com.bytedance.sdk.openadsdk.EM.PLq.this     // Catch:{ JSONException -> 0x008e }
                        com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.DaZ     // Catch:{ JSONException -> 0x008e }
                        boolean r0 = com.bytedance.sdk.openadsdk.vZ.Is.Eq(r0)     // Catch:{ JSONException -> 0x008e }
                        if (r0 == 0) goto L_0x0073
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x008e }
                        r0.<init>()     // Catch:{ JSONException -> 0x008e }
                        java.lang.String r2 = "is_lp_pre_render"
                        com.bytedance.sdk.openadsdk.EM.PLq r3 = com.bytedance.sdk.openadsdk.EM.PLq.this     // Catch:{ JSONException -> 0x008e }
                        int r3 = r3.feP     // Catch:{ JSONException -> 0x008e }
                        r0.put(r2, r3)     // Catch:{ JSONException -> 0x008e }
                        org.json.JSONObject r2 = r2     // Catch:{ JSONException -> 0x008e }
                        java.lang.String r3 = "pag_json_data"
                        java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x008e }
                        r2.put(r3, r0)     // Catch:{ JSONException -> 0x008e }
                    L_0x0073:
                        java.lang.String r0 = "stay_page"
                        java.lang.String r2 = r3     // Catch:{ JSONException -> 0x008e }
                        boolean r0 = r0.equals(r2)     // Catch:{ JSONException -> 0x008e }
                        if (r0 == 0) goto L_0x008e
                        org.json.JSONObject r0 = r2     // Catch:{ JSONException -> 0x008e }
                        java.lang.String r2 = "first_page"
                        com.bytedance.sdk.openadsdk.EM.PLq r3 = com.bytedance.sdk.openadsdk.EM.PLq.this     // Catch:{ JSONException -> 0x008e }
                        int r3 = r3.Xfp     // Catch:{ JSONException -> 0x008e }
                        if (r3 <= r5) goto L_0x008a
                        goto L_0x008b
                    L_0x008a:
                        r4 = r5
                    L_0x008b:
                        r0.put(r2, r4)     // Catch:{ JSONException -> 0x008e }
                    L_0x008e:
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00ac }
                        r0.<init>()     // Catch:{ JSONException -> 0x00ac }
                        java.lang.String r1 = "ad_extra_data"
                        org.json.JSONObject r2 = r2     // Catch:{ JSONException -> 0x00ab }
                        java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x00ab }
                        r0.put(r1, r2)     // Catch:{ JSONException -> 0x00ab }
                        long r1 = r5     // Catch:{ JSONException -> 0x00ab }
                        r3 = 0
                        int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                        if (r3 <= 0) goto L_0x00ab
                        java.lang.String r3 = "duration"
                        r0.put(r3, r1)     // Catch:{ JSONException -> 0x00ab }
                    L_0x00ab:
                        r1 = r0
                    L_0x00ac:
                        com.bytedance.sdk.openadsdk.EM.PLq r0 = com.bytedance.sdk.openadsdk.EM.PLq.this
                        java.lang.String unused = r0.SSI
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.EM.PLq.AnonymousClass1.Is():org.json.JSONObject");
                }
            });
        }
    }

    public void Is(MotionEvent motionEvent) {
        rJU rju = this.YWK;
        if (rju != null && this.uQ) {
            rju.Is(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.oGK == 0) {
            return;
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.OD.incrementAndGet();
            if (!this.UYW.getAndSet(true)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.DaZ.iM());
                } catch (JSONException unused) {
                }
                Is("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.oGK, 0));
            }
        }
    }

    public void Is(String str, boolean z) {
        rJU rju = this.YWK;
        if (rju != null && z) {
            rju.Eq(str);
        }
        Da da = this.Dv;
        if (da != null && z) {
            da.vDE(str);
        }
    }

    private void Is(boolean z, final String str) {
        if (z) {
            final int nO2 = nO();
            Eq.Is((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("sendPrefLog") {
                public void run() {
                    try {
                        bTR iEF = uQ.EM().iEF();
                        boolean Is2 = PLq.this.Is(iEF, str);
                        if (Is2) {
                            if (!TextUtils.isEmpty(bTR.vDE)) {
                                PLq.this.Is(nO2, str);
                            } else if (!TextUtils.isEmpty(iEF.Eq) && Is2) {
                                String str = iEF.Eq;
                                com.bytedance.sdk.component.bTR.vDE.vDE Eq2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
                                Eq2.vDE(str);
                                HashMap hashMap = new HashMap();
                                hashMap.put("content-type", "application/json; charset=utf-8");
                                Eq2.EM(hashMap);
                                Eq2.Is(9);
                                Eq2.Is("sendPrefLog");
                                Eq2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                                    public void Is(Eq eq, IOException iOException) {
                                    }

                                    public void Is(Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                                        try {
                                            bTR.vDE = vde.EM();
                                            AnonymousClass2 r2 = AnonymousClass2.this;
                                            PLq.this.Is(nO2, str);
                                        } catch (Exception e) {
                                            ySz.Is("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                                        }
                                    }
                                });
                            }
                        }
                    } catch (Throwable th) {
                        ySz.Eq(th.getMessage(), new Object[0]);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void Is(int i, String str) {
        try {
            if (!TextUtils.isEmpty(bTR.vDE)) {
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder(bTR.vDE);
                jSONObject.putOpt(BidResponsedEx.KEY_CID, Is().GVh());
                jSONObject.putOpt("ad_id", Is().GVh());
                jSONObject.put("log_extra", Is().TO());
                sp.Is(sb, "\"/** adInfo **/\"", jSONObject.toString());
                sp.Is(sb, "\"/** first_page **/\"", String.valueOf(i));
                String str2 = "0";
                sp.Is(sb, "\"/** ix_to_externalurl **/\"", this.eV != -1 ? "1" : str2);
                if (this.vNj == 2) {
                    str2 = "2";
                }
                sp.Is(sb, "\"/** preload_status **/\"", str2);
                sp.Is(sb, "\"/** scene_state **/\"", str);
                sp.Is(sb, "\"/** web_init_time **/\"", String.valueOf(this.UJ));
                sp.Is(sb, "\"/** channel_name **/\"", "\"" + Is().kGI() + "\"");
                sp.Is(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
                sp.Is(sb, "\"/** web_url **/\"", "\"" + Is().iM() + "\"");
                String sb2 = sb.toString();
                if (!TextUtils.isEmpty(sb2)) {
                    final String Eq2 = Eq(sb2);
                    WeakReference<WebView> weakReference = this.Zgl;
                    final WebView webView = weakReference != null ? weakReference.get() : null;
                    if (!TextUtils.isEmpty(Eq2) && webView != null) {
                        jT.Is((Runnable) new Runnable() {
                            public void run() {
                                Bm.Is(webView, Eq2);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            ySz.Eq(th.getMessage(), new Object[0]);
        }
    }

    /* access modifiers changed from: private */
    public boolean Is(bTR btr, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c = 0;
                    break;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    c = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return btr.EM;
            case 1:
                return btr.eV;
            case 2:
                return btr.rJU;
            default:
                return false;
        }
    }

    public void Is(boolean z, long j) {
        if (z) {
            this.HO = j;
        } else {
            this.iEF = j;
        }
        if (this.HO > 0 && this.iEF > 0 && this.uQ && this.vDE.compareAndSet(false, true)) {
            Is(this.DaZ, this.SSI, this.iEF - this.HO, this.feP);
        }
    }

    public static void Is(feP fep, String str, long j, int i) {
        final int i2 = i;
        final feP fep2 = fep;
        final long j2 = j;
        final String str2 = str;
        Eq.Is(System.currentTimeMillis(), fep, str, "lp_feeling_duration", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_lp_pre_render", i2);
                    jSONObject3.put("meta_pre_render", fep2.SET() ? 1 : 0);
                    com.bytedance.sdk.openadsdk.core.model.uQ ySz = fep2.ySz();
                    if (ySz == null) {
                        ySz = new com.bytedance.sdk.openadsdk.core.model.uQ();
                    }
                    jSONObject3.put("pre_render_status", ySz.Eq());
                    jSONObject3.put("pre_render_use_gecko", ySz.vDE());
                    jSONObject3.put("pre_render_add_type", ySz.Is());
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}
