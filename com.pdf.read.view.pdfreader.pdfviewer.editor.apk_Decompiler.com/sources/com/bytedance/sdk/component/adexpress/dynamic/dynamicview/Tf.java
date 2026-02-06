package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.EM.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Is;
import com.bytedance.sdk.component.adexpress.dynamic.eV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Tf extends rJU implements eV {
    TextView Is;
    FrameLayout vDE;
    boolean ySz = false;

    public Tf(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        View view = new View(context);
        this.sWS = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.Is = new TextView(context);
        this.vDE = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) bTR.Is(context, 40.0f), (int) bTR.Is(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.Is.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.Is.setBackground(gradientDrawable);
        this.Is.setTextSize(10.0f);
        this.Is.setGravity(17);
        this.Is.setTextColor(-1);
        this.Is.setVisibility(8);
        if (EM.vDE()) {
            addView(this.vDE, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.Is);
        addView(this.sWS, getWidgetLayoutParams());
        if (!EM.vDE()) {
            addView(this.vDE, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.vDE;
        dynamicRootView.setVideoListener(this);
    }

    private void Eq(View view) {
        if (view != this.Is && view != this.Dv) {
            try {
                if (((Integer) view.getTag(Is.rJU)).intValue() == 1) {
                    return;
                }
            } catch (Throwable unused) {
            }
            int i = 0;
            view.setVisibility(0);
            if (view instanceof ViewGroup) {
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (i < viewGroup.getChildCount()) {
                        Eq(viewGroup.getChildAt(i));
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void Is() {
        this.Is.setVisibility(8);
    }

    public boolean VH() {
        super.VH();
        double d = 0.0d;
        double d2 = 0.0d;
        for (Da da = this.vZ; da != null; da = da.eAq()) {
            double rJU = d2 + ((double) da.rJU());
            double bTR = d + ((double) da.bTR());
            d2 = rJU - ((double) da.EM());
            d = bTR - ((double) da.eV());
        }
        try {
            float f = (float) d2;
            int Is2 = (int) bTR.Is(getContext(), f);
            int Is3 = (int) bTR.Is(getContext(), f + this.eV);
            if (vDE.Is(getContext())) {
                int dynamicWidth = ((ID) this.Bm.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - Is3;
                Is3 = dynamicWidth - Is2;
                Is2 = i;
            }
            if (!"open_ad".equals(this.Bm.getRenderRequest().EM())) {
                float f2 = (float) d;
                ((ID) this.Bm.getChildAt(0)).Is.Is(Is2, (int) bTR.Is(getContext(), f2), Is3, (int) bTR.Is(getContext(), f2 + this.rJU));
            } else {
                this.Bm.videoView = this.vDE;
            }
        } catch (Exception unused) {
        }
        this.Bm.updateRenderInfoForVideo(d2, d, (double) this.eV, (double) this.rJU, this.eAq.sWS());
        return true;
    }

    public boolean eV() {
        return true;
    }

    public void setTimeUpdate(int i) {
        String str;
        String str2;
        if (!this.vZ.nO().eV().sBS() || i <= 0 || this.ySz) {
            this.ySz = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                Eq(getChildAt(i2));
            }
            this.Is.setVisibility(8);
            return;
        }
        if (i >= 60) {
            str = "0" + (i / 60);
        } else {
            str = "00";
        }
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, ":");
        int i3 = i % 60;
        if (i3 > 9) {
            str2 = OyIbF7L6XB + i3;
        } else {
            str2 = OooOOO0.OyIbF7L6XB(OyIbF7L6XB, "0", i3);
        }
        this.Is.setText(str2);
        this.Is.setVisibility(0);
    }
}
