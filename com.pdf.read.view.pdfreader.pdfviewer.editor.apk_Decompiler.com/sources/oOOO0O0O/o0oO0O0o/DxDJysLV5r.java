package oOOO0O0O.o0OO0O0O;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.moloco.sdk.internal.C6857OooO0Oo;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public final class DxDJysLV5r extends C6857OooO0Oo {
    public final BsUTWEAMAI BsUTWEAMAI;
    public String DxDJysLV5r;
    public boolean R7N8DF4OVS;
    public final DxDJysLV5r cWbN6pumKk;
    public DxDJysLV5r eyd3OXAZgV;

    public DxDJysLV5r(int i, DxDJysLV5r dxDJysLV5r, BsUTWEAMAI bsUTWEAMAI) {
        this.Wja3o2vx62 = i;
        this.cWbN6pumKk = dxDJysLV5r;
        this.BsUTWEAMAI = bsUTWEAMAI;
        this.HISPj7KHQ7 = -1;
    }

    public final int BsUTWEAMAI(String str) {
        if (this.R7N8DF4OVS) {
            return 4;
        }
        this.R7N8DF4OVS = true;
        this.DxDJysLV5r = str;
        BsUTWEAMAI bsUTWEAMAI = this.BsUTWEAMAI;
        if (bsUTWEAMAI == null || !bsUTWEAMAI.OooO0OO(str)) {
            return this.HISPj7KHQ7 < 0 ? 0 : 1;
        }
        String OooO00o = OooOOO0.OooO00o("Duplicate field '", str, "'");
        Object obj = bsUTWEAMAI.o0000Oo0;
        throw new JsonGenerationException(OooO00o, obj instanceof C4741eyd3OXAZgV ? (C4741eyd3OXAZgV) obj : null);
    }

    public final int R7N8DF4OVS() {
        int i = this.Wja3o2vx62;
        if (i == 2) {
            if (!this.R7N8DF4OVS) {
                return 5;
            }
            this.R7N8DF4OVS = false;
            this.HISPj7KHQ7++;
            return 2;
        } else if (i == 1) {
            int i2 = this.HISPj7KHQ7;
            this.HISPj7KHQ7 = i2 + 1;
            return i2 < 0 ? 0 : 1;
        } else {
            int i3 = this.HISPj7KHQ7 + 1;
            this.HISPj7KHQ7 = i3;
            return i3 == 0 ? 0 : 3;
        }
    }

    public final String toString() {
        char c;
        char c2;
        StringBuilder sb = new StringBuilder(64);
        int i = this.Wja3o2vx62;
        if (i == 2) {
            sb.append('{');
            if (this.DxDJysLV5r != null) {
                c2 = '\"';
                sb.append('\"');
                sb.append(this.DxDJysLV5r);
            } else {
                c2 = '?';
            }
            sb.append(c2);
            c = '}';
        } else if (i == 1) {
            sb.append('[');
            int i2 = this.HISPj7KHQ7;
            if (i2 < 0) {
                i2 = 0;
            }
            sb.append(i2);
            c = ']';
        } else {
            sb.append(RemoteSettings.FORWARD_SLASH_STRING);
            return sb.toString();
        }
        sb.append(c);
        return sb.toString();
    }
}
