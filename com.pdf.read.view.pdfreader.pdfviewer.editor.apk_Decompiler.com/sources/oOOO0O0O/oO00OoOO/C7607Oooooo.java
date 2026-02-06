package oOOO0O0O.oO00ooOo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.Oooooo  reason: case insensitive filesystem */
public final class C7607Oooooo {
    private final List<C7578OooOoOO> addresses;
    private final C7616eyd3OXAZgV attributes;
    private final Object loadBalancingPolicyConfig;

    public C7607Oooooo(List list, C7616eyd3OXAZgV eyd3oxazgv, Object obj) {
        C5505OooOOO0.OoooO0O(list, "addresses");
        this.addresses = Collections.unmodifiableList(new ArrayList(list));
        C5505OooOOO0.OoooO0O(eyd3oxazgv, "attributes");
        this.attributes = eyd3oxazgv;
        this.loadBalancingPolicyConfig = obj;
    }

    public final C7608Oooooo0 DxDJysLV5r() {
        C7608Oooooo0 oooooo0 = new C7608Oooooo0();
        oooooo0.Wja3o2vx62(this.addresses);
        oooooo0.eyd3OXAZgV(this.attributes);
        oooooo0.DxDJysLV5r(this.loadBalancingPolicyConfig);
        return oooooo0;
    }

    public final List HISPj7KHQ7() {
        return this.addresses;
    }

    public final C7616eyd3OXAZgV Wja3o2vx62() {
        return this.attributes;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7607Oooooo)) {
            return false;
        }
        C7607Oooooo oooooo = (C7607Oooooo) obj;
        return C4651Wja3o2vx62.OooOo00(this.addresses, oooooo.addresses) && C4651Wja3o2vx62.OooOo00(this.attributes, oooooo.attributes) && C4651Wja3o2vx62.OooOo00(this.loadBalancingPolicyConfig, oooooo.loadBalancingPolicyConfig);
    }

    public final Object eyd3OXAZgV() {
        return this.loadBalancingPolicyConfig;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.addresses, this.attributes, this.loadBalancingPolicyConfig});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.addresses, "addresses");
        o000oOoO.eyd3OXAZgV(this.attributes, "attributes");
        o000oOoO.eyd3OXAZgV(this.loadBalancingPolicyConfig, "loadBalancingPolicyConfig");
        return o000oOoO.toString();
    }
}
