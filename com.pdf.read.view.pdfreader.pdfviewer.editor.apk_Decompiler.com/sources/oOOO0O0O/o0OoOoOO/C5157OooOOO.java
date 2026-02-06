package oOOO0O0O.o0OoOooO;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0OoOooO.OooOOO  reason: case insensitive filesystem */
public final class C5157OooOOO {
    private static final float ANGLE_UP = 270.0f;
    public float BsUTWEAMAI;
    public float DxDJysLV5r;
    public float HISPj7KHQ7;
    public float R7N8DF4OVS;
    public float Wja3o2vx62;
    private boolean containsIncompatibleShadowOp;
    public float eyd3OXAZgV;
    private final List<C5156OooOO0o> operations = new ArrayList();
    private final List<C5158OooOOO0> shadowCompatOperations = new ArrayList();

    public C5157OooOOO() {
        cWbN6pumKk(0.0f, ANGLE_UP, 0.0f);
    }

    public final C5152OooO0oO BsUTWEAMAI(Matrix matrix) {
        Wja3o2vx62(this.R7N8DF4OVS);
        return new C5152OooO0oO(new ArrayList(this.shadowCompatOperations), new Matrix(matrix));
    }

    public final boolean DxDJysLV5r() {
        return this.containsIncompatibleShadowOp;
    }

    public final void HISPj7KHQ7(float f, float f2) {
        C5154OooOO0 oooOO0 = new C5154OooOO0(0.0f, 0.0f, f, f2);
        oooOO0.R7N8DF4OVS = 180.0f;
        oooOO0.cWbN6pumKk = 90.0f;
        this.operations.add(oooOO0);
        C5153OooO0oo oooO0oo = new C5153OooO0oo(oooOO0);
        Wja3o2vx62(180.0f);
        this.shadowCompatOperations.add(oooO0oo);
        this.BsUTWEAMAI = ANGLE_UP;
        double d = (double) ANGLE_UP;
        this.eyd3OXAZgV = (((f - 0.0f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))) + ((0.0f + f) * 0.5f);
        this.DxDJysLV5r = (((f2 - 0.0f) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))) + ((0.0f + f2) * 0.5f);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0OoOooO.OooOO0o, oOOO0O0O.o0OoOooO.OooOO0O] */
    public final void R7N8DF4OVS(float f, float f2) {
        ? oooOO0o = new C5156OooOO0o();
        oooOO0o.x = f;
        oooOO0o.y = f2;
        this.operations.add(oooOO0o);
        C5145OooO oooO = new C5145OooO(oooOO0o, this.eyd3OXAZgV, this.DxDJysLV5r);
        float Wja3o2vx622 = oooO.Wja3o2vx62() + ANGLE_UP;
        float Wja3o2vx623 = oooO.Wja3o2vx62() + ANGLE_UP;
        Wja3o2vx62(Wja3o2vx622);
        this.shadowCompatOperations.add(oooO);
        this.BsUTWEAMAI = Wja3o2vx623;
        this.eyd3OXAZgV = f;
        this.DxDJysLV5r = f2;
    }

    public final void Wja3o2vx62(float f) {
        float f2 = this.BsUTWEAMAI;
        if (f2 != f) {
            float f3 = ((f - f2) + 360.0f) % 360.0f;
            if (f3 <= 180.0f) {
                float f4 = this.eyd3OXAZgV;
                float f5 = this.DxDJysLV5r;
                C5154OooOO0 oooOO0 = new C5154OooOO0(f4, f5, f4, f5);
                oooOO0.R7N8DF4OVS = this.BsUTWEAMAI;
                oooOO0.cWbN6pumKk = f3;
                this.shadowCompatOperations.add(new C5153OooO0oo(oooOO0));
                this.BsUTWEAMAI = f;
            }
        }
    }

    public final void cWbN6pumKk(float f, float f2, float f3) {
        this.HISPj7KHQ7 = 0.0f;
        this.Wja3o2vx62 = f;
        this.eyd3OXAZgV = 0.0f;
        this.DxDJysLV5r = f;
        this.BsUTWEAMAI = f2;
        this.R7N8DF4OVS = (f2 + f3) % 360.0f;
        this.operations.clear();
        this.shadowCompatOperations.clear();
        this.containsIncompatibleShadowOp = false;
    }

    public final void eyd3OXAZgV(Matrix matrix, Path path) {
        int size = this.operations.size();
        for (int i = 0; i < size; i++) {
            this.operations.get(i).HISPj7KHQ7(matrix, path);
        }
    }
}
