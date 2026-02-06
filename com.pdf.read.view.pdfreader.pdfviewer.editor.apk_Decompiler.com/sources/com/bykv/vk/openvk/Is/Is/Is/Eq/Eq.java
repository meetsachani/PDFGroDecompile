package com.bykv.vk.openvk.Is.Is.Is.Eq;

import java.io.Serializable;
import java.util.HashMap;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONObject;

public class Eq implements Serializable {
    private int Bm;
    private String Da;
    private int DaZ = 0;
    private boolean Dv;
    public final HashMap<String, Object> EM = new HashMap<>();
    public int Eq;
    private int HO = 10000;
    private boolean ID;
    protected float Is = -1.0f;
    private int PLq = 0;
    private int SSI;
    private boolean VH;
    private int Xfp = 10000;
    private String YWK;
    private Wja3o2vx62 bTR;
    private int eAq = 0;
    public int eV = 1;
    private int feP = 0;
    private JSONObject hi = new JSONObject();
    private int iEF = 10000;
    private int nO = 204800;
    private Wja3o2vx62 rJU;
    private int sWS;
    private long uQ;
    public String vDE;
    private String vZ;
    private int ySz = 0;

    public Eq(String str, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622, int i, int i2) {
        this.Da = str;
        this.rJU = wja3o2vx62;
        this.bTR = wja3o2vx622;
        this.ySz = i;
        this.feP = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r3.bTR;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Bm() {
        /*
            r3 = this;
            int r0 = r3.feP
            r1 = 1
            if (r0 != r1) goto L_0x0020
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r0 = r3.bTR
            if (r0 == 0) goto L_0x0020
            java.lang.String r0 = r0.OooO()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0020
            int r0 = oOOO0O0O.o0O0OOO0.HISPj7KHQ7.SJowARcXwM()
            r2 = 2
            if (r0 != r2) goto L_0x001b
            goto L_0x0021
        L_0x001b:
            int r0 = r3.ySz
            if (r0 != r1) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.Is.Is.Is.Eq.Eq.Bm():boolean");
    }

    public int Da() {
        return this.Bm;
    }

    public boolean DaZ() {
        return this.VH;
    }

    public int Dv() {
        return this.HO;
    }

    public int EM() {
        return this.hi.optInt("pitaya_cache_size", 0);
    }

    public JSONObject Eq() {
        return this.hi;
    }

    public int HO() {
        return this.DaZ;
    }

    public int ID() {
        return this.ySz;
    }

    public void Is(int i) {
        this.SSI = i;
    }

    public boolean PLq() {
        return this.ID;
    }

    public int VH() {
        return this.sWS;
    }

    public Wja3o2vx62 Xfp() {
        return this.bTR;
    }

    public String YWK() {
        if (Bm()) {
            return this.bTR.OooO();
        }
        Wja3o2vx62 wja3o2vx62 = this.rJU;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.OooO();
        }
        return null;
    }

    public boolean bTR() {
        return this.Dv;
    }

    public long eAq() {
        if (Bm()) {
            return this.bTR.OooOOO();
        }
        Wja3o2vx62 wja3o2vx62 = this.rJU;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.OooOOO();
        }
        return 0;
    }

    public String eV() {
        return this.Da;
    }

    public int feP() {
        return this.Xfp;
    }

    public Wja3o2vx62 iEF() {
        return this.rJU;
    }

    public long nO() {
        return this.uQ;
    }

    public int rJU() {
        if (Bm()) {
            return this.bTR.OooOo0o();
        }
        Wja3o2vx62 wja3o2vx62 = this.rJU;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.OooOo0o();
        }
        return 0;
    }

    public float sWS() {
        float f = this.Is;
        if (f != -1.0f) {
            return f;
        }
        if (Bm()) {
            return this.bTR.Wja3o2vx62();
        }
        Wja3o2vx62 wja3o2vx62 = this.rJU;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.Wja3o2vx62();
        }
        return -1.0f;
    }

    public String uQ() {
        if (Bm()) {
            return this.bTR.HISPj7KHQ7();
        }
        Wja3o2vx62 wja3o2vx62 = this.rJU;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.HISPj7KHQ7();
        }
        return null;
    }

    public boolean vDE() {
        return this.SSI == 2;
    }

    public boolean vZ() {
        if (Bm()) {
            return this.bTR.OooOOo0();
        }
        Wja3o2vx62 wja3o2vx62 = this.rJU;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.OooOOo0();
        }
        return true;
    }

    public int ySz() {
        return this.iEF;
    }

    public void Da(int i) {
        this.DaZ = i;
    }

    public void EM(String str) {
        this.vDE = str;
    }

    public void Eq(int i) {
        this.sWS = i;
    }

    public boolean Is() {
        int i = this.SSI;
        return i == 1 || i == 2;
    }

    public void bTR(int i) {
        this.Xfp = i;
    }

    public synchronized Object eV(String str) {
        return this.EM.get(str);
    }

    public void vDE(String str) {
        this.vZ = str;
    }

    public void EM(int i) {
        this.Eq = i;
    }

    public void Eq(String str) {
        this.YWK = str;
    }

    public void Is(String str) {
        this.Da = str;
    }

    public void eV(int i) {
        this.HO = i;
    }

    public void vDE(int i) {
        this.Bm = i;
    }

    public void Is(long j) {
        this.uQ = j;
    }

    public void vDE(boolean z) {
        this.VH = z;
    }

    public void Is(boolean z) {
        this.ID = z;
    }

    public void rJU(int i) {
        this.iEF = i;
    }

    public synchronized void Is(String str, Object obj) {
        this.EM.put(str, obj);
    }
}
