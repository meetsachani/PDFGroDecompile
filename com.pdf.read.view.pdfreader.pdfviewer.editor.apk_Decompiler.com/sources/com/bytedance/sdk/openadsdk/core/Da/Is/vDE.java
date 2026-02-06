package com.bytedance.sdk.openadsdk.core.Da.Is;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.Is;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.aW;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.bTR.Eq;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONArray;
import org.json.JSONObject;

public class vDE {
    public static String Is = "https://pag_open_icon_id/appicon.png";
    private static String vDE = "";

    public static boolean Eq() {
        return true;
    }

    public static String Is() {
        return vDE;
    }

    public static JSONObject vDE() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("language", eAq.vDE());
            jSONObject.put("xSetting", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            vW.vDE(jSONObject3);
            jSONObject3.put(ne.G, "android");
            jSONObject.put("xAppInfo", jSONObject3);
        } catch (Exception e) {
            ySz.Eq("TemplateUtils", e.getMessage());
        }
        return jSONObject;
    }

    private static JSONObject Eq(feP fep) {
        JSONObject jSONObject = new JSONObject();
        try {
            vW.Is(jSONObject, fep);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject Is(float f, float f2, boolean z, @NonNull feP fep) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ne.G, "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", (double) f);
            jSONObject2.put("height", (double) f2);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            if (fep != null) {
                if (fep.lP()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject.put("choose_ui_data", jSONObject3);
                    Is.C0081Is Yw = fep.Yw();
                    JSONObject vDE2 = Yw.vDE();
                    if (TextUtils.isEmpty(Yw.VH())) {
                        vDE2.put("data", vDE((feP.Is) Yw));
                    }
                    jSONObject3.put("tpl_info", vDE2);
                    JSONArray jSONArray = new JSONArray();
                    jSONObject.put("creatives", jSONArray);
                    for (feP next : fep.Mu()) {
                        JSONObject Is2 = Is(false, next);
                        if (Is2 != null) {
                            Is2.put("template_Plugin", vDE(next.RP()));
                            Is2.put("diff_template_Plugin", Is(next.RP()));
                            jSONArray.put(Is2);
                        }
                    }
                    return jSONObject;
                }
            }
            jSONObject.put("creative", Is(false, fep));
            jSONObject.put("template_Plugin", vDE(fep.RP()));
            jSONObject.put("diff_template_Plugin", Is(fep.RP()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String vDE(feP.Is is) {
        com.bytedance.sdk.component.adexpress.Is.Eq.vDE Eq;
        if (is == null) {
            return "";
        }
        String VH = is.VH();
        if (!TextUtils.isEmpty(VH) || (Eq = com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Eq(is.rJU())) == null) {
            return VH;
        }
        return Eq.eV();
    }

    public static Map<String, String> vDE(feP fep) {
        HashMap hashMap = null;
        if (fep == null) {
            return null;
        }
        List<YWK> ki = fep.ki();
        if (ki != null && ki.size() > 0) {
            hashMap = new HashMap();
            for (YWK next : ki) {
                if (next != null) {
                    hashMap.put(next.Is(), next.bTR());
                }
            }
            YWK Kc = fep.Kc();
            if (Kc != null) {
                hashMap.put(Kc.Is(), Kc.bTR());
            }
        }
        return hashMap;
    }

    public static JSONObject Is(feP fep) {
        JSONObject jSONObject = null;
        if (fep == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                vW.vDE(jSONObject3);
                jSONObject3.put(ne.G, "android");
                jSONObject2.put("xAppInfo", jSONObject3);
                JSONObject vDE2 = vW.vDE(fep);
                vDE2.put("language", eAq.vDE());
                jSONObject2.put("xSetting", vDE2);
                Is(jSONObject2, fep, false);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
            }
        } catch (Throwable th2) {
            th = th2;
            th.getMessage();
            return jSONObject;
        }
    }

    private static void Is(JSONObject jSONObject, feP fep, boolean z) {
        if (fep != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            String Xg = fep.Xg();
            if (Xg != null) {
                try {
                    if (jSONObject.has("raw_response_info")) {
                        jSONObject.remove("raw_response_info");
                    }
                    JSONObject jSONObject2 = new JSONObject(Xg);
                    int SFV = fep.SFV();
                    if (!(SFV == 43 || SFV == 44)) {
                        JSONArray optJSONArray = jSONObject2.optJSONArray("creatives");
                        if (z && optJSONArray != null && optJSONArray.length() > 0) {
                            optJSONArray.remove(0);
                        }
                        jSONObject.put("xRestCreatives", optJSONArray);
                    }
                    jSONObject2.remove("creatives");
                    jSONObject.put("xRestResponse", jSONObject2);
                } catch (Throwable th) {
                    ySz.Is("TemplateUtils", "filterTemplateInfo", th);
                }
            }
        }
    }

    public static JSONObject Is(float f, float f2, boolean z, @NonNull feP fep, String str, Eq eq) {
        vDE = "";
        JSONObject jSONObject = null;
        if (fep == null) {
            return null;
        }
        try {
            jSONObject = fep.FWH();
            Is(jSONObject, fep, str);
            JSONObject vDE2 = vW.vDE(fep);
            vDE2.put("language", eAq.vDE());
            jSONObject.put("xSetting", vDE2);
            jSONObject.put("xAdInfo", Is(str, Eq(fep), fep));
            JSONObject jSONObject2 = new JSONObject();
            vW.vDE(jSONObject2);
            jSONObject2.put(ne.G, "android");
            jSONObject.put("xAppInfo", jSONObject2);
            Is(jSONObject, fep, true);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("width", (double) f);
            jSONObject3.put("height", (double) f2);
            if (z) {
                jSONObject3.put("isLandscape", true);
            }
            jSONObject.put("xSize", jSONObject3);
            if (eq != null) {
                eq.Is("adv3");
            }
            aW YOp = fep.YOp();
            if (YOp != null) {
                String EM = YOp.EM();
                if (!TextUtils.isEmpty(EM)) {
                    jSONObject.put("xTemplate", new JSONObject(EM));
                    vDE = "getTemplate success by local data";
                    if (eq != null) {
                        eq.vDE(ImagesContract.LOCAL);
                    }
                } else {
                    String Is2 = com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is("adv3", YOp.Is(), YOp.vDE());
                    if (!TextUtils.isEmpty(Is2)) {
                        jSONObject.put("xTemplate", new JSONObject(Is2));
                        vDE = "getTemplate success by db data";
                        if (eq != null) {
                            eq.vDE(ImagesContract.LOCAL);
                        }
                    } else {
                        String str2 = "local db data is null id is " + YOp.Is() + " md5 is " + YOp.vDE();
                        vDE = str2;
                        if (eq != null) {
                            eq.Is(3, str2, "net");
                        }
                    }
                }
            }
        } catch (Exception e) {
            String OooO0Oo = C3038OoooO.OooO0Oo(e, new StringBuilder("load template exception "));
            vDE = OooO0Oo;
            if (eq != null) {
                eq.Is(3, OooO0Oo, "net");
            }
        }
        return jSONObject;
    }

    private static void Is(JSONObject jSONObject, feP fep, String str) {
        Wja3o2vx62 Zs;
        if (fep != null && jSONObject != null) {
            try {
                if (jSONObject.has("h265_video")) {
                    jSONObject.remove("h265_video");
                }
                if (jSONObject.has("video") && (Zs = fep.Zs()) != null) {
                    JSONObject OooO0OO = Zs.OooO0OO();
                    if ("open_ad".equals(str)) {
                        OooO0OO.put("video_duration", uQ.EM().HO(String.valueOf(fep.aqf())));
                    } else {
                        OooO0OO.put("video_duration", Zs.OooOo00() * ((double) Zs.OooO0O0()));
                    }
                    jSONObject.put("video", OooO0OO);
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    private static JSONObject Is(String str, JSONObject jSONObject, feP fep) {
        if (fep == null) {
            return jSONObject;
        }
        try {
            if ("open_ad".equals(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, VH.vDE().Da());
                int VH = VH.vDE().VH();
                if (VH != 0) {
                    int mKm = fep.mKm();
                    if (9 == mKm) {
                        jSONObject2.put("app_icon", Is);
                    } else if (10 == mKm) {
                        jSONObject2.put("app_icon", "@".concat(String.valueOf(VH)));
                    }
                }
                jSONObject.put("open_app_info", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject Is(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray optJSONArray = jSONObject2.optJSONArray(UserMetadata.KEYDATA_FILENAME);
            if (optJSONArray != null) {
                if (optJSONArray.length() > 0) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i);
                        if (jSONObject.has(optString)) {
                            jSONObject3.put(optString, jSONObject.opt(optString));
                        }
                    }
                    jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                    jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                    jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                    jSONObject3.put("xSize", jSONObject.opt("xSize"));
                    jSONObject3.put("dynamic_configs", jSONObject.opt("dynamic_configs"));
                    jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                    jSONObject3.put("xRestCreatives", jSONObject.opt("xRestCreatives"));
                    jSONObject3.put("xRestResponse", jSONObject.opt("xRestResponse"));
                    return jSONObject3;
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String Is(feP.Is is) {
        if (is != null) {
            return is.nO();
        }
        return "";
    }

    public static JSONObject Is(boolean z, @NonNull feP fep) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", fep.tXw());
            if (fep.Kc() != null) {
                if (fep.Kc() != null) {
                    if (!TextUtils.isEmpty(fep.Kc().Is())) {
                        jSONObject.put("icon", fep.Kc().Is());
                    }
                }
                jSONObject.put("icon", "");
            }
            JSONArray jSONArray = new JSONArray();
            if (fep.ki() != null) {
                for (int i = 0; i < fep.ki().size(); i++) {
                    YWK ywk = fep.ki().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", ywk.Eq());
                    jSONObject2.put("width", ywk.vDE());
                    jSONObject2.put("url", ywk.Is());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", fep.sLi());
            jSONObject.put("interaction_type", fep.tm());
            jSONObject.put("interaction_method", fep.Zc());
            jSONObject.put("is_compliance_template", Eq());
            jSONObject.put("title", fep.qw());
            jSONObject.put("description", fep.Io());
            jSONObject.put("source", fep.ob());
            JSONObject jSONObject3 = new JSONObject();
            com.bytedance.sdk.openadsdk.core.model.uQ ySz = fep.ySz();
            if (ySz == null) {
                ySz = new com.bytedance.sdk.openadsdk.core.model.uQ();
            }
            jSONObject3.put("ceiling_time", ySz.EM());
            jSONObject3.put("ceiling_ratio", ySz.eV());
            jSONObject3.put("expand_ratio", ySz.rJU());
            jSONObject.put("interaction_params", jSONObject3);
            if (fep.Ucx() != null) {
                jSONObject.put("comment_num", fep.Ucx().eV());
                jSONObject.put("score", fep.Ucx().EM());
                jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, fep.Ucx().rJU());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, fep.Ucx().Da());
            }
            Wja3o2vx62 Zs = fep.Zs();
            if (Zs != null) {
                JSONObject OooO0OO = Zs.OooO0OO();
                OooO0OO.put("video_duration", Zs.OooOo00() * ((double) Zs.OooO0O0()));
                jSONObject.put("video", OooO0OO);
            }
            if (fep.RP() != null) {
                jSONObject.put("dynamic_creative", fep.RP().PLq());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String Is(feP fep, String str) {
        List<YWK> ki;
        if (!(fep == null || (ki = fep.ki()) == null || ki.size() <= 0)) {
            for (YWK next : ki) {
                if (next != null && TextUtils.equals(str, next.Is())) {
                    return next.bTR();
                }
            }
        }
        return null;
    }
}
