package com.bytedance.sdk.openadsdk.core.nO;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.Is.vDE;
import com.bytedance.sdk.openadsdk.core.nO.bTR.Eq;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.d9;
import com.ironsource.ne;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EM {
    private static String Is = "";

    private static JSONArray Eq(feP fep) {
        try {
            feP.Is RP = fep.RP();
            if (RP == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(RP.PLq());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", 0.0d)));
            jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
            jSONObject2.putOpt(FirebaseAnalytics.Param.DISCOUNT, Double.valueOf(jSONObject.optDouble(FirebaseAnalytics.Param.DISCOUNT, 0.0d)));
            jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
            jSONObject2.putOpt("description", jSONObject.optString("dpa_description"));
            JSONArray optJSONArray = jSONObject.optJSONArray("dpa_images");
            int i = 0;
            if (optJSONArray != null && optJSONArray.length() > 0) {
                jSONObject2.putOpt("image", optJSONArray.get(0));
            }
            jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
            jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
            jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", 0.0d)));
            jSONObject2.put("button_text", fep.tXw());
            JSONArray jSONArray = new JSONArray();
            JSONArray optJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
            if (optJSONArray2 != null) {
                jSONArray.put(jSONObject2);
                while (i < optJSONArray2.length()) {
                    try {
                        JSONObject jSONObject3 = optJSONArray2.getJSONObject(i);
                        jSONObject3.put("button_text", fep.tXw());
                        jSONArray.put(jSONObject3);
                        i++;
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static boolean Is(int i) {
        return i == 10 || i == 9;
    }

    public static boolean vDE(feP fep) {
        return fep != null && fep.mKm() == 10;
    }

    public static JSONObject Is(feP fep, String str) {
        JSONObject FWH = fep.FWH();
        try {
            FWH.put("show_dislike", fep.BI());
            FWH.put("language", eAq.vDE());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String Da = VH.vDE().Da();
                int VH = VH.vDE().VH();
                jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, Da);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(VH)));
                FWH.put("open_app_info", jSONObject);
            }
            FWH.put(ne.E, d9.d);
            JSONArray Eq = Eq(fep);
            if (Eq != null) {
                FWH.put("dpa_data", Eq);
            }
        } catch (Throwable th) {
            ySz.Eq("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
        }
        return FWH;
    }

    public static boolean Is(feP fep) {
        return fep != null && fep.mKm() == 7;
    }

    public static String Is() {
        return Is;
    }

    public static JSONObject Is(feP fep, Eq eq) {
        JSONObject jSONObject;
        eq.Is("ad");
        String str = "";
        Is = str;
        JSONObject jSONObject2 = null;
        try {
            feP.Is RP = fep.RP();
            if (RP != null) {
                str = RP.uQ();
                if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(RP.YWK()) && !TextUtils.isEmpty(RP.rJU())) {
                    str = vDE.Is().Is("ad", RP.rJU(), RP.YWK());
                }
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject = new JSONObject(str);
                    try {
                        Is = "getTemplate success";
                        eq.vDE(ImagesContract.LOCAL);
                        return jSONObject;
                    } catch (JSONException unused) {
                        try {
                            String concat = "parse json exception data is ".concat(String.valueOf(str));
                            Is = concat;
                            eq.Is(2, concat, ImagesContract.LOCAL);
                            return null;
                        } catch (Throwable th) {
                            jSONObject2 = jSONObject;
                            th = th;
                            String OooO0o0 = OooOOO0.OooO0o0(th, new StringBuilder("get template error "));
                            Is = OooO0o0;
                            eq.Is(2, OooO0o0, ImagesContract.LOCAL);
                            return jSONObject2;
                        }
                    }
                } catch (JSONException unused2) {
                    jSONObject = null;
                    String concat2 = "parse json exception data is ".concat(String.valueOf(str));
                    Is = concat2;
                    eq.Is(2, concat2, ImagesContract.LOCAL);
                    return null;
                }
            } else {
                String str2 = "local data is null id is " + RP.rJU() + " md5 is " + RP.YWK();
                Is = str2;
                eq.Is(3, str2, "net");
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
