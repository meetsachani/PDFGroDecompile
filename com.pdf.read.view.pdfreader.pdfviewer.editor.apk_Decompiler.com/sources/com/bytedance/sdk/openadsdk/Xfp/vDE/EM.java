package com.bytedance.sdk.openadsdk.Xfp.vDE;

import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import org.json.JSONObject;

public class EM {
    public static void Is(final feP fep, final Is is, final eV.Is is2) {
        fep.vB();
        jT.Eq(new Da("mrc_report") {
            public void run() {
                if (fep.HDQ()) {
                    if (fep.aQC()) {
                        Eq.Is(fep.rU(), new Eq.vDE("show_urls", fep));
                    } else {
                        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep);
                    }
                }
                String Is2 = sp.Is(fep);
                JSONObject jSONObject = new JSONObject();
                Is is = is;
                if (is != null) {
                    try {
                        jSONObject.put("root_view", Is.Is(is));
                        eV.Is is2 = is2;
                        if (is2 != null) {
                            int i = is2.Is;
                            if (i != -1) {
                                jSONObject.put("dynamic_show_type", i);
                            }
                            int i2 = is2.vDE;
                            if (i2 != -1) {
                                com.bytedance.sdk.openadsdk.EM.Eq.Is(i2 + 1, jSONObject);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(fep, Is2, "mrc_show", jSONObject);
            }
        });
    }
}
