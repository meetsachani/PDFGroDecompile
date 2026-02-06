package com.bytedance.adsdk.ugeno.EM;

import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.EM.vDE.EM;
import com.bytedance.adsdk.ugeno.EM.vDE.Is;
import com.bytedance.adsdk.ugeno.EM.vDE.vDE;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;

public class eV implements Eq {
    public List<vDE> Is() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vDE("update") {
            public Is Is(Eq eq, String str, rJU.Is is) {
                return new com.bytedance.adsdk.ugeno.EM.vDE.eV(eq, str, is);
            }
        });
        arrayList.add(new vDE("emit") {
            public Is Is(Eq eq, String str, rJU.Is is) {
                return new vDE(eq, str, is);
            }
        });
        arrayList.add(new vDE("startAnimate") {
            public Is Is(Eq eq, String str, rJU.Is is) {
                return new EM(eq, str, is);
            }
        });
        return arrayList;
    }
}
