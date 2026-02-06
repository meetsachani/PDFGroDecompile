package com.bytedance.sdk.openadsdk.component.VH;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.Da.EM;
import com.bytedance.sdk.openadsdk.core.Da.eV;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.Eq;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class eV extends Eq {
    Is vZ;

    public interface Is {
        void Is(View view, int i);
    }

    public eV(Context context, feP fep) {
        super(context);
        Is(context, fep);
    }

    private void Is(Context context, feP fep) {
        com.bytedance.sdk.openadsdk.core.Da.eV eVVar = new com.bytedance.sdk.openadsdk.core.Da.eV(context);
        EM.Is().Eq(eVVar);
        eVVar.Is(fep, new eV.vDE() {
            public void Is(int i, int i2) {
            }

            public void k_() {
            }

            public View vDE() {
                return eV.this;
            }

            public View Is() {
                bTR btr = eV.this.Da;
                if (btr != null) {
                    return btr.getTopDislike();
                }
                return null;
            }

            public void Is(View view, int i) {
                Is is = eV.this.vZ;
                if (is != null) {
                    is.Is(view, i);
                }
            }
        }, "open_ad");
        addView(eVVar, new ViewGroup.LayoutParams(-1, -1));
        eVVar.ySz();
        int vDE = Ayh.vDE(context, 9.0f);
        int vDE2 = Ayh.vDE(context, 10.0f);
        this.EM = PAGLogoView.createPAGLogoViewByMaterial(context, fep);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, Ayh.vDE(context, 14.0f));
        layoutParams.leftMargin = vDE2;
        layoutParams.bottomMargin = vDE2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.EM, layoutParams);
        Eq eq = new Eq(context);
        this.eAq = eq;
        eq.setPadding(vDE, 0, vDE, 0);
        this.eAq.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 32.0f), Ayh.vDE(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, vDE2, vDE2);
        addView(this.eAq, layoutParams2);
        bTR btr = this.Da;
        if (btr != null) {
            addView(btr);
        }
    }

    public com.bytedance.sdk.openadsdk.core.eV.EM getAdIconView() {
        return null;
    }

    public Da getAdTitleTextView() {
        return null;
    }

    public YWK getScoreBar() {
        return null;
    }

    public View getUserInfo() {
        return null;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.vZ = null;
    }

    public void setRenderListener(Is is) {
        this.vZ = is;
    }
}
