package com.bytedance.sdk.component.eV.Eq;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.eV.EM;
import com.bytedance.sdk.component.eV.Eq;
import com.bytedance.sdk.component.eV.Eq.Is.Is;
import com.bytedance.sdk.component.eV.Eq.Is.vDE.eV;
import com.bytedance.sdk.component.eV.ID;
import com.bytedance.sdk.component.eV.eAq;
import com.bytedance.sdk.component.eV.feP;
import com.bytedance.sdk.component.eV.uQ;
import com.bytedance.sdk.component.eV.vDE;
import com.bytedance.sdk.component.eV.vZ;
import com.bytedance.sdk.component.eV.ySz;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public class rJU {
    private ExecutorService Da;
    private Map<String, ID> EM = new HashMap();
    private Map<String, uQ> Eq = new HashMap();
    private Map<String, List<Eq>> Is = new ConcurrentHashMap();
    private eAq bTR;
    private Map<String, Eq> eV = new HashMap();
    private EM rJU;
    private final vZ vDE;

    public rJU(Context context, vZ vZVar) {
        this.vDE = (vZ) bTR.Is(vZVar);
        Is.Is(context, vZVar.Da());
    }

    private uQ EM(vDE vde) {
        uQ eV2 = this.vDE.eV();
        if (eV2 != null) {
            return com.bytedance.sdk.component.eV.Eq.Is.vDE.Is.Is(eV2);
        }
        return com.bytedance.sdk.component.eV.Eq.Is.vDE.Is.Is(vde.vDE());
    }

    private ExecutorService PLq() {
        ExecutorService vDE2 = this.vDE.vDE();
        return vDE2 != null ? vDE2 : com.bytedance.sdk.component.eV.Is.Eq.Is();
    }

    private EM VH() {
        EM EM2 = this.vDE.EM();
        return EM2 == null ? new com.bytedance.sdk.component.eV.vDE.Is() : EM2;
    }

    private ID eV(vDE vde) {
        ID rJU2 = this.vDE.rJU();
        if (rJU2 != null) {
            return rJU2;
        }
        return eV.Is(vde.vDE());
    }

    private eAq nO() {
        eAq Is2 = this.vDE.Is();
        return Is2 != null ? Is2 : com.bytedance.sdk.component.eV.Is.vDE.Is();
    }

    private Eq rJU(vDE vde) {
        Eq bTR2 = this.vDE.bTR();
        if (bTR2 != null) {
            return bTR2;
        }
        return new com.bytedance.sdk.component.eV.Eq.Is.Is.vDE(vde.Da(), vde.Is(), bTR());
    }

    public Map<String, List<Eq>> Da() {
        return this.Is;
    }

    public Collection<Eq> Eq() {
        return this.eV.values();
    }

    public Collection<uQ> Is() {
        return this.Eq.values();
    }

    public ExecutorService bTR() {
        ExecutorService Is2;
        ySz Eq2 = this.vDE.Eq();
        if (Eq2 != null && (Is2 = Eq2.Is()) != null) {
            return Is2;
        }
        if (this.Da == null) {
            this.Da = PLq();
        }
        return this.Da;
    }

    public Collection<ID> vDE() {
        return this.EM.values();
    }

    public Eq Eq(vDE vde) {
        if (vde == null) {
            vde = Is.nO();
        }
        String file = vde.Da().toString();
        Eq eq = this.eV.get(file);
        if (eq != null) {
            return eq;
        }
        Eq rJU2 = rJU(vde);
        this.eV.put(file, rJU2);
        return rJU2;
    }

    public uQ Is(vDE vde) {
        if (vde == null) {
            vde = Is.nO();
        }
        String file = vde.Da().toString();
        uQ uQVar = this.Eq.get(file);
        if (uQVar != null) {
            return uQVar;
        }
        uQ EM2 = EM(vde);
        this.Eq.put(file, EM2);
        return EM2;
    }

    public ID vDE(vDE vde) {
        if (vde == null) {
            vde = Is.nO();
        }
        String file = vde.Da().toString();
        ID id = this.EM.get(file);
        if (id != null) {
            return id;
        }
        ID eV2 = eV(vde);
        this.EM.put(file, eV2);
        return eV2;
    }

    public feP eV() {
        vZ vZVar = this.vDE;
        if (vZVar != null) {
            return vZVar.VH();
        }
        return null;
    }

    public eAq rJU() {
        if (this.bTR == null) {
            this.bTR = nO();
        }
        return this.bTR;
    }

    public EM EM() {
        if (this.rJU == null) {
            this.rJU = VH();
        }
        return this.rJU;
    }

    public Eq Is(String str) {
        return Eq(Is.Is(new File(str)));
    }

    public com.bytedance.sdk.component.eV.Eq.vDE.Is Is(Eq eq) {
        ImageView.ScaleType EM2 = eq.EM();
        if (EM2 == null) {
            EM2 = com.bytedance.sdk.component.eV.Eq.vDE.Is.Is;
        }
        ImageView.ScaleType scaleType = EM2;
        Bitmap.Config PLq = eq.PLq();
        if (PLq == null) {
            PLq = com.bytedance.sdk.component.eV.Eq.vDE.Is.vDE;
        }
        return new com.bytedance.sdk.component.eV.Eq.vDE.Is(eq.vDE(), eq.Eq(), scaleType, PLq, eq.rJU(), eq.bTR());
    }
}
