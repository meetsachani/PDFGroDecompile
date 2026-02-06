package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.adexpress.dynamic.eV.PLq;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.zN;
import java.util.ArrayList;
import java.util.List;

public class Is extends TextSwitcher implements ViewSwitcher.ViewFactory, zN.Is {
    private Handler Bm = new zN(Looper.getMainLooper(), this);
    private int Da;
    private final int EM = 1;
    private int Eq = 0;
    Animation.AnimationListener Is = new Animation.AnimationListener() {
        public void onAnimationEnd(Animation animation) {
            if (Is.this.rJU != null) {
                Is.this.rJU.setText("");
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    };
    private int PLq;
    private float VH;
    private int bTR;
    private int eAq;
    private Context eV;
    private int nO;
    /* access modifiers changed from: private */
    public TextView rJU;
    private List<String> vDE = new ArrayList();
    private int vZ;

    public Is(Context context, int i, float f, int i2, int i3) {
        super(context);
        this.eV = context;
        this.Da = i;
        this.VH = f;
        this.nO = i2;
        this.vZ = i3;
        Eq();
    }

    private void Eq() {
        setFactory(this);
    }

    public View makeView() {
        TextView textView = new TextView(getContext());
        this.rJU = textView;
        textView.setTextColor(this.Da);
        this.rJU.setTextSize(this.VH);
        this.rJU.setMaxLines(this.nO);
        this.rJU.setTextAlignment(this.vZ);
        return this.rJU;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Bm.sendEmptyMessageDelayed(1, (long) this.bTR);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Bm.removeMessages(1);
    }

    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(PLq.vDE(this.vDE.get(this.PLq), this.VH, false)[0], 1073741824), i);
        } catch (Exception unused) {
            super.onMeasure(i, i2);
        }
    }

    public void setAnimationDuration(int i) {
        this.bTR = i;
    }

    public void setAnimationText(List<String> list) {
        this.vDE = list;
    }

    public void setAnimationType(int i) {
        this.eAq = i;
    }

    public void setMaxLines(int i) {
        this.nO = i;
    }

    public void setTextColor(int i) {
        this.Da = i;
    }

    public void setTextSize(float f) {
        this.VH = f;
    }

    public void vDE() {
        List<String> list = this.vDE;
        if (list != null && list.size() > 0) {
            int i = this.Eq;
            this.Eq = i + 1;
            this.PLq = i;
            setText(this.vDE.get(i));
            if (this.Eq > this.vDE.size() - 1) {
                this.Eq = 0;
            }
        }
    }

    public void Is() {
        int i = this.eAq;
        if (i == 1) {
            setInAnimation(getContext(), iEF.VH(this.eV, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), iEF.VH(this.eV, "tt_text_animation_y_out"));
        } else if (i == 0) {
            setInAnimation(getContext(), iEF.VH(this.eV, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), iEF.VH(this.eV, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.Is);
            getOutAnimation().setAnimationListener(this.Is);
        }
        this.Bm.sendEmptyMessage(1);
    }

    public void Is(Message message) {
        if (message.what == 1) {
            vDE();
            this.Bm.sendEmptyMessageDelayed(1, (long) this.bTR);
        }
    }
}
