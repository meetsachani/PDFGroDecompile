package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class EM extends Eq {
    private int Da = -1;
    protected AdSlot EM;
    protected feP Eq;
    protected final Context Is;
    /* access modifiers changed from: private */
    public boolean VH = false;
    protected boolean bTR = false;
    protected PAGBannerAdWrapperListener eV;
    protected String rJU = "banner_ad";
    protected ySz vDE;

    public EM(@NonNull Context context, feP fep, AdSlot adSlot, boolean z) {
        super(context);
        if (!(fep == null || fep.Lv() == 2)) {
            fep.Bm(1);
        }
        this.bTR = z;
        this.Is = context;
        this.Eq = fep;
        this.EM = adSlot;
        Eq();
        AdSlot adSlot2 = this.EM;
        if (adSlot2 != null) {
            Is(adSlot2.getExpressViewAcceptedWidth(), this.EM.getExpressViewAcceptedHeight());
        }
    }

    public void EM() {
        if (this.vDE != null) {
            VH.vDE().rJU(this.vDE.getClosedListenerKey());
            removeView(this.vDE);
            this.vDE.eAq();
            this.vDE = null;
        }
        VH.vDE().iEF();
    }

    public void Eq() {
        AnonymousClass1 r0 = new ySz(this.Is, this.Eq, this.EM, this.rJU) {
            public eV.Is Eq(int i) {
                return EM.this.Is(super.Eq(i));
            }
        };
        this.vDE = r0;
        addView(r0, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.eV;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public void eV() {
        ySz ysz = this.vDE;
        if (ysz != null) {
            ysz.Dv();
        }
    }

    public ySz getCurView() {
        return this.vDE;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.vDE == null) {
            Eq();
        }
        com.bytedance.sdk.openadsdk.utils.EM.Is((ViewGroup) this, this.Eq);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setCurrentIndex(int i) {
        this.Da = i;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.eV = pAGBannerAdWrapperListener;
        ySz ysz = this.vDE;
        if (ysz != null) {
            ysz.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.eV() {
                public void Is() {
                    EM.this.eV.onAdClicked();
                }
            });
            this.vDE.setExpressInteractionListener(new PAGExpressAdWrapperListener() {
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener;
                    feP fep = EM.this.Eq;
                    if (fep != null && fep.jEv() && (pAGBannerAdWrapperListener = EM.this.eV) != null) {
                        pAGBannerAdWrapperListener.onAdClicked();
                    }
                }

                public void onAdDismissed() {
                }

                public void onAdShow(View view, int i) {
                }

                public void onRenderFail(View view, String str, int i) {
                    EM em = EM.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener = em.eV;
                    if (pAGBannerAdWrapperListener != null) {
                        pAGBannerAdWrapperListener.onRenderFail(em, str, i);
                    }
                }

                public void onRenderSuccess(View view, float f, float f2) {
                    ySz ysz = EM.this.vDE;
                    if (ysz != null) {
                        ysz.setSoundMute(true);
                    }
                    ySz ysz2 = EM.this.vDE;
                    if (ysz2 != null && !com.bytedance.sdk.openadsdk.core.nO.EM.Is(ysz2.getDynamicShowType())) {
                        EM.this.Is(f, f2);
                    }
                    if (EM.this.VH) {
                        EM.this.vDE.ID();
                    }
                    EM em = EM.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener = em.eV;
                    if (pAGBannerAdWrapperListener != null) {
                        pAGBannerAdWrapperListener.onRenderSuccess(em, f, f2);
                    }
                }
            });
        }
    }

    public void setIsShow(boolean z) {
        this.VH = z;
    }

    public eV.Is Is(eV.Is is) {
        int i;
        if (this.bTR && (i = this.Da) >= 0) {
            is.vDE = i;
        }
        return is;
    }

    public void Is(float f, float f2) {
        int vDE2 = Ayh.vDE(this.Is, f);
        int vDE3 = Ayh.vDE(this.Is, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(vDE2, vDE3);
        }
        layoutParams.width = vDE2;
        layoutParams.height = vDE3;
        setLayoutParams(layoutParams);
    }
}
