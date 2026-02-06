package com.bytedance.sdk.openadsdk.core.VH;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.jp;
import com.ironsource.x4;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class Eq {
    private static boolean Is = false;

    public static long EM() {
        if (uQ.EM().qE()) {
            return vDE.vDE().rJU();
        }
        return 0;
    }

    public static String Eq() {
        return uQ.EM().qE() ? vDE.vDE().eV() : "";
    }

    public static void Is() {
        if (!Is && uQ.EM().qE()) {
            vDE.vDE();
            Is = vDE.vDE().Eq();
        }
    }

    public static int eV() {
        if (uQ.EM().qE()) {
            return vDE.vDE().bTR();
        }
        return 6;
    }

    public static String rJU() {
        if (uQ.EM().qE()) {
            return vDE.vDE().EM();
        }
        return null;
    }

    public static void vDE(String str) {
        if (!TextUtils.isEmpty(str) && uQ.EM().qE()) {
            vDE.vDE().vDE(str);
        }
    }

    public static void vDE() {
        if (uQ.EM().qE()) {
            vDE.vDE().Is();
        }
    }

    public static void Is(String str) {
        if (uQ.EM().qE()) {
            vDE.vDE().Is(str);
        }
    }

    public static void Is(feP fep, String str) {
        long j;
        long j2;
        long j3;
        if (uQ.EM().qE()) {
            HashMap hashMap = new HashMap();
            hashMap.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            hashMap.put("au_show", str);
            if (fep != null) {
                String EX = fep.EX();
                boolean isEmpty = TextUtils.isEmpty(EX);
                String str2 = x4.f;
                if (!isEmpty) {
                    hashMap.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, EX);
                } else {
                    hashMap.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str2);
                }
                try {
                    long j4 = -1;
                    if (fep.sgz() != null) {
                        j3 = fep.sgz().optLong("ad_id", -1);
                        j2 = fep.sgz().optLong("rit", -1);
                        j = fep.sgz().optLong("ad_slot_type", -1);
                        str2 = fep.sgz().optString("ad_type", str2);
                    } else {
                        j3 = -1;
                        j2 = -1;
                        j = -1;
                    }
                    hashMap.put("ad_id", Long.valueOf(j3));
                    hashMap.put("rit", Long.valueOf(j2));
                    hashMap.put("ad_slot_type", Long.valueOf(j));
                    hashMap.put("ad_type", str2);
                    Map<String, Object> XLR = fep.XLR();
                    if (XLR != null) {
                        Object obj = XLR.get(TTAdConstant.SDK_BIDDING_TYPE);
                        if (obj != null) {
                            j4 = Long.parseLong(obj.toString());
                        }
                    }
                    hashMap.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j4));
                    vDE.vDE().Is(PglSSManager.REPORT_SCENE_ADSHOW, (Map<String, Object>) hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static Map<String, String> Is(String str, String str2) {
        if (!uQ.EM().qE()) {
            return new HashMap();
        }
        return vDE.vDE().Is(str, str2 != null ? str2.getBytes() : new byte[0]);
    }

    public static void Is(MotionEvent motionEvent) {
        if (uQ.EM().qE()) {
            vDE.vDE().Is(motionEvent);
        }
    }

    public static void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (uQ.EM().qE()) {
                    Is();
                    if (eV() == 0) {
                        jSONObject.put("sec_did", vDE.vDE().EM());
                        String Is2 = eV.Is(jSONObject.toString());
                        Map<String, String> Is3 = vDE.vDE().Is("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", Is2 != null ? Is2.getBytes() : new byte[0]);
                        if (Is3 == null || Is3.size() <= 0) {
                            jSONObject.put("pglx", "8");
                        } else {
                            for (String next : Is3.keySet()) {
                                jSONObject.put(next, Is3.get(next));
                            }
                            jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                            jSONObject.put("pangle_m", Is2);
                        }
                        jSONObject.put("ec", vDE.vDE().rJU());
                        return;
                    }
                    jSONObject.put("pglx", String.valueOf(eV()));
                    return;
                }
                jSONObject.put("pglx", "6");
            } catch (Throwable th) {
                ySz.Eq("SecSdkHelperUtil", th.getMessage());
                try {
                    jSONObject.put("pglx", jp.e);
                } catch (JSONException unused) {
                }
            }
        }
    }
}
