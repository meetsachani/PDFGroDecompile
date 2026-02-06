package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Bm.PLq;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.VH;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONObject;

public class VH extends Eq {
    private eV Bm;
    private PLq Da;
    private Da PLq;
    private Eq VH;
    private int YWK;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.component.reward.top.Eq bTR;
    private vDE.C0069vDE eAq;
    public Bm eV;
    private Eq nO;
    private final List<Da> rJU = new ArrayList();
    private Da sWS;
    private int vZ;

    public VH(Activity activity, feP fep, vDE vde) {
        super(activity, fep, vde);
        Eq eq = new Eq(activity);
        this.VH = eq;
        if (Build.VERSION.SDK_INT >= 35) {
            eq.setFitsSystemWindows(true);
        }
        activity.setContentView(this.VH);
    }

    private void feP() {
        this.eV = com.bytedance.sdk.openadsdk.utils.VH.Is(this.Is, new VH.Is() {
            public View Is() {
                if (VH.this.bTR != null) {
                    return VH.this.bTR.getCloseButton();
                }
                return null;
            }

            public void vDE() {
                if (VH.this.bTR != null) {
                    VH.this.bTR.setSkipInvisiable();
                }
            }
        });
    }

    private int vDE(int i, boolean z) {
        List<feP> list;
        feP fep;
        int i2;
        boolean z2;
        int i3;
        feP fep2;
        List<feP> Mu = this.vDE.Mu();
        if (Mu.isEmpty()) {
            return i;
        }
        int size = Mu.size();
        this.vZ = size;
        int i4 = i;
        int i5 = 0;
        while (i5 < size) {
            boolean z3 = i5 == size + -1;
            feP fep3 = Mu.get(i5);
            if (!SSI.vDE(fep3)) {
                list = Mu;
                z2 = z3;
                i3 = i5;
                fep = fep3;
                this.rJU.add(Is(this.EM, fep, i4, i3, z2));
                i2 = i4 + 1;
            } else if (SSI.Eq(fep3)) {
                List<Da> list2 = this.rJU;
                eV eVVar = r4;
                eV eVVar2 = new eV(this.EM, fep3, i4, i5, true, z3, false);
                list2.add(eVVar);
                z2 = z3;
                i2 = i4 + 1;
                list = Mu;
                i3 = i5;
                fep = fep3;
            } else {
                this.rJU.add(Is(this.EM, fep3, i4, i5, z3));
                z2 = z3;
                list = Mu;
                i3 = i5;
                this.rJU.add(new eV(this.EM, fep3, i4 + 1, i5, true, z3, false));
                i2 = i4 + 2;
                fep = fep3;
            }
            if (z) {
                boolean Is = this.EM.Is(fep);
                if (z2) {
                    if (!this.EM.Is() || !Is || SSI.vDE(fep)) {
                        fep2 = fep;
                    } else {
                        fep2 = fep;
                        this.rJU.add(new eV(this.EM, fep, i2, i3, false, z2, false));
                        i2++;
                    }
                    if (!TextUtils.isEmpty(this.vDE.eV())) {
                        eV eVVar3 = new eV(this.EM, fep2, i2, i3, false, z2, true);
                        this.Bm = eVVar3;
                        this.rJU.add(eVVar3);
                        i4 = i2 + 1;
                        i5 = i3 + 1;
                        Mu = list;
                    }
                } else if (this.EM.vDE() && Is) {
                    this.rJU.add(new eV(this.EM, fep, i2, i3, false, z2, false));
                    i4 = i2 + 1;
                    i5 = i3 + 1;
                    Mu = list;
                }
            }
            i4 = i2;
            i5 = i3 + 1;
            Mu = list;
        }
        return i4;
    }

    private void ySz() {
        boolean vZ2 = vZ.eC().vZ(String.valueOf(this.vDE.aqf()));
        int i = 0;
        if (this.EM.Eq()) {
            i = vDE(0, vZ2);
        }
        if (this.rJU.isEmpty() && !SSI.Eq(this.vDE)) {
            int i2 = i + 1;
            this.rJU.add(Is(this.EM, this.vDE, i, i2, true));
            i = i2;
        }
        Is(i, vZ2);
    }

