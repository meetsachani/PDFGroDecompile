package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EM.eV;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.feP;
import com.bytedance.sdk.openadsdk.core.model.Eq;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import java.util.List;
import org.json.JSONObject;

public interface ySz<T> {

    public interface Is {
        void Is(int i, String str);

        void Is(com.bytedance.sdk.openadsdk.core.model.Is is, Eq eq);
    }

    public interface vDE {
        void Is(int i, String str);

        void Is(feP.vDE vde);
    }

    com.bytedance.sdk.component.adexpress.Is.Eq.Is Is();

    eV Is(JSONObject jSONObject, String str, boolean z);

    JSONObject Is(JSONObject jSONObject);

    void Is(AdSlot adSlot, Xfp xfp, int i, Is is);

    void Is(String str);

    void Is(String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3);

    void Is(JSONObject jSONObject, vDE vde);

    void Is(JSONObject jSONObject, String str);

    eV vDE(JSONObject jSONObject);
}
