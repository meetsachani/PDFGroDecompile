package com.bytedance.adsdk.vDE.Eq.Eq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.rJU.rJU;

public class nO extends EM {
    private Path Da = null;
    private int VH = -1;
    private int nO = -1;

    public nO(VH vh, eV eVVar, Context context) {
        super(vh, eVVar);
        if (this.bTR != null) {
            float Is = rJU.Is();
            this.VH = (int) (((float) this.bTR.Is()) * Is);
            this.nO = (int) (((float) this.bTR.vDE()) * Is);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, (float) this.VH, (float) this.nO);
            Path path = new Path();
            this.Da = path;
            float f = Is * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }

    private static void Is(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        View Is = this.vDE.Is();
        if (this.VH > 0 && Is != null) {
            canvas.save();
            canvas.concat(matrix);
            Is(i);
            float rJU = rJU();
            Is(Is, this.VH, this.nO);
            Is.setAlpha(rJU);
            canvas.clipPath(this.Da);
            Is.draw(canvas);
            canvas.restore();
        }
    }
}
