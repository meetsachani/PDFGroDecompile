package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.Is;
import org.json.JSONObject;

public class HO implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene Is;

    public HO(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.Is = cryptDataScene;
    }

    public JSONObject encrypt(JSONObject jSONObject, int i) {
        iEF.Is(1, this.Is, i);
        return Is.Is(jSONObject);
    }
}
