package com.bytedance.sdk.openadsdk.component.bTR;

import android.content.Context;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.rJU;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.facebook.internal.NativeProtocol;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public class Is {
    public static File Is(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(0)).cWbN6pumKk());
        return new File(C2371HISPj7KHQ7.OooO0oO(sb, File.separator, str));
    }

    public static File vDE(String str) {
        return Is(uQ.Is(), rJU.Is(uQ.Is()).vDE(), str);
    }

    public static File Is(Context context, String str, String str2) {
        return bTR.Is(context, vDE.Eq(), str, str2);
    }

    public static void Is(File file) {
        if (file != null) {
            try {
                bTR.vDE(file);
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(Context context) {
        try {
            rJU.Is(context).Is();
        } catch (Throwable unused) {
        }
    }

    public static String Is() {
        return bTR.Is(uQ.Is(), vDE.Eq(), rJU.Is(uQ.Is()).vDE()).getAbsolutePath();
    }

    public static void Is(JSONObject jSONObject, int i, boolean z) {
        try {
            String Da = VH.vDE().Da();
            int VH = VH.vDE().VH();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, Da);
            if (!z) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(VH)));
            } else if (VH.vDE().VH() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", uQ.EM().HO(String.valueOf(i)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e) {
            ySz.Eq("TTAppOpenUtils", e.getMessage());
        }
    }

    public static int Is(feP fep, int i) {
        return i - fep.YMk();
    }
}
