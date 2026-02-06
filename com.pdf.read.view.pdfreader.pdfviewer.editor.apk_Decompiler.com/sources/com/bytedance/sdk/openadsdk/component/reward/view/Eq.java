package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Bm.Da;
import com.bytedance.sdk.openadsdk.Bm.EM;
import com.bytedance.sdk.openadsdk.Bm.VH;
import com.bytedance.sdk.openadsdk.Bm.bTR;
import com.bytedance.sdk.openadsdk.Bm.rJU;
import com.bytedance.sdk.openadsdk.Bm.vDE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.Da.Is;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.List;

public class Eq extends Is {
    private int Bm;
    private FrameLayout Dv;
    private View ID;
    private float Is;
    private int YWK = 1;
    private int sWS;
    private View uQ;
    private boolean vZ;
    private eV ySz;

    public Eq(@NonNull Context context, String str) {
        super(context, str);
        this.vDE = context;
    }

    private void Da() {
        EM em = new EM(this.vDE);
        this.uQ = em;
        vDE((View) em);
        EM();
    }

    private void PLq() {
        com.bytedance.sdk.openadsdk.Bm.eV eVVar = new com.bytedance.sdk.openadsdk.Bm.eV(this.vDE);
        this.uQ = eVVar;
        vDE((View) eVVar);
        this.Dv = (FrameLayout) this.uQ.findViewById(YWK.Zs);
        ImageView imageView = (ImageView) this.uQ.findViewById(YWK.ob);
        TextView textView = (TextView) this.uQ.findViewById(YWK.eC);
        View findViewById = this.uQ.findViewById(520093739);
        Is(this.Dv, imageView);
        textView.setText(getDescription());
        Eq((View) this.Dv);
        Eq((View) imageView);
        Eq((View) textView);
        if (findViewById instanceof PAGLogoView) {
            ((PAGLogoView) findViewById).initData(this.Eq);
        }
        findViewById.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.Is(Eq.this.vDE, Eq.this.Eq, Eq.this.rJU);
                } catch (Throwable th) {
                    ySz.Eq("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void VH() {
        rJU rju = new rJU(this.vDE);
        this.uQ = rju;
        vDE((View) rju);
        EM();
        rJU();
    }

    private void bTR() {
        vDE vde = new vDE(this.vDE);
        this.uQ = vde;
        vDE((View) vde);
        EM();
        rJU();
    }

    private void eAq() {
        bTR btr = new bTR(this.vDE);
        this.uQ = btr;
        vDE((View) btr);
        EM();
    }

    private float getHeightDp() {
        return (float) Ayh.Eq(this.vDE, (float) Ayh.PLq(this.vDE));
    }

    private float getWidthDp() {
        return (float) Ayh.Eq(this.vDE, (float) Ayh.eAq(this.vDE));
    }

    private void nO() {
        Da da = new Da(this.vDE);
        this.uQ = da;
        vDE((View) da);
        EM();
    }

    private void vZ() {
        VH vh = new VH(this.vDE);
        this.uQ = vh;
        vDE((View) vh);
        EM();
        rJU();
    }

    public void Is(View view, int i, Bm bm) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.Dv;
    }

    public void setDownloadListener(eV eVVar) {
        this.ySz = eVVar;
    }

