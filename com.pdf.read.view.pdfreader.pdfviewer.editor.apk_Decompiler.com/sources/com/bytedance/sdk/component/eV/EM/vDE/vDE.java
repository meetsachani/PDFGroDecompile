package com.bytedance.sdk.component.eV.EM.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM.Eq.Eq;
import com.bytedance.sdk.component.eV.EM.Eq.Is;
import com.bytedance.sdk.component.utils.YWK;

public class vDE implements rJU {
    public boolean Is(Eq eq, Dv dv, Is is) {
        if (TextUtils.isEmpty(eq.nO())) {
            String Is = Is(eq);
            eq.vDE(Is);
            eq.Is(Is);
        }
        eq.Is();
        return true;
    }

    public String Is() {
        return "generate_key";
    }

    private String Is(Eq eq) {
        return YWK.Is(eq.Is());
    }
}
