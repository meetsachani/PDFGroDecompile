package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.Is.Eq.vDE;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.vDE.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.EM;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sWS;
import com.google.logging.type.LogSeverity;
import java.util.Map;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONObject;

public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static vDE Bm;
    private boolean sWS;
    private vDE vZ;

    private void DaZ() {
        if (!this.bTR) {
            this.bTR = true;
            ySz.Is("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                Is("onAdClose");
                return;
            }
            vDE vde = this.vZ;
            if (vde != null) {
                vde.vDE();
            }
        }
    }

    private void EM(int i) {
        this.vDE.jT.Is((String) null, String.format(iEF.Is(uQ.Is(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(i)}));
    }

    /* access modifiers changed from: private */
    public void Xfp() {
        ySz.Is("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("onAdVideoBarClick");
            return;
        }
        vDE vde = this.vZ;
        if (vde != null) {
            vde.onAdClicked();
        }
    }

    public void Dv() {
    }

    public void Eq(int i) {
        int TWC = this.vDE.vDE.TWC();
        if (uQ.EM().eV(String.valueOf(this.vDE.rJU)) && (feP.eV(this.vDE.vDE) || this.vDE.Eq)) {
            Is is = this.vDE;
            if (!is.lc) {
                is.Is(true);
            }
            if (i <= TWC) {
                EM(TWC - i);
                this.vDE.jT.eV(false);
                return;
            }
            vDE();
        } else if (i >= TWC) {
            Is is2 = this.vDE;
            if (!is2.lc) {
                is2.Is(true);
            }
            vDE();
        }
    }

    public void Is(int i) {
    }

    public void eAq() {
        EM Is;
        super.eAq();
        Is is = this.vDE;
        if (is != null && (Is = is.SSI.Is()) != null) {
            Is.setJsbLandingPageOpenListener(new eV() {
                public void Is() {
                    TTFullScreenVideoActivity.this.Xfp();
                }
            });
        }
    }

    public void e_() {
        if (this.vDE.vDE.DDX() != 100.0f) {
            this.sWS = true;
        }
        Xfp();
    }

    public void f_() {
    }

    public boolean feP() {
        return false;
    }

    public void finalize() throws Throwable {
        super.finalize();
        Bm = null;
    }

    public void finish() {
        if (this.vDE != null) {
            com.bytedance.sdk.openadsdk.rJU.vDE.Is().Is("videoForceBreak", this.vDE.vDE);
            Is is = this.vDE;
            is.DaZ.Is(is.Lv);
        }
        try {
            DaZ();
        } catch (Exception unused) {
        }
        super.finish();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Is is = this.vDE;
        if (is != null && !feP.eV(is.vDE)) {
            Wja3o2vx62 Zs = this.vDE.vDE.Zs();
            if (Zs == null) {
                Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
                wja3o2vx62.OooO0o0(10.0d);
                this.vDE.vDE.Is(wja3o2vx62);
            } else if (Zs.OooOo00() <= 0.0d) {
                Zs.OooO0o0(10.0d);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        DaZ();
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("recycleRes");
        }
        this.vZ = null;
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bm = this.vZ;
        super.onSaveInstanceState(bundle);
    }

    public void onStop() {
        super.onStop();
        Is is = this.vDE;
        if (is == null || !vDE(is.vDE) || Is(this.vDE.vDE)) {
            return;
        }
        if (this.sWS) {
            this.sWS = false;
            finish();
        } else if (this.vDE.Tf.JB()) {
            finish();
        }
    }

    public void rJU() {
        Xfp();
        this.vDE.vDE.od();
        this.vDE.vDE.Eq(true);
        if (feP.eV(this.vDE.vDE)) {
            Is is = this.vDE;
            feP fep = is.vDE;
            Eq.vDE(fep, is.eV, fep.FlD());
        }
    }

    public void vDE(boolean z) {
    }

    public void ySz() {
        final View nO = this.vDE.sp.nO();
        if (nO != null) {
            AnonymousClass3 r1 = new View.OnClickListener() {
                public void onClick(View view) {
                    if (TTFullScreenVideoActivity.this.vDE.Tf.SSI() && TTFullScreenVideoActivity.this.vDE.nO.get()) {
                        boolean vZ = TTFullScreenVideoActivity.this.vDE.JB.vZ();
                        TTFullScreenVideoActivity.this.vDE.Tf.rJU(vZ);
                        TTFullScreenVideoActivity.this.vDE.sp.rJU(8);
                        View view2 = nO;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.eV.EM) {
                            ((com.bytedance.sdk.openadsdk.core.eV.EM) view2).setImageResource(iEF.EM(TTFullScreenVideoActivity.this.vDE.oGK, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.vDE.qE.sendEmptyMessageDelayed(600, 5000);
                        if (!feP.Eq(TTFullScreenVideoActivity.this.vDE.vDE)) {
                            return;
                        }
                        if (feP.Eq(TTFullScreenVideoActivity.this.vDE.vDE) && vZ) {
                            return;
                        }
                    }
                    TTFullScreenVideoActivity.this.vDE.Tf.hi();
                    TTFullScreenVideoActivity.this.vDE.JB.PLq();
                    TTFullScreenVideoActivity.this.vDE.zN.rJU();
                    TTFullScreenVideoActivity.this.finish();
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

            /* JADX WARNING: Removed duplicated region for block: B:41:0x015b  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void Is(android.view.View r5) {
                /*
                    r4 = this;
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.rJU(r5)
                    if (r5 != 0) goto L_0x01be
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.eV(r5)
                    if (r5 == 0) goto L_0x0028
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.Da r5 = r5.DaZ
                    int r0 = com.bytedance.sdk.openadsdk.component.reward.Is.Da.vDE
                    boolean r5 = r5.Da(r0)
                    if (r5 == 0) goto L_0x0028
                    goto L_0x01be
                L_0x0028:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.Da(r5)
                    r0 = 5
                    if (r5 == 0) goto L_0x006d
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.uQ(r5)
                    if (r5 != 0) goto L_0x004d
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    java.util.concurrent.atomic.AtomicBoolean r5 = r5.nO
                    boolean r5 = r5.get()
                    if (r5 == 0) goto L_0x006d
                L_0x004d:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.Da r5 = r5.DaZ
                    boolean r5 = r5.Is()
                    if (r5 == 0) goto L_0x0063
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.Da r5 = r5.DaZ
                    r5.Is((int) r0)
                    return
                L_0x0063:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.uQ r5 = r5.Tf
                    r5.Da()
                    return
                L_0x006d:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.uQ(r5)
                    r1 = 4
                    if (r5 != 0) goto L_0x0197
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.ID.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5)
                    if (r5 == 0) goto L_0x0094
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    java.util.concurrent.atomic.AtomicBoolean r5 = r5.YWK
                    boolean r5 = r5.get()
                    if (r5 != 0) goto L_0x0094
                    goto L_0x0197
                L_0x0094:
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS$Is r5 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS$Is
                    r5.<init>()
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r2 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r2.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
                    long r2 = r2.eAq()
                    r5.vDE((long) r2)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r2 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r2.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
                    long r2 = r2.DaZ()
                    r5.EM((long) r2)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r2 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r2.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
                    long r2 = r2.YWK()
                    r5.Eq((long) r2)
                    r2 = 3
                    r5.Eq((int) r2)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r2 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r2.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
                    int r2 = r2.Xfp()
                    r5.EM((int) r2)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r2 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r2.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
                    long r2 = r2.vDE()
                    r5.Is((long) r2)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r2 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r2.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r2 = r2.iEF
                    oOOO0O0O.o0O0Oo0.HISPj7KHQ7 r2 = r2.Da()
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r3 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r3 = r3.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r3 = r3.iEF
                    com.bytedance.sdk.openadsdk.EM.bTR r3 = r3.eV()
                    com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7) r2, (com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS.Is) r5, (com.bytedance.sdk.openadsdk.EM.bTR) r3)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    int r5 = r5.rJU
                    com.bytedance.sdk.openadsdk.core.Xfp.Eq((int) r5)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r5 = r5.iEF
                    java.lang.String r2 = "skip"
                    r3 = 0
                    r5.Is((java.lang.String) r2, (boolean) r3)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.vZ r5 = r5.jT
                    r5.EM(r3)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    boolean r2 = r5.Eq
                    if (r2 == 0) goto L_0x0140
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r5)
                    r2 = 1
                    if (r5 == 0) goto L_0x013a
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.view.nO r5 = r5.SSI
                    com.bytedance.sdk.openadsdk.component.reward.view.EM r5 = r5.Is()
                    if (r5 == 0) goto L_0x0134
                    int r5 = r5.EM
                    if (r5 == 0) goto L_0x0140
                L_0x0134:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    r5.Is((boolean) r2, (int) r1)
                    goto L_0x0145
                L_0x013a:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    r5.Is((boolean) r2, (int) r1)
                    goto L_0x0145
                L_0x0140:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    r5.finish()
                L_0x0145:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    if (r5 == 0) goto L_0x018d
                    com.bytedance.sdk.openadsdk.core.PLq.Is r5 = r5.LCB()
                    if (r5 == 0) goto L_0x018d
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r5.iEF
                    if (r1 == 0) goto L_0x018d
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.PLq.Is r5 = r5.LCB()
                    com.bytedance.sdk.openadsdk.core.PLq.EM r5 = r5.Is()
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r1 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r1.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
                    long r1 = r1.eAq()
                    r5.rJU((long) r1)
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.PLq.Is r5 = r5.LCB()
                    com.bytedance.sdk.openadsdk.core.PLq.EM r5 = r5.Is()
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r1 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r1.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.YWK r1 = r1.iEF
                    long r1 = r1.eAq()
                    r5.eV((long) r1)
                L_0x018d:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5, (int) r0)
                    return
                L_0x0197:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.Da(r5)
                    if (r5 != 0) goto L_0x01b8
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.Da r5 = r5.DaZ
                    boolean r5 = r5.Is()
                    if (r5 == 0) goto L_0x01b8
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.Da r5 = r5.DaZ
                    r5.Is((int) r1)
                L_0x01b8:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    r5.finish()
                    return
                L_0x01be:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.core.model.feP r5 = r5.vDE
                    boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.nO(r5)
                    if (r5 == 0) goto L_0x01d4
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r5.vDE
                    com.bytedance.sdk.openadsdk.component.reward.Is.Da r5 = r5.DaZ
                    r5.uQ()
                    return
                L_0x01d4:
                    android.view.View r5 = r0
                    if (r5 == 0) goto L_0x01dc
                    r5.performClick()
                    return
                L_0x01dc:
                    com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r5 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                    r5.finish()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.AnonymousClass4.Is(android.view.View):void");
            }

            public void vDE(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.vDE.vW.Is(tTFullScreenVideoActivity.Eq);
            }

            public void Is(View view, String str) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                Is is = tTFullScreenVideoActivity.vDE;
                is.sO = !is.sO;
                com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = tTFullScreenVideoActivity.Eq;
                if (!(vde == null || vde.EM() == null)) {
                    TTFullScreenVideoActivity.this.Eq.EM().Is(TTFullScreenVideoActivity.this.vDE.sO);
                }
                Is is2 = TTFullScreenVideoActivity.this.vDE;
                is2.iEF.Is(is2.sO, str);
                if (!SSI.ID(TTFullScreenVideoActivity.this.vDE.vDE) || TTFullScreenVideoActivity.this.vDE.nO.get()) {
                    Is is3 = TTFullScreenVideoActivity.this.vDE;
                    is3.Tf.eV(is3.sO);
                    Is is4 = TTFullScreenVideoActivity.this.vDE;
                    is4.DaZ.rJU(is4.sO);
                    feP fep = TTFullScreenVideoActivity.this.vDE.vDE;
                    if (fep != null && fep.LCB() != null && TTFullScreenVideoActivity.this.vDE.vDE.LCB().Is() != null) {
                        Is is5 = TTFullScreenVideoActivity.this.vDE;
                        if (is5.iEF == null) {
                            return;
                        }
                        if (is5.sO) {
                            is5.vDE.LCB().Is().Da(TTFullScreenVideoActivity.this.vDE.iEF.eAq());
                        } else {
                            is5.vDE.LCB().Is().VH(TTFullScreenVideoActivity.this.vDE.iEF.eAq());
                        }
                    }
                }
            }
        });
    }

    public void Is(String str, JSONObject jSONObject) {
    }

    public void vDE() {
        if (!feP.eV(this.vDE.vDE)) {
            Is is = this.vDE;
            if (!is.Eq) {
                is.jT.Is((String) null, "X");
                this.vDE.jT.eV(true);
            }
        }
        this.vDE.jT.Is((String) null, TTAdDislikeToast.getSkipText());
        this.vDE.jT.eV(true);
    }

    public void EM() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("onAdShow");
        } else {
            vDE vde = this.vZ;
            if (vde != null) {
                vde.Is();
            }
        }
        if (HO()) {
            this.vDE.SSI.eAq();
        }
    }

    private void Is(final String str) {
        jT.Eq(new Da("FullScreen_executeMultiProcessCallback") {
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.vDE(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.vDE.UYW, str);
                } catch (Throwable th) {
                    ySz.Eq("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void Is(@NonNull Intent intent) {
        super.Is(intent);
        this.vDE.Lv = intent.getBooleanExtra("is_verity_playable", false);
    }

    private boolean vDE(feP fep) {
        if (fep == null) {
            return false;
        }
        return uQ.EM().Dv(String.valueOf(this.vDE.rJU));
    }

    public void Is(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            this.vZ = DaZ.Is().Eq();
        }
        if (this.vZ == null && bundle != null) {
            this.vZ = Bm;
            Bm = null;
        }
    }

    public boolean Is(long j, boolean z) {
        bTR btr = new bTR();
        btr.Is(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde = this.Eq;
        if (vde == null || !(vde instanceof VH)) {
            Is is = this.vDE;
            is.iEF.Is(is.sp.rJU(), btr);
        } else {
            this.vDE.iEF.Is(((VH) vde).aW(), btr);
        }
        AnonymousClass5 r0 = new C3794eyd3OXAZgV() {
            boolean Is;

            public void Is(long j, int i) {
                Bm bm;
                if (!this.Is) {
                    this.Is = true;
                    TTFullScreenVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                    TTFullScreenVideoActivity.this.ID();
                    TTFullScreenVideoActivity.this.vDE.iEF.Is(j, j);
                    TTFullScreenVideoActivity.this.vDE.Dv.set(true);
                    if (TTFullScreenVideoActivity.this.vDE.vDE.SFV() == 36) {
                        Is is = TTFullScreenVideoActivity.this.vDE;
                        if (is.Eq) {
                            is.Xfp.Eq().Eq(TTFullScreenVideoActivity.this.vDE.vDE);
                            sWS.vDE();
                        }
                    }
                    if (TTFullScreenVideoActivity.this.vDE.vDE.zBs()) {
                        TTFullScreenVideoActivity.this.vDE.vDE.Ki(1);
                        TTFullScreenVideoActivity.this.vDE.sp.uQ();
                    }
                    if (TTFullScreenVideoActivity.this.vDE.vDE.SFV() == 21 && !TTFullScreenVideoActivity.this.vDE.vDE.vZ()) {
                        TTFullScreenVideoActivity.this.vDE.vDE.EM(true);
                        TTFullScreenVideoActivity.this.vDE.sp.uQ();
                    }
                    TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                    if (!tTFullScreenVideoActivity.PLq || !tTFullScreenVideoActivity.vDE.SSI.PLq()) {
                        Is is2 = TTFullScreenVideoActivity.this.vDE;
                        if (is2.Eq) {
                            if (is2.vDE.qE()) {
                                TTFullScreenVideoActivity.this.vDE.jT.Eq();
                                return;
                            }
                            TTFullScreenVideoActivity.this.Is(false, 5);
                            if (ID.vDE(TTFullScreenVideoActivity.this.vDE.vDE) && (bm = TTFullScreenVideoActivity.this.vDE.mKm) != null) {
                                bm.Is(0);
                            }
                            if (!feP.eV(TTFullScreenVideoActivity.this.vDE.vDE)) {
                                TTFullScreenVideoActivity.this.vDE.iEF.Is("skip", true);
                            }
                        } else if (is2.vDE.qE()) {
                            TTFullScreenVideoActivity.this.vDE.jT.Eq();
                        } else {
                            if (!feP.eV(TTFullScreenVideoActivity.this.vDE.vDE)) {
                                TTFullScreenVideoActivity.this.vDE.iEF.Is("skip", true);
                            }
                            TTFullScreenVideoActivity.this.finish();
                        }
                    }
                }
            }

            public void vDE(long j, int i) {
                TTFullScreenVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                ID id = TTFullScreenVideoActivity.this.vDE.sp.sWS;
                if (id != null) {
                    id.nO();
                }
                if (TTFullScreenVideoActivity.this.vDE.iEF.rJU()) {
                    TTFullScreenVideoActivity.this.vZ();
                    return;
                }
                TTFullScreenVideoActivity.this.vDE.iEF.Dv();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.vDE.Eq) {
                    tTFullScreenVideoActivity.Is(false, true, 3);
                    YWK ywk = TTFullScreenVideoActivity.this.vDE.iEF;
                    ywk.Is(ywk.jT() ^ true ? 1 : 0, 2);
                    return;
                }
                tTFullScreenVideoActivity.finish();
            }

            public void Is() {
                TTFullScreenVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                TTFullScreenVideoActivity.this.ID();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.vDE.Eq) {
                    tTFullScreenVideoActivity.Is(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                YWK ywk = TTFullScreenVideoActivity.this.vDE.iEF;
                ywk.Is(ywk.jT() ^ true ? 1 : 0, true ^ TTFullScreenVideoActivity.this.vDE.iEF.jT() ? 1 : 0);
                TTFullScreenVideoActivity.this.vDE.iEF.Dv();
            }

            public void Is(long j, long j2) {
                Is is = TTFullScreenVideoActivity.this.vDE;
                if (!is.vNj && is.iEF.rJU()) {
                    TTFullScreenVideoActivity.this.vDE.iEF.feP();
                }
                if (!TTFullScreenVideoActivity.this.vDE.nO.get()) {
                    TTFullScreenVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                    if (j != TTFullScreenVideoActivity.this.vDE.iEF.vZ()) {
                        TTFullScreenVideoActivity.this.ID();
                    }
                    TTFullScreenVideoActivity.this.vDE.iEF.Is(j, j2);
                    TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                    long j3 = j / 1000;
                    tTFullScreenVideoActivity.rJU = (int) (tTFullScreenVideoActivity.vDE.iEF.Zgl() - ((double) j3));
                    int i = (int) j3;
                    if ((TTFullScreenVideoActivity.this.vDE.ySz.get() || TTFullScreenVideoActivity.this.vDE.PLq.get()) && TTFullScreenVideoActivity.this.vDE.iEF.rJU()) {
                        TTFullScreenVideoActivity.this.vDE.iEF.feP();
                    }
                    TTFullScreenVideoActivity.this.Eq(i);
                    TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                    int i2 = tTFullScreenVideoActivity2.rJU;
                    if (i2 >= 0) {
                        tTFullScreenVideoActivity2.vDE.jT.Is(String.valueOf(i2), (CharSequence) null);
                    }
                }
            }
        };
        this.vDE.iEF.Is((C3794eyd3OXAZgV) r0);
        ID id = this.vDE.sp.sWS;
        if (id != null) {
            id.Is((C3794eyd3OXAZgV) r0);
        }
        return this.vDE.iEF.Is(j, z, (Map<String, Object>) null, this.Eq);
    }

    private boolean Is(feP fep) {
        return fep == null || fep.DDX() == 100.0f;
    }
}
