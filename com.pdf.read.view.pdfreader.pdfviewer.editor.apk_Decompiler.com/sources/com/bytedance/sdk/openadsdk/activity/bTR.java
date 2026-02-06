package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.top.vDE;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.vDE;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.sWS;
import com.google.logging.type.LogSeverity;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;

public class bTR extends Is {
    private static String DaZ;
    private static String HO;
    private static String Xfp;
    private static String feP;
    private static String iEF;
    int Da;
    private String SSI;
    /* access modifiers changed from: private */
    public boolean aW;
    protected int bTR;
    private String hi;
    protected int rJU;
    private int zN = -1;

    public bTR(vDE vde, feP fep, int i, int i2, boolean z) {
        super(vde, fep, i, i2, z);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0088, code lost:
        if (r3.Eq.YWK.get() == false) goto L_0x008a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0097  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void SFV() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r0 = r0.iEF
            r0.vW()
            com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS$Is r0 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS$Is
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.eAq()
            r0.vDE((long) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.DaZ()
            r0.EM((long) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.YWK()
            r0.Eq((long) r1)
            r1 = 3
            r0.Eq((int) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            int r1 = r1.Xfp()
            r0.EM((int) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.vDE()
            r0.Is((long) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            oOOO0O0O.o0O0Oo0.HISPj7KHQ7 r1 = r1.Da()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
            com.bytedance.sdk.openadsdk.EM.bTR r2 = r2.eV()
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7) r1, (com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS.Is) r0, (com.bytedance.sdk.openadsdk.EM.bTR) r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            int r0 = r0.rJU
            com.bytedance.sdk.openadsdk.core.Xfp.Eq((int) r0)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r0 = r0.iEF
            java.lang.String r1 = "skip"
            r2 = 0
            r0.Is((java.lang.String) r1, (boolean) r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            boolean r0 = r0.Eq
            if (r0 == 0) goto L_0x008a
            r0 = 1
            r1 = 4
            r3.Is((boolean) r0, (int) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.ID.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            if (r0 == 0) goto L_0x008d
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.YWK
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x008d
        L_0x008a:
            r3.oGK()
        L_0x008d:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r0.LCB()
            if (r0 == 0) goto L_0x00a9
            com.bytedance.sdk.openadsdk.core.PLq.EM r0 = r0.Is()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r3.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            long r1 = r1.eAq()
            r0.rJU((long) r1)
            r0.eV((long) r1)
        L_0x00a9:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r3.Eq
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            r1 = 5
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (int) r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.bTR.SFV():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x008b, code lost:
        if (r1 != false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003c, code lost:
        if (((1.0d - (((double) r8.Da) / r8.Eq.iEF.Zgl())) * 100.0d) >= ((double) r0)) goto L_0x003e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Dv() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r8.VH
            boolean r0 = r0.hD()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.Eq
            int r1 = r1.rJU
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.vDE r0 = r0.SSI(r1)
            int r0 = r0.rJU
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.Eq
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.SSI.ID(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0040
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            double r4 = r1.Zgl()
            int r1 = r8.Da
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0091
        L_0x003e:
            r2 = r3
            goto L_0x0091
        L_0x0040:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.Eq
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            int r1 = r1.YC()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r8.Eq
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
            if (r0 < 0) goto L_0x005f
            r0 = r3
            goto L_0x0060
        L_0x005f:
            r0 = r2
        L_0x0060:
            com.bytedance.sdk.openadsdk.core.settings.rJU r1 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r8.Eq
            int r4 = r4.rJU
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.Is((java.lang.String) r4)
            if (r1 != 0) goto L_0x008e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r8.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r1 = r1.Tf
            com.bytedance.sdk.openadsdk.core.vW r1 = r1.eAq()
            boolean r1 = r1.rJU()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r8.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.Da r4 = r4.DaZ
            boolean r4 = r4.Eq()
            if (r4 == 0) goto L_0x0089
            r1 = r3
        L_0x0089:
            if (r0 == 0) goto L_0x0091
            if (r1 == 0) goto L_0x0091
            goto L_0x003e
        L_0x008e:
            if (r1 != r3) goto L_0x0091
            r2 = r0
        L_0x0091:
            if (r2 == 0) goto L_0x0096
            r8.sO()
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.bTR.Dv():void");
    }

    public void Is(Bundle bundle) {
    }

    public boolean a_() {
        return true;
    }

    public String b_() {
        return "rewarded_video";
    }

    public void c_() {
        this.Eq.vW.Is(this.vDE);
    }

    public boolean d_() {
        return this.Eq.sO;
    }

    public void eV() {
        final View nO = this.Eq.sp.nO();
        if (nO != null) {
            AnonymousClass1 r1 = new View.OnClickListener() {
                public void onClick(View view) {
                    if (bTR.this.Eq.Tf.SSI() && bTR.this.Eq.nO.get()) {
                        boolean vZ = bTR.this.Eq.JB.vZ();
                        bTR.this.Eq.Tf.rJU(vZ);
                        bTR.this.Eq.sp.rJU(8);
                        bTR.this.Eq.qE.sendEmptyMessageDelayed(600, 5000);
                        if (!feP.Eq(bTR.this.Eq.vDE)) {
                            return;
                        }
                        if (feP.Eq(bTR.this.Eq.vDE) && vZ) {
                            return;
                        }
                    }
                    bTR.this.Eq.Tf.hi();
                    bTR.this.Eq.JB.PLq();
                    bTR.this.Eq.zN.rJU();
                    if (SSI.EM(bTR.this.Eq.vDE)) {
                        boolean unused = bTR.this.Is(true, true, (Runnable) null);
                    } else {
                        bTR.this.oGK();
                    }
                }
            };
            nO.setOnClickListener(r1);
            nO.setTag(nO.getId(), r1);
        }
        this.Eq.jT.Is((vDE) new vDE() {
            public void EM(View view) {
            }

            public void Eq(View view) {
                View view2 = nO;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void Is(View view) {
                bTR btr = bTR.this;
                boolean unused = btr.Is(SSI.Eq(btr.Eq.vDE), false, (Runnable) null);
            }

            public void vDE(View view) {
                bTR.this.c_();
            }

            public void Is(View view, String str) {
                bTR.this.Is(str);
            }
        });
    }

    public void e_() {
        UYW();
    }

    public void f_() {
        EM(2);
    }

    public void nO() {
        OD();
        if (this.VH.EM()) {
            this.Eq.SSI.eAq();
        }
    }

    public void sp() {
        super.sp();
        this.aW = false;
        this.Eq.SSI.vDE(false);
        this.Eq.iEF.oGK();
    }

    public void uQ() {
        sO();
    }

    public void vDE(boolean z) {
    }

    public void vDE() {
        this.Eq.jT.Is((String) null, TTAdDislikeToast.getSkipText());
        this.Eq.jT.eV(true);
    }

    public void vDE(long j, long j2) {
        if (j2 > 0) {
            if (this.zN == -1) {
                this.zN = Math.min(100, this.VH.Hnc());
            }
            if (((((float) j) / 1000.0f) / ((float) j2)) * 100.0f >= ((float) this.zN)) {
                sO();
            }
        }
    }

    public void Is(Activity activity, vDE.eV eVVar) {
        vDE vde;
        super.Is(activity, eVVar);
        if (!activity.isFinishing()) {
            Intent intent = activity.getIntent();
            this.hi = intent.getStringExtra("media_extra");
            this.SSI = intent.getStringExtra("user_id");
            try {
                if (Xfp == null) {
                    Xfp = iEF.Is(this.Eq.oGK, "tt_reward_msg");
                    feP = iEF.Is(this.Eq.oGK, "tt_msgPlayable");
                    iEF = iEF.Is(this.Eq.oGK, "tt_negtiveBtnBtnText");
                    DaZ = iEF.Is(this.Eq.oGK, "tt_postiveBtnText");
                    HO = iEF.Is(this.Eq.oGK, "tt_postiveBtnTextPlayable");
                }
            } catch (Throwable th) {
                ySz.Eq("TTAD.RewardAdScene", th.getMessage());
            }
            Is is = this.Eq;
            if (is != null && (vde = this.nO) != null) {
                is.sY = vde.Is;
            }
        }
    }

    public void Is(String str) {
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (!(vde == null || vde.EM() == null)) {
            this.vDE.EM().Is(this.Eq.sO);
        }
        Is is = this.Eq;
        is.sO = !is.sO;
        nO nOVar = is.SSI;
        if (!(nOVar == null || nOVar.Is() == null)) {
            this.Eq.SSI.Is().setSoundMute(this.Eq.sO);
        }
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.Eq.sO);
        sb.append(" mLastVolume=");
        sb.append(this.Eq.by.Is());
        Is is2 = this.Eq;
        is2.iEF.Is(is2.sO, str);
        if (!SSI.ID(this.Eq.vDE) || this.Eq.nO.get()) {
            Is is3 = this.Eq;
            is3.Tf.eV(is3.sO);
            feP fep = this.Eq.vDE;
            if (fep != null && fep.LCB() != null && this.Eq.vDE.LCB().Is() != null) {
                Is is4 = this.Eq;
                if (is4.iEF == null) {
                    return;
                }
                if (is4.sO) {
                    is4.vDE.LCB().Is().Da(this.Eq.iEF.eAq());
                } else {
                    is4.vDE.LCB().Is().VH(this.Eq.iEF.eAq());
                }
            }
        }
    }

    public void Is(int i) {
        if (i == 10000) {
            sO();
        }
    }

    public boolean Is(long j, boolean z) {
        com.bytedance.sdk.openadsdk.EM.bTR btr;
        this.Eq.SSI.vDE(false);
        this.aW = false;
        if (this.VH.EM()) {
            nO nOVar = this.Eq.SSI;
            if (nOVar == null || nOVar.Is() == null) {
                btr = new com.bytedance.sdk.openadsdk.EM.bTR();
            } else {
                btr = this.Eq.SSI.Is().getAdShowTime();
            }
            Is is = this.Eq;
            is.iEF.Is(is.SSI.vDE(), btr);
            HashMap hashMap = new HashMap();
            nO nOVar2 = this.Eq.SSI;
            if (nOVar2 != null) {
                hashMap.put("dynamic_show_type", Integer.valueOf(nOVar2.nO()));
                JSONObject Is = this.Eq.SSI.Is((JSONObject) null);
                if (Is != null) {
                    Iterator<String> keys = Is.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        try {
                            hashMap.put(next, Is.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            this.Eq.iEF.Is((C3794eyd3OXAZgV) new C3794eyd3OXAZgV() {
                public void Is(long j, int i) {
                    if (!bTR.this.aW) {
                        boolean unused = bTR.this.aW = true;
                        bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                        bTR.this.ID();
                        bTR.this.Eq.iEF.Is(j, j);
                        bTR.this.Eq.SSI.vDE(true);
                        bTR.this.rJU = (int) (System.currentTimeMillis() / 1000);
                        bTR btr = bTR.this;
                        if (!btr.Eq.AE) {
                            btr.sO();
                        }
                        if (bTR.this.Eq.vDE.SFV() == 36) {
                            Is is = bTR.this.Eq;
                            if (is.Eq) {
                                is.Xfp.Eq().Eq(bTR.this.Eq.vDE);
                                sWS.vDE();
                            }
                        }
                        if (bTR.this.Eq.vDE.SFV() == 21 && !bTR.this.Eq.vDE.vZ()) {
                            bTR.this.Eq.vDE.EM(true);
                            bTR.this.Eq.sp.uQ();
                        }
                        bTR btr2 = bTR.this;
                        Is is2 = btr2.Eq;
                        if (is2.AE) {
                            btr2.nO.Is((Da) btr2, btr2.vDE(5));
                        } else if (!btr2.eV || !is2.SSI.PLq()) {
                            Is is3 = bTR.this.Eq;
                            if (is3.Eq) {
                                if (!is3.vDE.qE()) {
                                    bTR.this.Is(false, 5);
                                    if (!feP.eV(bTR.this.Eq.vDE)) {
                                        bTR.this.Eq.iEF.Is("skip", true);
                                    }
                                } else if (bTR.this.Eq.SSI.nO() == 1) {
                                    bTR.this.Eq.jT.Eq();
                                }
                            } else if (!is3.vDE.qE()) {
                                if (!feP.eV(bTR.this.Eq.vDE)) {
                                    bTR.this.Eq.iEF.Is("skip", true);
                                }
                                bTR.this.oGK();
                            } else if (bTR.this.Eq.SSI.nO() == 1) {
                                bTR.this.Eq.jT.Eq();
                            }
                        }
                    }
                }

                public void vDE(long j, int i) {
                    bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                    ID id = bTR.this.Eq.sp.sWS;
                    if (id != null) {
                        id.nO();
                    }
                    if (bTR.this.Eq.iEF.rJU()) {
                        bTR.this.Da();
                        return;
                    }
                    bTR btr = bTR.this;
                    if (!btr.Eq.AE) {
                        btr.sO();
                    }
                    bTR.this.Eq.iEF.Dv();
                    bTR.this.Eq.SSI.Is(true);
                    bTR btr2 = bTR.this;
                    btr2.nO.Is((Da) btr2, btr2.vDE(3));
                }

                public void Is() {
                    bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                    bTR.this.ID();
                    bTR btr = bTR.this;
                    if (!btr.Eq.AE) {
                        btr.sO();
                    }
                    bTR btr2 = bTR.this;
                    btr2.nO.Is((Da) btr2, btr2.vDE(6));
                }

                public void Is(long j, long j2) {
                    Is is = bTR.this.Eq;
                    if (!is.vNj && is.iEF.rJU()) {
                        bTR.this.Eq.iEF.vDE(true);
                    }
                    if (!bTR.this.Eq.nO.get()) {
                        bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                        if (j != bTR.this.Eq.iEF.vZ()) {
                            bTR.this.ID();
                        }
                        if (bTR.this.Eq.iEF.rJU()) {
                            bTR.this.Eq.iEF.Is(j, j2);
                            int IU = bTR.this.VH.IU();
                            boolean z = bTR.this.Eq.SSI.VH() && IU != -1 && IU >= 0;
                            bTR btr = bTR.this;
                            long j3 = j / 1000;
                            btr.Da = (int) (btr.Eq.iEF.Zgl() - ((double) j3));
                            int i = (int) j3;
                            if ((bTR.this.Eq.ySz.get() || bTR.this.Eq.PLq.get()) && bTR.this.Eq.iEF.rJU()) {
                                bTR.this.Eq.iEF.feP();
                            }
                            bTR btr2 = bTR.this;
                            int i2 = btr2.Da;
                            if (i2 >= 0) {
                                btr2.Eq.jT.Is(String.valueOf(i2), (CharSequence) null);
                            }
                            bTR.this.Eq.sp.eV(i);
                            bTR.this.Is(j, j2);
                            nO nOVar = bTR.this.Eq.SSI;
                            if (!(nOVar == null || nOVar.Is() == null)) {
                                bTR.this.Eq.SSI.Is().setTime(String.valueOf(bTR.this.Da), i, 0, false);
                                bTR.this.Eq.SSI.Is().Is(j, j2);
                            }
                            bTR.this.Is((((float) j) * 1.0f) / ((float) j2));
                            bTR btr3 = bTR.this;
                            if (btr3.Da <= 0) {
                                return;
                            }
                            if (!z || i < IU || btr3.Eq.vDE.SFV() == 5) {
                                bTR btr4 = bTR.this;
                                btr4.Eq.jT.Is(String.valueOf(btr4.Da), (CharSequence) null);
                                return;
                            }
                            bTR.this.Eq.Is(true);
                            bTR btr5 = bTR.this;
                            btr5.Eq.jT.Is(String.valueOf(btr5.Da), TTAdDislikeToast.getSkipText());
                            bTR.this.Eq.jT.eV(true);
                        }
                    }
                }
            });
            boolean Is2 = this.Eq.iEF.Is(j, z, hashMap, this.vDE);
            if (Is2 && !z) {
                this.bTR = (int) (System.currentTimeMillis() / 1000);
            }
            return Is2;
        }
        com.bytedance.sdk.openadsdk.EM.bTR btr2 = new com.bytedance.sdk.openadsdk.EM.bTR();
        btr2.Is(System.currentTimeMillis(), 1.0f);
        Is is2 = this.Eq;
        is2.iEF.Is(is2.sp.rJU(), btr2);
        AnonymousClass4 r0 = new C3794eyd3OXAZgV() {
            public void Is(long j, int i) {
                Bm bm;
                if (!bTR.this.aW) {
                    boolean unused = bTR.this.aW = true;
                    bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                    bTR.this.ID();
                    bTR btr = bTR.this;
                    if (!btr.Eq.AE) {
                        btr.sO();
                    }
                    bTR.this.Eq.iEF.Is(j, j);
                    bTR.this.Eq.Dv.set(true);
                    if (bTR.this.Eq.vDE.zBs()) {
                        bTR.this.Eq.vDE.Ki(1);
                        bTR.this.Eq.sp.uQ();
                    }
                    if (bTR.this.Eq.vDE.SFV() == 21 && !bTR.this.Eq.vDE.vZ()) {
                        bTR.this.Eq.vDE.EM(true);
                        bTR.this.Eq.sp.uQ();
                    }
                    bTR.this.rJU = (int) (System.currentTimeMillis() / 1000);
                    bTR btr2 = bTR.this;
                    Is is = btr2.Eq;
                    if (is.AE) {
                        vDE.eV vDE = btr2.vDE(5);
                        vDE.eV = true;
                        bTR btr3 = bTR.this;
                        btr3.nO.Is((Da) btr3, vDE);
                    } else if (btr2.eV && is.SSI.PLq()) {
                    } else {
                        if (ID.EM(bTR.this.Eq.vDE) || ID.vDE(bTR.this.Eq.vDE) || ID.eV(bTR.this.Eq.vDE)) {
                            bTR.this.Is(false, 5);
                            if (ID.vDE(bTR.this.Eq.vDE) && (bm = bTR.this.Eq.mKm) != null) {
                                bm.Is(0);
                            }
                        } else if (!ID.Is(bTR.this.Eq.vDE) || bTR.this.Eq.YWK.get()) {
                            Is is2 = bTR.this.Eq;
                            if (is2.Eq) {
                                if (is2.vDE.qE()) {
                                    bTR.this.Eq.jT.Eq();
                                    return;
                                }
                                bTR.this.Is(false, 5);
                                if (!feP.eV(bTR.this.Eq.vDE)) {
                                    bTR.this.Eq.iEF.Is("skip", true);
                                }
                            } else if (is2.vDE.qE()) {
                                bTR.this.Eq.jT.Eq();
                            } else {
                                if (!feP.eV(bTR.this.Eq.vDE)) {
                                    bTR.this.Eq.iEF.Is("skip", true);
                                }
                                bTR.this.oGK();
                            }
                        } else {
                            bTR.this.Eq.Is(true);
                            bTR.this.Eq.jT.eV(true);
                        }
                    }
                }
            }

            public void vDE(long j, int i) {
                bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                ID id = bTR.this.Eq.sp.sWS;
                if (id != null) {
                    id.nO();
                }
                if (bTR.this.Eq.iEF.rJU()) {
                    bTR.this.Da();
                    return;
                }
                bTR.this.Eq.iEF.Dv();
                bTR btr = bTR.this;
                if (!btr.Eq.AE) {
                    btr.sO();
                }
                bTR btr2 = bTR.this;
                btr2.nO.Is((Da) btr2, btr2.vDE(3));
            }

            public void Is() {
                bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                bTR.this.ID();
                bTR btr = bTR.this;
                if (!btr.Eq.AE) {
                    btr.sO();
                }
                bTR btr2 = bTR.this;
                btr2.nO.Is((Da) btr2, btr2.vDE(6));
            }

            public void Is(long j, long j2) {
                Is is = bTR.this.Eq;
                if (!is.vNj && is.iEF.rJU()) {
                    bTR.this.Eq.iEF.vDE(true);
                }
                if (!bTR.this.Eq.nO.get()) {
                    bTR.this.Is.removeMessages(LogSeverity.NOTICE_VALUE);
                    if (j != bTR.this.Eq.iEF.vZ()) {
                        bTR.this.ID();
                    }
                    bTR.this.Eq.iEF.Is(j, j2);
                    bTR btr = bTR.this;
                    long j3 = j / 1000;
                    double d = (double) j3;
                    btr.Da = (int) (btr.Eq.iEF.Zgl() - d);
                    bTR btr2 = bTR.this;
                    int i = btr2.Da;
                    if (i >= 0) {
                        btr2.Eq.jT.Is(String.valueOf(i), (CharSequence) null);
                    }
                    bTR btr3 = bTR.this;
                    btr3.Da = (int) (btr3.Eq.iEF.Zgl() - d);
                    int i2 = (int) j3;
                    int IU = bTR.this.VH.IU();
                    boolean z = IU >= 0;
                    if ((bTR.this.Eq.ySz.get() || bTR.this.Eq.PLq.get()) && bTR.this.Eq.iEF.rJU()) {
                        bTR.this.Eq.iEF.feP();
                    }
                    bTR.this.Eq.sp.eV(i2);
                    bTR.this.Is(j, j2);
                    bTR.this.Is((((float) j) * 1.0f) / ((float) j2));
                    bTR btr4 = bTR.this;
                    if (btr4.Da > 0) {
                        btr4.Eq.jT.EM(true);
                        if (!z || i2 < IU) {
                            bTR btr5 = bTR.this;
                            btr5.Eq.jT.Is(String.valueOf(btr5.Da), (CharSequence) null);
                            return;
                        }
                        bTR.this.Eq.Is(true);
                        bTR btr6 = bTR.this;
                        btr6.Eq.jT.Is(String.valueOf(btr6.Da), TTAdDislikeToast.getSkipText());
                        bTR.this.Eq.jT.eV(true);
                    }
                }
            }
        };
        this.Eq.iEF.Is((C3794eyd3OXAZgV) r0);
        ID id = this.Eq.sp.sWS;
        if (id != null) {
            id.Is((C3794eyd3OXAZgV) r0);
        }
        boolean Is3 = this.Eq.iEF.Is(j, z, (Map<String, Object>) null, this.vDE);
        if (Is3 && !z) {
            this.bTR = (int) (System.currentTimeMillis() / 1000);
        }
        return Is3;
    }

    public void Is(long j, long j2) {
        if (!this.Eq.AE) {
            feP fep = this.VH;
            if (fep != null && fep.Hnc() >= 0 && this.VH.fwq() >= 0) {
                vDE(j, (long) this.VH.fwq());
            } else if (j2 > 0) {
                long j3 = (((long) this.Eq.qeX) * 1000) + j;
                if (this.zN == -1) {
                    this.zN = uQ.EM().SSI(String.valueOf(this.Eq.rJU)).rJU;
                }
                if (j2 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL && j3 >= 27000) {
                    sO();
                } else if (((float) (j3 * 100)) / ((float) j2) >= ((float) this.zN)) {
                    sO();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean Is(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && this.nO.VH().getBoolean("user_has_give_up_reward", false) && (SSI.Da(this.Eq.vDE) || runnable != null)) {
            if (runnable == null) {
                SFV();
            }
            return false;
        } else if (!uQ.EM().bTR(String.valueOf(this.Eq.rJU))) {
            if (runnable == null) {
                if (z) {
                    oGK();
                    return false;
                }
                SFV();
            }
            return false;
        } else if (this.nO.VH().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (SSI.Da(this.Eq.vDE)) {
                    SFV();
                    return false;
                } else if (z) {
                    oGK();
                    return false;
                } else {
                    SFV();
                }
            }
            return false;
        } else {
            this.Eq.ySz.set(true);
            this.Eq.iEF.feP();
            if (z) {
                this.Eq.DaZ.Bm();
            }
            final com.bytedance.sdk.openadsdk.core.widget.vDE vde = new com.bytedance.sdk.openadsdk.core.widget.vDE(Ki());
            this.vDE.vZ = vde;
            if (z) {
                vde.Is(feP).vDE(HO).Eq(iEF);
            } else {
                vde.Is(Xfp).vDE(DaZ).Eq(iEF);
            }
            this.vDE.vZ.Is((vDE.Is) new vDE.Is() {
                public void Is() {
                    bTR.this.Eq.iEF.ySz();
                    if (z) {
                        bTR.this.Eq.DaZ.eV(1000);
                    }
                    vde.dismiss();
                    bTR.this.Eq.ySz.set(false);
                }

                public void vDE() {
                    vde.dismiss();
                    bTR.this.nO.VH().putBoolean("user_has_give_up_reward", true);
                    bTR.this.Eq.ySz.set(false);
                    bTR.this.Eq.DaZ.rJU(Integer.MAX_VALUE);
                    Runnable runnable = runnable;
                    if (runnable != null) {
                        runnable.run();
                    } else if (!z) {
                        bTR.this.SFV();
                    } else if (!SSI.Da(bTR.this.Eq.vDE)) {
                        bTR.this.Eq.zN.rJU();
                        if (bTR.this.Eq.DaZ.Is()) {
                            bTR.this.Eq.DaZ.Is(4);
                        }
                        bTR.this.oGK();
                    } else if (bTR.this.Eq.DaZ.Is()) {
                        bTR.this.Eq.DaZ.Is(5);
                    } else {
                        bTR.this.SFV();
                    }
                }
            }).show();
            return true;
        }
    }

    public void Is(final String str, final JSONObject jSONObject) {
        if (!"skipToNextAd".equals(str) || this.Eq.Pal == null || this.nO.ySz() != null || !Is(SSI.Eq(this.Eq.vDE), false, (Runnable) new Runnable() {
            public void run() {
                bTR.super.Is(str, jSONObject);
            }
        })) {
            super.Is(str, jSONObject);
        }
    }
}
