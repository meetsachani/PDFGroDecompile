package com.bytedance.sdk.component.adexpress.dynamic.EM;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.eV.PLq;
import com.ironsource.d9;
import org.json.JSONObject;

public class bTR {
    private rJU EM;
    public JSONObject Eq;
    public int Is;
    private eV eV;
    private String rJU;
    public String vDE;

    public bTR(eV eVVar) {
        this.eV = eVVar;
        this.Is = eVVar.Is();
        this.vDE = eVVar.Eq();
        this.Eq = eVVar.eV().zcA();
        this.rJU = eVVar.EM();
        if (EM.Eq() == 1) {
            this.EM = eVVar.bTR();
        } else {
            this.EM = eVVar.eV();
        }
        if (EM.vDE()) {
            this.EM = eVVar.eV();
        }
    }

    private boolean NGr() {
        if (EM.vDE()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.vDE) && this.vDE.contains("adx:")) || PLq.vDE();
    }

    private boolean yy() {
        return (EM.vDE() && (this.eV.vDE().contains("logo-union") || this.eV.vDE().contains("logounion") || this.eV.vDE().contains("logoad"))) || "logo-union".equals(this.eV.vDE()) || "logounion".equals(this.eV.vDE()) || "logoad".equals(this.eV.vDE());
    }

    public boolean AE() {
        return this.EM.Xr();
    }

    public boolean Ayh() {
        return this.EM.AE();
    }

    public double Bm() {
        return this.EM.Dv();
    }

    public int Da() {
        String feP = this.EM.feP();
        if ("left".equals(feP)) {
            return 17;
        }
        if (TtmlNode.CENTER.equals(feP)) {
            return 4;
        }
        return TtmlNode.RIGHT.equals(feP) ? 3 : 2;
    }

    public String DaZ() {
        return this.EM.HZ();
    }

    public boolean Dr() {
        return this.EM.YOp();
    }

    public int Dv() {
        return this.EM.rmy();
    }

    public int EM() {
        return (int) this.EM.YWK();
    }

    public int Eq() {
        return (int) this.EM.sWS();
    }

    public boolean HO() {
        return this.EM.qE();
    }

    public int Hnc() {
        return this.EM.JB();
    }

    public int ID() {
        return this.EM.nr();
    }

    public int Is() {
        return (int) this.EM.Bm();
    }

    public int JB() {
        return this.EM.EM();
    }

    public int Jx() {
        return this.EM.uiI();
    }

    public int Ki() {
        return this.EM.LD();
    }

    public int LD() {
        return this.EM.RP();
    }

    public int Lv() {
        return this.EM.Tf();
    }

    public int OD() {
        return this.EM.bTR();
    }

    public String PLq() {
        return this.Is == 1 ? this.vDE : "";
    }

    public boolean Pal() {
        return this.EM.YOp();
    }

    public String SFV() {
        return this.EM.aW();
    }

    public long SSI() {
        return this.EM.qw();
    }

    public int Tf() {
        return this.EM.eV();
    }

    public boolean UJ() {
        return this.EM.vZ();
    }

    public int UYW() {
        return this.EM.tm();
    }

    public int VH() {
        int Da = Da();
        if (Da == 4) {
            return 17;
        }
        return Da == 3 ? 8388613 : 8388611;
    }

    public int Vf() {
        return this.EM.ZFE();
    }

    public String Xfp() {
        return this.EM.Ayh();
    }

    public int YWK() {
        return Is(this.EM.SSI());
    }

    public int ZFE() {
        return this.EM.CM();
    }

    public String Zc() {
        return this.EM.qd();
    }

    public String Zgl() {
        return this.EM.nO();
    }

    public double aW() {
        return this.EM.Da();
    }

    public int bTR() {
        return Is(this.EM.HO());
    }

    public int by() {
        return this.EM.vDE();
    }

    public double cW() {
        return this.EM.Zgl();
    }

    public String eAq() {
        return this.rJU;
    }

    public float eV() {
        return this.EM.ID();
    }

    public int fbV() {
        return this.EM.rQ();
    }

    public String feP() {
        return this.EM.Xfp();
    }

    public int hi() {
        String Ayh = this.EM.Ayh();
        if ("skip-with-time-skip-btn".equals(this.eV.vDE()) || "skip".equals(this.eV.vDE()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.eV.vDE())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.eV.vDE()) && !"skip-with-time".equals(this.eV.vDE())) {
            if (this.Is == 10 && TextUtils.equals(this.EM.Vf(), "click")) {
                return 5;
            }
            if (yy() && NGr()) {
                return 0;
            }
            if (yy()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.eV.vDE())) {
                return 3;
            }
            if (!TextUtils.isEmpty(Ayh) && !Ayh.equals("none")) {
                if (Ayh.equals("video") || (this.eV.Is() == 7 && TextUtils.equals(Ayh, "normal"))) {
                    return (!EM.vDE() || this.eV.eV() == null || !this.eV.eV().zA()) ? 4 : 11;
                }
                if (Ayh.equals("normal")) {
                    return 1;
                }
                return (!Ayh.equals("creative") && !"slide".equals(this.EM.Vf())) ? 0 : 2;
            }
        }
        return 0;
    }

    public int iEF() {
        return this.EM.OD();
    }

    public int jT() {
        return this.EM.VH();
    }

    public String lc() {
        return this.EM.vW();
    }

    public String mKm() {
        return this.EM.Zz();
    }

    public String nO() {
        int i = this.Is;
        return (i == 2 || i == 13) ? this.vDE : "";
    }

    public String oGK() {
        return this.EM.sp();
    }

    public boolean pM() {
        return this.EM.by();
    }

    public boolean qE() {
        return this.EM.Gj();
    }

    public int qeX() {
        return this.EM.cXu();
    }

    public String rJU() {
        return this.Is == 0 ? !TextUtils.isEmpty(this.vDE) ? this.vDE : this.Eq.optString(com.bytedance.sdk.component.adexpress.EM.bTR.Eq(EM.Is())) : "";
    }

    public String sIi() {
        return this.EM.mZS();
    }

    public int sO() {
        return this.EM.Kc();
    }

    public float sWS() {
        return this.EM.PLq();
    }

    public String sY() {
        return this.EM.DaZ();
    }

    public String sp() {
        return this.EM.Vf();
    }

    public float uQ() {
        return this.EM.eAq();
    }

    public int vDE() {
        return (int) this.EM.uQ();
    }

    public double vH() {
        return this.EM.jT();
    }

    public int vNj() {
        return this.EM.oS();
    }

    public int vW() {
        return this.EM.Eq();
    }

    public double vZ() {
        if (this.Is == 11) {
            try {
                double parseDouble = Double.parseDouble(this.vDE);
                return !EM.vDE() ? (double) ((int) parseDouble) : parseDouble;
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public boolean ySz() {
        return this.EM.wt();
    }

    public int zN() {
        return Is(this.EM.iEF());
    }

    public String zcA() {
        return this.EM.Sau();
    }

    public static float[] vDE(String str) {
        String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        if (split == null || split.length != 4) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        }
        return new float[]{Float.parseFloat(split[0]), Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])};
    }

    public void Is(float f) {
        this.EM.Is(f);
    }

    public static int Is(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals(d9.h.T)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null) {
            try {
                if (split.length == 4) {
                    return (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return -16777216;
    }

    public boolean Is(int i) {
        eV eVVar = this.eV;
        if (eVVar == null) {
            return false;
        }
        if (i == 1) {
            this.EM = eVVar.bTR();
        } else {
            this.EM = eVVar.eV();
        }
        return this.EM != null;
    }
}
