package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.Is.PLq;
import com.bytedance.sdk.openadsdk.component.reward.vDE.bTR;
import com.bytedance.sdk.openadsdk.component.reward.vDE.rJU;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.vDE;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

public class eV extends Da implements zN.Is, vDE {
    private static String Da;
    private static String bTR;
    private static String eV;
    private static String feP;
    private static String rJU;
    private boolean DaZ;
    protected Is EM;
    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.vDE.vDE Eq;
    private Bundle HO;
    public boolean Is;
    private boolean SSI;
    private boolean Tf = true;
    private vDE.eV Xfp;
    /* access modifiers changed from: private */
    public long aW;
    /* access modifiers changed from: private */
    public int by;
    private String hi;
    private int iEF = 0;
    protected final zN vDE = new zN(Looper.getMainLooper(), this);
    /* access modifiers changed from: private */
    public JSONObject vW;
    private String zN;

    public eV(vDE vde, feP fep, int i, int i2, boolean z, boolean z2, boolean z3) {
        super(vde, fep, i, i2, z2);
        this.uQ = z;
        this.Bm = vde.vDE();
        this.Is = z3;
        Is(fep, this.HO);
    }

    private void JB() {
        if (!this.SSI) {
            this.SSI = true;
            if (!this.Is) {
                this.EM.Jx = this.nO.Dv();
            }
            this.EM.Ayh.Is(this.Eq);
            this.Eq.Is((com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) this, this.vDE);
            this.Eq.PLq();
        }
    }

