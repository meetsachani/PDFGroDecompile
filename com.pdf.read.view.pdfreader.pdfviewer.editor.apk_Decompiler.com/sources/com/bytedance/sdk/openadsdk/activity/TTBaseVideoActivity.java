package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.Is.Da;
import com.bytedance.sdk.openadsdk.component.reward.Is.PLq;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.Is.eAq;
import com.bytedance.sdk.openadsdk.component.reward.eV;
import com.bytedance.sdk.openadsdk.component.reward.vDE.bTR;
import com.bytedance.sdk.openadsdk.component.reward.vZ;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Is;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.hi;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.EM;
import com.bytedance.sdk.openadsdk.utils.sWS;
import com.bytedance.sdk.openadsdk.utils.vW;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class TTBaseVideoActivity extends TTBaseActivity implements zN.Is, vDE {
    private int Bm;
    final zN EM;
    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.vDE.vDE Eq;
    public final String Is;
    protected boolean PLq;
    protected vW VH;
    private final AtomicBoolean YWK;
    boolean bTR;
    protected rJU eAq;
    protected IListenerManager eV;
    int nO;
    int rJU;
    private final eAq.vDE sWS;
    com.bytedance.sdk.openadsdk.component.reward.Is.Is vDE;
    private boolean vZ;

    public static class Is implements Runnable {
        boolean Is;
        AdSlot vDE;

        public Is(boolean z, AdSlot adSlot) {
            this.Is = z;
            this.vDE = adSlot;
        }

        public void run() {
            if (this.Is) {
                vZ.Is(uQ.Is()).Is(this.vDE);
            } else {
                eV.Is(uQ.Is()).Is(this.vDE);
            }
        }
    }

    public TTBaseVideoActivity() {
        this.Is = feP() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.EM = new zN(Looper.getMainLooper(), this);
        this.vZ = false;
        this.Bm = 0;
        this.nO = 1;
        this.sWS = new eAq.vDE();
        this.PLq = false;
        this.YWK = new AtomicBoolean(false);
        this.eAq = new rJU() {
            public void Is() {
                TTBaseVideoActivity.this.Dv();
            }
        };
    }

    private boolean DaZ() {
        if (this.vDE.nO.get() && this.vDE.bTR) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.vDE.nO.get();
        }
        return true;
    }

    private void Xfp() {
        this.Eq.Is(this.eAq);
        this.rJU = (int) this.vDE.iEF.Zgl();
        ySz();
        Eq();
        if (this.vDE.vDE.LCB() != null && this.vDE.vDE.LCB().Is() != null) {
            this.vDE.vDE.LCB().Is().Is(0);
        }
    }

    public void Bm() {
        this.vDE.iEF.sp();
    }

    public abstract void EM();

    public void EM(boolean z) {
    }

    public void Eq() {
        if (SSI.Eq(this.vDE.vDE)) {
            Is(false, vDE.C0065vDE.Eq);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.Is(this.vDE.sp.rJU());
            this.Eq.SSI();
        }
    }

    public boolean HO() {
        return false;
    }

    public void ID() {
        this.EM.removeMessages(400);
    }

    public void Is(@NonNull Intent intent) {
    }

    public void PLq() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.vZ();
        }
    }

    public final void VH() {
        if (this.YWK.compareAndSet(false, true)) {
            ySz.Is("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            EM();
        }
    }

    public void YWK() {
        if (!this.vDE.Bm.getAndSet(true) || SSI.Eq(this.vDE.vDE)) {
            this.vDE.zN.Is();
        }
    }

    public void Zgl() {
        this.PLq = true;
    }

    public List<feP> aW() {
        return this.vDE.vDE.Mu();
    }

    public void bTR() {
    }

    public void eAq() {
    }

    public void eV() {
        if (HO() && !this.vZ) {
            this.vZ = true;
            getWindow().getDecorView().post(new Runnable() {
                public void run() {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is is = tTBaseVideoActivity.vDE;
                    com.bytedance.sdk.openadsdk.component.reward.Is.rJU rju = is.aW;
                    float[] Is2 = is.hi.Is(tTBaseVideoActivity.nO);
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    rju.Is(Is2, tTBaseVideoActivity2, tTBaseVideoActivity2.Eq);
                    TTBaseVideoActivity.this.eAq();
                }
            });
        }
    }

    public abstract boolean feP();

    public void finish() {
        super.finish();
        if (this.vDE != null) {
            if (com.bytedance.sdk.openadsdk.utils.SSI.eV()) {
                Ayh.vDE((Activity) this);
            }
            if (SSI.bTR(this.vDE.vDE) && !this.vDE.nO.get()) {
                ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
            } else if (SSI.eV(this.vDE.vDE) && !this.vDE.DaZ.Da(Da.vDE)) {
                ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
            }
        }
    }

    public void iEF() {
        feP fep;
        hi CJq;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null && (fep = is.vDE) != null && (CJq = fep.CJq()) != null) {
            if (CJq.vDE() == 1 || CJq.vDE() == 2) {
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.vDE;
                vW vWVar = new vW(is2, is2.vDE);
                this.VH = vWVar;
                YWK ywk = this.vDE.iEF;
                if (ywk != null) {
                    ywk.Is((Is.C0079Is) vWVar);
                }
            }
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null) {
            is.hi.Is();
        }
    }

    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde;
        if (this.vDE == null || (vde = this.Eq) == null) {
            super.onBackPressed();
        } else {
            vde.iEF();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is;
        super.onCreate(bundle);
        ySz.Is("BVA", "onCreate ".concat(String.valueOf(this)));
        uQ.vDE(getApplicationContext());
        if (!Bm.eV()) {
            finish();
            return;
        }
        feP Is2 = com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) this);
        if (Is2 == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.vDE.Is(Is2);
        this.nO = Is2.rXH();
        Is(Is2, bundle);
        if (bundle != null) {
            if (Is2.by()) {
                this.YWK.set(true);
            }
            if (Is2.Zgl() && (is = this.vDE) != null) {
                is.vZ.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.vDE;
            if (is2 != null) {
                is2.zN.bTR();
            }
        }
        try {
            Is();
            Xfp();
        } catch (Throwable th) {
            ySz.Is("TTAD.BVA", "onCreate: ", th);
            Eq.vDE();
            finish();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ySz.Is("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null && this.Eq != null) {
            if (is.Hnc > 0 && is.vZ.get()) {
                String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.vDE.Hnc);
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.vDE;
                com.bytedance.sdk.openadsdk.EM.Eq.Is(valueOf, is2.vDE, this.Is, is2.iEF.eV());
                this.vDE.Hnc = 0;
            }
            this.vDE.vW.vDE();
            this.EM.removeCallbacksAndMessages((Object) null);
            this.Eq.HO();
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.vDE.vDE);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE(this.vDE.vDE);
            AdSlot yy = this.vDE.vDE.yy();
            if (!this.vDE.iEF.by() && yy != null && TextUtils.isEmpty(yy.getBidAdm()) && !this.vDE.vDE.ij()) {
                Bm.vDE().post(new Is(feP(), yy));
            }
            sWS.Is();
            vW vWVar = this.VH;
            if (vWVar != null) {
                vWVar.eV();
                this.VH = null;
            }
            this.sWS.Is(this);
        }
    }

    public void onPause() {
        super.onPause();
        ySz.Is("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.ySz();
        }
    }

    public void onRestart() {
        feP fep;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null && (fep = is.vDE) != null) {
            if (this.Da && !fep.ooQ() && !TextUtils.isEmpty(feP.Is((Context) this, fep))) {
                finish();
            }
            if (fep.ooQ()) {
                fep.PLq(false);
            }
        }
    }

    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde;
        super.onResume();
        ySz.Is("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.vDE != null && (vde = this.Eq) != null) {
            vde.uQ();
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
            is.vNj = true;
            this.sWS.Is(this, is.SFV, is.Zc);
            if (DaZ()) {
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.vDE;
                is2.jT.Is(is2.vDE.BI());
            }
            this.vDE.sp.sWS();
            this.vDE.Tf.HO();
            this.vDE.DaZ.vZ();
            if (this.Eq.vDE()) {
                this.vDE.iEF.Is(this.Eq);
                this.vDE.iEF.Is(false, this, this.Bm != 0);
            }
            this.Bm++;
            eV();
            nO nOVar = this.vDE.SSI;
            if (nOVar != null) {
                nOVar.bTR();
            }
            this.vDE.hi.Is(this.EM);
            this.Eq.Dv();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (is.vZ.get()) {
            this.vDE.vDE.bTR(true);
        }
        if (this.YWK.get()) {
            this.vDE.vDE.vW();
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(this.vDE, bundle);
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        ySz.Is("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null) {
            is.Tf.Tf();
            EM.Is((Activity) this, this.vDE.vDE);
        }
    }

    public void onStop() {
        super.onStop();
        ySz.Is("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.feP();
        }
    }

    public void onWindowFocusChanged(boolean z) {
        PLq pLq;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (!(is == null || (pLq = is.zN) == null)) {
            pLq.vDE(z);
            this.vDE.zN.Eq(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.vDE;
        if (is2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = is2.fbV;
            if (vde instanceof com.bytedance.sdk.openadsdk.component.reward.vDE.rJU) {
                ((com.bytedance.sdk.openadsdk.component.reward.vDE.rJU) vde).vDE(z);
            }
        }
    }

    public View sWS() {
        return this.vDE.iEF.Ayh();
    }

    public void uQ() {
    }

    public IListenerManager vDE(int i) {
        if (this.eV == null) {
            this.eV = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Is(i));
        }
        return this.eV;
    }

    public abstract void vDE();

    public void vZ() {
        Message message = new Message();
        message.what = 400;
        if (feP()) {
            Is(10000);
        }
        this.EM.sendMessageDelayed(message, 2000);
    }

    public abstract void ySz();

    public void Is(Bundle bundle) {
    }

    public void Is(boolean z) {
    }

    private void Is(feP fep, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = new com.bytedance.sdk.openadsdk.component.reward.Is.Is(this, this.EM, fep, this, 0);
        this.vDE = is;
        com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(is, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            Is(intent);
            fep.Is(intent.getLongExtra("start_show_time", 0));
        }
        if (bundle != null && this.vDE.lc) {
            vDE();
        }
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE Is2 = bTR.Is(this.vDE);
        this.Eq = Is2;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.vDE;
        is2.fbV = Is2;
        sWS.Is(is2);
        Objects.toString(this.Eq);
    }

    public void Is() {
        setContentView(this.vDE.Ayh);
        this.vDE.Ayh.Is(this.Eq);
        this.Eq.Is((com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) this, this.EM);
        this.Eq.PLq();
    }

    public void Is(boolean z, int i) {
        Is(z, false, i);
    }

    public void Is(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.Is(z, z2, false, i);
        }
    }

    public void Is(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde != null) {
            vde.Is(message);
        }
    }
}
