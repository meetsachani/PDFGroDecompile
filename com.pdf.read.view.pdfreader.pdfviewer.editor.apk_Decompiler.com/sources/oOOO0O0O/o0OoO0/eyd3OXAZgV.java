package oOOO0O0O.o0OoO0;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

public final class eyd3OXAZgV extends Property {
    private final Matrix matrix = new Matrix();

    public eyd3OXAZgV() {
        super(Matrix.class, "imageMatrixProperty");
    }

    public final Object get(Object obj) {
        this.matrix.set(((ImageView) obj).getImageMatrix());
        return this.matrix;
    }

    public final void set(Object obj, Object obj2) {
        ((ImageView) obj).setImageMatrix((Matrix) obj2);
    }
}
