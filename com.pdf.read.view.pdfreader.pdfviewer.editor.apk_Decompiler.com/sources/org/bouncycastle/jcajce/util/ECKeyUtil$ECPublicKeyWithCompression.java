package org.bouncycastle.jcajce.util;

import java.io.IOException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO.eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oOO00O0.HISPj7KHQ7;
import oOOO0O0O.oOO00O00.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8918OooO00o;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8925R7N8DF4OVS;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO00ooo.C8969Wja3o2vx62;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOo000OO.C9734HISPj7KHQ7;

class ECKeyUtil$ECPublicKeyWithCompression implements ECPublicKey {
    private final ECPublicKey ecPublicKey;

    public ECKeyUtil$ECPublicKeyWithCompression(ECPublicKey eCPublicKey) {
        this.ecPublicKey = eCPublicKey;
    }

    public String getAlgorithm() {
        return this.ecPublicKey.getAlgorithm();
    }

    public byte[] getEncoded() {
        SJowARcXwM sJowARcXwM;
        OooOOO OooO0OO = OooOOO.OooO0OO(this.ecPublicKey.getEncoded());
        C8928cWbN6pumKk OooO00o = C8928cWbN6pumKk.OooO00o(OooO0OO.OooO00o().OooO0OO());
        if (OooO00o.OooO0Oo()) {
            C8812OooO oooO = (C8812OooO) OooO00o.OooO0O0();
            C8918OooO00o oooO00o = (C8918OooO00o) C8969Wja3o2vx62.eyd3OXAZgV.get(oooO);
            if (oooO00o == null) {
                oooO00o = (C8918OooO00o) C8925R7N8DF4OVS.Wja3o2vx62.get(oooO);
                if (oooO00o == null) {
                    oooO00o = (C8918OooO00o) DxDJysLV5r.Wja3o2vx62.get(oooO);
                }
                if (oooO00o == null) {
                    oooO00o = (C8918OooO00o) HISPj7KHQ7.Wja3o2vx62.get(oooO);
                }
                if (oooO00o == null) {
                    oooO00o = (C8918OooO00o) C9734HISPj7KHQ7.Wja3o2vx62.get(oooO);
                }
                if (oooO00o == null) {
                    oooO00o = (C8918OooO00o) eyd3OXAZgV.Wja3o2vx62.get(oooO);
                }
                if (oooO00o == null) {
                    oooO00o = (C8918OooO00o) oOOO0O0O.oOO0000O.HISPj7KHQ7.Wja3o2vx62.get(oooO);
                }
            }
            sJowARcXwM = oooO00o.eyd3OXAZgV();
        } else if (!OooO00o.OooO0OO()) {
            sJowARcXwM = C8924OyIbF7L6XB.OooO0Oo(OooO00o.OooO0O0()).OooO00o();
        } else {
            throw new IllegalStateException("unable to identify implictlyCA");
        }
        try {
            return new OooOOO(OooO0OO.OooO00o(), C8821OooOO0.OooOO0O(new C8919OooO0O0(sJowARcXwM.BsUTWEAMAI(OooO0OO.OooO0Oo().OooOOO()), true).BsUTWEAMAI()).o0000OO0).getEncoded();
        } catch (IOException e) {
            throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("unable to encode EC public key: ")));
        }
    }

    public String getFormat() {
        return this.ecPublicKey.getFormat();
    }

    public ECParameterSpec getParams() {
        return this.ecPublicKey.getParams();
    }

    public ECPoint getW() {
        return this.ecPublicKey.getW();
    }
}
