package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Eq.Is;

public class Da extends HO {
    private ImageView EM;
    private ImageView Eq;
    private TextView Is;
    private int eV;
    private AnimatorSet rJU = new AnimatorSet();
    private ImageView vDE;

    public Da(Context context) {
        super(context);
        vDE(context);
    }

    private void EM() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "alphaColor", new int[]{0, 60});
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(2000);
        ofInt.setRepeatCount(-1);
        ofInt.start();
    }

    private void vDE(Context context) {
        addView(Is.vDE(context));
        this.vDE = (ImageView) findViewById(2097610751);
        this.Eq = (ImageView) findViewById(2097610750);
        this.EM = (ImageView) findViewById(2097610749);
        this.Is = (TextView) findViewById(2097610748);
    }

    public void Is(Context context) {
    }

    public float getAlphaColor() {
        return (float) this.eV;
    }

    public void setAlphaColor(int i) {
        if (i >= 0 && i <= 60) {
            int i2 = i + 195;
            ImageView imageView = this.EM;
            int rgb = Color.rgb(i2, i2, i2);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView.setColorFilter(rgb, mode);
            int i3 = ((i + 20) % 60) + 195;
            this.Eq.setColorFilter(Color.rgb(i3, i3, i3), mode);
            int i4 = ((i + 40) % 60) + 195;
            this.vDE.setColorFilter(Color.rgb(i4, i4, i4), mode);
        }
    }

    public void setButtonText(String str) {
        if (this.Is != null && !TextUtils.isEmpty(str)) {
            this.Is.setText(str);
        }
    }

    public void Is() {
        EM();
    }

    public void vDE() {
        this.rJU.cancel();
    }
}
