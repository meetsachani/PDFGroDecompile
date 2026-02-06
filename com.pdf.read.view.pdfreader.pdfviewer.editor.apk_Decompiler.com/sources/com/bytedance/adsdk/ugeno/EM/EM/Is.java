package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import com.bytedance.adsdk.ugeno.EM.PLq;

public class Is extends Eq {
    public Is(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        PLq pLq = this.Is;
        if (pLq == null) {
            return true;
        }
        pLq.Is(this.vDE, this.rJU, this.Eq.vDE());
        return true;
    }
}
