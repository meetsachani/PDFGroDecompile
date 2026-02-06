package com.bytedance.sdk.openadsdk.Eq;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.EM.Is;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import java.util.List;
import org.json.JSONObject;

public class vDE {
    private static volatile vDE Is;
    private final ySz<Is> vDE = uQ.Eq();

    private vDE() {
    }

    public static vDE Is() {
        if (Is == null) {
            synchronized (vDE.class) {
                try {
                    if (Is == null) {
                        Is = new vDE();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is(@NonNull String str, List<FilterWord> list, String str2) {
        Is(str, list, (JSONObject) null, (String) null, str2);
    }

    public void Is(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        this.vDE.Is(str, list, jSONObject, str2, str3);
    }
}
