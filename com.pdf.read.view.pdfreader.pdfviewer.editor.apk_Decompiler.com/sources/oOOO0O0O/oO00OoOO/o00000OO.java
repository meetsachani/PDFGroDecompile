package oOOO0O0O.oO00ooOo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o00000OO {
    private final List<C7578OooOoOO> addresses;
    private final C7616eyd3OXAZgV attributes;
    private final C7617o000000o serviceConfig;

    public o00000OO(List list, C7616eyd3OXAZgV eyd3oxazgv, C7617o000000o o000000o) {
        this.addresses = Collections.unmodifiableList(new ArrayList(list));
        C5505OooOOO0.OoooO0O(eyd3oxazgv, "attributes");
        this.attributes = eyd3oxazgv;
        this.serviceConfig = o000000o;
    }

    public final o00000O DxDJysLV5r() {
        o00000O o00000o = new o00000O();
        o00000o.Wja3o2vx62(this.addresses);
        o00000o.eyd3OXAZgV(this.attributes);
        o00000o.DxDJysLV5r(this.serviceConfig);
        return o00000o;
    }

    public final List HISPj7KHQ7() {
        return this.addresses;
    }

    public final C7616eyd3OXAZgV Wja3o2vx62() {
        return this.attributes;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o00000OO)) {
            return false;
        }
        o00000OO o00000oo = (o00000OO) obj;
        return C4651Wja3o2vx62.OooOo00(this.addresses, o00000oo.addresses) && C4651Wja3o2vx62.OooOo00(this.attributes, o00000oo.attributes) && C4651Wja3o2vx62.OooOo00(this.serviceConfig, o00000oo.serviceConfig);
    }

    public final C7617o000000o eyd3OXAZgV() {
        return this.serviceConfig;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.addresses, this.attributes, this.serviceConfig});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.addresses, "addresses");
        o000oOoO.eyd3OXAZgV(this.attributes, "attributes");
        o000oOoO.eyd3OXAZgV(this.serviceConfig, "serviceConfig");
        return o000oOoO.toString();
    }
}
