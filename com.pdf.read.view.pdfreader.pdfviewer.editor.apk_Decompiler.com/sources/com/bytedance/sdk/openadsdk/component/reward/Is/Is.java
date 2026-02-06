package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.common.vZ;
import com.bytedance.sdk.openadsdk.component.reward.PLq;
import com.bytedance.sdk.openadsdk.component.reward.top.Eq;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.eAq;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.VH;
import java.util.concurrent.atomic.AtomicBoolean;

public class Is {
    public boolean AE;
    public final VH Ayh;
    public final AtomicBoolean Bm = new AtomicBoolean(false);
    public int Da = 0;
    public final Da DaZ;
    public boolean Dr;
    public final AtomicBoolean Dv = new AtomicBoolean(false);
    public final boolean EM;
    public final boolean Eq;
    public final AtomicBoolean HO = new AtomicBoolean(false);
    public long Hnc = 0;
    public final AtomicBoolean ID = new AtomicBoolean(false);
    public final int Is;
    public final Bm JB;
    public Eq Jx;
    public final vDE Ki;
    public boolean LD;
    public boolean Lv;
    private long NGr;
    public final boolean OD;
    public final AtomicBoolean PLq = new AtomicBoolean(false);
    @Nullable
    public Da Pal = null;
    public int SFV = 1;
    public final nO SSI;
    public final uQ Tf;
    public int UJ;
    public String UYW;
    public int VH = 0;
    @NonNull
    public final Activity Vf;
    public final EM Xfp;
    public final AtomicBoolean YWK = new AtomicBoolean(false);
    public boolean ZFE;
    public float Zc;
    public final eV Zgl;
    public final rJU aW;
    public final boolean bTR;
    public com.bytedance.sdk.openadsdk.eAq.nO by;
    public boolean cW;
    public final AtomicBoolean eAq = new AtomicBoolean(false);
    public final String eV;
    public com.bytedance.sdk.openadsdk.component.reward.vDE.vDE fbV;
    public final AtomicBoolean feP = new AtomicBoolean(false);
    public final eAq hi;
    @NonNull
    public final YWK iEF;
    @NonNull
    public final vZ jT;
    public boolean lc;
    public Bm mKm;
    public final AtomicBoolean nO = new AtomicBoolean(false);
    public final Context oGK;
    public boolean pM;
    public final zN qE;
    public int qeX;
    public final int rJU;
    public int sIi;
    private long sJ;
    public boolean sO;
    public final AtomicBoolean sWS = new AtomicBoolean(false);
    public PLq sY;
    public final eAq sp;
    public final AtomicBoolean uQ = new AtomicBoolean(false);
    public feP vDE;
    public vZ vH;
    public boolean vNj = false;
    public final Eq vW;
    public final AtomicBoolean vZ = new AtomicBoolean(false);
    public final AtomicBoolean ySz = new AtomicBoolean(false);
    public boolean yy = true;
    public final PLq zN;
    public boolean zcA;

    public Is(@NonNull Activity activity, zN zNVar, @NonNull feP fep, vDE vde, int i) {
        boolean z = false;
        this.Vf = activity;
        this.Ki = vde;
        Context Is2 = uQ.Is();
        this.oGK = Is2;
        this.vDE = fep;
        this.Is = i;
        this.zcA = i == 0 || i == 1;
        this.OD = i == 0 || i == 2;
        this.qE = zNVar;
        z = fep.yy().getDurationSlotType() == 7 ? true : z;
        this.EM = z;
        this.eV = z ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.cW = fep.EM();
        this.bTR = ID.nO(fep);
        int aqf = fep.aqf();
        this.rJU = aqf;
        this.sO = uQ.EM().YWK(String.valueOf(aqf));
        this.Eq = com.bytedance.sdk.openadsdk.core.settings.vZ.eC().vZ(String.valueOf(aqf));
        this.hi = new eAq(this);
        this.sp = i == 2 ? new com.bytedance.sdk.openadsdk.component.reward.view.vZ(this) : fep.EM() ? new eAq(this) : new com.bytedance.sdk.openadsdk.component.reward.view.PLq(this);
        this.Ayh = new VH(this);
        this.iEF = new YWK(this);
        this.Xfp = new EM(this);
        this.DaZ = new Da(this, fep);
        this.SSI = new nO(this);
        this.Tf = new uQ(this);
        this.JB = new Bm(this);
        this.jT = new vZ(this);
        this.Zgl = new eV(this);
        this.zN = new PLq(this);
        this.aW = new rJU(this);
        this.vW = new Eq(this);
        this.by = new com.bytedance.sdk.openadsdk.eAq.nO(Is2);
        this.mKm = com.bytedance.sdk.openadsdk.utils.VH.Is(activity, new VH.Is() {
            public View Is() {
                eAq eaq = Is.this.sp;
                if (eaq != null) {
                    return eaq.nO();
                }
                return null;
            }

            public void vDE() {
                vZ vZVar = Is.this.jT;
                if (vZVar != null) {
                    vZVar.eV();
                }
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r2.Pal;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean EM() {
        /*
            r2 = this;
            boolean r0 = r2.AE
            if (r0 == 0) goto L_0x0014
            com.bytedance.sdk.openadsdk.activity.Da r0 = r2.Pal
            if (r0 == 0) goto L_0x0014
            boolean r1 = r0 instanceof com.bytedance.sdk.openadsdk.activity.eV
            if (r1 == 0) goto L_0x0014
            com.bytedance.sdk.openadsdk.activity.eV r0 = (com.bytedance.sdk.openadsdk.activity.eV) r0
            boolean r0 = r0.Is
            if (r0 != 0) goto L_0x0014
            r0 = 0
            goto L_0x0015
        L_0x0014:
            r0 = 1
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.Is.EM():boolean");
    }

    public long Eq() {
        return (SystemClock.elapsedRealtime() - this.NGr) + this.sJ;
    }

    public void Is(boolean z) {
        this.lc = z;
        this.jT.EM(z);
    }

    public void vDE() {
        if (this.NGr <= 0) {
            this.NGr = SystemClock.elapsedRealtime();
        }
        this.sJ = (SystemClock.elapsedRealtime() - this.NGr) + this.sJ;
    }

    public void Is() {
        this.NGr = SystemClock.elapsedRealtime();
    }
}
