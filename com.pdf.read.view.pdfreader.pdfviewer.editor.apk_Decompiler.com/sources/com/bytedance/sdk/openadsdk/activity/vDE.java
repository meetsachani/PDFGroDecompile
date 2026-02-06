package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.component.reward.Is.eAq;
import com.bytedance.sdk.openadsdk.component.reward.PLq;
import com.bytedance.sdk.openadsdk.component.reward.vZ;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.eAq.nO;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class vDE {
    private static com.bytedance.sdk.openadsdk.Is.Eq.vDE Eq;
    private static com.bytedance.sdk.openadsdk.Is.eV.Is vDE;
    private int Bm;
    private com.bytedance.sdk.openadsdk.Is.Eq.vDE Da;
    private final eAq.vDE Dv = new eAq.vDE();
    private final feP EM;
    private Runnable ID;
    public PLq Is;
    /* access modifiers changed from: private */
    public Eq PLq;
    private final boolean VH;
    private boolean YWK;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.Is.eV.Is bTR;
    private final boolean eAq;
    private final Bundle eV = new Bundle();
    private final boolean nO;
    private final nO rJU;
    private Bundle sWS;
    private boolean uQ;
    private Activity vZ;
    private boolean ySz;

    public static class EM extends C0069vDE {
        private boolean PLq;
        private final int VH;
        private int nO;

        public EM(vDE vde, feP fep, com.bytedance.sdk.openadsdk.component.reward.top.Eq eq) {
            super(vde, fep, eq);
            if (fep == null) {
                this.VH = 100;
            } else if (fep.Hnc() >= 0) {
                this.VH = Math.min(100, fep.Hnc());
            } else {
                this.VH = uQ.EM().SSI(String.valueOf(fep.aqf())).rJU;
            }
        }

        public int Is(feP fep) {
            if (fep != null) {
                return fep.OQ();
            }
            return 30;
        }

        public boolean handleMessage(@NonNull Message message) {
            if (!this.PLq && this.EM <= this.nO) {
                this.PLq = true;
                Da Da = this.Is.Da();
                if (Da != null) {
                    Da.sO();
                }
            }
            super.handleMessage(message);
            return true;
        }

        public void Is(int i, feP fep) {
            boolean z = this.eV == 0;
            int i2 = this.EM;
            super.Is(i, fep);
            if (z) {
                if (this.eV == 1) {
                    this.nO = 3;
                } else {
                    this.nO = (int) ((1.0f - (((float) this.VH) / 100.0f)) * this.Eq);
                }
                PLq pLq = this.Is.Is;
                if (pLq != null) {
                    pLq.Is((long) this.EM);
                }
            } else if (this.Eq < ((float) i2)) {
                this.nO = (int) ((1.0f - (((float) this.VH) / 100.0f)) * ((float) this.EM));
            }
        }
    }

    public static class Eq implements Runnable {
        private final feP Is;

        public Eq(feP fep) {
            this.Is = fep;
        }

        public void run() {
            if (this.Is.ij()) {
                return;
            }
            if (this.Is.hD()) {
                vZ.Is(uQ.Is()).Is(this.Is.yy());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.eV.Is(uQ.Is()).Is(this.Is.yy());
            }
        }
    }

    public static class Is extends C0069vDE {
        public Is(vDE vde, feP fep, com.bytedance.sdk.openadsdk.component.reward.top.Eq eq) {
            super(vde, fep, eq);
        }

        public int Is(feP fep) {
            if (fep != null) {
                return fep.NR();
            }
            return 5;
        }
    }

    public static class eV {
        public boolean EM;
        public final com.bytedance.sdk.openadsdk.component.reward.Is.Is Eq;
        public final Bundle Is = new Bundle();
        public boolean eV;
        public final int vDE;

        public eV(int i, com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
            this.vDE = i;
            this.Eq = is;
        }

        public String toString() {
            return super.toString();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.vDE$vDE  reason: collision with other inner class name */
    public static abstract class C0069vDE implements Handler.Callback {
        private boolean Bm;
        boolean Da = false;
        private boolean DaZ;
        private int Dv;
        protected int EM;
        protected float Eq;
        private int HO;
        private int ID;
        protected final vDE Is;
        private final Context PLq;
        private int SSI;
        private final Handler VH = new Handler(Looper.getMainLooper(), this);
        private boolean Xfp;
        private float YWK;
        private boolean aW;
        public int bTR = -1;
        private final int eAq = 1000;
        protected int eV;
        private int feP;
        private boolean hi;
        private int iEF;
        private final com.bytedance.sdk.openadsdk.component.reward.top.Eq nO;
        protected int rJU = -1;
        private boolean sWS;
        private int uQ = 1000;
        protected feP vDE;
        private boolean vZ;
        private int ySz;
        private int zN;

        public C0069vDE(vDE vde, feP fep, com.bytedance.sdk.openadsdk.component.reward.top.Eq eq) {
            this.Is = vde;
            this.vDE = fep;
            this.nO = eq;
            this.PLq = eq.getContext();
            this.EM = Is(fep);
        }

        private void EM(int i) {
            if (this.rJU > 0 && this.sWS && i == 3) {
                this.VH.removeMessages(i);
                this.eV = i;
                this.VH.sendEmptyMessageDelayed(i, 1000);
            }
        }

        private void bTR() {
            if (this.Is.zN()) {
                this.nO.showSkipButton();
                this.vZ = true;
            } else {
                this.Bm = true;
                this.nO.showCloseButton();
            }
            this.nO.setShowPlayableNextAd(false);
        }

        private void eV(int i) {
            ySz.Is("TTAD.AdSceneManager", "sendPlayableCountDownMessage: startPlayableCountDown=" + this.aW + ",isPlayableLoadingDismiss=" + this.DaZ + ",isHappenInteraction=" + this.Xfp);
            if (this.aW && i == 4) {
                this.VH.removeMessages(i);
                this.eV = i;
                this.VH.sendEmptyMessageDelayed(i, 1000);
            }
        }

        private void rJU() {
            int i = this.rJU;
            if (i > 0) {
                this.rJU = i - 1;
            }
            if (this.rJU == 0 && this.sWS) {
                this.sWS = false;
                vDE vde = this.Is;
                if (vde != null && vde.Da() != null) {
                    Da Da2 = this.Is.Da();
                    if (Da2 instanceof eV) {
                        ((eV) Da2).SSI();
                    }
                }
            }
        }

        public void Eq() {
            this.VH.removeMessages(this.eV);
        }

        public int Is() {
            return this.EM;
        }

        public abstract int Is(feP fep);

        public boolean handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1) {
                if (this.EM > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.Eq eq = this.nO;
                    StringBuilder sb = new StringBuilder();
                    int i2 = this.EM;
                    this.EM = i2 - 1;
                    sb.append(i2);
                    sb.append("s");
                    eq.setSkipText(sb.toString());
                    rJU();
                    EM();
                    if (this.EM >= 0) {
                        this.VH.removeMessages(message.what);
                        this.VH.sendEmptyMessageDelayed(message.what, (long) this.uQ);
                    }
                } else {
                    EM(3);
                    eV(4);
                    bTR();
                }
            } else if (i == 2) {
                if (this.EM > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.Eq eq2 = this.nO;
                    StringBuilder sb2 = new StringBuilder();
                    int i3 = this.EM;
                    this.EM = i3 - 1;
                    sb2.append(i3);
                    sb2.append("s");
                    eq2.setSkipText(sb2.toString());
                    rJU();
                    EM();
                    if (this.EM >= 0) {
                        this.VH.removeMessages(message.what);
                        this.VH.sendEmptyMessageDelayed(message.what, (long) this.uQ);
                    }
                } else {
                    EM(3);
                    eV(4);
                    bTR();
                }
            } else if (i == 3) {
                if (this.rJU > 0) {
                    rJU();
                    if (this.rJU >= 0) {
                        this.VH.removeMessages(message.what);
                        this.VH.sendEmptyMessageDelayed(message.what, 1000);
                    }
                }
            } else if (i == 4) {
                if (this.aW) {
                    EM();
                    if (this.aW && !this.hi) {
                        this.VH.removeMessages(message.what);
                        this.VH.sendEmptyMessageDelayed(message.what, 1000);
                    }
                }
            } else if (i == 4 && this.aW) {
                EM();
                if (this.aW && !this.hi) {
                    this.VH.removeMessages(message.what);
                    this.VH.sendEmptyMessageDelayed(message.what, 1000);
                }
            }
            return true;
        }

        public void vDE() {
            this.aW = false;
            this.Da = false;
            this.bTR = -1;
            this.zN = 0;
            com.bytedance.sdk.openadsdk.component.reward.top.Eq eq = this.nO;
            if (eq != null) {
                eq.setShowPlayableNextAd(false);
            }
        }

        public void Eq(int i) {
            this.rJU = i;
            if (i > 0) {
                this.sWS = true;
                if (this.EM <= 0 || this.vZ) {
                    EM(3);
                }
            }
        }

        public void Is(boolean z) {
            this.Xfp = z;
            if (z) {
                int i = this.feP;
                int i2 = this.Dv;
                this.ID = i - i2;
                this.iEF = i2;
                this.HO = i;
            }
        }

        public void EM() {
            ySz.Is("TTAD.AdSceneManager", "onPlayableCountDown: playableCountDown=" + this.SSI + ",isPlayableLoadingDismiss=" + this.DaZ + ",isHappenInteraction=" + this.Xfp + ",isLastAd=" + this.hi);
            if (this.DaZ && this.aW) {
                if (this.Bm) {
                    this.aW = false;
                }
                if (!this.hi) {
                    int i = this.SSI + 1;
                    this.SSI = i;
                    if (this.Xfp) {
                        this.HO = this.feP;
                    } else {
                        this.HO = this.ID + this.Dv;
                    }
                    if (i >= this.ID) {
                        if (!this.Da) {
                            this.zN++;
                            this.Da = true;
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("click_countdown_remaining", this.EM);
                                jSONObject.put("hint_sequence", this.zN);
                                com.bytedance.sdk.openadsdk.EM.Eq.rJU(this.vDE, this.Is.Da().b_(), jSONObject);
                            } catch (Throwable unused) {
                            }
                        }
                        Eq Eq2 = this.Is.PLq;
                        int i2 = this.iEF;
                        this.iEF = i2 - 1;
                        Eq2.Is(i2, this.EM);
                        ySz.Is("TTAD.AdSceneManager", "wait tips show time = " + this.iEF + ",hitSequence =" + this.zN + ",hasHitSequenceAssigned=" + this.Da);
                    } else {
                        this.Da = false;
                        this.Is.PLq.Is(-1, this.EM);
                    }
                    if (this.Xfp && this.SSI >= this.ySz) {
                        ySz.Is("TTAD.AdSceneManager", "next ad  show  = " + this.SSI + ",hasShowSkip=" + this.vZ + ",hasShowClose=" + this.Bm);
                        if (!this.vZ && !this.Bm) {
                            this.nO.setShowPlayableNextAd(true);
                        }
                    }
                    if (this.SSI >= this.HO) {
                        ySz.Is("TTAD.AdSceneManager", "prepare skip to next  ad " + this.iEF);
                        if (this.Is.Da() != null) {
                            Da Da2 = this.Is.Da();
                            if (Da2 instanceof eV) {
                                this.VH.removeMessages(4);
                                ((eV) Da2).SSI();
                            }
                        }
                    }
                }
            }
        }

        public void Is(int i) {
            ySz.Is("TTAD.AdSceneManager", "pause: " + this.EM + ",hasShowSkip =" + this.vZ + ",hasShowClose=" + this.Bm + ",msgType =" + this.eV);
            if (i != -1) {
                this.bTR = i;
            }
            this.VH.removeMessages(this.eV);
        }

        public void eV() {
            ySz.Is("TTAD.AdSceneManager", "onPlaybleLoadingDismiss countDownload =" + this.EM + ",waitTipsTime=" + this.ID + ",changeToNextTime=" + this.Dv + ",nextAdTipsShowTime=" + this.ySz + ",maxShowTime=" + this.feP);
            this.DaZ = true;
        }

        public void vDE(int i) {
            ySz.Is("TTAD.AdSceneManager", "resume: " + this.EM + ",hasShowSkip =" + this.vZ + ",hasShowClose=" + this.Bm + ",msgType =" + this.eV);
            if (this.bTR != 2 || i == 1) {
                if (i != -1) {
                    this.bTR = i;
                }
                vDE vde = this.Is;
                if (vde == null || vde.Da() == null || this.Is.Da().hi() == null || !this.Is.Da().hi().PLq.get()) {
                    int i2 = this.eV;
                    if (i2 == 1 || i2 == 2) {
                        if (this.EM >= 0 && !this.vZ && !this.Bm) {
                            this.VH.removeMessages(i2);
                            this.VH.sendEmptyMessage(this.eV);
                        }
                    } else if (i2 == 3) {
                        EM(3);
                    } else if (i2 == 4) {
                        eV(4);
                    }
                }
            }
        }

        public void Is(feP fep, boolean z) {
            this.ID = SSI.iEF(fep);
            this.Dv = SSI.hi(fep);
            this.ySz = SSI.zN(fep);
            this.feP = SSI.aW(fep);
            this.iEF = this.Dv;
            this.DaZ = false;
            this.Xfp = false;
            this.SSI = 0;
            this.aW = true;
            com.bytedance.sdk.openadsdk.component.reward.top.Eq eq = this.nO;
            if (eq != null) {
                eq.setShowPlayableNextAd(false);
            }
            this.hi = z;
            if (this.EM <= 0 || this.vZ) {
                eV(4);
            }
            ySz.Is("TTAD.AdSceneManager", "onCountDownPlayable: waitTipsTime=" + this.ID + ",changeToNextTime=" + this.Dv + ",nextAdTipsShowTime=" + this.ySz + ",maxShowTime=" + this.feP);
        }

        public void vDE(boolean z) {
            if (z) {
                this.uQ = (int) (1000.0f / this.YWK);
            } else {
                this.uQ = 1000;
            }
        }

        public void Is(int i, feP fep) {
            if (!(fep == null || fep.CJq() == null)) {
                this.YWK = fep.CJq().Is();
                this.vDE = fep;
            }
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "onSceneChanged: newTotalVideoDuration=", ", countDownSeconds=");
            OooOO0.append(this.EM);
            OooOO0.append(", hasShowSkip=");
            OooOO0.append(this.vZ);
            OooOO0.append(", hasShowClose=");
            OooOO0.append(this.Bm);
            OooOO0.append(", msgType=");
            OooOO0.append(this.eV);
            ySz.Is("TTAD.AdSceneManager", OooOO0.toString());
            if (!this.vZ && !this.Bm) {
                float f = (float) i;
                this.Eq = f;
                int i2 = this.eV;
                if (f <= ((float) this.EM)) {
                    this.eV = 2;
                    this.EM = (int) f;
                } else if (i2 == 0) {
                    this.eV = 1;
                }
                int i3 = this.eV;
                if (i2 != i3 || !this.VH.hasMessages(i3)) {
                    this.VH.removeCallbacksAndMessages((Object) null);
                    this.VH.sendEmptyMessage(this.eV);
                }
            }
        }
    }

    public vDE(Activity activity, feP fep) {
        this.EM = fep;
        this.vZ = activity;
        this.rJU = new nO(activity.getApplicationContext());
        boolean sp = fep.sp();
        this.VH = sp;
        boolean z = false;
        this.nO = sp && 39 == fep.SFV();
        if (sp && 40 == fep.SFV()) {
            z = true;
        }
        this.eAq = z;
        int SFV = fep.SFV();
        if (SFV == 43 || SFV == 44) {
            this.PLq = new EM(this.vZ, fep, this);
        } else {
            this.PLq = new VH(this.vZ, fep, this);
        }
        this.PLq.Is();
        hi();
    }

    private void hi() {
        if (this.EM.hD()) {
            this.Is = new PLq(new PLq.Is() {
                public void Is() {
                    Da Da;
                    if (!vDE.this.VH().getBoolean("reward_verify", false) && !vDE.this.vZ() && !vDE.this.VH().getBoolean("user_has_give_up_reward", false) && (Da = vDE.this.Da()) == null) {
                        Da.EM(1);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public boolean zN() {
        return this.PLq.eV();
    }

    public void Bm() {
        this.uQ = true;
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.Eq();
        }
    }

    public Da Da() {
        return this.PLq.eAq();
    }

    public void DaZ() {
        this.PLq.ID();
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.Eq Dv() {
        return this.PLq.vZ();
    }

    public void EM(TTAdActivity tTAdActivity) {
        this.Bm = 5;
        this.PLq.Da();
    }

    public boolean HO() {
        return this.PLq instanceof EM;
    }

    public boolean ID() {
        return this.PLq.rJU();
    }

    public void PLq() {
        com.bytedance.sdk.openadsdk.Is.eV.Is is = this.bTR;
        if (is != null) {
            is.vDE();
            return;
        }
        com.bytedance.sdk.openadsdk.Is.Eq.vDE vde = this.Da;
        if (vde != null) {
            vde.vDE();
        }
    }

    public int SSI() {
        return this.PLq.VH();
    }

    public Bundle VH() {
        return this.eV;
    }

    public List<feP> Xfp() {
        return this.PLq.YWK();
    }

    public void YWK() {
        this.YWK = true;
        this.PLq.uQ();
    }

    public int bTR() {
        return this.PLq.PLq();
    }

    public void eAq() {
        if (!sWS()) {
            YWK();
            com.bytedance.sdk.openadsdk.Is.eV.Is is = this.bTR;
            if (is != null) {
                is.Is();
            } else {
                com.bytedance.sdk.openadsdk.Is.Eq.vDE vde = this.Da;
                if (vde != null) {
                    vde.Is();
                }
            }
            Runnable runnable = this.ID;
            if (runnable != null) {
                runnable.run();
                this.ID = null;
            }
        }
    }

    public void eV(TTAdActivity tTAdActivity) {
        this.Bm = 6;
        this.PLq.EM();
        this.Dv.Is(tTAdActivity);
        this.vZ = null;
    }

    public eV feP() {
        return this.PLq.sWS();
    }

    public boolean iEF() {
        return this.ySz;
    }

    public void nO() {
        com.bytedance.sdk.openadsdk.Is.eV.Is is = this.bTR;
        if (is != null) {
            is.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.Is.Eq.vDE vde = this.Da;
        if (vde != null) {
            vde.onAdClicked();
        }
    }

    public void rJU() {
        this.PLq.nO();
    }

    public boolean sWS() {
        return this.YWK;
    }

    public nO uQ() {
        return this.rJU;
    }

    public boolean vZ() {
        return this.uQ;
    }

    public Da ySz() {
        return this.PLq.Bm();
    }

    public boolean Eq() {
        return this.VH;
    }

    public boolean Is() {
        return this.eAq;
    }

    public boolean vDE() {
        if (this.EM == null || !this.VH) {
            return false;
        }
        if (this.nO || this.eAq) {
            return true;
        }
        return false;
    }

    public void EM() {
        Activity activity = this.vZ;
        if (activity != null) {
            activity.finish();
        }
    }

    public void Eq(TTAdActivity tTAdActivity) {
        this.Bm = 4;
        this.PLq.Eq();
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.Is();
        }
    }

    public boolean Is(feP fep) {
        return (fep == null || fep.Gep() == null || fep.Gep().Is() <= 0) ? false : true;
    }

    public void Is(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.Is.eV.Is is, com.bytedance.sdk.openadsdk.Is.Eq.vDE vde) {
        this.sWS = bundle;
        this.Bm = 1;
        this.bTR = is;
        this.Da = vde;
        if (is == null && bundle != null) {
            this.bTR = vDE;
            vDE = null;
        }
        if (vde == null && bundle != null) {
            this.Da = Eq;
            Eq = null;
        }
        this.PLq.Is(bundle);
    }

    public Activity eV() {
        return this.vZ;
    }

    public void vDE(TTAdActivity tTAdActivity) {
        this.Bm = 3;
        this.PLq.vDE();
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.vDE();
        }
        this.Dv.Is(tTAdActivity, this.EM.rXH(), this.EM.DDX());
    }

    public void vDE(Da da) {
        da.Is(this.vZ, this.sWS);
        int i = this.Bm;
        if (i == 2) {
            da.eAq();
        } else if (i == 3) {
            da.eAq();
            da.Eq();
            da.Eq(true);
        } else if (i == 4) {
            da.Eq(false);
            da.vZ();
        } else if (i == 5) {
            da.EM();
        }
    }

    public void Is(TTAdActivity tTAdActivity) {
        this.Bm = 2;
        this.PLq.bTR();
    }

    public void Is(boolean z) {
        this.PLq.Is(z);
    }

    public void Is(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(this.EM, tTAdActivity != null ? tTAdActivity.getIntent() : null, bundle);
        com.bytedance.sdk.openadsdk.Is.eV.Is is = this.bTR;
        if (is != null) {
            vDE = is;
            return;
        }
        com.bytedance.sdk.openadsdk.Is.Eq.vDE vde = this.Da;
        if (vde != null) {
            Eq = vde;
        }
    }

    public void vDE(Da da, eV eVVar) {
        this.PLq.Is(da, eVVar);
    }

    public void vDE(boolean z) {
        this.ySz = z;
    }

    public void Is(Da da, eV eVVar) {
        this.PLq.Is(da, (Da) null, eVVar);
    }

    public void vDE(Da da, int i) {
        this.PLq.vDE(da, i);
    }

    public void Is(Activity activity) {
        this.PLq.Is(activity);
    }

    public void Is(Da da, boolean z, int i, String str, int i2, String str2) {
        Activity activity;
        if (!this.YWK) {
            final Da da2 = da;
            final boolean z2 = z;
            final int i3 = i;
            final String str3 = str;
            final int i4 = i2;
            final String str4 = str2;
            this.ID = new Runnable() {
                public void run() {
                    vDE.this.Is(da2, z2, i3, str3, i4, str4);
                }
            };
        } else if (!vZ()) {
            Bm();
            if (this.bTR != null && (activity = this.vZ) != null) {
                final boolean z3 = z;
                final int i5 = i;
                final String str5 = str;
                final int i6 = i2;
                final String str6 = str2;
                activity.runOnUiThread(new Runnable() {
                    public void run() {
                        vDE.this.bTR.Is(z3, i5, str5, i6, str6);
                    }
                });
                if (Eq()) {
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), da.VH, da.b_(), z ? "reward_success" : "reward_fail");
                }
            }
        }
    }

    public void Is(Is is, boolean z) {
        this.PLq.Is(is, z);
    }

    public void Is(Da da) {
        Eq eq = this.PLq;
        if (eq != null) {
            eq.Is(da);
        }
    }

    public void Is(Da da, boolean z) {
        Eq eq = this.PLq;
        if (eq != null) {
            eq.Is(da, z);
        }
    }

    public void Is(View view) {
        this.PLq.Is(view);
    }

    public void Is(View view, boolean z) {
        this.PLq.Is(view, z);
    }

    public boolean Is(Da da, int i) {
        return this.PLq.Is(da, i);
    }

    public void Is(float f) {
        this.PLq.Is(f);
    }

    public void Is(Map<String, Object> map, Da da, float f, float f2) {
        this.PLq.Is(map, da, f, f2);
    }

    public void Is(Da da, boolean z, boolean z2, boolean z3, int i) {
        this.PLq.Is(da, z, z2, z3, i);
    }
}