    public Da Bm() {
        Da da = this.sWS;
        if (da == null) {
            return null;
        }
        int i = da.PLq;
        while (true) {
            i++;
            if (i >= this.rJU.size()) {
                return null;
            }
            Da da2 = this.rJU.get(i);
            if (da2 instanceof Is) {
                return da2;
            }
            if ((da2 instanceof eV) && SSI.Eq(da2.VH) && da2.uQ) {
                return da2;
            }
        }
    }

    public void Da() {
        super.Da();
        Da da = this.sWS;
        if (da != null) {
            da.EM();
        }
    }

    public int Dv() {
        Da da = this.sWS;
        if (da != null) {
            return da.PLq;
        }
        return -1;
    }

    public void EM() {
        super.EM();
        Da da = this.sWS;
        if (da != null) {
            da.qE();
        }
        int Dv = Dv();
        for (Da next : this.rJU) {
            if (next.PLq >= Dv) {
                next.ySz();
            }
        }
        vDE.C0069vDE vde = this.eAq;
        if (vde != null) {
            vde.Eq();
        }
        Bm bm = this.eV;
        if (bm != null) {
            bm.Eq();
        }
        Da da2 = this.sWS;
        if (da2 != null && !da2.Xfp() && !this.vDE.ij()) {
            com.bytedance.sdk.openadsdk.core.Bm.vDE().post(new vDE.Eq(this.vDE));
        }
        this.sWS = null;
    }

    public void Eq() {
        super.Eq();
        Da da = this.sWS;
        if (da != null) {
            da.vZ();
        }
        vDE.C0069vDE vde = this.eAq;
        if (vde != null) {
            vde.Is(-1);
        }
        Bm bm = this.eV;
        if (bm != null) {
            bm.vDE();
        }
    }

    public int PLq() {
        return this.YWK;
    }

    public int VH() {
        vDE.C0069vDE vde = this.eAq;
        if (vde != null) {
            return vde.Is();
        }
        return 0;
    }

    public List<feP> YWK() {
        return this.vDE.Mu();
    }

    public void bTR() {
        super.bTR();
        Da da = this.sWS;
        if (da != null) {
            da.eAq();
        }
    }

    public Da eAq() {
        return this.sWS;
    }

    public boolean eV() {
        if (this.rJU.isEmpty()) {
            return false;
        }
        Da da = (Da) C3038OoooO.OooO00o(1, this.rJU);
        return (da instanceof eV) && ((eV) da).Is;
    }

    public void nO() {
        super.nO();
        Da da = this.sWS;
        if (da != null) {
            da.HO();
        }
    }

    public eV sWS() {
        eV eVVar = this.Bm;
        if (eVVar != null) {
            return eVVar;
        }
        Da da = this.sWS;
        int i = da != null ? da.PLq : -1;
        int size = this.rJU.size() - 1;
        while (true) {
            if (size <= i) {
                break;
            }
            Da da2 = this.rJU.get(size);
            if (da2 instanceof eV) {
                eV eVVar2 = (eV) da2;
                if (eVVar2.Is) {
                    this.Bm = eVVar2;
                    break;
                }
            }
            size--;
        }
        return this.Bm;
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.Eq vZ() {
        return this.bTR;
    }

    public void Is() {
        super.Is();
        ySz();
    }

    private static Da Is(vDE vde, feP fep, int i, int i2, boolean z) {
        boolean hD = fep.hD();
        AdSlot yy = fep.yy();
        if (yy != null) {
            hD = yy.getDurationSlotType() == 7;
        }
        if (hD) {
            return new bTR(vde, fep, i, i2, z);
        }
        return new rJU(vde, fep, i, i2, z);
    }

    private void Is(int i, boolean z) {
        if (sWS() == null && this.EM.Eq()) {
            feP();
        }
    }

    public void Is(Bundle bundle) {
        super.Is(bundle);
        Eq eq = new Eq(this.Is);
        this.nO = eq;
        this.VH.addView(eq, new FrameLayout.LayoutParams(-1, -1));
        this.Da = new PLq(this.Is);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Ayh.vDE((Context) this.Is, 2.0f));
        layoutParams.gravity = 80;
        this.VH.addView(this.Da, layoutParams);
        Da da = new Da(this.Is);
        this.PLq = da;
        da.setTextColor(-1);
        this.PLq.setTextSize(15.0f);
        this.PLq.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = Ayh.vDE((Context) this.Is, 60.0f);
        layoutParams2.rightMargin = Ayh.vDE((Context) this.Is, 16.0f);
        layoutParams2.gravity = 8388661;
        this.VH.addView(this.PLq, layoutParams2);
        com.bytedance.sdk.openadsdk.component.reward.top.Eq eq2 = new com.bytedance.sdk.openadsdk.component.reward.top.Eq(this.Is);
        this.bTR = eq2;
        this.VH.addView(eq2, new FrameLayout.LayoutParams(-1, -2));
        this.bTR.Is(this.vDE);
        this.bTR.setShowDislike(true);
        Is((Da) null, (Da) null, new vDE.eV(1, (Is) null));
    }

