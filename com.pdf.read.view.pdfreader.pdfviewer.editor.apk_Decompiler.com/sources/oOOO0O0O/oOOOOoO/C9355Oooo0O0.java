package oOOO0O0O.oOOOOoo;

import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.Oooo0O0  reason: case insensitive filesystem */
public final class C9355Oooo0O0 implements C9353Oooo00O {
    private final String token;

    public C9355Oooo0O0(String str) {
        if (C7545DxDJysLV5r.eyd3OXAZgV(str)) {
            C7543eyd3OXAZgV.DxDJysLV5r("JwtIdentity", "A null or empty JWT was specified. This will not work. Please check your initialisation of JwtIdentity!", new Object[0]);
        }
        this.token = str;
    }

    public final String HISPj7KHQ7() {
        return this.token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9355Oooo0O0.class != obj.getClass()) {
            return false;
        }
        String str = this.token;
        String str2 = ((C9355Oooo0O0) obj).token;
        return str == null ? str2 == null : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.token;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
