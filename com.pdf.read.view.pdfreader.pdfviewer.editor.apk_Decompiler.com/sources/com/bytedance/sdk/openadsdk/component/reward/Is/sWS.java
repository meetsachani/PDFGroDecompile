package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.Da;
import com.bytedance.sdk.openadsdk.core.widget.bTR;

public class sWS {
    private final int EM;
    private final Context Eq;
    Da Is;
    private AnimatorSet bTR;
    private final Is eV;
    private bTR rJU;
    private final feP vDE;

    public sWS(Is is) {
        this.Eq = is.oGK;
        this.vDE = is.vDE;
        this.EM = is.SFV;
        this.eV = is;
    }

    public View EM() {
        return this.rJU;
    }

    public void Eq() {
        AnimatorSet animatorSet = this.bTR;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void Is() {
        try {
            if (!SSI.Eq(this.vDE)) {
                bTR btr = new bTR(this.Eq);
                this.rJU = btr;
                this.Is = btr.getLoadingProgressBar();
                com.bytedance.sdk.openadsdk.core.eV.Da downloadButton = this.rJU.getDownloadButton();
                if (downloadButton != null) {
                    downloadButton.setOnClickListener(this.eV.zN.eV());
                }
                this.rJU.Is(this.vDE, this.EM);
            }
        } catch (Throwable unused) {
        }
    }

    public void vDE() {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{1, 80});
        ofInt.setDuration(2000);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Da da = sWS.this.Is;
                if (da != null) {
                    da.setProgress(intValue);
                }
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(new int[]{81, 99});
        ofInt2.setDuration(3000);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Da da = sWS.this.Is;
                if (da != null) {
                    da.setProgress(intValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.bTR = animatorSet;
        animatorSet.play(ofInt).before(ofInt2);
        this.bTR.start();
    }
}
