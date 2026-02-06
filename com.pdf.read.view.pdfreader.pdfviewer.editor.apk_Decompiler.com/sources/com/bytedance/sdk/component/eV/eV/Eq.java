package com.bytedance.sdk.component.eV.eV;

import android.text.TextUtils;
import com.bytedance.sdk.component.eV.eAq;

public class Eq extends Is {
    public void Is(com.bytedance.sdk.component.eV.Eq.Eq eq) {
        if (TextUtils.isEmpty(eq.nO())) {
            eAq rJU = eq.ID().rJU();
            eq.vDE(rJU.Is(eq));
            eq.Is(rJU.vDE(eq));
        }
        eq.Is((VH) new bTR());
    }

    public String Is() {
        return "generate_key";
    }
}
