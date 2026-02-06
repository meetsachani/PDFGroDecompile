package com.bytedance.sdk.component.adexpress.dynamic.eV;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Eq;
import com.bytedance.sdk.component.adexpress.dynamic.EM.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.eV.eV;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.facebook.internal.NativeProtocol;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class rJU {
    private static HashMap<String, String> bTR;
    private Is EM;
    private Eq Eq;
    private JSONObject Is;
    private Eq eV;
    private EM rJU;
    private JSONObject vDE;

    public static class Is {
        boolean Eq;
        float Is;
        float vDE;

        public static Is Is(JSONObject jSONObject) {
            Is is = new Is();
            if (jSONObject != null) {
                is.Is = (float) jSONObject.optDouble("width");
                is.vDE = (float) jSONObject.optDouble("height");
                is.Eq = jSONObject.optBoolean("isLandscape");
            }
            return is;
        }
    }

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        bTR = hashMap;
        hashMap.put("subtitle", "description");
        bTR.put("source", "source|app.app_name");
        bTR.put("screenshot", "dynamic_creative.screenshot");
    }

    public rJU(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.Is = jSONObject;
        this.vDE = jSONObject2;
        this.Eq = new Eq(jSONObject2);
        this.EM = Is.Is(jSONObject3);
        this.rJU = EM.Is(jSONObject4);
    }

    private void vDE(Da da) {
        Eq eq;
        Object Is2;
        Object Is3;
        Object Is4;
        Object Is5;
        if (da != null && (eq = this.Eq) != null && (Is2 = eq.Is("image.0.url")) != null) {
            String valueOf = String.valueOf(Is2);
            if (!TextUtils.isEmpty(valueOf) && (Is3 = this.Eq.Is("title")) != null) {
                String valueOf2 = String.valueOf(Is3);
                if (!TextUtils.isEmpty(valueOf2) && (Is4 = this.Eq.Is("description")) != null) {
                    String valueOf3 = String.valueOf(Is4);
                    if (!TextUtils.isEmpty(valueOf3) && (Is5 = this.Eq.Is("icon")) != null) {
                        String valueOf4 = String.valueOf(Is5);
                        if (!TextUtils.isEmpty(valueOf4)) {
                            Object Is6 = this.Eq.Is("app.app_name");
                            Object Is7 = this.Eq.Is("source");
                            if (Is6 != null || Is7 != null) {
                                if (Is6 == null) {
                                    Is6 = Is7;
                                }
                                String valueOf5 = String.valueOf(Is6);
                                if (!TextUtils.isEmpty(valueOf5)) {
                                    da.Is("imageUrl", valueOf);
                                    da.Is("title", valueOf2);
                                    da.Is("description", valueOf3);
                                    da.Is("icon", valueOf4);
                                    da.Is(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, valueOf5);
                                    da.Is(true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public Da Is(double d, int i, double d2, String str, vZ vZVar) {
        JSONObject jSONObject;
        this.Eq.Is();
        try {
            jSONObject = new JSONObject(this.rJU.vDE);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        Da Is2 = Is(EM.Is(this.Is, jSONObject), (Da) null);
        Is(Is2);
        eV eVVar = new eV(d, i, d2, str, vZVar);
        eV.Is is = new eV.Is();
        Is is2 = this.EM;
        is.Is = is2.Is;
        is.vDE = is2.vDE;
        is.Eq = 0.0f;
        eVVar.Is(is);
        eVVar.Is(Is2, 0.0f, 0.0f);
        eVVar.Is();
        vDE vde = eVVar.Is;
        if (vde.EM == 65536.0f) {
            return null;
        }
        return vde.rJU;
    }

    private void Is(Da da) {
        int i;
        float f;
        if (da != null) {
            if (com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq() != null) {
                i = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq().sWS();
            } else {
                i = bTR.Is(com.bytedance.sdk.component.adexpress.EM.Is());
            }
            int vDE2 = bTR.vDE(com.bytedance.sdk.component.adexpress.EM.Is(), (float) i);
            Is is = this.EM;
            if (is.Eq) {
                f = is.Is;
            } else {
                f = Math.min(is.Is, (float) vDE2);
            }
            if (this.EM.vDE == 0.0f) {
                da.eV(f);
                da.nO().eV().nO("auto");
                da.rJU(0.0f);
                return;
            }
            da.eV(f);
            int vDE3 = bTR.vDE(com.bytedance.sdk.component.adexpress.EM.Is(), (float) bTR.vDE(com.bytedance.sdk.component.adexpress.EM.Is()));
            Is is2 = this.EM;
            da.rJU(is2.Eq ? is2.vDE : Math.min(is2.vDE, (float) vDE3));
            da.nO().eV().nO("fixed");
        }
    }

    public Da Is(JSONObject jSONObject, Da da) {
        int i;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.equals(optString, "custom-component-vessel")) {
            int optInt = jSONObject.optInt("componentId");
            if (this.rJU != null) {
                Eq eq = new Eq();
                this.eV = eq;
                JSONObject Is2 = eq.Is(this.rJU.Is, optInt, jSONObject);
                if (Is2 != null) {
                    jSONObject = Is2;
                }
            }
        }
        Da Is3 = Is(jSONObject);
        Is3.Is(da);
        JSONArray optJSONArray = jSONObject.optJSONArray("children");
        if (optJSONArray == null) {
            Is3.Is((List<Da>) null);
            return Is3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONArray optJSONArray2 = optJSONArray.optJSONArray(i2);
            if (optJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(optString, "tag-group")) {
                    i = Is3.nO().eV().mKm();
                } else {
                    i = optJSONArray2.length();
                }
                for (int i3 = 0; i3 < i; i3++) {
                    Da Is4 = Is(optJSONArray2.optJSONObject(i3), Is3);
                    if (com.bytedance.sdk.component.adexpress.EM.vDE() && "skip-with-time".equals(Is3.nO().vDE()) && !d9.h.T.equals(Is3.iEF()) && !TextUtils.isEmpty(Is3.iEF())) {
                        Is4.Eq(Is3.iEF());
                    }
                    arrayList.add(Is4);
                    arrayList3.add(Is4);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            Is3.Is((List<Da>) arrayList);
        }
        if (arrayList2.size() > 0) {
            Is3.vDE((List<List<Da>>) arrayList2);
        }
        return Is3;
    }

    public Da Is(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("id");
        JSONObject optJSONObject = jSONObject.optJSONObject("values");
        VH.Is(optString, optJSONObject);
        JSONObject Is2 = VH.Is(optString, VH.Is(jSONObject.optJSONArray("sceneValues")), optJSONObject);
        Da da = new Da();
        if (TextUtils.isEmpty(optString2)) {
            da.vDE(String.valueOf(da.hashCode()));
        } else {
            da.vDE(optString2);
        }
        if (optJSONObject != null) {
            vDE(da);
            da.Eq((float) optJSONObject.optDouble("x"));
            da.EM((float) optJSONObject.optDouble("y"));
            da.eV((float) optJSONObject.optDouble("width"));
            da.rJU((float) optJSONObject.optDouble("height"));
            da.bTR((float) optJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV eVVar = new com.bytedance.sdk.component.adexpress.dynamic.EM.eV();
            eVVar.Is(optString);
            eVVar.vDE(optJSONObject.optString("data"));
            eVVar.Eq(optJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU Is3 = com.bytedance.sdk.component.adexpress.dynamic.EM.rJU.Is(optJSONObject);
            eVVar.Is(Is3);
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU Is4 = com.bytedance.sdk.component.adexpress.dynamic.EM.rJU.Is(Is2);
            if (Is4 == null) {
                eVVar.vDE(Is3);
            } else {
                eVVar.vDE(Is4);
            }
            Is(Is3);
            Is(Is4);
            if (TextUtils.equals(optString, "video-image-budget") && (jSONObject2 = this.vDE) != null) {
                Is(eVVar, jSONObject2.optInt("image_mode"));
            }
            String vDE2 = eVVar.vDE();
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU eV2 = eVVar.eV();
            if (bTR.containsKey(vDE2) && !eV2.Zc()) {
                eV2.ySz(bTR.get(vDE2));
            }
            if (eV2.Zc()) {
                str = eVVar.Eq();
            } else {
                str = Is(eVVar.Eq());
            }
            if (com.bytedance.sdk.component.adexpress.EM.vDE()) {
                if (TextUtils.equals(vDE2, "star") || TextUtils.equals(vDE2, "text_star")) {
                    str = Is("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(vDE2, "score-count") || TextUtils.equals(vDE2, "score-count-type-1") || TextUtils.equals(vDE2, "score-count-type-2")) {
                    str = Is("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(vDE2) && Is3.wt()) {
                    str = Is("image.0.url");
                }
            }
            if (TextUtils.isEmpty(Is()) || (!TextUtils.equals("logo-union", optString) && !TextUtils.equals("logo", optString))) {
                eVVar.vDE(str);
            } else {
                StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "adx:");
                OooOO0o.append(Is());
                eVVar.vDE(OooOO0o.toString());
            }
            da.Is(eVVar);
        }
        return da;
    }

    private void Is(com.bytedance.sdk.component.adexpress.dynamic.EM.eV eVVar, int i) {
        int lastIndexOf;
        if (i == 5 || i == 15 || i == 50 || i == 154) {
            eVVar.Is("video");
            String Is2 = VH.Is("video");
            eVVar.eV().ySz(Is2);
            String Is3 = VH.Is("video", "clickArea");
            if (!TextUtils.isEmpty(Is3)) {
                eVVar.eV().sWS(Is3);
                eVVar.bTR().sWS(Is3);
            }
            eVVar.bTR().ySz(Is2);
            eVVar.vDE(Is2);
            eVVar.eV().rU();
            return;
        }
        eVVar.Is("image");
        String Is4 = VH.Is("image");
        com.bytedance.sdk.component.adexpress.dynamic.EM.rJU eV2 = eVVar.eV();
        eV2.ySz(Is4);
        eVVar.bTR().ySz(Is4);
        String Is5 = VH.Is("image", "clickArea");
        if (!TextUtils.isEmpty(Is5)) {
            eV2.sWS(Is5);
            eVVar.bTR().sWS(Is5);
        }
        JSONObject ki = eV2.ki();
        if (ki != null) {
            eV2.iEF(ki.optString("imageLottieTosPath"));
            eV2.eAq(ki.optBoolean("animationsLoop"));
            eV2.SSI(ki.optInt("lottieAppNameMaxLength"));
            eV2.zN(ki.optInt("lottieAdDescMaxLength"));
            eV2.hi(ki.optInt("lottieAdTitleMaxLength"));
        }
        eVVar.vDE(Is4);
        if (Is4 != null && (lastIndexOf = Is4.lastIndexOf(".")) > 0) {
            String substring = Is4.substring(0, lastIndexOf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", Is(substring + ".width"));
                jSONObject.put("height", Is(substring + ".height"));
            } catch (JSONException unused) {
            }
            eVVar.Eq(jSONObject.toString());
        }
        eV2.JSb();
    }

    private String Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.Eq.vDE(str2)) {
                String valueOf = String.valueOf(this.Eq.Is(str2));
                if (!TextUtils.isEmpty(valueOf)) {
                    return valueOf;
                }
            }
        }
        return "";
    }

    private String Is() {
        Object Is2;
        Eq eq = this.Eq;
        if (eq == null || (Is2 = eq.Is("adx_name")) == null) {
            return "";
        }
        return String.valueOf(Is2);
    }

    private void Is(com.bytedance.sdk.component.adexpress.dynamic.EM.rJU rju) {
        if (rju != null) {
            String aW = rju.aW();
            if (com.bytedance.sdk.component.adexpress.EM.vDE()) {
                String Eq2 = bTR.Eq(com.bytedance.sdk.component.adexpress.EM.Is());
                if ("zh".equals(Eq2)) {
                    Eq2 = "cn";
                }
                if (!TextUtils.isEmpty(Eq2) && rju.rJU() != null) {
                    String optString = rju.rJU().optString(Eq2);
                    if (!TextUtils.isEmpty(optString)) {
                        aW = optString;
                    }
                }
            }
            if (!TextUtils.isEmpty(aW)) {
                int indexOf = aW.indexOf("{{");
                int indexOf2 = aW.indexOf("}}");
                if (indexOf < 0 || indexOf2 < 0 || indexOf2 < indexOf) {
                    rju.eAq(aW);
                    return;
                }
                String Is2 = Is(aW.substring(indexOf + 2, indexOf2));
                StringBuilder sb = new StringBuilder(aW.substring(0, indexOf));
                if (!TextUtils.isEmpty(Is2)) {
                    sb.append(Is2);
                }
                sb.append(aW.substring(indexOf2 + 2));
                rju.eAq(sb.toString());
            }
        }
    }
}
