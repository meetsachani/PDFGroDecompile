package oOOO0O0O.oOOOOoo;

import java.util.Locale;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.o00000o0  reason: case insensitive filesystem */
public final class C9388o00000o0 implements C9354Oooo00o {
    private final C9351Oooo0 identityStorage;

    public C9388o00000o0(C9351Oooo0 oooo0) {
        this.identityStorage = oooo0;
    }

    public final Long BsUTWEAMAI() {
        return ((C9389o00000oO) this.identityStorage).BsUTWEAMAI();
    }

    public final String DxDJysLV5r() {
        C9316BsUTWEAMAI DxDJysLV5r = ((C9389o00000oO) this.identityStorage).DxDJysLV5r();
        if (DxDJysLV5r != null) {
            Locale locale = Locale.US;
            return C0810OooO0o.OooO0o("Bearer ", DxDJysLV5r.HISPj7KHQ7());
        }
        C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskIdentityManager", "There is no stored access token, have you initialised an identity and requested an access token?", new Object[0]);
        return null;
    }

    public final String HISPj7KHQ7() {
        String Wja3o2vx62 = ((C9389o00000oO) this.identityStorage).Wja3o2vx62();
        return C7545DxDJysLV5r.eyd3OXAZgV(Wja3o2vx62) ? ((C9389o00000oO) this.identityStorage).OooO0O0() : Wja3o2vx62;
    }

    public final boolean R7N8DF4OVS(C9353Oooo00O oooo00O) {
        C9353Oooo00O eyd3OXAZgV = ((C9389o00000oO) this.identityStorage).eyd3OXAZgV();
        return eyd3OXAZgV == null || oooo00O == null || !eyd3OXAZgV.equals(oooo00O);
    }

    public final C9353Oooo00O SJowARcXwM(C9353Oooo00O oooo00O) {
        C9353Oooo00O eyd3OXAZgV = ((C9389o00000oO) this.identityStorage).eyd3OXAZgV();
        if (eyd3OXAZgV == null) {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityManager", "No previous identity set, storing identity", new Object[0]);
        } else if (oooo00O == null || !R7N8DF4OVS(oooo00O)) {
            return eyd3OXAZgV;
        } else {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityManager", "Identity has changed, storing new identity", new Object[0]);
        }
        ((C9389o00000oO) this.identityStorage).SJowARcXwM(oooo00O);
        return oooo00O;
    }

    public final C9353Oooo00O Wja3o2vx62() {
        C9353Oooo00O eyd3OXAZgV = ((C9389o00000oO) this.identityStorage).eyd3OXAZgV();
        if (!(eyd3OXAZgV instanceof C9380OyIbF7L6XB)) {
            return eyd3OXAZgV;
        }
        C9380OyIbF7L6XB oyIbF7L6XB = (C9380OyIbF7L6XB) eyd3OXAZgV;
        oyIbF7L6XB.eyd3OXAZgV(eyd3OXAZgV());
        return oyIbF7L6XB;
    }

    public final void cWbN6pumKk(C9316BsUTWEAMAI bsUTWEAMAI) {
        if (!C7545DxDJysLV5r.eyd3OXAZgV(bsUTWEAMAI.HISPj7KHQ7())) {
            ((C9389o00000oO) this.identityStorage).cWbN6pumKk(bsUTWEAMAI);
        } else {
            C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskIdentityManager", "Access token String was null or empty, cannot store.", new Object[0]);
        }
        String Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
        if (!C7545DxDJysLV5r.eyd3OXAZgV(Wja3o2vx62)) {
            int length = Wja3o2vx62.length();
            int i = 0;
            while (i < length) {
                if (Character.isDigit(Wja3o2vx62.charAt(i))) {
                    i++;
                }
            }
            ((C9389o00000oO) this.identityStorage).OooO00o(Long.valueOf(Wja3o2vx62));
            return;
        }
        C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskIdentityManager", "User ID String was null or empty, cannot store.", new Object[0]);
    }

    public final String eyd3OXAZgV() {
        String R7N8DF4OVS = ((C9389o00000oO) this.identityStorage).R7N8DF4OVS();
        if (!C7545DxDJysLV5r.eyd3OXAZgV(R7N8DF4OVS)) {
            return R7N8DF4OVS;
        }
        C9389o00000oO o00000oo = (C9389o00000oO) this.identityStorage;
        o00000oo.getClass();
        String uuid = UUID.randomUUID().toString();
        o00000oo.OyIbF7L6XB(uuid);
        return uuid;
    }
}
