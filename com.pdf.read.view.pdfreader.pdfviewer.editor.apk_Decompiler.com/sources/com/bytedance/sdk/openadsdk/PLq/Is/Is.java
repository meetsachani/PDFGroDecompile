package com.bytedance.sdk.openadsdk.PLq.Is;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Is.EM;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vW;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

public class Is extends EM<JSONObject, JSONObject> {
    private final WeakReference<vW> Is;

    public Is(vW vWVar) {
        this.Is = new WeakReference<>(vWVar);
    }

    public static void Is(uQ uQVar, final vW vWVar) {
        uQVar.Is("getNetworkData", (EM.vDE) new EM.vDE() {
            public EM Is() {
                return new Is(vWVar);
            }
        });
    }

    public void Is(@NonNull JSONObject jSONObject, @NonNull rJU rju) throws Exception {
        vW vWVar = this.Is.get();
        if (vWVar == null) {
            Eq();
        } else {
            vWVar.Is(jSONObject, (com.bytedance.sdk.openadsdk.eAq.EM) new com.bytedance.sdk.openadsdk.eAq.EM() {
                public void Is(boolean z, List<feP> list) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (z) {
                            jSONObject.put("creatives", vW.Is(list));
                            Is.this.Is(jSONObject);
                            return;
                        }
                        Is.this.Is(jSONObject);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
