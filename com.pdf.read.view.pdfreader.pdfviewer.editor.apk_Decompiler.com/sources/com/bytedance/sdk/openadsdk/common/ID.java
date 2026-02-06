package com.bytedance.sdk.openadsdk.common;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.sWS;
import com.bytedance.sdk.openadsdk.core.eV.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import java.util.concurrent.atomic.AtomicBoolean;

public class ID {
    private ImageView Da;
    final AtomicBoolean EM = new AtomicBoolean(false);
    final AtomicBoolean Eq = new AtomicBoolean(false);
    sWS Is;
    private final int PLq;
    private TextView VH;
    private final Context bTR;
    /* access modifiers changed from: private */
    public boolean eAq;
    /* access modifiers changed from: private */
    public final RelativeLayout eV;
    private rJU nO;
    private final feP rJU;
    TTAdDislikeToast vDE;

    public ID(Context context, RelativeLayout relativeLayout, feP fep) {
        this.bTR = context;
        this.eV = relativeLayout;
        this.rJU = fep;
        this.PLq = Ayh.vDE(uQ.Is(), 44.0f);
        eV();
    }

    private void bTR() {
        this.vDE.show(TTAdDislikeToast.getDislikeTip());
    }

    private void eV() {
        this.Da = (ImageView) this.eV.findViewById(YWK.fbV);
        this.VH = (TextView) this.eV.findViewById(YWK.zcA);
        ImageView imageView = (ImageView) this.eV.findViewById(YWK.mKm);
        this.nO = (rJU) this.eV.findViewById(YWK.AE);
        feP fep = this.rJU;
        if (fep != null) {
            this.VH.setText(TextUtils.isEmpty(fep.qw()) ? iEF.Is(this.bTR, "tt_web_title_default") : this.rJU.qw());
        }
        imageView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ID.this.EM();
            }
        });
    }

    private void rJU() {
        try {
            if (this.Is == null) {
                sWS sws = new sWS(this.bTR, this.rJU);
                this.Is = sws;
                sws.setDislikeSource("landing_page");
                this.Is.setCallback(new sWS.Is() {
                    public void Is(View view) {
                        ID.this.Eq.set(true);
                    }

                    public void vDE(View view) {
                        ID.this.Eq.set(false);
                    }

                    public void Is(FilterWord filterWord) {
                        if (!ID.this.EM.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                            ID.this.EM.set(true);
                        }
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.eV.getRootView().findViewById(16908290);
            frameLayout.addView(this.Is);
            if (this.vDE == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.bTR);
                this.vDE = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    public void EM() {
        if (this.EM.get()) {
            bTR();
            return;
        }
        if (this.Is == null) {
            rJU();
        }
        sWS sws = this.Is;
        if (sws != null) {
            sws.Is();
        }
    }

    public ImageView Eq() {
        return this.Da;
    }

    public void vDE() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.eV.getLayoutParams();
            if (!this.eAq && marginLayoutParams.topMargin == 0) {
                ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, -this.PLq});
                ofInt.setDuration(300);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        ID.this.eV.setLayoutParams(marginLayoutParams);
                    }
                });
                ofInt.addListener(new Animator.AnimatorListener() {
                    public void onAnimationCancel(Animator animator) {
                    }

                    public void onAnimationEnd(Animator animator) {
                        boolean unused = ID.this.eAq = false;
                    }

                    public void onAnimationRepeat(Animator animator) {
                    }

                    public void onAnimationStart(Animator animator) {
                        boolean unused = ID.this.eAq = true;
                    }
                });
                ofInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    public void Is(int i) {
        if (i == 100) {
            this.nO.setVisibility(8);
            return;
        }
        this.nO.setVisibility(0);
        this.nO.setProgress(i);
    }

    public void Is() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.eV.getLayoutParams();
            if (!this.eAq) {
                int i = marginLayoutParams.topMargin;
                int i2 = this.PLq;
                if (i == (-i2)) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{-i2, 0});
                    ofInt.setDuration(300);
                    ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                            ID.this.eV.setLayoutParams(marginLayoutParams);
                        }
                    });
                    ofInt.addListener(new Animator.AnimatorListener() {
                        public void onAnimationCancel(Animator animator) {
                        }

                        public void onAnimationEnd(Animator animator) {
                            boolean unused = ID.this.eAq = false;
                        }

                        public void onAnimationRepeat(Animator animator) {
                        }

                        public void onAnimationStart(Animator animator) {
                            boolean unused = ID.this.eAq = true;
                        }
                    });
                    ofInt.start();
                }
            }
        } catch (Throwable unused) {
        }
    }
}
