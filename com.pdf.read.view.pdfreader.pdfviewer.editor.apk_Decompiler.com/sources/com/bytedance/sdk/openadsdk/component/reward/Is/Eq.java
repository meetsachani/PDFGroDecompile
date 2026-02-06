package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.activity.eV;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.sWS;
import com.bytedance.sdk.openadsdk.component.reward.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class Eq {
    private TTAdDislikeToast Eq;
    /* access modifiers changed from: private */
    public final Is Is;
    /* access modifiers changed from: private */
    public sWS vDE;

    public Eq(Is is) {
        this.Is = is;
    }

    /* access modifiers changed from: private */
    public void Eq() {
        TTAdDislikeToast tTAdDislikeToast = this.Eq;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void Is(vDE vde) {
        Da da;
        if (!this.Is.Vf.isFinishing()) {
            if (this.Is.eAq.get() || ((da = this.Is.Pal) != null && da.Vf().iEF())) {
                if (this.Eq == null) {
                    this.Eq = new TTAdDislikeToast(this.Is.Vf);
                    ((FrameLayout) this.Is.Vf.findViewById(16908290)).addView(this.Eq);
                }
                this.Eq.show(TTAdDislikeToast.getDislikeTip());
                this.Is.eAq.set(true);
                return;
            }
            if (this.vDE == null) {
                try {
                    vDE(vde);
                } catch (Throwable th) {
                    ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
                }
            }
            sWS sws = this.vDE;
            if (sws != null) {
                sws.Is();
            }
        }
    }

    public void vDE() {
        TTAdDislikeToast tTAdDislikeToast = this.Eq;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    private void vDE(final vDE vde) {
        if (this.vDE == null) {
            Is is = this.Is;
            sWS sws = new sWS((Context) is.Vf, is.vDE);
            this.vDE = sws;
            sws.setCallback(new sWS.Is() {
                public void Is(View view) {
                    Eq.this.Is.PLq.set(true);
                    String str = "landing_page";
                    if (!ID.vDE(Eq.this.Is.vDE) && !ID.EM(Eq.this.Is.vDE) && !ID.eV(Eq.this.Is.vDE)) {
                        if (!Eq.this.Is.nO.get()) {
                            str = "video_player";
                        } else if (SSI.vDE(Eq.this.Is.vDE)) {
                            str = "playable";
                        } else if (!Eq.this.Is.vDE.uiI()) {
                            str = CampaignEx.JSON_NATIVE_VIDEO_ENDCARD;
                        }
                    }
                    Eq.this.vDE.setDislikeSource(str);
                    if (!Eq.this.Is.iEF.eV) {
                        vde.YWK();
                        if (Eq.this.Is.iEF.rJU()) {
                            Eq.this.Is.iEF.feP();
                        }
                        if ((Eq.this.Is.Pal instanceof eV) && !Eq.this.Is.Pal.Ayh()) {
                            Eq.this.Is.Pal.Vf().vDE(Eq.this.Is.Pal, 2);
                        }
                        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(Eq.this.Is.vDE, 8);
                        Eq.this.Is.DaZ.Bm();
                    } else if (Eq.this.Is.SSI != null) {
                        Eq.this.Is.SSI.Is(8, false);
                    }
                }

                public void vDE(View view) {
                    Eq.this.Is.PLq.set(false);
                    if (!Eq.this.Is.iEF.eV) {
                        Eq.this.Is.iEF.Is(vde);
                        if (Eq.this.Is.iEF.VH()) {
                            Eq.this.Is.iEF.ySz();
                        }
                        if ((Eq.this.Is.Pal instanceof eV) && !Eq.this.Is.Pal.Ayh()) {
                            Eq.this.Is.Pal.Vf().vDE(Eq.this.Is.Pal, 1);
                        }
                        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(Eq.this.Is.vDE, 4);
                        Eq.this.Is.DaZ.eV(0);
                    } else if (Eq.this.Is.SSI != null) {
                        Eq.this.Is.SSI.Is(0, true);
                    }
                }

                public void Is(FilterWord filterWord) {
                    if (!Eq.this.Is.eAq.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                        Eq.this.Is.eAq.set(true);
                        if (Eq.this.Is.Pal != null) {
                            Eq.this.Is.Pal.Vf().vDE(true);
                        }
                        Eq.this.Eq();
                    }
                }
            });
            ((FrameLayout) this.Is.Vf.findViewById(16908290)).addView(this.vDE);
        }
        if (this.Eq == null) {
            this.Eq = new TTAdDislikeToast(this.Is.Vf);
            ((FrameLayout) this.Is.Vf.findViewById(16908290)).addView(this.Eq);
        }
    }

    public void Is() {
        TTAdDislikeToast tTAdDislikeToast = this.Eq;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}
