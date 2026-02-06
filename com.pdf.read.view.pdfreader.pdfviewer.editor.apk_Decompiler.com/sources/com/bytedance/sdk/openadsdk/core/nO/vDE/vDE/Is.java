package com.bytedance.sdk.openadsdk.core.nO.vDE.vDE;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

public class Is extends com.bytedance.adsdk.ugeno.VH.vDE.Is {
    private final com.bytedance.adsdk.ugeno.VH.vDE.Is Is;
    private final com.bytedance.adsdk.ugeno.VH.vDE.Is vDE;

    public Is(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.VH.vDE.Is is = new com.bytedance.adsdk.ugeno.VH.vDE.Is(context);
        this.Is = is;
        addView(is, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.VH.vDE.Is is2 = new com.bytedance.adsdk.ugeno.VH.vDE.Is(context);
        this.vDE = is2;
        is2.setBackgroundColor(0);
        is2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
            }
        });
        addView(is2, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.VH.vDE.Is getPlayableView() {
        return this.Is;
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.vDE.setOnClickListener(onClickListener);
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.vDE.setOnTouchListener(onTouchListener);
    }
}
