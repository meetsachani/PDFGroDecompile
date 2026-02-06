package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.webkit.DownloadListener;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.eAq.eV;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import org.json.JSONObject;

public class Da {
    public static int Eq = 2;
    public static int Is = 0;
    public static int vDE = 1;
    private final boolean EM;
    @Nullable
    private nO eV;
    @Nullable
    private VH rJU;

    public Da(Is is, feP fep) {
        boolean QnE = fep.QnE();
        this.EM = QnE;
        if (QnE) {
            this.eV = SSI.rJU(fep) ? new bTR(is) : new nO(is);
        } else {
            this.rJU = new VH(is);
        }
    }

    public void Bm() {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.Da();
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.vZ();
        }
    }

    public void Da() {
        VH vh = this.rJU;
        if (vh != null) {
            vh.vDE();
        }
    }

    public com.bytedance.sdk.openadsdk.ySz.Da EM() {
        VH vh = this.rJU;
        if (vh != null) {
            return vh.ID();
        }
        return null;
    }

    public boolean Eq() {
        VH vh = this.rJU;
        if (vh != null) {
            return vh.YWK();
        }
        return true;
    }

    public void ID() {
        nO nOVar = this.eV;
        if (nOVar != null) {
            nOVar.Eq();
        }
    }

    public boolean Is() {
        VH vh = this.rJU;
        return vh != null && vh.uQ();
    }

    public eV PLq() {
        VH vh = this.rJU;
        if (vh != null) {
            return vh.Bm();
        }
        return null;
    }

    public long VH() {
        VH vh = this.rJU;
        if (vh != null) {
            return (long) vh.VH();
        }
        return 0;
    }

    public void YWK() {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.eV();
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.eAq();
        }
    }

    public boolean bTR() {
        VH vh = this.rJU;
        if (vh != null) {
            return vh.sWS();
        }
        return false;
    }

    public void eAq() {
        VH vh = this.rJU;
        if (vh != null) {
            vh.EM();
        }
    }

    public void eV() {
        VH vh = this.rJU;
        if (vh != null) {
            vh.rJU();
        }
    }

    public void nO() {
        VH vh = this.rJU;
        if (vh != null) {
            vh.eV();
        }
    }

    public void rJU() {
        VH vh = this.rJU;
        if (vh != null) {
            vh.bTR();
        }
    }

    public void sWS() {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.Is();
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is();
        }
    }

    public void uQ() {
        nO nOVar = this.eV;
        if (nOVar != null) {
            nOVar.PLq();
        }
    }

    public float vDE() {
        VH vh = this.rJU;
        if (vh != null) {
            return (float) vh.nO();
        }
        return 0.0f;
    }

    public void vZ() {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.EM();
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.PLq();
        }
    }

    public void Is(int i) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(i);
        }
    }

    public boolean Da(int i) {
        if (!this.EM || i != vDE) {
            VH vh = this.rJU;
            if (vh != null) {
                return vh.Da();
            }
            return false;
        }
        nO nOVar = this.eV;
        if (nOVar != null) {
            return nOVar.nO();
        }
        return false;
    }

    public void EM(boolean z) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.EM(z);
        }
    }

    public void Eq(int i) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.vDE(i);
        }
    }

    public void bTR(int i) {
        nO nOVar;
        if (!this.EM || i == Eq || (nOVar = this.eV) == null) {
            VH vh = this.rJU;
            if (vh != null && i != vDE) {
                vh.Eq();
                return;
            }
            return;
        }
        nOVar.rJU();
    }

    public void eV(boolean z) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.eV(z);
        }
    }

    public void rJU(int i) {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.Is(i);
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.eV(i);
        }
    }

    public int vDE(int i) {
        VH vh = this.rJU;
        if (vh != null) {
            return vh.Eq(i);
        }
        return 0;
    }

    public void Is(boolean z) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.vDE(z);
        }
    }

    public boolean EM(int i) {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                return nOVar.VH();
            }
        } else {
            VH vh = this.rJU;
            if (vh == null || vh.VH() - this.rJU.nO() < i) {
                return false;
            }
            return true;
        }
        return false;
    }

    public void Eq(boolean z) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(z);
        }
    }

    public void eV(int i) {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.Is((long) i);
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is((long) i);
        }
    }

    public void vDE(boolean z) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.rJU(z);
        }
    }

    public void Is(JSONObject jSONObject) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(jSONObject);
        }
    }

    public void Eq(String str) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(str);
        }
    }

    public void vDE(String str) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.vDE(str);
        }
    }

    public void Is(int i, feP fep, boolean z) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(i, fep, z);
        }
    }

    public void rJU(boolean z) {
        nO nOVar = this.eV;
        if (nOVar != null) {
            nOVar.Eq(z);
        }
    }

    public void Is(DownloadListener downloadListener) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(downloadListener);
        }
    }

    public void Is(String str) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Eq(str);
        }
    }

    public void Is(int i, String str, String str2) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(i, str, str2);
        }
    }

    public void Is(boolean z, String str, int i) {
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(z, str, i);
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.eV eVVar) {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.Is(eVVar);
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(eVVar);
        }
    }

    public void Is(rJU rju, boolean z) {
        if (this.EM) {
            nO nOVar = this.eV;
            if (nOVar != null) {
                nOVar.vDE(z);
                return;
            }
            return;
        }
        VH vh = this.rJU;
        if (vh != null) {
            vh.Is(rju, z);
        }
    }
}
