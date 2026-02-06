package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.core.eAq.Eq.Is;
import com.bytedance.sdk.openadsdk.core.model.HO;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O0OOoO.C3798Wja3o2vx62;
import oOOO0O0O.o0O0OOoo.eyd3OXAZgV;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public class vZ {
    private static volatile vZ Is;
    /* access modifiers changed from: private */
    public final List<vDE> EM = Collections.synchronizedList(new ArrayList());
    private final AtomicBoolean Eq = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public Da eV;
    private final SSI.Is rJU = new SSI.Is() {
        public void Is(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (vZ.this.eV == null) {
                    vZ vZVar = vZ.this;
                    Da unused = vZVar.eV = new vDE("net connect task", vZVar.EM);
                }
                VH.Is().post(vZ.this.eV);
            }
        }
    };
    /* access modifiers changed from: private */
    public final Context vDE;

    public static class Eq implements PAGRewardedAdLoadListener {
        /* access modifiers changed from: private */
        public final com.bytedance.sdk.openadsdk.core.model.Is EM;
        private final AtomicInteger Eq;
        private final PAGRewardedAdLoadListener Is;
        private final AtomicBoolean vDE;

        public void onError(int i, String str) {
            if (this.Eq.decrementAndGet() <= 0 && this.Is != null && this.vDE.compareAndSet(false, true)) {
                this.Is.onError(i, str);
                com.bytedance.sdk.openadsdk.sWS.Eq.Is("choose_ad_load_error", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                    @Nullable
                    public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", Eq.this.EM.vDE());
                        return EM.vDE().Is("choose_ad_load_error").vDE(jSONObject.toString());
                    }
                });
            }
        }

        private Eq(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.Is is) {
            this.vDE = new AtomicBoolean(false);
            this.Is = pAGRewardedAdLoadListener;
            this.EM = is;
            this.Eq = new AtomicInteger(Is());
        }

        private int Is() {
            if (!this.EM.rJU()) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.EM.eV().size(); i2++) {
                feP fep = this.EM.eV().get(i2);
                if (!(fep == null || com.bytedance.sdk.openadsdk.core.model.SSI.Eq(fep) || fep.Zs() == null)) {
                    i++;
                }
            }
            return i;
        }

        /* renamed from: Is */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.Eq.decrementAndGet();
            if (this.Is != null && this.vDE.compareAndSet(false, true)) {
                this.Is.onAdLoaded(pAGRewardedAd);
            }
        }
    }

    public static class Is implements PAGRewardedAdLoadListener {
        private final PAGRewardedAdLoadListener EM;
        private final com.bytedance.sdk.openadsdk.core.model.Is Eq;
        private final Context Is;
        private final boolean eV;
        private final AdSlot vDE;

        public Is(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z) {
            this.Is = context;
            this.vDE = adSlot;
            this.Eq = is;
            this.EM = pAGRewardedAdLoadListener;
            this.eV = z;
        }

        /* renamed from: Is */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            vZ.Is(this.Is).Is(this.vDE, this.Eq, this.EM, pAGRewardedAd, this.eV);
        }

        public void onError(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.EM;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }
    }

    public static class vDE extends Da {
        final com.bytedance.sdk.openadsdk.core.model.Is Eq;
        final feP Is;
        final AdSlot vDE;

        public vDE(feP fep, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is) {
            super("Reward Task");
            this.Is = fep;
            this.vDE = adSlot;
            this.Eq = is;
        }

        public void run() {
            feP fep = this.Is;
            if (fep != null && fep.Zs() != null) {
                com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Is.sEn())).eyd3OXAZgV(), this.Is);
                Is2.Is("material_meta", this.Is);
                Is2.Is("ad_slot", this.vDE);
                com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is2, new eyd3OXAZgV() {
                    public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i, String str) {
                    }

                    public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i) {
                        eAq Is2 = eAq.Is(uQ.Is());
                        vDE vde = vDE.this;
                        Is2.Is(vde.vDE, vde.Eq);
                    }
                });
            }
        }
    }

    private vZ(Context context) {
        this.vDE = context == null ? uQ.Is() : context.getApplicationContext();
        vDE();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.eV != null) {
            try {
                VH.Is().removeCallbacks(this.eV);
            } catch (Exception unused) {
            }
            this.eV = null;
        }
        Eq();
    }

    private void Eq() {
        if (this.Eq.get()) {
            this.Eq.set(false);
            try {
                SSI.Is(this.rJU);
            } catch (Exception unused) {
            }
        }
    }

    private void vDE(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.Is Is2;
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) || (Is2 = eAq.Is(this.vDE).Is(adSlot.getCodeId(), true)) == null || !Is2.rJU()) {
            Is(adSlot, false, pAGRewardedAdLoadListener);
            return;
        }
        feP bTR = Is2.bTR();
        for (feP next : Is2.eV()) {
            if (next.yy() == null) {
                next.Is(adSlot);
            }
        }
        sWS sws = new sWS(this.vDE, Is2, adSlot);
        if (!Is2.Da() && !com.bytedance.sdk.openadsdk.core.model.SSI.Eq(bTR)) {
            sws.vDE();
        }
        if (pAGRewardedAdLoadListener != null) {
            if (!Is2.Da() && uQ.EM().ID() == 0) {
                Is(adSlot, Is2, pAGRewardedAdLoadListener, (PAGRewardedAd) sws.Is(), true);
            }
            Eq eq = new Eq(new Is(this.vDE, adSlot, Is2, pAGRewardedAdLoadListener, true), Is2);
            for (int i = 0; i < Is2.eV().size(); i++) {
                Is(Is2.eV().get(i), adSlot, eq, sws, Is2.Da());
                if (Is2.Bm()) {
                    break;
                }
            }
        }
        for (final int i2 = 0; i2 < Is2.eV().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(Is2.eV().get(i2), (Is.C0080Is) new Is.C0080Is() {
                public void Is(boolean z) {
                    ySz.Is("RewardVideoLoadManager", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
                }
            });
        }
    }

    public static vZ Is(Context context) {
        if (Is == null) {
            synchronized (vZ.class) {
                try {
                    if (Is == null) {
                        Is = new vZ(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is(AdSlot adSlot) {
        if (adSlot != null && !TextUtils.isEmpty(adSlot.getCodeId()) && TextUtils.isEmpty(adSlot.getBidAdm()) && eAq.Is(this.vDE).Is(adSlot.getCodeId(), false) == null) {
            Is(adSlot, true, (PAGRewardedAdLoadListener) null);
        }
    }

    public void Is(String str, feP fep) {
        eAq.Is(this.vDE).Is(str, fep);
    }

    public void Is() {
        try {
            eAq.Is(this.vDE).Is();
        } catch (Throwable unused) {
        }
    }

    public void Is(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        vDE(adSlot, pAGRewardedAdLoadListener);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (com.bytedance.sdk.openadsdk.core.uQ.EM().ID() != 1) goto L_0x0011;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0018  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(com.bytedance.sdk.openadsdk.core.model.feP r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.vZ.Eq r6, final com.bytedance.sdk.openadsdk.component.reward.sWS r7, final boolean r8) {
        /*
            r3 = this;
            r0 = 0
            if (r6 == 0) goto L_0x0011
            r1 = 1
            if (r8 != 0) goto L_0x0012
            com.bytedance.sdk.openadsdk.core.settings.rJU r2 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            int r2 = r2.ID()
            if (r2 != r1) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r1 = r0
        L_0x0012:
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.SSI.Eq(r4)
            if (r2 != 0) goto L_0x003d
            int r1 = r4.sEn()
            oOOO0O0O.o0O0OOo.Wja3o2vx62 r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            oOOO0O0O.o0O0OoO0.Wja3o2vx62 r1 = (oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62) r1
            java.lang.String r1 = r1.eyd3OXAZgV()
            com.bytedance.sdk.openadsdk.core.eAq.Is.vDE r1 = com.bytedance.sdk.openadsdk.core.model.feP.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r4)
            java.lang.String r2 = "material_meta"
            r1.Is(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.Is(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.vZ$2 r4 = new com.bytedance.sdk.openadsdk.component.reward.vZ$2
            r4.<init>(r6, r8, r7)
            com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(r1, r4)
            goto L_0x003e
        L_0x003d:
            r0 = r1
        L_0x003e:
            if (r0 == 0) goto L_0x0047
            com.bytedance.sdk.openadsdk.component.reward.Da r4 = r7.Is()
            r6.onAdLoaded(r4)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.vZ.Is(com.bytedance.sdk.openadsdk.core.model.feP, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.vZ$Eq, com.bytedance.sdk.openadsdk.component.reward.sWS, boolean):void");
    }

    private void Is(AdSlot adSlot, boolean z, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (sWS.EM()) {
            C3798Wja3o2vx62.HISPj7KHQ7(adSlot.getBidAdm());
        }
        final long currentTimeMillis = System.currentTimeMillis();
        Xfp xfp = new Xfp();
        xfp.vDE = z ? 2 : 1;
        if (uQ.EM().PLq(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            xfp.VH = 2;
        }
        final boolean z2 = z;
        final PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
        final AdSlot adSlot2 = adSlot;
        uQ.Eq().Is(adSlot, xfp, 7, new ySz.Is() {
            public void Is(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener;
                if (!z2 && (pAGRewardedAdLoadListener = pAGRewardedAdLoadListener2) != null) {
                    pAGRewardedAdLoadListener.onError(i, str);
                }
            }

            public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, com.bytedance.sdk.openadsdk.core.model.Eq eq) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener;
                if (is.eV() != null && !is.eV().isEmpty()) {
                    sWS sws = new sWS(vZ.this.vDE, is, adSlot2);
                    if (!z2) {
                        if (!TextUtils.isEmpty(adSlot2.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.ySz.Is.EM.Is().Is(is.eV().isEmpty() ? null : is.eV().get(0));
                            com.bytedance.sdk.openadsdk.sWS.Eq.Is(is.bTR(), System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!is.Da() && pAGRewardedAdLoadListener2 != null && uQ.EM().ID() == 0) {
                            vZ.this.Is(adSlot2, is, pAGRewardedAdLoadListener2, (PAGRewardedAd) sws.Is(), false);
                        }
                    }
                    com.bytedance.sdk.openadsdk.vZ.Is.Is().Is(is.bTR());
                    Eq eq2 = new Eq(new Is(vZ.this.vDE, adSlot2, is, pAGRewardedAdLoadListener2, false), is);
                    Is(is);
                    int i = 0;
                    while (i < is.eV().size()) {
                        feP fep = is.eV().get(i);
                        int SFV = fep.SFV();
                        if (i == 0 && SFV == 43) {
                            fep.Zs().OooOo0(0);
                        }
                        vZ.this.Is(is, fep, sws, adSlot2, z2, eq2, is.Da());
                        if (!is.Bm() || SFV == 43) {
                            i++;
                        } else {
                            return;
                        }
                    }
                } else if (!z2 && (pAGRewardedAdLoadListener = pAGRewardedAdLoadListener2) != null) {
                    pAGRewardedAdLoadListener.onError(-3, com.bytedance.sdk.openadsdk.core.Da.Is(-3));
                    eq.Is(-3);
                    com.bytedance.sdk.openadsdk.core.model.Eq.Is(eq);
                }
            }

            private void Is(com.bytedance.sdk.openadsdk.core.model.Is is) {
                HO YWK = is.YWK();
                int i = is.Bm() ? 10 : 1;
                if (YWK != null) {
                    i = YWK.YWK();
                }
                final int i2 = 0;
                while (i2 < is.eV().size()) {
                    feP fep = is.eV().get(i2);
                    if (i2 < i) {
                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(fep, (Is.C0080Is) new Is.C0080Is() {
                            public void Is(boolean z) {
                                com.bytedance.sdk.component.utils.ySz.Is("RewardVideoLoadManager", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
                            }
                        });
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        });
    }

    private void vDE(AdSlot adSlot) {
        if (eV.vDE() == 2) {
            eAq.Is(this.vDE).Is(adSlot.getCodeId());
        }
    }

    private void vDE() {
        if (!this.Eq.get()) {
            this.Eq.set(true);
            SSI.Is(this.rJU, this.vDE);
        }
    }

    /* access modifiers changed from: private */
    public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, feP fep, sWS sws, AdSlot adSlot, boolean z, Eq eq, boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.Is is2 = is;
        feP fep2 = fep;
        AdSlot adSlot2 = adSlot;
        Eq eq2 = eq;
        boolean z3 = true;
        if (!z || com.bytedance.sdk.openadsdk.core.model.SSI.Eq(fep) || uQ.EM().SSI(adSlot.getCodeId()).EM != 1 || ID.EM(this.vDE)) {
            boolean z4 = false;
            if (eq2 == null || (!z2 && uQ.EM().ID() != 1)) {
                z3 = false;
            }
            if (!com.bytedance.sdk.openadsdk.core.model.SSI.Eq(fep)) {
                if (fep.Zs() != null) {
                    com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(fep.sEn())).eyd3OXAZgV(), fep);
                    Is2.Is("material_meta", fep);
                    Is2.Is("ad_slot", adSlot2);
                    final sWS sws2 = sws;
                    final boolean z5 = z;
                    final AdSlot adSlot3 = adSlot;
                    final com.bytedance.sdk.openadsdk.core.model.Is is3 = is;
                    final Eq eq3 = eq;
                    final boolean z6 = z2;
                    com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is2, new eyd3OXAZgV() {
                        public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i) {
                            sws2.vDE();
                            if (z5) {
                                eAq.Is(vZ.this.vDE).Is(adSlot3, is3);
                            } else if (eq3 == null) {
                            } else {
                                if (z6 || uQ.EM().ID() == 1) {
                                    eq3.onAdLoaded((PAGRewardedAd) sws2.Is());
                                }
                            }
                        }

                        public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i, String str) {
                            if (eq3 == null) {
                                return;
                            }
                            if (z6 || uQ.EM().ID() == 1) {
                                eq3.onError(i, str);
                            }
                        }
                    });
                } else {
                    z4 = z3;
                }
                z3 = z4;
            } else if (z) {
                eAq.Is(this.vDE).Is(adSlot2, is);
            }
            if (z3) {
                eq2.onAdLoaded(sws.Is());
                return;
            }
            return;
        }
        Is(new vDE(fep, adSlot2, is));
    }

    /* access modifiers changed from: private */
    public void Is(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, boolean z) {
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
        int vDE2 = eV.vDE();
        if (z) {
            if (vDE2 == 2) {
                vDE(adSlot);
            } else if (vDE2 == 1) {
                eAq.Is(this.vDE).Is(adSlot.getCodeId(), (feP) null);
            }
        } else if (vDE2 == 2) {
            eAq.Is(this.vDE).Is(adSlot, is);
            vDE(adSlot);
        }
    }

    private void Is(vDE vde) {
        if (vde != null) {
            if (this.EM.size() > 0) {
                this.EM.remove(0);
            }
            this.EM.add(vde);
        }
    }
}
