package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class o00O0O extends o0OO00O {
    private static final int FIELD_PERCENT = 1;
    private static final int TYPE = 1;
    private final float percent;

    public o00O0O() {
        this.percent = -1.0f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o00O0O) && this.percent == ((o00O0O) obj).percent;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.percent)});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), 1);
        bundle.putFloat(Integer.toString(1, 36), this.percent);
        return bundle;
    }

    public o00O0O(float f) {
        C3607eyd3OXAZgV.OooO0O0(f >= 0.0f && f <= 100.0f, "percent must be in the range of [0, 100]");
        this.percent = f;
    }
}
