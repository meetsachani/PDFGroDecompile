package com.bytedance.sdk.openadsdk.EM;

import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.rJU.Is.EM.Is.vDE;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Is.EM;
import com.bytedance.sdk.openadsdk.EM.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class Is implements vDE {
    private static final Map<String, String> PLq = new HashMap<String, String>() {
        {
            put("id", "extra_id");
            put("source", "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put(IronSourceConstants.EVENTS_ERROR_CODE, "error_code");
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };
    private static final Set<String> nO = new HashSet(Arrays.asList(new String[]{"insight_log"}));
    private String Bm;
    private int Da;
    private String Dv;
    private long EM;
    private boolean Eq;
    private String HO;
    private String ID;
    public final String Is;
    private int VH;
    private String Xfp;
    private String YWK;
    private int bTR;
    private final AtomicBoolean eAq = new AtomicBoolean(false);
    private long eV;
    private String feP;
    private int iEF;
    private final String rJU = "adiff";
    private String sWS;
    private String uQ;
    protected final JSONObject vDE;
    private JSONObject vZ = new JSONObject();
    private com.bytedance.sdk.openadsdk.EM.vDE.Is ySz;

    /* renamed from: com.bytedance.sdk.openadsdk.EM.Is$Is  reason: collision with other inner class name */
    public static final class C0064Is {
        private com.bytedance.sdk.openadsdk.EM.vDE.vDE Bm;
        /* access modifiers changed from: private */
        public String Da;
        /* access modifiers changed from: private */
        public boolean Dv;
        /* access modifiers changed from: private */
        public String EM;
        /* access modifiers changed from: private */
        public String Eq;
        /* access modifiers changed from: private */
        public int ID = -1;
        public int Is = -1;
        /* access modifiers changed from: private */
        public String PLq;
        /* access modifiers changed from: private */
        public String VH;
        private final long YWK;
        /* access modifiers changed from: private */
        public String bTR;
        /* access modifiers changed from: private */
        public final int eAq;
        /* access modifiers changed from: private */
        public String eV;
        /* access modifiers changed from: private */
        public JSONObject nO;
        /* access modifiers changed from: private */
        public String rJU;
        /* access modifiers changed from: private */
        public com.bytedance.sdk.openadsdk.EM.vDE.Is sWS;
        /* access modifiers changed from: private */
        public int uQ = -1;
        /* access modifiers changed from: private */
        public String vDE;
        /* access modifiers changed from: private */
        public String vZ;
        private String ySz;

        public C0064Is(long j, feP fep) {
            if (fep != null) {
                this.Dv = SSI.vDE(fep);
                this.uQ = fep.Zc();
                this.ID = fep.SFV();
                this.Is = fep.sLi();
            }
            this.YWK = j;
            this.eAq = ID.Eq(uQ.Is());
        }

        public C0064Is Da(String str) {
            this.ySz = str;
            return this;
        }

        public C0064Is EM(String str) {
            this.eV = str;
            return this;
        }

        public C0064Is Eq(String str) {
            this.EM = str;
            return this;
        }

        public C0064Is bTR(String str) {
            this.bTR = str;
            return this;
        }

        public C0064Is eV(String str) {
            this.Da = str;
            return this;
        }

        public C0064Is rJU(String str) {
            this.VH = str;
            return this;
        }

        public C0064Is vDE(String str) {
            this.Eq = str;
            return this;
        }

        public C0064Is Is(String str) {
            this.vZ = str;
            return this;
        }

        public C0064Is Is(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.nO = jSONObject;
            return this;
        }

        public void Is(com.bytedance.sdk.openadsdk.EM.vDE.Is is) {
            com.bytedance.sdk.openadsdk.rJU.vDE.Is().Is(this.EM, this.ySz, this.bTR, this.Eq);
            this.sWS = is;
            final Is is2 = new Is(this);
            try {
                com.bytedance.sdk.openadsdk.EM.vDE.vDE vde = this.Bm;
                if (vde != null) {
                    vde.Is(is2.vDE, this.YWK);
                } else {
                    new Eq().Is(is2.vDE, this.YWK);
                }
            } catch (Throwable unused) {
            }
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                jT.Eq(new Da("dispatchEvent") {
                    public void run() {
                        EM.Is(is2);
                    }
                });
            } else {
                EM.Is(is2);
            }
        }
    }

    public Is(String str, JSONObject jSONObject) {
        this.Is = str;
        this.vDE = jSONObject;
    }

    private boolean Is(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.getClass();
        char c = 65535;
        switch (str2.hashCode()) {
            case 111399750:
                if (str2.equals("umeng")) {
                    c = 0;
                    break;
                }
                break;
            case 278118976:
                if (str2.equals("event_v1")) {
                    c = 1;
                    break;
                }
                break;
            case 278118978:
                if (str2.equals("event_v3")) {
                    c = 2;
                    break;
                }
                break;
            case 1844205361:
                if (str2.equals("app_union")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    private void bTR() throws JSONException {
        this.vDE.putOpt("app_log_url", this.Xfp);
        this.vDE.putOpt("tag", this.Bm);
        this.vDE.putOpt("label", this.sWS);
        this.vDE.putOpt("category", this.YWK);
        if (!TextUtils.isEmpty(this.uQ)) {
            try {
                this.vDE.putOpt("value", Long.valueOf(Long.parseLong(this.uQ)));
            } catch (NumberFormatException unused) {
                this.vDE.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.Dv)) {
            try {
                this.vDE.putOpt("ext_value", Long.valueOf(Long.parseLong(this.Dv)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.HO)) {
            this.vDE.putOpt("log_extra", this.HO);
        }
        if (!TextUtils.isEmpty(this.feP)) {
            try {
                this.vDE.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.feP)));
            } catch (NumberFormatException unused3) {
            }
        }
        Is(this.vDE, this.sWS);
        try {
            this.vDE.putOpt("nt", Integer.valueOf(this.iEF));
        } catch (Exception unused4) {
        }
        Iterator<String> keys = this.vZ.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.vDE.putOpt(next, this.vZ.opt(next));
        }
    }

    private void rJU() {
        JSONObject jSONObject = this.vZ;
        if (jSONObject != null) {
            String optString = jSONObject.optString("value");
            String optString2 = this.vZ.optString("category");
            String optString3 = this.vZ.optString("log_extra");
            if (Is(this.uQ, this.YWK, this.HO)) {
                if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(optString2) && !vDE(optString2)) {
                    return;
                }
            } else if ((!TextUtils.isEmpty(optString) && !TextUtils.equals(optString, "0")) || (!TextUtils.isEmpty(this.uQ) && !TextUtils.equals(this.uQ, "0"))) {
                if ((!TextUtils.isEmpty(this.YWK) && vDE(this.YWK)) || (!TextUtils.isEmpty(optString2) && vDE(optString2))) {
                    if (TextUtils.isEmpty(this.HO) && TextUtils.isEmpty(optString3)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else if (!Is(this.uQ, this.YWK, this.HO)) {
            return;
        }
        this.EM = (long) EM.Is.incrementAndGet();
    }

    private boolean vDE(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 111399750:
                if (str.equals("umeng")) {
                    c = 0;
                    break;
                }
                break;
            case 278118976:
                if (str.equals("event_v1")) {
                    c = 1;
                    break;
                }
                break;
            case 278118978:
                if (str.equals("event_v3")) {
                    c = 2;
                    break;
                }
                break;
            case 1844205361:
                if (str.equals("app_union")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    public String EM() {
        return this.Is;
    }

    public JSONObject Eq() {
        if (this.eAq.get()) {
            return this.vDE;
        }
        try {
            bTR();
            if (this.vDE.has("ad_extra_data")) {
                Object opt = this.vDE.opt("ad_extra_data");
                if (opt != null) {
                    if (opt instanceof JSONObject) {
                        this.vDE.put("ad_extra_data", Is((JSONObject) opt).toString());
                    } else if (opt instanceof String) {
                        this.vDE.put("ad_extra_data", Is(new JSONObject((String) opt)).toString());
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", this.Is);
                    if (this.Eq) {
                        jSONObject.put("interaction_method", this.bTR);
                        jSONObject.put("real_interaction_method", this.Da);
                        jSONObject.put("image_mode", this.VH);
                    }
                    this.vDE.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException e) {
                    ySz.Eq("AdEvent", "json error", e.getMessage());
                }
            }
        } catch (JSONException e2) {
            ySz.Eq("AdEvent", "json error", e2.getMessage());
        } catch (Throwable unused) {
        }
        this.eAq.set(true);
        return this.vDE;
    }

    public boolean eV() {
        Set<String> eAq2;
        if (this.vDE == null || (eAq2 = uQ.EM().eAq()) == null) {
            return false;
        }
        String optString = this.vDE.optString("label");
        if (!TextUtils.isEmpty(optString)) {
            return eAq2.contains(optString);
        }
        if (TextUtils.isEmpty(this.sWS)) {
            return false;
        }
        return eAq2.contains(this.sWS);
    }

    private void vDE(JSONObject jSONObject) {
        if (jSONObject != null) {
            for (String next : PLq.keySet()) {
                try {
                    if (jSONObject.has(next)) {
                        Object opt = jSONObject.opt(next);
                        jSONObject.remove(next);
                        jSONObject.put(PLq.get(next), opt);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private JSONObject Is(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.Is);
            }
            if (this.Eq) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.bTR);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.Da);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.VH);
                }
            }
            if (com.bytedance.sdk.openadsdk.feP.Is.Is("replace_log_extra_key", false)) {
                vDE(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.Is + "-" + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            ySz.Eq("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    public Is(C0064Is is) {
        if (TextUtils.isEmpty(is.vDE)) {
            this.Is = Xfp.Is();
        } else {
            this.Is = is.vDE;
        }
        this.ySz = is.sWS;
        this.HO = is.rJU;
        this.Bm = is.Eq;
        this.sWS = is.EM;
        if (TextUtils.isEmpty(is.eV)) {
            this.YWK = "app_union";
        } else {
            this.YWK = is.eV;
        }
        this.feP = is.PLq;
        this.uQ = is.Da;
        this.Dv = is.VH;
        this.ID = is.bTR;
        this.iEF = is.eAq;
        this.Xfp = is.vZ;
        this.vZ = is.nO = is.nO != null ? is.nO : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.vDE = jSONObject;
        if (!TextUtils.isEmpty(is.vZ)) {
            try {
                jSONObject.put("app_log_url", is.vZ);
            } catch (JSONException e) {
                ySz.Eq("AdEvent", e.getMessage());
            }
        }
        this.bTR = is.uQ;
        this.Da = is.ID;
        this.VH = is.Is;
        this.Eq = is.Dv;
        this.eV = System.currentTimeMillis();
        rJU();
    }

    public long vDE() {
        return this.EM;
    }

    public JSONObject Is(boolean z) {
        JSONObject Eq2 = Eq();
        if (z) {
            try {
                JSONObject jSONObject = new JSONObject(Eq2.toString());
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                if (optJSONObject != null) {
                    optJSONObject.remove("app_log_url");
                }
                return jSONObject;
            } catch (JSONException e) {
                ySz.Eq("AdEvent", e.getMessage());
                return Eq2;
            }
        } else {
            JSONObject jSONObject2 = new JSONObject(Eq2.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        }
    }

    public JSONObject Is(String str) {
        return Eq();
    }

    public long Is() {
        return this.eV;
    }

    private static void Is(JSONObject jSONObject, String str) {
        try {
            Set<String> set = nO;
            if (set.contains(str)) {
                return;
            }
            if (!set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            ySz.Eq("AdEvent", th);
        }
    }
}
