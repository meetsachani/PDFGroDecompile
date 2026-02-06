package oOOO0O0O.o0OoOooO;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OoOooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5166Wja3o2vx62 implements C5168eyd3OXAZgV {
    private final float adjustment;
    private final C5168eyd3OXAZgV other;

    public C5166Wja3o2vx62(float f, C5168eyd3OXAZgV eyd3oxazgv) {
        while (eyd3oxazgv instanceof C5166Wja3o2vx62) {
            eyd3oxazgv = ((C5166Wja3o2vx62) eyd3oxazgv).other;
            f += ((C5166Wja3o2vx62) eyd3oxazgv).adjustment;
        }
        this.other = eyd3oxazgv;
        this.adjustment = f;
    }

    public final float HISPj7KHQ7(RectF rectF) {
        return Math.max(0.0f, this.other.HISPj7KHQ7(rectF) + this.adjustment);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5166Wja3o2vx62)) {
            return false;
        }
        C5166Wja3o2vx62 wja3o2vx62 = (C5166Wja3o2vx62) obj;
        return this.other.equals(wja3o2vx62.other) && this.adjustment == wja3o2vx62.adjustment;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.other, Float.valueOf(this.adjustment)});
    }
}
