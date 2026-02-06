package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.hi;
import com.bytedance.sdk.openadsdk.core.uQ;

public class vW implements Handler.Callback, Is.C0079Is {
    private boolean Da;
    private final feP EM;
    private final Handler Eq = new Handler(Looper.getMainLooper(), this);
    private float Is = 1.0f;
    private int PLq = 0;
    private boolean VH;
    private boolean bTR;
    private int eAq = 0;
    private final com.bytedance.sdk.openadsdk.component.reward.Is.Is eV;
    private int nO = 0;
    private boolean rJU;
    private int vDE = 1000;

    public vW(@NonNull com.bytedance.sdk.openadsdk.component.reward.Is.Is is, @NonNull feP fep) {
        this.eV = is;
        this.EM = fep;
        if (fep.hD()) {
            if (fep.IU() >= 0) {
                this.eAq = fep.IU();
            } else {
                this.eAq = uQ.EM().VH(String.valueOf(fep.aqf()));
            }
        } else if (fep.FDC()) {
            if (fep.TWC() >= 0) {
                this.eAq = fep.TWC();
            } else {
                this.eAq = uQ.EM().ID(String.valueOf(fep.aqf()));
            }
        }
        this.nO = (int) is.iEF.Zgl();
        ySz.Is("TTAD.TopLayoutHelper", "totalTime: " + this.nO + ", skipTime=" + this.eAq);
    }

    public void EM() {
        if (this.rJU && !this.bTR) {
            this.Eq.removeMessages(1024);
            this.bTR = true;
        }
    }

    public void Eq() {
        if (this.rJU) {
            this.Eq.removeMessages(1024);
            this.Eq.sendEmptyMessage(1024);
            this.bTR = false;
        }
    }

    public boolean Is() {
        return this.rJU;
    }

    public void eV() {
        this.Eq.removeMessages(1024);
        this.rJU = false;
        this.Da = true;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.eV;
        if (is != null) {
            is.iEF.vW();
        }
    }

    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1024) {
            int i = this.nO;
            int i2 = this.PLq;
            int i3 = i - i2;
            this.eV.iEF.Is(((long) i2) * 1000);
            ySz.Is("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.PLq + ", mRemainTimeInSeconds=" + i3);
            if (i3 > 0) {
                Activity activity = this.eV.Vf;
                if (activity instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) activity).vDE(((long) this.PLq) * 1000, (long) this.nO);
                }
                nO nOVar = this.eV.SSI;
                boolean z = false;
                if (!(nOVar == null || nOVar.Is() == null)) {
                    this.eV.SSI.Is().setTime(String.valueOf(i3), this.PLq, 0, false);
                }
                if (this.EM.hD()) {
                    nO nOVar2 = this.eV.SSI;
                    if (nOVar2 != null) {
                        if (nOVar2.VH() && this.eAq > 0) {
                            z = true;
                        }
                        this.VH = z;
                    }
                    if (!this.VH || this.PLq < this.eAq || this.eV.vDE.SFV() == 5 || this.eV.vDE.SFV() == 33) {
                        this.eV.jT.Is(String.valueOf(i3), (CharSequence) null);
                    } else {
                        this.eV.Is(true);
                        this.eV.jT.Is(String.valueOf(i3), TTAdDislikeToast.getSkipText());
                        this.eV.jT.eV(true);
                    }
                } else if (this.EM.FDC() && (this.eV.SSI.VH() || this.eV.vDE.aQC())) {
                    Activity activity2 = this.eV.Vf;
                    if (activity2 instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) activity2).Eq(this.PLq);
                    }
                    this.eV.jT.EM(true);
                    this.eV.jT.Is(String.valueOf(i3), (CharSequence) null);
                }
                this.PLq++;
                if (this.eV.iEF.Eq()) {
                    hi CJq = this.eV.vDE.CJq();
                    if (CJq != null) {
                        float Is2 = CJq.Is();
                        this.Is = Is2;
                        if (Is2 <= 0.0f) {
                            this.Is = 1.0f;
                        }
                    }
                } else {
                    this.Is = 1.0f;
                }
                int i4 = (int) (1000.0f / this.Is);
                ySz.Is("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i4)));
                this.Eq.sendEmptyMessageDelayed(message.what, (long) i4);
            }
        }
        return true;
    }

    public void vDE() {
        this.Eq.sendEmptyMessage(1024);
        this.bTR = false;
    }

    public void Is(long j) {
        int ceil = (int) Math.ceil(((double) j) / 1000.0d);
        if (this.bTR && !this.Da) {
            this.PLq = ceil;
            Eq();
        } else if (!this.rJU && !this.Da) {
            this.PLq = ceil;
            this.rJU = true;
            vDE();
        }
    }

    public void Is(int i) {
        ySz.Is("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i)));
        if (i == 1) {
            Eq();
        } else if (i == 2) {
            EM();
        } else if (i == 3 || i == 4) {
            eV();
        }
    }
}
