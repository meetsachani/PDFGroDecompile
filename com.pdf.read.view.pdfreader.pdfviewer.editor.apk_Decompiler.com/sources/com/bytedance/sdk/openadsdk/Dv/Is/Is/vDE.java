package com.bytedance.sdk.openadsdk.Dv.Is.Is;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.eAq;
import com.bytedance.sdk.openadsdk.core.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public class vDE {
    public static boolean Is(Context context, String str, feP fep) {
        String Is = sp.Is(fep);
        EM.Is(fep, Is, 1, (JSONObject) null);
        Intent Is2 = Is(context, str);
        if (TextUtils.isEmpty(str) || Is2 == null) {
            EM.Is(fep, Is, -2, fep.iek().EM());
            return false;
        }
        boolean Da = sp.Da(context);
        HashMap OooO0oo = C3038OoooO.OooO0oo("url", str);
        if (Da) {
            sp.vDE Is3 = sp.Is(context, Is2);
            if (Is3.vDE > 0) {
                try {
                    Is(context, fep, (Map<String, Object>) OooO0oo);
                    OooO0oo.put("matched_count", Integer.valueOf(Is3.vDE));
                    ComponentName componentName = Is3.Is;
                    if (componentName != null) {
                        Is2.setComponent(componentName);
                    }
                } catch (Throwable th) {
                    ySz.Eq("DeepLinkUtils", th.getMessage());
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(SDKConstants.PARAM_INTENT, Is2.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                EM.Is(fep, Is, -3, jSONObject);
                return false;
            }
        }
        try {
            Eq.Is(fep, Is, "open_url_app", (Map<String, Object>) OooO0oo);
            context.startActivity(Is2);
            eAq.Is().Is((Map<String, Object>) OooO0oo).Is(fep, Is);
            Eq.Is("dp_start_act_success", fep, Is, (Map<String, Object>) OooO0oo);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("exception", th2.getMessage());
                jSONObject2.put(SDKConstants.PARAM_INTENT, Is2.toString());
                jSONObject2.put("can_query_install", Da ? 1 : 0);
            } catch (Exception unused2) {
            }
            EM.Is(fep, Is, -4, jSONObject2);
            return false;
        }
    }

    private static Intent Is(Context context, String str) {
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            ySz.Eq("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void Is(Context context, feP fep, Map<String, Object> map) {
        if (fep != null && fep.lv() == 0) {
            map.put("auto_click", Boolean.valueOf(!fep.vZ()));
        }
        map.put("can_query_install", Integer.valueOf(sp.Da(context) ? 1 : 0));
    }
}
