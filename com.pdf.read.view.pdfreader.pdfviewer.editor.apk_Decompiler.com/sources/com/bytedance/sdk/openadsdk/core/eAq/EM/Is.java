package com.bytedance.sdk.openadsdk.core.eAq.EM;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM.vDE;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Bm.Bm;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.core.PLq.rJU;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Objects;
import oOOO0O0O.o0O0OOO.C3791R7N8DF4OVS;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OOO0.Wja3o2vx62;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0o.C3818HISPj7KHQ7;
import oOOO0O0O.o0OooO0.C4755cWbN6pumKk;

public class Is extends com.bytedance.sdk.openadsdk.core.eAq.Is.Is {
    /* access modifiers changed from: private */
    public final bTR Ayh;
    /* access modifiers changed from: private */
    public long Ki = 0;
    /* access modifiers changed from: private */
    public final Runnable OD = new Runnable() {
        public void run() {
            if (Is.this.zN != null) {
                Is.this.YWK();
                Is.this.zN.Is();
            }
        }
    };
    /* access modifiers changed from: private */
    public C0079Is UYW;
    /* access modifiers changed from: private */
    public long Vf = 0;
    protected boolean Zgl = false;
    protected long jT = 0;
    private boolean oGK = false;
    private final int qE;
    final Eq.vDE sp = new Eq.vDE() {
        private boolean vDE = true;

        public void EM(eyd3OXAZgV eyd3oxazgv) {
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = Is.this.Da.LCB();
            if (!(LCB == null || LCB.Is() == null)) {
                LCB.Is().vDE(Is.this.VH);
            }
            eV.Is(Is.this.Da, 3);
            if (Is.this.aW != null) {
                Is.this.aW.Is(0);
            }
            if (Is.this.UYW != null) {
                Is.this.UYW.Is(2);
            }
        }

        public void Eq(eyd3OXAZgV eyd3oxazgv) {
            String unused = Is.this.Is;
        }

        public void Is(eyd3OXAZgV eyd3oxazgv) {
            String unused = Is.this.Is;
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.aW != null) {
                        try {
                            Is.this.aW.Is(9);
                        } catch (Exception unused) {
                        }
                    }
                    Is.this.UYW();
                }
            });
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = Is.this.Da.LCB();
            if (!(LCB == null || LCB.Is() == null)) {
                long rJU = Is.this.rJU();
                LCB.Is().EM(rJU);
                LCB.Is().eV(rJU);
            }
            eV.Is(Is.this.Da, 5);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(Is.this.Da, 5);
            if (Is.this.UYW != null) {
                Is.this.UYW.Is(3);
            }
        }

        public void eV(eyd3OXAZgV eyd3oxazgv) {
            eV.Is(Is.this.Da, 0);
            if (Is.this.aW != null) {
                Is.this.aW.Is(1);
            }
            if (Is.this.UYW != null) {
                Is.this.UYW.Is(1);
            }
        }

        public void vDE(eyd3OXAZgV eyd3oxazgv) {
            String unused = Is.this.Is;
            Is.this.Eq.removeCallbacks(Is.this.OD);
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.bTR != null) {
                        Is.this.bTR.vDE();
                    }
                }
            });
        }

        public void vDE(eyd3OXAZgV eyd3oxazgv, int i) {
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, long j) {
            String unused = Is.this.Is;
            if (!Is.this.ySz.get()) {
                Is.this.zN();
            }
            boolean unused2 = Is.this.DaZ = false;
            Is.this.Eq.removeCallbacks(Is.this.OD);
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.bTR != null) {
                        Is.this.bTR.vDE();
                    }
                }
            });
            if (!Is.this.ySz.get()) {
                Is is = Is.this;
                is.jT = j;
                is.Is(is.Ayh);
                Is.this.jT();
            }
            if (Is.this.aW != null) {
                Is.this.aW.Eq();
            }
            eV.Is(Is.this.Da, 0);
            if (Is.this.UYW != null) {
                Is.this.UYW.Is(1);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7) {
            String unused = Is.this.Is;
            hISPj7KHQ7.Wja3o2vx62();
            if (feP.rJU(Is.this.Da)) {
                com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        com.bytedance.sdk.openadsdk.uQ.vDE.Is is = new com.bytedance.sdk.openadsdk.uQ.vDE.Is();
                        try {
                            is.vDE("video_player");
                            is.EM(sp.Is(Is.this.Da));
                            is.Is(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused) {
                        }
                        return is;
                    }
                });
            }
            Is.this.Eq.removeCallbacks(Is.this.OD);
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.bTR != null) {
                        Is.this.bTR.vDE();
                    }
                    if (Is.this.zN != null) {
                        Is.this.zN.vDE(Is.this.Ki, C3818HISPj7KHQ7.HISPj7KHQ7(Is.this.VH, Is.this.Tf));
                    }
                }
            });
            Is.this.Is(hISPj7KHQ7);
            eV.Is(Is.this.Da, 6);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE(Is.this.Da);
            if (Is.this.aW != null) {
                Is.this.aW.Is(14);
            }
            if (Is.this.UYW != null) {
                Is.this.UYW.Is(4);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, boolean z) {
            String unused = Is.this.Is;
            Is.this.Eq.removeCallbacks(Is.this.OD);
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.bTR != null) {
                        Is.this.bTR.vDE();
                    }
                }
            });
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
            String unused = Is.this.Is;
            VH.Is().post(new Runnable() {
                public void run() {
                    if (Is.this.rJU != null) {
                        try {
                            final float EM = (float) Is.this.rJU.EM();
                            final float eV = (float) Is.this.rJU.eV();
                            if (EM != 0.0f && eV != 0.0f) {
                                Is.this.Eq.post(new Runnable() {
                                    public void run() {
                                        if (!Is.this.sO()) {
                                            Is.this.Is(EM, eV);
                                        } else if (ID.vDE(Is.this.Da) || Is.this.Xfp.rJU == 4) {
                                            Is.this.Is(true, EM, eV);
                                        } else if (ID.Eq(Is.this.Da)) {
                                            Is.this.Is(true, EM, eV);
                                        } else if (Is.this.Da.ZFE() == 3) {
                                            Is.this.Is(true, EM, eV);
                                        } else if (Is.this.Da.ZFE() == 0) {
                                            Is.this.Eq(EM, eV);
                                        } else {
                                            Is.this.vDE(EM, eV);
                                        }
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            ySz.Eq(Is.this.Is, th.getMessage());
                        }
                    }
                }
            });
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3) {
            String unused = Is.this.Is;
            boolean unused2 = Is.this.DaZ = true;
            Is.this.OD();
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.bTR != null) {
                        Is.this.bTR.uQ();
                    }
                }
            });
            eV.Is(Is.this.Da, 3);
            if (Is.this.aW != null) {
                Is.this.aW.Is(4);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i) {
            String unused = Is.this.Is;
            boolean unused2 = Is.this.DaZ = false;
            Is.this.Eq.removeCallbacks(Is.this.OD);
            Is.this.Eq.post(new Runnable() {
                public void run() {
                    if (Is.this.bTR != null) {
                        Is.this.bTR.vDE();
                    }
                }
            });
            eV.Is(Is.this.Da, 0);
            if (Is.this.aW != null) {
                Is.this.aW.Is(5);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, long j, long j2) {
            if (Math.abs(j - Is.this.VH) >= 50) {
                if (!Is.this.ySz.get()) {
                    Is.this.zN();
                }
                Is is = Is.this;
                is.Is(is.Ayh);
                Is.this.Is(j, j2);
                Is.this.vDE(j, j2);
                com.bytedance.sdk.openadsdk.core.PLq.Is LCB = Is.this.Da.LCB();
                if (!(LCB == null || LCB.Is() == null)) {
                    LCB.Is().Is(j, j2, Is.this.aW);
                }
                if (this.vDE && j2 - j < 500) {
                    this.vDE = false;
                    Is(eyd3oxazgv);
                }
            }
        }

        public void Is(int i, int i2) {
            Is.this.oGK();
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.core.eAq.EM.Is$Is  reason: collision with other inner class name */
    public interface C0079Is {
        void Is(int i);
    }

    public Is(Context context, ViewGroup viewGroup, feP fep, bTR btr) {
        super(context, fep, viewGroup);
        this.Ayh = btr;
        this.qE = fep.aqf();
        if (!(!fep.sZy() || fep.LCB() == null || this.SSI == null)) {
            if (this.aW == null) {
                this.aW = rJU.Is();
            }
            this.aW.Is((View) this.SSI, fep.LCB().Bm());
        }
        com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar = new com.bytedance.sdk.openadsdk.core.eAq.vDE.eV(context.getApplicationContext(), new Bm(context), true, 17, this.Da, this);
        this.bTR = eVVar;
        eVVar.Is((C3791R7N8DF4OVS) this);
    }

    public boolean DaZ() {
        return true;
    }

    public void YWK() {
    }

    /* access modifiers changed from: private */
    public void OD() {
        int i;
        int i2 = this.Xfp.rJU;
        if (i2 == 2 || i2 == 1) {
            i = uQ.EM().Ayh() * 1000;
        } else {
            i = i2 == 4 ? uQ.EM().Da(String.valueOf(this.qE)) : 5000;
        }
        this.Eq.removeCallbacks(this.OD);
        this.Eq.postDelayed(this.OD, (long) i);
    }

    /* access modifiers changed from: private */
    public void UYW() {
        if (this.bTR != null) {
            this.Eq.removeCallbacks(this.OD);
            this.bTR.vDE();
            this.Ki = System.currentTimeMillis() - this.Vf;
            if (!this.oGK) {
                this.oGK = true;
                long j = this.Tf;
                vDE(j, j);
                long j2 = this.Tf;
                this.VH = j2;
                this.nO = j2;
                vDE(this.Ayh);
            }
            C3794eyd3OXAZgV eyd3oxazgv = this.zN;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.Is(this.Ki, C3818HISPj7KHQ7.HISPj7KHQ7(this.VH, this.Tf));
            }
            this.Bm = true;
        }
    }

    /* access modifiers changed from: private */
    public void oGK() {
        vDE(this.Ayh);
        this.Xfp.eV = this.rJU.ySz();
        if (feP.rJU(this.Da)) {
            com.bytedance.sdk.openadsdk.uQ.Eq.Is((EM) new EM() {
                public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                    com.bytedance.sdk.openadsdk.uQ.vDE.Is is = new com.bytedance.sdk.openadsdk.uQ.vDE.Is();
                    try {
                        is.vDE("video_player");
                        is.EM(sp.Is(Is.this.Da));
                        is.Is(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return is;
                }
            });
        }
        by();
        this.ySz.set(false);
        Is(this.Ayh);
    }

    private void qE() {
        this.rJU.Eq(Tf());
        this.rJU.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) this.Xfp);
        this.Vf = System.currentTimeMillis();
        this.bTR.Eq(8);
        this.bTR.Eq(0);
        Is((Runnable) new Runnable() {
            public void run() {
                if (Is.this.rJU != null) {
                    long unused = Is.this.Vf = System.currentTimeMillis();
                    Is.this.bTR.EM(0);
                    Is.this.rJU.Is(true, Is.this.VH, Is.this.YWK);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public boolean sO() {
        return this.Da.DDX() == 100.0f;
    }

    private boolean vNj() {
        return Ayh() == null || this.rJU == null || (!com.bytedance.sdk.openadsdk.core.nO.EM.Is(this.Da.mKm()) ? this.Da.RP() != null : this.Da.YOp() != null) || this.Da.Pal() == 1;
    }

    public C4755cWbN6pumKk Ayh() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar = this.bTR;
        if (eVVar != null) {
            return eVVar.vZ();
        }
        return null;
    }

    public void EM() {
        Eq eq = this.rJU;
        if (eq != null) {
            eq.eAq();
            this.rJU = null;
            com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar = this.bTR;
            if (eVVar != null) {
                eVVar.VH();
            }
            this.Eq.removeCallbacks(this.OD);
            this.Eq.removeCallbacksAndMessages((Object) null);
            rJU rju = this.aW;
            if (rju != null) {
                rju.EM();
            }
        }
    }

    public void Ki() {
        rJU rju = this.aW;
        if (rju != null) {
            rju.Is(13);
        }
    }

    public void Vf() {
        rJU rju = this.aW;
        if (rju != null) {
            rju.Is(2);
        }
    }

    public void Zgl() {
        this.sp.Is((eyd3OXAZgV) null, 0, 0);
    }

    public void eV() {
        EM();
    }

    public void sp() {
        if (!this.oGK && this.ySz.get()) {
            aW();
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = this.Da.LCB();
            if (LCB != null && LCB.Is() != null) {
                LCB.Is().Eq(rJU());
            }
        }
    }

    public void Eq() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.Is();
            this.bTR.sWS();
            this.bTR.ID();
        }
        Eq eq = this.rJU;
        if (eq != null) {
            if (!eq.bTR()) {
                this.rJU.Is(false, this.VH, this.YWK);
            } else if (!this.vZ) {
                vDE(this.JB);
            } else if (com.bytedance.sdk.openadsdk.core.VH.Xfp()) {
                this.rJU.vDE(3);
                Eq eq2 = this.rJU;
                eq2.Is(false, eq2.uQ(), this.YWK);
            } else {
                ySz();
            }
        }
        if (!this.oGK && this.ySz.get()) {
            aW();
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = this.Da.LCB();
            if (LCB != null && LCB.Is() != null) {
                LCB.Is().Eq(rJU());
            }
        }
    }

    /* access modifiers changed from: private */
    public void vDE(float f, float f2) {
        try {
            Objects.toString(this.Da.yy());
            if (!vNj()) {
                int[] vDE = Ayh.vDE(uQ.Is());
                boolean z = false;
                boolean z2 = this.Da.rXH() == 1;
                float f3 = (float) vDE[0];
                float f4 = (float) vDE[1];
                if (z2) {
                    if (f > f2) {
                        Is(f3, f4, f, f2, true);
                        return;
                    }
                } else if (f < f2) {
                    Is(f3, f4, f, f2, false);
                    return;
                }
                float f5 = f / f2;
                float f6 = f3 / f4;
                if (z2) {
                    if (f6 < 0.5625f && f5 == 0.5625f) {
                        f = (9.0f * f4) / 16.0f;
                        z = true;
                        f2 = f4;
                    }
                } else if (f6 > 1.7777778f && f5 == 1.7777778f) {
                    f2 = (9.0f * f3) / 16.0f;
                    z = true;
                    f = f3;
                }
                if (z) {
                    f3 = f;
                    f4 = f2;
                }
                int i = (int) f3;
                int i2 = (int) f4;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
                layoutParams.addRule(13);
                if (Ayh() != null) {
                    if (Ayh() instanceof TextureView) {
                        ((TextureView) Ayh()).setLayoutParams(layoutParams);
                    } else if (Ayh() instanceof SurfaceView) {
                        ((SurfaceView) Ayh()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.SSI.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = i2;
                        layoutParams2.width = i;
                        this.SSI.setLayoutParams(layoutParams2);
                    }
                }
            }
        } catch (Throwable th) {
            ySz.Is(this.Is, "changeSize error", th);
        }
    }

    public void Is(boolean z, float f, float f2) {
        try {
            Objects.toString(this.Da.yy());
            if (!vNj() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (Ayh() != null) {
                    if (Ayh() instanceof TextureView) {
                        ((TextureView) Ayh()).setLayoutParams(layoutParams);
                    } else if (Ayh() instanceof SurfaceView) {
                        ((SurfaceView) Ayh()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.SSI.getLayoutParams();
                    if (this.SSI.getHeight() > 0) {
                        float min = Math.min(((float) this.SSI.getWidth()) / f, ((float) this.SSI.getHeight()) / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * min);
                            layoutParams.height = (int) (f2 * min);
                            if (Ayh() instanceof TextureView) {
                                ((TextureView) Ayh()).setLayoutParams(layoutParams);
                            } else if (Ayh() instanceof SurfaceView) {
                                ((SurfaceView) Ayh()).setLayoutParams(layoutParams);
                            }
                            if (this.Xfp.rJU == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.SSI.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ySz.Is(this.Is, "changeSize error", th);
        }
    }

    /* access modifiers changed from: private */
    public void Eq(float f, float f2) {
        try {
            if (Ayh() == null) {
                return;
            }
            if (this.rJU != null) {
                boolean z = this.Da.rXH() == 1;
                int[] vDE = Ayh.vDE(uQ.Is());
                Is((float) vDE[0], (float) vDE[1], f, f2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* access modifiers changed from: private */
    public void vDE(long j, long j2) {
        this.Da.Eq(j);
        this.VH = j;
        this.Tf = j2;
        final int HISPj7KHQ7 = C3818HISPj7KHQ7.HISPj7KHQ7(j, j2);
        final long j3 = j;
        final long j4 = j2;
        this.Eq.post(new Runnable() {
            public void run() {
                Is.this.bTR.Is(j3, j4);
                Is.this.bTR.Is(HISPj7KHQ7);
                try {
                    if (Is.this.zN != null) {
                        Is.this.zN.Is(j3, j4);
                    }
                } catch (Throwable th) {
                    ySz.Is(Is.this.Is, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    public boolean Is(@NonNull com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        int i;
        View view;
        super.Is(eq);
        boolean z = false;
        if (this.rJU != null) {
            return false;
        }
        eq.YWK();
        if (TextUtils.isEmpty(eq.YWK())) {
            return false;
        }
        eq.vDE(com.bytedance.sdk.openadsdk.feP.Is.Is("player_force_raw_url", 0) == 1);
        vDE(eq);
        eq.EM(1);
        this.Zgl = !eq.YWK().startsWith("http");
        if (this.aW != null) {
            if (this.Xfp.rJU == 1) {
                i = this.Da.IU();
            } else {
                i = this.Da.TWC();
            }
            ViewGroup viewGroup = this.SSI;
            if (!(viewGroup == null || (view = (View) viewGroup.getParent()) == null)) {
                try {
                    View findViewById = view.findViewById(YWK.eAq);
                    View findViewById2 = view.findViewById(YWK.IKr);
                    rJU rju = this.aW;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    rju.Is(findViewById2, friendlyObstructionPurpose);
                    this.aW.Is(findViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            rJU rju2 = this.aW;
            if (i > 0) {
                z = true;
            }
            rju2.Is(z, ((float) i) / 1000.0f);
        }
        by();
        if (eq.nO() > 0) {
            long nO = eq.nO();
            this.VH = nO;
            this.nO = Math.max(this.nO, nO);
        }
        if (this.VH == this.Tf) {
            this.VH = 0;
        }
        com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.Is();
            this.bTR.bTR();
            this.bTR.Eq(eq.Da(), eq.VH());
            this.bTR.Eq(this.SSI);
        }
        Eq eq2 = new Eq();
        this.rJU = eq2;
        eq2.Is((Wja3o2vx62) this.sp);
        ID();
        this.Ki = 0;
        qE();
        return true;
    }

    public void Is(boolean z, int i) {
        EM();
    }

    /* access modifiers changed from: private */
    public void Is(float f, float f2) {
        try {
            if (Ayh() != null && this.rJU != null) {
                ViewGroup viewGroup = this.SSI;
                if (viewGroup != null) {
                    float width = (float) viewGroup.getWidth();
                    float height = (float) this.SSI.getHeight();
                    if (f / (width * 1.0f) <= f2 / (1.0f * height)) {
                        width = (height / f2) * f;
                    } else {
                        height = (width / f) * f2;
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                    layoutParams.addRule(13);
                    if (Ayh() instanceof TextureView) {
                        ((TextureView) Ayh()).setLayoutParams(layoutParams);
                    } else if (Ayh() instanceof SurfaceView) {
                        ((SurfaceView) Ayh()).setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            ySz.Is(this.Is, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void Is(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = (float) this.Da.Zs().SJowARcXwM();
                f4 = (float) this.Da.Zs().OooOo();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 <= 0.0f) {
            return;
        }
        if (f3 > 0.0f) {
            if (z) {
                if (f3 >= f4) {
                    layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
                } else {
                    return;
                }
            } else if (f3 <= f4) {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            } else {
                return;
            }
            layoutParams.addRule(13);
            if (Ayh() != null) {
                if (Ayh() instanceof TextureView) {
                    ((TextureView) Ayh()).setLayoutParams(layoutParams);
                } else if (Ayh() instanceof SurfaceView) {
                    ((SurfaceView) Ayh()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.SSI.getLayoutParams();
                if (vDE.Is(uQ.Is()) && this.SSI.getHeight() > 0 && layoutParams2 != null) {
                    layoutParams2.width = layoutParams.width;
                    layoutParams2.height = layoutParams.height;
                    this.SSI.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public void Is(C3793cWbN6pumKk cwbn6pumkk, View view) {
        Eq eq = this.rJU;
        if (eq != null) {
            if (eq.rJU()) {
                vDE();
                this.bTR.vDE(true, false);
                this.bTR.rJU();
            } else if (!this.rJU.bTR()) {
                com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar = this.bTR;
                if (eVVar != null) {
                    eVVar.Eq(this.SSI);
                }
                eV(this.VH);
                com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar2 = this.bTR;
                if (eVVar2 != null) {
                    eVVar2.vDE(false, false);
                }
            } else {
                Eq();
                com.bytedance.sdk.openadsdk.core.eAq.vDE.eV eVVar3 = this.bTR;
                if (eVVar3 != null) {
                    eVVar3.vDE(false, false);
                }
            }
        }
    }

    public void Is(C0079Is is) {
        this.UYW = is;
    }

    public void Is() {
        if (this.rJU != null) {
            oGK();
            this.rJU.VH();
        }
    }
}
