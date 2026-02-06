package oOOO0O0O.o0OO0O0O;

import com.fasterxml.jackson.core.JsonParseException;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.moloco.sdk.internal.C6857OooO0Oo;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO0O0.HISPj7KHQ7;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public final class eyd3OXAZgV extends C6857OooO0Oo {
    public String BsUTWEAMAI;
    public int DxDJysLV5r;
    public final BsUTWEAMAI R7N8DF4OVS;
    public final eyd3OXAZgV SJowARcXwM;
    public int cWbN6pumKk;
    public eyd3OXAZgV eyd3OXAZgV;

    public eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv, BsUTWEAMAI bsUTWEAMAI, int i, int i2, int i3) {
        this.SJowARcXwM = eyd3oxazgv;
        this.R7N8DF4OVS = bsUTWEAMAI;
        this.Wja3o2vx62 = i;
        this.cWbN6pumKk = i2;
        this.DxDJysLV5r = i3;
        this.HISPj7KHQ7 = -1;
    }

    public final eyd3OXAZgV BsUTWEAMAI(int i, int i2) {
        eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        BsUTWEAMAI bsUTWEAMAI = null;
        if (eyd3oxazgv == null) {
            BsUTWEAMAI bsUTWEAMAI2 = this.R7N8DF4OVS;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI = new BsUTWEAMAI(bsUTWEAMAI2.o0000Oo0);
            }
            eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(this, bsUTWEAMAI, 1, i, i2);
            this.eyd3OXAZgV = eyd3oxazgv2;
            return eyd3oxazgv2;
        }
        eyd3oxazgv.Wja3o2vx62 = 1;
        eyd3oxazgv.HISPj7KHQ7 = -1;
        eyd3oxazgv.cWbN6pumKk = i;
        eyd3oxazgv.DxDJysLV5r = i2;
        eyd3oxazgv.BsUTWEAMAI = null;
        BsUTWEAMAI bsUTWEAMAI3 = eyd3oxazgv.R7N8DF4OVS;
        if (bsUTWEAMAI3 == null) {
            return eyd3oxazgv;
        }
        bsUTWEAMAI3.o0000OO = null;
        bsUTWEAMAI3.o0000OOO = null;
        bsUTWEAMAI3.o0000OOo = null;
        return eyd3oxazgv;
    }

    public final eyd3OXAZgV R7N8DF4OVS(int i, int i2) {
        eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        BsUTWEAMAI bsUTWEAMAI = null;
        if (eyd3oxazgv == null) {
            BsUTWEAMAI bsUTWEAMAI2 = this.R7N8DF4OVS;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI = new BsUTWEAMAI(bsUTWEAMAI2.o0000Oo0);
            }
            eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(this, bsUTWEAMAI, 2, i, i2);
            this.eyd3OXAZgV = eyd3oxazgv2;
            return eyd3oxazgv2;
        }
        eyd3oxazgv.Wja3o2vx62 = 2;
        eyd3oxazgv.HISPj7KHQ7 = -1;
        eyd3oxazgv.cWbN6pumKk = i;
        eyd3oxazgv.DxDJysLV5r = i2;
        eyd3oxazgv.BsUTWEAMAI = null;
        BsUTWEAMAI bsUTWEAMAI3 = eyd3oxazgv.R7N8DF4OVS;
        if (bsUTWEAMAI3 != null) {
            bsUTWEAMAI3.o0000OO = null;
            bsUTWEAMAI3.o0000OOO = null;
            bsUTWEAMAI3.o0000OOo = null;
        }
        return eyd3oxazgv;
    }

    public final void cWbN6pumKk(String str) {
        this.BsUTWEAMAI = str;
        BsUTWEAMAI bsUTWEAMAI = this.R7N8DF4OVS;
        if (bsUTWEAMAI != null && bsUTWEAMAI.OooO0OO(str)) {
            Object obj = bsUTWEAMAI.o0000Oo0;
            throw new JsonParseException(obj instanceof C4741eyd3OXAZgV ? (C4736DxDJysLV5r) obj : null, C2371HISPj7KHQ7.OooOOO0("Duplicate field '", str, "'").toString());
        }
    }

    public final String toString() {
        char c;
        char c2;
        StringBuilder sb = new StringBuilder(64);
        int i = this.Wja3o2vx62;
        if (i != 0) {
            if (i == 1) {
                sb.append('[');
                int i2 = this.HISPj7KHQ7;
                if (i2 < 0) {
                    i2 = 0;
                }
                sb.append(i2);
                c = ']';
            } else if (i == 2) {
                sb.append('{');
                if (this.BsUTWEAMAI != null) {
                    c2 = '\"';
                    sb.append('\"');
                    HISPj7KHQ7.HISPj7KHQ7(sb, this.BsUTWEAMAI);
                } else {
                    c2 = '?';
                }
                sb.append(c2);
                c = '}';
            }
            sb.append(c);
        } else {
            sb.append(RemoteSettings.FORWARD_SLASH_STRING);
        }
        return sb.toString();
    }
}
