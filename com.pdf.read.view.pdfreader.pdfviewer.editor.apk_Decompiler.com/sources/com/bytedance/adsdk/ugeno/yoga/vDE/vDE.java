package com.bytedance.adsdk.ugeno.yoga.vDE;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.PLq;
import com.bytedance.adsdk.ugeno.yoga.bTR;
import com.bytedance.adsdk.ugeno.yoga.nO;
import com.bytedance.adsdk.ugeno.yoga.vDE.Eq;

public class vDE extends ViewGroup {
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof vDE) {
            throw null;
        }
        nO Is = PLq.Is();
        Eq.Is(new Eq.Is(layoutParams), Is, view);
        Is.Is((Object) view);
        Is.Is((bTR) new Eq.vDE());
        throw null;
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Eq.Is;
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new Eq.Is(-1, -1);
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new Eq.Is(layoutParams);
    }

    public nO getYogaNode() {
        throw null;
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
