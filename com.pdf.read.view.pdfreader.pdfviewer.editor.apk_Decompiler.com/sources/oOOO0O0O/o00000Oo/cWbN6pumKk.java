package oOOO0O0O.o00000Oo;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import oOOO0O0O.o00000OO.BsUTWEAMAI;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.HISPj7KHQ7;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements C1101OooOoO {
    private final Path internalPath;
    private final Matrix mMatrix = new Matrix();
    private final float[] radii = new float[8];
    private final RectF rectF = new RectF();

    public cWbN6pumKk(Path path) {
        C8255OooO0o0.OooOOO0(path, "internalPath");
        this.internalPath = path;
    }

    public final void BsUTWEAMAI() {
        this.internalPath.close();
    }

    public final void DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "roundRect");
        this.rectF.set(bsUTWEAMAI.BsUTWEAMAI(), bsUTWEAMAI.cWbN6pumKk(), bsUTWEAMAI.R7N8DF4OVS(), bsUTWEAMAI.HISPj7KHQ7());
        this.radii[0] = HISPj7KHQ7.eyd3OXAZgV(bsUTWEAMAI.SJowARcXwM());
        this.radii[1] = HISPj7KHQ7.DxDJysLV5r(bsUTWEAMAI.SJowARcXwM());
        this.radii[2] = HISPj7KHQ7.eyd3OXAZgV(bsUTWEAMAI.OyIbF7L6XB());
        this.radii[3] = HISPj7KHQ7.DxDJysLV5r(bsUTWEAMAI.OyIbF7L6XB());
        this.radii[4] = HISPj7KHQ7.eyd3OXAZgV(bsUTWEAMAI.eyd3OXAZgV());
        this.radii[5] = HISPj7KHQ7.DxDJysLV5r(bsUTWEAMAI.eyd3OXAZgV());
        this.radii[6] = HISPj7KHQ7.eyd3OXAZgV(bsUTWEAMAI.Wja3o2vx62());
        this.radii[7] = HISPj7KHQ7.DxDJysLV5r(bsUTWEAMAI.Wja3o2vx62());
        this.internalPath.addRoundRect(this.rectF, this.radii, Path.Direction.CCW);
    }

    public final void OooO(float f, float f2, float f3, float f4) {
        this.internalPath.rQuadTo(f, f2, f3, f4);
    }

    public final boolean OooO00o() {
        return this.internalPath.isEmpty();
    }

    public final void OooO0O0(float f, float f2) {
        this.internalPath.lineTo(f, f2);
    }

    public final void OooO0OO(float f, float f2) {
        this.internalPath.moveTo(f, f2);
    }

    public final boolean OooO0Oo(C1101OooOoO oooOoO, C1101OooOoO oooOoO2, int i) {
        C8255OooO0o0.OooOOO0(oooOoO, "path1");
        C8255OooO0o0.OooOOO0(oooOoO2, "path2");
        Path.Op op = i == C1106OooOooO.Difference ? Path.Op.DIFFERENCE : i == C1106OooOooO.Intersect ? Path.Op.INTERSECT : i == C1106OooOooO.ReverseDifference ? Path.Op.REVERSE_DIFFERENCE : i == C1106OooOooO.Union ? Path.Op.UNION : Path.Op.XOR;
        Path path = this.internalPath;
        if (oooOoO instanceof cWbN6pumKk) {
            Path path2 = ((cWbN6pumKk) oooOoO).internalPath;
            if (oooOoO2 instanceof cWbN6pumKk) {
                return path.op(path2, ((cWbN6pumKk) oooOoO2).internalPath, op);
            }
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void OooO0o(float f, float f2, float f3, float f4, float f5, float f6) {
        this.internalPath.rCubicTo(f, f2, f3, f4, f5, f6);
    }

    public final void OooO0o0(float f, float f2, float f3, float f4) {
        this.internalPath.quadTo(f, f2, f3, f4);
    }

    public final void OooO0oO(float f, float f2) {
        this.internalPath.rLineTo(f, f2);
    }

    public final void OooO0oo(float f, float f2) {
        this.internalPath.rMoveTo(f, f2);
    }

    public final void OooOO0() {
        this.internalPath.reset();
    }

    public final void OooOO0O(int i) {
        this.internalPath.setFillType(i == C1105OooOoo0.EvenOdd ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void OooOO0o(long j) {
        this.mMatrix.reset();
        this.mMatrix.setTranslate(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j));
        this.internalPath.transform(this.mMatrix);
    }

    public final boolean OyIbF7L6XB() {
        return this.internalPath.isConvex();
    }

    public final void R7N8DF4OVS(float f, float f2, float f3, float f4, float f5, float f6) {
        this.internalPath.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final Path SJowARcXwM() {
        return this.internalPath;
    }

    public final void Wja3o2vx62(C1101OooOoO oooOoO, long j) {
        C8255OooO0o0.OooOOO0(oooOoO, "path");
        Path path = this.internalPath;
        if (oooOoO instanceof cWbN6pumKk) {
            path.addPath(((cWbN6pumKk) oooOoO).internalPath, eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j));
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final DxDJysLV5r cWbN6pumKk() {
        this.internalPath.computeBounds(this.rectF, true);
        RectF rectF2 = this.rectF;
        return new DxDJysLV5r(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
    }

    public final void eyd3OXAZgV(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "rect");
        if (!(!Float.isNaN(dxDJysLV5r.OyIbF7L6XB()))) {
            throw new IllegalStateException("Rect.left is NaN".toString());
        } else if (!(!Float.isNaN(dxDJysLV5r.OooO0O0()))) {
            throw new IllegalStateException("Rect.top is NaN".toString());
        } else if (!(!Float.isNaN(dxDJysLV5r.OooO00o()))) {
            throw new IllegalStateException("Rect.right is NaN".toString());
        } else if (!Float.isNaN(dxDJysLV5r.DxDJysLV5r())) {
            this.rectF.set(new RectF(dxDJysLV5r.OyIbF7L6XB(), dxDJysLV5r.OooO0O0(), dxDJysLV5r.OooO00o(), dxDJysLV5r.DxDJysLV5r()));
            this.internalPath.addRect(this.rectF, Path.Direction.CCW);
        } else {
            throw new IllegalStateException("Rect.bottom is NaN".toString());
        }
    }
}
