package oOOO0O0O.Oooooo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.Oooooo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1039R7N8DF4OVS {
    private final int end;
    private final int start;

    public C1039R7N8DF4OVS(int i, int i2) {
        this.start = i;
        this.end = i2;
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (i2 < i) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final int HISPj7KHQ7() {
        return this.end;
    }

    public final int Wja3o2vx62() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1039R7N8DF4OVS)) {
            return false;
        }
        C1039R7N8DF4OVS r7n8df4ovs = (C1039R7N8DF4OVS) obj;
        return this.start == r7n8df4ovs.start && this.end == r7n8df4ovs.end;
    }

    public final int hashCode() {
        return Integer.hashCode(this.end) + (Integer.hashCode(this.start) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.start);
        sb.append(", end=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.end, ')');
    }
}
