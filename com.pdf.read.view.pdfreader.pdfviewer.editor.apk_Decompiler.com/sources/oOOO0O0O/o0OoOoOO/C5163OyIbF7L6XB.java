package oOOO0O0O.o0OoOooO;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OoOooO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5163OyIbF7L6XB implements C5168eyd3OXAZgV {
    private final float percent;

    public C5163OyIbF7L6XB(float f) {
        this.percent = f;
    }

    public final float HISPj7KHQ7(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.percent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5163OyIbF7L6XB)) {
            return false;
        }
        return this.percent == ((C5163OyIbF7L6XB) obj).percent;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.percent)});
    }
}
