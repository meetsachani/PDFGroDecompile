package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.internal.ServerProtocol;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class Is {
    private ySz Bm;
    private feP Da;
    private C0081Is EM;
    private String Eq;
    private String Is;
    private JSONObject PLq = new JSONObject();
    private boolean VH;
    private boolean YWK;
    private long bTR;
    private volatile boolean eAq = false;
    private boolean eV;
    private HO nO;
    private List<feP> rJU = new ArrayList();
    private String sWS;
    private feP uQ;
    private int vDE;
    private int vZ;

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.Is$Is  reason: collision with other inner class name */
    public static class C0081Is extends feP.Is {
        private int Is;

        public void Is(int i) {
            this.Is = i;
        }

        public JSONObject vDE() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", rJU());
                jSONObject.put("md5", bTR());
                jSONObject.put("url", Da());
                jSONObject.put("data", VH());
                jSONObject.put("diff_data", nO());
                jSONObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, eV());
                jSONObject.put("dynamic_creative", PLq());
                jSONObject.put("count_down_time", Is());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public int Is() {
            return this.Is;
        }

        public static C0081Is Is(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0081Is is = new C0081Is();
            is.Eq(jSONObject.optString("id"));
            is.EM(jSONObject.optString("md5"));
            is.eV(jSONObject.optString("url"));
            is.rJU(jSONObject.optString("data"));
            is.bTR(jSONObject.optString("diff_data"));
            is.vDE(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION));
            is.Da(jSONObject.optString("dynamic_creative"));
            is.Is(jSONObject.optInt("count_down_time"));
            if (Is(is)) {
                return is;
            }
            return null;
        }

        private static boolean Is(C0081Is is) {
            if (is != null && !TextUtils.isEmpty(is.rJU()) && !TextUtils.isEmpty(is.Da())) {
                return true;
            }
            return false;
        }
    }

    public boolean Bm() {
        return this.vZ == 1;
    }

    public boolean Da() {
        if (nO() == null || eV() == null || eV().size() <= 1) {
            this.eV = false;
            Is((C0081Is) null);
        } else {
            this.eV = true;
        }
        return this.eV;
    }

    public feP Dv() {
        return this.Da;
    }

    public int EM() {
        return this.vDE;
    }

    public boolean Eq() {
        return this.YWK;
    }

    public String ID() {
        return this.sWS;
    }

    public JSONObject Is() {
        return this.PLq;
    }

    public ySz PLq() {
        return this.Bm;
    }

    public boolean VH() {
        return this.VH;
    }

    public HO YWK() {
        return this.nO;
    }

    public feP bTR() {
        if (this.rJU.size() > 0) {
            return this.rJU.get(0);
        }
        return null;
    }

    public boolean eAq() {
        return this.eAq;
    }

    public List<feP> eV() {
        return this.rJU;
    }

    public C0081Is nO() {
        return this.EM;
    }

    public boolean rJU() {
        List<feP> list = this.rJU;
        return list != null && list.size() > 0;
    }

    public feP sWS() {
        return this.uQ;
    }

    @Nullable
    public JSONObject uQ() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0081Is nO2 = nO();
            if (nO2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject vDE2 = nO2.vDE();
                if (vDE2 != null) {
                    jSONObject2.put("tpl_info", vDE2);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            ySz PLq2 = PLq();
            if (PLq2 != null) {
                jSONObject.put("loop_config", PLq2.PLq());
            }
            HO YWK2 = YWK();
            if (YWK2 != null) {
                jSONObject.put("multi_ad_config", YWK2.uQ());
            }
            List<feP> list = this.rJU;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.rJU.size(); i++) {
                    jSONArray.put(this.rJU.get(i).FWH());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.VH);
            jSONObject.put("multi_ad_style", this.vZ);
            jSONObject.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.Is);
            return jSONObject;
        } catch (Throwable th) {
            ySz.Is("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public String vDE() {
        feP bTR2 = bTR();
        if (bTR2 != null) {
            return bTR2.EX();
        }
        return "";
    }

    public void vZ() {
        this.eAq = false;
    }

    public void Eq(int i) {
        this.vZ = i;
    }

    public void Is(JSONObject jSONObject) {
        this.PLq = jSONObject;
    }

    public static Is Eq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            Is is = new Is();
            JSONObject optJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (optJSONObject != null) {
                is.vDE(optJSONObject);
            }
            is.Is(ySz.Is(jSONObject.optJSONObject("loop_config")));
            is.Eq(jSONObject.optInt("multi_ad_style", 0));
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    feP Is2 = vDE.Is(optJSONArray.optJSONObject(i), (AdSlot) null, (Xfp) null, is);
                    if (Is2 != null) {
                        arrayList.add(Is2);
                    }
                }
                is.Is((List<feP>) arrayList);
            }
            is.Is(jSONObject.optBoolean("is_choose_ad_original", false));
            is.Is(jSONObject.optString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, ""));
            String optString = jSONObject.optString("multi_ad_config");
            if (!TextUtils.isEmpty(optString)) {
                is.Is(HO.Is(optString));
            }
            return is;
        } catch (Throwable th) {
            ySz.Is("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public feP Is(int i) {
        this.rJU.size();
        if (i >= this.rJU.size() || i < 0) {
            i = 0;
        }
        feP fep = this.rJU.get(i);
        this.uQ = fep;
        this.YWK = true;
        return fep;
    }

    public void vDE(int i) {
        this.vDE = i;
    }

    public void vDE(String str) {
        this.Eq = str;
    }

    public void vDE(JSONObject jSONObject) {
        if (jSONObject != null) {
            Is(C0081Is.Is(jSONObject.optJSONObject("tpl_info")));
        }
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(feP fep) {
        this.Da = fep;
    }

    public void Is(feP fep) {
        this.rJU.add(fep);
        if (this.uQ == null) {
            this.uQ = fep;
        }
    }

    public void Is(List<feP> list) {
        this.rJU = list;
        if (!list.isEmpty()) {
            this.uQ = list.get(0);
        }
    }

    public void Is(long j) {
        this.bTR = j;
    }

    public static Map<String, feP> Is(Is is) {
        if (is == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (feP next : is.eV()) {
            if (!TextUtils.isEmpty(next.kGI())) {
                hashMap.put(next.kGI(), next);
            }
        }
        if (hashMap.size() != 0) {
            return hashMap;
        }
        return null;
    }

    public void Eq(String str) {
        this.sWS = str;
    }

    public void Is(boolean z) {
        this.VH = z;
    }

    public void Is(C0081Is is) {
        this.EM = is;
        if (is != null) {
            com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Is(feP.Is.Is(is, ""));
        }
    }

    public void Is(ySz ysz) {
        this.Bm = ysz;
    }

    public void Is(HO ho) {
        this.nO = ho;
    }
}
