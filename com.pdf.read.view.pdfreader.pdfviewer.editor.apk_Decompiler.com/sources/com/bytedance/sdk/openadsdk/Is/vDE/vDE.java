package com.bytedance.sdk.openadsdk.Is.vDE;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.YWK;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.vDE.Is;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3790HISPj7KHQ7;
import oOOO0O0O.o0O0OOO.C3792Wja3o2vx62;

public class vDE extends Da implements C3790HISPj7KHQ7, C3792Wja3o2vx62, Is.C0089Is {
    private Eq Da;
    private boolean PLq = true;
    /* access modifiers changed from: private */
    public final Is VH;
    private AdSlot eAq;
    private boolean nO = false;
    private long vZ;

    public vDE(@NonNull Context context, @NonNull feP fep, int i, AdSlot adSlot) {
        super(context, fep, i, true);
        this.eV = i;
        this.eAq = adSlot;
        this.VH = new Is();
        Is(this.rJU);
        Is("embeded_ad");
        this.EM.Is(this);
    }

    public View eV() {
        rJU rju;
        feP fep = this.vDE;
        if (!(fep == null || this.Eq == null)) {
            if (feP.eV(fep)) {
                try {
                    rju = new rJU(this.Eq, this.vDE, this.Is.Is());
                    feP fep2 = this.vDE;
                    if (fep2 != null && fep2.sZy()) {
                        com.bytedance.sdk.openadsdk.core.PLq.rJU Is = rju.Is((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        Is is = this.EM;
                        if (is != null) {
                            is.Is(Is);
                        }
                    }
                    this.Is.Is((C3788BsUTWEAMAI) rju.getNativeVideoController());
                    Is is2 = this.EM;
                    if (is2 != null) {
                        is2.Is(rju);
                    }
                    rju.setVideoAdClickListenerTTNativeAd(this);
                    rju.setAdCreativeClickListener(new rJU.Is() {
                        public void Is(View view, int i) {
                            YWK ywk = vDE.this.Is;
                            if (ywk != null) {
                                ywk.Is(view, i);
                            }
                        }
                    });
                    rju.setControllerStatusCallBack(new rJU.vDE() {
                        public void Is(boolean z, long j, long j2, long j3, boolean z2) {
                            vDE.this.VH.Is = z;
                            vDE.this.VH.eV = j;
                            vDE.this.VH.rJU = j2;
                            vDE.this.VH.bTR = j3;
                            vDE.this.VH.EM = z2;
                        }
                    });
                    rju.setVideoAdLoadListener(this);
                    rju.setVideoAdInteractionListener(this);
                    if (5 == this.eV) {
                        rju.setIsAutoPlay(this.nO ? this.eAq.isAutoPlay() : this.PLq);
                    } else {
                        rju.setIsAutoPlay(this.PLq);
                    }
                    rju.Is(uQ.EM().vDE(String.valueOf(this.rJU)), "feedGetAdView");
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                }
                if (!feP.eV(this.vDE) && rju != null && rju.Is(0, true, false)) {
                    return rju;
                }
                ApmHelper.reportCustomError(this.vDE.sLi() + "," + rju, "getAdView null", new RuntimeException());
            }
            rju = null;
            if (!feP.eV(this.vDE)) {
            }
            ApmHelper.reportCustomError(this.vDE.sLi() + "," + rju, "getAdView null", new RuntimeException());
        }
        return null;
    }

    public void g_() {
        Eq eq = this.Da;
        if (eq != null) {
            eq.Is(this);
        }
    }

    public void h_() {
        Eq eq = this.Da;
        if (eq != null) {
            eq.vDE(this);
        }
    }

    public void i_() {
    }

    public void j_() {
        Eq eq = this.Da;
        if (eq != null) {
            eq.Eq(this);
        }
    }

    public Is rJU() {
        return this.VH;
    }

    public void showPrivacyActivity() {
        Is is = this.EM;
        if (is != null) {
            is.eAq();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0050, code lost:
        if (com.bytedance.sdk.openadsdk.utils.sp.rJU(r0) != false) goto L_0x0052;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(int r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            int r5 = r0.vDE((int) r5)
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.uQ.Is()
            int r0 = com.bytedance.sdk.component.utils.ID.Eq(r0)
            r1 = 3
            r2 = 0
            if (r1 != r5) goto L_0x0019
            r4.nO = r2
            r4.PLq = r2
            goto L_0x0054
        L_0x0019:
            r1 = 1
            if (r1 != r5) goto L_0x0025
            boolean r3 = com.bytedance.sdk.openadsdk.utils.sp.EM((int) r0)
            if (r3 == 0) goto L_0x0025
            r4.nO = r2
            goto L_0x0052
        L_0x0025:
            r3 = 2
            if (r3 != r5) goto L_0x003d
            boolean r5 = com.bytedance.sdk.openadsdk.utils.sp.eV((int) r0)
            if (r5 != 0) goto L_0x003a
            boolean r5 = com.bytedance.sdk.openadsdk.utils.sp.EM((int) r0)
            if (r5 != 0) goto L_0x003a
            boolean r5 = com.bytedance.sdk.openadsdk.utils.sp.rJU((int) r0)
            if (r5 == 0) goto L_0x0054
        L_0x003a:
            r4.nO = r2
            goto L_0x0052
        L_0x003d:
            r2 = 4
            if (r2 != r5) goto L_0x0043
            r4.nO = r1
            goto L_0x0054
        L_0x0043:
            r2 = 5
            if (r2 != r5) goto L_0x0054
            boolean r5 = com.bytedance.sdk.openadsdk.utils.sp.EM((int) r0)
            if (r5 != 0) goto L_0x0052
            boolean r5 = com.bytedance.sdk.openadsdk.utils.sp.rJU((int) r0)
            if (r5 == 0) goto L_0x0054
        L_0x0052:
            r4.PLq = r1
        L_0x0054:
            com.bytedance.sdk.openadsdk.Is.vDE.Is r5 = r4.EM
            if (r5 == 0) goto L_0x005d
            boolean r0 = r4.nO
            r5.Is((boolean) r0)
        L_0x005d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.Is.vDE.vDE.Is(int):void");
    }

    public vDE(@NonNull Context context, @NonNull feP fep, int i, AdSlot adSlot, Is is, YWK ywk) {
        super(context, fep, i, false);
        this.EM = is;
        this.Is = ywk;
        this.eV = i;
        this.eAq = adSlot;
        this.VH = new Is();
        Is(this.rJU);
        Is("embeded_ad");
        is.Is(this);
    }

    public void Is(Eq eq) {
        this.Da = eq;
    }

    public void Is(int i, int i2) {
        Eq eq = this.Da;
        if (eq != null) {
            eq.Is(i, i2);
        }
    }

    public void Is(long j, long j2) {
        this.vZ = j;
    }

    public void Is(String str) {
        super.Is(str);
    }
}
