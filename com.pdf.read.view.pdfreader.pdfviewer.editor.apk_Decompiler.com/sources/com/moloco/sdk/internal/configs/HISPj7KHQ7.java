package com.moloco.sdk.internal.configs;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    public final String HISPj7KHQ7;
    public final int Wja3o2vx62;

    public HISPj7KHQ7(String str, int i) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, hISPj7KHQ7.HISPj7KHQ7) && this.Wja3o2vx62 == hISPj7KHQ7.Wja3o2vx62;
    }

    public final int hashCode() {
        return Integer.hashCode(this.Wja3o2vx62) + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperationalMetricsConfig(reportingUrl=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", pollingIntervalSeconds=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.Wja3o2vx62, ')');
    }
}