    private void SFV() {
        final View nO = this.EM.sp.nO();
        if (nO != null) {
            AnonymousClass1 r1 = new View.OnClickListener() {
                public void onClick(View view) {
                    if (eV.this.EM.Tf.SSI()) {
                        boolean vZ = eV.this.EM.JB.vZ();
                        eV.this.EM.Tf.rJU(vZ);
                        eV.this.EM.sp.rJU(8);
                        View view2 = nO;
                        if (view2 instanceof EM) {
                            ((EM) view2).setImageResource(iEF.EM(eV.this.EM.oGK, "tt_close_btn"));
                        }
                        eV.this.EM.qE.sendEmptyMessageDelayed(600, 5000);
                        if (!feP.Eq(eV.this.EM.vDE)) {
                            return;
                        }
                        if (feP.Eq(eV.this.EM.vDE) && vZ) {
                            return;
                        }
                    }
                    eV.this.EM.Tf.hi();
                    eV.this.EM.JB.PLq();
                    eV.this.EM.zN.rJU();
                    if (!SSI.EM(eV.this.EM.vDE) || !eV.this.Is(true, true, (Runnable) null)) {
                        eV.this.oGK();
                    }
                }
            };
            nO.setOnClickListener(r1);
            nO.setTag(nO.getId(), r1);
        }
        this.EM.jT.Is((com.bytedance.sdk.openadsdk.component.reward.top.vDE) new com.bytedance.sdk.openadsdk.component.reward.top.vDE() {
            public void EM(View view) {
                Log.e("TTAD.EndCardScene", "onPlayableChangeNext: click");
                eV.this.Zc();
            }

            public void Eq(View view) {
                View view2 = nO;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void Is(View view) {
                eV eVVar = eV.this;
                if (eVVar.Is(SSI.Eq(eVVar.EM.vDE), false, (Runnable) null) || eV.this.sIi()) {
                    return;
                }
                if (SSI.eV(eV.this.EM.vDE)) {
                    if (SSI.nO(eV.this.EM.vDE)) {
                        eV.this.EM.DaZ.uQ();
                        return;
                    }
                    View view2 = nO;
                    if (view2 != null) {
                        view2.performClick();
                    } else {
                        eV.this.oGK();
                    }
                } else if (SSI.Da(eV.this.EM.vDE)) {
                    if (eV.this.EM.DaZ.Is()) {
                        eV.this.EM.DaZ.Is(5);
                    } else {
                        eV.this.EM.Tf.Da();
                    }
                } else if (SSI.uQ(eV.this.EM.vDE) || (ID.Is(eV.this.EM.vDE) && !eV.this.EM.YWK.get())) {
                    if (!SSI.Da(eV.this.EM.vDE) && eV.this.EM.DaZ.Is()) {
                        eV.this.EM.DaZ.Is(4);
                    }
                    eV.this.oGK();
                } else {
                    eV.this.oGK();
                }
            }

            public void vDE(View view) {
                eV.this.c_();
            }

            public void Is(View view, String str) {
                eV.this.Is(str);
            }
        });
    }

    private boolean UJ() {
        if (this.EM.nO.get() && this.EM.bTR) {
            return false;
        }
        if (this.VH.EM()) {
            return this.EM.nO.get();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void Zc() {
        try {
            int SSI2 = this.nO.SSI();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", Math.max(SSI2, 0));
            Eq.bTR(this.VH, this.EM.eV, jSONObject);
        } catch (Throwable unused) {
        }
        SSI();
    }

    private void jT() {
        if (!this.DaZ) {
            this.DaZ = true;
            if (SSI.bTR(this.EM.vDE) || com.bytedance.sdk.openadsdk.feP.Is.Is("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
                if (this.Bm) {
                    this.nO.Is((View) Is(), Ayh());
                } else {
                    this.nO.Is((View) Is());
                }
            }
            this.Eq.Is(this.ySz);
        }
    }

    private void lc() {
        try {
            JB();
        } catch (Throwable unused) {
            oGK();
        }
        jT();
    }

    /* access modifiers changed from: private */
    public void pM() {
        vDE.eV eVVar = new vDE.eV(7, this.EM);
        eVVar.EM = this.EM.sO;
        this.nO.vDE((Da) this, eVVar);
    }

    /* access modifiers changed from: private */
    public boolean sIi() {
        if ((!this.Bm && !this.uQ) || Ayh()) {
            return false;
        }
        try {
            Eq.Is(System.currentTimeMillis(), this.VH, this.EM.eV, "skip", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, eV.this.aW);
                        jSONObject.put("percent", eV.this.by);
                        if (eV.this.vW != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("scene_type", eV.this.EM.Is);
                            eV.this.vW.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("ad_extra_data", eV.this.vW);
                        }
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
        this.nO.Is(this, true, false, false, 4);
        return true;
    }

    public final void Bm() {
    }

    public String DaZ() {
        return this.EM.UYW;
    }

    public void Dv() {
        boolean z = true;
        boolean z2 = false;
        boolean z3 = (1.0f - (this.EM.DaZ.vDE() / ((float) this.EM.vDE.YC()))) * 100.0f >= ((float) uQ.EM().SSI(String.valueOf(this.EM.rJU)).rJU);
        int Is2 = uQ.EM().Is(String.valueOf(this.EM.rJU));
        if (Is2 == 0) {
            boolean rJU2 = this.EM.Tf.eAq().rJU();
            if (this.EM.DaZ.Eq()) {
                rJU2 = true;
            }
            if (!z3 || !rJU2) {
                z = false;
            }
            z2 = z;
        } else if (Is2 == 1) {
            z2 = z3;
        }
        if (z2) {
            sO();
        }
    }

    public void EM(boolean z) {
    }

    public void HO() {
        super.HO();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.iEF();
        }
    }

    public void ID() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.hi();
            this.EM.Zgl.vDE();
        }
    }

    public void Is(int i) {
    }

    public final void PLq() {
        if (this.nO != null) {
            this.EM.Zgl.Is(this.Xfp.Is.getBoolean("isSkip", false), this.Xfp.Is.getBoolean("force", false), this.Xfp.Is.getBoolean("isFromLandingPage", false), this.Eq, this.Xfp.vDE);
        }
    }

    public void SSI() {
        if (!Ayh()) {
            vDE.eV eVVar = new vDE.eV(8, this.EM);
            eVVar.EM = this.EM.sO;
            vDE vde = this.nO;
            if (vde != null) {
                vde.Is((Da) this, eVVar);
            }
        }
    }

    public final void VH() {
        OD();
    }

    public boolean Xfp() {
        Is is = this.EM;
        return is != null && is.iEF.by();
    }

    public final void YWK() {
        if (!this.EM.Bm.getAndSet(true) || SSI.uQ(this.EM.vDE)) {
            this.EM.zN.Is();
        }
    }

    public void Zgl() {
    }

    public List<feP> aW() {
        return this.nO.Xfp();
    }

    public boolean a_() {
        return this.EM.EM;
    }

    public void bTR() {
        ySz.Is("TTAD.EndCardScene", "onPlayableLoadingDismiss()---" + this.PLq + ",scene = " + this);
        vDE vde = this.nO;
        if (vde != null) {
            vde.Is((Da) this);
        }
    }

    public String b_() {
        return this.EM.eV;
    }

    public boolean by() {
        return this.EM.Tf.sp();
    }

    public void c_() {
        this.EM.vW.Is(this.Eq);
    }

    public boolean d_() {
        return this.EM.sO;
    }

    public final void eAq() {
        super.eAq();
        Is is = this.EM;
        if (is != null) {
            is.Tf.Tf();
            com.bytedance.sdk.openadsdk.utils.EM.Is(Ki(), this.EM.vDE);
        }
    }

    public void e_() {
        UYW();
    }

    public void f_() {
        EM(2);
    }

    public Is hi() {
        return this.EM;
    }

    public final View sWS() {
        return null;
    }

    public void uQ() {
        sO();
    }

    public void vW() {
        YWK();
    }

    public final void vZ() {
        super.vZ();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.ySz();
        }
    }

    public void ySz() {
        super.ySz();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.HO();
        }
    }

