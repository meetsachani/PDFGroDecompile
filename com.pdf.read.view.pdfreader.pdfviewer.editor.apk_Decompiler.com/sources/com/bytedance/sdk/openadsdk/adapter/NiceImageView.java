package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class NiceImageView extends EM {
    private final Xfermode Bm;
    private int Da;
    private final float[] Dv;
    private int EM;
    private boolean Eq;
    private final Paint HO;
    private final float[] ID;
    private final Context Is;
    private int PLq;
    private int VH;
    private Path Xfp;
    private int YWK;
    private int bTR;
    private int eAq;
    private int eV;
    private final RectF feP;
    private final Path iEF;
    private int nO;
    private int rJU;
    private int sWS;
    private float uQ;
    private boolean vDE;
    private int vZ;
    private RectF ySz;

    public NiceImageView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void EM() {
        if (!this.vDE) {
            this.rJU = 0;
        }
    }

    private void Eq() {
        if (!this.vDE) {
            int i = 0;
            if (this.Da > 0) {
                while (true) {
                    float[] fArr = this.ID;
                    if (i < fArr.length) {
                        int i2 = this.Da;
                        fArr[i] = (float) i2;
                        this.Dv[i] = ((float) i2) - (((float) this.EM) / 2.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            } else {
                float[] fArr2 = this.ID;
                int i3 = this.VH;
                float f = (float) i3;
                fArr2[1] = f;
                fArr2[0] = f;
                int i4 = this.nO;
                float f2 = (float) i4;
                fArr2[3] = f2;
                fArr2[2] = f2;
                int i5 = this.eAq;
                float f3 = (float) i5;
                fArr2[5] = f3;
                fArr2[4] = f3;
                int i6 = this.PLq;
                float f4 = (float) i6;
                fArr2[7] = f4;
                fArr2[6] = f4;
                float[] fArr3 = this.Dv;
                int i7 = this.EM;
                float f5 = ((float) i3) - (((float) i7) / 2.0f);
                fArr3[1] = f5;
                fArr3[0] = f5;
                float f6 = ((float) i4) - (((float) i7) / 2.0f);
                fArr3[3] = f6;
                fArr3[2] = f6;
                float f7 = ((float) i5) - (((float) i7) / 2.0f);
                fArr3[5] = f7;
                fArr3[4] = f7;
                float f8 = ((float) i6) - (((float) i7) / 2.0f);
                fArr3[7] = f8;
                fArr3[6] = f8;
            }
        }
    }

    private void Is(Canvas canvas) {
        if (this.vDE) {
            int i = this.EM;
            if (i > 0) {
                Is(canvas, i, this.eV, this.uQ - (((float) i) / 2.0f));
            }
            int i2 = this.rJU;
            if (i2 > 0) {
                Is(canvas, i2, this.bTR, (this.uQ - ((float) this.EM)) - (((float) i2) / 2.0f));
                return;
            }
            return;
        }
        int i3 = this.EM;
        if (i3 > 0) {
            Is(canvas, i3, this.eV, this.feP, this.ID);
        }
    }

    private void vDE() {
        if (this.vDE) {
            float min = ((float) Math.min(this.sWS, this.YWK)) / 2.0f;
            this.uQ = min;
            RectF rectF = this.ySz;
            int i = this.sWS;
            int i2 = this.YWK;
            rectF.set((((float) i) / 2.0f) - min, (((float) i2) / 2.0f) - min, (((float) i) / 2.0f) + min, (((float) i2) / 2.0f) + min);
            return;
        }
        this.ySz.set(0.0f, 0.0f, (float) this.sWS, (float) this.YWK);
        if (this.Eq) {
            this.ySz = this.feP;
        }
    }

    public void isCircle(boolean z) {
        this.vDE = z;
        EM();
        vDE();
        invalidate();
    }

    public void isCoverSrc(boolean z) {
        this.Eq = z;
        vDE();
        invalidate();
    }

    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.ySz, (Paint) null, 31);
        if (!this.Eq) {
            int i = this.sWS;
            int i2 = this.EM;
            int i3 = this.rJU;
            int i4 = this.YWK;
            canvas.scale((((float) ((i - (i2 * 2)) - (i3 * 2))) * 1.0f) / ((float) i), (((float) ((i4 - (i2 * 2)) - (i3 * 2))) * 1.0f) / ((float) i4), ((float) i) / 2.0f, ((float) i4) / 2.0f);
        }
        super.onDraw(canvas);
        this.HO.reset();
        this.iEF.reset();
        if (this.vDE) {
            this.iEF.addCircle(((float) this.sWS) / 2.0f, ((float) this.YWK) / 2.0f, this.uQ, Path.Direction.CCW);
        } else {
            this.iEF.addRoundRect(this.ySz, this.Dv, Path.Direction.CCW);
        }
        this.HO.setAntiAlias(true);
        this.HO.setStyle(Paint.Style.FILL);
        this.HO.setXfermode(this.Bm);
        this.Xfp.addRect(this.ySz, Path.Direction.CCW);
        this.Xfp.op(this.iEF, Path.Op.DIFFERENCE);
        canvas.drawPath(this.Xfp, this.HO);
        this.HO.setXfermode((Xfermode) null);
        int i5 = this.vZ;
        if (i5 != 0) {
            this.HO.setColor(i5);
            canvas.drawPath(this.iEF, this.HO);
        }
        canvas.restore();
        Is(canvas);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.sWS = i;
        this.YWK = i2;
        Is();
        vDE();
    }

    public void setBorderColor(int i) {
        this.eV = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.EM = Ayh.vDE(this.Is, (float) i);
        Is(false);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.PLq = Ayh.vDE(this.Is, (float) i);
        Is(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.eAq = Ayh.vDE(this.Is, (float) i);
        Is(true);
    }

    public void setCornerRadius(int i) {
        this.Da = Ayh.vDE(this.Is, (float) i);
        Is(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.VH = Ayh.vDE(this.Is, (float) i);
        Is(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.nO = Ayh.vDE(this.Is, (float) i);
        Is(true);
    }

    public void setInnerBorderColor(int i) {
        this.bTR = i;
        invalidate();
    }

    public void setInnerBorderWidth(int i) {
        this.rJU = Ayh.vDE(this.Is, (float) i);
        EM();
        invalidate();
    }

    public void setMaskColor(int i) {
        this.vZ = i;
        invalidate();
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.eV = -1;
        this.bTR = -1;
        this.Is = context;
        this.Da = Ayh.vDE(context, 10.0f);
        this.ID = new float[8];
        this.Dv = new float[8];
        this.feP = new RectF();
        this.ySz = new RectF();
        this.HO = new Paint();
        this.iEF = new Path();
        this.Bm = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.Xfp = new Path();
        Eq();
        EM();
    }

    private void Is(Canvas canvas, int i, int i2, float f) {
        Is(i, i2);
        this.iEF.addCircle(((float) this.sWS) / 2.0f, ((float) this.YWK) / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.iEF, this.HO);
    }

    private void Is(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        Is(i, i2);
        this.iEF.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.iEF, this.HO);
    }

    private void Is(int i, int i2) {
        this.iEF.reset();
        this.HO.setStrokeWidth((float) i);
        this.HO.setColor(i2);
        this.HO.setStyle(Paint.Style.STROKE);
    }

    private void Is() {
        if (!this.vDE) {
            RectF rectF = this.feP;
            int i = this.EM;
            rectF.set(((float) i) / 2.0f, ((float) i) / 2.0f, ((float) this.sWS) - (((float) i) / 2.0f), ((float) this.YWK) - (((float) i) / 2.0f));
        }
    }

    private void Is(boolean z) {
        if (z) {
            this.Da = 0;
        }
        Eq();
        Is();
        invalidate();
    }
}
