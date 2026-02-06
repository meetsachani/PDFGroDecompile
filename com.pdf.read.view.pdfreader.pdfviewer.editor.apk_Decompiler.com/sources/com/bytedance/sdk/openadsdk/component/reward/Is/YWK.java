package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.component.reward.Eq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Is;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.google.logging.type.LogSeverity;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public class YWK {
    private boolean Bm;
    private final feP Da;
    private int DaZ = 0;
    /* access modifiers changed from: private */
    public String Dv;
    final boolean EM;
    boolean Eq;
    /* access modifiers changed from: private */
    public final Is HO;
    private long ID;
    protected boolean Is = false;
    private long PLq;
    private float SSI = 1.0f;
    private FrameLayout VH;
    private boolean Xfp = false;
    /* access modifiers changed from: private */
    public int YWK = -1;
    private bTR aW;
    private final Activity bTR;
    private long eAq;
    protected boolean eV = false;
    private boolean feP;
    private boolean hi = false;
    private boolean iEF;
    private final String nO;
    C3788BsUTWEAMAI rJU;
    private long sWS = -1;
    private long uQ;
    boolean vDE = false;
    private boolean vZ;
    private HashSet<String> ySz;
    private Is.C0079Is zN;

    public YWK(Is is) {
        this.HO = is;
        this.bTR = is.Vf;
        this.Da = is.vDE;
        this.EM = is.EM;
        this.nO = is.eV;
        this.ySz = new HashSet<>();
    }

    private void UYW() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null && bsUTWEAMAI.PLq() != null) {
            this.PLq = this.rJU.rJU();
            if (this.rJU.PLq().Eq() || !this.rJU.PLq().vDE()) {
                this.rJU.vDE();
                this.rJU.EM();
                this.Is = true;
            }
        }
    }

    public View Ayh() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI instanceof Is) {
            return (View) ((Is) bsUTWEAMAI).Ayh();
        }
        return null;
    }

    public long Bm() {
        return this.PLq;
    }

    public C3816HISPj7KHQ7 Da() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI instanceof Eq ? ((Eq) bsUTWEAMAI).uQ() : bsUTWEAMAI.eAq();
        }
        return null;
    }

    public long DaZ() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI == null) {
            return 0;
        }
        return this.rJU.bTR() + bsUTWEAMAI.VH();
    }

    public void Dv() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.eV();
        }
    }

    public boolean EM() {
        int i;
        return this.hi ? this.Xfp && this.DaZ == 1 : this.Xfp && ((i = this.DaZ) == 2 || i == 1);
    }

    public long HO() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.VH();
        }
        return 0;
    }

    public void ID() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.EM();
            this.rJU = null;
        }
    }

    public void JB() {
        try {
            if (rJU()) {
                this.eV = true;
                feP();
            }
        } catch (Exception e) {
            ySz.Eq("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public void Ki() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI instanceof Is) {
            ((Is) bsUTWEAMAI).Ki();
        }
    }

    public boolean OD() {
        return this.vZ;
    }

    public boolean PLq() {
        return this.Is;
    }

    public long SSI() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.VH();
        }
        return 0;
    }

    public void Tf() {
        this.Xfp = false;
        ID();
    }

    public boolean VH() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        return (bsUTWEAMAI == null || bsUTWEAMAI.PLq() == null || !this.rJU.PLq().bTR()) ? false : true;
    }

    public void Vf() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI instanceof Is) {
            ((Is) bsUTWEAMAI).Vf();
        }
    }

    public int Xfp() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.Da();
        }
        return 0;
    }

    public long YWK() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.bTR();
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public double Zgl() {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r5.Da
            com.bytedance.sdk.openadsdk.core.model.Dv r0 = r0.ID()
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r5.Da
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.EM((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 == 0) goto L_0x0016
            if (r0 == 0) goto L_0x0016
            long r0 = r0.vDE()
        L_0x0014:
            double r0 = (double) r0
            goto L_0x003b
        L_0x0016:
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r5.Da
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.eV((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 == 0) goto L_0x0025
            if (r0 == 0) goto L_0x0025
            long r0 = r0.EM()
            goto L_0x0014
        L_0x0025:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r5.Da
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r0 = r0.Zs()
            if (r0 == 0) goto L_0x0039
            double r1 = r0.OooOo00()
            int r0 = r0.OooO0O0()
            double r3 = (double) r0
            double r0 = r1 * r3
            goto L_0x003b
        L_0x0039:
            r0 = 0
        L_0x003b:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r5.HO
            com.bytedance.sdk.openadsdk.component.reward.PLq r2 = r2.sY
            if (r2 == 0) goto L_0x0045
            long r3 = (long) r0
            r2.Is(r3)
        L_0x0045:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.YWK.Zgl():double");
    }

    public boolean aW() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        return bsUTWEAMAI != null && bsUTWEAMAI.PLq() == null;
    }

    public boolean bTR() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        return bsUTWEAMAI != null && bsUTWEAMAI.vZ();
    }

    public boolean by() {
        return this.Eq;
    }

    public long eAq() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        return bsUTWEAMAI != null ? bsUTWEAMAI.rJU() : this.PLq;
    }

    public bTR eV() {
        return this.aW;
    }

    public void feP() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.vDE();
        }
    }

    public boolean hi() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            if (bsUTWEAMAI.PLq() != null) {
                eyd3OXAZgV PLq2 = this.rJU.PLq();
                if (PLq2.bTR() || PLq2.Da()) {
                    C3788BsUTWEAMAI bsUTWEAMAI2 = this.rJU;
                    if (bsUTWEAMAI2 instanceof Is) {
                        ((Is) bsUTWEAMAI2).sp();
                    }
                    return true;
                }
            } else if (PLq()) {
                Is(false);
                C3788BsUTWEAMAI bsUTWEAMAI3 = this.rJU;
                if (bsUTWEAMAI3 instanceof Is) {
                    ((Is) bsUTWEAMAI3).sp();
                }
                return true;
            }
        }
        return false;
    }

    public int iEF() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.nO();
        }
        return 0;
    }

    public boolean jT() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI == null || bsUTWEAMAI.PLq() == null) {
            return false;
        }
        return this.rJU.PLq().Is();
    }

    public boolean nO() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        return bsUTWEAMAI != null && bsUTWEAMAI.Bm();
    }

    public void oGK() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Is();
        }
    }

    public void qE() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null && bsUTWEAMAI.PLq() != null) {
            this.PLq = this.rJU.rJU();
            Dv();
            Is(true);
            this.vZ = true;
        }
    }

    public boolean rJU() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        return (bsUTWEAMAI == null || bsUTWEAMAI.PLq() == null || !this.rJU.PLq().rJU()) ? false : true;
    }

    public void sWS() {
        try {
            if (rJU()) {
                this.rJU.vDE();
            }
        } catch (Throwable th) {
            ySz.Eq(OooOOO0.OooO0o0(th, new StringBuilder("RewardFullVideoPlayerManager onPause throw Exception :")), new Object[0]);
        }
    }

    public void sp() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI instanceof Is) {
            ((Is) bsUTWEAMAI).Zgl();
        }
    }

    public eyd3OXAZgV uQ() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.PLq();
        }
        return null;
    }

    public void vW() {
        int i = this.DaZ;
        if (i == 1 || i == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                Is(jSONObject);
            } catch (Throwable th) {
                ySz.Is("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public long vZ() {
        return this.eAq;
    }

    public void ySz() {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Eq();
        }
    }

    public boolean zN() {
        return this.rJU != null;
    }

    public boolean Eq() {
        return this.Xfp;
    }

    public long Is() {
        return this.sWS;
    }

    public long vDE() {
        return this.uQ;
    }

    private void vDE(long j, long j2) {
        int abs = (int) Math.abs(((long) this.YWK) - j);
        int i = this.YWK;
        if (i >= 0 && abs <= 500 && ((long) i) <= j2 && abs < 500 && !this.ySz.contains(this.Dv)) {
            if (((long) this.YWK) > j) {
                Bm.Eq().postDelayed(new Runnable() {
                    public void run() {
                        YWK.this.JB();
                        YWK.this.HO.SSI.Is(YWK.this.YWK, YWK.this.Dv);
                    }
                }, (long) abs);
            } else {
                JB();
                this.HO.SSI.Is(this.YWK, this.Dv);
            }
            this.ySz.add(this.Dv);
        }
    }

    public void Eq(boolean z) {
        this.Eq = z;
    }

    public void Is(long j) {
        this.sWS = j;
    }

    public void EM(boolean z) {
        this.iEF = z;
        if (this.rJU instanceof Is) {
            if (z) {
                ((Is) this.rJU).vDE(this.Da.Zs().OooO0O0());
                return;
            }
            this.Da.Zs().OooOOoo(1);
            ((Is) this.rJU).vDE(1);
        }
    }

    public void Is(FrameLayout frameLayout, bTR btr) {
        if (!this.feP) {
            this.feP = true;
            this.VH = frameLayout;
            if (this.Da.CJq() != null) {
                this.DaZ = this.Da.CJq().vDE();
                this.SSI = this.Da.CJq().Is();
            }
            this.aW = btr;
            if (feP.eV(this.Da)) {
                this.hi = true;
                this.rJU = new Is(this.bTR, this.VH, this.Da, btr);
                EM(this.iEF);
                Is.C0079Is is = this.zN;
                if (is != null) {
                    ((Is) this.rJU).Is(is);
                    return;
                }
                return;
            }
            this.hi = false;
            Eq eq = new Eq(this.Da, btr);
            this.rJU = eq;
            Is.C0079Is is2 = this.zN;
            if (is2 != null) {
                eq.Is(is2);
            }
        }
    }

    public void vDE(long j) {
        this.PLq = j;
    }

    public void vDE(boolean z) {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.vDE();
            this.Bm = z;
        }
    }

    public void vDE(vDE vde) {
        if (hi() && vde != null) {
            vde.Is(Bm(), true);
        }
    }

    public void Is(bTR btr) {
        this.aW = btr;
    }

    public void Is(long j, long j2) {
        this.eAq = j;
        vDE(j, j2);
    }

    public void Is(int i, String str) {
        this.YWK = i;
        this.Dv = str;
    }

    public void Is(boolean z) {
        this.Is = z;
    }

    public void Is(int i, int i2) {
        if (this.rJU != null) {
            sWS.Is is = new sWS.Is();
            is.Eq(YWK());
            is.EM(DaZ());
            is.vDE(eAq());
            is.Is(i);
            is.vDE(i2);
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.EM(this.rJU.eAq(), is);
        }
    }

    public void Is(C3794eyd3OXAZgV eyd3oxazgv) {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Is(eyd3oxazgv);
        }
    }

    public void Is(boolean z, String str) {
        C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Is(z, str);
        }
    }

    public void Is(String str, boolean z) {
        if (this.rJU != null) {
            long eAq2 = eAq();
            if (this.Da.qE()) {
                eAq2 = this.HO.Eq();
            }
            long j = eAq2;
            JSONObject Is2 = sp.Is(this.Da, this.rJU.bTR(), this.rJU.PLq());
            try {
                Is2.put("auto_click", z);
                if (!z) {
                    Is is = this.HO;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(Is2, is.EM ? is.vDE.IU() : is.vDE.TWC(), (int) j);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.EM.Eq.Is(this.Da, this.nO, str, j, iEF(), Is2, this.aW);
            DaZ();
            iEF();
        }
        Vf();
    }

    public boolean Is(long j, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde) {
        boolean z2;
        boolean z3 = false;
        if (!zN()) {
            return false;
        }
        if (ID.EM(this.HO.vDE) || ID.eV(this.HO.vDE)) {
            return true;
        }
        if (!z || !aW()) {
            Is(vde);
        }
        try {
            z2 = Is(j, this.HO.sO);
            try {
                this.vZ = false;
            } catch (Exception e) {
                e = e;
                z3 = z2;
            }
        } catch (Exception e2) {
            e = e2;
            Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
            z2 = z3;
            this.HO.zN.Is(map);
            return z2;
        }
        if (z2 && !z) {
            this.HO.zN.Is(map);
        }
        return z2;
    }

    public void Is(com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde) {
        if (!this.HO.nO.get()) {
            Is is = this.HO;
            if (is.vNj && !SSI.Eq(is.vDE)) {
                if ((feP.eV(this.HO.vDE) || uQ.EM().eAq(String.valueOf(this.HO.rJU)) != 1 || !this.HO.SSI.EM()) && !ID.EM(this.HO.vDE) && !ID.eV(this.HO.vDE) && !this.eV && vde.rJU()) {
                    this.HO.qE.removeMessages(LogSeverity.NOTICE_VALUE);
                    Message obtain = Message.obtain();
                    obtain.what = LogSeverity.NOTICE_VALUE;
                    this.HO.qE.sendMessageDelayed(obtain, 5000);
                }
            }
        }
    }

    public boolean Is(JSONObject jSONObject) {
        int i;
        if (this.rJU == null || jSONObject == null || !((i = this.DaZ) == 1 || i == 2)) {
            this.Xfp = false;
            return false;
        }
        int optInt = jSONObject.optInt("switch", 0);
        float optDouble = (float) jSONObject.optDouble("speed", 0.0d);
        this.SSI = optDouble;
        if (optDouble <= 0.0f && this.HO.vDE.CJq() != null) {
            this.SSI = this.HO.vDE.CJq().Is();
        }
        if (optInt == 0) {
            this.SSI = 1.0f;
            if (this.Xfp) {
                long currentTimeMillis = (System.currentTimeMillis() - this.ID) + this.uQ;
                this.uQ = currentTimeMillis;
                C3788BsUTWEAMAI bsUTWEAMAI = this.rJU;
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.Is(currentTimeMillis);
                }
                vDE vde = this.HO.Ki;
                if (vde != null) {
                    vde.EM(false);
                }
            }
        } else if (optInt == 1 && !this.Xfp) {
            this.ID = System.currentTimeMillis();
            vDE vde2 = this.HO.Ki;
            if (vde2 != null) {
                vde2.EM(true);
            }
        }
        this.Xfp = optInt == 1;
        if (this.DaZ == 1) {
            return true;
        }
        C3788BsUTWEAMAI bsUTWEAMAI2 = this.rJU;
        if (bsUTWEAMAI2 == null) {
            return false;
        }
        return bsUTWEAMAI2.Is(this.SSI);
    }

    private boolean Is(long j, boolean z) {
        if (this.rJU == null || this.Da.Zs() == null) {
            return false;
        }
        String eyd3OXAZgV = ((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Da.sEn())).eyd3OXAZgV();
        File file = new File(eyd3OXAZgV, this.Da.Zs().HISPj7KHQ7());
        if (file.exists() && file.length() > 0) {
            this.vDE = true;
        }
        com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(eyd3OXAZgV, this.Da);
        Is2.vDE(this.Da.GVh());
        Is2.vDE(this.VH.getWidth());
        Is2.Eq(this.VH.getHeight());
        Is2.Eq(this.Da.TO());
        Is2.Is(j);
        Is2.Is(z);
        return this.rJU.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
    }

    public void Is(vDE vde) {
        try {
            this.eV = false;
            if (PLq()) {
                UYW();
                vDE(vde);
            } else if (VH()) {
                ySz();
            }
        } catch (Throwable th) {
            ySz.Eq("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void Is(boolean z, vDE vde, boolean z2) {
        if (this.Bm || (z2 && !z && !this.eV)) {
            if (VH()) {
                ySz();
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            } else {
                UYW();
                vDE(vde);
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
            }
            this.Bm = false;
        }
    }

    public void Is(Is.C0079Is is) {
        this.zN = is;
    }
}
