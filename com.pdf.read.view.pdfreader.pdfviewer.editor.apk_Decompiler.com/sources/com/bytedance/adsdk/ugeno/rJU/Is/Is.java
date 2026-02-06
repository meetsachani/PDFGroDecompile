package com.bytedance.adsdk.ugeno.rJU.Is;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.rJU.EM;
import java.util.ArrayList;
import java.util.List;

public abstract class Is extends LinearLayout {
    private boolean Da;
    private List<View> EM;
    protected int Eq = 20;
    protected Context Is;
    private float PLq;
    private int VH;
    private int bTR = 5;
    private String eAq = "row";
    private int eV = -65536;
    private float nO;
    private int rJU = -16776961;
    protected int vDE = 40;

    public Is(Context context) {
        super(context);
        this.Is = context;
        this.EM = new ArrayList();
        setOrientation(0);
    }

    /* access modifiers changed from: private */
    public void EM() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
            float f = this.PLq;
            layoutParams.topMargin = (int) (((float) ((int) ((((float) frameLayout.getHeight()) * f) / 100.0f))) - ((((float) getHeight()) * f) / 100.0f));
            float f2 = this.nO;
            layoutParams.leftMargin = (int) (((float) ((int) ((((float) frameLayout.getWidth()) * f2) / 100.0f))) - ((((float) getWidth()) * f2) / 100.0f));
            setLayoutParams(layoutParams);
        }
    }

    public void Eq() {
        this.EM.clear();
        removeAllViews();
    }

    public int getSize() {
        return this.EM.size();
    }

    public void setIndicatorDirection(String str) {
        this.eAq = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i) {
        this.Eq = i;
    }

    public void setIndicatorWidth(int i) {
        this.vDE = i;
    }

    public void setIndicatorX(float f) {
        this.nO = f;
    }

    public void setIndicatorY(float f) {
        this.PLq = f;
    }

    public void setLoop(boolean z) {
        this.Da = z;
    }

    public void setSelectedColor(int i) {
        this.eV = i;
    }

    public void setUnSelectedColor(int i) {
        this.rJU = i;
    }

    public abstract Drawable vDE(int i);

    public void vDE() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof vDE) {
            this.Eq = this.vDE;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.vDE, this.Eq);
        if (getOrientation() == 1) {
            int i = this.bTR;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.bTR;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(vDE(this.rJU));
        this.EM.add(view);
    }

    public void Is(int i, int i2) {
        for (View background : this.EM) {
            background.setBackground(vDE(this.rJU));
        }
        if (i < 0 || i >= this.EM.size()) {
            i = 0;
        }
        if (this.EM.size() > 0) {
            this.EM.get(i).setBackground(vDE(this.eV));
            this.VH = i2;
        }
    }

    public void Is() {
        post(new Runnable() {
            public void run() {
                Is.this.EM();
            }
        });
    }

    public void Is(int i) {
        if (this instanceof vDE) {
            this.Eq = this.vDE;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.vDE, this.Eq);
        if (getOrientation() == 1) {
            int i2 = this.bTR;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.bTR;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.vDE, this.Eq);
        if (getOrientation() == 1) {
            int i4 = this.bTR;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.bTR;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int Is2 = EM.Is(this.Da, this.VH, this.EM.size());
        int Is3 = EM.Is(this.Da, i, this.EM.size());
        if (this.EM.size() == 0) {
            Is3 = 0;
        }
        if (!this.EM.isEmpty() && EM.Is(Is2, this.EM) && EM.Is(Is3, this.EM)) {
            this.EM.get(Is2).setBackground(vDE(this.rJU));
            this.EM.get(Is2).setLayoutParams(layoutParams2);
            this.EM.get(Is3).setBackground(vDE(this.eV));
            this.EM.get(Is3).setLayoutParams(layoutParams);
            this.VH = i;
        }
    }
}
