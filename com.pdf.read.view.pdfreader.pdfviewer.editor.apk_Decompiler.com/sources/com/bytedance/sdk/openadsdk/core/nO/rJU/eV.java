package com.bytedance.sdk.openadsdk.core.nO.rJU;

import android.content.Context;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.Map;
import org.json.JSONObject;

public class eV {
    private final String EM = "fallbackUrl";
    private final String Eq = "url";
    private final String Is = "UGenV3OpenLinks";
    private final String vDE = "landingStyle";

    public void Is(Context context, boolean z, feP fep, String str, Map<String, String> map, com.bytedance.sdk.openadsdk.core.widget.eV eVVar) {
        if (map != null && !map.isEmpty()) {
            try {
                if (Is(Integer.parseInt(map.get("landingStyle")), map.get("url"), map.get("fallbackUrl"))) {
                    ID.Is(context, z, Is(map), fep, str, sp.Is(str), (WebView) null, eVVar);
                }
            } catch (Throwable th) {
                ySz.Eq("UGenV3OpenLinks", th.getMessage());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0008, code lost:
        if (r4 != 3) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Is(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L_0x001f
            r2 = 2
            if (r4 == r2) goto L_0x000b
            r6 = 3
            if (r4 == r6) goto L_0x001f
            goto L_0x0026
        L_0x000b:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L_0x0018
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L_0x0018
            goto L_0x0027
        L_0x0018:
            boolean r4 = com.bytedance.sdk.component.utils.ID.Is((java.lang.String) r6)
            if (r4 != 0) goto L_0x0026
            goto L_0x0027
        L_0x001f:
            boolean r4 = com.bytedance.sdk.component.utils.ID.Is((java.lang.String) r5)
            if (r4 != 0) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r0 = r1
        L_0x0027:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.rJU.eV.Is(int, java.lang.String, java.lang.String):boolean");
    }

    private JSONObject Is(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry next : map.entrySet()) {
                    jSONObject.put((String) next.getKey(), next.getValue());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}
