package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class YWK extends View {
    private Drawable EM;
    private int Eq;
    private final Path Is;
    private Drawable eV;
    private float rJU;
    private final boolean vDE;

    public YWK(Context context) {
        this(context, false);
    }

    private void Is() {
        Context context = getContext();
        this.EM = iEF.Eq(context, this.vDE ? "tt_star_thick_dark" : "tt_star_thick");
        this.eV = iEF.Eq(context, "tt_star");
    }

    private void vDE() {
        int width = getWidth();
        int height = getHeight();
        if (this.rJU > 0.0f && width > 0 && height > 0) {
            this.Is.reset();
            this.Is.addRect(new RectF(0.0f, 0.0f, ((float) width) * this.rJU, (float) height), Path.Direction.CCW);
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.Eq > 0) {
            int save = canvas.save();
            for (int i = 0; i < 5; i++) {
                this.EM.draw(canvas);
                canvas.translate((float) this.Eq, 0.0f);
            }
            canvas.restoreToCount(save);
            canvas.clipPath(this.Is);
            for (int i2 = 0; i2 < 5; i2++) {
                this.eV.draw(canvas);
                canvas.translate((float) this.Eq, 0.0f);
            }
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.Eq * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.Eq, 1073741824));
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        vDE();
    }

    public YWK(Context context, boolean z) {
        super(context);
        this.Is = new Path();
        this.vDE = z;
        Is();
    }

    public void Is(double d, int i) {
        int Is2 = (int) Ayh.Is(getContext(), (float) i, false);
        this.Eq = Is2;
        this.EM.setBounds(0, 0, Is2, Is2);
        Drawable drawable = this.eV;
        int i2 = this.Eq;
        drawable.setBounds(0, 0, i2, i2);
        this.rJU = ((float) d) / 5.0f;
        vDE();
        requestLayout();
    }
}
