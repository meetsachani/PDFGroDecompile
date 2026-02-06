package com.bytedance.sdk.openadsdk.Is.vDE.Is;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Is.vDE.Da;
import com.bytedance.sdk.openadsdk.Is.vDE.vDE;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.Da.Dv;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.EM;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class Eq extends Da {
    protected final Context Da;
    protected String PLq = "embeded_ad";
    protected AdSlot VH;
    /* access modifiers changed from: private */
    public boolean eAq = false;
    protected ySz nO;

    public Eq(@NonNull Context context, feP fep, AdSlot adSlot) {
        super(context, fep, 5, true);
        this.vDE.Bm(1);
        this.EM.Is(this);
        this.Da = context;
        this.VH = adSlot;
        Is();
        vDE();
    }

    private void vDE() {
        ySz ysz = this.nO;
        if (ysz != null) {
            ysz.setBackupListener(new com.bytedance.sdk.component.adexpress.vDE.Eq() {
                public boolean Is(ViewGroup viewGroup, int i) {
                    Is is = new Is(Eq.this.nO.getContext());
                    is.setExtraFuncationHelper(Eq.this.EM);
                    is.Is(Eq.this.nO);
                    return true;
                }
            });
        }
    }

    public ySz EM() {
        return this.nO;
    }

    public void Eq() {
        ySz ysz = this.nO;
        if (ysz != null) {
            ysz.setExpressInteractionListener(new PAGExpressAdWrapperListener() {
                public void onAdClicked() {
                }

                public void onAdDismissed() {
                }

                public void onAdShow(View view, int i) {
                }

                public void onRenderFail(View view, String str, int i) {
                }

                public void onRenderSuccess(View view, float f, float f2) {
                    if (Eq.this.nO.feP()) {
                        Eq eq = Eq.this;
                        Context context = eq.Da;
                        feP vDE = eq.vDE;
                        Eq eq2 = Eq.this;
                        vDE vde = new vDE(context, vDE, 5, eq2.VH, eq2.EM, Eq.this.Is);
                        Eq eq3 = Eq.this;
                        if (eq3 instanceof vDE) {
                            vde.Is(((Dv) eq3.EM()).getVideoAdListener());
                        }
                        Eq.this.EM.Is((Is) Eq.this.nO.getClickCreativeListener());
                        PAGMediaView VH = Eq.this.EM.VH();
                        if (VH == null) {
                            VH = new PAGMediaView(Eq.this.Da);
                        }
                        Eq.this.nO.addView(VH);
                        return;
                    }
                    Eq.this.Is(f, f2);
                    if (Eq.this.eAq) {
                        Eq.this.nO.ID();
                    }
                }
            });
        }
    }

    public void eV() {
        ySz ysz = this.nO;
        if (ysz != null) {
            ysz.Dv();
        }
    }

    public void Is() {
        this.nO = new ySz(this.Da, this.vDE, this.VH, this.PLq);
        Eq();
    }

    /* access modifiers changed from: private */
    public void Is(float f, float f2) {
        ySz ysz = this.nO;
        if (ysz == null || !EM.Is(ysz.getDynamicShowType())) {
            int vDE = Ayh.vDE(this.Da, f);
            int vDE2 = Ayh.vDE(this.Da, f2);
            ViewGroup.LayoutParams layoutParams = this.nO.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(vDE, vDE2);
            } else {
                layoutParams.width = vDE;
                layoutParams.height = vDE2;
            }
            this.nO.setLayoutParams(layoutParams);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.nO.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams2.width = -1;
            layoutParams2.height = -1;
        }
        this.nO.setLayoutParams(layoutParams2);
    }

    public void Is(boolean z) {
        this.eAq = z;
    }
}
