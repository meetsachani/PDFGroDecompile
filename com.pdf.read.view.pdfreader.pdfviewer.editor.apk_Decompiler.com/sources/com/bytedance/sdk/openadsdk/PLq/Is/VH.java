package com.bytedance.sdk.openadsdk.PLq.Is;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import org.json.JSONObject;

public class VH extends eV<JSONObject, JSONObject> {
    private final vW Is;

    public VH(vW vWVar) {
        this.Is = vWVar;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("overlayRenderFinish", (eV<?, ?>) new VH(vWVar));
    }

    @Nullable
    public JSONObject Is(@NonNull JSONObject jSONObject, @NonNull rJU rju) throws Exception {
        this.Is.vZ();
        return null;
    }
}
