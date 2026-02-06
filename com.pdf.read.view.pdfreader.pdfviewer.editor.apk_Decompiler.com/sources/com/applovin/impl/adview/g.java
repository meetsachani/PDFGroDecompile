package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.e;

public class g extends FrameLayout {
    private e a;

    /* renamed from: b  reason: collision with root package name */
    private int f3273b;

    public g(e.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        e a2 = e.a(aVar, activity);
        this.a = a2;
        addView(a2);
    }

    public void a(e.a aVar) {
        if (aVar != null && aVar != this.a.getStyle()) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            removeView(this.a);
            e a2 = e.a(aVar, getContext());
            this.a = a2;
            addView(a2);
            this.a.setLayoutParams(layoutParams);
            this.a.a(this.f3273b);
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        this.f3273b = i;
        int i5 = i2 + i + i3;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i5;
            layoutParams.width = i5;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(i5, i5));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i, i4);
        layoutParams2.setMargins(i3, i3, i3, 0);
        this.a.setLayoutParams(layoutParams2);
        this.a.a(i);
    }
}
