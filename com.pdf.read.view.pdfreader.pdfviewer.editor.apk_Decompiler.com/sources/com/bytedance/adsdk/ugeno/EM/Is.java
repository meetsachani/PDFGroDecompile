package com.bytedance.adsdk.ugeno.EM;

import android.content.Context;
import com.bytedance.adsdk.ugeno.EM.EM.Eq;
import com.bytedance.adsdk.ugeno.EM.EM.PLq;
import com.bytedance.adsdk.ugeno.EM.EM.VH;
import com.bytedance.adsdk.ugeno.EM.EM.eAq;
import com.bytedance.adsdk.ugeno.EM.EM.eV;
import com.bytedance.adsdk.ugeno.EM.EM.nO;
import com.bytedance.adsdk.ugeno.EM.EM.vDE;
import java.util.ArrayList;
import java.util.List;

public class Is implements Da {
    public List<bTR> Is() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new bTR("slide") {
            public Eq Is(Context context) {
                return new eV(context);
            }
        });
        arrayList.add(new bTR("tap") {
            public Eq Is(Context context) {
                return new VH(context);
            }
        });
        arrayList.add(new bTR("timer") {
            public Eq Is(Context context) {
                return new nO(context);
            }
        });
        arrayList.add(new bTR("touchStart") {
            public Eq Is(Context context) {
                return new eAq(context);
            }
        });
        arrayList.add(new bTR("touchEnd") {
            public Eq Is(Context context) {
                return new PLq(context);
            }
        });
        arrayList.add(new bTR("animateState") {
            public Eq Is(Context context) {
                return new vDE(context);
            }
        });
        return arrayList;
    }
}
