package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Is.Is.vDE;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Da.Dv;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.multipro.vDE.Is;

public class Eq extends EM {
    /* access modifiers changed from: private */
    public vDE Da;
    private int VH = 1;
    /* access modifiers changed from: private */
    public int nO = -1;

    public Eq(@NonNull Context context, feP fep, AdSlot adSlot, boolean z) {
        super(context, fep, adSlot, z);
    }

    public void EM() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq videoController;
        ySz ysz = this.vDE;
        if ((ysz instanceof Dv) && (videoController = ((Dv) ysz).getVideoController()) != null) {
            this.VH = videoController.Vf();
        }
        super.EM();
    }

    public void Eq() {
        AnonymousClass1 r0 = new Dv(this.Is, this.Eq, this.EM, this.rJU, this.bTR) {
            public eV.Is Eq(int i) {
                return Eq.this.Is(super.Eq(i));
            }
        };
        this.vDE = r0;
        com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq videoController = r0.getVideoController();
        if (videoController != null) {
            videoController.EM(this.VH);
        }
        addView(this.vDE, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.eV;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        ySz ysz = this.vDE;
        if (ysz != null) {
            ((Dv) ysz).setVideoAdListener(new com.bytedance.sdk.openadsdk.Is.vDE.Eq() {
                public void Eq(PAGNativeAd pAGNativeAd) {
                    if (Eq.this.Da != null) {
                        Eq.this.Da.Is();
                    }
                }

                public void Is(int i, int i2) {
                }

                public void vDE(PAGNativeAd pAGNativeAd) {
                }

                public void Is(PAGNativeAd pAGNativeAd) {
                    if (Eq.this.nO == 3) {
                        Eq eq = Eq.this;
                        eq.Is(eq.Da);
                    } else if (Eq.this.nO == 2) {
                        Eq.this.Is();
                    }
                }
            });
        }
    }

    public Is getVideoModel() {
        ySz ysz = this.vDE;
        if (ysz != null) {
            return ((Dv) ysz).getVideoModel();
        }
        return null;
    }

    public void Is(vDE vde) {
        ySz ysz = this.vDE;
        if (ysz != null) {
            ((Dv) ysz).YWK();
            this.Da = vde;
            this.nO = 3;
        }
    }

    public void vDE() {
        ySz ysz = this.vDE;
        if (ysz != null) {
            ((Dv) ysz).uQ();
        }
    }

    public void Is() {
        ySz ysz = this.vDE;
        if (ysz != null) {
            ((Dv) ysz).sWS();
            this.nO = 2;
        }
    }
}
