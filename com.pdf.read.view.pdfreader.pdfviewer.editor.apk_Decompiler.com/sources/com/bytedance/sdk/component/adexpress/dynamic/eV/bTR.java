package com.bytedance.sdk.component.adexpress.dynamic.eV;

import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.EM.EM;
import com.bytedance.sdk.component.adexpress.dynamic.rJU.vDE;
import com.bytedance.sdk.component.adexpress.vDE.vZ;

public class bTR implements Da {
    private vDE Is;

    /* access modifiers changed from: private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x0061 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void vDE(com.bytedance.sdk.component.adexpress.vDE.vZ r14) {
        /*
            r13 = this;
            org.json.JSONObject r0 = r14.Eq()     // Catch:{ Exception -> 0x0066 }
            java.lang.String r1 = "template_Plugin"
            java.lang.String r1 = r0.optString(r1)     // Catch:{ Exception -> 0x0066 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x0066 }
            r2.<init>(r1)     // Catch:{ Exception -> 0x0066 }
            java.lang.String r1 = "creative"
            org.json.JSONObject r1 = r0.optJSONObject(r1)     // Catch:{ Exception -> 0x0066 }
            java.lang.String r3 = "AdSize"
            org.json.JSONObject r3 = r0.optJSONObject(r3)     // Catch:{ Exception -> 0x0066 }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x0066 }
            java.lang.String r5 = "diff_template_Plugin"
            java.lang.String r0 = r0.optString(r5)     // Catch:{ Exception -> 0x0066 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0066 }
            com.bytedance.sdk.component.adexpress.dynamic.eV.rJU r5 = new com.bytedance.sdk.component.adexpress.dynamic.eV.rJU     // Catch:{ Exception -> 0x0066 }
            r5.<init>(r2, r1, r3, r4)     // Catch:{ Exception -> 0x0066 }
            double r6 = r14.vDE()     // Catch:{ Exception -> 0x0066 }
            int r8 = r14.nO()     // Catch:{ Exception -> 0x0066 }
            java.lang.String r0 = "score_exact_i18n"
            double r9 = r1.optDouble(r0)     // Catch:{ Exception -> 0x0066 }
            java.lang.String r0 = "comment_num_i18n"
            java.lang.String r11 = r1.optString(r0)     // Catch:{ Exception -> 0x0066 }
            r12 = r14
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r14 = r5.Is(r6, r8, r9, r11, r12)     // Catch:{ Exception -> 0x0066 }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x0061 }
            java.lang.String r2 = "dynamic_creative"
            java.lang.String r1 = r1.optString(r2)     // Catch:{ all -> 0x0061 }
            r0.<init>(r1)     // Catch:{ all -> 0x0061 }
            java.lang.String r1 = "color"
            java.lang.String r1 = r0.optString(r1)     // Catch:{ all -> 0x0061 }
            r14.Is((java.lang.String) r1)     // Catch:{ all -> 0x0061 }
            java.lang.String r1 = "material_center"
            org.json.JSONArray r0 = r0.optJSONArray(r1)     // Catch:{ all -> 0x0061 }
            r14.Is((org.json.JSONArray) r0)     // Catch:{ all -> 0x0061 }
        L_0x0061:
            com.bytedance.sdk.component.adexpress.dynamic.rJU.vDE r0 = r13.Is     // Catch:{ Exception -> 0x0066 }
            r0.Is(r14)     // Catch:{ Exception -> 0x0066 }
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.eV.bTR.vDE(com.bytedance.sdk.component.adexpress.vDE.vZ):void");
    }

    public void Is(vDE vde) {
        this.Is = vde;
    }

    public void Is(final vZ vZVar) {
        if (vZVar.eAq() == 1) {
            vDE(vZVar);
        } else {
            EM.Is(new Da("dynamicparse") {
                public void run() {
                    bTR.this.vDE(vZVar);
                }
            }, 5);
        }
    }
}
