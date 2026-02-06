package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.EM;
import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.rJU;
import java.util.List;
import java.util.Map;

public class vZ<T> extends Is {
    private boolean Eq;
    private T Is;
    private rJU vDE;

    public vZ(T t, rJU rju, boolean z) {
        this.Is = t;
        this.vDE = rju;
        this.Eq = z;
    }

    private Map<String, String> vDE() {
        rJU rju = this.vDE;
        if (rju != null) {
            return rju.eV();
        }
        return null;
    }

    public void Is(Eq eq) {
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

    private void vDE(Eq eq) {
        YWK Da = eq.Da();
        if (Da != null) {
            Da.Is(new EM().Is(eq, this.Is, vDE(), this.Eq));
        }
    }

    public String Is() {
        return "success";
    }
}
