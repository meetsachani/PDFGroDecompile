package oOOO0O0O.o000O0o;

public final class R7N8DF4OVS {
    /* access modifiers changed from: private */
    public static final R7N8DF4OVS Default = new R7N8DF4OVS(DxDJysLV5r.Proportional, BsUTWEAMAI.Both);
    private final int alignment;
    private final int trim;

    public R7N8DF4OVS(int i, int i2) {
        this.alignment = i;
        this.trim = i2;
    }

    public final int Wja3o2vx62() {
        return this.alignment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        int i = this.alignment;
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        int i2 = r7n8df4ovs.alignment;
        int i3 = DxDJysLV5r.HISPj7KHQ7;
        return i == i2 && this.trim == r7n8df4ovs.trim;
    }

    public final int eyd3OXAZgV() {
        return this.trim;
    }

    public final int hashCode() {
        int i = this.alignment;
        int i2 = DxDJysLV5r.HISPj7KHQ7;
        return Integer.hashCode(this.trim) + (Integer.hashCode(i) * 31);
    }

    public final String toString() {
        return "LineHeightStyle(alignment=" + DxDJysLV5r.eyd3OXAZgV(this.alignment) + ", trim=" + BsUTWEAMAI.Wja3o2vx62(this.trim) + ')';
    }
}
