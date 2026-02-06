package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.Is.eAq;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Is;
import com.bytedance.sdk.openadsdk.PLq.Is.VH;
import com.bytedance.sdk.openadsdk.PLq.Is.nO;
import com.bytedance.sdk.openadsdk.PLq.Is.vZ;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.Da.sWS;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.eAq.Da;
import com.bytedance.sdk.openadsdk.eAq.PLq;
import com.bytedance.sdk.openadsdk.eAq.bTR;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.nO.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.HO;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.d9;
import com.ironsource.fl;
import com.ironsource.m5;
import com.ironsource.sdk.controller.f;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class vW implements com.bytedance.sdk.component.adexpress.eV.vDE, zN.Is, com.bytedance.sdk.openadsdk.nO.vDE {
    private static final Map<String, Boolean> VH;
    private uQ Ayh;
    private int Bm;
    private eV Da;
    private rJU DaZ;
    private com.bytedance.sdk.openadsdk.core.eAq.EM.vDE Dr;
    /* access modifiers changed from: private */
    public JSONObject Dv;
    boolean EM = false;
    boolean Eq = false;
    private JSONObject HO;
    /* access modifiers changed from: private */
    public feP ID;
    protected Map<String, Object> Is;
    private HashMap<String, nO> JB;
    /* access modifiers changed from: private */
    public String Ki;
    private Da OD;
    private String PLq;
    private Is SFV;
    private com.bytedance.sdk.openadsdk.eAq.eV SSI;
    private List<feP> Tf;
    private bTR UYW;
    private com.bytedance.sdk.openadsdk.eAq.vDE Vf;
    private com.bytedance.sdk.openadsdk.eAq.Is Xfp;
    /* access modifiers changed from: private */
    public int YWK;
    private Eq Zc;
    private boolean Zgl = false;
    private com.bytedance.sdk.openadsdk.eAq.Eq aW;
    /* access modifiers changed from: private */
    public String bTR;
    private boolean by = true;
    private WeakReference<View> eAq;
    private WeakReference<com.bytedance.sdk.component.VH.rJU> eV;
    private sWS feP;
    private JSONObject hi;
    private EM iEF;
    private boolean jT = false;
    private com.bytedance.sdk.openadsdk.nO.Eq nO;
    private boolean oGK = false;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.widget.Is.Is qE;
    private Context qeX;
    private final zN rJU;
    private boolean sO;
    private String sWS;
    private com.bytedance.sdk.openadsdk.EM.EM.eV sp;
    private boolean uQ = true;
    boolean vDE;
    private boolean vNj;
    private PLq vW;
    private String vZ;
    private com.bytedance.sdk.component.adexpress.vDE.PLq ySz;
    private com.bytedance.sdk.openadsdk.core.vDE.EM zN;

    public static class Eq implements Runnable {
        private final sWS Is;
        private final JSONObject vDE;

        public Eq(sWS sws, JSONObject jSONObject) {
            this.Is = sws;
            this.vDE = jSONObject;
        }

        public void run() {
            vW.vDE(this.Is, this.vDE);
        }
    }

    public interface Is {
        void Is();
    }

    public static class vDE {
        public JSONObject EM;
        public String Eq;
        public String Is;
        public int eV;
        public String vDE;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        VH = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public vW(Context context) {
        this.qeX = context;
        this.rJU = new zN(Looper.getMainLooper(), this);
    }

    private void Bm(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.EM.EM.eV eVVar;
        if (jSONObject != null && (eVVar = this.sp) != null) {
            eVVar.vDE(jSONObject);
        }
    }

    private boolean DaZ() {
        feP fep = this.ID;
        if (fep == null || fep.Rr() == null || SSI.vDE(this.ID) || this.jT || this.ID.Rr().optInt("parent_type") != 2) {
            return false;
        }
        int WE = this.ID.WE();
        if (WE != 8 && WE != 7) {
            return false;
        }
        this.jT = true;
        return true;
    }

    private Context Dv() {
        WeakReference<com.bytedance.sdk.component.VH.rJU> weakReference = this.eV;
        Activity Is2 = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.vDE.Is((View) this.eV.get());
        return Is2 == null ? this.qeX : Is2;
    }

    /* access modifiers changed from: private */
    public void HO() {
        sWS sws = this.feP;
        if (sws != null) {
            sws.Is();
        }
    }

    private static List<String> ID() {
        return Arrays.asList(new String[]{"appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds"});
    }

    private void SSI() {
        if (this.nO == null) {
            this.nO = com.bytedance.sdk.openadsdk.nO.Is.Is((com.bytedance.sdk.openadsdk.nO.vDE) this, this.ID);
        }
    }

    private JSONObject Xfp() {
        return vDE(this.ID);
    }

    private WebView YWK() {
        com.bytedance.sdk.component.VH.rJU rju;
        WeakReference<com.bytedance.sdk.component.VH.rJU> weakReference = this.eV;
        if (weakReference == null || (rju = weakReference.get()) == null) {
            return null;
        }
        return rju.getWebView();
    }

    private void eAq(JSONObject jSONObject) throws Exception {
        feP fep;
        if (!this.sO || (fep = this.ID) == null || !fep.lP()) {
            Is(jSONObject, this.ID);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        jSONObject.put("adInfos", jSONArray);
        for (feP Is2 : this.ID.Mu()) {
            JSONObject jSONObject2 = new JSONObject();
            Is(jSONObject2, Is2);
            jSONArray.put(jSONObject2);
        }
    }

    private void feP() {
        PLq pLq = this.vW;
        if (pLq != null) {
            pLq.vDE();
        }
    }

    private void iEF() {
        if (this.qeX != null && !TextUtils.isEmpty(uQ.EM().Tf())) {
            TTWebsiteActivity.Is(this.qeX, this.ID, this.Ki);
        }
    }

    private void sWS(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.eAq.Eq eq = this.aW;
        if (eq != null && jSONObject != null) {
            eq.Is(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
        }
    }

    private JSONObject uQ() {
        try {
            View view = this.eAq.get();
            View view2 = this.eV.get();
            if (view != null) {
                if (view2 != null) {
                    int[] vDE2 = Ayh.vDE(view);
                    int[] vDE3 = Ayh.vDE(view2);
                    if (vDE2 != null) {
                        if (vDE3 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("x", Ayh.Eq(uQ.Is(), (float) (vDE2[0] - vDE3[0])));
                            jSONObject.put("y", Ayh.Eq(uQ.Is(), (float) (vDE2[1] - vDE3[1])));
                            jSONObject.put("w", Ayh.Eq(uQ.Is(), (float) view.getWidth()));
                            jSONObject.put("h", Ayh.Eq(uQ.Is(), (float) view.getHeight()));
                            jSONObject.put("isExist", true);
                            return jSONObject;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private void vZ(JSONObject jSONObject) throws Exception {
        if (!TextUtils.isEmpty(SSI.PLq(this.ID))) {
            jSONObject.put("playable_style", SSI.PLq(this.ID));
        }
    }

    private void ySz() {
        PLq pLq = this.vW;
        if (pLq != null) {
            pLq.Is();
        }
    }

    public void Da() {
        sWS sws = this.feP;
        if (sws != null) {
            sws.vDE();
        }
    }

    public void PLq() {
        DaZ();
    }

    public boolean VH() {
        return this.oGK;
    }

    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            eAq(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            vDE(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public void bTR() {
        com.bytedance.sdk.openadsdk.eAq.Eq eq;
        if (!this.vNj || (eq = this.aW) == null) {
            Context context = this.qeX;
            if ((context instanceof Activity) && HO.Is((Activity) context)) {
                ((Activity) this.qeX).finish();
                return;
            }
            return;
        }
        eq.Is();
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    vW.this.YWK(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void chooseAdResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("video_choose");
            long optLong = jSONObject.optLong("video_choose_duration");
            Da da = this.OD;
            if (da != null) {
                da.Is(optInt, optLong);
            }
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    vW.this.eV(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            ySz(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        uQ(jSONObject);
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.HO.toString();
        }
        try {
            JSONObject Is2 = com.bytedance.sdk.openadsdk.core.Da.Is.vDE.Is(this.HO, new JSONObject(str));
            return Is2 == null ? this.HO.toString() : Is2.toString();
        } catch (Exception unused) {
            return this.HO.toString();
        }
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        Is("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.HO;
            if (jSONObject != null) {
                jSONObject.put("setting", Xfp());
                feP fep = this.ID;
                if (!(fep == null || fep.vAr() == null)) {
                    this.HO.put("dynamic_configs", this.ID.vAr());
                }
                feP fep2 = this.ID;
                if (fep2 != null) {
                    this.HO.put(ShareConstants.MEDIA_EXTENSION, fep2.IKr());
                }
            }
            Is("getTemplateInfo", false);
            return this.HO.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @JavascriptInterface
    public void initRenderFinish() {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                if (vW.this.qE != null) {
                    vW.this.qE.Is();
                }
            }
        });
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Eq eq = this.Zc;
            if (eq != null) {
                jT.vDE((Runnable) eq);
            }
            Eq eq2 = new Eq(this.feP, jSONObject);
            this.Zc = eq2;
            jT.Is((Runnable) eq2);
        } catch (Exception unused) {
            ySz.Eq("TTAD.AndroidObject", "");
        }
    }

    public boolean nO() {
        feP fep = this.ID;
        if (fep != null && fep.rQ() == 1) {
            return true;
        }
        return false;
    }

    public boolean rJU() {
        return this.Eq;
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            ID(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void skipVideo() {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                vW.this.HO();
            }
        });
    }

    @JavascriptInterface
    public void videoFrameChanged(String str) {
        if (this.UYW != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Bm bm = new Bm();
                JSONObject optJSONObject = jSONObject.optJSONObject("videoInfo");
                if (optJSONObject != null) {
                    double optDouble = optJSONObject.optDouble("x");
                    double optDouble2 = optJSONObject.optDouble("y");
                    double optDouble3 = optJSONObject.optDouble("width");
                    double optDouble4 = optJSONObject.optDouble("height");
                    if (Dv(optJSONObject)) {
                        bm.Is((float) optJSONObject.optDouble("borderRadiusTopLeft"));
                        bm.vDE((float) optJSONObject.optDouble("borderRadiusTopRight"));
                        bm.Eq((float) optJSONObject.optDouble("borderRadiusBottomLeft"));
                        bm.EM((float) optJSONObject.optDouble("borderRadiusBottomRight"));
                    }
                    bm.Eq(optDouble);
                    bm.EM(optDouble2);
                    bm.eV(optDouble3);
                    bm.rJU(optDouble4);
                }
                bTR btr = this.UYW;
                if (btr != null) {
                    btr.Is(bm);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void ID(JSONObject jSONObject) {
        int i;
        double d;
        double d2;
        double d3;
        boolean z;
        Da da;
        vW vWVar = this;
        JSONObject jSONObject2 = jSONObject;
        if (vWVar.ySz != null && jSONObject2 != null) {
            com.bytedance.sdk.openadsdk.EM.EM.eV eVVar = vWVar.sp;
            if (eVVar != null) {
                eVVar.YWK();
            }
            Bm bm = new Bm();
            bm.Is(1);
            try {
                boolean optBoolean = jSONObject2.optBoolean("isRenderSuc");
                JSONObject optJSONObject = jSONObject2.optJSONObject("AdSize");
                if (optJSONObject != null) {
                    d2 = optJSONObject.optDouble("width");
                    d = optJSONObject.optDouble("height");
                } else {
                    d2 = 0.0d;
                    d = 0.0d;
                }
                JSONObject optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                if (optJSONObject2 != null) {
                    try {
                        double optDouble = optJSONObject2.optDouble("x");
                        double optDouble2 = optJSONObject2.optDouble("y");
                        z = optBoolean;
                        double optDouble3 = optJSONObject2.optDouble("width");
                        double optDouble4 = optJSONObject2.optDouble("height");
                        if (vWVar.Dv(optJSONObject2)) {
                            d3 = d;
                            bm.Is((float) optJSONObject2.optDouble("borderRadiusTopLeft"));
                            bm.vDE((float) optJSONObject2.optDouble("borderRadiusTopRight"));
                            bm.Eq((float) optJSONObject2.optDouble("borderRadiusBottomLeft"));
                            bm.EM((float) optJSONObject2.optDouble("borderRadiusBottomRight"));
                        } else {
                            d3 = d;
                        }
                        bm.Eq(optDouble);
                        bm.EM(optDouble2);
                        bm.eV(optDouble3);
                        bm.rJU(optDouble4);
                    } catch (Exception unused) {
                        i = 101;
                        vWVar = this;
                        bm.vDE(i);
                        bm.Is(Da.Is(i));
                        vWVar.ySz.Is(bm);
                    }
                } else {
                    z = optBoolean;
                    d3 = d;
                }
                try {
                    String optString = jSONObject2.optString("msg", Da.Is(101));
                    int optInt = jSONObject2.optInt("code", 101);
                    try {
                        bm.Is(z);
                        bm.Is(d2);
                        bm.vDE(d3);
                        bm.Is(optString);
                        bm.vDE(optInt);
                        vWVar = this;
                        vWVar.ySz.Is(bm);
                        if (optJSONObject2 != null && (da = vWVar.OD) != null) {
                            da.Is(bm);
                        }
                    } catch (Exception unused2) {
                        vWVar = this;
                        i = 101;
                        bm.vDE(i);
                        bm.Is(Da.Is(i));
                        vWVar.ySz.Is(bm);
                    }
                } catch (Exception unused3) {
                    vWVar = this;
                    i = 101;
                    bm.vDE(i);
                    bm.Is(Da.Is(i));
                    vWVar.ySz.Is(bm);
                }
            } catch (Exception unused4) {
                i = 101;
                bm.vDE(i);
                bm.Is(Da.Is(i));
                vWVar.ySz.Is(bm);
            }
        }
    }

    private void VH(String str) {
        int indexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView YWK2 = YWK();
                    if (YWK2 != null) {
                        com.bytedance.sdk.component.utils.Bm.Is(YWK2, "javascript:ToutiaoJSBridge._fetchQueue()");
                    }
                } else if (str.startsWith("bytedance://private/setresult/") && (indexOf = str.indexOf(38, 30)) > 0) {
                    String substring = str.substring(30, indexOf);
                    String substring2 = str.substring(indexOf + 1);
                    if (substring.equals("SCENE_FETCHQUEUE") && substring2.length() > 0) {
                        bTR(substring2);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public JSONObject Xfp(JSONObject jSONObject) {
        if (this.Is != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String optString = jSONObject.optString("ad_extra_data", (String) null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                for (Map.Entry next : this.Is.entrySet()) {
                    jSONObject2.put((String) next.getKey(), next.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                ySz.Eq(e.toString(), new Object[0]);
            }
        }
        return jSONObject;
    }

    public feP EM() {
        return this.ID;
    }

    public void PLq(final JSONObject jSONObject) {
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("sendLogV3") {
                public void run() {
                    JSONObject optJSONObject = jSONObject.optJSONObject("extJson");
                    if (optJSONObject != null && optJSONObject.has("category") && optJSONObject.has("tag") && optJSONObject.has("label")) {
                        String optString = optJSONObject.optString("category");
                        String optString2 = optJSONObject.optString("tag");
                        String optString3 = optJSONObject.optString("label");
                        long optLong = jSONObject.optLong("value");
                        long optLong2 = jSONObject.optLong("extValue");
                        try {
                            optJSONObject.put("ua_policy", vW.this.YWK);
                        } catch (Exception unused) {
                        }
                        new Is.C0064Is(System.currentTimeMillis(), vW.this.ID).EM(optString).vDE(optString2).Eq(optString3).eV(String.valueOf(optLong)).rJU(String.valueOf(optLong2)).Is(optJSONObject).Is((com.bytedance.sdk.openadsdk.EM.vDE.Is) null);
                    }
                }
            });
        }
    }

    public boolean eV() {
        feP fep = this.ID;
        return fep != null && fep.fbV();
    }

    public void rJU(String str) {
        this.Ki = str;
    }

    /* access modifiers changed from: private */
    public boolean Da(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return nO();
        }
        return true;
    }

    private boolean HO(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", Is(this.Tf));
        } catch (Exception unused) {
        }
        return true;
    }

    private void feP(JSONObject jSONObject) {
        if (jSONObject != null && this.iEF != null) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("temaiProductIds");
                if (optJSONArray == null || optJSONArray.length() <= 0) {
                    this.iEF.Is(false, (JSONArray) null);
                } else {
                    this.iEF.Is(true, optJSONArray);
                }
            } catch (Exception unused) {
                this.iEF.Is(false, (JSONArray) null);
            }
        }
    }

    private void ySz(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                Uri parse = Uri.parse(jSONObject.optString("trackData"));
                if ("bytedance".equals(parse.getScheme().toLowerCase())) {
                    Dv.Is(parse, this);
                }
            } catch (Exception unused) {
            }
        }
    }

    public com.bytedance.sdk.openadsdk.core.eAq.EM.vDE Bm() {
        return this.Dr;
    }

    public vW EM(String str) {
        this.vZ = str;
        return this;
    }

    public vW Eq(String str) {
        this.PLq = str;
        return this;
    }

    public vW eV(String str) {
        this.sWS = str;
        return this;
    }

    public void nO(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.Is vDE2;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(FirebaseAnalytics.Param.INDEX);
            feP fep = this.ID;
            if (fep != null && (vDE2 = fep.vDE()) != null) {
                List<feP> eV2 = vDE2.eV();
                if (optInt >= 0 && optInt < eV2.size()) {
                    Is(eV2.get(optInt), this.Ki, false);
                    com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = this.Dr;
                    if (vde != null) {
                        vde.rJU();
                    }
                }
            }
        }
    }

    public void rJU(JSONObject jSONObject) {
        feP Is2 = vDE.Is(jSONObject);
        if (Is2 != null) {
            boolean eV2 = ID.eV(this.ID);
            Is(Is2, eV2 ? sp.vDE(this.Bm) : this.Ki, !eV2);
        }
    }

    public void sWS() {
        com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = this.Dr;
        if (vde != null) {
            vde.Zgl();
        }
    }

    public void vZ() {
        Is is = this.SFV;
        if (is != null) {
            is.Is();
        }
    }

    private boolean Dv(@NonNull JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    /* access modifiers changed from: private */
    public void YWK(JSONObject jSONObject) {
        if (this.feP != null && jSONObject != null) {
            try {
                this.feP.Is(jSONObject.optInt("stateType", -1));
            } catch (Exception unused) {
            }
        }
    }

    private void iEF(JSONObject jSONObject) {
        WebView YWK2;
        if (jSONObject != null && (YWK2 = YWK()) != null) {
            com.bytedance.sdk.component.utils.Bm.Is(YWK2, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
        }
    }

    public void EM(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("zoom_type", 1);
            JSONObject optJSONObject = jSONObject.optJSONObject("videoInfo");
            Bm bm = new Bm();
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("x");
                double optDouble2 = optJSONObject.optDouble("y");
                double optDouble3 = optJSONObject.optDouble("width");
                double optDouble4 = optJSONObject.optDouble("height");
                bm.Eq(optDouble);
                bm.EM(optDouble2);
                bm.eV(optDouble3);
                bm.rJU(optDouble4);
            }
            sWS sws = this.feP;
            if (sws != null) {
                sws.Is(optInt, bm);
            }
        }
    }

    public void Eq() {
        uQ uQVar = this.Ayh;
        if (uQVar != null) {
            uQVar.Is();
            this.Ayh = null;
        }
    }

    public void eV(JSONObject jSONObject) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        String str;
        double d7;
        double d8;
        JSONObject jSONObject2;
        double d9;
        JSONObject jSONObject3 = jSONObject;
        if (jSONObject3 != null) {
            ySz.Is("TTAD.AndroidObject", "trigger Class1 method1");
            try {
                String optString = jSONObject3.optString(f.b.c);
                int optInt = jSONObject3.optInt("areaType", 1);
                String optString2 = jSONObject3.optString("clickAreaType");
                JSONObject optJSONObject = jSONObject3.optJSONObject("clickInfo");
                double d10 = 0.0d;
                if (optJSONObject != null) {
                    double optDouble = optJSONObject.optDouble("down_x", 0.0d);
                    d7 = optJSONObject.optDouble("down_y", 0.0d);
                    double optDouble2 = optJSONObject.optDouble("up_x", 0.0d);
                    double optDouble3 = optJSONObject.optDouble("up_y", 0.0d);
                    double optDouble4 = optJSONObject.optDouble("down_time", 0.0d);
                    double optDouble5 = optJSONObject.optDouble("up_time", 0.0d);
                    double optDouble6 = optJSONObject.optDouble("button_x", 0.0d);
                    double optDouble7 = optJSONObject.optDouble("button_y", 0.0d);
                    double optDouble8 = optJSONObject.optDouble("button_width", 0.0d);
                    double optDouble9 = optJSONObject.optDouble("button_height", 0.0d);
                    jSONObject2 = optJSONObject.optJSONObject("rectInfo");
                    d = optDouble9;
                    d10 = optDouble;
                    d8 = optDouble2;
                    d6 = optDouble4;
                    d5 = optDouble5;
                    d4 = optDouble6;
                    d3 = optDouble7;
                    d2 = optDouble8;
                    str = optString;
                    d9 = optDouble3;
                } else {
                    str = optString;
                    d9 = 0.0d;
                    d8 = 0.0d;
                    d7 = 0.0d;
                    d6 = 0.0d;
                    d5 = 0.0d;
                    d4 = 0.0d;
                    d3 = 0.0d;
                    d2 = 0.0d;
                    d = 0.0d;
                    jSONObject2 = null;
                }
                com.bytedance.sdk.openadsdk.core.model.Bm Is2 = new Bm.Is().EM((float) d10).Eq((float) d7).vDE((float) d8).Is((float) d9).vDE((long) d6).Is((long) d5).EM((int) d4).eV((int) d3).rJU((int) d2).bTR((int) d).Is(optString2).Is((SparseArray<Eq.Is>) null).Is(true).vDE(optInt).Is(jSONObject2).Is(jSONObject3.optInt("clickAreaCategory", -1)).vDE(optJSONObject).Is();
                com.bytedance.sdk.component.adexpress.vDE.PLq pLq = this.ySz;
                if (pLq != null) {
                    pLq.Is((View) null, optInt, Is2);
                }
                Is(str, optInt, Is2);
            } catch (Exception unused) {
                com.bytedance.sdk.component.adexpress.vDE.PLq pLq2 = this.ySz;
                if (pLq2 != null) {
                    pLq2.Is((View) null, -1, (com.bytedance.sdk.component.adexpress.Eq) null);
                }
            }
        }
    }

    public vW vDE(String str) {
        this.bTR = str;
        return this;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x004a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void bTR(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = new java.lang.String     // Catch:{ Exception -> 0x006c }
            r1 = 2
            byte[] r7 = android.util.Base64.decode(r7, r1)     // Catch:{ Exception -> 0x006c }
            r0.<init>(r7)     // Catch:{ Exception -> 0x006c }
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch:{ Exception -> 0x006c }
            r7.<init>(r0)     // Catch:{ Exception -> 0x006c }
            int r0 = r7.length()     // Catch:{ Exception -> 0x006c }
            r1 = 0
        L_0x0014:
            if (r1 >= r0) goto L_0x006c
            com.bytedance.sdk.openadsdk.core.vW$vDE r2 = new com.bytedance.sdk.openadsdk.core.vW$vDE     // Catch:{ Exception -> 0x006c }
            r2.<init>()     // Catch:{ Exception -> 0x006c }
            org.json.JSONObject r3 = r7.optJSONObject(r1)     // Catch:{ all -> 0x004a }
            if (r3 == 0) goto L_0x004a
            java.lang.String r4 = "__msg_type"
            r5 = 0
            java.lang.String r4 = r3.optString(r4, r5)     // Catch:{ all -> 0x004a }
            r2.Is = r4     // Catch:{ all -> 0x004a }
            java.lang.String r4 = "__callback_id"
            java.lang.String r4 = r3.optString(r4, r5)     // Catch:{ all -> 0x004a }
            r2.vDE = r4     // Catch:{ all -> 0x004a }
            java.lang.String r4 = "func"
            java.lang.String r4 = r3.optString(r4)     // Catch:{ all -> 0x004a }
            r2.Eq = r4     // Catch:{ all -> 0x004a }
            java.lang.String r4 = "params"
            org.json.JSONObject r4 = r3.optJSONObject(r4)     // Catch:{ all -> 0x004a }
            r2.EM = r4     // Catch:{ all -> 0x004a }
            java.lang.String r4 = "JSSDK"
            int r3 = r3.optInt(r4)     // Catch:{ all -> 0x004a }
            r2.eV = r3     // Catch:{ all -> 0x004a }
        L_0x004a:
            java.lang.String r3 = r2.Is     // Catch:{ Exception -> 0x006c }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x006c }
            if (r3 != 0) goto L_0x0069
            java.lang.String r3 = r2.Eq     // Catch:{ Exception -> 0x006c }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x006c }
            if (r3 != 0) goto L_0x0069
            com.bytedance.sdk.component.utils.zN r3 = r6.rJU     // Catch:{ Exception -> 0x006c }
            r4 = 11
            android.os.Message r3 = r3.obtainMessage(r4)     // Catch:{ Exception -> 0x006c }
            r3.obj = r2     // Catch:{ Exception -> 0x006c }
            com.bytedance.sdk.component.utils.zN r2 = r6.rJU     // Catch:{ Exception -> 0x006c }
            r2.sendMessage(r3)     // Catch:{ Exception -> 0x006c }
        L_0x0069:
            int r1 = r1 + 1
            goto L_0x0014
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vW.bTR(java.lang.String):void");
    }

    public uQ vDE() {
        return this.Ayh;
    }

    public JSONObject Da(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        sWS sws = this.feP;
        if (sws != null) {
            try {
                jSONObject2.put("state", sws.Is(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    public vW vDE(com.bytedance.sdk.component.VH.rJU rju) {
        this.eV = new WeakReference<>(rju);
        return this;
    }

    public void Eq(JSONObject jSONObject) {
        ID.Is(Dv(), this.qeX instanceof Activity, jSONObject, this.ID, this.Ki, this.Bm, YWK(), this.Da);
    }

    public vW Is(com.bytedance.sdk.openadsdk.core.widget.Is.Is is) {
        this.qE = is;
        return this;
    }

    public vW vDE(boolean z) {
        this.Zgl = z;
        return this;
    }

    public vW Is(eV eVVar) {
        this.Da = eVVar;
        return this;
    }

    public vW vDE(int i) {
        this.Bm = i;
        return this;
    }

    public static void vDE(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        for (String put : ID()) {
            jSONArray.put(put);
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.vDE.Is());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.vDE.eV());
        jSONObject.put(fl.f4760b, com.bytedance.sdk.openadsdk.common.vDE.vDE());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.vDE.Eq());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.common.vDE.EM());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.vDE.rJU());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.vDE.Is(uQ.Is()));
        if (DeviceUtils.vDE(uQ.Is())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", d9.d);
        }
        jSONObject.put("device_type", Build.VERSION.RELEASE);
    }

    public com.bytedance.sdk.openadsdk.eAq.vDE Is() {
        return this.Vf;
    }

    public void eAq() {
        com.bytedance.sdk.openadsdk.nO.Eq eq = this.nO;
        if (eq != null) {
            eq.Is();
        }
        Eq eq2 = this.Zc;
        if (eq2 != null) {
            jT.vDE((Runnable) eq2);
            this.Zc = null;
        }
        this.qeX = null;
        this.Dr = null;
    }

    public void Is(com.bytedance.sdk.openadsdk.eAq.vDE vde) {
        this.Vf = vde;
    }

    private boolean uQ(JSONObject jSONObject) {
        sWS sws = this.feP;
        if (!(sws == null || jSONObject == null)) {
            double Eq2 = (double) sws.Eq();
            double EM2 = (double) this.feP.EM();
            int eV2 = this.feP.eV();
            ySz.Is("TTAD.TopLayoutHelper", "current:", Double.valueOf(Eq2), "state", Integer.valueOf(eV2), "countdownTime", Double.valueOf(EM2));
            try {
                jSONObject.put("currentTime", Eq2 / 1000.0d);
                if (EM2 > 0.0d) {
                    jSONObject.put("countDownTime", EM2 / 1000.0d);
                }
                jSONObject.put("state", eV2);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public vW Is(com.bytedance.sdk.component.VH.rJU rju) {
        WebView webView;
        if (rju == null || (webView = rju.getWebView()) == null) {
            return this;
        }
        try {
            uQ vDE2 = uQ.Is(webView).Is((com.bytedance.sdk.component.Is.Is) new com.bytedance.sdk.openadsdk.PLq.Is()).Is("ToutiaoJSBridge").Is((eAq) new eAq() {
                @NonNull
                public <T> T Is(@NonNull String str, @NonNull Type type) {
                    return null;
                }

                @NonNull
                public <T> String Is(@NonNull T t) {
                    return null;
                }
            }).Is(VH.vDE().Dv()).vDE(true).Is().vDE();
            this.Ayh = vDE2;
            com.bytedance.sdk.openadsdk.PLq.Is.bTR.Is(vDE2, this);
            com.bytedance.sdk.openadsdk.PLq.Is.Is.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.vDE.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.Eq.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.rJU.Is(this.Ayh, this);
            VH.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.eAq.Is(this.Ayh, this);
            nO.Is(this.Ayh, rju);
            com.bytedance.sdk.openadsdk.PLq.Is.Da.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.eV.Is(this.Ayh, this.HO);
            com.bytedance.sdk.openadsdk.PLq.Is.EM.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.sWS.Is(this.Ayh, rju, this, this.ID);
            com.bytedance.sdk.openadsdk.PLq.Is.PLq.Is(this.Ayh, this, this.ID);
            vZ.Is(this.Ayh, this);
            com.bytedance.sdk.openadsdk.PLq.Is.Bm.Is(this.Ayh, this);
        } catch (Exception unused) {
        }
        return this;
    }

    public void Eq(boolean z) {
        this.Eq = z;
    }

    private void Eq(String str, JSONObject jSONObject) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("__msg_type", NotificationCompat.CATEGORY_EVENT);
                jSONObject2.put("__event_id", str);
                if (jSONObject != null) {
                    jSONObject2.put("__params", jSONObject);
                }
                iEF(jSONObject2);
            }
        } catch (Exception unused) {
        }
    }

    public JSONObject VH(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = this.Dr;
            if (vde != null) {
                List<feP> aW2 = vde.aW();
                for (int i = 0; i < aW2.size(); i++) {
                    jSONArray.put(Eq(aW2.get(i)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void EM(boolean z) {
        this.sO = z;
    }

    public void Eq(int i) {
        sWS sws = this.feP;
        if (sws != null) {
            sws.vDE(i);
        }
    }

    public JSONObject bTR(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        sWS sws = this.feP;
        if (sws != null) {
            try {
                jSONObject2.put("state", sws.vDE(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private JSONObject Eq(feP fep) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put(BidResponsedEx.KEY_CID, fep.Vf());
        jSONObject2.put("req_id", fep.EX());
        jSONObject2.put("ad_id", fep.GVh());
        jSONObject2.put("log_extra", fep.TO());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.vZ.eC().pM());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", fep.Ki());
        jSONObject.put("dynamic_creative", fep.oS());
        jSONObject.put("title", fep.qw());
        feP.Is(fep, jSONObject);
        feP.vDE(fep, jSONObject);
        jSONObject.put("source", fep.ob());
        jSONObject.put("button_text", fep.Tg());
        com.bytedance.sdk.openadsdk.core.model.PLq iek = fep.iek();
        if (iek != null) {
            jSONObject.put("deeplink_url", iek.Is());
        }
        jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, fep.eC());
        jSONObject.put("has_show", fep.Zgl() ? 1 : 0);
        jSONObject.put("has_click", fep.nQz() ? 1 : 0);
        return jSONObject;
    }

    /* access modifiers changed from: private */
    public static void vDE(sWS sws, JSONObject jSONObject) {
        if (sws != null && jSONObject != null) {
            try {
                sws.Is(jSONObject.optBoolean(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false), jSONObject.has(CampaignEx.JSON_NATIVE_VIDEO_MUTE) ^ true ? "jsb_def" : "jsb_web");
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x008a A[Catch:{ Exception -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008c A[Catch:{ Exception -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0094 A[Catch:{ Exception -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b4 A[SYNTHETIC, Splitter:B:45:0x00b4] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b8 A[Catch:{ Exception -> 0x00c4 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject vDE(com.bytedance.sdk.openadsdk.core.model.feP r10) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.settings.rJU r1 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            if (r1 != 0) goto L_0x000c
            return r0
        L_0x000c:
            r1 = 0
            if (r10 == 0) goto L_0x0014
            int r2 = r10.aqf()     // Catch:{ Exception -> 0x00c4 }
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            if (r10 == 0) goto L_0x001c
            int r3 = r10.WE()     // Catch:{ Exception -> 0x00c4 }
            goto L_0x001d
        L_0x001c:
            r3 = r1
        L_0x001d:
            if (r10 == 0) goto L_0x0024
            int r4 = r10.IU()     // Catch:{ Exception -> 0x00c4 }
            goto L_0x0025
        L_0x0024:
            r4 = r1
        L_0x0025:
            if (r10 == 0) goto L_0x002c
            int r5 = r10.TWC()     // Catch:{ Exception -> 0x00c4 }
            goto L_0x002d
        L_0x002c:
            r5 = r1
        L_0x002d:
            com.bytedance.sdk.openadsdk.core.settings.rJU r6 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r7 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x00c4 }
            boolean r6 = r6.eV(r7)     // Catch:{ Exception -> 0x00c4 }
            com.bytedance.sdk.openadsdk.core.settings.rJU r7 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r8 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x00c4 }
            int r7 = r7.eAq(r8)     // Catch:{ Exception -> 0x00c4 }
            r8 = 1
            if (r7 != r8) goto L_0x004a
            r7 = r8
            goto L_0x004b
        L_0x004a:
            r7 = r1
        L_0x004b:
            r9 = 7
            if (r3 == r9) goto L_0x0060
            r9 = 8
            if (r3 != r9) goto L_0x0053
            goto L_0x0060
        L_0x0053:
            com.bytedance.sdk.openadsdk.core.settings.rJU r3 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x00c4 }
            boolean r2 = r3.vDE((java.lang.String) r2)     // Catch:{ Exception -> 0x00c4 }
            goto L_0x006c
        L_0x0060:
            com.bytedance.sdk.openadsdk.core.settings.rJU r3 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x00c4 }
            boolean r2 = r3.YWK(r2)     // Catch:{ Exception -> 0x00c4 }
        L_0x006c:
            java.lang.String r3 = "voice_control"
            r0.put(r3, r2)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "rv_skip_time"
            r0.put(r2, r4)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "fv_skip_show"
            r0.put(r2, r6)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "iv_skip_time"
            r0.put(r2, r5)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "show_dislike"
            if (r10 == 0) goto L_0x008c
            boolean r3 = r10.BI()     // Catch:{ Exception -> 0x00c4 }
            if (r3 == 0) goto L_0x008c
            r3 = r8
            goto L_0x008d
        L_0x008c:
            r3 = r1
        L_0x008d:
            r0.put(r2, r3)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "video_adaptation"
            if (r10 == 0) goto L_0x0098
            int r1 = r10.ZFE()     // Catch:{ Exception -> 0x00c4 }
        L_0x0098:
            r0.put(r2, r1)     // Catch:{ Exception -> 0x00c4 }
            if (r10 == 0) goto L_0x00ac
            org.json.JSONObject r1 = r10.vAr()     // Catch:{ Exception -> 0x00c4 }
            if (r1 == 0) goto L_0x00ac
            java.lang.String r1 = "dynamic_configs"
            org.json.JSONObject r2 = r10.vAr()     // Catch:{ Exception -> 0x00c4 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x00c4 }
        L_0x00ac:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r10)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "skip_change_to_close"
            if (r1 == 0) goto L_0x00b8
            r0.put(r2, r8)     // Catch:{ Exception -> 0x00c4 }
            goto L_0x00bb
        L_0x00b8:
            r0.put(r2, r7)     // Catch:{ Exception -> 0x00c4 }
        L_0x00bb:
            java.lang.String r1 = "bar_render_platform"
            boolean r10 = r10.sp()     // Catch:{ Exception -> 0x00c4 }
            r0.put(r1, r10)     // Catch:{ Exception -> 0x00c4 }
        L_0x00c4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vW.vDE(com.bytedance.sdk.openadsdk.core.model.feP):org.json.JSONObject");
    }

    public vW Is(com.bytedance.sdk.openadsdk.EM.EM.eV eVVar) {
        this.sp = eVVar;
        return this;
    }

    public vW Is(boolean z) {
        this.vDE = z;
        return this;
    }

    public vW Is(View view) {
        this.eAq = new WeakReference<>(view);
        return this;
    }

    public vW Is(int i) {
        this.YWK = i;
        return this;
    }

    public vW Is(feP fep) {
        this.ID = fep;
        if (fep != null) {
            this.Dv = fep.Rr();
        }
        return this;
    }

    public vW Is(com.bytedance.sdk.openadsdk.eAq.Eq eq) {
        this.aW = eq;
        return this;
    }

    public vW Is(PLq pLq) {
        this.vW = pLq;
        return this;
    }

    public vW Is(Map<String, Object> map) {
        this.Is = map;
        return this;
    }

    public vW Is(com.bytedance.sdk.component.adexpress.vDE.PLq pLq) {
        this.ySz = pLq;
        return this;
    }

    public vW Is(sWS sws) {
        this.feP = sws;
        return this;
    }

    public void eV(boolean z) {
        this.vNj = z;
    }

    public vW Is(JSONObject jSONObject) {
        this.HO = jSONObject;
        return this;
    }

    public vW Is(com.bytedance.sdk.openadsdk.eAq.Is is) {
        this.Xfp = is;
        return this;
    }

    public vW Is(rJU rju) {
        this.DaZ = rju;
        return this;
    }

    public vW Is(com.bytedance.sdk.openadsdk.eAq.eV eVVar) {
        this.SSI = eVVar;
        return this;
    }

    public vW Is(Da da) {
        this.OD = da;
        return this;
    }

    /* access modifiers changed from: private */
    public void vDE(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            iEF(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public vW Is(bTR btr) {
        this.UYW = btr;
        return this;
    }

    public static void Is(JSONObject jSONObject, feP fep) throws Exception {
        String GVh = fep.GVh();
        if (!TextUtils.isEmpty(GVh)) {
            jSONObject.put(BidResponsedEx.KEY_CID, GVh);
        }
        String TO = fep.TO();
        if (!TextUtils.isEmpty(TO)) {
            jSONObject.put("log_extra", TO);
        }
        String pUl = fep.pUl();
        if (!TextUtils.isEmpty(pUl)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, pUl);
        }
        jSONObject.put(DublinCoreSchema.DEFAULT_XPATH_ID, TextUtils.isEmpty(uQ.EM().Zgl()) ? uQ.EM().Zgl() : "TX");
        jSONObject.put("language", eAq.vDE());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.vZ.eC().pM());
    }

    public void vDE(@NonNull final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host)) {
                if (!"log_event_v3".equals(host)) {
                    if ("private".equals(host) || "dispatch_message".equals(host)) {
                        VH(uri.toString());
                        return;
                    }
                    return;
                }
            }
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("log_event_handleUri") {
                public void run() {
                    long j;
                    JSONObject jSONObject;
                    String str;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter("tag");
                    String unused = vW.this.Ki = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (vW.this.Da(queryParameter3)) {
                        long j2 = 0;
                        try {
                            j = Long.parseLong(uri.getQueryParameter("value"));
                        } catch (Exception unused2) {
                            j = 0;
                        }
                        try {
                            j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused3) {
                        }
                        long j3 = j2;
                        JSONObject jSONObject2 = null;
                        try {
                            String queryParameter4 = uri.getQueryParameter("extra");
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                JSONObject jSONObject3 = new JSONObject(queryParameter4);
                                try {
                                    jSONObject3.putOpt("ua_policy", Integer.valueOf(vW.this.YWK));
                                } catch (Throwable unused4) {
                                }
                                jSONObject2 = jSONObject3;
                            }
                        } catch (Throwable unused5) {
                        }
                        if ("click".equals(queryParameter3)) {
                            jSONObject2 = vW.this.Xfp(jSONObject2);
                        }
                        if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                            try {
                                JSONObject jSONObject4 = new JSONObject();
                                for (String next : uri.getQueryParameterNames()) {
                                    try {
                                        if ("extra".equals(next)) {
                                            jSONObject4.put("ad_extra_data", new JSONObject(uri.getQueryParameter(next)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject4.put(next, uri.getQueryParameter(next));
                                        }
                                    } catch (Exception unused6) {
                                    }
                                }
                                str = vW.this.bTR;
                                jSONObject = jSONObject4;
                            } catch (Exception unused7) {
                                return;
                            }
                        } else {
                            str = vW.this.Is(queryParameter2, queryParameter3);
                            jSONObject = jSONObject2;
                        }
                        com.bytedance.sdk.openadsdk.EM.Eq.Is(vW.this.ID, queryParameter, str, queryParameter3, j, j3, jSONObject, ID.eV(vW.this.ID));
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x036b, code lost:
        if (r3 != null) goto L_0x036d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x036d, code lost:
        r7 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x03b8, code lost:
        if (r3 != null) goto L_0x036d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject Is(com.bytedance.sdk.openadsdk.core.vW.vDE r23, int r24) throws java.lang.Exception {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = 3
            r4 = 1
            r5 = -1
            r6 = 0
            java.lang.String r7 = r1.Is
            java.lang.String r8 = "call"
            boolean r7 = r8.equals(r7)
            r8 = 0
            if (r7 != 0) goto L_0x0016
            return r8
        L_0x0016:
            com.bytedance.sdk.openadsdk.core.VH r7 = com.bytedance.sdk.openadsdk.core.VH.vDE()
            boolean r7 = r7.Dv()
            java.lang.String r9 = "TTAD.AndroidObject"
            if (r7 == 0) goto L_0x0036
            java.lang.String r7 = "[JSB-REQ] version:"
            java.lang.String r10 = " method:"
            java.lang.StringBuilder r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r2, r7, r10)
            java.lang.String r10 = r1.Eq
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            android.util.Log.d(r9, r7)
        L_0x0036:
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r10 = r1.Eq
            r10.getClass()
            int r11 = r10.hashCode()
            switch(r11) {
                case -2036781162: goto L_0x020f;
                case -1423303823: goto L_0x0203;
                case -1330994877: goto L_0x01f7;
                case -1169135450: goto L_0x01eb;
                case -1023873614: goto L_0x01df;
                case -844321441: goto L_0x01d3;
                case -800853518: goto L_0x01c7;
                case -794273169: goto L_0x01bb;
                case -715147645: goto L_0x01ad;
                case -511324706: goto L_0x019f;
                case -489318846: goto L_0x0191;
                case -278382602: goto L_0x0183;
                case -173752734: goto L_0x0175;
                case 27837080: goto L_0x0167;
                case 94756344: goto L_0x0159;
                case 105049135: goto L_0x014b;
                case 399543522: goto L_0x013d;
                case 402955465: goto L_0x012f;
                case 425443791: goto L_0x0121;
                case 442647767: goto L_0x0113;
                case 571273292: goto L_0x0105;
                case 650209982: goto L_0x00f7;
                case 672928467: goto L_0x00e9;
                case 711635577: goto L_0x00db;
                case 885131792: goto L_0x00cd;
                case 1107374321: goto L_0x00bf;
                case 1151744482: goto L_0x00b2;
                case 1237100796: goto L_0x00a5;
                case 1532142616: goto L_0x0098;
                case 1634511418: goto L_0x008b;
                case 1713585602: goto L_0x007e;
                case 1731806400: goto L_0x0071;
                case 1979895452: goto L_0x0064;
                case 2086000188: goto L_0x0057;
                case 2105008900: goto L_0x004a;
                default: goto L_0x0047;
            }
        L_0x0047:
            r10 = r5
            goto L_0x021a
        L_0x004a:
            java.lang.String r11 = "landscape_click"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0053
            goto L_0x0047
        L_0x0053:
            r10 = 34
            goto L_0x021a
        L_0x0057:
            java.lang.String r11 = "skipVideo"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0060
            goto L_0x0047
        L_0x0060:
            r10 = 33
            goto L_0x021a
        L_0x0064:
            java.lang.String r11 = "sendLog"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x006d
            goto L_0x0047
        L_0x006d:
            r10 = 32
            goto L_0x021a
        L_0x0071:
            java.lang.String r11 = "playable_style"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x007a
            goto L_0x0047
        L_0x007a:
            r10 = 31
            goto L_0x021a
        L_0x007e:
            java.lang.String r11 = "getNetworkData"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0087
            goto L_0x0047
        L_0x0087:
            r10 = 30
            goto L_0x021a
        L_0x008b:
            java.lang.String r11 = "endcard_load"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0094
            goto L_0x0047
        L_0x0094:
            r10 = 29
            goto L_0x021a
        L_0x0098:
            java.lang.String r11 = "removeLoading"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00a1
            goto L_0x0047
        L_0x00a1:
            r10 = 28
            goto L_0x021a
        L_0x00a5:
            java.lang.String r11 = "renderDidFinish"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00ae
            goto L_0x0047
        L_0x00ae:
            r10 = 27
            goto L_0x021a
        L_0x00b2:
            java.lang.String r11 = "muteVideo"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00bb
            goto L_0x0047
        L_0x00bb:
            r10 = 26
            goto L_0x021a
        L_0x00bf:
            java.lang.String r11 = "pauseWebViewTimers"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00c9
            goto L_0x0047
        L_0x00c9:
            r10 = 25
            goto L_0x021a
        L_0x00cd:
            java.lang.String r11 = "getVolume"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00d7
            goto L_0x0047
        L_0x00d7:
            r10 = 24
            goto L_0x021a
        L_0x00db:
            java.lang.String r11 = "getCurrentVideoState"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00e5
            goto L_0x0047
        L_0x00e5:
            r10 = 23
            goto L_0x021a
        L_0x00e9:
            java.lang.String r11 = "cancel_download_app_ad"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x00f3
            goto L_0x0047
        L_0x00f3:
            r10 = 22
            goto L_0x021a
        L_0x00f7:
            java.lang.String r11 = "getTemplateInfo"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0101
            goto L_0x0047
        L_0x0101:
            r10 = 21
            goto L_0x021a
        L_0x0105:
            java.lang.String r11 = "dynamicTrack"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x010f
            goto L_0x0047
        L_0x010f:
            r10 = 20
            goto L_0x021a
        L_0x0113:
            java.lang.String r11 = "sendReward"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x011d
            goto L_0x0047
        L_0x011d:
            r10 = 19
            goto L_0x021a
        L_0x0121:
            java.lang.String r11 = "getNativeSiteCustomData"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x012b
            goto L_0x0047
        L_0x012b:
            r10 = 18
            goto L_0x021a
        L_0x012f:
            java.lang.String r11 = "isViewable"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0139
            goto L_0x0047
        L_0x0139:
            r10 = 17
            goto L_0x021a
        L_0x013d:
            java.lang.String r11 = "getCloseButtonInfo"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0147
            goto L_0x0047
        L_0x0147:
            r10 = 16
            goto L_0x021a
        L_0x014b:
            java.lang.String r11 = "unsubscribe_app_ad"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0155
            goto L_0x0047
        L_0x0155:
            r10 = 15
            goto L_0x021a
        L_0x0159:
            java.lang.String r11 = "close"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0163
            goto L_0x0047
        L_0x0163:
            r10 = 14
            goto L_0x021a
        L_0x0167:
            java.lang.String r11 = "download_app_ad"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0171
            goto L_0x0047
        L_0x0171:
            r10 = 13
            goto L_0x021a
        L_0x0175:
            java.lang.String r11 = "getTeMaiAds"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x017f
            goto L_0x0047
        L_0x017f:
            r10 = 12
            goto L_0x021a
        L_0x0183:
            java.lang.String r11 = "send_temai_product_ids"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x018d
            goto L_0x0047
        L_0x018d:
            r10 = 11
            goto L_0x021a
        L_0x0191:
            java.lang.String r11 = "getMaterialMeta"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x019b
            goto L_0x0047
        L_0x019b:
            r10 = 10
            goto L_0x021a
        L_0x019f:
            java.lang.String r11 = "openPrivacy"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01a9
            goto L_0x0047
        L_0x01a9:
            r10 = 9
            goto L_0x021a
        L_0x01ad:
            java.lang.String r11 = "getScreenSize"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01b7
            goto L_0x0047
        L_0x01b7:
            r10 = 8
            goto L_0x021a
        L_0x01bb:
            java.lang.String r11 = "appInfo"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01c5
            goto L_0x0047
        L_0x01c5:
            r10 = 7
            goto L_0x021a
        L_0x01c7:
            java.lang.String r11 = "clickEvent"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01d1
            goto L_0x0047
        L_0x01d1:
            r10 = 6
            goto L_0x021a
        L_0x01d3:
            java.lang.String r11 = "webview_time_track"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01dd
            goto L_0x0047
        L_0x01dd:
            r10 = 5
            goto L_0x021a
        L_0x01df:
            java.lang.String r11 = "openAdLandPageLinks"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01e9
            goto L_0x0047
        L_0x01e9:
            r10 = 4
            goto L_0x021a
        L_0x01eb:
            java.lang.String r11 = "changeVideoState"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x01f5
            goto L_0x0047
        L_0x01f5:
            r10 = r3
            goto L_0x021a
        L_0x01f7:
            java.lang.String r11 = "pauseWebView"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0201
            goto L_0x0047
        L_0x0201:
            r10 = 2
            goto L_0x021a
        L_0x0203:
            java.lang.String r11 = "adInfo"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x020d
            goto L_0x0047
        L_0x020d:
            r10 = r4
            goto L_0x021a
        L_0x020f:
            java.lang.String r11 = "subscribe_app_ad"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0219
            goto L_0x0047
        L_0x0219:
            r10 = r6
        L_0x021a:
            switch(r10) {
                case 0: goto L_0x040f;
                case 1: goto L_0x040b;
                case 2: goto L_0x0407;
                case 3: goto L_0x0401;
                case 4: goto L_0x03f5;
                case 5: goto L_0x03ef;
                case 6: goto L_0x03e9;
                case 7: goto L_0x03e5;
                case 8: goto L_0x03cc;
                case 9: goto L_0x03c7;
                case 10: goto L_0x03c2;
                case 11: goto L_0x03bb;
                case 12: goto L_0x03b6;
                case 13: goto L_0x0380;
                case 14: goto L_0x037b;
                case 15: goto L_0x0370;
                case 16: goto L_0x0367;
                case 17: goto L_0x035e;
                case 18: goto L_0x0343;
                case 19: goto L_0x032a;
                case 20: goto L_0x0323;
                case 21: goto L_0x02ec;
                case 22: goto L_0x0434;
                case 23: goto L_0x02e7;
                case 24: goto L_0x02cb;
                case 25: goto L_0x02c6;
                case 26: goto L_0x02bd;
                case 27: goto L_0x02b6;
                case 28: goto L_0x02ad;
                case 29: goto L_0x02a6;
                case 30: goto L_0x02a1;
                case 31: goto L_0x029c;
                case 32: goto L_0x0231;
                case 33: goto L_0x022c;
                case 34: goto L_0x021f;
                default: goto L_0x021d;
            }
        L_0x021d:
            goto L_0x0434
        L_0x021f:
            android.content.Context r3 = r0.qeX
            boolean r5 = r3 instanceof com.bytedance.sdk.openadsdk.core.eAq.EM.vDE
            if (r5 == 0) goto L_0x0434
            com.bytedance.sdk.openadsdk.core.eAq.EM.vDE r3 = (com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) r3
            r3.rJU()
            goto L_0x0434
        L_0x022c:
            r22.HO()
            goto L_0x0434
        L_0x0231:
            org.json.JSONObject r3 = r1.EM
            if (r3 == 0) goto L_0x0434
            java.lang.String r5 = "extJson"
            org.json.JSONObject r5 = r3.getJSONObject(r5)
            if (r5 == 0) goto L_0x0434
            java.lang.String r6 = "category"
            boolean r8 = r5.has(r6)
            if (r8 == 0) goto L_0x0434
            java.lang.String r8 = "tag"
            boolean r10 = r5.has(r8)
            if (r10 == 0) goto L_0x0434
            java.lang.String r10 = "label"
            boolean r11 = r5.has(r10)
            if (r11 == 0) goto L_0x0434
            java.lang.String r13 = r5.optString(r6)
            java.lang.String r6 = r5.optString(r8)
            java.lang.String r15 = r5.optString(r10)
            java.lang.String r8 = "value"
            long r16 = r3.optLong(r8)
            java.lang.String r8 = "extValue"
            long r18 = r3.optLong(r8)
            java.lang.String r3 = "ua_policy"
            int r8 = r0.YWK     // Catch:{ Exception -> 0x0278 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ Exception -> 0x0278 }
            r5.putOpt(r3, r8)     // Catch:{ Exception -> 0x0278 }
        L_0x0278:
            java.lang.String r3 = "click"
            boolean r3 = r3.equals(r15)
            if (r3 == 0) goto L_0x0284
            org.json.JSONObject r5 = r0.Xfp(r5)
        L_0x0284:
            java.lang.String r14 = r0.Is((java.lang.String) r6, (java.lang.String) r15)
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            boolean r3 = com.bytedance.sdk.openadsdk.core.model.ID.eV((com.bytedance.sdk.openadsdk.core.model.feP) r3)
            r0.Is((org.json.JSONObject) r5, (boolean) r3, (java.lang.String) r15)
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r0.ID
            r20 = r5
            r21 = r3
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r12, (java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (long) r16, (long) r18, (org.json.JSONObject) r20, (boolean) r21)
            goto L_0x0434
        L_0x029c:
            r0.vZ(r7)
            goto L_0x0434
        L_0x02a1:
            r0.Is((com.bytedance.sdk.openadsdk.core.vW.vDE) r1, (org.json.JSONObject) r7)
            goto L_0x0434
        L_0x02a6:
            org.json.JSONObject r3 = r1.EM
            r0.sWS(r3)
            goto L_0x0434
        L_0x02ad:
            com.bytedance.sdk.openadsdk.eAq.eV r3 = r0.SSI
            if (r3 == 0) goto L_0x0434
            r3.Is()
            goto L_0x0434
        L_0x02b6:
            org.json.JSONObject r3 = r1.EM
            r0.ID(r3)
            goto L_0x0434
        L_0x02bd:
            com.bytedance.sdk.openadsdk.core.Da.sWS r3 = r0.feP
            org.json.JSONObject r5 = r1.EM
            vDE((com.bytedance.sdk.openadsdk.core.Da.sWS) r3, (org.json.JSONObject) r5)
            goto L_0x0434
        L_0x02c6:
            r22.feP()
            goto L_0x0434
        L_0x02cb:
            android.content.Context r8 = com.bytedance.sdk.openadsdk.core.uQ.Is()
            java.lang.String r10 = "audio"
            java.lang.Object r8 = r8.getSystemService(r10)
            android.media.AudioManager r8 = (android.media.AudioManager) r8
            if (r8 == 0) goto L_0x02dd
            int r5 = r8.getStreamVolume(r3)
        L_0x02dd:
            if (r5 > 0) goto L_0x02e0
            r6 = r4
        L_0x02e0:
            java.lang.String r3 = "endcard_mute"
            r7.put(r3, r6)
            goto L_0x0434
        L_0x02e7:
            r0.uQ(r7)
            goto L_0x0434
        L_0x02ec:
            org.json.JSONObject r3 = r0.HO
            if (r3 == 0) goto L_0x031f
            java.lang.String r5 = "setting"
            org.json.JSONObject r6 = r22.Xfp()
            r3.put(r5, r6)
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            if (r3 == 0) goto L_0x0310
            org.json.JSONObject r3 = r3.vAr()
            if (r3 == 0) goto L_0x0310
            org.json.JSONObject r3 = r0.HO
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r0.ID
            org.json.JSONObject r5 = r5.vAr()
            java.lang.String r6 = "dynamic_configs"
            r3.put(r6, r5)
        L_0x0310:
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            if (r3 == 0) goto L_0x031f
            org.json.JSONObject r5 = r0.HO
            java.lang.String r6 = "extension"
            org.json.JSONObject r3 = r3.IKr()
            r5.put(r6, r3)
        L_0x031f:
            org.json.JSONObject r7 = r0.HO
            goto L_0x0434
        L_0x0323:
            org.json.JSONObject r3 = r1.EM
            r0.ySz(r3)
            goto L_0x0434
        L_0x032a:
            r0.Eq = r4
            com.bytedance.sdk.openadsdk.core.eAq.EM.vDE r3 = r0.Dr
            r3.Is((boolean) r4)
            com.bytedance.sdk.openadsdk.eAq.rJU r3 = r0.DaZ
            if (r3 == 0) goto L_0x033a
            r3.Is()
            goto L_0x0434
        L_0x033a:
            com.bytedance.sdk.openadsdk.core.eAq.EM.vDE r3 = r0.Dr
            if (r3 == 0) goto L_0x0434
            r3.f_()
            goto L_0x0434
        L_0x0343:
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            if (r3 == 0) goto L_0x0434
            java.lang.String r3 = r3.Xr()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0434
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            java.lang.String r3 = r3.Xr()
            java.lang.String r5 = "data"
            r7.put(r5, r3)
            goto L_0x0434
        L_0x035e:
            boolean r3 = r0.Zgl
            java.lang.String r5 = "viewStatus"
            r7.put(r5, r3)
            goto L_0x0434
        L_0x0367:
            org.json.JSONObject r3 = r22.uQ()
            if (r3 == 0) goto L_0x0434
        L_0x036d:
            r7 = r3
            goto L_0x0434
        L_0x0370:
            com.bytedance.sdk.openadsdk.nO.Eq r3 = r0.nO
            if (r3 == 0) goto L_0x0434
            org.json.JSONObject r5 = r1.EM
            r3.Is(r5)
            goto L_0x0434
        L_0x037b:
            r22.bTR()
            goto L_0x0434
        L_0x0380:
            r0.oGK = r4
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            java.lang.String r5 = r0.Ki
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r3, (java.lang.String) r5, (int) r4, (org.json.JSONObject) r8)
            com.bytedance.sdk.openadsdk.core.vDE.EM r3 = r0.zN
            if (r3 == 0) goto L_0x0394
            boolean r5 = r0.by
            r3.eV(r5)
            goto L_0x0434
        L_0x0394:
            com.bytedance.sdk.openadsdk.nO.Eq r3 = r0.nO
            if (r3 == 0) goto L_0x03ac
            android.content.Context r5 = r0.qeX
            if (r5 == 0) goto L_0x03ac
            org.json.JSONObject r6 = r1.EM
            java.lang.String r8 = r0.Ki
            r3.Is(r5, r6, r8)
            com.bytedance.sdk.openadsdk.core.eAq.EM.vDE r3 = r0.Dr
            if (r3 == 0) goto L_0x0434
            r3.rJU()
            goto L_0x0434
        L_0x03ac:
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            java.lang.String r5 = r0.Ki
            r6 = -2
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r3, (java.lang.String) r5, (int) r6, (org.json.JSONObject) r8)
            goto L_0x0434
        L_0x03b6:
            org.json.JSONObject r3 = r0.hi
            if (r3 == 0) goto L_0x0434
            goto L_0x036d
        L_0x03bb:
            org.json.JSONObject r3 = r1.EM
            r0.feP(r3)
            goto L_0x0434
        L_0x03c2:
            r0.HO(r7)
            goto L_0x0434
        L_0x03c7:
            r22.iEF()
            goto L_0x0434
        L_0x03cc:
            com.bytedance.sdk.openadsdk.eAq.Is r3 = r0.Xfp
            if (r3 == 0) goto L_0x0434
            int r3 = r3.vDE()
            com.bytedance.sdk.openadsdk.eAq.Is r5 = r0.Xfp
            int r5 = r5.Is()
            java.lang.String r6 = "width"
            r7.put(r6, r3)
            java.lang.String r3 = "height"
            r7.put(r3, r5)
            goto L_0x0434
        L_0x03e5:
            vDE((org.json.JSONObject) r7)
            goto L_0x0434
        L_0x03e9:
            org.json.JSONObject r3 = r1.EM
            r0.eV((org.json.JSONObject) r3)
            goto L_0x0434
        L_0x03ef:
            org.json.JSONObject r3 = r1.EM
            r0.Bm(r3)
            goto L_0x0434
        L_0x03f5:
            org.json.JSONObject r3 = r1.EM
            boolean r5 = r0.Is((org.json.JSONObject) r3, (org.json.JSONObject) r7)
            if (r5 == 0) goto L_0x0434
            r0.Eq((org.json.JSONObject) r3)
            goto L_0x0434
        L_0x0401:
            org.json.JSONObject r3 = r1.EM
            r0.YWK(r3)
            goto L_0x0434
        L_0x0407:
            r22.ySz()
            goto L_0x0434
        L_0x040b:
            r0.eAq(r7)
            goto L_0x0434
        L_0x040f:
            r22.SSI()
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            java.lang.String r10 = r0.Ki
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r3, (java.lang.String) r10, (int) r6, (org.json.JSONObject) r8)
            android.content.Context r12 = r0.qeX
            if (r12 == 0) goto L_0x042d
            com.bytedance.sdk.openadsdk.nO.Eq r11 = r0.nO
            org.json.JSONObject r13 = r1.EM
            java.lang.String r14 = r0.vZ
            int r15 = r0.Bm
            boolean r3 = r0.uQ
            r16 = r3
            r11.Is(r12, r13, r14, r15, r16)
            goto L_0x0434
        L_0x042d:
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.ID
            java.lang.String r6 = r0.Ki
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r3, (java.lang.String) r6, (int) r5, (org.json.JSONObject) r8)
        L_0x0434:
            if (r2 != r4) goto L_0x0466
            java.lang.String r3 = r1.vDE
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0466
            java.lang.String r1 = r1.vDE
            r0.vDE((java.lang.String) r1, (org.json.JSONObject) r7)
            com.bytedance.sdk.openadsdk.core.VH r1 = com.bytedance.sdk.openadsdk.core.VH.vDE()
            boolean r1 = r1.Dv()
            if (r1 == 0) goto L_0x0466
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "[JSB-RSP] version:"
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = " data="
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r9, r1)
        L_0x0466:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vW.Is(com.bytedance.sdk.openadsdk.core.vW$vDE, int):org.json.JSONObject");
    }

    private void Is(JSONObject jSONObject, boolean z, String str) {
        eV eVVar;
        if (z) {
            try {
                String optString = jSONObject.optString("ad_extra_data");
                if (!TextUtils.isEmpty(optString) && new JSONObject(optString).optInt("agg_request_type", -1) == 1 && "click".equals(str) && (eVVar = this.Da) != null) {
                    eVVar.Is();
                }
            } catch (Throwable th) {
                ySz.Is("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    private boolean Is(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        String str2;
        int i;
        if (jSONObject != null) {
            i = jSONObject.optInt("landingStyle");
            str2 = jSONObject.optString("url");
            str = jSONObject.optString("fallback_url");
        } else {
            str2 = null;
            i = -1;
            str = null;
        }
        if (i == 1) {
            if (!com.bytedance.sdk.component.utils.ID.Is(str2)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                    return false;
                } catch (JSONException e) {
                    ySz.Is("TTAD.AndroidObject", "handleUrl, EX1->: ", e);
                    return false;
                }
            }
        } else if (i == 2) {
            try {
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                    jSONObject2.put("empty_url", 1);
                    return false;
                } else if (!com.bytedance.sdk.component.utils.ID.Is(str)) {
                    jSONObject2.put("invalid_url", 1);
                    return false;
                }
            } catch (JSONException e2) {
                ySz.Is("TTAD.AndroidObject", "handleUrl, EX2->: ", e2);
                return false;
            }
        }
        return true;
    }

    private void Is(String str, boolean z) {
        if (this.sp != null && !TextUtils.isEmpty(str)) {
            if (z) {
                this.sp.Is(str);
            } else {
                this.sp.vDE(str);
            }
        }
    }

    public void Is(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("time");
                String optString = jSONObject.optString("flag");
                sWS sws = this.feP;
                if (sws != null) {
                    sws.Is(optInt, optString);
                }
            } catch (JSONException unused) {
                ySz.Eq("TTAD.AndroidObject", "requestPauseVideo json exception");
            }
        }
    }

    private void Is(final vDE vde, final JSONObject jSONObject) {
        if (vde != null) {
            try {
                Is(vde.EM, (com.bytedance.sdk.openadsdk.eAq.EM) new com.bytedance.sdk.openadsdk.eAq.EM() {
                    public void Is(boolean z, List<feP> list) {
                        if (z) {
                            try {
                                jSONObject.put("creatives", vW.Is(list));
                                vW.this.vDE(vde.vDE, jSONObject);
                            } catch (Exception unused) {
                            }
                        } else {
                            vW.this.vDE(vde.vDE, jSONObject);
                        }
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    private boolean Is(String str, int i, com.bytedance.sdk.openadsdk.core.model.Bm bm) {
        HashMap<String, nO> hashMap;
        if (TextUtils.isEmpty(str) || (hashMap = this.JB) == null || hashMap.get(str) == null) {
            return false;
        }
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0049 A[Catch:{ Exception -> 0x003f }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0066 A[Catch:{ Exception -> 0x003f }, LOOP:0: B:26:0x0060->B:28:0x0066, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082 A[Catch:{ Exception -> 0x003f }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008f A[Catch:{ Exception -> 0x003f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(org.json.JSONObject r10, final com.bytedance.sdk.openadsdk.eAq.EM r11) {
        /*
            r9 = this;
            java.lang.String r0 = "common_params"
            java.lang.String r1 = "session_params"
            if (r11 != 0) goto L_0x0007
            return
        L_0x0007:
            com.bytedance.sdk.openadsdk.core.vW$8 r2 = new com.bytedance.sdk.openadsdk.core.vW$8     // Catch:{ Exception -> 0x003f }
            r2.<init>(r11)     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.feP r11 = r9.ID     // Catch:{ Exception -> 0x003f }
            if (r11 == 0) goto L_0x00b6
            java.lang.String r11 = r9.vZ     // Catch:{ Exception -> 0x003f }
            boolean r11 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x003f }
            if (r11 == 0) goto L_0x001a
            goto L_0x00b6
        L_0x001a:
            com.bytedance.sdk.openadsdk.core.model.feP r11 = r9.ID     // Catch:{ Exception -> 0x003f }
            int r11 = r11.WE()     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r9.ID     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.AdSlot r3 = r3.yy()     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.Xfp r4 = new com.bytedance.sdk.openadsdk.core.model.Xfp     // Catch:{ Exception -> 0x003f }
            r4.<init>()     // Catch:{ Exception -> 0x003f }
            r5 = 1
            r4.rJU = r5     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r9.ID     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.feP$Is r5 = r5.RP()     // Catch:{ Exception -> 0x003f }
            if (r5 != 0) goto L_0x0042
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r9.ID     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.aW r5 = r5.YOp()     // Catch:{ Exception -> 0x003f }
            if (r5 == 0) goto L_0x0045
            goto L_0x0042
        L_0x003f:
            r10 = move-exception
            goto L_0x00bc
        L_0x0042:
            r5 = 2
            r4.VH = r5     // Catch:{ Exception -> 0x003f }
        L_0x0045:
            org.json.JSONObject r5 = r9.Dv     // Catch:{ Exception -> 0x003f }
            if (r5 != 0) goto L_0x004e
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x003f }
            r5.<init>()     // Catch:{ Exception -> 0x003f }
        L_0x004e:
            if (r10 == 0) goto L_0x0074
            boolean r6 = r10.has(r1)     // Catch:{ Exception -> 0x003f }
            if (r6 == 0) goto L_0x0074
            org.json.JSONObject r1 = r10.optJSONObject(r1)     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x0074
            java.util.Iterator r6 = r1.keys()     // Catch:{ Exception -> 0x003f }
        L_0x0060:
            boolean r7 = r6.hasNext()     // Catch:{ Exception -> 0x003f }
            if (r7 == 0) goto L_0x0074
            java.lang.Object r7 = r6.next()     // Catch:{ Exception -> 0x003f }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x003f }
            java.lang.Object r8 = r1.opt(r7)     // Catch:{ Exception -> 0x003f }
            r5.put(r7, r8)     // Catch:{ Exception -> 0x003f }
            goto L_0x0060
        L_0x0074:
            r4.bTR = r5     // Catch:{ Exception -> 0x003f }
            if (r10 == 0) goto L_0x00a9
            boolean r1 = r10.has(r0)     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x00a9
            org.json.JSONObject r1 = r4.Da     // Catch:{ Exception -> 0x003f }
            if (r1 != 0) goto L_0x0089
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x003f }
            r1.<init>()     // Catch:{ Exception -> 0x003f }
            r4.Da = r1     // Catch:{ Exception -> 0x003f }
        L_0x0089:
            org.json.JSONObject r10 = r10.optJSONObject(r0)     // Catch:{ Exception -> 0x003f }
            if (r10 == 0) goto L_0x00a9
            java.util.Iterator r0 = r10.keys()     // Catch:{ Exception -> 0x003f }
        L_0x0093:
            boolean r1 = r0.hasNext()     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x00a9
            java.lang.Object r1 = r0.next()     // Catch:{ Exception -> 0x003f }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x003f }
            org.json.JSONObject r5 = r4.Da     // Catch:{ Exception -> 0x003f }
            java.lang.Object r6 = r10.opt(r1)     // Catch:{ Exception -> 0x003f }
            r5.put(r1, r6)     // Catch:{ Exception -> 0x003f }
            goto L_0x0093
        L_0x00a9:
            com.bytedance.sdk.openadsdk.core.ySz r10 = com.bytedance.sdk.openadsdk.core.uQ.Eq()     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.vW$9 r0 = new com.bytedance.sdk.openadsdk.core.vW$9     // Catch:{ Exception -> 0x003f }
            r0.<init>(r2)     // Catch:{ Exception -> 0x003f }
            r10.Is(r3, r4, r11, r0)     // Catch:{ Exception -> 0x003f }
            return
        L_0x00b6:
            r10 = 0
            r11 = 0
            r2.Is(r10, r11)     // Catch:{ Exception -> 0x003f }
            return
        L_0x00bc:
            java.lang.String r11 = "TTAD.AndroidObject"
            java.lang.String r0 = "get ads error"
            com.bytedance.sdk.component.utils.ySz.Is(r11, r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vW.Is(org.json.JSONObject, com.bytedance.sdk.openadsdk.eAq.EM):void");
    }

    public static JSONArray Is(List<feP> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i).FWH());
        }
        return jSONArray;
    }

    public boolean Is(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (VH.containsKey(uri.getHost())) {
                return true;
            }
            return false;
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public String Is(String str, String str2) {
        if (ID.eV(this.ID)) {
            if (m5.v.equals(str2)) {
                return sp.Is(this.Bm);
            }
            return "aggregate_page";
        } else if (SSI.eV(this.ID)) {
            return this.bTR;
        } else {
            if (this.aW != null) {
                return sp.Is(this.Bm);
            }
            return this.ySz == null ? sp.vDE(this.Bm) : str;
        }
    }

    public void Is(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof vDE) {
                try {
                    Is((vDE) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void Is(String str, JSONObject jSONObject) {
        Eq(str, jSONObject);
    }

    private void Is(feP fep, String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.vDE.Is is = new com.bytedance.sdk.openadsdk.core.vDE.Is(uQ.Is(), fep, str, this.Bm);
        is.Is(com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR.Is(uQ.Is(), str));
        if (!z) {
            is.Is(false);
        }
        is.onClick((View) null);
    }

    public void Is(JSONObject jSONObject, String str) {
        sWS sws = this.feP;
        if (sws != null) {
            sws.Is(str, jSONObject);
            return;
        }
        com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = this.Dr;
        if (vde != null) {
            vde.Is(str, jSONObject);
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        this.Dr = vde;
    }

    public void Is(Is is) {
        this.SFV = is;
    }
}
