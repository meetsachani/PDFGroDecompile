package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Locale;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class o00Ooo implements C4143OooO0O0 {
    private static final int FIELD_PITCH = 1;
    private static final int FIELD_SPEED = 0;
    public static final o00Ooo o0000OOO = new o00Ooo(1.0f, 1.0f);
    public final float o0000OO;
    public final float o0000OO0;
    private final int scaledUsPerMs;

    public o00Ooo(float f, float f2) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(f > 0.0f);
        C3607eyd3OXAZgV.OooO00o(f2 > 0.0f ? true : z);
        this.o0000OO0 = f;
        this.o0000OO = f2;
        this.scaledUsPerMs = Math.round(f * 1000.0f);
    }

    public final long HISPj7KHQ7(long j) {
        return j * ((long) this.scaledUsPerMs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o00Ooo.class != obj.getClass()) {
            return false;
        }
        o00Ooo o00ooo = (o00Ooo) obj;
        return this.o0000OO0 == o00ooo.o0000OO0 && this.o0000OO == o00ooo.o0000OO;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.o0000OO) + ((Float.floatToRawIntBits(this.o0000OO0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(Integer.toString(0, 36), this.o0000OO0);
        bundle.putFloat(Integer.toString(1, 36), this.o0000OO);
        return bundle;
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.o0000OO0), Float.valueOf(this.o0000OO)};
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
