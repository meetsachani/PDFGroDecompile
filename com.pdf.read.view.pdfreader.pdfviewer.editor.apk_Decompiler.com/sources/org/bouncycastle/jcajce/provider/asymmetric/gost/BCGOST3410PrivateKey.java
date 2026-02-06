package org.bouncycastle.jcajce.provider.asymmetric.gost;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.util.Enumeration;
import oOOO0O0O.oO.R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.HISPj7KHQ7;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.OooO00o;
import oOOO0O0O.oOO0OOOO.OooO0O0;
import oOOO0O0O.oOO0OOOO.OooO0OO;
import oOOO0O0O.ooooOOo0.C10048OooOOOo;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;

public class BCGOST3410PrivateKey implements GOST3410PrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 8581661527592305464L;
    private transient Wja3o2vx62 attrCarrier = new BsUTWEAMAI();
    private transient HISPj7KHQ7 gost3410Spec;
    private BigInteger x;

    public BCGOST3410PrivateKey() {
    }

    private boolean compareObj(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new OooO00o(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        } else {
            this.gost3410Spec = new OooO00o(new OooO0OO((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
            objectInputStream.readObject();
            objectInputStream.readObject();
        }
        this.attrCarrier = new BsUTWEAMAI();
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
        if (!(obj instanceof GOST3410PrivateKey)) {
            return false;
        }
        GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) obj;
        return getX().equals(gOST3410PrivateKey.getX()) && ((OooO00o) getParameters()).BsUTWEAMAI().equals(((OooO00o) gOST3410PrivateKey.getParameters()).BsUTWEAMAI()) && ((OooO00o) getParameters()).Wja3o2vx62().equals(((OooO00o) gOST3410PrivateKey.getParameters()).Wja3o2vx62()) && compareObj(((OooO00o) getParameters()).eyd3OXAZgV(), ((OooO00o) gOST3410PrivateKey.getParameters()).eyd3OXAZgV());
    }

    public String getAlgorithm() {
        return "GOST3410";
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        byte[] byteArray = getX().toByteArray();
        byte[] bArr = new byte[(byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length)];
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = byteArray[(byteArray.length - 1) - i];
        }
        try {
            return (this.gost3410Spec instanceof OooO00o ? new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OyIbF7L6XB, new R7N8DF4OVS(new C8812OooO(((OooO00o) this.gost3410Spec).DxDJysLV5r()), new C8812OooO(((OooO00o) this.gost3410Spec).Wja3o2vx62()))), new C8821OooOO0(bArr), (C8829OooOOo0) null, (byte[]) null) : new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OyIbF7L6XB), new C8821OooOO0(bArr), (C8829OooOOo0) null, (byte[]) null)).SJowARcXwM();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public HISPj7KHQ7 getParameters() {
        return this.gost3410Spec;
    }

    public BigInteger getX() {
        return this.x;
    }

    public int hashCode() {
        return getX().hashCode() ^ this.gost3410Spec.hashCode();
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public String toString() {
        try {
            return C8368OooOo0o.OoooO0O(this.x, C6887OooO0oo.OooOoo0(this).HISPj7KHQ7());
        } catch (InvalidKeyException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    public BCGOST3410PrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        R7N8DF4OVS OooO0OO = R7N8DF4OVS.OooO0OO(bsUTWEAMAI.OooO0Oo().OooO0OO());
        C8825OooOOO0 OooO0oO = bsUTWEAMAI.OooO0oO();
        if (OooO0oO instanceof C8816OooO0Oo) {
            this.x = C8816OooO0Oo.OooOO0O(OooO0oO).OooOO0o();
        } else {
            byte[] bArr = C8821OooOO0.OooOO0O(bsUTWEAMAI.OooO0oO()).o0000OO0;
            byte[] bArr2 = new byte[bArr.length];
            for (int i = 0; i != bArr.length; i++) {
                bArr2[i] = bArr[(bArr.length - 1) - i];
            }
            this.x = new BigInteger(1, bArr2);
        }
        this.gost3410Spec = OooO00o.HISPj7KHQ7(OooO0OO);
    }

    public BCGOST3410PrivateKey(OooO0O0 oooO0O0) {
        throw null;
    }

    public BCGOST3410PrivateKey(C10048OooOOOo oooOOOo, OooO00o oooO00o) {
        this.x = oooOOOo.Wja3o2vx62();
        this.gost3410Spec = oooO00o;
        if (oooO00o == null) {
            throw new IllegalArgumentException("spec is null");
        }
    }

    public BCGOST3410PrivateKey(GOST3410PrivateKey gOST3410PrivateKey) {
        this.x = gOST3410PrivateKey.getX();
        this.gost3410Spec = gOST3410PrivateKey.getParameters();
    }
}
