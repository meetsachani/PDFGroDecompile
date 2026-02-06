package com.bytedance.sdk.openadsdk.Dv.Is.Is;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.eAq;
import com.bytedance.sdk.openadsdk.core.model.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class Is extends EM {
    public Is(Context context, String str) {
        super(context, str);
    }

    public boolean Is(feP fep) {
        EM Ucx;
        HashMap hashMap;
        boolean z = false;
        if (fep == null || (Ucx = fep.Ucx()) == null) {
            return false;
        }
        if (fep.lv() == 0) {
            hashMap = new HashMap();
            if (this.EM >= 11) {
                z = true;
            }
            hashMap.put("dpl_probability_jump", Boolean.valueOf(z));
        } else {
            hashMap = null;
        }
        return Is(fep, Ucx.Eq(), Is(), this.Is, (Map<String, Object>) hashMap);
    }

    public boolean vDE(feP fep) {
        com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, 1, (JSONObject) null);
        if (fep.iek() != null) {
            HashMap hashMap = new HashMap();
            if (fep.lv() == 0) {
                hashMap.put("dpl_probability_jump", Boolean.valueOf(this.EM >= 11));
            }
            if (Is(fep.iek().Is(), Is(), this.Is, fep, (Map<String, Object>) hashMap)) {
                return true;
            }
            if (!this.vDE || this.Eq.get()) {
                this.vDE = true;
                Is(fep, hashMap);
                Eq.Is(fep, this.Is, "open_fallback_url", (Map<String, Object>) hashMap);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, -1, (JSONObject) null);
        }
        return false;
    }

    public static boolean Is(feP fep, String str, Context context, String str2, Map<String, Object> map) {
        Intent Is;
        if (fep != null && fep.pVA() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (Is = sp.Is(context, str)) == null) {
                return false;
            }
            Is.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                Is.addFlags(268435456);
            }
            context.startActivity(Is);
            if (map == null) {
                map = new HashMap<>();
            }
            Is(fep, map);
            Eq.Is(fep, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void Is(feP fep, Map<String, Object> map) {
        if (map != null) {
            if (fep != null && fep.lv() == 0) {
                map.put("auto_click", Boolean.valueOf(!fep.vZ()));
            }
            map.put("can_query_install", 0);
        }
    }

    public static boolean Is(String str, Context context, String str2, feP fep, Map<String, Object> map) {
        Intent intent = null;
        try {
            if (!TextUtils.isEmpty(str)) {
                Uri parse = Uri.parse(str);
                Intent intent2 = new Intent("android.intent.action.VIEW");
                try {
                    intent2.setData(parse);
                    if (!(context instanceof Activity)) {
                        intent2.addFlags(268435456);
                    }
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    Is(fep, map);
                    map.put("url", str);
                    Eq.Is(fep, str2, "open_url_app", map);
                    context.startActivity(intent2);
                    eAq.Is().Is(map).Is(fep, str2);
                    Eq.Is("dp_start_act_success", fep, str2, map);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    intent = intent2;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", th.getMessage());
                        if (intent != null) {
                            jSONObject.put(SDKConstants.PARAM_INTENT, intent.toString());
                        }
                        jSONObject.put("can_query_install", 0);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.EM.Is(fep, str2, -4, jSONObject);
                    return false;
                }
            } else {
                com.bytedance.sdk.openadsdk.core.EM.Is(fep, str2, -2, (JSONObject) null);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
