package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.PublicKey;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0o0Oo.R7N8DF4OVS;
import oOOO0O0O.oOOO000o.cWbN6pumKk;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;

public class BCMcEliecePublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private cWbN6pumKk params;

    public BCMcEliecePublicKey(cWbN6pumKk cwbn6pumkk) {
        this.params = cwbn6pumkk;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePublicKey)) {
            return false;
        }
        BCMcEliecePublicKey bCMcEliecePublicKey = (BCMcEliecePublicKey) obj;
        return this.params.eyd3OXAZgV() == bCMcEliecePublicKey.getN() && this.params.DxDJysLV5r() == bCMcEliecePublicKey.getT() && this.params.HISPj7KHQ7().equals(bCMcEliecePublicKey.getG());
    }

    public String getAlgorithm() {
        return "McEliece";
    }

    public byte[] getEncoded() {
        try {
            return new OooOOO(new HISPj7KHQ7(oOOO0O0O.oOO0o0Oo.cWbN6pumKk.Wja3o2vx62), (C8817OooO0o) new R7N8DF4OVS(this.params.eyd3OXAZgV(), this.params.DxDJysLV5r(), this.params.HISPj7KHQ7())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public oOOO0O0O.oOOO00Oo.HISPj7KHQ7 getG() {
        return this.params.HISPj7KHQ7();
    }

    public int getK() {
        return this.params.Wja3o2vx62();
    }

    public C10032HISPj7KHQ7 getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.eyd3OXAZgV();
    }

    public int getT() {
        return this.params.DxDJysLV5r();
    }

    public int hashCode() {
        int eyd3OXAZgV = this.params.eyd3OXAZgV();
        return this.params.HISPj7KHQ7().hashCode() + (((this.params.DxDJysLV5r() * 37) + eyd3OXAZgV) * 37);
    }

    public String toString() {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o("McEliecePublicKey:\n length of the code         : " + this.params.eyd3OXAZgV() + "\n", " error correction capability: ");
        OooOO0o.append(this.params.DxDJysLV5r());
        OooOO0o.append("\n");
        StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(OooOO0o.toString(), " generator matrix           : ");
        OooOO0o2.append(this.params.HISPj7KHQ7());
        return OooOO0o2.toString();
    }
}
