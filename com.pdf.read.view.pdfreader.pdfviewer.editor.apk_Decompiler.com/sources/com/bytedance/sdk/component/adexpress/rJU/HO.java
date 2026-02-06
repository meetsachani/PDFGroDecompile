package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.Eq.Is;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class HO extends RelativeLayout {
    private AnimatorSet Da = new AnimatorSet();
    private TextView EM;
    /* access modifiers changed from: private */
    public ImageView Eq;
    private ImageView Is;
    private int PLq = 100;
    private AnimatorSet VH = new AnimatorSet();
    private AnimatorSet bTR = new AnimatorSet();
    private TextView eV;
    private String nO;
    /* access modifiers changed from: private */
    public AnimatorSet rJU = new AnimatorSet();
    private ImageView vDE;

    public HO(Context context) {
        super(context);
        Is(context);
    }

    public void Eq() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Is, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Is, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.Is, "translationY", new float[]{0.0f, bTR.Is(getContext(), (float) (-this.PLq))});
        ofFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, (int) bTR.Is(getContext(), (float) this.PLq)});
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (HO.this.Eq != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) HO.this.Eq.getLayoutParams();
                    layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    HO.this.Eq.setLayoutParams(layoutParams);
                }
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Eq, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Eq, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.vDE, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.vDE, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.vDE, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.vDE, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.vDE, "translationY", new float[]{0.0f, bTR.Is(getContext(), (float) (-this.PLq))});
        ofFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.bTR.setDuration(50);
        this.VH.setDuration(1500);
        this.Da.setDuration(50);
        this.bTR.playTogether(new Animator[]{ofFloat2, ofFloat7, ofFloat5});
        this.Da.playTogether(new Animator[]{ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4});
        this.VH.playTogether(new Animator[]{ofFloat3, ofInt, ofFloat10});
        this.rJU.playSequentially(new Animator[]{this.Da, this.VH, this.bTR});
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.rJU;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vDE();
    }

    public void setGuideText(String str) {
        TextView textView = this.EM;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.eV == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.eV.setText("");
        } else {
            this.eV.setText(str);
        }
    }

    public void Is(Context context) {
        if (context == null) {
            context = EM.Is();
        }
        if (CampaignEx.CLICKMODE_ON.equals(this.nO)) {
            addView(Is.rJU(context));
            this.PLq = (int) (((double) this.PLq) * 1.25d);
        } else {
            addView(Is.eV(context));
        }
        this.Is = (ImageView) findViewById(2097610734);
        this.vDE = (ImageView) findViewById(2097610735);
        this.EM = (TextView) findViewById(2097610730);
        this.Eq = (ImageView) findViewById(2097610733);
        this.eV = (TextView) findViewById(2097610731);
    }

    public void vDE() {
        try {
            AnimatorSet animatorSet = this.rJU;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.Da;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.bTR;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.VH;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public HO(Context context, String str) {
        super(context);
        setClipChildren(false);
        this.nO = str;
        Is(context);
    }

    public void Is() {
        Eq();
        this.rJU.start();
        this.rJU.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                HO.this.postDelayed(new Runnable() {
                    public void run() {
                        HO.this.rJU.start();
                    }
                }, 200);
            }
        });
    }
}
