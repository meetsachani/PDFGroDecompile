package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.Is.eV.Is;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.multipro.aidl.vDE.EM;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.aW;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

class Da extends PAGRewardedAd {
    private boolean Da;
    /* access modifiers changed from: private */
    public Is EM;
    private final AdSlot Eq;
    private final Context Is;
    private boolean VH;
    /* access modifiers changed from: private */
    public final String bTR;
    private boolean eV;
    private final AtomicBoolean rJU = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.core.model.Is vDE;

    public Da(Context context, com.bytedance.sdk.openadsdk.core.model.Is is, AdSlot adSlot) {
        this.Is = context;
        this.vDE = is;
        this.Eq = adSlot;
        this.bTR = Xfp.Is();
    }

    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.Is is = this.vDE;
        if (is == null || is.bTR() == null || this.vDE.bTR().XLR() == null) {
            return null;
        }
        try {
            return this.vDE.bTR().XLR().get(str);
        } catch (Throwable th) {
            ySz.Eq("TTRewardVideoAdImpl", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.Is is = this.vDE;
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

    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.EM = new VH(pAGRewardedAdInteractionCallback);
        Is(0);
    }

    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.EM = new VH(pAGRewardedAdInteractionListener);
        Is(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void show(@androidx.annotation.Nullable android.app.Activity r12) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L_0x000a
            boolean r1 = r12.isFinishing()
            if (r1 == 0) goto L_0x000a
            r12 = r0
        L_0x000a:
            com.bytedance.sdk.openadsdk.core.model.Is r1 = r11.vDE
            if (r1 == 0) goto L_0x0116
            boolean r1 = r1.rJU()
            if (r1 != 0) goto L_0x0016
            goto L_0x0116
        L_0x0016:
            com.bytedance.sdk.openadsdk.core.model.Is r1 = r11.vDE
            boolean r1 = r1.Da()
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r11.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r2.bTR()
            boolean r2 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Wja3o2vx62()
            java.lang.String r3 = "fullscreen_interstitial_ad"
            if (r2 == 0) goto L_0x0109
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r11.vDE
            java.util.List r2 = r2.eV()
            if (r2 == 0) goto L_0x0048
            java.util.Iterator r2 = r2.iterator()
        L_0x0036:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0048
            java.lang.Object r4 = r2.next()
            com.bytedance.sdk.openadsdk.core.model.feP r4 = (com.bytedance.sdk.openadsdk.core.model.feP) r4
            android.content.Context r5 = r11.Is
            com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.Is((android.content.Context) r5, (com.bytedance.sdk.openadsdk.core.model.feP) r4)
            goto L_0x0036
        L_0x0048:
            java.util.concurrent.atomic.AtomicBoolean r2 = r11.rJU
            r4 = 0
            r9 = 1
            boolean r2 = r2.compareAndSet(r4, r9)
            if (r2 != 0) goto L_0x0053
            return
        L_0x0053:
            if (r8 == 0) goto L_0x0103
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r2 = r8.Zs()
            if (r2 != 0) goto L_0x005d
            goto L_0x0103
        L_0x005d:
            if (r12 != 0) goto L_0x0062
            android.content.Context r2 = r11.Is
            goto L_0x0063
        L_0x0062:
            r2 = r12
        L_0x0063:
            if (r2 != 0) goto L_0x0069
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()
        L_0x0069:
            com.bytedance.sdk.openadsdk.core.model.Is r3 = r11.vDE
            boolean r3 = Is((com.bytedance.sdk.openadsdk.core.model.Is) r3)
            if (r3 == 0) goto L_0x007a
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTAdActivity> r5 = com.bytedance.sdk.openadsdk.activity.TTAdActivity.class
            r3.<init>(r2, r5)
        L_0x0078:
            r10 = r3
            goto L_0x0099
        L_0x007a:
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity> r3 = com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.class
            if (r1 == 0) goto L_0x0085
            android.content.Intent r5 = new android.content.Intent
            r5.<init>(r2, r3)
        L_0x0083:
            r10 = r5
            goto L_0x0099
        L_0x0085:
            boolean r5 = Is((com.bytedance.sdk.openadsdk.core.model.feP) r8)
            if (r5 == 0) goto L_0x0091
            android.content.Intent r5 = new android.content.Intent
            r5.<init>(r2, r3)
            goto L_0x0083
        L_0x0091:
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity> r5 = com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.class
            r3.<init>(r2, r5)
            goto L_0x0078
        L_0x0099:
            boolean r3 = r11.eV
            com.bytedance.sdk.openadsdk.core.model.Is r5 = r11.vDE
            java.lang.String r6 = r11.bTR
            com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(r10, r12, r3, r5, r6)
            com.bytedance.sdk.openadsdk.AdSlot r12 = r11.Eq
            java.lang.String r12 = r12.getMediaExtra()
            java.lang.String r3 = "media_extra"
            r10.putExtra(r3, r12)
            com.bytedance.sdk.openadsdk.AdSlot r12 = r11.Eq
            java.lang.String r12 = r12.getUserID()
            java.lang.String r3 = "user_id"
            r10.putExtra(r3, r12)
            java.lang.String r12 = "start_show_time"
            long r5 = android.os.SystemClock.elapsedRealtime()
            r10.putExtra(r12, r5)
            boolean r12 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()
            if (r12 != 0) goto L_0x00d2
            com.bytedance.sdk.openadsdk.core.DaZ r12 = com.bytedance.sdk.openadsdk.core.DaZ.Is()
            com.bytedance.sdk.openadsdk.Is.eV.Is r3 = r11.EM
            r12.Is((com.bytedance.sdk.openadsdk.Is.eV.Is) r3)
            r11.EM = r0
        L_0x00d2:
            java.lang.String r12 = "start_activity_async"
            int r12 = com.bytedance.sdk.openadsdk.feP.Is.Is((java.lang.String) r12, (int) r4)
            if (r12 != r9) goto L_0x00dc
            r5 = r9
            goto L_0x00dd
        L_0x00dc:
            r5 = r4
        L_0x00dd:
            if (r5 == 0) goto L_0x00e7
            com.bytedance.sdk.openadsdk.component.reward.Da$1 r12 = new com.bytedance.sdk.openadsdk.component.reward.Da$1
            r12.<init>()
            com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) r12)
        L_0x00e7:
            long r6 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.sdk.openadsdk.component.reward.Da$2 r12 = new com.bytedance.sdk.openadsdk.component.reward.Da$2
            r3 = r12
            r4 = r11
            r3.<init>(r5, r6, r8)
            com.bytedance.sdk.component.utils.vDE.Is(r2, r10, r12, r9)
            if (r1 != 0) goto L_0x0102
            com.bytedance.sdk.openadsdk.core.model.Is r12 = r11.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r12.bTR()
            boolean r0 = r11.eV
            com.bytedance.sdk.openadsdk.component.reward.Is.Is((com.bytedance.sdk.openadsdk.core.model.feP) r12, (boolean) r0, (boolean) r9)
        L_0x0102:
            return
        L_0x0103:
            java.lang.String r12 = "materialMeta error "
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r3, (java.lang.String) r12)
            return
        L_0x0109:
            java.lang.String r12 = "showFullScreenVideoAd error2: not main looper"
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r3, (java.lang.String) r12)
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd"
            r12.<init>(r0)
            throw r12
        L_0x0116:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Da.show(android.app.Activity):void");
    }

    public void win(Double d) {
        if (!this.Da) {
            aW.Is(this.vDE.bTR(), d);
            this.Da = true;
        }
    }

    public void Is() {
        if (!this.rJU.get()) {
            this.eV = true;
        }
    }

    private static boolean Is(feP fep) {
        if (fep == null) {
            return false;
        }
        return fep.EM();
    }

    private void Is(final int i) {
        if (vDE.Eq()) {
            jT.Eq(new com.bytedance.sdk.component.Da.Da("Reward_registerMultiProcessListener") {
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Is Is2 = com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is();
                    if (i == 0 && Da.this.EM != null) {
                        EM em = new EM(Da.this.EM);
                        IListenerManager asInterface = IListenerManager.Stub.asInterface(Is2.Is(0));
                        if (asInterface != null) {
                            try {
                                asInterface.registerRewardVideoListener(Da.this.bTR, em);
                            } catch (RemoteException e) {
                                ySz.Eq("TTRewardVideoAdImpl", e.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }

    public static boolean Is(com.bytedance.sdk.openadsdk.core.model.Is is) {
        feP bTR2;
        if (is == null || (bTR2 = is.bTR()) == null || ID.Eq(bTR2)) {
            return false;
        }
        if (bTR2.sp()) {
            return true;
        }
        try {
            String Is2 = com.bytedance.sdk.openadsdk.feP.Is.Is("rviv_new_arch", (String) null);
            if (TextUtils.isEmpty(Is2)) {
                return false;
            }
            JSONArray jSONArray = new JSONArray(Is2);
            for (int i = 0; i < jSONArray.length(); i++) {
                int i2 = jSONArray.getInt(i);
                if (feP.Zc(bTR2.SFV())) {
                    if (bTR2.sp() && bTR2.SFV() == i2) {
                        return true;
                    }
                } else if (bTR2.SFV() == i2) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
        }
    }
}
