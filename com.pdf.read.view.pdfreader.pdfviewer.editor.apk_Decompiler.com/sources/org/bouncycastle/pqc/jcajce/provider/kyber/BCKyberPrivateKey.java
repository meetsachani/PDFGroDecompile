package org.bouncycastle.pqc.jcajce.provider.kyber;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO.cWbN6pumKk;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO0o0oO.C9078DxDJysLV5r;
import oOOO0O0O.oOO0o0oO.C9080Wja3o2vx62;
import oOOO0O0O.oOO0o0oO.C9081eyd3OXAZgV;
import org.bouncycastle.pqc.jcajce.interfaces.KyberPrivateKey;
import org.bouncycastle.pqc.jcajce.interfaces.KyberPublicKey;

public class BCKyberPrivateKey implements KyberPrivateKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9081eyd3OXAZgV params;

    public BCKyberPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (C9081eyd3OXAZgV) C8258OooOO0.OooOO0O(bsUTWEAMAI);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(BsUTWEAMAI.OooO0O0((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCKyberPrivateKey)) {
            return false;
        }
        C9081eyd3OXAZgV eyd3oxazgv = this.params;
        byte[] OooOOOO = C3607eyd3OXAZgV.OooOOOO(eyd3oxazgv.o0000OO, C3607eyd3OXAZgV.OooOOO0(eyd3oxazgv.o0000Oo0, eyd3oxazgv.o0000Oo), eyd3oxazgv.o0000OOO, eyd3oxazgv.o0000OOo);
        C9081eyd3OXAZgV eyd3oxazgv2 = ((BCKyberPrivateKey) obj).params;
        return Arrays.equals(OooOOOO, C3607eyd3OXAZgV.OooOOOO(eyd3oxazgv2.o0000OO, C3607eyd3OXAZgV.OooOOO0(eyd3oxazgv2.o0000Oo0, eyd3oxazgv2.o0000Oo), eyd3oxazgv2.o0000OOO, eyd3oxazgv2.o0000OOo));
    }

    public final String getAlgorithm() {
        return "Kyber";
    }

    public byte[] getEncoded() {
        try {
            return C8259OooOO0O.OooOOo0(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public C9081eyd3OXAZgV getKeyParams() {
        return this.params;
    }

    public cWbN6pumKk getParameterSpec() {
        return cWbN6pumKk.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public KyberPublicKey getPublicKey() {
        C9080Wja3o2vx62 HISPj7KHQ7 = this.params.HISPj7KHQ7();
        C9081eyd3OXAZgV eyd3oxazgv = this.params;
        return new BCKyberPublicKey(new C9078DxDJysLV5r(HISPj7KHQ7, C3607eyd3OXAZgV.OooOOO0(eyd3oxazgv.o0000Oo0, eyd3oxazgv.o0000Oo)));
    }

    public int hashCode() {
        C9081eyd3OXAZgV eyd3oxazgv = this.params;
        return C3607eyd3OXAZgV.OooOoO(C3607eyd3OXAZgV.OooOOOO(eyd3oxazgv.o0000OO, C3607eyd3OXAZgV.OooOOO0(eyd3oxazgv.o0000Oo0, eyd3oxazgv.o0000Oo), eyd3oxazgv.o0000OOO, eyd3oxazgv.o0000OOo));
    }

    public BCKyberPrivateKey(C9081eyd3OXAZgV eyd3oxazgv) {
        this.params = eyd3oxazgv;
    }
}
