package com.bytedance.sdk.openadsdk.core.eAq.vDE;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.Bm.Bm;
import com.bytedance.sdk.openadsdk.Bm.vZ;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Da.Xfp;
import com.bytedance.sdk.openadsdk.core.PLq.rJU;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o0O0OOO.C3789DxDJysLV5r;
import oOOO0O0O.o0O0OOO.C3790HISPj7KHQ7;
import oOOO0O0O.o0O0OOO.C3791R7N8DF4OVS;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OOO0.Wja3o2vx62;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0o.C3818HISPj7KHQ7;
import oOOO0O0O.o0OooO0.C4755cWbN6pumKk;

public class Eq extends com.bytedance.sdk.openadsdk.core.eAq.Is.Is {
    private final String Ayh;
    private int Dr;
    private final boolean Ki;
    /* access modifiers changed from: private */
    public WeakReference<Is> OD;
    private final Wja3o2vx62 SFV = new Wja3o2vx62() {
        public void EM(eyd3OXAZgV eyd3oxazgv) {
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = Eq.this.Da.LCB();
            if (!(LCB == null || LCB.Is() == null)) {
                LCB.Is().vDE(Eq.this.VH);
            }
            eV.Is(Eq.this.Da, 3);
            if (Eq.this.aW != null) {
                Eq.this.aW.Is(0);
            }
        }

        public void Eq(eyd3OXAZgV eyd3oxazgv) {
        }

        public void Is(eyd3OXAZgV eyd3oxazgv) {
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    try {
                        eV.Is(Eq.this.Da, 5);
                        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(Eq.this.Da, 5);
                        if (Eq.this.aW != null) {
                            Eq.this.aW.Is(9);
                        }
                    } catch (Exception unused) {
                    }
                    Eq.this.Ki();
                }
            });
            if (Eq.this.Da.LCB() != null && Eq.this.Da.LCB().Is() != null) {
                Eq.this.Da.LCB().Is().EM(Eq.this.VH);
            }
        }

        public void eV(eyd3OXAZgV eyd3oxazgv) {
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = Eq.this.Da.LCB();
            if (!(LCB == null || LCB.Is() == null)) {
                LCB.Is().Eq(Eq.this.VH);
            }
            if (Eq.this.aW != null) {
                Eq.this.aW.Is(1);
            }
        }

        public void vDE(eyd3OXAZgV eyd3oxazgv) {
            Eq.this.Eq.removeCallbacks(Eq.this.sIi);
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    if (!(Eq.this.qE == null || Eq.this.qE.get() == null)) {
                        Eq.this.qE.get();
                    }
                    if (Eq.this.bTR != null) {
                        Eq.this.bTR.vDE();
                    }
                }
            });
            if (!Eq.this.sp) {
                Eq eq = Eq.this;
                eq.Is(eq.vNj);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, long j) {
            if (!Eq.this.feP.get()) {
                Eq.this.zN();
            }
            boolean unused = Eq.this.DaZ = false;
            Eq.this.Eq.removeCallbacks(Eq.this.sIi);
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    if (Eq.this.bTR != null) {
                        Eq.this.bTR.vDE();
                    }
                    if (Eq.this.sWS && Eq.this.OD != null && Eq.this.OD.get() != null) {
                        ((Is) Eq.this.OD.get()).rJU();
                    }
                }
            });
            Eq.this.jT();
            eV.Is(Eq.this.Da, 0);
            if (Eq.this.aW != null) {
                Eq.this.aW.Eq();
            }
            Eq eq = Eq.this;
            eq.Is(eq.vNj);
        }

        public void vDE(eyd3OXAZgV eyd3oxazgv, int i) {
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, final HISPj7KHQ7 hISPj7KHQ7) {
            if (feP.rJU(Eq.this.Da)) {
                com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        com.bytedance.sdk.openadsdk.uQ.vDE.Is is = new com.bytedance.sdk.openadsdk.uQ.vDE.Is();
                        try {
                            is.vDE("video_player");
                            is.EM(sp.Is(Eq.this.Da));
                            is.Is(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused) {
                        }
                        return is;
                    }
                });
            }
            String unused = Eq.this.Is;
            hISPj7KHQ7.Wja3o2vx62();
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
                    int DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
                    if (!Eq.this.hi() || DxDJysLV5r == -1004) {
                        if (Eq.this.EM(Wja3o2vx62, DxDJysLV5r)) {
                            String unused = Eq.this.Is;
                            Eq.this.bTR.Is(Eq.this.Da, (WeakReference<Context>) null, false);
                            Eq.this.vDE(true);
                            Eq.this.eV();
                        }
                        if (Eq.this.bTR != null) {
                            Eq.this.bTR.vDE();
                        }
                        if (Eq.this.zN != null) {
                            Eq.this.zN.vDE(Eq.this.Zgl, C3818HISPj7KHQ7.HISPj7KHQ7(Eq.this.VH, Eq.this.Tf));
                        }
                        if (Eq.this.qE != null && Eq.this.qE.get() != null && !Eq.this.hi()) {
                            ((C3790HISPj7KHQ7) Eq.this.qE.get()).Is(Wja3o2vx62, DxDJysLV5r);
                        }
                    }
                }
            });
            Eq.this.Is(hISPj7KHQ7);
            com.bytedance.sdk.openadsdk.core.PLq.Is LCB = Eq.this.Da.LCB();
            if (!(LCB == null || LCB.Is() == null)) {
                LCB.Is().Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.GENERAL_LINEAR_AD_ERROR);
            }
            eV.Is(Eq.this.Da, 6);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE(Eq.this.Da);
            if (Eq.this.aW != null) {
                Eq.this.aW.Is(14);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, boolean z) {
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    if (Eq.this.bTR != null) {
                        Eq.this.bTR.vDE();
                    }
                }
            });
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
            VH.Is().post(new Runnable() {
                public void run() {
                    Eq.this.qE();
                }
            });
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3) {
            boolean unused = Eq.this.DaZ = true;
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    if (Eq.this.bTR != null) {
                        Eq.this.bTR.uQ();
                        Eq.this.Eq.postDelayed(Eq.this.sIi, 8000);
                    }
                }
            });
            eV.Is(Eq.this.Da, 2);
            if (Eq.this.aW != null) {
                Eq.this.aW.Is(4);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i) {
            boolean unused = Eq.this.DaZ = false;
            Eq.this.Eq.removeCallbacks(Eq.this.sIi);
            Eq.this.Eq.post(new Runnable() {
                public void run() {
                    Eq.this.bTR.vDE();
                }
            });
            eV.Is(Eq.this.Da, 0);
            if (Eq.this.aW != null) {
                Eq.this.aW.Is(5);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, long j, long j2) {
            if (Math.abs(j - Eq.this.VH) >= 50) {
                if (!Eq.this.feP.get()) {
                    Eq.this.zN();
                }
                Eq eq = Eq.this;
                eq.Is(eq.vNj);
                final long j3 = j;
                final long j4 = j2;
                Eq.this.Eq.post(new Runnable() {
                    public void run() {
                        Eq.this.Is(j3, j4);
                        Eq.this.vDE(j3, j4);
                    }
                });
            }
        }
    };
    private final SSI.Is UJ = new SSI.Is() {
        public void Is(Context context, Intent intent, boolean z, final int i) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Eq.this.rJU(i);
                }
            });
        }
    };
    private int UYW = 0;
    private final boolean Vf;
    private int Zc = 0;
    /* access modifiers changed from: private */
    public long Zgl = 0;
    /* access modifiers changed from: private */
    public long jT = 0;
    private boolean lc = false;
    private boolean oGK = true;
    private int pM;
    /* access modifiers changed from: private */
    public WeakReference<C3790HISPj7KHQ7> qE;
    private vDE qeX;
    /* access modifiers changed from: private */
    public final Runnable sIi = new Runnable() {
        public void run() {
            if (Eq.this.bTR != null) {
                Eq.this.bTR.Is(Eq.this.Da, (WeakReference<Context>) null, false);
                Eq.this.bTR.vDE();
                Eq.this.vDE(true);
                String unused = Eq.this.Is;
            }
        }
    };
    private int sO = 0;
    /* access modifiers changed from: private */
    public final boolean sp;
    /* access modifiers changed from: private */
    public bTR vNj;

    public interface Is {
        void Is(int i);

        void rJU();
    }

    public Eq(Context context, ViewGroup viewGroup, feP fep, String str, boolean z, boolean z2, boolean z3, bTR btr) {
        super(context, fep, viewGroup);
        this.pM = ID.Eq(context);
        Is(z);
        this.Ayh = str;
        try {
            this.UYW = viewGroup.getWidth();
            this.sO = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        Is(context);
        this.sp = true;
        this.Vf = z2;
        this.Ki = z3;
        if (btr != null) {
            this.vNj = btr;
        }
    }

    /* access modifiers changed from: private */
    public boolean EM(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    /* access modifiers changed from: private */
    public void Ki() {
        this.Zc++;
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.vDE();
            C3794eyd3OXAZgV eyd3oxazgv = this.zN;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.Is(this.Zgl, C3818HISPj7KHQ7.HISPj7KHQ7(this.VH, this.Tf));
            }
            this.Zgl = System.currentTimeMillis() - this.jT;
            if (this.oGK) {
                this.bTR.Is(this.Da, (WeakReference<Context>) null, true);
            }
            if (!this.HO) {
                this.HO = true;
                long j = this.Tf;
                vDE(j, j);
                long j2 = this.Tf;
                this.VH = j2;
                this.nO = j2;
                vDE(this.vNj);
            }
            if (!this.sWS && this.Dv) {
                eV(this.bTR, (View) null);
            }
            this.Bm = true;
        }
    }

    /* access modifiers changed from: private */
    public C4755cWbN6pumKk OD() {
        eV eVVar;
        if (this.PLq.getResources().getConfiguration().orientation != 1 || (eVVar = this.bTR) == null) {
            return null;
        }
        return eVVar.vZ();
    }

    private void oGK() {
        com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq = this.rJU;
        if (eq != null) {
            if (!eq.bTR()) {
                this.rJU.Is(false, this.VH, this.YWK);
            } else if (this.vZ) {
                ySz();
            } else {
                vDE(this.JB);
            }
        }
        if (this.ySz.get()) {
            aW();
        }
    }

    /* access modifiers changed from: private */
    public void qE() {
        com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq;
        int i;
        int i2;
        try {
            if (!(OD() == null || (eq = this.rJU) == null)) {
                if (this.SSI != null) {
                    int EM = eq.EM();
                    int eV = this.rJU.eV();
                    final int width = this.SSI.getWidth();
                    final int height = this.SSI.getHeight();
                    if (width > 0 && height > 0 && eV > 0) {
                        if (EM > 0) {
                            if (EM == eV) {
                                i2 = width > height ? height : width;
                                i = i2;
                            } else if (EM > eV) {
                                i2 = (int) ((((double) width) * 1.0d) / ((double) ((((float) EM) * 1.0f) / ((float) eV))));
                                i = width;
                            } else {
                                i = (int) ((((double) height) * 1.0d) / ((double) ((((float) eV) * 1.0f) / ((float) EM))));
                                i2 = height;
                            }
                            if (i2 <= height) {
                                if (i2 > 0) {
                                    height = i2;
                                }
                            }
                            if (i <= width) {
                                if (i > 0) {
                                    width = i;
                                }
                            }
                            this.Eq.post(new Runnable() {
                                public void run() {
                                    try {
                                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                        layoutParams.addRule(13);
                                        if (Eq.this.OD() instanceof TextureView) {
                                            ((TextureView) Eq.this.OD()).setLayoutParams(layoutParams);
                                            String unused = Eq.this.Is;
                                        } else if (Eq.this.OD() instanceof SurfaceView) {
                                            ((SurfaceView) Eq.this.OD()).setLayoutParams(layoutParams);
                                            String unused2 = Eq.this.Is;
                                        }
                                    } catch (Throwable unused3) {
                                        String unused4 = Eq.this.Is;
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            Objects.toString(this.PLq);
            Objects.toString(OD());
        } catch (Throwable th) {
            th.toString();
        }
    }

    public void Ayh() {
        if (this.rJU != null) {
            vDE(false);
            by();
            this.ySz.set(false);
            this.HO = false;
            Is(this.vNj);
            this.rJU.VH();
        }
    }

    public int Vf() {
        return this.Dr;
    }

    public void YWK() {
        if (!this.lc && this.iEF) {
            Context applicationContext = uQ.Is().getApplicationContext();
            this.lc = true;
            SSI.Is(this.UJ, applicationContext);
        }
    }

    public void Zgl() {
        if (this.lc && this.iEF) {
            this.lc = false;
            SSI.Is(this.UJ);
        }
    }

    public void bTR(boolean z) {
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.Is();
        }
        eV eVVar2 = this.bTR;
        if (eVVar2 != null && z) {
            eVVar2.ID();
        }
        oGK();
    }

    public void eV() {
        com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq = this.rJU;
        if (eq != null) {
            eq.eAq();
            this.rJU = null;
        }
        if (this.oGK) {
            if (!"embeded_ad".equals(this.Ayh)) {
                this.bTR.Is(this.Da, (WeakReference<Context>) null, true);
            } else {
                this.bTR.ySz();
            }
            this.Eq.removeCallbacksAndMessages((Object) null);
            this.eAq.clear();
            if (this.sWS) {
                Zgl();
            }
        }
    }

    public void rJU(boolean z) {
        this.oGK = z;
    }

    public void sp() {
        rJU rju = this.aW;
        if (rju != null) {
            rju.Is(13);
        }
    }

    /* access modifiers changed from: private */
    public void rJU(int i) {
        eV(i);
        if (i == 4) {
            this.uQ = false;
        }
    }

    public void EM() {
        Is(true, 3);
    }

    private void Eq(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        eq.EM(0);
        this.rJU.Is(eq);
        this.jT = System.currentTimeMillis();
        this.bTR.Eq(8);
        this.bTR.Eq(0);
        Is((Runnable) new Runnable() {
            public void run() {
                if (Eq.this.rJU != null) {
                    long unused = Eq.this.jT = System.currentTimeMillis();
                    Eq.this.bTR.EM(0);
                    Eq.this.rJU.Is(true, Eq.this.VH, Eq.this.YWK);
                }
            }
        });
        if (this.sWS) {
            YWK();
        }
    }

    public void EM(int i) {
        this.Dr = i;
    }

    public void vDE(int i, int i2) {
        Is(i, i2);
        eV eVVar = this.bTR;
        if (eVVar != null && i > 0 && i2 > 0) {
            eVVar.Eq(i, i2);
            this.bTR.Is(i, i2);
            qE();
        }
    }

    public void Is(final rJU.Is is) {
        eV eVVar;
        if (this.sWS && (eVVar = this.bTR) != null) {
            eVVar.Is((rJU.Is) new rJU.Is() {
                public void Is(View view, int i) {
                    rJU.Is is = is;
                    if (is != null) {
                        is.Is(view, i);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void vDE(long j, long j2) {
        this.Da.Eq(j);
        this.VH = j;
        this.Tf = j2;
        this.bTR.Is(j, j2);
        this.bTR.Is(C3818HISPj7KHQ7.HISPj7KHQ7(j, j2));
        try {
            C3794eyd3OXAZgV eyd3oxazgv = this.zN;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.Is(j, j2);
            }
        } catch (Throwable th) {
            ySz.Is(this.Is, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.PLq.Is LCB = this.Da.LCB();
        if (LCB != null && LCB.Is() != null) {
            LCB.Is().Is(j, j2, this.aW);
        }
    }

    public void Is(PAGNativeAd pAGNativeAd) {
        eV eVVar;
        if (this.sWS && (eVVar = this.bTR) != null) {
            eVVar.Is(pAGNativeAd);
        }
    }

    public void Eq() {
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.Is();
        }
        eV eVVar2 = this.bTR;
        if (eVVar2 != null) {
            eVVar2.ID();
        }
        oGK();
    }

    private void eV(int i) {
        if (this.pM != i) {
            this.pM = i;
            if (!(i == 4 || i == 0)) {
                this.ID = false;
            }
            if (!this.ID && !vZ() && this.Vf) {
                Eq(2, i);
            }
            WeakReference<Is> weakReference = this.OD;
            if (weakReference != null && weakReference.get() != null) {
                this.OD.get().Is(this.pM);
            }
        }
    }

    public void Is(int i, int i2) {
        if (i != 0 && i2 != 0) {
            this.UYW = i;
            this.sO = i2;
        }
    }

    public void Is(vDE vde) {
        this.qeX = vde;
    }

    private void Is(Context context) {
        ViewGroup vZVar;
        if (this.sWS) {
            vZVar = new Bm(context);
        } else {
            vZVar = new vZ(context);
        }
        ViewGroup viewGroup = vZVar;
        if (this.sWS) {
            this.bTR = new eV(context, viewGroup, true, 17, this.Da, this, HO());
        } else {
            this.bTR = new EM(context, viewGroup, true, 17, this.Da, this, false);
        }
        this.bTR.Is((C3791R7N8DF4OVS) this);
    }

    private boolean Eq(int i, int i2) {
        if (i2 == 0) {
            vDE();
            this.uQ = true;
            eV eVVar = this.bTR;
            if (eVVar != null) {
                eVVar.Is(this.Da, (WeakReference<Context>) null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            eV eVVar2 = this.bTR;
            if (eVVar2 != null) {
                eVVar2.Is();
            }
            vDE();
            this.uQ = true;
            this.ID = false;
            eV eVVar3 = this.bTR;
            if (eVVar3 != null) {
                return eVVar3.Is(i, this.Da.Zs(), this.Ki);
            }
        } else if (i2 == 4) {
            this.uQ = false;
            eV eVVar4 = this.bTR;
            if (eVVar4 != null) {
                eVVar4.sWS();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.PLq.rJU Is(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.Da.sZy()) {
            return null;
        }
        if (this.aW == null) {
            this.aW = com.bytedance.sdk.openadsdk.core.PLq.rJU.Is();
        }
        this.aW.Is(view, this.Da.LCB().Bm());
        if (list != null && list.size() > 0) {
            for (Pair next : list) {
                if (next != null) {
                    Object obj = next.second;
                    this.aW.Is((View) next.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.aW;
    }

    public void Eq(int i) {
        eV(i);
        if (i == 4) {
            this.uQ = false;
            Eq();
        }
    }

    public void Is(C3790HISPj7KHQ7 hISPj7KHQ7) {
        this.qE = new WeakReference<>(hISPj7KHQ7);
    }

    public void Is() {
        com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq = this.rJU;
        if (eq != null) {
            eq.VH();
        }
    }

    public boolean Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        super.Is(eq);
        if (this.rJU != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        } else if (TextUtils.isEmpty(eq.YWK())) {
            return false;
        } else {
            vDE(false);
            eq.YWK();
            eq.vDE(com.bytedance.sdk.openadsdk.feP.Is.Is("player_force_raw_url", 0) == 1);
            int i = this.Dr + 1;
            this.Dr = i;
            eq.eV = i;
            vDE(eq);
            by();
            com.bytedance.sdk.openadsdk.core.PLq.rJU rju = this.aW;
            if (rju != null) {
                rju.Is(false, 0.0f);
            }
            if (!Xfp.vDE(this.Ayh) || this.VH <= 0) {
                this.VH = eq.nO();
            }
            if (Xfp.vDE(this.Ayh) && this.VH == this.Tf) {
                this.VH = 0;
            }
            if (eq.nO() <= 0) {
                this.HO = false;
                this.ySz.set(false);
            } else {
                long nO = eq.nO();
                this.VH = nO;
                this.nO = Math.max(this.nO, nO);
            }
            eV eVVar = this.bTR;
            if (eVVar != null) {
                eVVar.Is();
                if (this.Zc == 0) {
                    this.bTR.bTR();
                }
                this.bTR.Eq(eq.Da(), eq.VH());
                this.bTR.Eq(this.SSI);
                this.bTR.Is(eq.Da(), eq.VH());
            }
            if (this.rJU == null) {
                com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq2 = new com.bytedance.sdk.openadsdk.core.eAq.EM.Eq();
                this.rJU = eq2;
                eq2.Is(this.SFV);
            }
            ID();
            this.Zgl = 0;
            try {
                Eq(eq);
                return true;
            } catch (Exception e) {
                Is(new HISPj7KHQ7(e.getMessage()));
                ySz.Eq(this.Is, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
                return false;
            }
        }
    }

    public void Is(boolean z, int i) {
        if (!this.HO && this.ySz.get()) {
            if (z) {
                Is(i, false);
                this.HO = false;
            } else {
                vW();
            }
        }
        eV();
        com.bytedance.sdk.openadsdk.core.PLq.rJU rju = this.aW;
        if (rju != null) {
            rju.EM();
        }
    }

    public final void Is(int i, boolean z) {
        if (z || this.by) {
            if (z) {
                this.by = false;
            }
            if (!this.HO && this.ySz.get()) {
                sWS.Is is = new sWS.Is();
                is.vDE(rJU());
                is.EM(VH());
                is.Eq(bTR());
                is.Eq(i);
                is.EM(Da());
                com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((C3816HISPj7KHQ7) this.bTR, is, this.vNj);
            }
        }
    }

    public void Is(C3793cWbN6pumKk cwbn6pumkk, View view) {
        com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq = this.rJU;
        if (eq != null) {
            if (eq.rJU()) {
                vDE();
                this.bTR.vDE(true, false);
                this.bTR.rJU();
            } else if (!this.rJU.bTR()) {
                eV eVVar = this.bTR;
                if (eVVar != null) {
                    eVVar.Eq(this.SSI);
                }
                eV(this.VH);
                eV eVVar2 = this.bTR;
                if (eVVar2 != null) {
                    eVVar2.vDE(false, false);
                }
            } else {
                bTR(false);
                eV eVVar3 = this.bTR;
                if (eVVar3 != null) {
                    eVVar3.vDE(false, false);
                }
            }
        }
    }

    public void Is(C3793cWbN6pumKk cwbn6pumkk, View view, boolean z) {
        Eq(!this.Dv);
        if (this.PLq instanceof Activity) {
            eV eVVar = this.bTR;
            if (eVVar != null) {
                eVVar.vDE(this.SSI);
                this.bTR.Eq(false);
            }
            Is(1);
            WeakReference<C3789DxDJysLV5r> weakReference = this.hi;
            C3789DxDJysLV5r dxDJysLV5r = weakReference != null ? weakReference.get() : null;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Is(this.Dv);
            }
        }
    }

    public void Is(Is is) {
        this.OD = new WeakReference<>(is);
    }
}