    private void vDE(Da da, Da da2, vDE.eV eVVar) {
        int i;
        int Is;
        if (this.eAq == null) {
            if (da2 instanceof rJU) {
                this.eAq = new vDE.Is(this.EM, this.vDE, this.bTR);
            } else {
                this.eAq = new vDE.EM(this.EM, this.vDE, this.bTR);
            }
        }
        this.eAq.vDE();
        int i2 = 0;
        for (int i3 = da2.PLq; i3 < this.rJU.size(); i3++) {
            Da da3 = this.rJU.get(i3);
            boolean z = da3.uQ;
            if (da3.Ayh() && !z) {
                break;
            }
            if (da3 instanceof Is) {
                Wja3o2vx62 Zs = da3.VH.Zs();
                if (Zs != null) {
                    i2 = (int) (Zs.OooOo00() + ((double) i2));
                } else {
                    i2 = (int) (((long) i2) + 10);
                }
            } else if (da3 instanceof eV) {
                if (z) {
                    Is = SSI.hi(da3.VH) + SSI.iEF(da3.VH);
                } else if (this.EM.vDE()) {
                    Is = da3.VH.Gep().Is();
                }
                i2 += Is;
            }
        }
        this.eAq.Is(i2, da2.VH);
        if (da2 instanceof eV) {
            if (da2.Ayh() && !da2.uQ) {
                vDE(da);
            } else if (!da2.uQ) {
                this.eAq.Eq(da2.VH.Gep().Is());
            } else {
                this.eAq.Is(da2.VH, da2.ID);
            }
        }
        Bm bm = this.eV;
        if (bm != null && da == null) {
            bm.Is((long) (i2 * 1000));
        }
        if (da2 instanceof Is) {
            this.YWK++;
            Is(0.0f);
            this.PLq.setText(this.Is.getString(iEF.vDE(uQ.Is(), "tt_multiple_ad_indicator"), new Object[]{Integer.valueOf(da2.eAq + 1), Integer.valueOf(this.vZ)}));
            this.PLq.setVisibility(0);
            return;
        }
        if (da2.uQ && da2.eAq >= (i = this.YWK)) {
            this.YWK = i + 1;
        }
        this.PLq.setVisibility(8);
    }

