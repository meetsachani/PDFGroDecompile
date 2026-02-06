package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.eV.PLq;
import com.bytedance.sdk.component.utils.iEF;

public class Xfp extends FrameLayout {
    private static final int VH = ((PLq.vDE("", 0.0f, true)[1] / 2) + 1);
    private static final int nO = ((PLq.vDE("", 0.0f, true)[1] / 2) + 3);
    private float Da;
    private float EM;
    private float Eq;
    LinearLayout Is = new LinearLayout(getContext());
    private double bTR;
    private Drawable eV;
    private Drawable rJU;
    LinearLayout vDE = new LinearLayout(getContext());

    public Xfp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Is.setOrientation(0);
        this.Is.setGravity(8388611);
        this.vDE.setOrientation(0);
        this.vDE.setGravity(8388611);
        this.eV = iEF.Eq(context, "tt_star_thick");
        this.rJU = iEF.Eq(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.Eq, (int) this.EM));
        imageView.setPadding(1, VH, 1, nO);
        return imageView;
    }

    public void Is(double d, int i, int i2, int i3) {
        float f = (float) i2;
        this.Eq = (float) ((int) bTR.Eq(getContext(), f));
        this.EM = (float) ((int) bTR.Eq(getContext(), f));
        this.bTR = d;
        this.Da = (float) i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.vDE.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.Is.addView(starImageView2);
        }
        addView(this.Is);
        addView(this.vDE);
        requestLayout();
    }

    public Drawable getStarEmptyDrawable() {
        return this.eV;
    }

    public Drawable getStarFillDrawable() {
        return this.rJU;
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Is.measure(i, i2);
        double d = this.bTR;
        float f = this.Eq;
        this.vDE.measure(View.MeasureSpec.makeMeasureSpec((int) (((d - ((double) ((int) d))) * ((double) (f - 2.0f))) + ((double) ((((float) ((int) d)) * f) + 1.0f))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.Is.getMeasuredHeight(), 1073741824));
        if (this.Da > 0.0f) {
            LinearLayout linearLayout = this.Is;
            linearLayout.setPadding(0, ((int) (((float) linearLayout.getMeasuredHeight()) - this.Da)) / 2, 0, 0);
            this.vDE.setPadding(0, ((int) (((float) this.Is.getMeasuredHeight()) - this.Da)) / 2, 0, 0);
        }
    }
}
