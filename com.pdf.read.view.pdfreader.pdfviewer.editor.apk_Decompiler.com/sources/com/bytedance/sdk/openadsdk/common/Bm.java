package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

public class Bm extends View {
    private final Is Is;
    private View vDE;

    public interface Is {
        View Is(Context context);
    }

    public Bm(Context context, Is is) {
        super(context);
        this.Is = is;
        Is();
    }

    private void Is() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private View vDE() {
        Is is;
        if (this.vDE == null && (is = this.Is) != null) {
            this.vDE = is.Is(getContext());
            Is(this.vDE, (ViewGroup) getParent());
        }
        return this.vDE;
    }

    public void dispatchDraw(Canvas canvas) {
    }

    public void draw(Canvas canvas) {
    }

    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setVisibility(int i) {
        View view = this.vDE;
        if (view != null) {
            view.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            vDE();
        }
    }

    private void Is(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }
}
