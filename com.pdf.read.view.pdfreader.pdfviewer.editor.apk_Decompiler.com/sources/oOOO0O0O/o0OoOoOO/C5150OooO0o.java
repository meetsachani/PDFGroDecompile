package oOOO0O0O.o0OoOooO;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import oOOO0O0O.o0OO.SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOooO.OooO0o  reason: case insensitive filesystem */
public final class C5150OooO0o {
    private final Path boundsPath = new Path();
    private final Path cornerPath = new Path();
    private final C5157OooOOO[] cornerPaths = new C5157OooOOO[4];
    private final Matrix[] cornerTransforms = new Matrix[4];
    private boolean edgeIntersectionCheckEnabled = true;
    private final Path edgePath = new Path();
    private final Matrix[] edgeTransforms = new Matrix[4];
    private final Path overlappedEdgePath = new Path();
    private final PointF pointF = new PointF();
    private final float[] scratch = new float[2];
    private final float[] scratch2 = new float[2];
    private final C5157OooOOO shapePath = new C5157OooOOO();

    public C5150OooO0o() {
        for (int i = 0; i < 4; i++) {
            this.cornerPaths[i] = new C5157OooOOO();
            this.cornerTransforms[i] = new Matrix();
            this.edgeTransforms[i] = new Matrix();
        }
    }

