package org.bouncycastle.pqc.jcajce.provider.rainbow;

import java.security.PublicKey;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oOO.C8889OooO0Oo;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0o0Oo.OyIbF7L6XB;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOOO00.BsUTWEAMAI;
import oOOO0O0O.oOOO00.eyd3OXAZgV;

public class BCRainbowPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private short[][] coeffquadratic;
    private short[] coeffscalar;
    private short[][] coeffsingular;
    private int docLength;
    private eyd3OXAZgV rainbowParams;

    public BCRainbowPublicKey(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.docLength = i;
        this.coeffquadratic = sArr;
        this.coeffsingular = sArr2;
        this.coeffscalar = sArr3;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPublicKey)) {
            return false;
        }
        BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) obj;
        return this.docLength == bCRainbowPublicKey.getDocLength() && Wja3o2vx62.OooOo0(this.coeffquadratic, bCRainbowPublicKey.getCoeffQuadratic()) && Wja3o2vx62.OooOo0(this.coeffsingular, bCRainbowPublicKey.getCoeffSingular()) && Wja3o2vx62.OooOo00(this.coeffscalar, bCRainbowPublicKey.getCoeffScalar());
    }

    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[][] getCoeffQuadratic() {
        return this.coeffquadratic;
    }

    public short[] getCoeffScalar() {
        return C3607eyd3OXAZgV.OooO0oO(this.coeffscalar);
    }

    public short[][] getCoeffSingular() {
        short[][] sArr = new short[this.coeffsingular.length][];
        int i = 0;
        while (true) {
            short[][] sArr2 = this.coeffsingular;
            if (i == sArr2.length) {
                return sArr;
            }
            sArr[i] = C3607eyd3OXAZgV.OooO0oO(sArr2[i]);
            i++;
        }
    }

    public int getDocLength() {
        return this.docLength;
    }

    public byte[] getEncoded() {
        try {
            return new OooOOO(new HISPj7KHQ7(cWbN6pumKk.HISPj7KHQ7, C8854OoooO.o0000OO0), (C8817OooO0o) new OyIbF7L6XB(this.docLength, this.coeffquadratic, this.coeffsingular, this.coeffscalar)).SJowARcXwM();
        } catch (Exception unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        int OooOooo = C3607eyd3OXAZgV.OooOooo(this.coeffquadratic);
        int OooOooo2 = C3607eyd3OXAZgV.OooOooo(this.coeffsingular);
        return C3607eyd3OXAZgV.OooOooO(this.coeffscalar) + ((OooOooo2 + ((OooOooo + (this.docLength * 37)) * 37)) * 37);
    }

    public BCRainbowPublicKey(C8889OooO0Oo oooO0Oo) {
        this(oooO0Oo.DxDJysLV5r(), oooO0Oo.HISPj7KHQ7(), oooO0Oo.eyd3OXAZgV(), oooO0Oo.Wja3o2vx62());
    }

    public BCRainbowPublicKey(BsUTWEAMAI bsUTWEAMAI) {
        throw null;
    }
}
