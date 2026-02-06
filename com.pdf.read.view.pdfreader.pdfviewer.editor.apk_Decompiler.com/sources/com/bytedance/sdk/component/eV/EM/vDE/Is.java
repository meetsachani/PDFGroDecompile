package com.bytedance.sdk.component.eV.EM.vDE;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM.Eq.EM;
import com.bytedance.sdk.component.eV.EM.Eq.Eq;
import com.bytedance.sdk.component.eV.EM.Eq.rJU;
import com.bytedance.sdk.component.eV.vDE;
import java.util.Map;

public class Is<T> implements rJU {
    public boolean Is(Eq eq, Dv dv, com.bytedance.sdk.component.eV.EM.Eq.Is is) {
        Bitmap bitmap;
        String nO = eq.nO();
        eq.Is();
        vDE ID = eq.ID();
        rJU uQ = eq.uQ();
        if (ID == null || uQ == null || !ID.eV() || !Is(eq) || (bitmap = (Bitmap) uQ.Is(ID).Is(nO)) == null) {
            return true;
        }
        eq.Is();
        is.Is(new EM().Is(eq, bitmap, (Map<String, String>) null, false));
        return false;
    }

    private boolean Is(Eq eq) {
        int eAq = eq.eAq();
        return eAq == 1 || eAq == 2;
    }

    public String Is() {
        return "bitmap_cache";
    }
}
