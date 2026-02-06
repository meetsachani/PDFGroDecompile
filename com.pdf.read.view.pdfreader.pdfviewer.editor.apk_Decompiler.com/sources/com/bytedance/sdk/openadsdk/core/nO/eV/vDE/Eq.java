package com.bytedance.sdk.openadsdk.core.nO.eV.vDE;

import android.content.Context;
import com.bytedance.adsdk.ugeno.EM.PLq;
import java.util.Map;

public class Eq extends com.bytedance.adsdk.ugeno.EM.EM.Eq {
    private boolean PLq;

    public Eq(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        Map<String, String> map = this.eV;
        if (map == null || map.isEmpty()) {
            return false;
        }
        long longValue = objArr[0].longValue() / 1000;
        long longValue2 = objArr[1].longValue() / 1000;
        if (longValue <= 0) {
            this.PLq = false;
        }
        if (this.eV.containsKey("percent")) {
            float Is = com.bytedance.adsdk.ugeno.bTR.Eq.Is(this.eV.get("percent"), -1.0f);
            if (Is >= 0.0f) {
                if (((float) longValue) >= (Is / 100.0f) * ((float) longValue2) && !this.PLq) {
                    this.PLq = true;
                    PLq pLq = this.Is;
                    if (pLq != null) {
                        pLq.Is(this.vDE, this.rJU, this.Eq.vDE());
                    }
                }
            }
        } else if (longValue >= ((long) com.bytedance.adsdk.ugeno.bTR.Eq.Is(this.eV.get("interval"), -1)) && !this.PLq) {
            this.PLq = true;
            PLq pLq2 = this.Is;
            if (pLq2 != null) {
                pLq2.Is(this.vDE, this.rJU, this.Eq.vDE());
            }
        }
        return true;
    }
}
