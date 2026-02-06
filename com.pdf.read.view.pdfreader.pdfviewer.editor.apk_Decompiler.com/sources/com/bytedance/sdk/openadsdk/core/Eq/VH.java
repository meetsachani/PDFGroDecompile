package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Eq;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Da.ID;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.eAq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O0OOO.C3790HISPj7KHQ7;
import oOOO0O0O.o0O0OOO.C3792Wja3o2vx62;

public class VH extends com.bytedance.sdk.openadsdk.core.Da.Is implements C3790HISPj7KHQ7, C3792Wja3o2vx62 {
    private rJU Bm;
    /* access modifiers changed from: private */
    public PAGBannerAdWrapperListener ID;
    public boolean Is = true;
    private String YWK;
    private com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU sWS;
    private long uQ;
    private ySz vZ;

    public static class Is {
        public PAGLogoView EM;
        public EM Eq;
        public FrameLayout Is;
        public EM eV;
        public eAq vDE;

        private Is() {
        }
    }

    public VH(@NonNull Context context) {
        super(context);
        this.vDE = context;
    }

    private void eV() {
        ID Is2 = vDE.Is(this.vZ.getExpectExpressWidth(), this.vZ.getExpectExpressHeight());
        if (this.vZ.getExpectExpressWidth() <= 0 || this.vZ.getExpectExpressHeight() <= 0) {
            int Eq = Ayh.Eq(this.vDE);
            this.bTR = Eq;
            this.Da = Float.valueOf(((float) Eq) / Is2.vDE).intValue();
        } else {
            this.bTR = Ayh.vDE(this.vDE, (float) this.vZ.getExpectExpressWidth());
            this.Da = Ayh.vDE(this.vDE, (float) this.vZ.getExpectExpressHeight());
        }
        int i = this.bTR;
        if (i > 0 && i > Ayh.Eq(this.vDE)) {
            float Eq2 = ((float) Ayh.Eq(this.vDE)) / ((float) this.bTR);
            this.bTR = Ayh.Eq(this.vDE);
            this.Da = Float.valueOf(((float) this.Da) * Eq2).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.bTR, this.Da);
        }
        layoutParams.width = this.bTR;
        layoutParams.height = this.Da;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        Is(Is2);
    }

    public void Is(int i, int i2) {
    }

    public void g_() {
    }

    public long getVideoProgress() {
        return this.uQ;
    }

    public void h_() {
    }

    public void i_() {
    }

    public void j_() {
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.ID = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.YWK = str;
    }

    private Is vDE(ID id) {
        Is is = new Is();
        is.Is = new FrameLayout(this.vDE);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        is.Is.setLayoutParams(layoutParams);
        is.vDE = new eAq(this.vDE);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        is.vDE.setLayoutParams(layoutParams2);
        is.Is.addView(is.vDE);
        int vDE = Ayh.vDE(this.vDE, 5.0f);
        if (id == null || id.Is != 1) {
            is.Eq = com.bytedance.sdk.openadsdk.core.widget.rJU.vDE(getContext());
        } else {
            is.Eq = com.bytedance.sdk.openadsdk.core.widget.rJU.Is(getContext());
        }
        is.Eq.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 8388613;
        layoutParams3.setMargins(vDE, vDE, vDE, vDE);
        is.Eq.setLayoutParams(layoutParams3);
        is.Is.addView(is.Eq);
        is.EM = PAGLogoView.createPAGLogoViewByMaterial(this.vDE, this.Eq);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(vDE, vDE, vDE, vDE);
        is.EM.setLayoutParams(layoutParams4);
        is.Is.addView(is.EM);
        is.eV = new EM(this.vDE);
        int vDE2 = Ayh.vDE(this.vDE, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(vDE2, vDE2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = vDE;
        layoutParams5.bottomMargin = vDE;
        is.eV.setVisibility(8);
        is.eV.setScaleType(ImageView.ScaleType.FIT_CENTER);
        is.eV.setLayoutParams(layoutParams5);
        is.Is.addView(is.eV);
        return is;
    }

    public void Is(View view, int i, Bm bm) {
        ySz ysz = this.vZ;
        if (ysz != null) {
            ysz.Is(view, i, (Eq) bm);
            com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.sWS;
            if (rju != null && (rju.getNativeVideoController() instanceof com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq)) {
                this.sWS.getNativeVideoController().sp();
            }
        }
    }

    public void Is(feP fep, ySz ysz, rJU rju) {
        setBackgroundColor(-16777216);
        this.Eq = fep;
        this.vZ = ysz;
        this.Bm = rju;
        this.rJU = "banner_ad";
        ysz.addView(this, new ViewGroup.LayoutParams(-2, -2));
        eV();
    }

    private void Is(ID id) {
        FrameLayout frameLayout;
        feP fep = this.Eq;
        if (fep != null) {
            int sLi = fep.sLi();
            Is vDE = vDE(id);
            if (vDE != null && (frameLayout = vDE.Is) != null) {
                addView(frameLayout);
                EM em = vDE.Eq;
                PAGLogoView pAGLogoView = vDE.EM;
                EM em2 = vDE.eV;
                if (em2 != null && this.Eq.uQ()) {
                    Ayh.Is((View) em2, 0);
                    vDE.Is().Is((int) Ayh.Is(uQ.Is(), 11.0f, true), (ImageView) em2, this.Eq);
                }
                com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU videoView = getVideoView();
                if (videoView instanceof com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU) {
                    this.sWS = videoView;
                    videoView.setVideoAdLoadListener(this);
                    this.sWS.setVideoAdInteractionListener(this);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Pair(em, FriendlyObstructionPurpose.CLOSE_AD));
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                    arrayList.add(new Pair(em2, friendlyObstructionPurpose));
                    this.sWS.Is((List<Pair<View, FriendlyObstructionPurpose>>) arrayList);
                    this.sWS.setAdCreativeClickListener(new rJU.Is() {
                        public void Is(View view, int i) {
                            if (VH.this.ID != null) {
                                VH.this.ID.onAdClicked();
                            }
                        }
                    });
                }
                if (pAGLogoView != null) {
                    pAGLogoView.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View view) {
                            TTWebsiteActivity.Is(VH.this.vDE, VH.this.Eq, VH.this.rJU);
                        }
                    });
                }
                if (em != null) {
                    em.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View view) {
                            VH.this.Is();
                        }
                    });
                    ySz ysz = this.vZ;
                    if (ysz != null) {
                        if (ysz.getClickListener() != null) {
                            this.vZ.getClickListener().vDE((View) em);
                        }
                        if (this.vZ.getClickCreativeListener() != null) {
                            this.vZ.getClickCreativeListener().vDE((View) em);
                        }
                    }
                }
                eAq eaq = vDE.vDE;
                feP fep2 = this.Eq;
                if (!(fep2 == null || fep2.LCB() == null || eaq == null)) {
                    int eAq = this.Eq.LCB().eAq();
                    float vZ2 = (float) this.Eq.LCB().vZ();
                    if (eAq > 0 && vZ2 > 0.0f) {
                        eaq.setRatio(((float) eAq) / vZ2);
                    } else if (sLi == 15) {
                        eaq.setRatio(0.5625f);
                    } else if (sLi == 5) {
                        eaq.setRatio(1.7777778f);
                    } else {
                        eaq.setRatio(1.0f);
                    }
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                if (!(videoView == null || eaq == null)) {
                    eaq.addView(videoView, layoutParams);
                    videoView.setTag(520093762, Boolean.TRUE);
                }
                Is(videoView, true);
                Is(this, true);
                Is((View) eaq);
            }
        }
    }

    public void Is() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.eV;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.Eq.Eq eq = this.EM;
        if (eq != null) {
            eq.Is();
        } else {
            TTDelegateActivity.Is(this.Eq, this.YWK);
        }
    }

    public void Is(long j, long j2) {
        this.uQ = j;
    }
}
