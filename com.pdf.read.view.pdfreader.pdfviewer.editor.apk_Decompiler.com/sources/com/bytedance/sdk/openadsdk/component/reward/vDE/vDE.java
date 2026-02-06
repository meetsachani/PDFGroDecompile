package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.vZ;
import com.bytedance.sdk.openadsdk.component.reward.Is.Da;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.Is.uQ;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.eAq;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.eV;
import com.bytedance.sdk.openadsdk.core.widget.PLq;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.google.logging.type.LogSeverity;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;

public abstract class vDE extends Is {
    public LinearLayout Bm;
    protected String PLq;
    protected eV eAq;
    private rJU sWS;
    public com.bytedance.sdk.openadsdk.core.widget.vDE vZ;

    public interface Is {
        void Is(boolean z);
    }

    public vDE(com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        super(is);
    }

    public void Bm() {
        com.bytedance.sdk.openadsdk.core.widget.vDE vde = this.vZ;
        if (vde != null && vde.isShowing()) {
            this.vZ.dismiss();
        }
    }

    public RFEndCardBackUpLayout Da() {
        return new RFEndCardBackUpLayout(this.Is.oGK);
    }

    public void DaZ() {
        this.eAq = this.Is.zN.Eq();
    }

    public void Dv() {
    }

    public Is EM() {
        return null;
    }

