package oOOO0O0O.o00ooO00;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* renamed from: oOOO0O0O.o00ooO00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3324Wja3o2vx62 {
    private int color;
    private float dx;
    private float dy;
    private float radius;
    private float[] vecs;

    public C3324Wja3o2vx62(float f, float f2, int i, float f3) {
        this.radius = f;
        this.dx = f2;
        this.dy = f3;
        this.color = i;
        this.vecs = null;
    }

    public final float BsUTWEAMAI() {
        return this.dx;
    }

    public final int DxDJysLV5r() {
        return this.color;
    }

    public final void HISPj7KHQ7(Paint paint) {
        if (Color.alpha(this.color) > 0) {
            paint.setShadowLayer(Math.max(this.radius, Float.MIN_VALUE), this.dx, this.dy, this.color);
        } else {
            paint.clearShadowLayer();
        }
    }

    public final void OooO00o(Matrix matrix) {
        if (this.vecs == null) {
            this.vecs = new float[2];
        }
        float[] fArr = this.vecs;
        fArr[0] = this.dx;
        fArr[1] = this.dy;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.vecs;
        this.dx = fArr2[0];
        this.dy = fArr2[1];
        this.radius = matrix.mapRadius(this.radius);
    }

    public final boolean OyIbF7L6XB(C3324Wja3o2vx62 wja3o2vx62) {
        return this.radius == wja3o2vx62.radius && this.dx == wja3o2vx62.dx && this.dy == wja3o2vx62.dy && this.color == wja3o2vx62.color;
    }

    public final float R7N8DF4OVS() {
        return this.dy;
    }

    public final void SJowARcXwM(int i) {
        this.color = Color.argb(Math.round(((float) (C3321OyIbF7L6XB.eyd3OXAZgV(i) * Color.alpha(this.color))) / 255.0f), Color.red(this.color), Color.green(this.color), Color.blue(this.color));
    }

    public final void Wja3o2vx62(C3318OooO00o oooO00o) {
        if (Color.alpha(this.color) > 0) {
            oooO00o.Wja3o2vx62 = this;
        } else {
            oooO00o.Wja3o2vx62 = null;
        }
    }

    public final float cWbN6pumKk() {
        return this.radius;
    }

    public final void eyd3OXAZgV(int i, Paint paint) {
        int alpha = Color.alpha(this.color);
        int eyd3OXAZgV = C3321OyIbF7L6XB.eyd3OXAZgV(i);
        Matrix matrix = C3320OooO0OO.HISPj7KHQ7;
        int i2 = (int) ((((((float) alpha) / 255.0f) * ((float) eyd3OXAZgV)) / 255.0f) * 255.0f);
        if (i2 > 0) {
            paint.setShadowLayer(Math.max(this.radius, Float.MIN_VALUE), this.dx, this.dy, Color.argb(i2, Color.red(this.color), Color.green(this.color), Color.blue(this.color)));
            return;
        }
        paint.clearShadowLayer();
    }

    public C3324Wja3o2vx62(C3324Wja3o2vx62 wja3o2vx62) {
        this.radius = 0.0f;
        this.dx = 0.0f;
        this.dy = 0.0f;
        this.color = 0;
        this.radius = wja3o2vx62.radius;
        this.dx = wja3o2vx62.dx;
        this.dy = wja3o2vx62.dy;
        this.color = wja3o2vx62.color;
        this.vecs = null;
    }
}