    public void Is(Da da, Da da2, vDE.eV eVVar) {
        Da da3 = this.sWS;
        if ((da3 == null || da3 == da) && this.Is != null) {
            Dv();
            int i = 0;
            if (da2 == null) {
                Da da4 = this.sWS;
                int i2 = da4 != null ? da4.PLq + 1 : 0;
                if (i2 < this.rJU.size()) {
                    da2 = this.rJU.get(i2);
                }
                if (da2 == null) {
                    this.EM.EM();
                    return;
                }
            }
            Da da5 = this.sWS;
            if (da5 != null) {
                if (da5 != da2) {
                    da5.vZ();
                    this.sWS.EM();
                    com.bytedance.sdk.openadsdk.component.reward.view.VH Is = this.sWS.Is();
                    if (Is != null) {
                        this.nO.removeView(Is);
                    }
                    this.sWS.ySz();
                    this.sWS.vZ = false;
                    if (this.EM.vDE()) {
                        Da da6 = this.sWS;
                        if (da6 instanceof Is) {
                            int i3 = da6.PLq + 1;
                            Da da7 = i3 < this.rJU.size() ? this.rJU.get(i3) : null;
                            if ((da7 instanceof eV) && da7 != da2) {
                                com.bytedance.sdk.openadsdk.component.reward.view.VH Is2 = da7.Is();
                                if (!(Is2 == null || Is2.getParent() == null || !(Is2.getParent() instanceof ViewGroup))) {
                                    ((ViewGroup) Is2.getParent()).removeView(Is2);
                                }
                                da7.ySz();
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            da2.vZ = true;
            Da da8 = this.sWS;
            this.sWS = da2;
            vDE(da8, da2, eVVar);
            da2.vDE(this.Is, eVVar);
            com.bytedance.sdk.openadsdk.component.reward.view.VH Is3 = da2.Is();
            if (Is3 != null) {
                ViewParent parent = Is3.getParent();
                if (parent != null) {
                    if (parent == this.nO) {
                        Is3.setVisibility(0);
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(Is3);
                    }
                }
                if (Is3.getParent() == null) {
                    this.nO.addView(Is3, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            if (da8 != null) {
                i = da8.PLq;
            }
            while (i < this.rJU.size()) {
                this.rJU.get(i).Is(da8, this.sWS, eVVar);
                i++;
            }
            this.EM.vDE(this.sWS);
        }
    }

    private void vDE(Da da) {
        PLq pLq = this.Da;
        if (pLq != null) {
            Ayh.bTR((View) pLq);
            this.Da = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.Eq eq = this.bTR;
        if (eq != null) {
            Ayh.bTR((View) eq);
            Ayh.bTR(this.bTR.getITopLayout());
            this.bTR = null;
        }
        vDE.C0069vDE vde = this.eAq;
        if (vde != null) {
            vde.Eq();
        }
        if (da instanceof bTR) {
            ((bTR) da).sO();
        }
        Bm bm = this.eV;
        if (bm != null) {
            bm.Eq();
        }
    }

    public void vDE() {
        super.vDE();
        Da da = this.sWS;
        if (da != null) {
            da.Eq();
        }
        vDE.C0069vDE vde = this.eAq;
        if (vde != null) {
            vde.vDE(-1);
        }
        Bm bm = this.eV;
        if (bm != null) {
            bm.Is();
        }
    }

    public void Is(int i, int i2) {
        super.Is(i, i2);
        if (i >= 0) {
            if (TextUtils.isEmpty(this.Eq)) {
                this.PLq.setText(this.Is.getString(iEF.vDE(uQ.Is(), "tt_multiple_playable_wait_tips"), new Object[]{Integer.valueOf(i)}));
            } else {
                this.PLq.setText(String.format(this.Eq, new Object[]{Integer.valueOf(i)}));
            }
            this.PLq.setVisibility(0);
            return;
        }
        this.PLq.setVisibility(8);
    }

    public void vDE(Da da, int i) {
        vDE.C0069vDE vde = this.eAq;
        if (vde != null) {
            if (i == 2) {
                vde.Is(i);
                Bm bm = this.eV;
                if (bm != null) {
                    bm.vDE();
                }
            } else if (i == 1) {
                vde.vDE(i);
                Bm bm2 = this.eV;
                if (bm2 != null) {
                    bm2.Is();
                }
            } else if (i == 3 || i == 4) {
                try {
                    this.sWS.hi().iEF.vW();
                } catch (Throwable th) {
                    ySz.Eq("SeqSwitchLayoutManager", th);
                }
            }
        }
    }

    public void Is(float f) {
        PLq pLq = this.Da;
        if (pLq != null) {
            pLq.setProgress(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i == 0 && this.Da.getVisibility() == 0) {
                this.Da.setVisibility(4);
            } else if (i > 0 && this.Da.getVisibility() != 0) {
                this.Da.setVisibility(0);
            }
        }
    }

    public void Is(Da da, vDE.eV eVVar) {
        Da da2 = this.sWS;
        if (da2 == null || da2 == da) {
            if (da2 != null && (da2 instanceof Is)) {
                final long vZ2 = (da2.hi() == null || this.sWS.hi().iEF == null) ? 0 : this.sWS.hi().iEF.vZ();
                final int i = this.sWS.eAq + 1;
                long currentTimeMillis = System.currentTimeMillis();
                Da da3 = this.sWS;
                com.bytedance.sdk.openadsdk.EM.Eq.Is(currentTimeMillis, da3.VH, da3.b_(), "dislike_skip", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, vZ2);
                            JSONObject jSONObject2 = new JSONObject();
                            com.bytedance.sdk.openadsdk.EM.Eq.Is(i, jSONObject2);
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        return jSONObject;
                    }
                });
            }
            Da Bm2 = Bm();
            if (Bm2 == null) {
                Bm2 = sWS();
            }
            Is(this.sWS, Bm2, eVVar);
        }
    }

    public void Is(Da da, boolean z, boolean z2, boolean z3, int i) {
        eV sWS2;
        Da da2 = this.sWS;
        if ((da2 == null || da2 == da) && (sWS2 = sWS()) != null) {
            vDE.eV eVVar = new vDE.eV(i, da != null ? da.hi() : null);
            eVVar.Is.putBoolean("isSkip", z);
            eVVar.Is.putBoolean("force", z2);
            eVVar.Is.putBoolean("isFromLandingPage", z3);
            Is(this.sWS, sWS2, eVVar);
        }
    }

    public void Is(Is is, boolean z) {
        vDE.C0069vDE vde;
        super.Is(is, z);
        if (is != null && is == this.sWS && (vde = this.eAq) != null) {
            vde.vDE(z);
        }
    }

    public void Is(Da da) {
        vDE.C0069vDE vde;
        super.Is(da);
        if (da != null) {
            ySz.Is("SeqSwitchLayoutManager", "onPlayableLoadingDismiss [scene=]" + da + ",isActive=" + da.vZ);
            if (da.vZ && (vde = this.eAq) != null) {
                vde.eV();
            }
            Da Bm2 = Bm();
            if (Bm2 instanceof Is) {
                ((Is) Bm2).iEF();
            }
        }
    }

    public void Is(Da da, boolean z) {
        vDE.C0069vDE vde;
        super.Is(da, z);
        if (da != null) {
            ySz.Is("SeqSwitchLayoutManager", "setIsHappenInteraction [scene=]" + da + ",isActive=" + da.vZ + ",isHappenInteraction=" + z);
            if (da.vZ && (vde = this.eAq) != null) {
                vde.Is(z);
            }
        }
    }

    public void Is(View view) {
        super.Is(view);
        if (view.getParent() == null) {
            view.setVisibility(4);
            this.nO.addView(view, 0);
        }
    }

    public void Is(View view, boolean z) {
        super.Is(view, z);
        if (view.getParent() == null && this.nO != null) {
            view.setVisibility(4);
            int childCount = this.nO.getChildCount();
            if (z) {
                this.nO.addView(view, 0);
            } else {
                this.nO.addView(view, childCount - 1);
            }
        }
    }

    public boolean Is(Da da, int i) {
        return i == this.rJU.size() - 1 && this.rJU.get(i) != null && (this.rJU.get(i) instanceof eV);
    }

    public void Is(boolean z) {
        super.Is(z);
        Da da = this.sWS;
        if (da != null) {
            da.Eq(z);
        }
    }

    public void Is(Activity activity) {
        super.Is(activity);
        Da da = this.sWS;
        if (da != null) {
            da.Is(activity);
        }
    }
}
