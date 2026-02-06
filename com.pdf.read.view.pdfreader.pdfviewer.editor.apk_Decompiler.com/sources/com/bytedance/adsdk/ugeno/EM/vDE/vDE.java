package com.bytedance.adsdk.ugeno.EM.vDE;

import com.bytedance.adsdk.ugeno.EM.Is.EM;
import com.bytedance.adsdk.ugeno.EM.Is.Is;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class vDE extends Is {
    private List<EM> VH = new CopyOnWriteArrayList();

    public vDE(Eq eq, String str, rJU.Is is) {
        super(eq, str, is);
    }

    public void Is() {
        com.bytedance.adsdk.ugeno.EM.Is.Eq Is;
        Map<String, String> map = this.rJU;
        if (map != null && map.size() > 0) {
            String str = this.rJU.get("name");
            Is Vf = this.Eq.Vf();
            if (Vf != null && (Is = Vf.Is(str)) != null) {
                Is.Is(str);
            }
        }
    }
}
