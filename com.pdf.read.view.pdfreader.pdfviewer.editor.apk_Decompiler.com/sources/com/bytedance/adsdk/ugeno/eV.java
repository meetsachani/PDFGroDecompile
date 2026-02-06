package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.EM.Da;
import com.bytedance.adsdk.ugeno.EM.bTR;
import com.bytedance.adsdk.ugeno.EM.nO;
import com.bytedance.adsdk.ugeno.core.Eq;
import com.bytedance.adsdk.ugeno.core.Is.Is;
import com.bytedance.adsdk.ugeno.core.vDE;
import com.bytedance.adsdk.ugeno.core.vDE.EM;
import java.util.ArrayList;
import java.util.List;

public class eV {
    private static volatile eV Is;
    private Is EM;
    private Eq Eq;
    private Is bTR;
    private com.bytedance.adsdk.ugeno.Eq.Is eV;
    private EM rJU;
    private List<vDE> vDE;

    private eV() {
    }

    public static eV Is() {
        if (Is == null) {
            synchronized (eV.class) {
                try {
                    if (Is == null) {
                        Is = new eV();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    private void rJU() {
        ArrayList arrayList = new ArrayList();
        this.vDE = arrayList;
        Eq eq = this.Eq;
        if (eq != null) {
            arrayList.addAll(eq.Is());
        }
        com.bytedance.adsdk.ugeno.core.EM.Is(this.vDE);
    }

    public EM EM() {
        return this.rJU;
    }

    public com.bytedance.adsdk.ugeno.Eq.Is Eq() {
        return this.eV;
    }

    public Is eV() {
        return this.bTR;
    }

    public Is vDE() {
        return this.EM;
    }

    public void Is(Context context, Eq eq, Is is) {
        this.Eq = eq;
        this.EM = is;
        rJU();
    }

    public void Is(com.bytedance.adsdk.ugeno.Eq.Is is) {
        this.eV = is;
    }

    public void Is(Da da) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.EM.Is().Is());
        if (da != null) {
            arrayList.addAll(da.Is());
        }
        nO.Is((List<bTR>) arrayList);
    }

    public void Is(com.bytedance.adsdk.ugeno.EM.Eq eq) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.EM.eV().Is());
        if (eq != null) {
            arrayList.addAll(eq.Is());
        }
        com.bytedance.adsdk.ugeno.EM.EM.Is((List<com.bytedance.adsdk.ugeno.EM.vDE>) arrayList);
    }
}
