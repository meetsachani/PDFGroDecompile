package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.Is.ID;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.vDE.eV;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Da {
    private ID EM;
    private boolean Eq;
    private final Is Is;
    private boolean eV;
    @Nullable
    private RFEndCardBackUpLayout vDE;

    public Da(Is is) {
        this.Is = is;
    }

    public void EM() {
        ID id = this.EM;
        if (id != null) {
            id.vDE();
        }
    }

    public void Eq() {
        ID id = this.EM;
        if (id != null) {
            id.Is();
        }
    }

    public void Is() {
        if (!this.Eq) {
            this.Eq = true;
            RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.Is.Ayh.findViewById(YWK.cq);
            this.vDE = rFEndCardBackUpLayout;
            if (rFEndCardBackUpLayout != null) {
                rFEndCardBackUpLayout.init(this.Is);
            }
            if (this.Is.vDE.sZy()) {
                this.EM = new ID(this.Is);
            }
        }
    }

    public boolean eV() {
        return this.eV;
    }

    public void vDE() {
        this.eV = true;
        Ayh.Is((View) this.vDE, 0);
    }

    public void Is(eV eVVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.vDE;
        if (rFEndCardBackUpLayout != null) {
            Ayh.Is((View) rFEndCardBackUpLayout, (View.OnClickListener) new View.OnClickListener() {
                public void onClick(View view) {
                }
            }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
            ID id = this.EM;
            if (id != null) {
                id.Is(eVVar);
            }
        }
    }

    public boolean Is(com.bytedance.sdk.openadsdk.component.reward.Is.YWK ywk) {
        this.eV = true;
        ID id = this.EM;
        if (id == null || !id.Is(ywk)) {
            return false;
        }
        Ayh.Is((View) this.vDE, 0);
        return true;
    }

    public void Is(int i) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.vDE;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.setShownAdCount(i);
        }
    }
}
