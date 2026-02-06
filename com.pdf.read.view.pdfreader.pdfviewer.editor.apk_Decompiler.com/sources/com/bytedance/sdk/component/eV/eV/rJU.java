package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.Eq;
import java.util.Collection;

public class rJU extends Is {
    private byte[] vDE(Eq eq, String str) {
        com.bytedance.sdk.component.eV.Eq Eq = eq.ID().Eq(eq.Dv());
        if (Eq == null) {
            return null;
        }
        return (byte[]) Eq.Is(str);
    }

    public void Is(Eq eq) {
        byte[] bArr;
        String VH = eq.VH();
        if (eq.ySz() || eq.Dv().VH()) {
            bArr = Is(eq, VH);
        } else {
            bArr = vDE(eq, VH);
        }
        if (bArr == null) {
            eq.Is((VH) new PLq());
            return;
        }
        eq.Is((VH) new vDE(bArr, (com.bytedance.sdk.component.eV.rJU) null));
        eq.ID().vDE(eq.Dv()).Is(VH, bArr);
    }

    private byte[] Is(Eq eq, String str) {
        eq.ID().Eq(eq.Dv());
        Collection<com.bytedance.sdk.component.eV.Eq> Eq = eq.ID().Eq();
        if (Eq == null) {
            return null;
        }
        for (com.bytedance.sdk.component.eV.Eq Is : Eq) {
            byte[] bArr = (byte[]) Is.Is(str);
            if (bArr != null) {
                return bArr;
            }
        }
        return null;
    }

    public String Is() {
        return "disk_cache";
    }
}
