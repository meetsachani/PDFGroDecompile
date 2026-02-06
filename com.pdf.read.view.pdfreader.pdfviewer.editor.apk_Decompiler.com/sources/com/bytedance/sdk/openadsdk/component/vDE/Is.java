package com.bytedance.sdk.openadsdk.component.vDE;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.rJU;
import com.bytedance.sdk.openadsdk.core.Da;
import com.bytedance.sdk.openadsdk.core.eAq.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.Eq;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O0OOoo.C3799HISPj7KHQ7;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;

public class Is {
    private static volatile Is Is;
    private final ySz vDE = uQ.Eq();

    private Is() {
    }

    public static Is Is() {
        if (Is == null) {
            synchronized (Is.class) {
                try {
                    if (Is == null) {
                        Is = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is(Context context, AdSlot adSlot, rJU rju) {
        final Zgl vDE2 = Zgl.vDE();
        final rJU rju2 = rju;
        final Context context2 = context;
        final AdSlot adSlot2 = adSlot;
        this.vDE.Is(adSlot, new Xfp(), 5, new ySz.Is() {
            public void Is(int i, String str) {
                rju2.onError(i, str);
            }

            public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, Eq eq) {
                if (is.eV() == null || is.eV().isEmpty()) {
                    rju2.onError(-3, Da.Is(-3));
                    eq.Is(-3);
                    Eq.Is(eq);
                    return;
                }
                List<feP> eV2 = is.eV();
                ArrayList arrayList = new ArrayList(eV2.size());
                for (feP next : eV2) {
                    if (feP.eV(next) || (next != null && next.GV())) {
                        PAGNativeAd Is2 = Is(context2, next, adSlot2);
                        if (rju2 instanceof PAGNativeAdLoadListener) {
                            arrayList.add(Is2);
                        }
                    }
                    if (!(!feP.eV(next) || next.Zs() == null || next.Zs().OooO() == null)) {
                        if (uQ.EM().EM(String.valueOf(next.aqf())) && uQ.EM().qeX()) {
                            if (next.Zs() != null) {
                                next.Zs().OooOo0(1);
                            }
                            if (next.dp() != null) {
                                next.dp().OooOo0(1);
                            }
                            vDE Is3 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(next.sEn())).Wja3o2vx62(), next);
                            Is3.Is("material_meta", next);
                            Is3.Is("ad_slot", adSlot2);
                            com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is3, (C3799HISPj7KHQ7) null);
                        }
                        IPMiBroadcastReceiver.Is(context2, next);
                    }
                }
                if (!(rju2 instanceof PAGNativeAdLoadListener) || arrayList.isEmpty()) {
                    rju2.onError(-4, Da.Is(-4));
                    eq.Is(-4);
                    Eq.Is(eq);
                    return;
                }
                AdSlot adSlot = adSlot2;
                if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.sWS.Eq.Is(eV2.get(0), vDE2.EM());
                }
                rJU rju = rju2;
                if (rju instanceof PAGNativeAdLoadListener) {
                    ((PAGNativeAdLoadListener) rju).onAdLoaded(arrayList.get(0));
                }
                if (eq.eV() != null && !eq.eV().isEmpty()) {
                    Eq.Is(eq);
                }
            }

            private PAGNativeAd Is(Context context, feP fep, AdSlot adSlot) {
                if (fep.Lv() != 2) {
                    return new com.bytedance.sdk.openadsdk.Is.vDE.vDE(context, fep, 5, adSlot);
                }
                if (fep.Zs() != null) {
                    return new com.bytedance.sdk.openadsdk.Is.vDE.Is.vDE(context, fep, adSlot);
                }
                return new com.bytedance.sdk.openadsdk.Is.vDE.Is.Eq(context, fep, adSlot);
            }
        });
    }
}
