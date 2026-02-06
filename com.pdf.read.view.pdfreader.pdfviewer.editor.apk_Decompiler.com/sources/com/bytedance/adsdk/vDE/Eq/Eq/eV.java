package com.bytedance.adsdk.vDE.Eq.Eq;

import com.bytedance.adsdk.vDE.Eq.Is.PLq;
import com.bytedance.adsdk.vDE.Eq.Is.eAq;
import com.bytedance.adsdk.vDE.Eq.vDE.Da;
import com.bytedance.adsdk.vDE.Eq.vDE.Eq;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.eV.nO;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class eV {
    private final float Bm;
    private final List<Da> Da;
    private final com.bytedance.adsdk.vDE.Eq.Is.vDE Dv;
    private final long EM;
    private final String Eq;
    private final boolean HO;
    private final PLq ID;
    private final List<Eq> Is;
    private final int PLq;
    private final eAq VH;
    private final nO Xfp;
    private final float YWK;
    private final String bTR;
    private final int eAq;
    private final Is eV;
    private final vDE feP;
    private final com.bytedance.adsdk.vDE.Eq.vDE.Is iEF;
    private final int nO;
    private final long rJU;
    private final float sWS;
    private final com.bytedance.adsdk.vDE.Eq.Is.nO uQ;
    private final bTR vDE;
    private final float vZ;
    private final List<com.bytedance.adsdk.vDE.bTR.Is<Float>> ySz;

    public enum Is {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum vDE {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public eV(List<Eq> list, bTR btr, String str, long j, Is is, long j2, String str2, List<Da> list2, eAq eaq, int i, int i2, int i3, float f, float f2, float f3, float f4, com.bytedance.adsdk.vDE.Eq.Is.nO nOVar, PLq pLq, List<com.bytedance.adsdk.vDE.bTR.Is<Float>> list3, vDE vde, com.bytedance.adsdk.vDE.Eq.Is.vDE vde2, boolean z, com.bytedance.adsdk.vDE.Eq.vDE.Is is2, nO nOVar2) {
        this.Is = list;
        this.vDE = btr;
        this.Eq = str;
        this.EM = j;
        this.eV = is;
        this.rJU = j2;
        this.bTR = str2;
        this.Da = list2;
        this.VH = eaq;
        this.nO = i;
        this.PLq = i2;
        this.eAq = i3;
        this.vZ = f;
        this.Bm = f2;
        this.sWS = f3;
        this.YWK = f4;
        this.uQ = nOVar;
        this.ID = pLq;
        this.ySz = list3;
        this.feP = vde;
        this.Dv = vde2;
        this.HO = z;
        this.iEF = is2;
        this.Xfp = nOVar2;
    }

    public List<Eq> Bm() {
        return this.Is;
    }

    public float Da() {
        return this.sWS;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.nO Dv() {
        return this.uQ;
    }

    public List<com.bytedance.adsdk.vDE.bTR.Is<Float>> EM() {
        return this.ySz;
    }

    public float Eq() {
        return this.Bm / this.vDE.uQ();
    }

    public boolean HO() {
        return this.HO;
    }

    public int ID() {
        return this.nO;
    }

    public String Is(String str) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        OooOO0O.append(rJU());
        OooOO0O.append("\n");
        eV Is2 = this.vDE.Is(vZ());
        if (Is2 != null) {
            OooOO0O.append("\t\tParents: ");
            OooOO0O.append(Is2.rJU());
            eV Is3 = this.vDE.Is(Is2.vZ());
            while (Is3 != null) {
                OooOO0O.append("->");
                OooOO0O.append(Is3.rJU());
                Is3 = this.vDE.Is(Is3.vZ());
            }
            OooOO0O.append(str);
            OooOO0O.append("\n");
        }
        if (!nO().isEmpty()) {
            OooOO0O.append(str);
            OooOO0O.append("\tMasks: ");
            OooOO0O.append(nO().size());
            OooOO0O.append("\n");
        }
        if (!(ID() == 0 || uQ() == 0)) {
            OooOO0O.append(str);
            OooOO0O.append("\tBackground: ");
            OooOO0O.append(String.format(Locale.US, "%dx%d %X\n", new Object[]{Integer.valueOf(ID()), Integer.valueOf(uQ()), Integer.valueOf(YWK())}));
        }
        if (!this.Is.isEmpty()) {
            OooOO0O.append(str);
            OooOO0O.append("\tShapes:\n");
            for (Eq next : this.Is) {
                OooOO0O.append(str);
                OooOO0O.append("\t\t");
                OooOO0O.append(next);
                OooOO0O.append("\n");
            }
        }
        return OooOO0O.toString();
    }

    public Is PLq() {
        return this.eV;
    }

    public float VH() {
        return this.YWK;
    }

    public nO Xfp() {
        return this.Xfp;
    }

    public int YWK() {
        return this.eAq;
    }

    public String bTR() {
        return this.bTR;
    }

    public vDE eAq() {
        return this.feP;
    }

    public long eV() {
        return this.EM;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.vDE feP() {
        return this.Dv;
    }

    public com.bytedance.adsdk.vDE.Eq.vDE.Is iEF() {
        return this.iEF;
    }

    public List<Da> nO() {
        return this.Da;
    }

    public String rJU() {
        return this.Eq;
    }

    public eAq sWS() {
        return this.VH;
    }

    public String toString() {
        return Is("");
    }

    public int uQ() {
        return this.PLq;
    }

    public float vDE() {
        return this.vZ;
    }

    public long vZ() {
        return this.rJU;
    }

    public PLq ySz() {
        return this.ID;
    }

    public bTR Is() {
        return this.vDE;
    }
}
