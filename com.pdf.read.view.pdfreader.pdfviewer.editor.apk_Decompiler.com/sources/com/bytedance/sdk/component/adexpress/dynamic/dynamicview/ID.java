package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;

public class ID extends rJU {
    public vDE Is;

    public ID(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
    }

    public vDE Is(Bitmap bitmap) {
        Is is = new Is(bitmap, this.Is);
        this.Is = is;
        return is;
    }

    public boolean VH() {
        return super.VH();
    }

    public GradientDrawable getDrawable() {
        vDE vde = new vDE();
        this.Is = vde;
        return vde;
    }

    public GradientDrawable Is(GradientDrawable.Orientation orientation, int[] iArr) {
        vDE vde = new vDE(orientation, iArr);
        this.Is = vde;
        return vde;
    }
}
