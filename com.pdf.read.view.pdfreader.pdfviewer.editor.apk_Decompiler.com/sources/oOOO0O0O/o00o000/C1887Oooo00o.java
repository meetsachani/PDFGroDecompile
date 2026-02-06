package oOOO0O0O.o00O000;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Locale;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O000.Oooo00o  reason: case insensitive filesystem */
public final class C1887Oooo00o {
    private static final String FIELD_PITCH = Integer.toString(1, 36);
    private static final String FIELD_SPEED = Integer.toString(0, 36);
    public static final C1887Oooo00o eyd3OXAZgV = new C1887Oooo00o(1.0f, 1.0f);
    public final float HISPj7KHQ7;
    public final float Wja3o2vx62;
    private final int scaledUsPerMs;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1887Oooo00o(float f, float f2) {
        boolean z = false;
        C8253OooO0Oo.OooO0oo(f > 0.0f);
        C8253OooO0Oo.OooO0oo(f2 > 0.0f ? true : z);
        this.HISPj7KHQ7 = f;
        this.Wja3o2vx62 = f2;
        this.scaledUsPerMs = Math.round(f * 1000.0f);
    }

    public final long HISPj7KHQ7(long j) {
        return j * ((long) this.scaledUsPerMs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1887Oooo00o.class != obj.getClass()) {
            return false;
        }
        C1887Oooo00o oooo00o = (C1887Oooo00o) obj;
        return this.HISPj7KHQ7 == oooo00o.HISPj7KHQ7 && this.Wja3o2vx62 == oooo00o.Wja3o2vx62;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.Wja3o2vx62) + ((Float.floatToRawIntBits(this.HISPj7KHQ7) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.HISPj7KHQ7), Float.valueOf(this.Wja3o2vx62)};
        int i = C1919OooOo0o.HISPj7KHQ7;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
