package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

public class Da extends View {
    private static final int[] Is = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private int Da;
    private final ArrayList<Is> EM = new ArrayList<>();
    private final RectF Eq = new RectF();
    private int VH;
    private int bTR;
    private final Paint eV;
    private final Paint rJU = new Paint();
    private final RectF vDE = new RectF();

    public static final class Is {
        float EM;
        float Eq;
        public Paint Is;
        public float vDE;

        public Is(Paint paint, float f, float f2, float f3) {
            this.Is = paint;
            this.vDE = f;
            this.Eq = f2;
            this.EM = f3;
        }
    }

    public Da(Context context) {
        super(context);
        Paint paint = new Paint();
        this.eV = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    private void Is() {
        if (this.bTR > 0) {
            int width = (int) (((((float) this.Da) * 1.0f) / 100.0f) * ((float) getWidth()));
            this.Eq.right = (float) Math.max(this.VH, width);
            invalidate();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.vDE;
        int i = this.bTR;
        canvas.drawRoundRect(rectF, (float) i, (float) i, this.eV);
        RectF rectF2 = this.Eq;
        int i2 = this.bTR;
        canvas.drawRoundRect(rectF2, (float) i2, (float) i2, this.rJU);
        int save = canvas.save();
        canvas.translate(this.Eq.right - ((float) this.VH), 0.0f);
        Iterator<Is> it2 = this.EM.iterator();
        while (it2.hasNext()) {
            Is next = it2.next();
            canvas.drawCircle(next.Eq, next.EM, next.vDE, next.Is);
        }
        canvas.restoreToCount(save);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i2 / 2;
        this.bTR = i5;
        this.VH = i5 * 5;
        float f = (float) i;
        float f2 = (float) i2;
        this.vDE.set(0.0f, 0.0f, f, f2);
        this.Eq.set(0.0f, 0.0f, 0.0f, f2);
        this.rJU.setShader(new LinearGradient(0.0f, 0.0f, f, f2, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.EM.clear();
        float f3 = ((float) this.bTR) / 4.0f;
        for (int color : Is) {
            Paint paint = new Paint();
            paint.setColor(color);
            this.EM.add(new Is(paint, ((float) this.bTR) / 2.0f, f3, f2 / 2.0f));
            f3 += (((float) this.bTR) / 2.0f) * 3.0f;
        }
        Is();
    }

    public void setProgress(int i) {
        int i2 = this.Da;
        if (i2 != i) {
            if (i < 0) {
                i = 0;
            } else if (i > 100) {
                i = 100;
            }
            if (i2 != i) {
                this.Da = i;
                Is();
            }
        }
    }
}
