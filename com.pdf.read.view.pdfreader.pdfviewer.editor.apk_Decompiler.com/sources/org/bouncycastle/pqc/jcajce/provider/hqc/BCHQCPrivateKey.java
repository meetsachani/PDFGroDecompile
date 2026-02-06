package org.bouncycastle.pqc.jcajce.provider.hqc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO.R7N8DF4OVS;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO0oO0.DxDJysLV5r;
import org.bouncycastle.pqc.jcajce.interfaces.HQCKey;

public class BCHQCPrivateKey implements PrivateKey, HQCKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient DxDJysLV5r params;

    public BCHQCPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (DxDJysLV5r) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (obj instanceof BCHQCPrivateKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCHQCPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "HQC";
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

    public DxDJysLV5r getKeyParams() {
        return this.params;
    }

    public R7N8DF4OVS getParameterSpec() {
        return R7N8DF4OVS.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCHQCPrivateKey(DxDJysLV5r dxDJysLV5r) {
        this.params = dxDJysLV5r;
    }
}
