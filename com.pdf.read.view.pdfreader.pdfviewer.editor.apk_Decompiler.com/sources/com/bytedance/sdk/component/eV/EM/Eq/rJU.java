package com.bytedance.sdk.component.eV.EM.Eq;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.eV.EM;
import com.bytedance.sdk.component.eV.EM.Eq.Is.vDE;
import com.bytedance.sdk.component.eV.Eq;
import com.bytedance.sdk.component.eV.ID;
import com.bytedance.sdk.component.eV.feP;
import com.bytedance.sdk.component.eV.uQ;
import com.bytedance.sdk.component.eV.vDE.Is;
import com.bytedance.sdk.component.eV.vZ;
import com.bytedance.sdk.component.eV.ySz;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public class rJU {
    private ExecutorService Da;
    private volatile ID EM;
    private volatile uQ Eq;
    private Map<String, List<Eq>> Is = new ConcurrentHashMap();
    private Context VH;
    private ExecutorService bTR;
    private Map<String, Eq> eV = new ConcurrentHashMap();
    private EM rJU;
    private final vZ vDE;

    public rJU(Context context, vZ vZVar) {
        this.vDE = (vZ) bTR.Is(vZVar);
        this.VH = context;
        vDE.Is(context, vZVar.Da());
    }

    private Eq EM(com.bytedance.sdk.component.eV.vDE vde) {
        Eq bTR2 = this.vDE.bTR();
        if (bTR2 != null) {
            return bTR2;
        }
        return new com.bytedance.sdk.component.eV.EM.Eq.Is.Is.vDE(vde.Da(), vde.Is());
    }

    private ExecutorService PLq() {
        ExecutorService vDE2 = this.vDE.vDE();
        return vDE2 != null ? vDE2 : com.bytedance.sdk.component.eV.EM.Is.vDE.Is();
    }

    private EM nO() {
        EM EM2 = this.vDE.EM();
        return EM2 == null ? new Is() : EM2;
    }

    public ExecutorService Da() {
        ExecutorService vDE2;
        ySz Eq2 = this.vDE.Eq();
        if (Eq2 != null && (vDE2 = Eq2.vDE()) != null) {
            return vDE2;
        }
        if (this.Da == null) {
            this.Da = com.bytedance.sdk.component.eV.EM.Is.vDE.Is();
        }
        return this.Da;
    }

    public Collection<Eq> Eq() {
        return this.eV.values();
    }

    public Context Is() {
        return this.VH;
    }

    public Map<String, List<Eq>> VH() {
        return this.Is;
    }

    public boolean bTR() {
        vZ vZVar = this.vDE;
        if (vZVar != null) {
            return vZVar.nO();
        }
        return false;
    }

    public ExecutorService eV() {
        ExecutorService Is2;
        ySz Eq2 = this.vDE.Eq();
        if (Eq2 != null && (Is2 = Eq2.Is()) != null) {
            return Is2;
        }
        if (this.bTR == null) {
            this.bTR = PLq();
        }
        return this.bTR;
    }

    public feP rJU() {
        vZ vZVar = this.vDE;
        if (vZVar != null) {
            return vZVar.VH();
        }
        return null;
    }

    public ID vDE() {
        return this.EM;
    }

    public Eq Eq(com.bytedance.sdk.component.eV.vDE vde) {
        if (vde == null) {
            vde = vDE.nO();
        }
        String file = vde.Da().toString();
        Eq eq = this.eV.get(file);
        if (eq != null) {
            return eq;
        }
        Eq EM2 = EM(vde);
        this.eV.put(file, EM2);
        return EM2;
    }

    public uQ Is(com.bytedance.sdk.component.eV.vDE vde) {
        if (vde == null) {
            vde = vDE.nO();
        }
        if (this.Eq == null) {
            synchronized (com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.Eq.class) {
                try {
                    if (this.Eq == null) {
                        this.Eq = new com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.Eq(new com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.Is(vde.vDE(), vde.Eq()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.Eq;
    }

    public ID vDE(com.bytedance.sdk.component.eV.vDE vde) {
        if (vde == null) {
            vde = vDE.nO();
        }
        if (this.EM == null) {
            synchronized (com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.vDE.class) {
                try {
                    if (this.EM == null) {
                        this.EM = new com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.vDE(vde.vDE(), vde.EM());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.EM;
    }

    public EM EM() {
        if (this.rJU == null) {
            this.rJU = nO();
        }
        return this.rJU;
    }

    public Eq Is(String str) {
        return Eq(vDE.Is(new File(str)));
    }

    public com.bytedance.sdk.component.eV.EM.Eq.vDE.vDE Is(Eq eq) {
        ImageView.ScaleType EM2 = eq.EM();
        if (EM2 == null) {
            EM2 = com.bytedance.sdk.component.eV.EM.Eq.vDE.vDE.Is;
        }
        ImageView.ScaleType scaleType = EM2;
        Bitmap.Config PLq = eq.PLq();
        if (PLq == null) {
            PLq = com.bytedance.sdk.component.eV.EM.Eq.vDE.vDE.vDE;
        }
        return new com.bytedance.sdk.component.eV.EM.Eq.vDE.vDE(eq.vDE(), eq.Eq(), scaleType, PLq, eq.rJU(), eq.bTR());
    }
}
