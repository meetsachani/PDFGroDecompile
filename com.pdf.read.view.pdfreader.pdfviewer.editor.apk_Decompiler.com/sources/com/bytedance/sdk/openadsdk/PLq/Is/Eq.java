package com.bytedance.sdk.openadsdk.PLq.Is;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Is.EM;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class Eq extends EM<JSONObject, JSONObject> {
    private final WeakReference<vW> Is;

    public Eq(vW vWVar) {
        this.Is = new WeakReference<>(vWVar);
    }

    public static void Is(uQ uQVar, final vW vWVar) {
        uQVar.Is("newClickEvent", (EM.vDE) new EM.vDE() {
            public EM Is() {
                return new Eq(vWVar);
            }
        });
    }

    public void Is(@NonNull JSONObject jSONObject, @NonNull rJU rju) throws Exception {
        vW vWVar = this.Is.get();
        if (vWVar == null) {
            Eq();
        } else {
            vWVar.eV(jSONObject);
        }
    }
}
