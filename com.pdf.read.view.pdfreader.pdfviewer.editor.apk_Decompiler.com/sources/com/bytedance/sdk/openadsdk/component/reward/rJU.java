package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.RemoteException;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.Is.Eq.vDE;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.multipro.aidl.vDE.Eq;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.aW;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

class rJU extends PAGInterstitialAd {
    private boolean Da;
    private boolean EM;
    /* access modifiers changed from: private */
    public vDE Eq;
    private final Context Is;
    private boolean VH;
    /* access modifiers changed from: private */
    public final String bTR;
    private final AtomicBoolean eV = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public boolean rJU = false;
    private final Is vDE;

    public rJU(Context context, Is is) {
        this.Is = context;
        this.vDE = is;
        this.EM = false;
        this.bTR = Xfp.Is();
    }

    public Object getExtraInfo(String str) {
        Is is = this.vDE;
        if (is == null || is.bTR() == null || this.vDE.bTR().XLR() == null) {
            return null;
        }
        try {
            return this.vDE.bTR().XLR().get(str);
        } catch (Throwable th) {
            ySz.Eq("TTFullScreenVideoAdImpl", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        Is is = this.vDE;
        if (is == null || is.bTR() == null) {
            return null;
        }
        return this.vDE.bTR().XLR();
    }

    public void loss(Double d, String str, String str2) {
        if (!this.VH) {
            aW.Is(this.vDE.bTR(), d, str, str2);
            this.VH = true;
        }
    }

    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.Eq = new com.bytedance.sdk.openadsdk.component.Eq.Is(pAGInterstitialAdInteractionCallback);
        Is(1);
    }

    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.Eq = new com.bytedance.sdk.openadsdk.component.Eq.Is(pAGInterstitialAdInteractionListener);
        Is(1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void show(android.app.Activity r12) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L_0x000a
            boolean r1 = r12.isFinishing()
            if (r1 == 0) goto L_0x000a
            r12 = r0
        L_0x000a:
            com.bytedance.sdk.openadsdk.core.model.Is r1 = r11.vDE
            if (r1 == 0) goto L_0x012e
            boolean r1 = r1.rJU()
            if (r1 != 0) goto L_0x0016
            goto L_0x012e
        L_0x0016:
            com.bytedance.sdk.openadsdk.core.model.Is r1 = r11.vDE
            boolean r1 = r1.Da()
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r11.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r2.bTR()
            boolean r2 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Wja3o2vx62()
            java.lang.String r3 = "fullscreen_interstitial_ad"
            if (r2 == 0) goto L_0x0121
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r11.vDE
            java.util.List r2 = r2.eV()
            if (r2 == 0) goto L_0x0048
            java.util.Iterator r2 = r2.iterator()
        L_0x0036:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0048
            java.lang.Object r4 = r2.next()
            com.bytedance.sdk.openadsdk.core.model.feP r4 = (com.bytedance.sdk.openadsdk.core.model.feP) r4
            android.content.Context r6 = r11.Is
            com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.Is((android.content.Context) r6, (com.bytedance.sdk.openadsdk.core.model.feP) r4)
            goto L_0x0036
        L_0x0048:
            java.util.concurrent.atomic.AtomicBoolean r2 = r11.eV
            boolean r2 = r2.get()
            if (r2 == 0) goto L_0x0051
            return
        L_0x0051:
            java.util.concurrent.atomic.AtomicBoolean r2 = r11.eV
            r9 = 1
            r2.set(r9)
            if (r5 == 0) goto L_0x011b
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r2 = r5.Zs()
            if (r2 != 0) goto L_0x0067
            java.util.List r2 = r5.ki()
            if (r2 != 0) goto L_0x0067
            goto L_0x011b
        L_0x0067:
            if (r12 != 0) goto L_0x006c
            android.content.Context r2 = r11.Is
            goto L_0x006d
        L_0x006c:
            r2 = r12
        L_0x006d:
            if (r2 != 0) goto L_0x0073
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()
        L_0x0073:
            com.bytedance.sdk.openadsdk.core.model.Is r3 = r11.vDE
            boolean r3 = com.bytedance.sdk.openadsdk.component.reward.Da.Is((com.bytedance.sdk.openadsdk.core.model.Is) r3)
            if (r3 == 0) goto L_0x0084
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTAdActivity> r4 = com.bytedance.sdk.openadsdk.activity.TTAdActivity.class
            r3.<init>(r2, r4)
        L_0x0082:
            r10 = r3
            goto L_0x00bf
        L_0x0084:
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity> r3 = com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.class
            if (r1 == 0) goto L_0x008f
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r2, r3)
        L_0x008d:
            r10 = r4
            goto L_0x00bf
        L_0x008f:
            boolean r4 = Is((com.bytedance.sdk.openadsdk.core.model.feP) r5)
            if (r4 == 0) goto L_0x00a9
            boolean r4 = com.bytedance.sdk.openadsdk.component.reward.vDE.VH.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5)
            if (r4 == 0) goto L_0x00a3
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity> r4 = com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity.class
            r3.<init>(r2, r4)
            goto L_0x0082
        L_0x00a3:
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r2, r3)
            goto L_0x008d
        L_0x00a9:
            boolean r3 = com.bytedance.sdk.openadsdk.component.reward.vDE.VH.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5)
            if (r3 == 0) goto L_0x00b7
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity> r4 = com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity.class
            r3.<init>(r2, r4)
            goto L_0x0082
        L_0x00b7:
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity> r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.class
            r3.<init>(r2, r4)
            goto L_0x0082
        L_0x00bf:
            java.lang.String r3 = "start_show_time"
            long r6 = android.os.SystemClock.elapsedRealtime()
            r10.putExtra(r3, r6)
            boolean r3 = r11.EM
            com.bytedance.sdk.openadsdk.core.model.Is r4 = r11.vDE
            java.lang.String r6 = r11.bTR
            com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(r10, r12, r3, r4, r6)
            java.lang.String r12 = "is_verity_playable"
            boolean r3 = r11.rJU
            r10.putExtra(r12, r3)
            boolean r12 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()
            if (r12 != 0) goto L_0x00e9
            com.bytedance.sdk.openadsdk.core.DaZ r12 = com.bytedance.sdk.openadsdk.core.DaZ.Is()
            com.bytedance.sdk.openadsdk.Is.Eq.vDE r3 = r11.Eq
            r12.Is((com.bytedance.sdk.openadsdk.Is.Eq.vDE) r3)
            r11.Eq = r0
        L_0x00e9:
            java.lang.String r12 = "start_activity_async"
            r0 = 0
            int r12 = com.bytedance.sdk.openadsdk.feP.Is.Is((java.lang.String) r12, (int) r0)
            if (r12 != r9) goto L_0x00f4
            r6 = r9
            goto L_0x00f5
        L_0x00f4:
            r6 = r0
        L_0x00f5:
            if (r6 == 0) goto L_0x00ff
            com.bytedance.sdk.openadsdk.component.reward.rJU$1 r12 = new com.bytedance.sdk.openadsdk.component.reward.rJU$1
            r12.<init>()
            com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) r12)
        L_0x00ff:
            long r7 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.sdk.openadsdk.component.reward.rJU$2 r12 = new com.bytedance.sdk.openadsdk.component.reward.rJU$2
            r3 = r12
            r4 = r11
            r3.<init>(r5, r6, r7)
            com.bytedance.sdk.component.utils.vDE.Is(r2, r10, r12, r9)
            if (r1 != 0) goto L_0x011a
            com.bytedance.sdk.openadsdk.core.model.Is r12 = r11.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r12.bTR()
            boolean r1 = r11.EM
            com.bytedance.sdk.openadsdk.component.reward.Is.Is((com.bytedance.sdk.openadsdk.core.model.feP) r12, (boolean) r1, (boolean) r0)
        L_0x011a:
            return
        L_0x011b:
            java.lang.String r12 = "materialMeta error "
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r3, (java.lang.String) r12)
            return
        L_0x0121:
            java.lang.String r12 = "showFullScreenVideoAd error2: not main looper"
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r3, (java.lang.String) r12)
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd"
            r12.<init>(r0)
            throw r12
        L_0x012e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.rJU.show(android.app.Activity):void");
    }

    public void win(Double d) {
        if (!this.Da) {
            aW.Is(this.vDE.bTR(), d);
            this.Da = true;
        }
    }

    public void Is(boolean z) {
        this.rJU = z;
    }

    public void Is() {
        if (!this.eV.get()) {
            this.EM = true;
        }
    }

    private static boolean Is(feP fep) {
        if (fep == null) {
            return false;
        }
        return fep.EM();
    }

    private void Is(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            jT.Eq(new Da("FullScreen_registerMultiProcessListener") {
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Is Is2 = com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is();
                    if (i == 1 && rJU.this.Eq != null) {
                        Eq eq = new Eq(rJU.this.Eq);
                        IListenerManager asInterface = IListenerManager.Stub.asInterface(Is2.Is(1));
                        if (asInterface != null) {
                            try {
                                asInterface.registerFullVideoListener(rJU.this.bTR, eq);
                            } catch (RemoteException e) {
                                ySz.Eq("TTFullScreenVideoAdImpl", e.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }
}
