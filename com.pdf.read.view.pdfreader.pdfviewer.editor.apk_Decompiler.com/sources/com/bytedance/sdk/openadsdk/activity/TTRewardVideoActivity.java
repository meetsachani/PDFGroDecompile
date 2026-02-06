package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.Is.eV.Is;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.PLq;
import com.bytedance.sdk.openadsdk.component.reward.view.EM;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.feP;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.core.widget.vDE;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sWS;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.google.logging.type.LogSeverity;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import org.json.JSONObject;

public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String Dv;
    private static String ID;
    private static String YWK;
    private static Is iEF;
    private static String uQ;
    private static String ySz;
    protected int Bm;
    private int DaZ = -1;
    private String HO;
    /* access modifiers changed from: private */
    public boolean SSI;
    /* access modifiers changed from: private */
    public final AtomicBoolean Xfp = new AtomicBoolean(false);
    private String feP;
    protected Is sWS;
    protected int vZ;

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x009f, code lost:
        if (r3.vDE.YWK.get() == false) goto L_0x00a1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void DaZ() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS$Is r0 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS$Is
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.eAq()
            r0.vDE((long) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.DaZ()
            r0.EM((long) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.YWK()
            r0.Eq((long) r1)
            r1 = 3
            r0.Eq((int) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            int r1 = r1.Xfp()
            r0.EM((int) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.vDE()
            r0.Is((long) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            oOOO0O0O.o0O0Oo0.HISPj7KHQ7 r1 = r1.Da()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
            com.bytedance.sdk.openadsdk.EM.bTR r2 = r2.eV()
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7) r1, (com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS.Is) r0, (com.bytedance.sdk.openadsdk.EM.bTR) r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            int r0 = r0.rJU
            com.bytedance.sdk.openadsdk.core.Xfp.Eq((int) r0)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r0 = r0.iEF
            java.lang.String r1 = "skip"
            r2 = 0
            r0.Is((java.lang.String) r1, (boolean) r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            boolean r1 = r0.Eq
            if (r1 == 0) goto L_0x00a1
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            r1 = 4
            r2 = 1
            if (r0 == 0) goto L_0x008a
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.view.nO r0 = r0.SSI
            com.bytedance.sdk.openadsdk.component.reward.view.EM r0 = r0.Is()
            if (r0 == 0) goto L_0x0086
            int r0 = r0.EM
            if (r0 != 0) goto L_0x0086
            r3.finish()
            goto L_0x008d
        L_0x0086:
            r3.Is((boolean) r2, (int) r1)
            goto L_0x008d
        L_0x008a:
            r3.Is((boolean) r2, (int) r1)
        L_0x008d:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.ID.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            if (r0 == 0) goto L_0x00a4
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.YWK
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x00a4
        L_0x00a1:
            r3.finish()
        L_0x00a4:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r0.LCB()
            if (r0 == 0) goto L_0x00c0
            com.bytedance.sdk.openadsdk.core.PLq.EM r0 = r0.Is()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.eAq()
            r0.rJU((long) r1)
            r0.eV((long) r1)
        L_0x00c0:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            r1 = 5
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (int) r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.DaZ():void");
    }

    /* access modifiers changed from: private */
    public void SSI() {
        ySz.Is("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (vDE.Eq()) {
            Is("onAdVideoBarClick");
            return;
        }
        Is is = this.sWS;
        if (is != null) {
            is.onAdClicked();
        }
    }

    private JSONObject hi() {
        JSONObject jSONObject = new JSONObject();
        int SSI2 = (int) this.vDE.iEF.SSI();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.vDE.vDE.pM());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.vDE.vDE.lc());
            jSONObject.put("network", ID.Eq(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int CM = this.vDE.vDE.CM();
            String str = "unKnow";
            if (CM == 2) {
                str = sp.vDE();
            } else if (CM == 1) {
                str = sp.EM();
            }
            jSONObject.put("user_agent", str);
            JSONObject sgz = this.vDE.vDE.sgz();
            sgz.put(ne.T0, com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
            jSONObject.put("extra", sgz);
            jSONObject.put("media_extra", this.feP);
            jSONObject.put("video_duration", this.vDE.vDE.Zs().OooOo00());
            jSONObject.put("play_start_ts", this.vZ);
            jSONObject.put("play_end_ts", this.Bm);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, SSI2);
            jSONObject.put("user_id", this.HO);
            jSONObject.put("trans_id", Xfp.Is().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            ySz.Is("TTAD.RVA", "", th);
            return null;
        }
    }

    private void zN() {
        PLq pLq;
        if (!this.bTR) {
            this.bTR = true;
            ySz.Is("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
            if (!(is == null || (pLq = is.sY) == null)) {
                pLq.EM();
            }
            if (vDE.Eq()) {
                Is("onAdClose");
                return;
            }
            Is is2 = this.sWS;
            if (is2 != null) {
                is2.vDE();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0084, code lost:
        if (r1 != false) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0033, code lost:
        if (((1.0d - (((double) r8.rJU) / r8.vDE.iEF.Zgl())) * 100.0d) >= ((double) r0)) goto L_0x0037;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Dv() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.vDE
            int r1 = r1.rJU
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.vDE r0 = r0.SSI(r1)
            int r0 = r0.rJU
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.SSI.ID(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0039
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            double r4 = r1.Zgl()
            int r1 = r8.rJU
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r2 = r3
        L_0x0037:
            r3 = r2
            goto L_0x008a
        L_0x0039:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            int r1 = r1.YC()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r8.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.Da r4 = r4.DaZ
            float r4 = r4.vDE()
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0058
            r0 = r2
            goto L_0x0059
        L_0x0058:
            r0 = r3
        L_0x0059:
            com.bytedance.sdk.openadsdk.core.settings.rJU r1 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r8.vDE
            int r4 = r4.rJU
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.Is((java.lang.String) r4)
            if (r1 != 0) goto L_0x0087
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r1 = r1.Tf
            com.bytedance.sdk.openadsdk.core.vW r1 = r1.eAq()
            boolean r1 = r1.rJU()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r8.vDE
            com.bytedance.sdk.openadsdk.component.reward.Is.Da r4 = r4.DaZ
            boolean r4 = r4.Eq()
            if (r4 == 0) goto L_0x0082
            r1 = r2
        L_0x0082:
            if (r0 == 0) goto L_0x0036
            if (r1 == 0) goto L_0x0036
            goto L_0x0037
        L_0x0087:
            if (r1 != r2) goto L_0x008a
            r3 = r0
        L_0x008a:
            if (r3 == 0) goto L_0x008f
            r8.Xfp()
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.Dv():void");
    }

    public void Is(String str, JSONObject jSONObject) {
    }

    public void Xfp() {
        Eq(0);
    }

    public void eAq() {
        EM Is;
        super.eAq();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null && (Is = is.SSI.Is()) != null) {
            Is.setJsbLandingPageOpenListener(new eV() {
                public void Is() {
                    TTRewardVideoActivity.this.SSI();
                }
            });
        }
    }

    public void e_() {
        SSI();
    }

    public void f_() {
        Eq(2);
    }

    public boolean feP() {
        return true;
    }

    public void finalize() throws Throwable {
        super.finalize();
        iEF = null;
    }

    public void finish() {
        if (this.vDE != null) {
            com.bytedance.sdk.openadsdk.rJU.vDE.Is().Is("videoForceBreak", this.vDE.vDE);
        }
        zN();
        super.finish();
    }

    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is;
        feP fep;
        super.onCreate(bundle);
        try {
            if (YWK == null) {
                YWK = iEF.Is((Context) this, "tt_reward_msg");
                uQ = iEF.Is((Context) this, "tt_msgPlayable");
                ID = iEF.Is((Context) this, "tt_negtiveBtnBtnText");
                Dv = iEF.Is((Context) this, "tt_postiveBtnText");
                ySz = iEF.Is((Context) this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            ySz.Eq("TTAD.RVA", th.getMessage());
        }
        if (bundle != null && (is = this.vDE) != null && (fep = is.vDE) != null && fep.JB()) {
            this.Xfp.set(true);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        zN();
        if (vDE.Eq()) {
            Is("recycleRes");
        }
        this.sWS = null;
    }

    public void onPause() {
        PLq pLq;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null && (pLq = is.sY) != null) {
            pLq.Is();
        }
    }

    public void onResume() {
        PLq pLq;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        if (is != null && (pLq = is.sY) != null) {
            pLq.vDE();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is;
        if (bundle == null) {
            bundle = new Bundle();
        }
        iEF = this.sWS;
        if (this.Xfp.get() && (is = this.vDE) != null) {
            is.vDE.Tf();
        }
        super.onSaveInstanceState(bundle);
    }

    public void rJU() {
        SSI();
        this.vDE.vDE.od();
        this.vDE.vDE.Eq(true);
        if (feP.eV(this.vDE.vDE)) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
            feP fep = is.vDE;
            Eq.vDE(fep, is.eV, fep.FlD());
        }
    }

    public void uQ() {
        Xfp();
    }

    public void ySz() {
        final View nO = this.vDE.sp.nO();
        if (nO != null) {
            AnonymousClass4 r1 = new View.OnClickListener() {
                public void onClick(View view) {
                    if (TTRewardVideoActivity.this.vDE.Tf.SSI() && TTRewardVideoActivity.this.vDE.nO.get()) {
                        boolean vZ = TTRewardVideoActivity.this.vDE.JB.vZ();
                        TTRewardVideoActivity.this.vDE.Tf.rJU(vZ);
                        TTRewardVideoActivity.this.vDE.sp.rJU(8);
                        View view2 = nO;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.eV.EM) {
                            ((com.bytedance.sdk.openadsdk.core.eV.EM) view2).setImageResource(iEF.EM(TTRewardVideoActivity.this.vDE.oGK, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.vDE.qE.sendEmptyMessageDelayed(600, 5000);
                        if (!feP.Eq(TTRewardVideoActivity.this.vDE.vDE)) {
                            return;
                        }
                        if (feP.Eq(TTRewardVideoActivity.this.vDE.vDE) && vZ) {
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.vDE.Tf.hi();
                    TTRewardVideoActivity.this.vDE.JB.PLq();
                    TTRewardVideoActivity.this.vDE.zN.rJU();
                    if (SSI.EM(TTRewardVideoActivity.this.vDE.vDE)) {
                        TTRewardVideoActivity.this.Is(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            nO.setOnClickListener(r1);
            nO.setTag(nO.getId(), r1);
        }
        this.vDE.jT.Is((com.bytedance.sdk.openadsdk.component.reward.top.vDE) new com.bytedance.sdk.openadsdk.component.reward.top.vDE() {
            public void EM(View view) {
            }

            public void Eq(View view) {
                View view2 = nO;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void Is(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.Is(SSI.Eq(tTRewardVideoActivity.vDE.vDE), false);
            }

            public void vDE(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.vDE.vW.Is(tTRewardVideoActivity.Eq);
            }

            public void Is(View view, String str) {
                com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = TTRewardVideoActivity.this.Eq;
                if (!(vde == null || vde.EM() == null)) {
                    TTRewardVideoActivity.this.Eq.EM().Is(TTRewardVideoActivity.this.vDE.sO);
                }
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is = TTRewardVideoActivity.this.vDE;
                is.sO = !is.sO;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(TTRewardVideoActivity.this.vDE.sO);
                sb.append(" mLastVolume=");
                sb.append(TTRewardVideoActivity.this.vDE.by.Is());
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = TTRewardVideoActivity.this.vDE;
                is2.iEF.Is(is2.sO, str);
                if (!SSI.ID(TTRewardVideoActivity.this.vDE.vDE) || TTRewardVideoActivity.this.vDE.nO.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = TTRewardVideoActivity.this.vDE;
                    is3.Tf.eV(is3.sO);
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is is4 = TTRewardVideoActivity.this.vDE;
                    is4.DaZ.rJU(is4.sO);
                    feP fep = TTRewardVideoActivity.this.vDE.vDE;
                    if (fep != null && fep.LCB() != null && TTRewardVideoActivity.this.vDE.vDE.LCB().Is() != null) {
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is is5 = TTRewardVideoActivity.this.vDE;
                        if (is5.iEF == null) {
                            return;
                        }
                        if (is5.sO) {
                            is5.vDE.LCB().Is().Da(TTRewardVideoActivity.this.vDE.iEF.eAq());
                        } else {
                            is5.vDE.LCB().Is().VH(TTRewardVideoActivity.this.vDE.iEF.eAq());
                        }
                    }
                }
            }
        });
    }

    public void EM() {
        if (vDE.Eq()) {
            Is("onAdShow");
        } else {
            Is is = this.sWS;
            if (is != null) {
                is.Is();
            }
        }
        if (HO()) {
            this.vDE.SSI.eAq();
        }
    }

    public void Eq(final int i) {
        if (!this.Xfp.get() && !this.SSI) {
            this.Xfp.set(true);
            PLq pLq = this.vDE.sY;
            if (pLq != null) {
                pLq.Eq();
            }
            if (uQ.EM().sWS(String.valueOf(this.vDE.rJU))) {
                Is(true, this.vDE.vDE.lc(), this.vDE.vDE.pM(), 0, "", i);
                return;
            }
            uQ.Eq().Is(hi(), (ySz.vDE) new ySz.vDE() {
                public void Is(int i, String str) {
                    TTRewardVideoActivity.this.Is(false, 0, "", i, str, i);
                }

                public void Is(feP.vDE vde) {
                    boolean z = vde.vDE;
                    TTRewardVideoActivity.this.Is(vde.vDE, vde.Eq.Is(), vde.Eq.vDE(), 0, "", i);
                }
            });
        }
    }

    public void vDE() {
        this.vDE.jT.Is((String) null, TTAdDislikeToast.getSkipText());
        this.vDE.jT.eV(true);
    }

    public void vDE(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        boolean z = false;
        if (is != null) {
            if (is.vDE.Hnc() >= 0 && this.vDE.vDE.fwq() >= 0) {
                z = true;
            }
            if (z) {
                j2 = (long) this.vDE.vDE.fwq();
            }
        }
        long j3 = (((long) this.vDE.qeX) * 1000) + j;
        if (z) {
            Is(j3, j2);
            return;
        }
        if (this.DaZ == -1) {
            this.DaZ = uQ.EM().SSI(String.valueOf(this.vDE.rJU)).rJU;
        }
        if (j2 > 0) {
            if (j2 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL && j3 >= 27000) {
                Xfp();
            } else if (((float) (j3 * 100)) / ((float) j2) >= ((float) this.DaZ)) {
                Xfp();
            }
        }
    }

    public void Is() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is;
        super.Is();
        if (!this.Xfp.get() && (is = this.vDE) != null) {
            is.sY = new PLq(new PLq.Is() {
                public void Is() {
                    if (!TTRewardVideoActivity.this.Xfp.get() && !TTRewardVideoActivity.this.SSI) {
                        TTRewardVideoActivity.this.Eq(1);
                    }
                }
            });
        }
    }

    public void Is(String str) {
        Is(str, false, 0, "", 0, "");
    }

    private void Is(String str, boolean z, int i, String str2, int i2, String str3) {
        final String str4 = str;
        final boolean z2 = z;
        final int i3 = i;
        final String str5 = str2;
        final int i4 = i2;
        final String str6 = str3;
        jT.Eq(new Da("Reward_executeMultiProcessCallback") {
            public void run() {
                try {
                    TTRewardVideoActivity.this.vDE(0).executeRewardVideoCallback(TTRewardVideoActivity.this.vDE.UYW, str4, z2, i3, str5, i4, str6);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ySz.Eq("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void Is(Bundle bundle) {
        if (!vDE.Eq()) {
            this.sWS = DaZ.Is().vDE();
        }
        if (this.sWS == null && bundle != null) {
            this.sWS = iEF;
            iEF = null;
        }
    }

    public void vDE(boolean z) {
        if (z) {
            Xfp();
            return;
        }
        int i = uQ.EM().SSI(String.valueOf(this.vDE.rJU)).rJU;
        if ((1.0d - (((double) this.rJU) / this.vDE.iEF.Zgl())) * 100.0d >= ((double) i)) {
            Xfp();
        }
    }

    /* access modifiers changed from: private */
    public void Is(final boolean z, boolean z2) {
        if (!z2 && this.SSI && this.vDE.nO.get()) {
            if (SSI.Da(this.vDE.vDE)) {
                this.vDE.Tf.Da();
                return;
            } else if (SSI.nO(this.vDE.vDE)) {
                this.vDE.DaZ.uQ();
                return;
            }
        }
        if (!uQ.EM().bTR(String.valueOf(this.vDE.rJU))) {
            if (!z2 && this.vDE.nO.get()) {
                if (SSI.Da(this.vDE.vDE)) {
                    this.vDE.Tf.Da();
                    return;
                } else if (SSI.nO(this.vDE.vDE)) {
                    this.vDE.DaZ.uQ();
                    return;
                }
            }
            if (z) {
                finish();
            } else {
                DaZ();
            }
        } else if (this.Xfp.get()) {
            if (this.vDE.nO.get()) {
                if (SSI.Da(this.vDE.vDE)) {
                    this.vDE.Tf.Da();
                    return;
                } else if (SSI.nO(this.vDE.vDE)) {
                    this.vDE.DaZ.uQ();
                    return;
                }
            }
            if (z) {
                finish();
            } else {
                DaZ();
            }
        } else if (SSI.Da(this.vDE.vDE) && this.vDE.Tf.PLq().getVisibility() == 0) {
            this.vDE.Tf.Da();
        } else if (!SSI.nO(this.vDE.vDE) || this.vDE.Tf.nO().getVisibility() != 0) {
            this.vDE.ySz.set(true);
            this.vDE.iEF.feP();
            if (z) {
                this.vDE.DaZ.Bm();
            }
            final com.bytedance.sdk.openadsdk.core.widget.vDE vde = new com.bytedance.sdk.openadsdk.core.widget.vDE(this);
            this.Eq.vZ = vde;
            if (z) {
                vde.Is(uQ).vDE(ySz).Eq(ID);
            } else {
                vde.Is(YWK).vDE(Dv).Eq(ID);
            }
            this.Eq.vZ.Is((vDE.Is) new vDE.Is() {
                public void Is() {
                    TTRewardVideoActivity.this.vDE.iEF.ySz();
                    if (z) {
                        TTRewardVideoActivity.this.vDE.DaZ.eV(1000);
                    }
                    vde.dismiss();
                    TTRewardVideoActivity.this.vDE.ySz.set(false);
                }

                public void vDE() {
                    vde.dismiss();
                    boolean unused = TTRewardVideoActivity.this.SSI = true;
                    TTRewardVideoActivity.this.vDE.ySz.set(false);
                    TTRewardVideoActivity.this.vDE.DaZ.rJU(Integer.MAX_VALUE);
                    if (z) {
                        if (SSI.uQ(TTRewardVideoActivity.this.vDE.vDE)) {
                            if (!SSI.Da(TTRewardVideoActivity.this.vDE.vDE)) {
                                TTRewardVideoActivity.this.vDE.zN.rJU();
                                if (TTRewardVideoActivity.this.vDE.DaZ.Is()) {
                                    TTRewardVideoActivity.this.vDE.DaZ.Is(4);
                                }
                                TTRewardVideoActivity.this.finish();
                                return;
                            } else if (TTRewardVideoActivity.this.vDE.DaZ.Is()) {
                                TTRewardVideoActivity.this.vDE.DaZ.Is(5);
                                return;
                            } else {
                                TTRewardVideoActivity.this.vDE.Tf.Da();
                                return;
                            }
                        } else if (SSI.rJU(TTRewardVideoActivity.this.vDE.vDE)) {
                            if (SSI.nO(TTRewardVideoActivity.this.vDE.vDE)) {
                                TTRewardVideoActivity.this.vDE.DaZ.uQ();
                                return;
                            }
                            TTRewardVideoActivity.this.vDE.zN.rJU();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.DaZ();
                }
            }).show();
        } else {
            this.vDE.DaZ.uQ();
        }
    }

    public void Is(@NonNull Intent intent) {
        super.Is(intent);
        this.feP = intent.getStringExtra("media_extra");
        this.HO = intent.getStringExtra("user_id");
    }

    public boolean Is(long j, boolean z) {
        bTR btr = new bTR();
        btr.Is(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.vDE;
        is.iEF.Is(is.sp.rJU(), btr);
        AnonymousClass7 r0 = new C3794eyd3OXAZgV() {
            boolean Is;

            public void Is(long j, int i) {
                Bm bm;
                if (!this.Is) {
                    this.Is = true;
                    TTRewardVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                    TTRewardVideoActivity.this.ID();
                    TTRewardVideoActivity.this.Xfp();
                    TTRewardVideoActivity.this.vDE.iEF.Is(j, j);
                    TTRewardVideoActivity.this.vDE.Dv.set(true);
                    if (TTRewardVideoActivity.this.vDE.vDE.SFV() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = TTRewardVideoActivity.this.vDE;
                        if (is.Eq) {
                            is.Xfp.Eq().Eq(TTRewardVideoActivity.this.vDE.vDE);
                            sWS.vDE();
                        }
                    }
                    if (TTRewardVideoActivity.this.vDE.vDE.zBs()) {
                        TTRewardVideoActivity.this.vDE.vDE.Ki(1);
                        TTRewardVideoActivity.this.vDE.sp.uQ();
                    }
                    if (TTRewardVideoActivity.this.vDE.vDE.SFV() == 21 && !TTRewardVideoActivity.this.vDE.vDE.vZ()) {
                        TTRewardVideoActivity.this.vDE.vDE.EM(true);
                        TTRewardVideoActivity.this.vDE.sp.uQ();
                    }
                    TTRewardVideoActivity.this.Bm = (int) (System.currentTimeMillis() / 1000);
                    TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                    if (tTRewardVideoActivity.PLq && tTRewardVideoActivity.vDE.SSI.PLq()) {
                        return;
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.ID.EM(TTRewardVideoActivity.this.vDE.vDE) || com.bytedance.sdk.openadsdk.core.model.ID.vDE(TTRewardVideoActivity.this.vDE.vDE) || com.bytedance.sdk.openadsdk.core.model.ID.eV(TTRewardVideoActivity.this.vDE.vDE)) {
                        TTRewardVideoActivity.this.Is(false, 5);
                        if (com.bytedance.sdk.openadsdk.core.model.ID.vDE(TTRewardVideoActivity.this.vDE.vDE) && (bm = TTRewardVideoActivity.this.vDE.mKm) != null) {
                            bm.Is(0);
                        }
                    } else if (!com.bytedance.sdk.openadsdk.core.model.ID.Is(TTRewardVideoActivity.this.vDE.vDE) || TTRewardVideoActivity.this.vDE.YWK.get()) {
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = TTRewardVideoActivity.this.vDE;
                        if (is2.Eq) {
                            if (is2.vDE.qE()) {
                                TTRewardVideoActivity.this.vDE.jT.Eq();
                                return;
                            }
                            TTRewardVideoActivity.this.Is(false, 5);
                            if (!com.bytedance.sdk.openadsdk.core.model.feP.eV(TTRewardVideoActivity.this.vDE.vDE)) {
                                TTRewardVideoActivity.this.vDE.iEF.Is("skip", true);
                            }
                        } else if (is2.vDE.qE()) {
                            TTRewardVideoActivity.this.vDE.jT.Eq();
                        } else {
                            if (!com.bytedance.sdk.openadsdk.core.model.feP.eV(TTRewardVideoActivity.this.vDE.vDE)) {
                                TTRewardVideoActivity.this.vDE.iEF.Is("skip", true);
                            }
                            TTRewardVideoActivity.this.finish();
                        }
                    } else {
                        TTRewardVideoActivity.this.vDE.Is(true);
                        TTRewardVideoActivity.this.vDE.jT.eV(true);
                    }
                }
            }

            public void vDE(long j, int i) {
                TTRewardVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                com.bytedance.sdk.openadsdk.core.model.ID id = TTRewardVideoActivity.this.vDE.sp.sWS;
                if (id != null) {
                    id.nO();
                }
                if (TTRewardVideoActivity.this.vDE.iEF.rJU()) {
                    TTRewardVideoActivity.this.vZ();
                    return;
                }
                TTRewardVideoActivity.this.vDE.iEF.Dv();
                TTRewardVideoActivity.this.Xfp();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.vDE.Eq) {
                    tTRewardVideoActivity.Is(false, true, 3);
                } else {
                    tTRewardVideoActivity.finish();
                }
                YWK ywk = TTRewardVideoActivity.this.vDE.iEF;
                ywk.Is(ywk.jT() ^ true ? 1 : 0, 2);
            }

            public void Is() {
                TTRewardVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                TTRewardVideoActivity.this.ID();
                TTRewardVideoActivity.this.Xfp();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.vDE.Eq) {
                    tTRewardVideoActivity.Is(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                YWK ywk = TTRewardVideoActivity.this.vDE.iEF;
                ywk.Is(ywk.jT() ^ true ? 1 : 0, true ^ TTRewardVideoActivity.this.vDE.iEF.jT() ? 1 : 0);
                TTRewardVideoActivity.this.vDE.iEF.Dv();
            }

            public void Is(long j, long j2) {
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is = TTRewardVideoActivity.this.vDE;
                if (!is.vNj && is.iEF.rJU()) {
                    TTRewardVideoActivity.this.vDE.iEF.feP();
                }
                if (!TTRewardVideoActivity.this.vDE.nO.get()) {
                    TTRewardVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                    if (j != TTRewardVideoActivity.this.vDE.iEF.vZ()) {
                        TTRewardVideoActivity.this.ID();
                    }
                    TTRewardVideoActivity.this.vDE.iEF.Is(j, j2);
                    TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                    long j3 = j / 1000;
                    double d = (double) j3;
                    tTRewardVideoActivity.rJU = (int) (tTRewardVideoActivity.vDE.iEF.Zgl() - d);
                    TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                    int i = tTRewardVideoActivity2.rJU;
                    if (i >= 0) {
                        tTRewardVideoActivity2.vDE.jT.Is(String.valueOf(i), (CharSequence) null);
                    }
                    TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity3.rJU = (int) (tTRewardVideoActivity3.vDE.iEF.Zgl() - d);
                    int i2 = (int) j3;
                    int IU = TTRewardVideoActivity.this.vDE.vDE.IU();
                    boolean z = IU >= 0;
                    if ((TTRewardVideoActivity.this.vDE.ySz.get() || TTRewardVideoActivity.this.vDE.PLq.get()) && TTRewardVideoActivity.this.vDE.iEF.rJU()) {
                        TTRewardVideoActivity.this.vDE.iEF.feP();
                    }
                    TTRewardVideoActivity.this.vDE.sp.eV(i2);
                    TTRewardVideoActivity.this.vDE(j, j2);
                    TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                    if (tTRewardVideoActivity4.rJU > 0) {
                        tTRewardVideoActivity4.vDE.jT.EM(true);
                        if (!z || i2 < IU) {
                            TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                            tTRewardVideoActivity5.vDE.jT.Is(String.valueOf(tTRewardVideoActivity5.rJU), (CharSequence) null);
                            return;
                        }
                        TTRewardVideoActivity.this.vDE.Is(true);
                        TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity6.vDE.jT.Is(String.valueOf(tTRewardVideoActivity6.rJU), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.vDE.jT.eV(true);
                    }
                }
            }
        };
        this.vDE.iEF.Is((C3794eyd3OXAZgV) r0);
        com.bytedance.sdk.openadsdk.core.model.ID id = this.vDE.sp.sWS;
        if (id != null) {
            id.Is((C3794eyd3OXAZgV) r0);
        }
        boolean Is = this.vDE.iEF.Is(j, z, (Map<String, Object>) null, this.Eq);
        if (Is && !z) {
            this.vZ = (int) (System.currentTimeMillis() / 1000);
        }
        return Is;
    }

    /* access modifiers changed from: private */
    public void Is(boolean z, int i, String str, int i2, String str2, int i3) {
        com.bytedance.sdk.component.utils.ySz.Is("BVA", "invoke callback onRewardVerify: " + z + ", " + i + ", " + str + ", " + i2 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("onRewardVerify", z, i, str, i2, str2);
            PLq.Is(this.vDE.vDE, z, i3);
            return;
        }
        final boolean z2 = z;
        final int i4 = i;
        final String str3 = str;
        final int i5 = i2;
        final String str4 = str2;
        final int i6 = i3;
        jT.Is((Runnable) new Runnable() {
            public void run() {
                Is is = TTRewardVideoActivity.this.sWS;
                if (is != null) {
                    is.Is(z2, i4, str3, i5, str4);
                    PLq.Is(TTRewardVideoActivity.this.vDE.vDE, z2, i6);
                }
            }
        });
    }

    public void Is(int i) {
        if (i == 10000) {
            Xfp();
        }
    }

    public void Is(long j, long j2) {
        if (j2 > 0) {
            if (this.DaZ == -1) {
                this.DaZ = Math.min(100, this.vDE.vDE.Hnc());
            }
            if (((((float) j) / 1000.0f) / ((float) j2)) * 100.0f >= ((float) this.DaZ)) {
                Xfp();
            }
        }
    }
}
