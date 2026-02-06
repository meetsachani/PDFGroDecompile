package oOOO0O0O.o00oo0O;

import android.graphics.PointF;

/* renamed from: oOOO0O0O.o00oo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3256HISPj7KHQ7 {
    private final PointF controlPoint1;
    private final PointF controlPoint2;
    private final PointF vertex;

    public C3256HISPj7KHQ7() {
        this.controlPoint1 = new PointF();
        this.controlPoint2 = new PointF();
        this.vertex = new PointF();
    }

    public final void BsUTWEAMAI(float f, float f2) {
        this.controlPoint2.set(f, f2);
    }

    public final void DxDJysLV5r(float f, float f2) {
        this.controlPoint1.set(f, f2);
    }

    public final PointF HISPj7KHQ7() {
        return this.controlPoint1;
    }

    public final void R7N8DF4OVS(float f, float f2) {
        this.vertex.set(f, f2);
    }

    public final PointF Wja3o2vx62() {
        return this.controlPoint2;
    }

    public final PointF eyd3OXAZgV() {
        return this.vertex;
    }

    public final String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{Float.valueOf(this.vertex.x), Float.valueOf(this.vertex.y), Float.valueOf(this.controlPoint1.x), Float.valueOf(this.controlPoint1.y), Float.valueOf(this.controlPoint2.x), Float.valueOf(this.controlPoint2.y)});
    }

    public C3256HISPj7KHQ7(PointF pointF, PointF pointF2, PointF pointF3) {
        this.controlPoint1 = pointF;
        this.controlPoint2 = pointF2;
        this.vertex = pointF3;
    }
}