    public final void Eq() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde;
        super.Eq();
        if (this.EM != null && (vde = this.Eq) != null) {
            vde.uQ();
            this.EM.vNj = true;
            if (UJ()) {
                Is is = this.EM;
                is.jT.Is(is.vDE.BI());
            }
            this.EM.sp.sWS();
            this.EM.Tf.HO();
            this.EM.DaZ.vZ();
            if (this.Eq.vDE()) {
                this.EM.iEF.Is(this.Eq);
                this.EM.iEF.Is(false, this, this.iEF != 0);
            }
            this.iEF++;
            nO nOVar = this.EM.SSI;
            if (nOVar != null) {
                nOVar.bTR();
            }
            this.EM.hi.Is(this.vDE);
            this.Eq.Dv();
        }
    }

    public void Is(Bundle bundle) {
    }

    public final void rJU() {
        UYW();
        this.EM.vDE.od();
        this.EM.vDE.Eq(true);
        if (feP.eV(this.EM.vDE)) {
            Is is = this.EM;
            feP fep = is.vDE;
            Eq.vDE(fep, is.eV, fep.FlD());
        }
    }

    public void vDE(boolean z) {
        if (z && !this.EM.AE) {
            sO();
        }
    }

    public void EM() {
        super.EM();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.feP();
        }
    }

    public boolean Is(long j, boolean z) {
        return false;
    }

    public final void Is(Activity activity, Bundle bundle) {
        this.HO = bundle;
        super.Is(activity, bundle);
    }

    public final VH Is() {
        return this.EM.Ayh;
    }

    public void Is(Activity activity, vDE.eV eVVar) {
        vDE vde;
        Is is;
        this.Xfp = eVVar;
        Intent intent = activity.getIntent();
        this.zN = intent.getStringExtra("media_extra");
        this.hi = intent.getStringExtra("user_id");
        try {
            if (Da == null) {
                Da = iEF.Is(this.EM.oGK, "tt_reward_msg");
                eV = iEF.Is(this.EM.oGK, "tt_msgPlayable");
                bTR = iEF.Is(this.EM.oGK, "tt_negtiveBtnBtnText");
                feP = iEF.Is(this.EM.oGK, "tt_postiveBtnText");
                rJU = iEF.Is(this.EM.oGK, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            ySz.Eq("TTAD.EndCardScene", th.getMessage());
        }
        if (!(eVVar == null || (is = eVVar.Eq) == null)) {
            this.EM.vZ.set(is.vZ.get());
            Is is2 = this.EM;
            is2.Hnc = is.Hnc;
            is2.sO = is.sO;
            if ((this.Bm || this.uQ) && !Ayh()) {
                this.EM.eAq.set(is.eAq.get());
            }
            this.EM.Bm.set(is.Bm.get());
            this.EM.iEF.Is(is.iEF.eV());
            Is(this.EM, is);
        }
        if (this.Bm || this.uQ) {
            try {
                JB();
            } catch (Throwable unused) {
                oGK();
            }
        }
        Is is3 = this.EM;
        if (!(is3 == null || (vde = this.nO) == null)) {
            is3.sY = vde.Is;
        }
        jT();
        SFV();
        PLq();
    }

    public void Eq(boolean z) {
        PLq pLq;
        long j = this.Tf ? this.EM.Hnc : 0;
        Is is = this.EM;
        if (!(is == null || (pLq = is.zN) == null)) {
            pLq.vDE(z);
            this.EM.zN.Eq(z);
            if (z && j > 0) {
                this.EM.Hnc = j;
            }
        }
        Is is2 = this.EM;
        if (is2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = is2.fbV;
            if (vde instanceof rJU) {
                ((rJU) vde).vDE(z);
            }
        }
        if (z) {
            this.Tf = false;
        }
    }

    private void Is(Is is, Is is2) {
        if (this.Bm && !Ayh() && is != null && is2 != null) {
            try {
                this.aW = is2.iEF.vZ();
                if (this.VH.qE()) {
                    this.aW = is2.Eq();
                }
                this.by = is2.iEF.iEF();
                this.vW = sp.Is(this.VH, is2.iEF.YWK(), is2.iEF.uQ());
            } catch (Throwable unused) {
            }
        }
    }

    private void Is(feP fep, Bundle bundle) {
        Activity Ki = Ki();
        Is is = new Is(Ki, this.vDE, fep, this, 2);
        this.EM = is;
        is.yy = this.uQ;
        is.AE = this.nO.Eq();
        Is is2 = this.EM;
        is2.LD = this.Bm;
        is2.ZFE = this.nO.Is();
        if (!this.Is) {
            this.EM.Jx = this.nO.Dv();
        }
        Is is3 = this.EM;
        is3.Pal = this;
        is3.by = this.nO.uQ();
        com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(this.EM, Ki.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE Is2 = bTR.Is(this.EM);
        this.Eq = Is2;
        this.EM.fbV = Is2;
        Objects.toString(Is2);
    }

    public void Is(String str) {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (!(vde == null || vde.EM() == null)) {
            this.Eq.EM().Is(this.EM.sO);
        }
        Is is = this.EM;
        is.sO = !is.sO;
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.EM.sO);
        sb.append(" mLastVolume=");
        sb.append(this.EM.by.Is());
        Is is2 = this.EM;
        is2.iEF.Is(is2.sO, str);
        if (!SSI.ID(this.EM.vDE) || this.EM.nO.get()) {
            Is is3 = this.EM;
            is3.Tf.eV(is3.sO);
            feP fep = this.EM.vDE;
            if (!(fep == null || fep.LCB() == null || this.EM.vDE.LCB().Is() == null)) {
                Is is4 = this.EM;
                if (is4.iEF != null) {
                    if (is4.sO) {
                        is4.vDE.LCB().Is().Da(this.EM.iEF.eAq());
                    } else {
                        is4.vDE.LCB().Is().VH(this.EM.iEF.eAq());
                    }
                }
            }
            Is is5 = this.EM;
            is5.DaZ.rJU(is5.sO);
        }
    }

    public void Is(Activity activity) {
        super.Is(activity);
        Is is = this.EM;
        if (is != null) {
            is.hi.Is();
        }
    }

    public final void Is(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.Is(message);
        }
    }

    public void Is(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || this.nO == null || Ayh()) {
            return;
        }
        if (this.nO.ySz() != null || !Is(SSI.Eq(this.EM.vDE), false, (Runnable) new Runnable() {
            public void run() {
                eV.this.pM();
            }
        })) {
            pM();
        }
    }

    public void Is(boolean z) {
        vDE vde = this.nO;
        if (vde != null) {
            vde.Is((Da) this, z);
        }
    }

    public void Is(Da da, Da da2, vDE.eV eVVar) {
        Is is;
        super.Is(da, da2, eVVar);
        ySz.Is("TTAD.EndCardScene", "【onActiveSceneChanged】" + this.PLq + ",scene = " + this + ",newScene = " + da2 + ",oldScene = " + da + ",isPlayable = " + this.uQ);
        boolean z = true;
        if (this.PLq != da2.PLq + 1) {
            z = false;
        }
        if (!(da == null || (is = this.EM) == null)) {
            is.sO = eVVar.EM;
        }
        if (z) {
            ySz.Is("TTAD.EndCardScene", "preload index =" + this.PLq + ",new index =" + da2.PLq + ",isPlayableProxy = " + this.uQ);
            lc();
        }
        if (da == null && this.Is) {
            ySz.Is("TTAD.EndCardScene", "preload agg-endcard =" + this.PLq + ",new index =" + da2.PLq + ",isPlayableProxy = " + this.uQ);
            lc();
        }
    }

    /* access modifiers changed from: private */
    public boolean Is(final boolean z, boolean z2, final Runnable runnable) {
        if (!this.EM.EM || this.nO.VH().getBoolean("reward_verify", false) || this.nO.vZ()) {
            return false;
        }
        if (!z2 && this.nO.VH().getBoolean("user_has_give_up_reward", false)) {
            return false;
        }
        if (!uQ.EM().bTR(String.valueOf(this.EM.rJU))) {
            if (!z2) {
                return false;
            }
            if (runnable == null && z) {
                oGK();
                return true;
            }
        }
        this.EM.ySz.set(true);
        if (z) {
            this.EM.DaZ.Bm();
        }
        final com.bytedance.sdk.openadsdk.core.widget.vDE vde = new com.bytedance.sdk.openadsdk.core.widget.vDE(this.EM.Vf);
        this.Eq.vZ = vde;
        if (z) {
            vde.Is(eV).vDE(rJU).Eq(bTR);
        } else {
            vde.Is(Da).vDE(feP).Eq(bTR);
        }
        this.Eq.vZ.Is((vDE.Is) new vDE.Is() {
            public void Is() {
                if (z) {
                    eV.this.EM.DaZ.eV(1000);
                }
                vde.dismiss();
                eV.this.EM.ySz.set(false);
            }

            public void vDE() {
                vde.dismiss();
                eV.this.nO.VH().putBoolean("user_has_give_up_reward", true);
                eV.this.EM.ySz.set(false);
                eV.this.EM.DaZ.rJU(Integer.MAX_VALUE);
                Runnable runnable = runnable;
                if (runnable != null) {
                    runnable.run();
                } else if (!z) {
                    boolean unused = eV.this.sIi();
                } else if (!SSI.Da(eV.this.EM.vDE)) {
                    eV.this.EM.zN.rJU();
                    if (eV.this.EM.DaZ.Is()) {
                        eV.this.EM.DaZ.Is(4);
                    }
                    eV.this.oGK();
                } else if (eV.this.EM.DaZ.Is()) {
                    eV.this.EM.DaZ.Is(5);
                } else {
                    eV.this.EM.Tf.Da();
                    boolean unused2 = eV.this.sIi();
                }
            }
        }).show();
        return true;
    }
}
