package com.bytedance.adsdk.ugeno.VH.eV;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.bTR.Da;

public class Is extends FrameLayout {
    private EM Da;
    private float EM;
    private double Eq;
    private float Is;
    private Context bTR;
    private LinearLayout eV;
    private LinearLayout rJU;
    private float vDE;

    public Is(Context context) {
        super(context);
        this.bTR = context;
        this.eV = new LinearLayout(context);
        this.rJU = new LinearLayout(context);
        this.eV.setOrientation(0);
        this.eV.setGravity(8388611);
        this.rJU.setOrientation(0);
        this.rJU.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.Is, (int) this.vDE);
        float f = this.EM;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void Is(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.eV.removeAllViews();
        this.rJU.removeAllViews();
        this.Is = (float) ((int) Da.Is(this.bTR, f));
        this.vDE = (float) ((int) Da.Is(this.bTR, f));
        this.Eq = d;
        this.EM = (float) i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(com.bytedance.adsdk.ugeno.bTR.EM.vDE(this.bTR, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.rJU.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(com.bytedance.adsdk.ugeno.bTR.EM.vDE(this.bTR, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.eV.addView(starImageView2);
        }
        addView(this.eV);
        addView(this.rJU);
        requestLayout();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM em = this.Da;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EM em = this.Da;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.Da;
        if (em != null) {
            em.Is(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    public void onMeasure(int i, int i2) {
        EM em = this.Da;
        if (em != null) {
            em.Is(i, i2);
        }
        super.onMeasure(i, i2);
        this.eV.measure(i, i2);
        double floor = Math.floor(this.Eq);
        float f = this.EM;
        float f2 = this.Is;
        this.rJU.measure(View.MeasureSpec.makeMeasureSpec((int) (((this.Eq - floor) * ((double) f2)) + (((double) (f + f + f2)) * floor) + ((double) f)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.eV.getMeasuredHeight(), 1073741824));
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.Da;
        if (em != null) {
            em.vDE(i, i2, i3, i4);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void Is(EM em) {
        this.Da = em;
    }
}
