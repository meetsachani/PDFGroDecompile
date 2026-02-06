package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import com.bytedance.adsdk.ugeno.bTR.Eq;
import java.util.Map;

public class bTR extends Eq {
    public bTR(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int Is = Eq.Is(String.valueOf(objArr[0]), 0);
            Map<String, String> map = this.eV;
            if (map == null || map.isEmpty()) {
                this.Is.Is(this.vDE, this.rJU, this.Eq.vDE());
            } else if (Is == Eq.Is(this.eV.get("type"), 0)) {
                this.Is.Is(this.vDE, this.rJU, this.Eq.vDE());
            }
        }
        return false;
    }
}
