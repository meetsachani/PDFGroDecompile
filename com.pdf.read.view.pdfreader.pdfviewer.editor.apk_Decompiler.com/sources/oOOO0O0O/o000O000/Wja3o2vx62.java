package oOOO0O0O.o000O000;

import android.text.style.MetricAffectingSpan;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    private final int end;
    private final Object span;
    private final int start;

    public Wja3o2vx62(MetricAffectingSpan metricAffectingSpan, int i, int i2) {
        this.span = metricAffectingSpan;
        this.start = i;
        this.end = i2;
    }

    public final Object HISPj7KHQ7() {
        return this.span;
    }

    public final int Wja3o2vx62() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.span, wja3o2vx62.span) && this.start == wja3o2vx62.start && this.end == wja3o2vx62.end;
    }

    public final int eyd3OXAZgV() {
        return this.end;
    }

    public final int hashCode() {
        return Integer.hashCode(this.end) + C0810OooO0o.Wja3o2vx62(this.start, this.span.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanRange(span=");
        sb.append(this.span);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.end, ')');
    }
}