    public final void HISPj7KHQ7(C5148OooO0OO oooO0OO, float f, RectF rectF, C5151OooO0o0 oooO0o0, Path path) {
        int i;
        C5164R7N8DF4OVS r7n8df4ovs;
        char c;
        C5148OooO0OO oooO0OO2 = oooO0OO;
        RectF rectF2 = rectF;
        Path path2 = path;
        path.rewind();
        this.overlappedEdgePath.rewind();
        this.boundsPath.rewind();
        this.boundsPath.addRect(rectF2, Path.Direction.CW);
        char c2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                break;
            }
            C5168eyd3OXAZgV eyd3oxazgv = i2 != 1 ? i2 != 2 ? i2 != 3 ? oooO0OO2.R7N8DF4OVS : oooO0OO2.BsUTWEAMAI : oooO0OO2.SJowARcXwM : oooO0OO2.cWbN6pumKk;
            C5143DxDJysLV5r dxDJysLV5r = i2 != 1 ? i2 != 2 ? i2 != 3 ? oooO0OO2.Wja3o2vx62 : oooO0OO2.HISPj7KHQ7 : oooO0OO2.DxDJysLV5r : oooO0OO2.eyd3OXAZgV;
            C5157OooOOO oooOOO = this.cornerPaths[i2];
            dxDJysLV5r.getClass();
            dxDJysLV5r.HISPj7KHQ7(oooOOO, f, eyd3oxazgv.HISPj7KHQ7(rectF2));
            int i3 = i2 + 1;
            float f2 = (float) ((i3 % 4) * 90);
            this.cornerTransforms[i2].reset();
            PointF pointF2 = this.pointF;
            if (i2 == 1) {
                pointF2.set(rectF2.right, rectF2.bottom);
            } else if (i2 == 2) {
                pointF2.set(rectF2.left, rectF2.bottom);
            } else if (i2 != 3) {
                pointF2.set(rectF2.right, rectF2.top);
            } else {
                pointF2.set(rectF2.left, rectF2.top);
            }
            Matrix matrix = this.cornerTransforms[i2];
            PointF pointF3 = this.pointF;
            matrix.setTranslate(pointF3.x, pointF3.y);
            this.cornerTransforms[i2].preRotate(f2);
            float[] fArr = this.scratch;
            C5157OooOOO oooOOO2 = this.cornerPaths[i2];
            fArr[0] = oooOOO2.eyd3OXAZgV;
            fArr[1] = oooOOO2.DxDJysLV5r;
            this.cornerTransforms[i2].mapPoints(fArr);
            this.edgeTransforms[i2].reset();
            Matrix matrix2 = this.edgeTransforms[i2];
            float[] fArr2 = this.scratch;
            matrix2.setTranslate(fArr2[0], fArr2[1]);
            this.edgeTransforms[i2].preRotate(f2);
            i2 = i3;
        }
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            float[] fArr3 = this.scratch;
            C5157OooOOO oooOOO3 = this.cornerPaths[i4];
            fArr3[c2] = oooOOO3.HISPj7KHQ7;
            fArr3[1] = oooOOO3.Wja3o2vx62;
            this.cornerTransforms[i4].mapPoints(fArr3);
            if (i4 == 0) {
                float[] fArr4 = this.scratch;
                path2.moveTo(fArr4[c2], fArr4[1]);
            } else {
                float[] fArr5 = this.scratch;
                path2.lineTo(fArr5[c2], fArr5[1]);
            }
            this.cornerPaths[i4].eyd3OXAZgV(this.cornerTransforms[i4], path2);
            if (oooO0o0 != null) {
                C5157OooOOO oooOOO4 = this.cornerPaths[i4];
                Matrix matrix3 = this.cornerTransforms[i4];
                C5165SJowARcXwM sJowARcXwM = (C5165SJowARcXwM) ((SJowARcXwM) oooO0o0).o0000OO;
                sJowARcXwM.containsIncompatibleShadowOp.set(i4, oooOOO4.DxDJysLV5r());
                sJowARcXwM.cornerShadowOperation[i4] = oooOOO4.BsUTWEAMAI(matrix3);
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            float[] fArr6 = this.scratch;
            C5157OooOOO oooOOO5 = this.cornerPaths[i4];
            fArr6[c2] = oooOOO5.eyd3OXAZgV;
            fArr6[1] = oooOOO5.DxDJysLV5r;
            this.cornerTransforms[i4].mapPoints(fArr6);
            float[] fArr7 = this.scratch2;
            C5157OooOOO oooOOO6 = this.cornerPaths[i6];
            fArr7[c2] = oooOOO6.HISPj7KHQ7;
            fArr7[1] = oooOOO6.Wja3o2vx62;
            this.cornerTransforms[i6].mapPoints(fArr7);
            float[] fArr8 = this.scratch;
            float f3 = fArr8[c2];
            float[] fArr9 = this.scratch2;
            float max = Math.max(((float) Math.hypot((double) (f3 - fArr9[c2]), (double) (fArr8[1] - fArr9[1]))) - 0.001f, 0.0f);
            float[] fArr10 = this.scratch;
            C5157OooOOO oooOOO7 = this.cornerPaths[i4];
            fArr10[c2] = oooOOO7.eyd3OXAZgV;
            fArr10[1] = oooOOO7.DxDJysLV5r;
            this.cornerTransforms[i4].mapPoints(fArr10);
            if (i4 == 1 || i4 == 3) {
                Math.abs(rectF.centerX() - this.scratch[c2]);
            } else {
                Math.abs(rectF.centerY() - this.scratch[1]);
            }
            this.shapePath.cWbN6pumKk(0.0f, 270.0f, 0.0f);
            if (i4 != 1) {
                c = 2;
                r7n8df4ovs = i4 != 2 ? i4 != 3 ? oooO0OO2.OooO00o : oooO0OO2.OyIbF7L6XB : oooO0OO2.OooO0OO;
            } else {
                c = 2;
                r7n8df4ovs = oooO0OO2.OooO0O0;
            }
            C5157OooOOO oooOOO8 = this.shapePath;
            r7n8df4ovs.getClass();
            oooOOO8.R7N8DF4OVS(max, 0.0f);
            this.edgePath.reset();
            this.shapePath.eyd3OXAZgV(this.edgeTransforms[i4], this.edgePath);
            if (!this.edgeIntersectionCheckEnabled || (!Wja3o2vx62(this.edgePath, i4) && !Wja3o2vx62(this.edgePath, i6))) {
                this.shapePath.eyd3OXAZgV(this.edgeTransforms[i4], path2);
            } else {
                Path path3 = this.edgePath;
                path3.op(path3, this.boundsPath, Path.Op.DIFFERENCE);
                float[] fArr11 = this.scratch;
                C5157OooOOO oooOOO9 = this.shapePath;
                fArr11[c2] = oooOOO9.HISPj7KHQ7;
                fArr11[1] = oooOOO9.Wja3o2vx62;
                this.edgeTransforms[i4].mapPoints(fArr11);
                Path path4 = this.overlappedEdgePath;
                float[] fArr12 = this.scratch;
                path4.moveTo(fArr12[c2], fArr12[1]);
                this.shapePath.eyd3OXAZgV(this.edgeTransforms[i4], this.overlappedEdgePath);
            }
            if (oooO0o0 != null) {
                C5157OooOOO oooOOO10 = this.shapePath;
                Matrix matrix4 = this.edgeTransforms[i4];
                C5165SJowARcXwM sJowARcXwM2 = (C5165SJowARcXwM) ((SJowARcXwM) oooO0o0).o0000OO;
                sJowARcXwM2.containsIncompatibleShadowOp.set(i4 + 4, oooOOO10.DxDJysLV5r());
                sJowARcXwM2.edgeShadowOperation[i4] = oooOOO10.BsUTWEAMAI(matrix4);
            }
            i4 = i5;
            char c3 = c;
            c2 = 0;
        }
        path.close();
        this.overlappedEdgePath.close();
        if (!this.overlappedEdgePath.isEmpty()) {
            path2.op(this.overlappedEdgePath, Path.Op.UNION);
        }
    }

    public final boolean Wja3o2vx62(Path path, int i) {
        this.cornerPath.reset();
        this.cornerPaths[i].eyd3OXAZgV(this.cornerTransforms[i], this.cornerPath);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.cornerPath.computeBounds(rectF, true);
        path.op(this.cornerPath, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
