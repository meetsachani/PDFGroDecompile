package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Eq.Is;

public class PLq extends FrameLayout {
    /* access modifiers changed from: private */
    public final RotateAnimation EM;
    /* access modifiers changed from: private */
    public final eAq Eq = ((eAq) findViewById(2097610744));
    private final TextView Is = ((TextView) findViewById(2097610742));
    /* access modifiers changed from: private */
    public final ImageView vDE = ((ImageView) findViewById(2097610745));

    public PLq(@NonNull Context context) {
        super(context);
        addView(Is.EM(context));
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.EM = rotateAnimation;
        rotateAnimation.setDuration(300);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    /* access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() {
            public void run() {
                PLq.this.vDE.startAnimation(PLq.this.EM);
                PLq.this.postDelayed(new Runnable() {
                    public void run() {
                        PLq.this.Eq.Is(4);
                    }
                }, 100);
                PLq.this.postDelayed(new Runnable() {
                    public void run() {
                        PLq.this.Eq.Is(4);
                    }
                }, 300);
                PLq pLq = PLq.this;
                pLq.postDelayed(pLq.getHaloAnimation(), 1200);
            }
        };
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.Is;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void Is() {
        postDelayed(getHaloAnimation(), 300);
    }

    public void vDE() {
        this.EM.cancel();
    }
}
