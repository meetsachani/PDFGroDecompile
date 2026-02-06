package oOOO0O0O.o0OoOo;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o0OoOo.OooO0o0  reason: case insensitive filesystem */
public final class C5090OooO0o0 extends C5087OooO0O0 {
    private float displayedCornerRadius;
    private float displayedTrackThickness;
    private float totalTrackLengthFraction;
    private float trackLength = 300.0f;
    private boolean useStrokeCap;

    public C5090OooO0o0(OooO oooO) {
        this.HISPj7KHQ7 = oooO;
    }

    public final void BsUTWEAMAI(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f, float f2) {
        float min = Math.min(f2, this.displayedTrackThickness);
        float f3 = f / 2.0f;
        float min2 = Math.min(f3, (this.displayedCornerRadius * min) / this.displayedTrackThickness);
        RectF rectF = new RectF((-f) / 2.0f, (-min) / 2.0f, f3, min / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, min2, min2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, min2, min2, paint);
        canvas.restore();
    }

    public final void DxDJysLV5r(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        Paint paint2 = paint;
        float OooO00o = C8252OooO0OO.OooO00o(f, 0.0f, 1.0f);
        float OooO00o2 = C8252OooO0OO.OooO00o(f2, 0.0f, 1.0f);
        float OooOoO0 = C8253OooO0Oo.OooOoO0(1.0f - this.totalTrackLengthFraction, 1.0f, OooO00o);
        float OooOoO02 = C8253OooO0Oo.OooOoO0(1.0f - this.totalTrackLengthFraction, 1.0f, OooO00o2);
        float OooO00o3 = 1.0f - C8252OooO0OO.OooO00o(OooOoO02, 0.99f, 1.0f);
        float f3 = this.trackLength;
        int OooO00o4 = (int) ((OooOoO0 * f3) + ((float) ((int) ((C8252OooO0OO.OooO00o(OooOoO0, 0.0f, 0.01f) * ((float) i2)) / 0.01f))));
        int i4 = (int) ((OooOoO02 * f3) - ((float) ((int) ((OooO00o3 * ((float) i3)) / 0.01f))));
        float f4 = (-f3) / 2.0f;
        if (OooO00o4 <= i4) {
            float f5 = this.displayedCornerRadius;
            float f6 = ((float) OooO00o4) + f5;
            float f7 = ((float) i4) - f5;
            float f8 = f5 * 2.0f;
            paint2.setColor(i);
            paint2.setAntiAlias(true);
            paint2.setStrokeWidth(this.displayedTrackThickness);
            if (f6 >= f7) {
                BsUTWEAMAI(canvas, paint, new PointF(f6 + f4, 0.0f), new PointF(f7 + f4, 0.0f), f8, this.displayedTrackThickness);
                return;
            }
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeCap(this.useStrokeCap ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f9 = f6 + f4;
            float f10 = f7 + f4;
            canvas.drawLine(f9, 0.0f, f10, 0.0f, paint);
            if (!this.useStrokeCap && this.displayedCornerRadius > 0.0f) {
                paint2.setStyle(Paint.Style.FILL);
                if (f6 > 0.0f) {
                    BsUTWEAMAI(canvas, paint, new PointF(f9, 0.0f), (PointF) null, f8, this.displayedTrackThickness);
                }
                if (f7 < this.trackLength) {
                    BsUTWEAMAI(canvas, paint, new PointF(f10, 0.0f), (PointF) null, f8, this.displayedTrackThickness);
                }
            }
        }
    }

    public final void HISPj7KHQ7(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        this.trackLength = (float) rect.width();
        C5083BsUTWEAMAI bsUTWEAMAI = this.HISPj7KHQ7;
        float f2 = (float) ((OooO) bsUTWEAMAI).HISPj7KHQ7;
        canvas.translate((((float) rect.width()) / 2.0f) + ((float) rect.left), Math.max(0.0f, (((float) rect.height()) - f2) / 2.0f) + (((float) rect.height()) / 2.0f) + ((float) rect.top));
        if (((OooO) bsUTWEAMAI).OooO00o) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f3 = this.trackLength / 2.0f;
        float f4 = f2 / 2.0f;
        canvas.clipRect(-f3, -f4, f3, f4);
        this.useStrokeCap = ((OooO) bsUTWEAMAI).HISPj7KHQ7 / 2 == ((OooO) bsUTWEAMAI).Wja3o2vx62;
        this.displayedTrackThickness = ((float) ((OooO) bsUTWEAMAI).HISPj7KHQ7) * f;
        this.displayedCornerRadius = ((float) Math.min(((OooO) bsUTWEAMAI).HISPj7KHQ7 / 2, ((OooO) bsUTWEAMAI).Wja3o2vx62)) * f;
        if (z || z2) {
            if ((z && ((OooO) bsUTWEAMAI).BsUTWEAMAI == 2) || (z2 && ((OooO) bsUTWEAMAI).R7N8DF4OVS == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && ((OooO) bsUTWEAMAI).R7N8DF4OVS != 3)) {
                canvas.translate(0.0f, ((1.0f - f) * ((float) ((OooO) bsUTWEAMAI).HISPj7KHQ7)) / 2.0f);
            }
        }
        if (!z2 || ((OooO) bsUTWEAMAI).R7N8DF4OVS != 3) {
            this.totalTrackLengthFraction = 1.0f;
        } else {
            this.totalTrackLengthFraction = f;
        }
    }

    public final void Wja3o2vx62(Canvas canvas, Paint paint, int i, int i2) {
        int HISPj7KHQ7 = C5032HISPj7KHQ7.HISPj7KHQ7(i, i2);
        OooO oooO = (OooO) this.HISPj7KHQ7;
        if (oooO.OooO0O0 > 0 && HISPj7KHQ7 != 0) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(HISPj7KHQ7);
            PointF pointF = new PointF((this.trackLength / 2.0f) - (this.displayedTrackThickness / 2.0f), 0.0f);
            int i3 = oooO.OooO0O0;
            BsUTWEAMAI(canvas, paint, pointF, (PointF) null, (float) i3, (float) i3);
        }
    }

    public final void eyd3OXAZgV(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        DxDJysLV5r(canvas, paint, f, f2, C5032HISPj7KHQ7.HISPj7KHQ7(i, i2), i3, i3);
    }
}
