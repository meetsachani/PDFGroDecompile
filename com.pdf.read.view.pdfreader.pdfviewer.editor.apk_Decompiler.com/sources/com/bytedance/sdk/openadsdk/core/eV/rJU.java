package com.bytedance.sdk.openadsdk.core.eV;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class rJU extends FrameLayout {
    private boolean Da;
    private Drawable EM;
    private Drawable Eq;
    private int Is = 100;
    private ValueAnimator bTR;
    private Drawable eV;
    private boolean rJU;
    private int vDE;

    public rJU(Context context) {
        super(context);
    }

    private void Is() {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, 10000});
        this.bTR = ofInt;
        ofInt.setDuration(2000);
        this.bTR.setRepeatCount(-1);
        this.bTR.setInterpolator(new LinearInterpolator());
        this.bTR.setRepeatMode(1);
        this.bTR.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                rJU.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.bTR.start();
        setMax(10000);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.rJU = true;
        if (this.eV != null) {
            Is();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.rJU = false;
        ValueAnimator valueAnimator = this.bTR;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.bTR.removeAllUpdateListeners();
            this.bTR = null;
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            ValueAnimator valueAnimator = this.bTR;
            if (valueAnimator != null && !this.Da) {
                this.Da = true;
                valueAnimator.pause();
            }
        } else if (this.Da) {
            this.Da = false;
            ValueAnimator valueAnimator2 = this.bTR;
            if (valueAnimator2 != null) {
                valueAnimator2.resume();
            } else {
                Is();
            }
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.eV = drawable;
        setProgressDrawable(drawable);
        if (this.rJU && this.bTR == null) {
            Is();
        }
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(VH.Is(this, layoutParams));
    }

    public void setMax(int i) {
        this.Is = i;
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
    }

    public void setProgress(int i) {
        this.vDE = i;
        Drawable drawable = this.Eq;
        if (drawable != null) {
            drawable.setLevel((int) ((((float) i) * 10000.0f) / ((float) this.Is)));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.EM = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.EM;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                Drawable drawable3 = ((LayerDrawable) this.EM).getDrawable(i);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.Eq = drawable3;
                }
            }
        }
        Drawable drawable4 = this.EM;
        if (drawable4 instanceof RotateDrawable) {
            this.Eq = drawable4;
        }
    }

    public rJU(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
