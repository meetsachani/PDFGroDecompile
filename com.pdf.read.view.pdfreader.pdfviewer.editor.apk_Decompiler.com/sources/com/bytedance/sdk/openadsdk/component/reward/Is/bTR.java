package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.os.Handler;
import android.os.Message;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.component.reward.PLq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.vDE;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.ySz.Is.EM;
import com.bytedance.sdk.openadsdk.ySz.Is.Is;

public class bTR extends nO implements Handler.Callback {
    private final Handler Dv = new Handler(this);
    int EM = 0;
    int Eq = 0;
    boolean Is = false;
    int eV = 0;
    boolean rJU = false;
    long vDE = 0;

    public bTR(Is is) {
        super(is);
    }

    /* access modifiers changed from: private */
    public void eAq() {
        boolean z = false;
        boolean z2 = (1.0f - (((float) this.Eq) / ((float) this.EM))) * 100.0f >= ((float) uQ.EM().SSI(String.valueOf(this.PLq.rJU)).rJU);
        int Is2 = uQ.EM().Is(String.valueOf(this.PLq.rJU));
        if (Is2 == 0) {
            Is is = this.uQ;
            boolean rJU2 = is != null ? is.rJU() : false;
            if (this.Bm) {
                rJU2 = true;
            }
            if (z2 && rJU2) {
                z = true;
            }
        } else if (Is2 == 1) {
            z = z2;
        }
        if (z) {
            this.PLq.Ki.vDE(true);
        }
    }

    public void Da() {
        if (this.vZ) {
            this.Dv.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
            this.Dv.removeMessages(600);
        }
    }

    public void EM() {
        vDE vde;
        if (this.vZ) {
            super.EM();
            if (DeviceUtils.bTR() == 0) {
                this.PLq.sO = true;
            }
            Is is = this.PLq;
            if (is.sO) {
                is.jT.vDE(true);
                Eq(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde2 = this.PLq.fbV;
            if ((vde2 == null || (vde = vde2.vZ) == null || !vde.isShowing()) && bTR() > 0) {
                Is(0);
            }
        }
    }

    public void Eq() {
        if (this.vZ) {
            this.bTR = true;
            this.uQ.Is();
            if (SSI.nO(this.VH)) {
                this.PLq.Tf.rJU();
            }
            this.EM = this.VH.YC();
            this.eV = uQ.EM().Is(String.valueOf(this.PLq.rJU), this.VH.hD());
            this.vDE = System.currentTimeMillis();
            if (!this.PLq.AE) {
                Handler handler = this.Dv;
                handler.sendMessage(handler.obtainMessage(DescriptorProtos$Edition.EDITION_LEGACY_VALUE, this.EM, 0));
            }
            this.PLq.Ki.YWK();
            PLq pLq = this.PLq.sY;
            if (pLq != null) {
                pLq.Is((long) this.EM);
            }
        }
    }

    public boolean VH() {
        return this.rJU;
    }

    public int bTR() {
        return this.Eq;
    }

    public void eV() {
        if (this.vZ) {
            super.eV();
            if (SSI.Eq(this.PLq.vDE)) {
                this.PLq.qE.removeMessages(600);
            }
            this.Dv.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        }
    }

    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.bTR && SSI.Eq(this.PLq.vDE) && !this.ID.get()) {
            int i = message.arg1;
            if (i > 0) {
                this.PLq.jT.EM(true);
                int i2 = this.eV - (this.EM - i);
                if (i2 == i) {
                    this.PLq.jT.Is(String.valueOf(i), (CharSequence) null);
                } else if (i2 > 0) {
                    this.PLq.jT.Is(String.valueOf(i), String.format(iEF.Is(this.PLq.Vf.getApplicationContext(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(i2)}));
                } else {
                    this.rJU = true;
                    if (SSI.nO(this.PLq.vDE)) {
                        this.PLq.jT.Eq();
                        this.PLq.jT.eV(true);
                    } else {
                        this.PLq.Dv.set(true);
                        this.PLq.fbV.sWS();
                    }
                }
                Message obtain = Message.obtain();
                obtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                int i3 = i - 1;
                obtain.arg1 = i3;
                this.Dv.sendMessageDelayed(obtain, 1000);
                this.Eq = i3;
            } else {
                this.rJU = true;
                if (!SSI.nO(this.VH) || (SSI.HO(this.VH) && this.uQ.eV())) {
                    this.PLq.jT.EM(false);
                    this.PLq.Dv.set(true);
                    this.PLq.fbV.sWS();
                } else {
                    this.PLq.jT.Eq();
                    this.PLq.jT.eV(true);
                }
                Is is = this.uQ;
                if (is == null || is.eV()) {
                    this.Bm = true;
                }
            }
            eAq();
        }
        return true;
    }

    public void rJU() {
        if (this.vZ && !this.sWS) {
            super.rJU();
            this.Dv.removeCallbacksAndMessages((Object) null);
        }
    }

    public rJU vDE() {
        return new rJU() {
            public void Is() {
                bTR.this.eAq();
            }
        };
    }

    public void Is() {
        if (this.vZ && !this.eAq) {
            super.Is();
        }
    }

    public void Is(boolean z) {
        if (this.YWK != null) {
            try {
                com.bytedance.sdk.openadsdk.ySz.Is.vDE Is2 = EM.Is().Is(this.VH, this.YWK, vDE());
                this.uQ = Is2;
                Is2.Is(this.PLq.Ki);
            } catch (Throwable th) {
                ySz.Eq("RVIVPlayableNewManager", "PreRender injection exception" + th.getMessage());
            }
            if (this.uQ == null) {
                super.Is(z);
            }
        }
    }

    public void Is(int i) {
        this.Eq = i;
    }

    public void Is(long j) {
        if (this.vZ && this.bTR && !this.PLq.PLq.get()) {
            Message obtain = Message.obtain();
            obtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            obtain.arg1 = bTR();
            this.Dv.sendMessageDelayed(obtain, j);
        }
    }
}
