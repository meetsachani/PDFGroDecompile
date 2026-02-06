package oOOO0O0O.oO0ooOO0;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooOO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8762eyd3OXAZgV {
    private final long duration = 100;
    @NotNull
    private final TimeUnit timeUnit;

    public C8762eyd3OXAZgV(TimeUnit timeUnit2) {
        C8255OooO0o0.OooOOO0(timeUnit2, "timeUnit");
        this.timeUnit = timeUnit2;
    }

    public final long HISPj7KHQ7() {
        return this.duration;
    }

    public final TimeUnit Wja3o2vx62() {
        return this.timeUnit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8762eyd3OXAZgV)) {
            return false;
        }
        C8762eyd3OXAZgV eyd3oxazgv = (C8762eyd3OXAZgV) obj;
        return this.duration == eyd3oxazgv.duration && this.timeUnit == eyd3oxazgv.timeUnit;
    }

    public final int hashCode() {
        return this.timeUnit.hashCode() + (Long.hashCode(this.duration) * 31);
    }

    public final String toString() {
        return "Emitter(duration=" + this.duration + ", timeUnit=" + this.timeUnit + ')';
    }
}
