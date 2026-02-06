package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.component.reward.vDE.vDE;
import com.bytedance.sdk.openadsdk.component.reward.view.Da;
import com.bytedance.sdk.openadsdk.component.reward.view.EM;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.HO;
import com.google.logging.type.LogSeverity;
import org.json.JSONObject;

public class eV {
    private Is Eq;
    private final Is Is;
    private final Da vDE;

    public interface Is {
        void Is(boolean z, boolean z2, boolean z3, vDE vde, int i);

        void feP();
    }

    public eV(Is is) {
        this.Is = is;
        this.vDE = new Da(is);
    }

    private void Da() {
        if (SSI.ID(this.Is.vDE)) {
            Is is = this.Is;
            if (is.sO) {
                is.jT.vDE(true);
                this.Is.DaZ.eV(true);
            }
        }
    }

    private int bTR() {
        int QOR = this.Is.vDE.QOR();
        if (QOR <= 5000 && QOR >= 0) {
            if (QOR < 1000) {
                QOR += 1000;
            }
            int Is2 = uQ.EM().Is(this.Is.vDE.aqf());
            if (Is2 <= 5000 && Is2 >= 0) {
                if (Is2 < 1000) {
                    Is2 += 1000;
                }
                return Math.min(QOR, Is2);
            }
        }
        return -1;
    }

