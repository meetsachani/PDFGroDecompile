package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.EM;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.eAq.vDE;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

public class PLq extends EM<JSONObject, JSONObject> {
    /* access modifiers changed from: private */
    public HashSet<Integer> EM = new HashSet<>();
    /* access modifiers changed from: private */
    public long Eq;
    private WeakReference<vW> Is;
    private feP vDE;

    public PLq(vW vWVar, feP fep) {
        this.Is = new WeakReference<>(vWVar);
        this.vDE = fep;
    }

    public static void Is(uQ uQVar, final vW vWVar, final feP fep) {
        uQVar.Is("requestDelayCallback", (EM.vDE) new EM.vDE() {
            public EM Is() {
                return new PLq(vWVar, fep);
            }
        });
    }

    public void Is(JSONObject jSONObject, rJU rju) throws Exception {
        vW vWVar = this.Is.get();
        if (vWVar == null || jSONObject == null) {
            Eq();
            return;
        }
        vWVar.Is((vDE) new vDE() {
            public void Is(int i) {
                PLq.this.EM.add(Integer.valueOf(i));
                if (((long) PLq.this.EM.size()) >= PLq.this.Eq) {
                    try {
                        PLq.this.Is(new JSONObject());
                        PLq.this.EM.clear();
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }
        });
        int optInt = jSONObject.optInt("delay", -1);
        if (optInt >= 0) {
            this.Eq = (long) (optInt / 1000);
        }
    }
}
