package com.bytedance.adsdk.vDE.Eq.Eq;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Is.Is;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.nO;
import com.bytedance.adsdk.vDE.rJU.rJU;

public class EM extends Is {
    private final Paint Da = new Is(3);
    private com.bytedance.adsdk.vDE.Is.vDE.Is<ColorFilter, ColorFilter> PLq;
    private final Rect VH = new Rect();
    protected final nO bTR;
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Bitmap, Bitmap> eAq;
    private final Rect nO = new Rect();

    public EM(VH vh, eV eVVar) {
        super(vh, eVVar);
        this.bTR = vh.rJU(eVVar.bTR());
    }

    private Bitmap eAq() {
        Bitmap bTR2;
        com.bytedance.adsdk.vDE.Is.vDE.Is<Bitmap, Bitmap> is = this.eAq;
        if (is != null && (bTR2 = is.bTR()) != null) {
            return bTR2;
        }
        Bitmap eV = this.vDE.eV(this.Eq.bTR());
        if (eV != null) {
            return eV;
        }
        nO nOVar = this.bTR;
        if (nOVar != null) {
            return nOVar.PLq();
        }
        return null;
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        super.Is(rectF, matrix, z);
        if (this.bTR != null) {
            float Is = rJU.Is();
            rectF.set(0.0f, 0.0f, ((float) this.bTR.Is()) * Is, ((float) this.bTR.vDE()) * Is);
            this.Is.mapRect(rectF);
        }
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        super.vDE(canvas, matrix, i);
        Bitmap eAq2 = eAq();
        if (eAq2 != null && !eAq2.isRecycled() && this.bTR != null) {
            float Is = rJU.Is();
            this.Da.setAlpha(i);
            com.bytedance.adsdk.vDE.Is.vDE.Is<ColorFilter, ColorFilter> is = this.PLq;
            if (is != null) {
                this.Da.setColorFilter(is.bTR());
            }
            canvas.save();
            canvas.concat(matrix);
            this.VH.set(0, 0, eAq2.getWidth(), eAq2.getHeight());
            if (this.vDE.eV()) {
                this.nO.set(0, 0, (int) (((float) this.bTR.Is()) * Is), (int) (((float) this.bTR.vDE()) * Is));
            } else {
                this.nO.set(0, 0, (int) (((float) eAq2.getWidth()) * Is), (int) (((float) eAq2.getHeight()) * Is));
            }
            canvas.drawBitmap(eAq2, this.VH, this.nO, this.Da);
            canvas.restore();
        }
    }
}
