package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.Iterator;
import java.util.List;

public class vDE extends Da {
    private final List<? extends Da> Is;

    public vDE(String str, List<? extends Da> list) {
        super(str);
        this.Is = list;
    }

    public void run() {
        List<? extends Da> list;
        if (!(ID.Eq(uQ.Is()) == 0 || (list = this.Is) == null)) {
            Iterator<? extends Da> it2 = list.iterator();
            while (it2.hasNext()) {
                jT.Is((Da) it2.next(), 1);
                it2.remove();
            }
        }
        try {
            VH.Is().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
