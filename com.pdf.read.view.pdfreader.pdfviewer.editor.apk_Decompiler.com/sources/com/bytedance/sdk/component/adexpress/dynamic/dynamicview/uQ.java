package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;

public class uQ extends rJU {
    private TextView HO = new TextView(this.PLq);
    private TextView Is = new TextView(this.PLq);
    private TextView feP = new TextView(this.PLq);
    private LinearLayout iEF = new LinearLayout(this.PLq);
    private TextView vDE = new TextView(this.PLq);
    private TextView ySz = new TextView(this.PLq);

    public uQ(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        this.Is.setTag(9);
        this.vDE.setTag(10);
        this.ySz.setTag(12);
        this.iEF.addView(this.ySz);
        this.iEF.addView(this.HO);
        this.iEF.addView(this.vDE);
        this.iEF.addView(this.feP);
        this.iEF.addView(this.Is);
        addView(this.iEF, getWidgetLayoutParams());
    }

    public boolean EM() {
        this.Is.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.Is.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.vDE.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.vDE.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.ySz.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.ySz.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    public boolean VH() {
        this.ySz.setText("Function");
        this.vDE.setText("Permission list");
        this.feP.setText(" | ");
        this.HO.setText(" | ");
        this.Is.setText("Privacy policy");
        bTR btr = this.eAq;
        if (btr != null) {
            this.ySz.setTextColor(btr.bTR());
            this.ySz.setTextSize(this.eAq.eV());
            this.vDE.setTextColor(this.eAq.bTR());
            this.vDE.setTextSize(this.eAq.eV());
            this.feP.setTextColor(this.eAq.bTR());
            this.HO.setTextColor(this.eAq.bTR());
            this.Is.setTextColor(this.eAq.bTR());
            this.Is.setTextSize(this.eAq.eV());
            return false;
        }
        this.ySz.setTextColor(-1);
        this.ySz.setTextSize(12.0f);
        this.vDE.setTextColor(-1);
        this.vDE.setTextSize(12.0f);
        this.feP.setTextColor(-1);
        this.HO.setTextColor(-1);
        this.Is.setTextColor(-1);
        this.Is.setTextSize(12.0f);
        return false;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.bTR, this.Da);
    }
}
