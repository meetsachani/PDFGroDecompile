package oOOO0O0O.o0OoOooO;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OoOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5144HISPj7KHQ7 implements C5168eyd3OXAZgV {
    private final float size;

    public C5144HISPj7KHQ7(float f) {
        this.size = f;
    }

    public final float HISPj7KHQ7(RectF rectF) {
        return this.size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5144HISPj7KHQ7)) {
            return false;
        }
        return this.size == ((C5144HISPj7KHQ7) obj).size;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.size)});
    }
}
