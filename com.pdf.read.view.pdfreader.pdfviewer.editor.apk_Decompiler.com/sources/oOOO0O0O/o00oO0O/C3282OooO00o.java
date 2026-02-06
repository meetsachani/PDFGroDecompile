package oOOO0O0O.o00oo0o;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3233OooOOO0;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo0o.OooO00o  reason: case insensitive filesystem */
public final class C3282OooO00o extends C3292eyd3OXAZgV {
    private C3217BsUTWEAMAI colorAnimation;
    private C3217BsUTWEAMAI colorFilterAnimation;
    private final C3291cWbN6pumKk layerModel;
    private final Paint paint;
    private final Path path;
    private final float[] points;
    private final RectF rect = new RectF();

    /* JADX WARNING: type inference failed for: r2v2, types: [android.graphics.Paint, oOOO0O0O.o00oOooo.HISPj7KHQ7] */
    public C3282OooO00o(Wja3o2vx62 wja3o2vx62, C3291cWbN6pumKk cwbn6pumkk) {
        super(wja3o2vx62, cwbn6pumkk);
        ? paint2 = new Paint();
        this.paint = paint2;
        this.points = new float[8];
        this.path = new Path();
        this.layerModel = cwbn6pumkk;
        paint2.setAlpha(0);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(cwbn6pumkk.OooO0oO());
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix, boolean z) {
        super.BsUTWEAMAI(rectF, matrix, z);
        this.rect.set(0.0f, 0.0f, (float) this.layerModel.OooO(), (float) this.layerModel.OooO0oo());
        this.HISPj7KHQ7.mapRect(this.rect);
        rectF.set(this.rect);
    }

    public final void OooO0O0(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        int alpha = Color.alpha(this.layerModel.OooO0oO());
        if (alpha != 0) {
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorAnimation;
            Integer num = bsUTWEAMAI == null ? null : (Integer) bsUTWEAMAI.R7N8DF4OVS();
            if (num != null) {
                this.paint.setColor(num.intValue());
            } else {
                this.paint.setColor(this.layerModel.OooO0oO());
            }
            C3233OooOOO0 oooOOO0 = this.DxDJysLV5r;
            int intValue = (int) ((((((float) alpha) / 255.0f) * ((float) (oooOOO0.SJowARcXwM() == null ? 100 : ((Integer) oooOOO0.SJowARcXwM().R7N8DF4OVS()).intValue()))) / 100.0f) * (((float) i) / 255.0f) * 255.0f);
            this.paint.setAlpha(intValue);
            if (wja3o2vx62 != null) {
                wja3o2vx62.HISPj7KHQ7(this.paint);
            } else {
                this.paint.clearShadowLayer();
            }
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.colorFilterAnimation;
            if (bsUTWEAMAI2 != null) {
                this.paint.setColorFilter((ColorFilter) bsUTWEAMAI2.R7N8DF4OVS());
            }
            if (intValue > 0) {
                float[] fArr = this.points;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = (float) this.layerModel.OooO();
                float[] fArr2 = this.points;
                fArr2[3] = 0.0f;
                fArr2[4] = (float) this.layerModel.OooO();
                this.points[5] = (float) this.layerModel.OooO0oo();
                float[] fArr3 = this.points;
                fArr3[6] = 0.0f;
                fArr3[7] = (float) this.layerModel.OooO0oo();
                matrix.mapPoints(this.points);
                this.path.reset();
                Path path2 = this.path;
                float[] fArr4 = this.points;
                path2.moveTo(fArr4[0], fArr4[1]);
                Path path3 = this.path;
                float[] fArr5 = this.points;
                path3.lineTo(fArr5[2], fArr5[3]);
                Path path4 = this.path;
                float[] fArr6 = this.points;
                path4.lineTo(fArr6[4], fArr6[5]);
                Path path5 = this.path;
                float[] fArr7 = this.points;
                path5.lineTo(fArr7[6], fArr7[7]);
                Path path6 = this.path;
                float[] fArr8 = this.points;
                path6.lineTo(fArr8[0], fArr8[1]);
                this.path.close();
                canvas.drawPath(this.path, this.paint);
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        if (obj == C3191OooOOOo.OooOo0o) {
            if (eyd3oxazgv == null) {
                this.colorFilterAnimation = null;
            } else {
                this.colorFilterAnimation = new C3232OooOOO((Object) null, eyd3oxazgv);
            }
        } else if (obj != 1) {
        } else {
            if (eyd3oxazgv == null) {
                this.colorAnimation = null;
                this.paint.setColor(this.layerModel.OooO0oO());
                return;
            }
            this.colorAnimation = new C3232OooOOO((Object) null, eyd3oxazgv);
        }
    }
}
