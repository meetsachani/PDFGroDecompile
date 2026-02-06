package com.bytedance.sdk.openadsdk.core.Da;

import com.bytedance.adsdk.ugeno.core.ID;
import com.bytedance.adsdk.ugeno.core.uQ;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.vDE.VH;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import org.json.JSONObject;

public class vZ implements ID, VH {
    private final String EM;
    /* access modifiers changed from: private */
    public final feP Eq;
    private final eV Is;
    private long eV;
    /* access modifiers changed from: private */
    public final String vDE;

    public vZ(eV eVVar, String str, feP fep, String str2) {
        this.Is = eVVar;
        this.vDE = str;
        this.EM = str2;
        this.Eq = fep;
    }

    public void Da() {
        this.Is.Bm();
    }

    public void EM() {
        this.Is.Is();
    }

    public void Eq(int i) {
        if (i == 3) {
            this.Is.EM("dynamic_sub_analysis2_end");
        } else {
            this.Is.EM("dynamic_sub_analysis_end");
        }
    }

    public void PLq() {
        this.Is.PLq();
        this.Is.eAq();
    }

    public void VH() {
        this.Is.sWS();
    }

    public void bTR() {
        this.Is.Is(true);
        this.Is.vZ();
        jT.vDE(new Da("native_success") {
            public void run() {
                Eq.vDE(vZ.this.Eq, vZ.this.vDE, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    public void eV() {
        this.Is.vDE();
    }

    public void nO() {
        this.Is.vDE();
    }

    public void rJU(int i) {
        final String str;
        System.currentTimeMillis();
        if (i == 3) {
            this.Is.bTR("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.Is.bTR("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.Is.Is(true);
        jT.vDE(new Da("dynamic_success") {
            public void run() {
                Eq.vDE(vZ.this.Eq, vZ.this.vDE, str, (JSONObject) null);
            }
        }, 10);
    }

    public void EM(int i) {
        if (i == 3) {
            this.Is.EM("dynamic_sub_render2_start");
        } else {
            this.Is.EM("dynamic_sub_render_start");
        }
    }

    public void Is(boolean z) {
        this.Is.Is(z ? 1 : 0);
    }

    public void eV(int i) {
        if (i == 3) {
            this.Is.EM("dynamic_sub_render2_end");
        } else {
            this.Is.EM("dynamic_sub_render_end");
        }
    }

    public void vDE(int i) {
        if (i == 3) {
            this.Is.EM("dynamic_sub_analysis2_start");
        } else {
            this.Is.EM("dynamic_sub_analysis_start");
        }
    }

    public void Eq() {
        this.Is.eV("ugen_sub_render_start");
    }

    public void Is(int i, String str) {
        this.Is.Is(i, str);
        PLq.Is("Web", i, str, this.vDE, this.EM, this.Eq);
    }

    public void vDE() {
        this.Is.eV("ugen_sub_analysis_end");
    }

    public void Is(int i) {
        this.eV = System.currentTimeMillis();
        if (i == 3) {
            this.Is.Eq("dynamic_render2_start");
        } else {
            this.Is.Eq("dynamic_render_start");
        }
    }

    public void rJU() {
        this.Is.Eq();
    }

    public void Is(int i, int i2, String str, boolean z) {
        if (!z) {
            this.Is.Is(true);
        }
        if (i == 3) {
            this.Is.vDE(i2, "dynamic_render2_error");
        } else {
            this.Is.vDE(i2, "dynamic_render_error");
        }
        PLq.Is("NDR", i2, str, this.vDE, this.EM, this.Eq);
    }

    public void Is() {
        this.Is.eV("ugen_render_start");
        this.Is.eV("ugen_sub_analysis_start");
    }

    public void Is(uQ uQVar) {
        if (uQVar.Is() == 0) {
            this.Is.eV("ugen_sub_render_end");
            this.Is.rJU("ugen_render_success");
        } else {
            this.Is.Eq(uQVar.Is(), "ugen_render_error");
            PLq.Is("UGen", uQVar.Is(), uQVar.vDE(), this.vDE, this.EM, this.Eq);
        }
        this.Is.Is(true);
    }
}
