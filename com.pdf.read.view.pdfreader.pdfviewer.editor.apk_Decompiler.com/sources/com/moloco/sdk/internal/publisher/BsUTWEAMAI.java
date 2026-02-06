package com.moloco.sdk.internal.publisher;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.time.DurationUnit;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;

public final class BsUTWEAMAI {
    public final Map HISPj7KHQ7;
    public final long Wja3o2vx62;

    public BsUTWEAMAI() {
        long j;
        s[] values = s.values();
        int Wja3o2vx622 = C8190OooOoO0.Wja3o2vx62(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx622 < 16 ? 16 : Wja3o2vx622);
        for (s sVar : values) {
            switch (DxDJysLV5r.HISPj7KHQ7[sVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    j = C8328eyd3OXAZgV.cWbN6pumKk(5, DurationUnit.SECONDS);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    j = C8328eyd3OXAZgV.cWbN6pumKk(15, DurationUnit.SECONDS);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put(sVar, new C8326HISPj7KHQ7(j));
        }
        long cWbN6pumKk = C8328eyd3OXAZgV.cWbN6pumKk(5, DurationUnit.SECONDS);
        this.HISPj7KHQ7 = linkedHashMap;
        this.Wja3o2vx62 = cWbN6pumKk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        if (!C8255OooO0o0.OooO0o(this.HISPj7KHQ7, bsUTWEAMAI.HISPj7KHQ7)) {
            return false;
        }
        int i = C8326HISPj7KHQ7.o0000OO0;
        return this.Wja3o2vx62 == bsUTWEAMAI.Wja3o2vx62;
    }

    public final int hashCode() {
        int i = C8326HISPj7KHQ7.o0000OO0;
        return Long.hashCode(this.Wja3o2vx62) + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        return "AdCreatorConfiguration(adTimeouts=" + this.HISPj7KHQ7 + ", defaultTimeoutDuration=" + C8326HISPj7KHQ7.OooO0O0(this.Wja3o2vx62) + ')';
    }
}