    public void HO() {
        nO nOVar = this.Is.SSI;
        if (nOVar != null) {
            nOVar.rJU();
        }
        eAq eaq = this.Is.sp;
        if (eaq != null) {
            eaq.Bm();
        }
        this.Is.iEF.Tf();
        if (!eV()) {
            this.Is.nO.get();
        }
        uQ uQVar = this.Is.Tf;
        if (uQVar != null) {
            uQVar.YWK();
        }
        Da da = this.Is.DaZ;
        if (da != null) {
            da.bTR(Da.Is);
        }
        eAq eaq2 = this.Is.sp;
        if (eaq2 != null) {
            eaq2.eAq();
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.eV eVVar = this.Is.Zgl;
        if (eVVar != null) {
            eVVar.Eq();
        }
        Bm bm = this.Is.mKm;
        if (bm != null) {
            bm.Eq();
        }
    }

    public void ID() {
        int i;
        if (this.Is.nO.get()) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
            if (!is.bTR && is.feP.getAndSet(false) && ((i = this.Is.Da) >= 0 || i == -1)) {
                Message obtain = Message.obtain();
                obtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
                obtain.arg1 = is2.Da;
                is2.qE.sendMessage(obtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = this.Is;
        if (is3.VH > 0 && is3.HO.getAndSet(false)) {
            Message obtain2 = Message.obtain();
            obtain2.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is4 = this.Is;
            obtain2.arg1 = is4.VH;
            is4.qE.sendMessage(obtain2);
        }
    }

    public abstract void Is(FrameLayout frameLayout);

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde, zN zNVar) {
        super.Is(vde, zNVar);
        if (this.Is.vDE.EM()) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
            if (is.zcA) {
                is.Tf.Is(false);
            }
        }
        if (SSI.uQ(this.Is.vDE)) {
            this.Is.DaZ.eAq();
        }
    }

    public void PLq() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        is.hi.Is(is.EM);
        this.Is.sp.vDE();
        this.Is.Zgl.Is();
        if (!this.Is.vDE.sZy()) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
            if (is2.bTR && TextUtils.isEmpty(feP.Is(is2.oGK, this.vDE))) {
                eAq();
            }
            this.Is.Tf.Is();
            this.Is.JB.Is();
        }
        this.Is.DaZ.sWS();
        this.Is.jT.Is();
        if (SSI.rJU(this.Is.vDE)) {
            this.Is.sp.EM();
            Ayh.Is((View) this.Is.Tf.nO(), 4);
        }
        if (!ID.EM(this.Is.vDE) && !ID.vDE(this.Is.vDE) && !ID.eV(this.Is.vDE)) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = this.Is;
            eAq eaq = is3.sp;
            int vDE = Ayh.vDE(is3.oGK, (float) is3.sIi);
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is4 = this.Is;
            eaq.Is(vDE, Ayh.vDE(is4.oGK, (float) is4.UJ));
            this.Is.Xfp.Is();
            if (SSI.uQ(this.Is.vDE)) {
                this.Is.Tf.Is(true);
                this.Is.Tf.eV();
                Is(false, false, false, vDE.C0065vDE.Eq);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is5 = this.Is;
            if (is5.cW) {
                is5.sp.Is(0);
            }
        }
    }

    public void SSI() {
        feP fep;
        if (rJU() || (!(this instanceof Da) && !(this instanceof VH))) {
            if (!this.VH.Is(this.eV.Bm(), false)) {
                this.nO.removeMessages(LogSeverity.NOTICE_VALUE);
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
                if (is.AE) {
                    com.bytedance.sdk.openadsdk.activity.Da da = is.Pal;
                    if (da instanceof com.bytedance.sdk.openadsdk.activity.Is) {
                        ((com.bytedance.sdk.openadsdk.activity.Is) da).SSI();
                    }
                }
                Is(vDE.C0065vDE.Is);
                YWK ywk = this.eV;
                ywk.Is(ywk.jT() ^ true ? 1 : 0, 4);
            }
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
            if (is2 != null && (fep = is2.vDE) != null && is2.mKm != null && fep.aQC()) {
                com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = this.Is;
                is3.mKm.Is(is3.iEF.SSI());
                return;
            }
            return;
        }
        this.Is.zN.vDE();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0111, code lost:
        if (r2.Is == 1) goto L_0x012c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View VH() {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.core.eV.Eq r0 = new com.bytedance.sdk.openadsdk.core.eV.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r9.Is
            android.app.Activity r1 = r1.Vf
            r0.<init>(r1)
            int r1 = com.bytedance.sdk.openadsdk.utils.YWK.IKr
            r0.setId(r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r9.Is
            android.app.Activity r1 = r1.Vf
            com.bytedance.sdk.openadsdk.core.eV.EM r1 = com.bytedance.sdk.openadsdk.core.widget.rJU.vDE(r1)
            r2 = 520093708(0x1f00000c, float:2.7105093E-20)
            r1.setId(r2)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r3 = -2
            r2.<init>(r3, r3)
            r4 = 8388661(0x800035, float:1.1755018E-38)
            r2.gravity = r4
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r9.Is
            android.app.Activity r4 = r4.Vf
            r5 = 1101004800(0x41a00000, float:20.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r4, (float) r5)
            r2.topMargin = r4
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r9.Is
            android.app.Activity r4 = r4.Vf
            r5 = 1098907648(0x41800000, float:16.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r4, (float) r5)
            r2.rightMargin = r4
            r1.setLayoutParams(r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Is
            android.app.Activity r2 = r2.Vf
            java.lang.String r4 = "tt_ad_close_text"
            java.lang.String r2 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r2, (java.lang.String) r4)
            r1.setContentDescription(r2)
            r2 = 8
            r1.setVisibility(r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Is
            com.bytedance.sdk.openadsdk.activity.Da r2 = r2.Pal
            r4 = 1096810496(0x41600000, float:14.0)
            if (r2 == 0) goto L_0x0069
            com.bytedance.sdk.openadsdk.activity.vDE r2 = r2.Vf()
            boolean r2 = r2.HO()
            if (r2 != 0) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            r2 = 0
            goto L_0x008e
        L_0x0069:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Is
            android.app.Activity r5 = r2.Vf
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r2.vDE
            com.bytedance.sdk.openadsdk.core.widget.PAGLogoView r2 = com.bytedance.sdk.openadsdk.core.widget.PAGLogoView.createPAGLogoViewByMaterial(r5, r2)
            r5 = 520093757(0x1f00003d, float:2.710525E-20)
            r2.setId(r5)
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r9.Is
            android.app.Activity r6 = r6.Vf
            int r6 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r6, (float) r4)
            r5.<init>(r3, r6)
            r6 = 8388691(0x800053, float:1.175506E-38)
            r5.gravity = r6
            r2.setLayoutParams(r5)
        L_0x008e:
            com.bytedance.sdk.openadsdk.core.eV.EM r5 = new com.bytedance.sdk.openadsdk.core.eV.EM
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r9.Is
            android.app.Activity r6 = r6.Vf
            r5.<init>(r6)
            int r6 = com.bytedance.sdk.openadsdk.utils.YWK.Rr
            r5.setId(r6)
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r7 = r9.Is
            android.app.Activity r7 = r7.Vf
            r8 = 1107296256(0x42000000, float:32.0)
            int r7 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r7, (float) r8)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r8 = r9.Is
            android.app.Activity r8 = r8.Vf
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r8, (float) r4)
            r6.<init>(r7, r4)
            r4 = 8388693(0x800055, float:1.1755063E-38)
            r6.gravity = r4
            r5.setLayoutParams(r6)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r9.Is
            android.app.Activity r4 = r4.Vf
            r6 = 1091567616(0x41100000, float:9.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r4, (float) r6)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r7 = r9.Is
            android.app.Activity r7 = r7.Vf
            int r6 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r7, (float) r6)
            r7 = 0
            r5.setPadding(r4, r7, r6, r7)
            android.widget.ImageView$ScaleType r4 = android.widget.ImageView.ScaleType.FIT_CENTER
            r5.setScaleType(r4)
            com.bytedance.sdk.openadsdk.core.widget.nO r4 = new com.bytedance.sdk.openadsdk.core.widget.nO
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r9.Is
            android.app.Activity r6 = r6.Vf
            r4.<init>(r6)
            int r6 = com.bytedance.sdk.openadsdk.utils.YWK.vAr
            r4.setId(r6)
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r7 = -1
            r6.<init>(r7, r7)
            r4.setLayoutParams(r6)
            r6 = 1
            r4.setClickable(r6)
            r4.setFocusable(r6)
            if (r2 == 0) goto L_0x00f9
            r0.addView(r2)
        L_0x00f9:
            r0.addView(r5)
            r0.addView(r4)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Is
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r2.vDE
            boolean r2 = r2.sp()
            if (r2 == 0) goto L_0x0113
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r9.Is
            boolean r4 = r2.AE
            if (r4 == 0) goto L_0x0113
            int r2 = r2.Is
            if (r2 == r6) goto L_0x012c
        L_0x0113:
            com.bytedance.sdk.openadsdk.component.reward.top.Eq r2 = new com.bytedance.sdk.openadsdk.component.reward.top.Eq
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r4 = r9.Is
            android.app.Activity r4 = r4.Vf
            r2.<init>(r4)
            int r4 = com.bytedance.sdk.openadsdk.utils.YWK.Vdi
            r2.setId(r4)
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r4.<init>(r7, r3)
            r2.setLayoutParams(r4)
            r0.addView(r2)
        L_0x012c:
            r0.addView(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.vDE.vDE.VH():android.view.View");
    }

    public void Xfp() {
        this.Is.jT.Eq();
        this.Is.jT.eV(true);
    }

    public void YWK() {
        this.nO.removeMessages(LogSeverity.NOTICE_VALUE);
    }

    public abstract void bTR();

    public void eAq() {
        LinearLayout linearLayout = (LinearLayout) this.Is.Ayh.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.vZ);
        this.Bm = linearLayout;
        Ayh.Is((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        is.vH = new vZ(is.Vf, is.vDE, "landingpage_endcard");
        this.Is.vH.Eq().setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                vDE.this.Is.sp.nO().performClick();
            }
        });
        this.Bm.addView(this.Is.vH.eV(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
        is2.Tf.Is(is2.vH);
    }

    public abstract boolean eV();

    public void feP() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        if (is != null) {
            eAq eaq = is.sp;
            if (eaq != null) {
                eaq.YWK();
            }
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
            boolean z = is2.sO;
            is2.by.Is();
            DeviceUtils.bTR();
            this.Is.Tf.ySz();
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = this.Is;
            if (is3.sO) {
                is3.Vf.runOnUiThread(new Runnable() {
                    public void run() {
                        if (vDE.this.Is.by.Is() > 0) {
                            vDE.this.Is.by.Is(false);
                        }
                    }
                });
            }
        }
    }

    public final void hi() {
        if (!this.Is.Vf.isFinishing()) {
            this.Is.Tf.sWS();
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
            String str = is.EM ? "reward_endcard" : "fullscreen_endcard";
            is.Tf.Is(this.sWS, str, is.Ki);
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
            if (is2.yy) {
                is2.DaZ.Is(this.sWS, is2.sO);
            }
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is3 = this.Is;
            is3.Tf.Is(str, is3.Ki);
            this.Is.Tf.eV();
        }
    }

    public void iEF() {
        com.bytedance.sdk.openadsdk.component.reward.Is.vZ vZVar;
        Da da;
        if (com.bytedance.sdk.openadsdk.core.uQ.EM().ySz(String.valueOf(this.Is.rJU)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
            int Is2 = is.EM ? SSI.Eq(is.vDE) ? com.bytedance.sdk.openadsdk.core.uQ.EM().Is(String.valueOf(this.Is.rJU), true) : this.Is.vDE.IU() : SSI.Eq(is.vDE) ? com.bytedance.sdk.openadsdk.core.uQ.EM().Is(String.valueOf(this.Is.rJU), false) : this.Is.vDE.TWC();
            eAq eaq = this.Is.sp;
            if (eaq != null && eaq.VH()) {
                eAq eaq2 = this.Is.sp;
                if (eaq2 != null) {
                    eaq2.nO().performClick();
                }
            } else if ((!this.Is.nO.get() || SSI.Eq(this.Is.vDE)) && Is2 != -1) {
                YWK ywk = this.Is.iEF;
                if (((ywk != null && ywk.vZ() >= ((long) Is2) * 1000) || ((da = this.Is.DaZ) != null && da.EM(Is2))) && (vZVar = this.Is.jT) != null) {
                    vZVar.EM();
                }
            }
        }
    }

    public View nO() {
        bTR btr;
        if (this.vDE.Pal() != 5) {
            btr = new bTR(this.Is.Vf);
            btr.setId(com.bytedance.sdk.openadsdk.utils.YWK.XLR);
        } else {
            btr = null;
        }
        Objects.toString(btr);
        return btr;
    }

    public abstract boolean rJU();

    public void sWS() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        if (!is.bTR && is.EM()) {
            this.Is.jT.eV();
            com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.Is;
            if (!is2.AE || !(is2.Pal instanceof com.bytedance.sdk.openadsdk.activity.Is)) {
                is2.sp.rJU(0);
            }
        }
    }

    public void uQ() {
        if (this.Is.Pal != null || ((!SSI.vDE(this.vDE) && !SSI.Eq(this.vDE)) || (SSI.nO(this.vDE) && this.Is.Tf.Ayh() && !this.Is.Tf.oGK()))) {
            ID();
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        if (is != null) {
            Bm bm = is.mKm;
            if (bm != null) {
                bm.Is();
            }
            this.Is.Is();
        }
    }

    public void vZ() {
    }

    public void ySz() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        if (is != null) {
            is.vNj = false;
            boolean z = is.sO;
            if (!is.PLq.get()) {
                this.Is.iEF.sWS();
            }
            YWK();
            this.Is.Tf.feP();
            this.Is.DaZ.YWK();
            this.Is.HO.set(true);
            if (this.Is.nO.get()) {
                this.Is.feP.set(true);
            }
            Bm bm = this.Is.mKm;
            if (bm != null) {
                bm.vDE();
            }
            this.Is.vDE();
        }
    }

    public boolean zN() {
        return true;
    }

    public void Is(VH vh) {
        Is((FrameLayout) vh, this.Is);
    }

    public void Is(boolean z, boolean z2, boolean z3, int i) {
        this.Is.Zgl.Is(z, z2, z3, this, i);
    }

    public void Is(int i) {
        this.eV.Dv();
        Is(false, true, false, i);
        if (this.Is.EM) {
            this.VH.Is(10000);
        }
    }

    public void Is(rJU rju) {
        this.sWS = rju;
        Eq();
        if (!this.Is.vDE.sZy() && zN()) {
            hi();
        }
        if (zN()) {
            this.Is.Zgl.vDE();
        }
        if (ID.EM(this.Is.vDE) || ID.eV(this.Is.vDE)) {
            this.nO.sendEmptyMessageDelayed(500, 100);
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        is.sp.Is(is.Zc == 100.0f);
        DaZ();
        bTR();
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x025b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.os.Message r13) {
        /*
            r12 = this;
            int r0 = r13.what
            r1 = 1
            if (r0 == r1) goto L_0x025f
            r2 = 300(0x12c, float:4.2E-43)
            if (r0 == r2) goto L_0x01fc
            r2 = 400(0x190, float:5.6E-43)
            r3 = 0
            if (r0 == r2) goto L_0x01f0
            r1 = 500(0x1f4, float:7.0E-43)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == r1) goto L_0x0187
            r1 = 600(0x258, float:8.41E-43)
            if (r0 == r1) goto L_0x0183
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r1 = "s"
            r6 = 700(0x2bc, float:9.81E-43)
            if (r0 == r6) goto L_0x0108
            r6 = 800(0x320, float:1.121E-42)
            if (r0 == r6) goto L_0x00ca
            r2 = 900(0x384, float:1.261E-42)
            if (r0 == r2) goto L_0x002a
            goto L_0x025e
        L_0x002a:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.HO
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x025e
            int r13 = r13.arg1
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r0 = r0.iEF
            double r6 = r0.Zgl()
            long r8 = (long) r13
            r10 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r10 = r10 * r6
            long r10 = (long) r10
            r12.Is((long) r8, (long) r10)
            if (r13 <= 0) goto L_0x00a6
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r0 = r0.jT
            r0.vDE()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r0 = r0.jT
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r9 = r13 / 1000
            r8.append(r9)
            r8.append(r1)
            java.lang.String r1 = r8.toString()
            r0.Is((java.lang.CharSequence) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r0 = r0.jT
            r0.eV(r3)
            android.os.Message r0 = android.os.Message.obtain()
            r0.what = r2
            int r1 = r13 + -1000
            r0.arg1 = r1
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r12.Is
            r2.VH = r1
            com.bytedance.sdk.component.utils.zN r1 = r12.nO
            r1.sendMessageDelayed(r0, r4)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            boolean r1 = r0.AE
            if (r1 == 0) goto L_0x00a5
            com.bytedance.sdk.openadsdk.activity.Da r0 = r0.Pal
            boolean r1 = r0 instanceof com.bytedance.sdk.openadsdk.activity.Is
            if (r1 == 0) goto L_0x00a5
            r1 = 0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00a5
            com.bytedance.sdk.openadsdk.activity.Is r0 = (com.bytedance.sdk.openadsdk.activity.Is) r0
            float r13 = (float) r13
            r1 = 1148846080(0x447a0000, float:1000.0)
            float r13 = r13 / r1
            double r1 = (double) r13
            double r1 = r1 / r6
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 - r1
            float r13 = (float) r3
            r0.Is((float) r13)
        L_0x00a5:
            return
        L_0x00a6:
            com.bytedance.sdk.component.utils.zN r13 = r12.nO
            r13.removeMessages(r2)
            r12.sWS()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.activity.Da r0 = r13.Pal
            boolean r13 = r13.AE
            if (r13 == 0) goto L_0x00c9
            boolean r13 = r0 instanceof com.bytedance.sdk.openadsdk.activity.Is
            if (r13 == 0) goto L_0x00c9
            com.bytedance.sdk.openadsdk.activity.vDE r13 = r0.Vf()
            com.bytedance.sdk.openadsdk.activity.vDE$eV r1 = new com.bytedance.sdk.openadsdk.activity.vDE$eV
            r2 = 5
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r3 = r12.Is
            r1.<init>(r2, r3)
            r13.Is((com.bytedance.sdk.openadsdk.activity.Da) r0, (com.bytedance.sdk.openadsdk.activity.vDE.eV) r1)
        L_0x00c9:
            return
        L_0x00ca:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            boolean r13 = com.bytedance.sdk.openadsdk.core.model.SSI.bTR(r13)
            if (r13 != 0) goto L_0x00db
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r13 = r13.jT
            r13.Eq(r3)
        L_0x00db:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r13 = r13.sp
            r13.Is((float) r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            boolean r13 = r13.hD()
            if (r13 != 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r13 = r13.iEF
            boolean r13 = r13.rJU()
            if (r13 == 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            java.util.concurrent.atomic.AtomicBoolean r13 = r13.ID
            boolean r13 = r13.get()
            if (r13 == 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r13 = r13.iEF
            r13.Dv()
            return
        L_0x0108:
            int r13 = r13.arg1
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.feP
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x025e
            if (r13 <= 0) goto L_0x0154
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r0 = r0.jT
            r0.vDE()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r0 = r0.jT
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r7 = r13 / 1000
            r2.append(r7)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.Is((java.lang.CharSequence) r1)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r0 = r0.jT
            r0.eV(r3)
            android.os.Message r0 = android.os.Message.obtain()
            r0.what = r6
            int r13 = r13 + -1000
            r0.arg1 = r13
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            int r1 = r13.Da
            int r1 = r1 + -1000
            r13.Da = r1
            com.bytedance.sdk.component.utils.zN r13 = r12.nO
            r13.sendMessageDelayed(r0, r4)
            return
        L_0x0154:
            com.bytedance.sdk.component.utils.zN r13 = r12.nO
            r13.removeMessages(r6)
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r12.vDE
            boolean r13 = com.bytedance.sdk.openadsdk.core.model.SSI.VH(r13)
            if (r13 == 0) goto L_0x017e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.Da r13 = r13.DaZ
            boolean r13 = r13.bTR()
            if (r13 != 0) goto L_0x017a
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r13 = r13.Tf
            boolean r13 = r13.ID()
            if (r13 != 0) goto L_0x0176
            goto L_0x017a
        L_0x0176:
            r12.Xfp()
            return
        L_0x017a:
            r12.sWS()
            return
        L_0x017e:
            r12.sWS()
            goto L_0x025e
        L_0x0183:
            r12.sWS()
            return
        L_0x0187:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            boolean r13 = com.bytedance.sdk.openadsdk.core.model.SSI.bTR(r13)
            if (r13 != 0) goto L_0x0198
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.vZ r13 = r13.jT
            r13.Eq(r3)
        L_0x0198:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r13 = r13.Tf
            com.bytedance.sdk.component.VH.rJU r13 = r13.nO()
            if (r13 == 0) goto L_0x01b2
            android.webkit.WebView r0 = r13.getWebView()
            if (r0 == 0) goto L_0x01b2
            r13.vZ()
            android.webkit.WebView r13 = r13.getWebView()
            r13.resumeTimers()
        L_0x01b2:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r13 = r13.Tf
            com.bytedance.sdk.component.VH.rJU r13 = r13.nO()
            if (r13 == 0) goto L_0x01ca
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.uQ r13 = r13.Tf
            r13.Is((float) r2)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r13 = r13.sp
            r13.Is((float) r2)
        L_0x01ca:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            boolean r13 = r13.hD()
            if (r13 != 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r13 = r13.iEF
            boolean r13 = r13.rJU()
            if (r13 == 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            java.util.concurrent.atomic.AtomicBoolean r13 = r13.ID
            boolean r13 = r13.get()
            if (r13 == 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r13 = r13.iEF
            r13.Dv()
            return
        L_0x01f0:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r13 = r13.iEF
            r13.Dv()
            r13 = 3
            r12.Is(r3, r1, r3, r13)
            return
        L_0x01fc:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            boolean r0 = r13.AE
            if (r0 == 0) goto L_0x020e
            com.bytedance.sdk.openadsdk.activity.Da r13 = r13.Pal
            boolean r0 = r13 instanceof com.bytedance.sdk.openadsdk.activity.Is
            if (r0 == 0) goto L_0x020e
            com.bytedance.sdk.openadsdk.activity.Is r13 = (com.bytedance.sdk.openadsdk.activity.Is) r13
            r13.SSI()
            goto L_0x0228
        L_0x020e:
            int r13 = com.bytedance.sdk.openadsdk.EM.vDE.C0065vDE.vDE
            r12.Is((int) r13)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r13 = r13.iEF
            boolean r0 = r13.jT()
            r0 = r0 ^ r1
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
            boolean r2 = r2.jT()
            r1 = r1 ^ r2
            r13.Is((int) r0, (int) r1)
        L_0x0228:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Is r13 = r13.LCB()
            if (r13 == 0) goto L_0x0251
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Is r13 = r13.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.EM r13 = r13.Is()
            if (r13 == 0) goto L_0x0251
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.core.model.feP r13 = r13.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Is r13 = r13.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.EM r13 = r13.Is()
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.GENERAL_LINEAR_AD_ERROR
            r13.Is((com.bytedance.sdk.openadsdk.core.PLq.Is.Is) r0)
        L_0x0251:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r13 = r12.Is
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r13 = r13.sp
            if (r13 == 0) goto L_0x025e
            com.bytedance.sdk.openadsdk.core.model.ID r13 = r13.sWS
            if (r13 == 0) goto L_0x025e
            r13.nO()
        L_0x025e:
            return
        L_0x025f:
            r12.Xfp()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.vDE.vDE.Is(android.os.Message):void");
    }

    private void Is(long j, long j2) {
        long j3 = j2 - j;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        Activity activity = is.Vf;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).vDE(j3, j2);
            return;
        }
        com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde = is.Ki;
        if (vde instanceof com.bytedance.sdk.openadsdk.activity.bTR) {
            ((com.bytedance.sdk.openadsdk.activity.bTR) vde).Is(j3, j2);
        }
    }

    public static void Is(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        final EM em;
        Context context = frameLayout.getContext();
        if (is.zcA) {
            Eq eq = new Eq(context);
            eq.setId(com.bytedance.sdk.openadsdk.utils.YWK.nO);
            frameLayout.addView(eq, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout Is2 = Is(context);
            String str = "";
            if (feP.eV(is.vDE)) {
                Wja3o2vx62 Zs = is.vDE.Zs();
                if (Zs != null) {
                    str = Zs.OooOOo();
                }
            } else {
                List<com.bytedance.sdk.openadsdk.core.model.YWK> ki = is.vDE.ki();
                if (ki != null && !ki.isEmpty()) {
                    str = ki.get(0).Is();
                }
            }
            if (!TextUtils.isEmpty(str)) {
                em = new EM(context);
                int i = com.bytedance.sdk.openadsdk.utils.YWK.Uy;
                em.setId(i);
                em.setTag(i, str);
                em.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Is2.addView(em);
            } else {
                em = null;
            }
            eq.addView(Is2);
            eq.addView(new PLq(context), new FrameLayout.LayoutParams(-1, -1));
            com.bytedance.sdk.openadsdk.component.reward.view.eV eVVar = new com.bytedance.sdk.openadsdk.component.reward.view.eV(context);
            eVVar.setId(com.bytedance.sdk.openadsdk.utils.YWK.eAq);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(eVVar, layoutParams);
            eVVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int height = view.getHeight();
                    if (height > 0) {
                        View findViewById = is.Ayh.findViewById(520093757);
                        if (findViewById != null) {
                            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                            if (layoutParams instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams).bottomMargin = height;
                            }
                        }
                        View findViewById2 = is.Ayh.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Rr);
                        if (findViewById2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = findViewById2.getLayoutParams();
                            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                            }
                        }
                        View findViewById3 = is.Ayh.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.ioX);
                        if (findViewById3 != null) {
                            ViewGroup.LayoutParams layoutParams3 = findViewById3.getLayoutParams();
                            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                            }
                        }
                        EM em = em;
                        if (em != null) {
                            ViewGroup.LayoutParams layoutParams4 = em.getLayoutParams();
                            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = height;
                                em.setLayoutParams(layoutParams4);
                            }
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.eV.eV eVVar2 = new com.bytedance.sdk.openadsdk.core.eV.eV(context);
            eVVar2.setId(com.bytedance.sdk.openadsdk.utils.YWK.vZ);
            eVVar2.setOrientation(1);
            eVVar2.setVisibility(8);
            frameLayout.addView(eVVar2, new FrameLayout.LayoutParams(-1, -1));
        }
        if (is.OD) {
            com.bytedance.sdk.component.VH.rJU rju = new com.bytedance.sdk.component.VH.rJU(context, true);
            rju.setId(com.bytedance.sdk.openadsdk.utils.YWK.Bm);
            rju.setLayerType(2, (Paint) null);
            rju.setVisibility(4);
            frameLayout.addView(rju, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(com.bytedance.sdk.openadsdk.utils.YWK.sWS);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (SSI.vDE(is.vDE)) {
                Eq eq2 = new Eq(context);
                eq2.setId(com.bytedance.sdk.openadsdk.utils.YWK.HDQ);
                eq2.setVisibility(4);
                frameLayout.addView(eq2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        com.bytedance.sdk.component.VH.rJU rju2 = new com.bytedance.sdk.component.VH.rJU(context, true);
        rju2.setId(com.bytedance.sdk.openadsdk.utils.YWK.YWK);
        rju2.setVisibility(8);
        frameLayout.addView(rju2, new FrameLayout.LayoutParams(-1, -1));
    }

    public static FrameLayout Is(Context context) {
        Eq eq = new Eq(context);
        eq.setId(com.bytedance.sdk.openadsdk.utils.YWK.PLq);
        eq.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        eq.setLayoutParams(layoutParams);
        return eq;
    }
}
