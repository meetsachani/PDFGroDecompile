package org.bouncycastle.jcajce.provider.asymmetric.gost;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO.R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.o000oOoO;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0OO.HISPj7KHQ7;
import oOOO0O0O.oOO0OOOO.C8977OooO0Oo;
import oOOO0O0O.oOO0OOOO.OooO00o;
import oOOO0O0O.oOO0OOOO.OooO0OO;
import oOOO0O0O.ooooOOo0.C10050OooOOo0;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;

public class BCGOST3410PublicKey implements GOST3410PublicKey {
    static final long serialVersionUID = -6251023343619275990L;
    private transient HISPj7KHQ7 gost3410Spec;
    private BigInteger y;

    public BCGOST3410PublicKey(BigInteger bigInteger, OooO00o oooO00o) {
        this.y = bigInteger;
        this.gost3410Spec = oooO00o;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new OooO00o(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
            return;
        }
        this.gost3410Spec = new OooO00o(new OooO0OO((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
        objectInputStream.readObject();
        objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object HISPj7KHQ7;
        objectOutputStream.defaultWriteObject();
        if (((OooO00o) this.gost3410Spec).DxDJysLV5r() != null) {
            HISPj7KHQ7 = ((OooO00o) this.gost3410Spec).DxDJysLV5r();
        } else {
            objectOutputStream.writeObject((Object) null);
            objectOutputStream.writeObject(((OooO00o) this.gost3410Spec).BsUTWEAMAI().Wja3o2vx62());
            objectOutputStream.writeObject(((OooO00o) this.gost3410Spec).BsUTWEAMAI().eyd3OXAZgV());
            HISPj7KHQ7 = ((OooO00o) this.gost3410Spec).BsUTWEAMAI().HISPj7KHQ7();
        }
        objectOutputStream.writeObject(HISPj7KHQ7);
        objectOutputStream.writeObject(((OooO00o) this.gost3410Spec).Wja3o2vx62());
        objectOutputStream.writeObject(((OooO00o) this.gost3410Spec).eyd3OXAZgV());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCGOST3410PublicKey)) {
            return false;
        }
        BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
        return this.y.equals(bCGOST3410PublicKey.y) && this.gost3410Spec.equals(bCGOST3410PublicKey.gost3410Spec);
    }

    public String getAlgorithm() {
        return "GOST3410";
    }

    public byte[] getEncoded() {
        byte[] byteArray = getY().toByteArray();
        byte[] bArr = new byte[(byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length)];
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = byteArray[(byteArray.length - 1) - i];
        }
        try {
            HISPj7KHQ7 hISPj7KHQ7 = this.gost3410Spec;
            return Wja3o2vx62.OooOooo(hISPj7KHQ7 instanceof OooO00o ? ((OooO00o) hISPj7KHQ7).eyd3OXAZgV() != null ? new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OyIbF7L6XB, new R7N8DF4OVS(new C8812OooO(((OooO00o) this.gost3410Spec).DxDJysLV5r()), new C8812OooO(((OooO00o) this.gost3410Spec).Wja3o2vx62()), new C8812OooO(((OooO00o) this.gost3410Spec).eyd3OXAZgV()))), (C8817OooO0o) new C8821OooOO0(bArr)) : new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OyIbF7L6XB, new R7N8DF4OVS(new C8812OooO(((OooO00o) this.gost3410Spec).DxDJysLV5r()), new C8812OooO(((OooO00o) this.gost3410Spec).Wja3o2vx62()))), (C8817OooO0o) new C8821OooOO0(bArr)) : new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OyIbF7L6XB), (C8817OooO0o) new C8821OooOO0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public HISPj7KHQ7 getParameters() {
        return this.gost3410Spec;
    }

    public BigInteger getY() {
        return this.y;
    }

    public int hashCode() {
        return this.y.hashCode() ^ this.gost3410Spec.hashCode();
    }

    public String toString() {
        try {
            return C8368OooOo0o.OoooO(this.y, C6887OooO0oo.OooOoo(this).HISPj7KHQ7());
        } catch (InvalidKeyException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    public BCGOST3410PublicKey(OooOOO oooOOO) {
        R7N8DF4OVS OooO0OO = R7N8DF4OVS.OooO0OO(oooOOO.OooO00o().OooO0OO());
        try {
            byte[] bArr = ((o000oOoO) oooOOO.OooO0o0()).o0000OO0;
            byte[] bArr2 = new byte[bArr.length];
            for (int i = 0; i != bArr.length; i++) {
                bArr2[i] = bArr[(bArr.length - 1) - i];
            }
            this.y = new BigInteger(1, bArr2);
            this.gost3410Spec = OooO00o.HISPj7KHQ7(OooO0OO);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }

    public BCGOST3410PublicKey(C8977OooO0Oo oooO0Oo) {
        throw null;
    }

    public BCGOST3410PublicKey(C10050OooOOo0 oooOOo0, OooO00o oooO00o) {
        this.y = oooOOo0.Wja3o2vx62();
        this.gost3410Spec = oooO00o;
    }

    public BCGOST3410PublicKey(GOST3410PublicKey gOST3410PublicKey) {
        this.y = gOST3410PublicKey.getY();
        this.gost3410Spec = gOST3410PublicKey.getParameters();
    }
}
