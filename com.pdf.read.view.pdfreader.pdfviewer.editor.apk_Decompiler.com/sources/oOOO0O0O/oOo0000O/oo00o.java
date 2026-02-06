package oOOO0O0O.oOo0000O;

import java.util.Arrays;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class oo00o {
    private final String policyName;
    private final Map<String, ?> rawConfigValue;

    public oo00o(String str, Map map) {
        C5505OooOOO0.OoooO0O(str, "policyName");
        this.policyName = str;
        C5505OooOOO0.OoooO0O(map, "rawConfigValue");
        this.rawConfigValue = map;
    }

    public final String HISPj7KHQ7() {
        return this.policyName;
    }

    public final Map Wja3o2vx62() {
        return this.rawConfigValue;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oo00o)) {
            return false;
        }
        oo00o oo00o = (oo00o) obj;
        return this.policyName.equals(oo00o.policyName) && this.rawConfigValue.equals(oo00o.rawConfigValue);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.policyName, this.rawConfigValue});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.policyName, "policyName");
        o000oOoO.eyd3OXAZgV(this.rawConfigValue, "rawConfigValue");
        return o000oOoO.toString();
    }
}
