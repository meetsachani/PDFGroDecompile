package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM.Da;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.utils.aW;

public class Eq extends FrameLayout {
    private TextView EM;
    private ImageView Eq;
    private Context Is;
    private uQ eV;
    private AnimatorSet rJU = new AnimatorSet();
    private ImageView vDE;

    public Eq(@NonNull Context context) {
        super(context);
        this.Is = context;
        eV();
        rJU();
    }

    private void eV() {
        FrameLayout frameLayout = new FrameLayout(this.Is);
        this.eV = new uQ(this.Is);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 95.0f), (int) bTR.Is(this.Is, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.eV, layoutParams);
        this.vDE = new ImageView(this.Is);
        int Is2 = aW.Is(this.Is, 60.0f);
        this.vDE.setImageDrawable(Da.Is(1, (Integer) null, (int[]) null, new int[]{Is2, Is2}, Integer.valueOf(aW.Is(this.Is, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 75.0f), (int) bTR.Is(this.Is, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.vDE, layoutParams2);
        this.Eq = new ImageView(this.Is);
        int Is3 = aW.Is(this.Is, 50.0f);
        this.Eq.setImageDrawable(Da.Is(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), (int[]) null, new int[]{Is3, Is3}, (Integer) null, (Integer) null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 63.0f), (int) bTR.Is(this.Is, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.Eq, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.Is);
        this.EM = textView;
        textView.setTextColor(-1);
        this.EM.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.EM, layoutParams4);
    }

    private void rJU() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Eq, "scaleX", new float[]{1.0f, 0.9f});
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setRepeatMode(2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Eq, "scaleY", new float[]{1.0f, 0.9f});
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.rJU.setDuration(800);
        this.rJU.playTogether(new Animator[]{ofFloat, ofFloat2});
    }

    public void EM() {
        this.eV.vDE();
        this.eV.Eq();
    }

    public void Eq() {
        this.eV.Is();
    }

    public void Is() {
        this.rJU.start();
    }

    public void setGuideText(String str) {
        this.EM.setText(str);
    }

    public void vDE() {
        this.rJU.cancel();
    }
}
