package oOOO0O0O.o0OoOooO;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: oOOO0O0O.o0OoOooO.OooOO0  reason: case insensitive filesystem */
public final class C5154OooOO0 extends C5156OooOO0o {
    private static final RectF rectF = new RectF();
    public final float BsUTWEAMAI;
    public final float DxDJysLV5r;
    public float R7N8DF4OVS;
    public final float Wja3o2vx62;
    public float cWbN6pumKk;
    public final float eyd3OXAZgV;

    public C5154OooOO0(float f, float f2, float f3, float f4) {
        this.Wja3o2vx62 = f;
        this.eyd3OXAZgV = f2;
        this.DxDJysLV5r = f3;
        this.BsUTWEAMAI = f4;
    }

    public final void HISPj7KHQ7(Matrix matrix, Path path) {
        Matrix matrix2 = this.HISPj7KHQ7;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF2 = rectF;
        rectF2.set(this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI);
        path.arcTo(rectF2, this.R7N8DF4OVS, this.cWbN6pumKk, false);
        path.transform(matrix);
    }
}
