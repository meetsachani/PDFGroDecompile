package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.core.eAq.Eq.Is;
import com.bytedance.sdk.openadsdk.core.model.HO;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O0OOoo.eyd3OXAZgV;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public class eV {
    private static volatile eV Is;
    /* access modifiers changed from: private */
    public final List<Eq> EM = Collections.synchronizedList(new ArrayList());
    private final AtomicBoolean Eq = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public Da eV;
    private final SSI.Is rJU = new SSI.Is() {
        public void Is(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (eV.this.eV == null) {
                    eV eVVar = eV.this;
                    Da unused = eVVar.eV = new vDE("fsv net connect task", eVVar.EM);
                }
                VH.Is().post(eV.this.eV);
            }
        }
    };
    /* access modifiers changed from: private */
    public final Context vDE;

    public static class Eq extends Da {
        final com.bytedance.sdk.openadsdk.core.model.Is Eq;
        final feP Is;
        final AdSlot vDE;

        public Eq(feP fep, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is) {
            super("Fullscreen Task");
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
                        EM Is2 = EM.Is(uQ.Is());
                        Eq eq2 = Eq.this;
                        Is2.Is(eq2.vDE, eq2.Eq);
                    }
                });
            }
        }
    }

    public static class Is implements PAGInterstitialAdLoadListener {
        private final PAGInterstitialAdLoadListener EM;
        private final com.bytedance.sdk.openadsdk.core.model.Is Eq;
        private final Context Is;
        private final boolean eV;
        private final AdSlot vDE;

        public Is(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z) {
            this.Is = context;
            this.vDE = adSlot;
            this.Eq = is;
            this.EM = pAGInterstitialAdLoadListener;
            this.eV = z;
        }

        /* renamed from: Is */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            eV.Is(this.Is).Is(this.vDE, this.Eq, this.EM, pAGInterstitialAd, this.eV);
        }

        public void onError(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.EM;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i, str);
            }
        }
    }

    public static class vDE implements PAGInterstitialAdLoadListener {
        /* access modifiers changed from: private */
        public final com.bytedance.sdk.openadsdk.core.model.Is EM;
        private final AtomicInteger Eq;
        private final PAGInterstitialAdLoadListener Is;
        private final AtomicBoolean vDE;

        public void onError(int i, String str) {
            if (this.Eq.decrementAndGet() <= 0 && this.vDE.compareAndSet(false, true)) {
                this.Is.onError(i, str);
                com.bytedance.sdk.openadsdk.sWS.Eq.Is("choose_ad_load_error", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                    @Nullable
                    public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", vDE.this.EM.vDE());
                        return EM.vDE().Is("choose_ad_load_error").vDE(jSONObject.toString());
                    }
                });
            }
        }

        private vDE(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.Is is) {
            this.vDE = new AtomicBoolean(false);
            this.Is = pAGInterstitialAdLoadListener;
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
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.Eq.decrementAndGet();
            if (this.Is != null && this.vDE.compareAndSet(false, true)) {
                this.Is.onAdLoaded(pAGInterstitialAd);
            }
        }
    }

    private eV(Context context) {
        this.vDE = context == null ? uQ.Is() : context.getApplicationContext();
        Eq();
    }

    private void EM() {
        if (this.Eq.get()) {
            this.Eq.set(false);
            try {
                SSI.Is(this.rJU);
            } catch (Exception unused) {
            }
        }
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
        EM();
    }

    private void Eq() {
        if (!this.Eq.get()) {
            this.Eq.set(true);
            SSI.Is(this.rJU, this.vDE);
        }
    }

    private void vDE(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.Is Is2;
        AdSlot adSlot2 = adSlot;
        PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
        Zgl vDE2 = Zgl.vDE();
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) || (Is2 = EM.Is(this.vDE).Is(adSlot.getCodeId(), true)) == null || !Is2.rJU()) {
            Is(adSlot2, false, vDE2, pAGInterstitialAdLoadListener2);
            return;
        }
        feP bTR = Is2.bTR();
        for (feP next : Is2.eV()) {
            if (next.yy() == null) {
                next.Is(adSlot2);
            }
        }
        Bm bm = new Bm(this.vDE, Is2);
        if (!Is2.Da() && !com.bytedance.sdk.openadsdk.core.model.SSI.Eq(bTR)) {
            bm.vDE();
        }
        if (pAGInterstitialAdLoadListener2 != null) {
            if (!Is2.Da() && uQ.EM().ID() == 0) {
                Is(adSlot, Is2, pAGInterstitialAdLoadListener, bm.Is(), true);
            }
            vDE vde = new vDE(new Is(this.vDE, adSlot, Is2, pAGInterstitialAdLoadListener, true), Is2);
            for (int i = 0; i < Is2.eV().size(); i++) {
                Is(Is2.eV().get(i), adSlot, vde, vDE2, bm, Is2.Da());
                if (Is2.Bm()) {
                    break;
                }
            }
        }
        for (int i2 = 0; i2 < Is2.eV().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(Is2.eV().get(i2), (Is.C0080Is) new Is.C0080Is() {
                public void Is(boolean z) {
                }
            });
        }
    }

    public static eV Is(Context context) {
        if (Is == null) {
            synchronized (eV.class) {
                try {
                    if (Is == null) {
                        Is = new eV(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is() {
        try {
            EM.Is(this.vDE).Is();
        } catch (Throwable unused) {
        }
    }

    public void Is(AdSlot adSlot) {
        if (adSlot != null && !TextUtils.isEmpty(adSlot.getCodeId()) && TextUtils.isEmpty(adSlot.getBidAdm()) && EM.Is(this.vDE).Is(adSlot.getCodeId(), false) == null) {
            Is(adSlot, true, Zgl.vDE(), (PAGInterstitialAdLoadListener) null);
        }
    }

    public void Is(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        vDE(adSlot, pAGInterstitialAdLoadListener);
    }

    /* access modifiers changed from: private */
    public void Is(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, boolean z) {
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
        int vDE2 = vDE();
        if (z) {
            if (vDE2 == 2) {
                vDE(adSlot);
            } else if (vDE2 == 1) {
                EM.Is(this.vDE).Is(adSlot.getCodeId(), (feP) null);
            }
        } else if (vDE2 == 2) {
            EM.Is(this.vDE).Is(adSlot, is);
            vDE(adSlot);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (com.bytedance.sdk.openadsdk.core.uQ.EM().ID() != 1) goto L_0x0011;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(com.bytedance.sdk.openadsdk.core.model.feP r3, com.bytedance.sdk.openadsdk.AdSlot r4, final com.bytedance.sdk.openadsdk.component.reward.eV.vDE r5, com.bytedance.sdk.openadsdk.utils.Zgl r6, final com.bytedance.sdk.openadsdk.component.reward.Bm r7, final boolean r8) {
        /*
            r2 = this;
            r6 = 0
            if (r5 == 0) goto L_0x0011
            r0 = 1
            if (r8 != 0) goto L_0x0012
            com.bytedance.sdk.openadsdk.core.settings.rJU r1 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            int r1 = r1.ID()
            if (r1 != r0) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r0 = r6
        L_0x0012:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.SSI.Eq(r3)
            if (r1 != 0) goto L_0x0043
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.feP.eV((com.bytedance.sdk.openadsdk.core.model.feP) r3)
            if (r1 == 0) goto L_0x0043
            int r0 = r3.sEn()
            oOOO0O0O.o0O0OOo.Wja3o2vx62 r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            oOOO0O0O.o0O0OoO0.Wja3o2vx62 r0 = (oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62) r0
            java.lang.String r0 = r0.eyd3OXAZgV()
            com.bytedance.sdk.openadsdk.core.eAq.Is.vDE r0 = com.bytedance.sdk.openadsdk.core.model.feP.Is((java.lang.String) r0, (com.bytedance.sdk.openadsdk.core.model.feP) r3)
            java.lang.String r1 = "material_meta"
            r0.Is(r1, r3)
            java.lang.String r3 = "ad_slot"
            r0.Is(r3, r4)
            com.bytedance.sdk.openadsdk.component.reward.eV$2 r3 = new com.bytedance.sdk.openadsdk.component.reward.eV$2
            r3.<init>(r5, r8, r7)
            com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(r0, r3)
            goto L_0x0044
        L_0x0043:
            r6 = r0
        L_0x0044:
            if (r6 == 0) goto L_0x004d
            com.bytedance.sdk.openadsdk.component.reward.rJU r3 = r7.Is()
            r5.onAdLoaded(r3)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.eV.Is(com.bytedance.sdk.openadsdk.core.model.feP, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.eV$vDE, com.bytedance.sdk.openadsdk.utils.Zgl, com.bytedance.sdk.openadsdk.component.reward.Bm, boolean):void");
    }

    private void vDE(AdSlot adSlot) {
        if (vDE() == 2) {
            EM.Is(this.vDE).Is(adSlot.getCodeId());
        }
    }

    public static int vDE() {
        return com.bytedance.sdk.openadsdk.feP.Is.Is("ivrv_load_ad_cache_strategy", 0);
    }

    private void Is(AdSlot adSlot, boolean z, Zgl zgl, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long currentTimeMillis = System.currentTimeMillis();
        Xfp xfp = new Xfp();
        xfp.Eq = z ? 2 : 1;
        if (uQ.EM().PLq(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            xfp.VH = 2;
        }
        final boolean z2 = z;
        final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
        final AdSlot adSlot2 = adSlot;
        final Zgl zgl2 = zgl;
        uQ.Eq().Is(adSlot, xfp, 8, new ySz.Is() {
            public void Is(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener;
                if (!z2 && (pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener2) != null) {
                    pAGInterstitialAdLoadListener.onError(i, str);
                }
            }

            public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, com.bytedance.sdk.openadsdk.core.model.Eq eq) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener;
                com.bytedance.sdk.openadsdk.core.model.Is is2 = is;
                if (is.eV() != null && !is.eV().isEmpty()) {
                    Bm bm = new Bm(eV.this.vDE, is2);
                    int i = 0;
                    if (!z2) {
                        if (!TextUtils.isEmpty(adSlot2.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.ySz.Is.EM.Is().Is(is.eV().isEmpty() ? null : is.eV().get(0));
                            com.bytedance.sdk.openadsdk.sWS.Eq.Is(is.bTR(), System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!is.Da() && pAGInterstitialAdLoadListener2 != null && uQ.EM().ID() == 0) {
                            eV.this.Is(adSlot2, is, pAGInterstitialAdLoadListener2, bm.Is(), false);
                        }
                    }
                    com.bytedance.sdk.openadsdk.vZ.Is.Is().Is(is.bTR());
                    vDE vde = new vDE(new Is(eV.this.vDE, adSlot2, is, pAGInterstitialAdLoadListener2, false), is2);
                    Is(is);
                    int i2 = 0;
                    while (i2 < is.eV().size()) {
                        feP fep = is.eV().get(i2);
                        int SFV = fep.SFV();
                        if (i2 == 0 && SFV == 43) {
                            fep.Zs().OooOo0(i);
                        }
                        eV.this.Is(is, fep, bm, adSlot2, z2, zgl2, vde, is.Da());
                        if (!is.Bm() || fep.SFV() == 43) {
                            i2++;
                            i = 0;
                        } else {
                            return;
                        }
                    }
                } else if (!z2 && (pAGInterstitialAdLoadListener = pAGInterstitialAdLoadListener2) != null) {
                    pAGInterstitialAdLoadListener.onError(-3, com.bytedance.sdk.openadsdk.core.Da.Is(-3));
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
                                com.bytedance.sdk.component.utils.ySz.Is("ScreenVideoLoadM", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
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

    /* access modifiers changed from: private */
    public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, feP fep, Bm bm, AdSlot adSlot, boolean z, Zgl zgl, vDE vde, boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.Is is2 = is;
        feP fep2 = fep;
        AdSlot adSlot2 = adSlot;
        vDE vde2 = vde;
        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(fep, (Is.C0080Is) new Is.C0080Is() {
            public void Is(boolean z) {
            }
        });
        boolean z3 = true;
        if (!z || com.bytedance.sdk.openadsdk.core.model.SSI.Eq(fep) || !feP.eV(fep) || uQ.EM().SSI(adSlot.getCodeId()).EM != 1 || ID.EM(this.vDE)) {
            boolean z4 = false;
            if (vde2 == null || (!z2 && uQ.EM().ID() != 1)) {
                z3 = false;
            }
            if (!com.bytedance.sdk.openadsdk.core.model.SSI.Eq(fep)) {
                if (feP.eV(fep)) {
                    if (fep.Zs() != null) {
                        com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(fep.sEn())).eyd3OXAZgV(), fep);
                        Is2.Is("material_meta", fep);
                        Is2.Is("ad_slot", adSlot2);
                        final Bm bm2 = bm;
                        final boolean z5 = z;
                        final AdSlot adSlot3 = adSlot;
                        final com.bytedance.sdk.openadsdk.core.model.Is is3 = is;
                        final vDE vde3 = vde;
                        final boolean z6 = z2;
                        com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is2, new eyd3OXAZgV() {
                            public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i) {
                                bm2.vDE();
                                if (z5) {
                                    EM.Is(eV.this.vDE).Is(adSlot3, is3);
                                } else if (vde3 == null) {
                                } else {
                                    if (z6 || uQ.EM().ID() == 1) {
                                        vde3.onAdLoaded((PAGInterstitialAd) bm2.Is());
                                    }
                                }
                            }

                            public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i, String str) {
                                if (vde3 == null) {
                                    return;
                                }
                                if (z6 || uQ.EM().ID() == 1) {
                                    vde3.onError(i, str);
                                }
                            }
                        });
                    } else {
                        z4 = z3;
                    }
                    z3 = z4;
                } else if (z) {
                    EM.Is(this.vDE).Is(adSlot2, is);
                }
            } else if (z) {
                EM.Is(this.vDE).Is(adSlot2, is);
            }
            if (z3) {
                vde2.onAdLoaded(bm.Is());
                return;
            }
            return;
        }
        Is(new Eq(fep, adSlot2, is));
    }

    private void Is(Eq eq) {
        if (eq != null) {
            if (this.EM.size() > 0) {
                this.EM.remove(0);
            }
            this.EM.add(eq);
        }
    }

    public void Is(String str, feP fep) {
        EM.Is(this.vDE).Is(str, fep);
    }
}
