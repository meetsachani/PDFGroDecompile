package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.VH.eV;
import com.bytedance.sdk.openadsdk.component.rJU;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.uQ;
import java.lang.ref.WeakReference;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public class Eq {
    private ImageView Bm;
    protected FrameLayout Da;
    private Da DaZ;
    private Da Dv;
    protected final FrameLayout EM;
    protected final boolean Eq;
    private float HO;
    private uQ ID;
    protected final Activity Is;
    protected Da PLq;
    private EM SSI;
    protected View VH;
    private com.bytedance.sdk.openadsdk.component.Da.Eq Xfp;
    private Da YWK;
    protected int bTR;
    protected final com.bytedance.sdk.openadsdk.component.Da.Is eAq;
    protected final Is eV;
    private float feP;
    private YWK hi;
    @NonNull
    private final com.bytedance.sdk.openadsdk.component.VH.Da iEF = new com.bytedance.sdk.openadsdk.component.VH.Da();
    protected EM nO;
    protected final int rJU;
    private PAGLogoView sWS;
    private ImageView uQ;
    protected final feP vDE;
    private RelativeLayout vZ;
    private Da ySz;
    private View zN;

    public static class Is implements rJU.EM {
        WeakReference<Activity> Is;
        private final WeakReference<Eq> vDE;

        public Is(Activity activity, Eq eq) {
            this.Is = new WeakReference<>(activity);
            this.vDE = new WeakReference<>(eq);
        }

        public void Is(Object obj) {
            Eq eq;
            if (this.Is.get() != null && !this.Is.get().isFinishing() && (eq = this.vDE.get()) != null) {
                eq.Is(obj);
            }
        }
    }

    public static class vDE implements uQ.Is {
        private final WeakReference<Eq> Is;

        public vDE(Eq eq) {
            this.Is = new WeakReference<>(eq);
        }

        public void Is() {
        }

        public void Is(com.bytedance.sdk.openadsdk.ID.Is.vDE vde) {
            Eq eq;
            if (vde.eV() && (eq = this.Is.get()) != null) {
                eq.Is(vde);
                if (vde.vDE() != null) {
                    eq.Is((Object) vde.Is());
                }
            }
        }
    }

    public Eq(Activity activity, feP fep, FrameLayout frameLayout, Is is, int i, boolean z, com.bytedance.sdk.openadsdk.component.Da.Is is2) {
        this.Is = activity;
        this.vDE = fep;
        this.EM = frameLayout;
        this.bTR = i;
        this.Eq = z;
        this.eV = is;
        this.rJU = fep.aqf();
        this.eAq = is2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Da() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.component.VH.Da r0 = r8.iEF
            r0.Is()
            com.bytedance.sdk.openadsdk.core.eV.Da r0 = r8.YWK
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r8.vDE
            java.lang.String r1 = r1.tXw()
            r0.setText(r1)
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r8.vDE
            boolean r0 = r0.Xfp()
            if (r0 == 0) goto L_0x001c
            r8.VH()
            return
        L_0x001c:
            boolean r0 = r8.Eq
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x004b
            r8.vDE(r2)
            r8.Is((int) r1)
            android.widget.FrameLayout r0 = r8.Da
            boolean r0 = r8.Is((android.widget.FrameLayout) r0)
            if (r0 == 0) goto L_0x0037
            com.bytedance.sdk.openadsdk.component.Is r0 = r8.eV
            r0.Eq()
            goto L_0x003c
        L_0x0037:
            com.bytedance.sdk.openadsdk.component.Is r0 = r8.eV
            r0.EM()
        L_0x003c:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r8.vDE
            com.bytedance.sdk.openadsdk.component.Eq$Is r3 = new com.bytedance.sdk.openadsdk.component.Eq$Is
            android.app.Activity r4 = r8.Is
            r3.<init>(r4, r8)
            r4 = 25
            com.bytedance.sdk.openadsdk.component.rJU.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (com.bytedance.sdk.openadsdk.component.rJU.EM) r3, (int) r4)
            goto L_0x0059
        L_0x004b:
            r8.vDE(r1)
            r8.Is((int) r2)
            r8.nO()
            com.bytedance.sdk.openadsdk.component.Is r0 = r8.eV
            r0.Eq()
        L_0x0059:
            com.bytedance.sdk.openadsdk.core.eV.Da r0 = r8.DaZ
            r3 = 1
            if (r0 == 0) goto L_0x008f
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r8.vDE
            java.lang.String r0 = r0.ob()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0077
            com.bytedance.sdk.openadsdk.core.eV.Da r0 = r8.DaZ
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r8.vDE
            java.lang.String r4 = r4.ob()
            r0.setText(r4)
        L_0x0075:
            r0 = r3
            goto L_0x0090
        L_0x0077:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.EM r0 = r0.Ucx()
            if (r0 == 0) goto L_0x008f
            com.bytedance.sdk.openadsdk.core.eV.Da r0 = r8.DaZ
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.EM r4 = r4.Ucx()
            java.lang.String r4 = r4.vDE()
            r0.setText(r4)
            goto L_0x0075
        L_0x008f:
            r0 = r2
        L_0x0090:
            com.bytedance.sdk.openadsdk.core.eV.EM r4 = r8.SSI
            if (r4 == 0) goto L_0x00a5
            com.bytedance.sdk.openadsdk.ID.vDE r4 = com.bytedance.sdk.openadsdk.ID.vDE.Is()
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.YWK r5 = r5.Kc()
            com.bytedance.sdk.openadsdk.core.eV.EM r6 = r8.SSI
            com.bytedance.sdk.openadsdk.core.model.feP r7 = r8.vDE
            r4.Is((com.bytedance.sdk.openadsdk.core.model.YWK) r5, (android.widget.ImageView) r6, (com.bytedance.sdk.openadsdk.core.model.feP) r7)
        L_0x00a5:
            com.bytedance.sdk.openadsdk.core.widget.YWK r4 = r8.hi
            if (r4 == 0) goto L_0x00cc
            r5 = 0
            com.bytedance.sdk.openadsdk.core.model.feP r6 = r8.vDE
            com.bytedance.sdk.openadsdk.utils.Ayh.Is((android.widget.TextView) r5, (com.bytedance.sdk.openadsdk.core.widget.YWK) r4, (com.bytedance.sdk.openadsdk.core.model.feP) r6)
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.EM r4 = r4.Ucx()
            if (r4 == 0) goto L_0x00c7
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r8.vDE
            com.bytedance.sdk.openadsdk.core.model.EM r4 = r4.Ucx()
            double r4 = r4.EM()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L_0x00cd
        L_0x00c7:
            com.bytedance.sdk.openadsdk.core.widget.YWK r3 = r8.hi
            r3.setVisibility(r1)
        L_0x00cc:
            r3 = r0
        L_0x00cd:
            android.view.View r0 = r8.zN
            if (r0 == 0) goto L_0x00d7
            if (r3 == 0) goto L_0x00d4
            r1 = r2
        L_0x00d4:
            r0.setVisibility(r1)
        L_0x00d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.Eq.Da():void");
    }

    private void VH() {
        if (this.Dv != null) {
            if (this.vDE.Ucx() != null && !TextUtils.isEmpty(this.vDE.Ucx().vDE())) {
                this.Dv.setText(this.vDE.Ucx().vDE());
            } else if (!TextUtils.isEmpty(this.vDE.ob())) {
                this.Dv.setText(this.vDE.ob());
            } else {
                this.Dv.setVisibility(8);
            }
        }
        if (this.ySz != null) {
            if (!TextUtils.isEmpty(this.vDE.qw())) {
                this.ySz.setText(this.vDE.qw());
            } else {
                this.ySz.setVisibility(8);
            }
        }
        if (!(this.ID == null || this.vDE.Kc() == null || TextUtils.isEmpty(this.vDE.Kc().Is()))) {
            com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.vDE.Kc().Is(), this.vDE.Kc().vDE(), this.vDE.Kc().Eq(), this.ID, this.vDE);
        }
        this.eV.Eq();
    }

    private void nO() {
        com.bytedance.sdk.openadsdk.core.model.YWK ywk = this.vDE.ki().get(0);
        com.bytedance.sdk.openadsdk.utils.uQ.Is(new com.bytedance.sdk.openadsdk.ID.Is(ywk.Is(), ywk.bTR()), ywk.vDE(), ywk.Eq(), new vDE(this), com.bytedance.sdk.openadsdk.component.bTR.Is.vDE(TextUtils.isEmpty(ywk.bTR()) ? eV.Is(ywk.Is()) : ywk.bTR()).getParent(), 25);
    }

    public int EM() {
        return -1;
    }

    public void Eq() {
        com.bytedance.sdk.openadsdk.component.Da.Eq eq = this.Xfp;
        if (eq != null) {
            eq.eAq();
        }
    }

    public JSONObject Is(JSONObject jSONObject) {
        return null;
    }

    public com.bytedance.sdk.openadsdk.component.Da.Eq bTR() {
        return this.Xfp;
    }

    public void eV() {
    }

    public void rJU() {
        this.VH.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Is is = Eq.this.eV;
                if (is != null) {
                    is.vDE(view);
                }
            }
        });
        this.nO.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Is is = Eq.this.eV;
                if (is != null) {
                    is.Is(view);
                }
            }
        });
    }

    public void vDE() {
        if (!this.vDE.jEv()) {
            Da();
        } else {
            this.eV.Eq();
        }
    }

    public void Is(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.VH.Eq em = new com.bytedance.sdk.openadsdk.component.VH.EM(this.Is, this.vDE);
        int vNj = this.vDE.vNj();
        if (vNj == 5) {
            em = new com.bytedance.sdk.openadsdk.component.VH.rJU(this.Is, this.vDE);
        } else if (vNj == 4) {
            em = new com.bytedance.sdk.openadsdk.component.VH.eV(this.Is, this.vDE);
        }
        this.vZ = em;
        viewGroup.addView(em);
        this.uQ = em.getBackImage();
        this.Da = em.getVideoContainer();
        this.Bm = em.getImageView();
        this.YWK = em.getClickButton();
        this.sWS = em.getAdLogo();
        this.DaZ = em.getAdTitleTextView();
        this.SSI = em.getAdIconView();
        this.hi = em.getScoreBar();
        this.zN = em.getOverlayLayout();
        if (this.vDE.Xfp()) {
            this.ID = em.getIconOnlyView();
            this.Dv = em.getTitle();
            this.ySz = em.getContent();
        }
        if (em.getDspAdChoice() != null) {
            em.getDspAdChoice().Is(14, this.vDE);
        }
        if (!this.vDE.jEv()) {
            this.iEF.Is(em, this.vDE, this.HO, this.feP, this.Eq);
        }
        this.VH = em.getTopDisLike();
        this.nO = em.getTopSkip();
        this.PLq = em.getTopCountDown();
        if (em instanceof com.bytedance.sdk.openadsdk.component.VH.eV) {
            ((com.bytedance.sdk.openadsdk.component.VH.eV) em).setRenderListener(new eV.Is() {
                public void Is(View view, int i) {
                    Eq.this.eV.eV();
                }
            });
        }
    }

    private void vDE(int i) {
        Ayh.Is((View) this.Da, i);
    }

    public void Is() {
        this.sWS.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                try {
                    Eq eq = Eq.this;
                    TTWebsiteActivity.Is(eq.Is, eq.vDE, "open_ad");
                } catch (Throwable th) {
                    ySz.Eq("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        rJU();
        if (!this.vDE.jEv()) {
            com.bytedance.sdk.openadsdk.component.Is.Is Is2 = com.bytedance.sdk.openadsdk.component.Is.vDE.Is(this.vDE, this.Is, this.eAq);
            Is2.Is((vDE.Is) new vDE.Is() {
                public void Is(View view, int i) {
                    Eq.this.eV.eV();
                }
            });
            Is2.Is((Is.C0087Is) this.Xfp);
            if (this.vDE.sO() == 1) {
                this.vZ.setOnClickListener(Is2);
                this.vZ.setOnTouchListener(Is2);
            }
            this.YWK.setOnClickListener(Is2);
            this.YWK.setOnTouchListener(Is2);
        }
    }

    public boolean Is(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.Da.Eq eq = new com.bytedance.sdk.openadsdk.component.Da.Eq(this.Is);
        this.Xfp = eq;
        return eq.Is(frameLayout, this.eV, this.vDE);
    }

    /* access modifiers changed from: private */
    public void Is(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.uQ.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.uQ.Is().getResources(), (Bitmap) obj));
            }
        } catch (Throwable unused) {
            ySz.Eq("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.ID.Is.vDE vde) {
        if (vde.vDE() != null) {
            this.Bm.setImageBitmap(vde.vDE());
            return;
        }
        Drawable EM2 = vde.EM();
        if (EM2 != null) {
            this.Bm.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (EM2 instanceof AnimatedImageDrawable) {
                ((AnimatedImageDrawable) EM2).start();
            }
            this.Bm.setImageDrawable(EM2);
        } else if (this.vDE.ki() != null && this.vDE.ki().get(0) != null) {
            Drawable Is2 = com.bytedance.sdk.openadsdk.utils.uQ.Is(vde.Eq(), this.vDE.ki().get(0).vDE());
            this.Bm.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.Bm.setImageDrawable(Is2);
        }
    }

    public void Is(int i) {
        Ayh.Is((View) this.Bm, i);
    }

    public void Is(float f, float f2) {
        this.HO = f;
        this.feP = f2;
    }

    public void Is(int i, boolean z) {
        Da da;
        if (this.nO != null && (da = this.PLq) != null) {
            if (z) {
                if (da.getVisibility() != 8) {
                    this.PLq.setVisibility(8);
                }
                if (this.nO.getVisibility() != 0) {
                    this.nO.setVisibility(0);
                    return;
                }
                return;
            }
            this.PLq.setText(OooOOO0.DxDJysLV5r(i, "s"));
            if (this.PLq.getVisibility() != 0) {
                this.PLq.setVisibility(0);
            }
        }
    }
}