    public void setIsMute(boolean z) {
        this.vZ = z;
        View view = this.ID;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU)) {
            ((com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU) view).Is(z, "interactionStyle");
        }
    }

    private void EM() {
        this.Dv = (FrameLayout) this.uQ.findViewById(YWK.Zs);
        ImageView imageView = (ImageView) this.uQ.findViewById(YWK.rQ);
        uQ uQVar = (uQ) this.uQ.findViewById(YWK.uiI);
        TextView textView = (TextView) this.uQ.findViewById(YWK.YOp);
        TextView textView2 = (TextView) this.uQ.findViewById(YWK.CM);
        View findViewById = this.uQ.findViewById(520093739);
        if (!TextUtils.isEmpty(this.Eq.tXw())) {
            textView2.setText(this.Eq.tXw());
        }
        Is(this.Dv, imageView);
        if (this.Eq.Kc() != null && !TextUtils.isEmpty(this.Eq.Kc().Is())) {
            com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.Eq.Kc().Is(), this.Eq.Kc().vDE(), this.Eq.Kc().Eq(), uQVar, this.Eq);
        }
        textView.setText(getTitle());
        Eq((View) this.Dv);
        Eq((View) imageView);
        Eq((View) uQVar);
        Eq((View) textView);
        Eq((View) textView2);
        if (findViewById instanceof PAGLogoView) {
            ((PAGLogoView) findViewById).initData(this.Eq);
        }
        findViewById.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.Is(Eq.this.vDE, Eq.this.Eq, Eq.this.rJU);
                } catch (Throwable th) {
                    ySz.Eq("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void Eq() {
        com.bytedance.sdk.openadsdk.Bm.Is is = new com.bytedance.sdk.openadsdk.Bm.Is(this.vDE);
        this.uQ = is;
        vDE((View) is);
        EM();
        rJU();
    }

    private void eV() {
        com.bytedance.sdk.openadsdk.Bm.Eq eq = new com.bytedance.sdk.openadsdk.Bm.Eq(this.vDE);
        this.uQ = eq;
        vDE((View) eq);
        EM();
        rJU();
    }

    private void rJU() {
        TextView textView = (TextView) this.uQ.findViewById(YWK.qd);
        if (textView != null) {
            textView.setText(getDescription());
            Eq((View) textView);
        }
    }

    private void vDE() {
        this.bTR = Ayh.vDE(this.vDE, (float) this.Bm);
        this.Da = Ayh.vDE(this.vDE, (float) this.sWS);
        int i = (int) (this.Is * 1000.0f);
        if (this.YWK == 1) {
            if (i == 666) {
                eV();
            } else if (i == 1000) {
                Eq();
            } else if (i == 1500) {
                PLq();
            } else if (i != 1777) {
                Is(0.562f);
                eAq();
            } else {
                vZ();
            }
        } else if (i == 562) {
            VH();
        } else if (i == 666) {
            bTR();
        } else if (i == 1000) {
            Eq();
        } else if (i != 1500) {
            Is(1.777f);
            nO();
        } else {
            Da();
        }
    }

    public void Is(feP fep, float f, int i, int i2, int i3) {
        this.Is = f;
        this.YWK = i;
        this.Eq = fep;
        this.rJU = "fullscreen_interstitial_ad";
        this.Bm = i2;
        this.sWS = i3;
        Is(this.VH);
        vDE();
    }

    private void Eq(View view) {
        if (view != null) {
            com.bytedance.sdk.openadsdk.core.vDE.Is is = this.ySz;
            if (is == null) {
                Context context = this.vDE;
                feP fep = this.Eq;
                String str = this.rJU;
                is = new com.bytedance.sdk.openadsdk.core.vDE.Is(context, fep, str, sp.Is(str));
                is.Is(Is(this.Eq, this.vDE));
            }
            view.setOnTouchListener(is);
            view.setOnClickListener(is);
        }
    }

    private void Is(FrameLayout frameLayout, ImageView imageView) {
        feP fep = this.Eq;
        if (fep != null) {
            boolean eV = feP.eV(fep);
            if (this.Eq.Zs() == null || !eV) {
                Is(imageView);
                Ayh.Is((View) imageView, 0);
                Ayh.Is((View) frameLayout, 8);
                return;
            }
            Ayh.Is((View) imageView, 8);
            Ayh.Is((View) frameLayout, 0);
        }
    }

    private void vDE(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void Is(ImageView imageView) {
        List<com.bytedance.sdk.openadsdk.core.model.YWK> ki;
        com.bytedance.sdk.openadsdk.core.model.YWK ywk;
        feP fep = this.Eq;
        if (fep != null && (ki = fep.ki()) != null && ki.size() > 0 && (ywk = ki.get(0)) != null) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(ywk).Eq(1).Is(com.bytedance.sdk.openadsdk.VH.Eq.Is(this.Eq, ywk.Is(), imageView));
        }
    }

    private com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU Is(feP fep, Context context) {
        if (fep != null && fep.tm() == 4) {
            return new com.bytedance.sdk.openadsdk.Dv.Is.Is.EM(context, this.rJU);
        }
        return null;
    }

    private void Is(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        int i3;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.YWK == 2) {
            f2 = Math.max(heightDp, widthDp);
            f3 = Math.min(heightDp, widthDp);
        } else {
            f2 = Math.min(heightDp, widthDp);
            f3 = Math.max(heightDp, widthDp);
        }
        if (this.YWK != 2 && Ayh.Eq((Activity) this.vDE)) {
            f3 -= (float) Ayh.Eq(this.vDE, Ayh.Is());
        }
        int i4 = 20;
        if (this.YWK != 2) {
            if (!(f == 0.0f || f == 100.0f)) {
                i = (int) Math.max((f3 - (((f2 - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                i3 = 20;
                i2 = 20;
                i4 = i;
                ((Activity) this.vDE).getWindow().getDecorView().setPadding(Ayh.vDE(this.vDE, (float) i3), Ayh.vDE(this.vDE, (float) i4), Ayh.vDE(this.vDE, (float) i2), Ayh.vDE(this.vDE, (float) i));
            }
        } else if (!(f == 0.0f || f == 100.0f)) {
            i3 = (int) Math.max((f2 - (((f3 - 20.0f) - 20.0f) * f)) / 2.0f, 0.0f);
            i2 = i3;
            i = 20;
            ((Activity) this.vDE).getWindow().getDecorView().setPadding(Ayh.vDE(this.vDE, (float) i3), Ayh.vDE(this.vDE, (float) i4), Ayh.vDE(this.vDE, (float) i2), Ayh.vDE(this.vDE, (float) i));
        }
        i4 = 0;
        i = 0;
        i3 = 0;
        i2 = 0;
        ((Activity) this.vDE).getWindow().getDecorView().setPadding(Ayh.vDE(this.vDE, (float) i3), Ayh.vDE(this.vDE, (float) i4), Ayh.vDE(this.vDE, (float) i2), Ayh.vDE(this.vDE, (float) i));
    }
}
