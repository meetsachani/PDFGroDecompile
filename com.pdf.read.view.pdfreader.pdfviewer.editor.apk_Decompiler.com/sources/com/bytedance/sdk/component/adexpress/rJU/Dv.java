package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Xfp;
import org.json.JSONObject;

public class Dv extends LinearLayout {
    private LinearLayout Da;
    private Xfp EM;
    /* access modifiers changed from: private */
    public ImageView Eq;
    private TextView Is;
    private int PLq;
    private int VH;
    private Is bTR;
    private JSONObject eAq;
    private TextView eV;
    private int nO;
    private TextView rJU;
    private TextView vDE;

    public interface Is {
    }

    public static class vDE implements Interpolator {
        private vDE() {
        }

        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * -2.0f) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * -4.0f) + 3.0f : (f * 2.0f) - 1.5f;
        }
    }

    public Dv(@NonNull Context context, View view, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        this.VH = i;
        this.nO = i2;
        this.PLq = i3;
        this.eAq = jSONObject;
        Is(context, view);
    }

    public LinearLayout getShakeLayout() {
        return this.Da;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.EM == null) {
                this.EM = new Xfp(getContext().getApplicationContext(), 1);
            }
            new Object() {
            };
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public void setOnShakeViewListener(Is is) {
        this.bTR = is;
    }

    public void setShakeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.eV.setVisibility(8);
            this.rJU.setVisibility(8);
            return;
        }
        this.eV.setText(str);
    }

    public void Is(Context context, View view) {
        addView(view);
        this.Da = (LinearLayout) findViewById(2097610727);
        this.Eq = (ImageView) findViewById(2097610725);
        this.Is = (TextView) findViewById(2097610724);
        this.vDE = (TextView) findViewById(2097610726);
        this.eV = (TextView) findViewById(2097610723);
        this.rJU = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.Da.setBackground(gradientDrawable);
    }

    public void Is() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", new float[]{0.0f, 1.0f});
        ofFloat.setDuration(300);
        ofFloat.start();
        postDelayed(new Runnable() {
            public void run() {
                if (Dv.this.Eq != null) {
                    final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                    rotateAnimation.setInterpolator(new vDE());
                    rotateAnimation.setDuration(1000);
                    rotateAnimation.setAnimationListener(new Animation.AnimationListener() {
                        public void onAnimationEnd(Animation animation) {
                            Dv.this.postDelayed(new Runnable() {
                                public void run() {
                                    Dv.this.Eq.startAnimation(rotateAnimation);
                                }
                            }, 250);
                        }

                        public void onAnimationRepeat(Animation animation) {
                        }

                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    Dv.this.Eq.startAnimation(rotateAnimation);
                }
            }
        }, 500);
    }
}
