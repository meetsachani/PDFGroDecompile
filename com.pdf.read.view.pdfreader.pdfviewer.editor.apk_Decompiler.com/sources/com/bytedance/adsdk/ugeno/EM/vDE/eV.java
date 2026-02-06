package com.bytedance.adsdk.ugeno.EM.vDE;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.Map;

public class eV extends Is {
    public eV(Eq eq, String str, rJU.Is is) {
        super(eq, str, is);
    }

    public void Is() {
        Map<String, String> map = this.rJU;
        if (map != null && map.size() > 0) {
            String str = this.rJU.get("id");
            if (TextUtils.isEmpty(str)) {
                Is(this.Eq);
                return;
            }
            Eq eq = this.Eq;
            Eq vDE = eq.vDE(eq);
            if (vDE != null) {
                Is(vDE.EM(str));
            }
        }
    }

    private void Is(Eq eq) {
        if (eq != null) {
            for (String next : this.rJU.keySet()) {
                if (!TextUtils.isEmpty(next) && !TextUtils.equals(next, "id")) {
                    eq.Is(next, this.rJU.get(next));
                }
            }
            eq.Is(this.rJU.containsKey("width"), this.rJU.containsKey("height"));
            eq.vDE();
        }
    }
}
