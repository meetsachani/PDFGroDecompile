package oOOO0O0O.o0OoOooO;

import android.graphics.Matrix;
import android.graphics.Path;

/* renamed from: oOOO0O0O.o0OoOooO.OooOO0O  reason: case insensitive filesystem */
public final class C5155OooOO0O extends C5156OooOO0o {
    /* access modifiers changed from: private */
    public float x;
    /* access modifiers changed from: private */
    public float y;

    public final void HISPj7KHQ7(Matrix matrix, Path path) {
        Matrix matrix2 = this.HISPj7KHQ7;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.x, this.y);
        path.transform(matrix);
    }
}
