package com.bytedance.sdk.openadsdk.component.EM;

import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.zN;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.ironsource.m5;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    public static void Is(final int i, final int i2) {
        Eq.Is("openad_load_ad_timeout", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i);
                jSONObject.put("user_timeout_time", i2);
                return EM.vDE().Is("openad_load_ad_timeout").vDE(jSONObject.toString());
            }
        });
    }

    public static void vDE(feP fep) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", feP.eV(fep) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            ySz.Is("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.EM.Eq.EM(fep, "cache_loss", jSONObject);
    }

    public static void Is(feP fep, int i, int i2, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            Is(jSONObject, fep);
            jSONObject.put("openad_creative_type", feP.eV(fep) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", (double) f);
            com.bytedance.sdk.openadsdk.EM.Eq.Is(jSONObject, i2, i);
        } catch (JSONException e) {
            ySz.Is("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, "skip", (long) i, jSONObject);
    }

    public static void vDE(feP fep, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", fep.Zs().OooOOO());
            jSONObject.put("video_duration", fep.Zs().OooOo00());
            jSONObject.put(m5.u, z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, "download_video_duration", j, jSONObject);
    }

    public static void Is(feP fep, long j, float f, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            Is(jSONObject, fep);
            jSONObject.put("openad_creative_type", feP.eV(fep) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d = (double) f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((((double) j) * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", (double) f);
            }
        } catch (JSONException e) {
            ySz.Is("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.EM.Eq.EM(fep, "destroy", jSONObject);
    }

    public static void Is(feP fep) {
        com.bytedance.sdk.openadsdk.EM.Eq.EM(fep, "cache_expire", (JSONObject) null);
    }

    public static void Is(feP fep, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m5.u, z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, "download_image_duration", j, jSONObject);
    }

    public static void Is(feP fep, int i, zN zNVar) {
        JSONObject jSONObject = new JSONObject();
        long j = 0;
        try {
            jSONObject.put("openad_creative_type", feP.eV(fep) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i);
            if (zNVar != null) {
                zNVar.vDE(Zgl.vDE());
                Is(jSONObject, fep);
                jSONObject.put("client_start_time", zNVar.vDE());
                jSONObject.put("sever_time", zNVar.EM());
                jSONObject.put("network_time", zNVar.Eq());
                jSONObject.put("client_end_time", zNVar.eV());
                jSONObject.put("download_resource_duration", zNVar.bTR());
                jSONObject.put("resource_source", zNVar.Da());
                jSONObject.put("is_bidding", zNVar.Is ? 1 : 0);
                if (zNVar.Is) {
                    jSONObject.put("load_wait_time", zNVar.vDE);
                }
                j = zNVar.rJU();
            }
        } catch (JSONException e) {
            ySz.Is("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, "load_net_duration", j, jSONObject);
    }

    public static void Is(feP fep, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            Is(jSONObject, fep);
            jSONObject.put("openad_creative_type", feP.eV(fep) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            ySz.Eq("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, "load_cache_duration", j, jSONObject);
    }

    private static void Is(JSONObject jSONObject, feP fep) {
        int i;
        if (fep != null) {
            try {
                if (fep.Xfp()) {
                    i = 1;
                    jSONObject.put("is_icon_only", i);
                }
            } catch (JSONException e) {
                ySz.Eq("TTAppOpenAdReport", e.getMessage());
                return;
            }
        }
        i = 0;
        jSONObject.put("is_icon_only", i);
    }
}
