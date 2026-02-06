package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.Eq.Is;
import com.bytedance.sdk.component.eV.YWK;
import com.ironsource.d9;
import java.util.List;
import java.util.Map;

public class Da extends Is {
    private String Eq;
    private Throwable Is;
    private int vDE;

    public Da(int i, String str, Throwable th) {
        this.vDE = i;
        this.Eq = str;
        this.Is = th;
    }

    private void vDE(Eq eq) {
        YWK Da = eq.Da();
        if (Da != null) {
            Da.Is(this.vDE, this.Eq, this.Is);
        }
    }

    public void Is(Eq eq) {
        eq.Is(new Is(this.vDE, this.Eq, this.Is));
        String HO = eq.HO();
        Map<String, List<Eq>> Da = eq.ID().Da();
        List<Eq> list = Da.get(HO);
        if (list == null) {
            vDE(eq);
            return;
        }
        synchronized (list) {
            try {
                for (Eq vDE2 : list) {
                    vDE(vDE2);
                }
                list.clear();
                Da.remove(HO);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String Is() {
        return d9.h.t;
    }
}
