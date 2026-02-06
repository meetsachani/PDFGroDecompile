package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.EM;
import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.Eq.rJU;
import com.bytedance.sdk.component.eV.vDE.vDE;

public class PLq extends Is {
    public void Is(Eq eq) {
        final rJU ID = eq.ID();
        EM EM = ID.EM();
        eq.Is(false);
        try {
            com.bytedance.sdk.component.eV.rJU Is = EM.Is(new vDE(eq.Is(), eq.vZ(), eq.Bm(), eq.feP()));
            int vDE = Is.vDE();
            eq.Is(Is.Is());
            if (Is.vDE() == 200) {
                final byte[] bArr = (byte[]) Is.Eq();
                eq.Is((VH) new vDE(bArr, Is));
                final String VH = eq.VH();
                final com.bytedance.sdk.component.eV.vDE Dv = eq.Dv();
                if (Dv.eV()) {
                    ID.vDE(eq.Dv()).Is(VH, bArr);
                }
                final Eq eq2 = eq;
                ID.bTR().submit(new Runnable() {
                    public void run() {
                        if (Dv.bTR()) {
                            ID.Eq(eq2.Dv()).Is(VH, bArr);
                        }
                    }
                });
                return;
            }
            String.valueOf(Is);
            Object Eq = Is.Eq();
            Is(vDE, Is.EM(), Eq instanceof Throwable ? (Throwable) Eq : null, eq);
        } catch (Throwable th) {
            Is(1004, "net request failed!", th, eq);
        }
    }

    private void Is(int i, String str, Throwable th, Eq eq) {
        eq.Is((VH) new Da(i, str, th));
    }

    public String Is() {
        return "net_request";
    }
}
