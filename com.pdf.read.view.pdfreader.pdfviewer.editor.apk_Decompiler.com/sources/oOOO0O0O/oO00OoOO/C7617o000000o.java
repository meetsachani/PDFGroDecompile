package oOOO0O0O.oO00ooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.o000000o  reason: case insensitive filesystem */
public final class C7617o000000o {
    private final Object config;
    private final C7622o0000oO status;

    public C7617o000000o(Object obj) {
        this.config = obj;
        this.status = null;
    }

    public final Object HISPj7KHQ7() {
        return this.config;
    }

    public final C7622o0000oO Wja3o2vx62() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7617o000000o.class != obj.getClass()) {
            return false;
        }
        C7617o000000o o000000o = (C7617o000000o) obj;
        return C4651Wja3o2vx62.OooOo00(this.status, o000000o.status) && C4651Wja3o2vx62.OooOo00(this.config, o000000o.config);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.config});
    }

    public final String toString() {
        if (this.config != null) {
            C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
            o000oOoO.eyd3OXAZgV(this.config, "config");
            return o000oOoO.toString();
        }
        C5376OooOOO0 o000oOoO2 = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO2.eyd3OXAZgV(this.status, "error");
        return o000oOoO2.toString();
    }

    public C7617o000000o(C7622o0000oO o0000oo) {
        this.config = null;
        C5505OooOOO0.OoooO0O(o0000oo, "status");
        this.status = o0000oo;
        C5505OooOOO0.Oooo0o0(o0000oo, "cannot use OK status: %s", !o0000oo.OooO00o());
    }
}