    public void EM() {
        Is(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007a, code lost:
        if (com.bytedance.sdk.openadsdk.core.model.SSI.VH(r5.Is.vDE) == false) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Eq(com.bytedance.sdk.openadsdk.component.reward.vDE.vDE r6) {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            int r1 = r5.bTR()
            r0.Da = r1
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            int r1 = r0.Da
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            boolean r0 = r0.Bm()
            r1 = 0
            if (r0 != 0) goto L_0x00a4
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            int r2 = r0.Da
            r3 = -1
            r4 = 1
            if (r2 != r3) goto L_0x0058
            com.bytedance.sdk.openadsdk.activity.Da r2 = r0.Pal
            if (r2 != 0) goto L_0x0037
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.SSI.Da(r0)
            if (r0 == 0) goto L_0x0037
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = r0.Tf
            boolean r0 = r0.ID()
            if (r0 == 0) goto L_0x0037
            r6.Xfp()
            goto L_0x007d
        L_0x0037:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            com.bytedance.sdk.openadsdk.activity.Da r2 = r0.Pal
            if (r2 != 0) goto L_0x0053
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.SSI.nO(r0)
            if (r0 == 0) goto L_0x0053
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = r0.Tf
            boolean r0 = r0.ID()
            if (r0 == 0) goto L_0x0053
            r6.Xfp()
            goto L_0x007d
        L_0x0053:
            r6.sWS()
        L_0x0056:
            r6 = r4
            goto L_0x007e
        L_0x0058:
            if (r2 < 0) goto L_0x007d
            java.util.concurrent.atomic.AtomicBoolean r6 = r0.feP
            r6.set(r1)
            android.os.Message r6 = android.os.Message.obtain()
            r0 = 700(0x2bc, float:9.81E-43)
            r6.what = r0
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            int r2 = r0.Da
            r6.arg1 = r2
            com.bytedance.sdk.component.utils.zN r0 = r0.qE
            r0.sendMessage(r6)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r5.Is
            com.bytedance.sdk.openadsdk.core.model.feP r6 = r6.vDE
            boolean r6 = com.bytedance.sdk.openadsdk.core.model.SSI.VH(r6)
            if (r6 != 0) goto L_0x007d
            goto L_0x0056
        L_0x007d:
            r6 = r1
        L_0x007e:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r5.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r0 = r0.Tf
            boolean r0 = r0.SSI()
            if (r0 == 0) goto L_0x0089
            goto L_0x008a
        L_0x0089:
            r1 = r6
        L_0x008a:
            if (r1 == 0) goto L_0x00a3
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r5.Is
            com.bytedance.sdk.openadsdk.utils.Bm r0 = r6.mKm
            if (r0 == 0) goto L_0x00a3
            boolean r6 = r6.EM()
            if (r6 != 0) goto L_0x0099
            return r4
        L_0x0099:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r5.Is
            com.bytedance.sdk.openadsdk.utils.Bm r0 = r6.mKm
            int r6 = r6.Da
            long r1 = (long) r6
            r0.Is(r1)
        L_0x00a3:
            return r4
        L_0x00a4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.eV.Eq(com.bytedance.sdk.openadsdk.component.reward.vDE.vDE):boolean");
    }

    public void Is() {
        this.vDE.Is();
    }

    public Is eV() {
        return this.Eq;
    }

    public boolean rJU() {
        return this.vDE.eV();
    }

    public void vDE() {
        this.vDE.Eq();
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.eV eVVar) {
        this.vDE.Is(eVVar);
    }

    public void vDE(vDE vde) {
        int UIW = this.Is.vDE.UIW();
        if (SSI.uQ(this.Is.vDE)) {
            UIW = (this.Is.vDE.YC() + 1) * 1000;
        }
        if (UIW == -1) {
            if (!SSI.Da(this.Is.vDE)) {
                vde.sWS();
            } else if (!SSI.HO(this.Is.vDE) || !this.Is.DaZ.bTR()) {
                vde.Xfp();
                return;
            } else {
                vde.sWS();
                return;
            }
        } else if (UIW >= 0) {
            this.Is.jT.EM(false);
            if (!SSI.Da(this.Is.vDE)) {
                this.Is.qE.sendEmptyMessageDelayed(600, (long) UIW);
            } else if (!SSI.HO(this.Is.vDE) || !this.Is.DaZ.bTR()) {
                this.Is.qE.sendEmptyMessageDelayed(1, (long) UIW);
                return;
            } else {
                this.Is.qE.sendEmptyMessageDelayed(600, (long) UIW);
            }
        } else {
            return;
        }
        Bm bm = this.Is.mKm;
        if (bm != null) {
            bm.Is((long) UIW);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0124, code lost:
        if (r1.Ayh() == false) goto L_0x012d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(boolean r11, boolean r12, boolean r13, com.bytedance.sdk.openadsdk.component.reward.vDE.vDE r14, int r15) {
        /*
            r10 = this;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r10.Is
            if (r0 == 0) goto L_0x0018
            com.bytedance.sdk.openadsdk.rJU.vDE r0 = com.bytedance.sdk.openadsdk.rJU.vDE.Is()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            java.lang.String r2 = "videoForceBreak"
            r0.Is((java.lang.String) r2, (com.bytedance.sdk.openadsdk.core.model.feP) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.vDE
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE(r0)
        L_0x0018:
            java.util.Objects.toString(r14)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r10.Is
            android.app.Activity r0 = r0.Vf
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L_0x0201
            if (r14 != 0) goto L_0x0029
            goto L_0x0201
        L_0x0029:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r0 = r0.sp
            r0.eAq()
            r0 = 1
            if (r12 == 0) goto L_0x003a
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.sWS
            r1.set(r0)
        L_0x003a:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            boolean r2 = r1.zcA
            r3 = 0
            if (r2 == 0) goto L_0x00ae
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.YWK
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x00ae
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.VH((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 != 0) goto L_0x00ae
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 == 0) goto L_0x0071
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.sWS
            boolean r1 = r1.get()
            if (r1 == 0) goto L_0x0071
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.uQ
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x00ae
        L_0x0071:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 == 0) goto L_0x007e
            if (r13 == 0) goto L_0x007e
            return
        L_0x007e:
            boolean r1 = r10.vDE((boolean) r12)
            if (r1 != 0) goto L_0x0085
            return
        L_0x0085:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 != 0) goto L_0x00a3
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.EM((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 != 0) goto L_0x00a3
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ID.eV((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 == 0) goto L_0x00ae
        L_0x00a3:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r11 = r11.jT
            r11.Eq(r3)
            r14.sWS()
            return
        L_0x00ae:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            android.app.Activity r1 = r1.Vf
            boolean r1 = r1.isDestroyed()
            if (r1 == 0) goto L_0x00b9
            return
        L_0x00b9:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            android.app.Activity r1 = r1.Vf
            boolean r1 = r1.isFinishing()
            if (r1 == 0) goto L_0x00c4
            return
        L_0x00c4:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = r1.aQC()
            if (r1 == 0) goto L_0x00f1
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.view.nO r11 = r11.SSI
            if (r11 == 0) goto L_0x00e3
            com.bytedance.sdk.openadsdk.component.reward.view.EM r12 = r11.Is()
            if (r12 == 0) goto L_0x00e3
            com.bytedance.sdk.openadsdk.component.reward.view.EM r11 = r11.Is()
            com.bytedance.sdk.openadsdk.core.Da.Eq r11 = r11.getBrandBannerController()
            goto L_0x00e4
        L_0x00e3:
            r11 = 0
        L_0x00e4:
            if (r11 == 0) goto L_0x00e9
            r11.vDE()
        L_0x00e9:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            android.app.Activity r11 = r11.Vf
            r11.finish()
            return
        L_0x00f1:
            com.bytedance.sdk.openadsdk.component.reward.Is.eV$Is r1 = r10.Eq
            if (r1 == 0) goto L_0x00ff
            r0 = r1
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r0.Is(r1, r2, r3, r4, r5)
            return
        L_0x00ff:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
            r1.Dv()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r1 = r1.Tf
            r1.zN()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.PLq
            r1.set(r3)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            boolean r2 = r1.LD
            if (r2 == 0) goto L_0x0126
            com.bytedance.sdk.openadsdk.activity.Da r1 = r1.Pal
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.activity.eV
            if (r2 == 0) goto L_0x0126
            boolean r1 = r1.Ayh()
            if (r1 == 0) goto L_0x012d
        L_0x0126:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.eAq
            r1.set(r3)
        L_0x012d:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.Eq r1 = r1.vW
            r1.Is()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r2 = r1.jT
            boolean r4 = r1.bTR
            if (r4 != 0) goto L_0x0145
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = r1.BI()
            if (r1 == 0) goto L_0x0145
            r3 = r0
        L_0x0145:
            r2.Is((boolean) r3)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.nO
            boolean r1 = r1.getAndSet(r0)
            if (r1 == 0) goto L_0x0153
            return
        L_0x0153:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.vDE
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.SSI.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r1)
            if (r1 == 0) goto L_0x0197
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r1 = r1.Tf
            boolean r1 = r1.sp()
            if (r1 == 0) goto L_0x016e
            r1 = r0
            goto L_0x017b
        L_0x016e:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r1 = r1.Tf
            boolean r1 = r1.Dv()
            if (r1 != 0) goto L_0x017a
            r1 = -1
            goto L_0x017b
        L_0x017a:
            r1 = 2
        L_0x017b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "webview_state"
            r9.put(r2, r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.vDE
            java.lang.String r3 = r1.eV
            android.app.Activity r1 = r1.Vf
            boolean r7 = r1.isFinishing()
            r4 = r11
            r5 = r12
            r6 = r13
            r8 = r15
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r2, (java.lang.String) r3, (boolean) r4, (boolean) r5, (boolean) r6, (boolean) r7, (int) r8, (java.util.Map<java.lang.String, java.lang.Object>) r9)
        L_0x0197:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r12.vDE
            boolean r12 = r12.EM()
            if (r12 == 0) goto L_0x01b4
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r12.vDE
            boolean r12 = com.bytedance.sdk.openadsdk.core.model.SSI.bTR(r12)
            if (r12 == 0) goto L_0x01b4
            if (r11 == 0) goto L_0x01b4
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r12 = r12.jT
            r12.EM(r0)
        L_0x01b4:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r12.vDE
            boolean r12 = com.bytedance.sdk.openadsdk.core.model.SSI.bTR(r12)
            if (r12 == 0) goto L_0x01c5
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r12 = r12.jT
            r12.Eq(r0)
        L_0x01c5:
            r10.Da()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r12.vDE
            boolean r12 = com.bytedance.sdk.openadsdk.core.model.SSI.eV(r12)
            if (r12 == 0) goto L_0x01fe
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r12 = r10.Is
            boolean r13 = r12.yy
            if (r13 == 0) goto L_0x01fe
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r11 = r12.sp
            r12 = 8
            r11.EM(r12)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r11 = r11.jT
            r11.Eq(r0)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r11 = r11.sp
            r11.Eq()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.view.nO r11 = r11.SSI
            if (r11 == 0) goto L_0x01f6
            r11.rJU()
        L_0x01f6:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.Da r11 = r11.DaZ
            r11.ID()
            return
        L_0x01fe:
            r10.Is(r11, r14)
        L_0x0201:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.eV.Is(boolean, boolean, boolean, com.bytedance.sdk.openadsdk.component.reward.vDE.vDE, int):void");
    }

    private boolean vDE(boolean z) {
        EM Is2;
        if (!ID.Eq(this.Is.vDE) || (Is2 = this.Is.SSI.Is()) == null || Is2.EM != 0 || z) {
            return true;
        }
        this.Is.jT.Eq(false);
        return false;
    }

    public void Eq() {
        this.vDE.EM();
    }

    public void Is(boolean z, vDE vde) {
        Bm bm;
        if (!SSI.uQ(this.Is.vDE)) {
            this.Is.ID.set(z);
            vde.Bm();
            if (this.Is.vDE.sZy()) {
                this.Is.jT.EM(false);
            } else {
                Is is = this.Is;
                is.jT.EM(SSI.uQ(is.vDE));
            }
            Is is2 = this.Is;
            is2.jT.Eq(SSI.bTR(is2.vDE));
            if (this.Is.vDE.EM() && SSI.bTR(this.Is.vDE) && z) {
                this.Is.jT.EM(true);
            }
            this.Is.Tf.aW();
            ID id = this.Is.sp.sWS;
            if (id != null) {
                id.eV();
            }
            this.Is.sp.Eq();
            nO nOVar = this.Is.SSI;
            if (nOVar != null) {
                nOVar.rJU();
            }
            Da da = this.Is.DaZ;
            if (da != null) {
                da.bTR(Da.vDE);
            }
            Is is3 = this.Is;
            if (!TextUtils.isEmpty(feP.Is(is3.oGK, is3.vDE))) {
                Is is4 = this.Is;
                HO.Is(is4.Vf, SSI.vZ(is4.vDE), this.Is.vDE, vDE.Is.Eq);
                return;
            }
            if (feP.Eq(this.Is.vDE) && (bm = this.Is.JB) != null) {
                bm.rJU();
            }
            if (!feP.Is(this.Is.vDE) && (feP.Eq(this.Is.vDE) || !this.Is.Tf.Vf())) {
                Is is5 = this.Is;
                if (feP.Is(is5.vDE, is5.Tf.ID(), this.Is.Tf.qE(), this.Is.JB.eAq(), this.Is.Tf.vW()) || SSI.bTR(this.Is.vDE)) {
                    if (!feP.EM(this.Is.vDE) && !SSI.bTR(this.Is.vDE) && !feP.Eq(this.Is.vDE)) {
                        this.Is.Tf.Is(true, 0, (String) null);
                    }
                    if (!SSI.bTR(this.Is.vDE)) {
                        Eq(vde);
                    } else if (!SSI.HO(this.Is.vDE) || this.Is.Tf.sp()) {
                        if (this.Is.Tf.sp() && this.Is.DaZ.EM() != null) {
                            this.Is.DaZ.EM().Is(1);
                        }
                        vDE(vde);
                    } else if (!this.Is.Tf.ID()) {
                        if (this.Is.DaZ.EM() != null) {
                            this.Is.DaZ.EM().Is(2);
                        }
                        this.Is.DaZ.eV();
                        return;
                    } else {
                        if (this.Is.DaZ.EM() != null) {
                            this.Is.DaZ.EM().Is(-1);
                        }
                        this.Is.DaZ.rJU();
                        this.Is.jT.EM(false);
                        Is is6 = this.Is;
                        is6.DaZ.Is(is6.zN.eV());
                        return;
                    }
                    Is(vde);
                    return;
                }
            }
            EM();
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde) {
        this.Is.Tf.Is(0.0f);
        this.Is.sp.Is(0.0f);
        if (!feP.Eq(this.Is.vDE)) {
            this.Is.JB.Is(8);
            this.Is.Tf.Is(0);
            this.Is.Tf.Ki();
        } else {
            this.Is.Tf.Is(8);
            this.Is.JB.Is(0);
            this.Is.JB.bTR();
        }
        if (this.Is.bTR) {
            Ayh.Is((View) vde.Bm, 0);
            this.Is.sp.rJU(8);
        }
        this.Is.sp.EM(8);
        this.Is.sp.bTR();
        if (feP.Eq(this.Is.vDE)) {
            this.Is.qE.sendEmptyMessageDelayed(LogSeverity.EMERGENCY_VALUE, 100);
            return;
        }
        this.Is.qE.sendEmptyMessageDelayed(500, 100);
        Is is = this.Is;
        is.Tf.Is(is.sO, true);
        this.Is.Tf.Eq(true);
        this.Is.Tf.vDE(true);
        vW eAq = this.Is.Tf.eAq();
        if (eAq != null) {
            eAq.Is("prerender_page_show", (JSONObject) null);
        }
    }

    public void Is(boolean z) {
        if (!feP.EM(this.Is.vDE)) {
            this.Is.Tf.Is(false, 408, "end_card_timeout");
        }
        this.Is.Tf.by();
        this.Is.Tf.Is(8);
        this.Is.JB.Is(8);
        Is is = this.Is;
        if (is.bTR) {
            Ayh.Is((View) is.fbV.Bm, 8);
            this.Is.sp.rJU(0);
        }
        this.Is.sp.EM(8);
        if (!this.Is.vDE.sZy()) {
            com.bytedance.sdk.openadsdk.activity.Da da = this.Is.Pal;
            if (da != null) {
                this.vDE.Is(da.Vf().bTR());
            }
            this.vDE.vDE();
        } else if (!this.vDE.Is(this.Is.iEF)) {
            this.Is.Vf.finish();
        }
        this.Is.sp.bTR();
        if (z) {
            Eq(this.Is.fbV);
        }
        this.Is.jT.Eq(false);
        Is is2 = this.Is;
        is2.zN.Is(is2.vDE.hD());
    }

    public void Is(Is is) {
        this.Eq = is;
    }
}
