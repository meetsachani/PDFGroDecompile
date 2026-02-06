package com.bytedance.sdk.openadsdk.component.Da;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.core.eAq.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;

public class Eq implements Is.C0087Is {
    private vDE EM;
    private feP Eq;
    private Context Is;
    private boolean eV = false;
    private FrameLayout vDE;

    public Eq(Context context) {
        this.Is = context.getApplicationContext();
    }

    public long Bm() {
        vDE vde = this.EM;
        if (vde != null) {
            return vde.bTR();
        }
        return 0;
    }

    public void Da() {
        try {
            if (eV()) {
                this.EM.vDE();
            }
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenVideoManager", "open_ad", OooOOO0.OooO0o0(th, new StringBuilder("AppOpenVideoManager onPause throw Exception :")));
        }
    }

    public boolean EM() {
        vDE vde = this.EM;
        return (vde == null || vde.PLq() == null || !this.EM.PLq().vDE()) ? false : true;
    }

    public boolean Eq() {
        return this.eV;
    }

    public void Is(FrameLayout frameLayout, feP fep) {
        this.vDE = frameLayout;
        this.Eq = fep;
        this.EM = new vDE(this.Is, frameLayout, fep);
    }

    public void PLq() {
        vDE vde = this.EM;
        if (vde != null) {
            vde.Eq();
        }
    }

    public void VH() {
        try {
            if (rJU()) {
                PLq();
            }
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public boolean bTR() {
        vDE vde = this.EM;
        return vde != null && vde.Bm();
    }

    public void eAq() {
        vDE vde = this.EM;
        if (vde != null) {
            this.Is = null;
            vde.EM();
            this.EM = null;
        }
    }

    public boolean eV() {
        vDE vde = this.EM;
        return (vde == null || vde.PLq() == null || !this.EM.PLq().rJU()) ? false : true;
    }

    public long getVideoProgress() {
        return vZ();
    }

    public void nO() {
        vDE vde = this.EM;
        if (vde != null) {
            vde.EM();
            this.EM = null;
        }
    }

    public boolean rJU() {
        vDE vde = this.EM;
        return (vde == null || vde.PLq() == null || !this.EM.PLq().bTR()) ? false : true;
    }

    public long sWS() {
        vDE vde = this.EM;
        if (vde == null) {
            return 0;
        }
        return this.EM.bTR() + vde.VH();
    }

    public vDE vDE() {
        return this.EM;
    }

    public long vZ() {
        vDE vde = this.EM;
        if (vde != null) {
            return vde.rJU();
        }
        return 0;
    }

    public boolean Is() {
        vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(0)).cWbN6pumKk(), this.Eq);
        Is2.vDE(this.Eq.GVh());
        Is2.vDE(this.vDE.getWidth());
        Is2.Eq(this.vDE.getHeight());
        Is2.Eq(this.Eq.TO());
        Is2.Is(0);
        Is2.Is(true);
        return this.EM.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
    }

    public void Is(boolean z) {
        this.eV = z;
    }

    public void Is(C3794eyd3OXAZgV eyd3oxazgv) {
        vDE vde = this.EM;
        if (vde != null) {
            vde.Is(eyd3oxazgv);
        }
    }

    public boolean Is(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.Is is, feP fep) {
        Is(frameLayout, fep);
        Is((C3794eyd3OXAZgV) is);
        try {
            return Is();
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenVideoManager", "open_ad", OooOOO0.OooO0o0(th, new StringBuilder("ttAppOpenAd playVideo error: ")));
            return false;
        }
    }

    public boolean Is(float f) {
        try {
            vDE vde = this.EM;
            if (vde != null) {
                return vde.Is(f);
            }
            return false;
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenVideoManager", "open_ad", OooOOO0.OooO0o0(th, new StringBuilder("setPlaybackSpeed error: ")));
            return false;
        }
    }

    public void Is(int i) {
        if (this.EM != null) {
            sWS.Is is = new sWS.Is();
            is.vDE(vZ());
            is.EM(sWS());
            is.Eq(Bm());
            is.Eq(i);
            is.EM(this.EM.Da());
            is.Is(this.EM.uQ());
            this.EM.Is(is);
        }
    }
}
