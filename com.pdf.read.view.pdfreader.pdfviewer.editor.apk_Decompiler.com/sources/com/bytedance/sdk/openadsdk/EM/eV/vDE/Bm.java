package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import oOOO0O0O.o0O0OOOo.HISPj7KHQ7;
import org.json.JSONObject;

public class Bm implements Eq {
    private final int EM;
    private final int Eq;
    private long Is;
    private final String eV;
    private long vDE;

    public Bm(HISPj7KHQ7 hISPj7KHQ7) {
        this.Eq = hISPj7KHQ7.Wja3o2vx62();
        this.EM = hISPj7KHQ7.DxDJysLV5r();
        this.eV = hISPj7KHQ7.HISPj7KHQ7();
    }

    public void Is(long j) {
        this.Is = j;
    }

    public void vDE(long j) {
        this.vDE = j;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("buffers_time", this.Is);
                jSONObject.put("total_duration", this.vDE);
                jSONObject.put("error_code", this.Eq);
                jSONObject.put("extra_error_code", this.EM);
                jSONObject.put("error_message", this.eV);
            } catch (Throwable th) {
                ySz.Eq("PlayErrorModel", th.getMessage());
            }
        }
    }
}
