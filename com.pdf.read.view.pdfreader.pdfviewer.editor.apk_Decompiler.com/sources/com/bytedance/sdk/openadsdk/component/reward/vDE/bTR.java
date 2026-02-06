package com.bytedance.sdk.openadsdk.component.reward.vDE;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class bTR {
    @NonNull
    public static vDE Is(Is is) {
        feP fep = is.vDE;
        return (fep == null || !fep.lP()) ? SSI.uQ(fep) ? new nO(is) : (!Da.Is(fep) || Eq.Is(fep)) ? VH.Is(fep) ? new VH(is) : nO.Is(fep) ? new nO(is) : EM.Is(fep) ? new EM(is) : Eq.Is(fep) ? new Eq(is) : new eV(is) : new Da(is) : new rJU(is);
    }
}
