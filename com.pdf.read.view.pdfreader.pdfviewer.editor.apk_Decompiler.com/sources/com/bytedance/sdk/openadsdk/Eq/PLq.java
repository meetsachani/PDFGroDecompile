package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class PLq extends View {
    private final int Is;

    public PLq(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), this.Is);
    }

    public PLq(Context context, int i) {
        super(context);
        setBackgroundColor(i);
        this.Is = Ayh.vDE(getContext(), 0.66f);
    }
}
