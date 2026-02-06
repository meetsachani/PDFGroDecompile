package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.common.rJU;
import com.bytedance.sdk.openadsdk.core.Da;
import com.bytedance.sdk.openadsdk.core.eAq.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.Eq;
import com.bytedance.sdk.openadsdk.core.model.Is;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOoo.C3799HISPj7KHQ7;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public class bTR {
    /* access modifiers changed from: private */
    public feP Da;
    private PAGBannerAdLoadListener EM;
    private final Context Eq;
    private AdSlot Is;
    /* access modifiers changed from: private */
    public final Zgl bTR = Zgl.Eq();
    /* access modifiers changed from: private */
    public final AtomicBoolean eV = new AtomicBoolean(false);
    private int rJU = 5;
    private final ySz vDE = uQ.Eq();

    private bTR(Context context) {
        if (context != null) {
            this.Eq = context.getApplicationContext();
        } else {
            this.Eq = uQ.Is();
        }
    }

    public static bTR Is(Context context) {
        return new bTR(context);
    }

    public void Is(AdSlot adSlot, int i, @Nullable rJU rju) {
        this.bTR.eV();
        if (!this.eV.get()) {
            this.rJU = i;
            this.eV.set(true);
            this.Is = adSlot;
            if (rju instanceof PAGBannerAdLoadListener) {
                this.EM = (PAGBannerAdLoadListener) rju;
            }
            Is(adSlot, rju);
        }
    }

    private void Is(final AdSlot adSlot, rJU rju) {
        if (adSlot != null) {
            Xfp xfp = new Xfp();
            xfp.VH = 2;
            this.vDE.Is(adSlot, xfp, this.rJU, new ySz.Is() {
                public void Is(int i, String str) {
                    bTR.this.Is(i, str);
                }

                public void Is(Is is, Eq eq) {
                    if (is.eV() == null || is.eV().isEmpty()) {
                        bTR.this.Is(-3, Da.Is(-3));
                        eq.Is(-3);
                        Eq.Is(eq);
                        return;
                    }
                    feP unused = bTR.this.Da = is.sWS();
                    bTR btr = bTR.this;
                    btr.Is(btr.Da, adSlot);
                    if (sWS.EM()) {
                        Log.e("ExpressAdLoadManager", "onAdLoad: net work response duration = " + bTR.this.bTR.EM() + "run in  " + Thread.currentThread().getName());
                    }
                    if (bTR.this.eV.getAndSet(false)) {
                        jT.Is((Runnable) new Runnable() {
                            public void run() {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (bTR.this.Da != null) {
                                    bTR btr = bTR.this;
                                    btr.Is(btr.Da, elapsedRealtime);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void Is(feP fep, AdSlot adSlot) {
        for (feP next : fep.Mu()) {
            if (!(!feP.eV(next) || next.Zs() == null || next.Zs().OooO() == null)) {
                if (uQ.EM().EM(String.valueOf(next.aqf())) && uQ.EM().qeX()) {
                    vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(next.sEn())).Wja3o2vx62(), next);
                    Is2.Is("material_meta", next);
                    Is2.Is("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is2, (C3799HISPj7KHQ7) null);
                }
            }
        }
    }

    private PAGBannerAd Is(feP fep) {
        int i;
        int i2;
        float f;
        PAGBannerSize aSg = fep.aSg();
        float min = Math.min(this.Is.getExpressViewAcceptedHeight(), 250.0f);
        if (aSg != null) {
            i = aSg.getWidth();
            i2 = aSg.getHeight();
        } else {
            i = 0;
            i2 = 0;
        }
        if (i > 0) {
            f = (float) i;
        } else {
            f = this.Is.getExpressViewAcceptedWidth();
        }
        if (i2 > 0) {
            min = (float) i2;
        }
        this.Is.setExpressViewAccepted(f, min);
        return new com.bytedance.sdk.openadsdk.core.Eq.bTR(this.Eq, fep, this.Is);
    }

    /* access modifiers changed from: private */
    public void Is(feP fep, long j) {
        if (this.EM != null) {
            PAGBannerAd Is2 = Is(fep);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long EM2 = this.bTR.EM();
            if (!TextUtils.isEmpty(this.Is.getBidAdm())) {
                com.bytedance.sdk.openadsdk.sWS.Eq.Is(fep, EM2);
            }
            this.EM.onAdLoaded(Is2);
            Is(fep, EM2, j, elapsedRealtime);
        }
    }

    private void Is(feP fep, long j, long j2, long j3) {
        try {
            if (uQ.EM().vNj()) {
                if (com.bytedance.sdk.openadsdk.feP.Is.EM()) {
                    try {
                        if (this.rJU == 1 && fep != null && fep.Mu() != null && !fep.Mu().isEmpty() && fep.vDE().Is() != null) {
                            final JSONObject Is2 = fep.vDE().Is();
                            String optString = Is2.optString("tag", "");
                            final long j4 = j2;
                            final long j5 = j3;
                            final long j6 = j;
                            com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), fep, optString, "load_ad_time", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                                public JSONObject Is() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        long optLong = Is2.optLong("callback_start", 0);
                                        long j = j4;
                                        long j2 = j - optLong;
                                        long j3 = j5 - j;
                                        long optLong2 = Is2.optLong(IronSourceConstants.EVENTS_DURATION, 0);
                                        JSONObject optJSONObject = Is2.optJSONObject("extra_data");
                                        if (optJSONObject == null) {
                                            optJSONObject = new JSONObject();
                                        }
                                        optJSONObject.put("thread_dispatch_duration", j2);
                                        optJSONObject.put("build_banner_ad_duration", j3);
                                        optJSONObject.put("ad_load_duration_full", j6);
                                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, optLong2);
                                        jSONObject.put("ad_extra_data", optJSONObject.toString());
                                        if (sWS.EM()) {
                                            jSONObject.toString();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    return jSONObject;
                                }
                            });
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* access modifiers changed from: private */
    public void Is(int i, String str) {
        PAGBannerAdLoadListener pAGBannerAdLoadListener;
        if (this.eV.getAndSet(false) && (pAGBannerAdLoadListener = this.EM) != null) {
            pAGBannerAdLoadListener.onError(i, str);
        }
    }
}
