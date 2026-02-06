package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.component.reward.Is.PLq;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.Is.eV;
import com.bytedance.sdk.openadsdk.component.reward.vDE.bTR;
import com.bytedance.sdk.openadsdk.component.reward.vDE.rJU;
import com.bytedance.sdk.openadsdk.component.reward.view.EM;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Is;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sWS;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public abstract class Is extends Da implements zN.Is, eV.Is, vDE {
    private Bundle Da;
    private long DaZ;
    protected int EM;
    protected com.bytedance.sdk.openadsdk.component.reward.Is.Is Eq;
    private boolean HO;
    protected final zN Is = new zN(Looper.getMainLooper(), this);
    /* access modifiers changed from: private */
    public long SSI;
    private int Xfp;
    /* access modifiers changed from: private */
    public int bTR;
    protected boolean eV;
    private int feP;
    private boolean hi;
    private boolean iEF;
    private final AtomicBoolean rJU;
    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vDE;
    private CountDownTimer zN;

    public Is(vDE vde, feP fep, int i, int i2, boolean z) {
        super(vde, fep, i, i2, z);
        boolean z2 = false;
        this.rJU = new AtomicBoolean(false);
        this.bTR = 1;
        this.feP = 0;
        this.HO = false;
        this.eV = false;
        this.Xfp = 0;
        this.hi = false;
        if (SSI.Eq(fep) && fep.AXT()) {
            z2 = true;
        }
        this.hi = z2;
        ySz.Is("TTAD.AdScene", "current scene is isOnlyPlayable -> " + this.hi);
        if (this.hi) {
            int YC = fep.YC() * 1000;
            this.Xfp = YC;
            this.SSI = (long) YC;
        }
    }

    private void SFV() {
        this.Eq.Ayh.Is(this.vDE);
        this.vDE.Is((vDE) this, this.Is);
        this.vDE.PLq();
    }

    private void UJ() {
        if (this.VH.EM() && !this.HO) {
            this.HO = true;
            Is().post(new Runnable() {
                public void run() {
                    float[] fArr;
                    if (Is.this.nO.HO()) {
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = Is.this.Eq;
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = Is.this.Eq;
                        fArr = new float[]{(float) Ayh.Eq(is.Vf, (float) is.Ayh.getWidth()), (float) Ayh.Eq(is2.Vf, (float) is2.Ayh.getHeight())};
                    } else {
                        Is is3 = Is.this;
                        fArr = is3.Eq.hi.Is(is3.bTR);
                    }
                    Is is4 = Is.this;
                    is4.Eq.aW.Is(fArr, is4, is4.vDE);
                }
            });
        }
    }

    private void Zc() {
        this.vDE.Is(this.ySz);
        this.EM = (int) this.Eq.iEF.Zgl();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is.AE) {
            Is((com.bytedance.sdk.openadsdk.core.vDE.vDE) is.zN.eV());
            Is(this.Eq.zN.EM());
        }
        eV();
        pM();
        if (this.Eq.vDE.LCB() != null && this.Eq.vDE.LCB().Is() != null) {
            this.Eq.vDE.LCB().Is().Is(0);
        }
    }

    private void pM() {
        if (this.VH.EM()) {
            return;
        }
        if (SSI.uQ(this.Eq.vDE)) {
            Is(false, vDE.C0065vDE.Eq);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.Is(this.Eq.sp.rJU());
            this.vDE.SSI();
        }
    }

    private boolean sIi() {
        if (this.Eq.nO.get() && this.Eq.bTR) {
            return false;
        }
        if (this.VH.EM()) {
            return this.Eq.nO.get();
        }
        return true;
    }

    public final void Bm() {
        this.Eq.iEF.sp();
    }

    public final void Da() {
        Message message = new Message();
        message.what = 400;
        if (this.VH.hD()) {
            Is(10000);
        }
        this.Is.sendMessageDelayed(message, 2000);
    }

    public String DaZ() {
        return this.Eq.UYW;
    }

    public void Dv() {
    }

    public void EM() {
        super.EM();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.feP();
        }
    }

    public void Eq() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde;
        super.Eq();
        if (this.Eq != null && (vde = this.vDE) != null) {
            vde.uQ();
            this.Eq.vNj = true;
            if (sIi()) {
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
                is.jT.Is(is.vDE.BI());
            }
            this.Eq.sp.sWS();
            this.Eq.Tf.HO();
            this.Eq.DaZ.vZ();
            if (this.vDE.vDE()) {
                this.Eq.iEF.Is(this.vDE);
                if (this.Eq.iEF.OD()) {
                    Is(this.Eq.iEF.Bm(), true);
                } else if (!this.Eq.iEF.bTR() || !this.nO.HO()) {
                    this.Eq.iEF.Is(false, this, this.feP != 0);
                } else {
                    sp();
                }
            }
            this.feP++;
            UJ();
            nO nOVar = this.Eq.SSI;
            if (nOVar != null) {
                nOVar.bTR();
            }
            this.Eq.hi.Is(this.Is);
            if (this.nO.HO()) {
                this.Eq.SSI.Is(0, false);
            }
            this.vDE.Dv();
            long currentTimeMillis = System.currentTimeMillis();
            if (this.hi) {
                long j = this.DaZ;
                if (j == 0 || currentTimeMillis - j <= this.SSI) {
                    if (j != 0) {
                        this.SSI -= currentTimeMillis - j;
                    }
                    ySz.Is("TTAD.AdScene", "onResume: The playable display time has not yet reached, continue the countdown -> remainingTime = " + this.SSI);
                    Is(this.SSI);
                    return;
                }
                ySz.Is("TTAD.AdScene", "onResume: over playable_duration_time,switch next ad ");
                Vf().Is((Da) this, vDE(8));
            }
        }
    }

    public void HO() {
        super.HO();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.iEF();
        }
    }

    public final void ID() {
        this.Is.removeMessages(400);
    }

    public void Is(int i) {
    }

    public abstract void Is(Bundle bundle);

    public abstract boolean Is(long j, boolean z);

    public void JB() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is != null) {
            is.iEF.sWS();
        }
    }

    public final void PLq() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.vZ();
        }
    }

    public void SSI() {
        this.nO.Is((Da) this, vDE(vDE.C0065vDE.vDE));
    }

    public void Tf() {
        EM Is2;
        super.Tf();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is != null && (Is2 = is.SSI.Is()) != null && Is2.iEF()) {
            vW();
        }
    }

    public final void VH() {
        if (this.rJU.compareAndSet(false, true)) {
            ySz.Is("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            nO();
        }
    }

    public boolean Xfp() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        return is != null && is.iEF.by();
    }

    public final void YWK() {
        if (!this.Eq.Bm.getAndSet(true) || SSI.Eq(this.Eq.vDE)) {
            this.Eq.zN.Is();
        }
    }

    public void Zgl() {
        this.eV = true;
    }

    public List<feP> aW() {
        return this.nO.Xfp();
    }

    public void bTR() {
        ySz.Is("TTAD.AdScene", "onPlayableLoadingDismiss()---" + this.PLq);
    }

    public void by() {
        UJ();
    }

    public final void eAq() {
        super.eAq();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is != null) {
            is.Tf.Tf();
            com.bytedance.sdk.openadsdk.utils.EM.Is(Ki(), this.Eq.vDE);
        }
    }

    public abstract void eV();

    public void feP() {
        eV feP2;
        vDE vde = this.nO;
        if (vde != null && (feP2 = vde.feP()) != null) {
            feP2.ID();
        }
    }

    public com.bytedance.sdk.openadsdk.component.reward.Is.Is hi() {
        return this.Eq;
    }

    public void iEF() {
        if (!this.iEF) {
            this.iEF = true;
            qeX();
            return;
        }
        ySz.Is("TTAD.AdScene", "tryPreloadNextAdVideo: Already tried preloading videos");
    }

    public void jT() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is != null && is.iEF.VH()) {
            this.Eq.iEF.ySz();
        }
    }

    public abstract void nO();

    public final void rJU() {
        UYW();
        this.Eq.vDE.od();
        this.Eq.vDE.Eq(true);
        if (feP.eV(this.Eq.vDE)) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
            feP fep = is.vDE;
            Eq.vDE(fep, is.eV, fep.FlD());
        }
    }

    public final View sWS() {
        return this.Eq.iEF.Ayh();
    }

    public void uQ() {
    }

    public abstract void vDE();

    public void vDE(boolean z) {
    }

    public void vW() {
        this.Eq.zN.Is();
    }

    public void vZ() {
        super.vZ();
        if (this.hi) {
            this.DaZ = System.currentTimeMillis();
            ySz.Is("TTAD.AdScene", "onPause: remainingTime = " + this.SSI);
            CountDownTimer countDownTimer = this.zN;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.ySz();
            nO nOVar = this.Eq.SSI;
            if (nOVar != null) {
                nOVar.Da();
            }
            if (this.nO.HO()) {
                this.Eq.SSI.Is(8, false);
            }
        }
    }

    public void ySz() {
        super.ySz();
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.HO();
        }
    }

    public boolean zN() {
        return this.Eq.SSI.VH();
    }

    public vDE.eV vDE(int i) {
        vDE.eV eVVar = new vDE.eV(i, this.Eq);
        eVVar.EM = this.Eq.sO;
        return eVVar;
    }

    public void EM(boolean z) {
        vDE vde = this.nO;
        if (vde != null) {
            vde.Is(this, z);
        }
    }

    public final void Is(Activity activity, Bundle bundle) {
        this.Da = bundle;
        super.Is(activity, bundle);
        Is(bundle);
    }

    public final VH Is() {
        return this.Eq.Ayh;
    }

    public void Is(Activity activity, vDE.eV eVVar) {
        this.bTR = this.VH.rXH();
        Is(this.VH, this.Da);
        if (this.Eq.AE && this.VH.AXT()) {
            this.Eq.sO = eVVar.EM;
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is.AE && this.PLq > 0) {
            is.sO = eVVar.EM;
        }
        try {
            SFV();
            Zc();
        } catch (Throwable th) {
            ySz.Is("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.sWS.Eq.vDE();
            oGK();
        }
    }

    private void Is(feP fep, Bundle bundle) {
        Activity Ki = Ki();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = new com.bytedance.sdk.openadsdk.component.reward.Is.Is(Ki, this.Is, fep, this, 1);
        this.Eq = is;
        is.AE = this.nO.Eq();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Eq;
        is2.LD = this.Bm;
        is2.ZFE = this.nO.Is();
        this.Eq.Jx = this.nO.Dv();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = this.Eq;
        is3.Pal = this;
        is3.by = this.nO.uQ();
        Intent intent = Ki.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(this.Eq, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(intent, this.Eq);
            fep.Is(intent.getLongExtra("start_show_time", 0));
        }
        if (bundle != null && this.Eq.lc) {
            vDE();
        }
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE Is2 = bTR.Is(this.Eq);
        this.vDE = Is2;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is4 = this.Eq;
        is4.fbV = Is2;
        is4.Zgl.Is((eV.Is) this);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is5 = this.Eq;
        if (is5.AE) {
            is5.iEF.Is((Is.C0079Is) new Is.C0079Is() {
                public void Is(int i) {
                    Is is = Is.this;
                    vDE vde = is.nO;
                    if (vde != null) {
                        vde.vDE((Da) is, i);
                    }
                }
            });
            if (!this.nO.HO()) {
                this.nO.Dv().setShowSound(feP.eV(fep));
            }
        }
        sWS.Is(this.Eq);
        Objects.toString(this.vDE);
    }

    public void Eq(boolean z) {
        PLq pLq;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (!(is == null || (pLq = is.zN) == null)) {
            pLq.vDE(z);
            this.Eq.zN.Eq(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Eq;
        if (is2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = is2.fbV;
            if (vde instanceof rJU) {
                ((rJU) vde).vDE(z);
            }
        }
    }

    private void Is(com.bytedance.sdk.openadsdk.core.vDE.vDE vde) {
        if (vde != null) {
            HashMap hashMap = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", this.eAq + 1);
                hashMap.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            vde.Is((Map<String, Object>) hashMap);
        }
    }

    public void Is(Activity activity) {
        super.Is(activity);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        if (is != null) {
            is.hi.Is();
        }
    }

    private void Is(long j) {
        this.zN = new CountDownTimer(j, 1000) {
            public void onFinish() {
                ySz.Is("TTAD.AdScene", "onFinish: remainingTime = " + Is.this.SSI);
                vDE Vf = Is.this.Vf();
                Is is = Is.this;
                Vf.Is((Da) is, is.vDE(8));
            }

            public void onTick(long j) {
                long unused = Is.this.SSI = j;
                ySz.Is("TTAD.AdScene", "onTick: remainingTime = " + Is.this.SSI);
            }
        }.start();
    }

    public final void Is(boolean z, int i) {
        Is(z, false, i);
    }

    public final void Is(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Eq;
        is.Zgl.Is(z, z2, false, is.fbV, i);
    }

    public void Is(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (vde != null) {
            vde.Is(message);
        }
    }

    public void Is(boolean z) {
        ySz.Is("TTAD.AdScene", "onPlayableHappenInteraction()---" + this.PLq + " isHappenInteraction:" + z);
    }

    public void Is(String str, JSONObject jSONObject) {
        vDE vde;
        if (str != null && "skipToNextAd".equals(str) && (vde = this.nO) != null) {
            vde.vDE((Da) this, vDE(7));
        }
    }

    public void Is(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde, int i) {
        Is(z, z2, z3, i);
    }

    public void Is(Da da, Da da2, vDE.eV eVVar) {
        super.Is(da, da2, eVVar);
        boolean z = false;
        if (da == this && (da2 instanceof eV)) {
            int i = eVVar.vDE;
            if (i == 3) {
                YWK ywk = this.Eq.iEF;
                ywk.Is(ywk.jT() ^ true ? 1 : 0, 2);
            } else if (i == 6) {
                YWK ywk2 = this.Eq.iEF;
                ywk2.Is(ywk2.jT() ^ true ? 1 : 0, this.Eq.iEF.jT() ^ true ? 1 : 0);
            } else if (i == 5 && !feP.eV(this.Eq.vDE) && eVVar.eV) {
                this.Eq.iEF.Is("skip", true);
            }
            this.Eq.jT.Is(false);
            this.Eq.jT.EM(false);
        }
        if (this.PLq == da2.PLq + 1) {
            z = true;
        }
        ySz.Is("TTAD.AdScene", "【onActiveSceneChanged】" + this.PLq + ",scene = " + this + ",newScene = " + da2 + ",oldScene = " + da + ",isPlayable = " + this.uQ + ",isNextShow=" + z);
        if (da2.PLq == 0 && this.PLq != 0) {
            this.VH.vb();
        }
    }

    public void Is(float f) {
        vDE vde = this.nO;
        if (vde != null) {
            vde.Is(f);
            if (!this.iEF && this.VH.SFV() != 43 && f >= ((float) this.VH.Ayh()) / 100.0f) {
                Da ySz = this.nO.ySz();
                if (ySz instanceof Is) {
                    ((Is) ySz).iEF();
                }
            }
        }
    }

    public void Is(Map<String, Object> map, float f, float f2) {
        super.Is(map, f, f2);
        this.nO.Is(map, (Da) this, f, f2);
    }
}
