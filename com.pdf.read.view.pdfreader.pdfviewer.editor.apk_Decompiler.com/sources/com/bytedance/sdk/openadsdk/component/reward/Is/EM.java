package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.YWK;
import org.json.JSONObject;

public class EM {
    private boolean EM;
    private final String Eq;
    rJU Is;
    private final Is eV;
    private final feP vDE;

    public interface Is {
        void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3);

        void Is(String str, JSONObject jSONObject);
    }

    public EM(Is is) {
        this.eV = is;
        this.vDE = is.vDE;
        this.Eq = is.eV;
    }

    private void EM() {
        if (!vDE.Eq() && this.vDE.tm() == 4) {
            this.Is = bTR.Is(this.eV.oGK, this.Eq);
        }
        if (this.Is == null) {
            this.Is = bTR.Is(this.eV.Vf, this.Eq);
        }
    }

    public rJU Eq() {
        return this.Is;
    }

    public void Is() {
        if (!this.EM) {
            this.EM = true;
            EM();
        }
    }

    public void vDE() {
        rJU rju = this.Is;
        if (rju != null) {
            rju.Eq(this.vDE);
        }
    }

    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3, Is is) {
        Is is2 = is;
        if (this.Is != null) {
            int id = view.getId();
            if (id == YWK.eV) {
                is2.Is("click_play_star_level", (JSONObject) null);
            } else if (id == YWK.EM) {
                is2.Is("click_play_star_nums", (JSONObject) null);
            } else if (id == YWK.Eq) {
                is2.Is("click_play_source", (JSONObject) null);
            } else if (id == YWK.vDE) {
                is2.Is("click_play_logo", (JSONObject) null);
            }
        } else {
            is.Is(view, f, f2, f3, f4, sparseArray, i, i2, i3);
        }
    }
}
