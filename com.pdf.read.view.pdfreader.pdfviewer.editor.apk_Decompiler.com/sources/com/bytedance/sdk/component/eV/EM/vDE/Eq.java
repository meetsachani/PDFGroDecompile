package com.bytedance.sdk.component.eV.EM.vDE;

import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM;
import com.bytedance.sdk.component.eV.EM.Eq.Is;
import com.bytedance.sdk.component.eV.EM.Eq.rJU;
import com.bytedance.sdk.component.eV.ID;
import com.bytedance.sdk.component.eV.vDE;
import java.util.Collection;

public class Eq implements rJU {
    private void vDE(vDE vde, rJU rju, String str, byte[] bArr) {
        if (vde != null && vde.bTR()) {
            final rJU rju2 = rju;
            final vDE vde2 = vde;
            final String str2 = str;
            final byte[] bArr2 = bArr;
            rju.Da().submit(new Runnable() {
                public void run() {
                    rju2.Eq(vde2).Is(str2, bArr2);
                }
            });
        }
    }

    public boolean Is(com.bytedance.sdk.component.eV.EM.Eq.Eq eq, Dv dv, Is is) {
        vDE ID = eq.ID();
        rJU uQ = eq.uQ();
        byte[] bArr = null;
        if (!(ID == null || uQ == null)) {
            if (ID.rJU()) {
                if (dv != null) {
                    dv.Is("data_cache", eq);
                }
                ID vDE = uQ.vDE(ID);
                if (vDE != null) {
                    bArr = (byte[]) vDE.Is(eq.VH());
                }
                if (dv != null) {
                    dv.vDE("data_cache", eq);
                }
                eq.VH();
                eq.Is();
            }
            if (ID.bTR() && bArr == null) {
                if (dv != null) {
                    dv.Is("disk_cache", eq);
                }
                byte[] Is = Is(ID, uQ, eq.VH());
                if (Is != null) {
                    Is(eq.ID(), uQ, eq.VH(), Is);
                }
                if (dv != null) {
                    dv.vDE("disk_cache", eq);
                }
                eq.VH();
                eq.Is();
                bArr = Is;
            }
        }
        if (uQ != null && bArr == null) {
            if (dv != null) {
                dv.Is("net_request", eq);
            }
            bArr = Is(uQ, eq, is);
            eq.VH();
            eq.Is();
            if (dv != null) {
                dv.vDE("net_request", eq);
            }
        }
        if (bArr == null) {
            eq.VH();
            eq.Is();
            return false;
        }
        eq.Is(bArr);
        return true;
    }

    public String Is() {
        return "data_intercept";
    }

    private byte[] Is(rJU rju, com.bytedance.sdk.component.eV.EM.Eq.Eq eq, Is is) {
        EM EM = rju.EM();
        eq.Is(false);
        try {
            com.bytedance.sdk.component.eV.rJU Is = EM.Is(new com.bytedance.sdk.component.eV.vDE.vDE(eq.Is(), false, false, eq.Dv()));
            if (Is == null) {
                is.Is(1004, "call is empty", new Exception("call is empty"));
                return null;
            }
            int vDE = Is.vDE();
            if (vDE == 200) {
                byte[] bArr = (byte[]) Is.Eq();
                if (bArr == null) {
                    is.Is(vDE, Is.EM(), new Exception("net data is empty"));
                    return null;
                }
                Is(eq.ID(), rju, eq.VH(), bArr);
                vDE(eq.ID(), rju, eq.VH(), bArr);
                return bArr;
            }
            Object Eq = Is.Eq();
            is.Is(vDE, Is.EM(), Eq instanceof Throwable ? (Throwable) Eq : null);
            return null;
        } catch (Throwable th) {
            is.Is(1004, "net request failed!", th);
            return null;
        }
    }

    private byte[] Is(vDE vde, rJU rju, String str) {
        rju.Eq(vde);
        Collection<com.bytedance.sdk.component.eV.Eq> Eq = rju.Eq();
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

    private void Is(vDE vde, rJU rju, String str, byte[] bArr) {
        if (vde != null && vde.rJU()) {
            rju.vDE(vde).Is(str, bArr);
        }
    }
}
