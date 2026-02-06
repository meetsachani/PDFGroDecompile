package com.bytedance.sdk.openadsdk.core.Da;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.EM;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.adexpress.vDE.sWS;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Da.eV;
import com.bytedance.sdk.openadsdk.core.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class Eq {
    private ScheduledFuture<?> Da;
    /* access modifiers changed from: private */
    public sWS EM;
    /* access modifiers changed from: private */
    public Is Eq;
    feP Is;
    private int VH;
    private int bTR;
    /* access modifiers changed from: private */
    public ySz eV;
    private int rJU;
    private final Context vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.core.Da.Eq$Eq  reason: collision with other inner class name */
    public interface C0072Eq {
        void Is();

        void Is(int i, int i2);

        void Is(String str);

        void vDE(String str);
    }

    public static class Is implements EM<View>, eV.vDE {
        private bTR Bm;
        private FrameLayout Da;
        private String EM;
        private TTDislikeDialogAbstract Eq;
        AtomicBoolean Is = new AtomicBoolean(false);
        /* access modifiers changed from: private */
        public String PLq;
        /* access modifiers changed from: private */
        public feP VH;
        private final int bTR;
        /* access modifiers changed from: private */
        public eV eAq;
        /* access modifiers changed from: private */
        public final Context eV;
        private final int nO;
        private final int rJU;
        private PAGExpressAdWrapperListener sWS;
        private com.bytedance.sdk.openadsdk.Eq.Eq vDE;
        private int vZ;

        public Is(Context context, feP fep, int i, int i2, String str, int i3) {
            this.PLq = str;
            if (fep != null && fep.aQC()) {
                this.PLq = "fullscreen_interstitial_ad";
            }
            this.eV = context;
            this.rJU = i;
            this.bTR = i2;
            this.VH = fep;
            this.nO = Ayh.vDE(context, 3.0f);
            this.vZ = i3;
            rJU();
        }

        private eV Da() {
            eV vDE2 = EM.Is().vDE();
            this.eAq = vDE2;
            if (vDE2 == null) {
                this.eAq = new eV(this.eV);
            }
            EM.Is().Eq(this.eAq);
            this.eAq.Is(this.VH, this, this.PLq);
            this.eAq.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.eAq;
        }

        private View bTR() {
            PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.eV, this.VH);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            feP fep = this.VH;
            if (fep == null || !fep.aQC()) {
                int i = this.nO;
                layoutParams.topMargin = i;
                layoutParams.leftMargin = i;
            } else {
                layoutParams.leftMargin = Ayh.vDE(this.eV, 20.0f);
                layoutParams.bottomMargin = Ayh.vDE(this.eV, 20.0f);
                layoutParams.gravity = 8388691;
            }
            createPAGLogoViewByMaterial.setLayoutParams(layoutParams);
            createPAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTWebsiteActivity.Is(Is.this.eV, Is.this.VH, Is.this.PLq);
                }
            });
            return createPAGLogoViewByMaterial;
        }

        private void rJU() {
            FrameLayout frameLayout = new FrameLayout(this.eV);
            this.Da = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.rJU, this.bTR);
            }
            layoutParams.width = this.rJU;
            layoutParams.height = this.bTR;
            layoutParams.gravity = 17;
            this.Da.setLayoutParams(layoutParams);
            eV Da2 = Da();
            this.Da.addView(Da2);
            View bTR2 = bTR();
            this.Da.addView(bTR2);
            feP fep = this.VH;
            if (fep != null && fep.aQC()) {
                Da2.setBackgroundColor(-16777216);
                Da2.Is(((Activity) this.eV).findViewById(YWK.YC), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            Da2.Is(bTR2, friendlyObstructionPurpose);
            Context context = this.eV;
            if (context != null && (context instanceof Activity)) {
                View findViewById = ((Activity) context).findViewById(YWK.IKr);
                if (findViewById != null) {
                    Da2.Is(findViewById, friendlyObstructionPurpose);
                }
                View findViewById2 = ((Activity) this.eV).findViewById(YWK.XLR);
                if (findViewById2 != null) {
                    Da2.Is(findViewById2, friendlyObstructionPurpose);
                }
            }
        }

        public int Eq() {
            return 5;
        }

        public View Is() {
            return null;
        }

        public View eV() {
            return this.Da;
        }

        public void k_() {
            if (this.Bm != null) {
                Bm bm = new Bm();
                bm.Is(true);
                bm.Is((double) Ayh.Eq(this.eV, (float) this.rJU));
                bm.vDE((double) Ayh.Eq(this.eV, (float) this.bTR));
                this.Bm.Is((View) this.Da, bm);
            }
        }

        public void EM() {
            this.Da = null;
            this.vDE = null;
            this.Eq = null;
            this.Bm = null;
            this.VH = null;
            eV eVVar = this.eAq;
            if (eVVar != null) {
                eVVar.YWK();
                EM.Is().Is(this.eAq);
            }
            this.Is.set(true);
        }

        public View vDE() {
            FrameLayout frameLayout = this.Da;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        public void Is(bTR btr) {
            feP fep;
            if (!this.Is.get()) {
                if (this.eV == null || (fep = this.VH) == null) {
                    btr.Is(106, "material null");
                    return;
                }
                this.Bm = btr;
                if (TextUtils.isEmpty(fep.wY())) {
                    btr.Is(106, "dsp data is null");
                } else {
                    this.eAq.ySz();
                }
            }
        }

        public void Is(SSI ssi) {
            if (ssi instanceof com.bytedance.sdk.openadsdk.Eq.Eq) {
                this.vDE = (com.bytedance.sdk.openadsdk.Eq.Eq) ssi;
            }
        }

        public void Is(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            feP fep;
            if (!(tTDislikeDialogAbstract == null || (fep = this.VH) == null)) {
                tTDislikeDialogAbstract.setMaterialMeta(fep.TO(), this.VH.bx());
            }
            this.Eq = tTDislikeDialogAbstract;
        }

        public void Is(String str) {
            this.EM = str;
        }

        public void Is(View view, int i) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.sWS;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        public void Is(int i, int i2) {
            bTR btr = this.Bm;
            if (btr != null) {
                btr.Is(i, "render fail");
            }
        }

        public void Is(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.sWS = pAGExpressAdWrapperListener;
        }
    }

    public static class vDE implements Runnable {
        C0072Eq Is;

        public vDE(C0072Eq eq) {
            this.Is = eq;
        }

        public void run() {
            C0072Eq eq = this.Is;
            if (eq != null) {
                eq.Is(107, 107);
            }
        }
    }

    public Eq(Context context, ySz ysz, feP fep, String str) {
        this.Is = fep;
        this.vDE = context;
        this.eV = ysz;
        Is(ysz);
        this.Eq = new Is(context, fep, this.rJU, this.bTR, str, this.VH);
    }

    /* access modifiers changed from: private */
    public void Eq() {
        try {
            ScheduledFuture<?> scheduledFuture = this.Da;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.Da.cancel(false);
                this.Da = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void Is(ySz ysz) {
        feP fep = this.Is;
        if (fep == null || !fep.aQC()) {
            ID Is2 = com.bytedance.sdk.openadsdk.core.Eq.vDE.Is(ysz.getExpectExpressWidth(), ysz.getExpectExpressHeight());
            this.VH = Is2.Is;
            if (ysz.getExpectExpressWidth() <= 0 || ysz.getExpectExpressHeight() <= 0) {
                int Eq2 = Ayh.Eq(this.vDE);
                this.rJU = Eq2;
                this.bTR = Float.valueOf(((float) Eq2) / Is2.vDE).intValue();
            } else {
                this.rJU = Ayh.vDE(this.vDE, (float) ysz.getExpectExpressWidth());
                this.bTR = Ayh.vDE(this.vDE, (float) ysz.getExpectExpressHeight());
            }
            int i = this.rJU;
            if (i > 0 && i > Ayh.Eq(this.vDE)) {
                float Eq3 = ((float) Ayh.Eq(this.vDE)) / ((float) this.rJU);
                this.rJU = Ayh.Eq(this.vDE);
                this.bTR = Float.valueOf(((float) this.bTR) * Eq3).intValue();
                return;
            }
            return;
        }
        this.rJU = -1;
        this.bTR = -1;
    }

    public void vDE() {
        Is is = this.Eq;
        if (is != null) {
            is.EM();
            this.Eq = null;
        }
        Eq();
        this.EM = null;
        this.eV = null;
    }

    public void Is(sWS sws) {
        this.EM = sws;
    }

    public void Is() {
        feP fep = this.Is;
        if (fep != null && fep.aQC()) {
            this.Da = jT.Is().schedule(new vDE(this.Eq.eAq), (long) uQ.EM().DaZ(), TimeUnit.MILLISECONDS);
        }
        Is is = this.Eq;
        if (is != null) {
            is.Is((bTR) new bTR() {
                public void Is(View view, Bm bm) {
                    if (Eq.this.eV == null || view == null) {
                        if (Eq.this.EM != null) {
                            Eq.this.EM.a_(106);
                        }
                    } else if (Eq.this.EM != null) {
                        Eq.this.EM.Is(Eq.this.Eq, bm);
                    }
                    Eq.this.Eq();
                }

                public void Is(int i, String str) {
                    if (Eq.this.EM != null) {
                        Eq.this.EM.a_(106);
                    }
                    Eq.this.Eq();
                }
            });
            View eV2 = this.Eq.eV();
            this.eV.removeView(eV2);
            if (eV2.getParent() != null) {
                ((ViewGroup) eV2.getParent()).removeView(eV2);
            }
            this.eV.addView(eV2, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        sWS sws = this.EM;
        if (sws != null) {
            sws.a_(106);
        }
    }

    public void Is(SSI ssi) {
        Is is = this.Eq;
        if (is != null) {
            is.Is(ssi);
        }
    }

    public void Is(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        Is is = this.Eq;
        if (is != null) {
            is.Is(tTDislikeDialogAbstract);
        }
    }

    public void Is(String str) {
        Is is = this.Eq;
        if (is != null) {
            is.Is(str);
        }
    }

    public void Is(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        Is is = this.Eq;
        if (is != null) {
            is.Is(pAGExpressAdWrapperListener);
        }
    }
}
