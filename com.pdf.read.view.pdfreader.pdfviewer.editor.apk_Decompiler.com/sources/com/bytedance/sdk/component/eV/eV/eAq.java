package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.rJU;

public class eAq extends Is {
    public void Is(Eq eq) {
        byte[] bArr = (byte[]) eq.ID().vDE(eq.Dv()).Is(eq.VH());
        if (bArr == null) {
            eq.Is((VH) new rJU());
        } else {
            eq.Is((VH) new vDE(bArr, (rJU) null));
        }
    }

    public String Is() {
        return "raw_cache";
    }
}
