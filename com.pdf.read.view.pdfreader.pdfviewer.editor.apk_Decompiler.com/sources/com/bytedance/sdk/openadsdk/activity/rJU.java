package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.top.vDE;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.Xfp;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;

public class rJU extends Is {
    /* access modifiers changed from: private */
    public boolean Da;
    private boolean bTR;
    int rJU;

    public rJU(vDE vde, feP fep, int i, int i2, boolean z) {
        super(vde, fep, i, i2, z);
    }

    private void rJU(int i) {
        this.Eq.jT.Is((String) null, new SpannableStringBuilder(String.format(iEF.Is(uQ.Is(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(i)})));
    }

    public void EM() {
        super.EM();
        Is is = this.Eq;
        if (is == null || !vDE(is.vDE) || Is(this.Eq.vDE)) {
            return;
        }
        if (this.bTR) {
            this.bTR = false;
            oGK();
        } else if (this.Eq.Tf.JB()) {
            oGK();
        }
    }

    public void Is(Bundle bundle) {
    }

    public boolean a_() {
        return false;
    }

    public String b_() {
        return "fullscreen_interstitial_ad";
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
                    if (rJU.this.Eq.Tf.SSI() && rJU.this.Eq.nO.get()) {
                        boolean vZ = rJU.this.Eq.JB.vZ();
                        rJU.this.Eq.Tf.rJU(vZ);
                        rJU.this.Eq.sp.rJU(8);
                        rJU.this.Eq.qE.sendEmptyMessageDelayed(600, 5000);
                        if (!feP.Eq(rJU.this.Eq.vDE)) {
                            return;
                        }
                        if (feP.Eq(rJU.this.Eq.vDE) && vZ) {
                            return;
                        }
                    }
                    rJU.this.Eq.Tf.hi();
                    rJU.this.Eq.JB.PLq();
                    rJU.this.Eq.zN.rJU();
                    rJU.this.oGK();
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
                if (!SSI.Da(rJU.this.Eq.vDE) || (!SSI.uQ(rJU.this.Eq.vDE) && !rJU.this.Eq.nO.get())) {
                    if (SSI.uQ(rJU.this.Eq.vDE) || (ID.Is(rJU.this.Eq.vDE) && !rJU.this.Eq.YWK.get())) {
                        if (!SSI.Da(rJU.this.Eq.vDE) && rJU.this.Eq.DaZ.Is()) {
                            rJU.this.Eq.DaZ.Is(4);
                        }
                        rJU.this.oGK();
                        return;
                    }
                    rJU.this.Eq.iEF.vW();
                    sWS.Is is = new sWS.Is();
                    is.vDE(rJU.this.Eq.iEF.eAq());
                    is.EM(rJU.this.Eq.iEF.DaZ());
                    is.Eq(rJU.this.Eq.iEF.YWK());
                    is.Eq(3);
                    is.EM(rJU.this.Eq.iEF.Xfp());
                    is.Is(rJU.this.Eq.iEF.vDE());
                    com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(rJU.this.Eq.iEF.Da(), is, rJU.this.Eq.iEF.eV());
                    Xfp.Eq(rJU.this.Eq.rJU);
                    rJU.this.Eq.iEF.Is("skip", false);
                    rJU.this.Eq.jT.EM(false);
                    rJU rju = rJU.this;
                    if (rju.Eq.Eq) {
                        rju.Is(true, 4);
                    } else {
                        rju.oGK();
                    }
                    feP fep = rJU.this.Eq.vDE;
                    if (!(fep == null || fep.LCB() == null)) {
                        Is is2 = rJU.this.Eq;
                        if (is2.iEF != null) {
                            is2.vDE.LCB().Is().rJU(rJU.this.Eq.iEF.eAq());
                            rJU.this.Eq.vDE.LCB().Is().eV(rJU.this.Eq.iEF.eAq());
                        }
                    }
                    eV.Is(rJU.this.Eq.vDE, 5);
                } else if (rJU.this.Eq.DaZ.Is()) {
                    rJU.this.Eq.DaZ.Is(5);
                } else {
                    rJU.this.Eq.Tf.Da();
                }
            }

            public void vDE(View view) {
                rJU.this.c_();
            }

            public void Is(View view, String str) {
                rJU.this.Is(str);
            }
        });
    }

    public void e_() {
        if (this.Eq.vDE.DDX() != 100.0f) {
            this.bTR = true;
        }
        UYW();
    }

    public void f_() {
    }

    public void nO() {
        OD();
        if (this.VH.EM()) {
            this.Eq.SSI.eAq();
        }
    }

    public void sp() {
        super.sp();
        this.Da = false;
        this.Eq.SSI.vDE(false);
        this.Eq.iEF.oGK();
    }

    public void vDE() {
        if (!feP.eV(this.Eq.vDE)) {
            Is is = this.Eq;
            if (!is.Eq) {
                is.jT.Is((String) null, "X");
                this.Eq.jT.eV(true);
            }
        }
        this.Eq.jT.Is((String) null, TTAdDislikeToast.getSkipText());
        this.Eq.jT.eV(true);
    }

    private boolean Is(feP fep) {
        return fep == null || fep.DDX() == 100.0f;
    }

    private boolean vDE(feP fep) {
        if (fep == null) {
            return false;
        }
        return uQ.EM().Dv(String.valueOf(this.Eq.rJU));
    }

    /* access modifiers changed from: private */
    public void eV(int i) {
        int TWC = this.Eq.vDE.TWC();
        if (uQ.EM().eV(String.valueOf(this.Eq.rJU)) && (feP.eV(this.Eq.vDE) || this.Eq.Eq)) {
            Is is = this.Eq;
            if (!is.lc) {
                is.Is(true);
            }
            if (i <= TWC) {
                rJU(TWC - i);
                this.Eq.jT.eV(false);
                return;
            }
            vDE();
        } else if (i >= TWC) {
            Is is2 = this.Eq;
            if (!is2.lc) {
                is2.Is(true);
            }
            vDE();
        }
    }

    public void Is(String str) {
        Is is = this.Eq;
        is.sO = !is.sO;
        nO nOVar = is.SSI;
        if (!(nOVar == null || nOVar.Is() == null)) {
            this.Eq.SSI.Is().setSoundMute(this.Eq.sO);
        }
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.vDE;
        if (!(vde == null || vde.EM() == null)) {
            this.vDE.EM().Is(this.Eq.sO);
        }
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

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Is(long r10, boolean r12) {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.view.nO r0 = r0.SSI
            r1 = 0
            r0.vDE(r1)
            r9.Da = r1
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r9.VH
            boolean r0 = r0.EM()
            if (r0 == 0) goto L_0x00ab
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.view.nO r0 = r0.SSI
            if (r0 == 0) goto L_0x002b
            com.bytedance.sdk.openadsdk.component.reward.view.EM r0 = r0.Is()
            if (r0 == 0) goto L_0x002b
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.view.nO r0 = r0.SSI
            com.bytedance.sdk.openadsdk.component.reward.view.EM r0 = r0.Is()
            com.bytedance.sdk.openadsdk.EM.bTR r0 = r0.getAdShowTime()
            goto L_0x0030
        L_0x002b:
            com.bytedance.sdk.openadsdk.EM.bTR r0 = new com.bytedance.sdk.openadsdk.EM.bTR
            r0.<init>()
        L_0x0030:
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE r1 = r9.vDE
            if (r1 == 0) goto L_0x004a
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.component.reward.vDE.VH
            if (r2 == 0) goto L_0x004a
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Eq
            boolean r3 = r2.Dr
            if (r3 != 0) goto L_0x004a
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
            com.bytedance.sdk.openadsdk.component.reward.vDE.VH r1 = (com.bytedance.sdk.openadsdk.component.reward.vDE.VH) r1
            android.widget.FrameLayout r1 = r1.aW()
            r2.Is((android.widget.FrameLayout) r1, (com.bytedance.sdk.openadsdk.EM.bTR) r0)
            goto L_0x0057
        L_0x004a:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r1.iEF
            com.bytedance.sdk.openadsdk.component.reward.view.nO r1 = r1.SSI
            android.widget.FrameLayout r1 = r1.vDE()
            r2.Is((android.widget.FrameLayout) r1, (com.bytedance.sdk.openadsdk.EM.bTR) r0)
        L_0x0057:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.view.nO r0 = r0.SSI
            if (r0 == 0) goto L_0x0092
            int r0 = r0.nO()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "dynamic_show_type"
            r7.put(r1, r0)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.view.nO r0 = r0.SSI
            r1 = 0
            org.json.JSONObject r0 = r0.Is((org.json.JSONObject) r1)
            if (r0 == 0) goto L_0x0092
            java.util.Iterator r1 = r0.keys()
        L_0x007e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0092
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x007e }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x007e }
            goto L_0x007e
        L_0x0092:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r0 = r0.iEF
            com.bytedance.sdk.openadsdk.activity.rJU$3 r1 = new com.bytedance.sdk.openadsdk.activity.rJU$3
            r1.<init>()
            r0.Is((oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r3 = r0.iEF
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE r8 = r9.vDE
            r4 = r10
            r6 = r12
            boolean r10 = r3.Is(r4, r6, r7, r8)
            return r10
        L_0x00ab:
            com.bytedance.sdk.openadsdk.EM.bTR r0 = new com.bytedance.sdk.openadsdk.EM.bTR
            r0.<init>()
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.Is(r1, r3)
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE r1 = r9.vDE
            if (r1 == 0) goto L_0x00cf
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.component.reward.vDE.VH
            if (r2 == 0) goto L_0x00cf
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
            com.bytedance.sdk.openadsdk.component.reward.vDE.VH r1 = (com.bytedance.sdk.openadsdk.component.reward.vDE.VH) r1
            android.widget.FrameLayout r1 = r1.aW()
            r2.Is((android.widget.FrameLayout) r1, (com.bytedance.sdk.openadsdk.EM.bTR) r0)
            goto L_0x00dc
        L_0x00cf:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r1.iEF
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r1 = r1.sp
            android.widget.FrameLayout r1 = r1.rJU()
            r2.Is((android.widget.FrameLayout) r1, (com.bytedance.sdk.openadsdk.EM.bTR) r0)
        L_0x00dc:
            com.bytedance.sdk.openadsdk.activity.rJU$4 r0 = new com.bytedance.sdk.openadsdk.activity.rJU$4
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            r1.Is((oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV) r0)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r1 = r1.sp
            com.bytedance.sdk.openadsdk.core.model.ID r1 = r1.sWS
            if (r1 == 0) goto L_0x00f3
            r1.Is((oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV) r0)
        L_0x00f3:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r9.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r0.iEF
            r5 = 0
            com.bytedance.sdk.openadsdk.component.reward.vDE.vDE r6 = r9.vDE
            r2 = r10
            r4 = r12
            boolean r10 = r1.Is(r2, r4, r5, r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.rJU.Is(long, boolean):boolean");
    }
}
