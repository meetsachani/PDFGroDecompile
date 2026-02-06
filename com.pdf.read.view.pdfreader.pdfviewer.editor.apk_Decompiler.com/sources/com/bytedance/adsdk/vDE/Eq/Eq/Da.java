package com.bytedance.adsdk.vDE.Eq.Eq;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;

public class Da extends Is {
    private final Paint Da;
    private final eV PLq;
    private final float[] VH;
    private final RectF bTR = new RectF();
    private Is<ColorFilter, ColorFilter> eAq;
    private final Path nO;

    public Da(VH vh, eV eVVar) {
        super(vh, eVVar);
        com.bytedance.adsdk.vDE.Is.Is is = new com.bytedance.adsdk.vDE.Is.Is();
        this.Da = is;
        this.VH = new float[8];
        this.nO = new Path();
        this.PLq = eVVar;
        is.setAlpha(0);
        is.setStyle(Paint.Style.FILL);
        is.setColor(eVVar.YWK());
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        super.Is(rectF, matrix, z);
        this.bTR.set(0.0f, 0.0f, (float) this.PLq.ID(), (float) this.PLq.uQ());
        this.Is.mapRect(this.bTR);
        rectF.set(this.bTR);
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        super.vDE(canvas, matrix, i);
        int alpha = Color.alpha(this.PLq.YWK());
        if (alpha != 0) {
            int intValue = (int) ((((((float) alpha) / 255.0f) * ((float) (this.EM.Is() == null ? 100 : this.EM.Is().bTR().intValue()))) / 100.0f) * (((float) i) / 255.0f) * 255.0f);
            this.Da.setAlpha(intValue);
            Is<ColorFilter, ColorFilter> is = this.eAq;
            if (is != null) {
                this.Da.setColorFilter(is.bTR());
            }
            if (intValue > 0) {
                float[] fArr = this.VH;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = (float) this.PLq.ID();
                float[] fArr2 = this.VH;
                fArr2[3] = 0.0f;
                fArr2[4] = (float) this.PLq.ID();
                this.VH[5] = (float) this.PLq.uQ();
                float[] fArr3 = this.VH;
                fArr3[6] = 0.0f;
                fArr3[7] = (float) this.PLq.uQ();
                matrix.mapPoints(this.VH);
                this.nO.reset();
                Path path = this.nO;
                float[] fArr4 = this.VH;
                path.moveTo(fArr4[0], fArr4[1]);
                Path path2 = this.nO;
                float[] fArr5 = this.VH;
                path2.lineTo(fArr5[2], fArr5[3]);
                Path path3 = this.nO;
                float[] fArr6 = this.VH;
                path3.lineTo(fArr6[4], fArr6[5]);
                Path path4 = this.nO;
                float[] fArr7 = this.VH;
                path4.lineTo(fArr7[6], fArr7[7]);
                Path path5 = this.nO;
                float[] fArr8 = this.VH;
                path5.lineTo(fArr8[0], fArr8[1]);
                this.nO.close();
                canvas.drawPath(this.nO, this.Da);
            }
        }
    }
}
