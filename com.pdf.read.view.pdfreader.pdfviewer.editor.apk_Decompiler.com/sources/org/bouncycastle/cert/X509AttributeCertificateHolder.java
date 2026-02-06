package org.bouncycastle.cert;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.BsUTWEAMAI;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.eyd3OXAZgV;
import oOOO0O0O.oOO00Oo0.C8933HISPj7KHQ7;
import oOOO0O0O.oOO00Oo0.C8934Wja3o2vx62;
import oOOO0O0O.oOO00Oo0.C8935eyd3OXAZgV;
import oOOO0O0O.oOO0o0O.C9060eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;

public class X509AttributeCertificateHolder implements C9191DxDJysLV5r, Serializable {
    private static DxDJysLV5r[] EMPTY_ARRAY = new DxDJysLV5r[0];
    private static final long serialVersionUID = 20170722001L;
    private transient BsUTWEAMAI attrCert;
    private transient C8902OooO0Oo extensions;

    public X509AttributeCertificateHolder(BsUTWEAMAI bsUTWEAMAI) {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) {
        this.attrCert = bsUTWEAMAI;
        this.extensions = bsUTWEAMAI.o0000OO0.OooO0OO();
    }

    private static BsUTWEAMAI parseBytes(byte[] bArr) throws IOException {
        try {
            int i = C8935eyd3OXAZgV.HISPj7KHQ7;
            C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo(bArr);
            if (OooO0oo != null) {
                return BsUTWEAMAI.OooO00o(OooO0oo);
            }
            throw new IOException("no content found");
        } catch (ClassCastException e) {
            throw new CertIOException("malformed data: " + e.getMessage(), e);
        } catch (IllegalArgumentException e2) {
            throw new CertIOException("malformed data: " + e2.getMessage(), e2);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(BsUTWEAMAI.OooO00o(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509AttributeCertificateHolder)) {
            return false;
        }
        return this.attrCert.equals(((X509AttributeCertificateHolder) obj).attrCert);
    }

    public DxDJysLV5r[] getAttributes() {
        C8827OooOOOo OooO0O0 = this.attrCert.o0000OO0.OooO0O0();
        DxDJysLV5r[] dxDJysLV5rArr = new DxDJysLV5r[OooO0O0.size()];
        for (int i = 0; i != OooO0O0.size(); i++) {
            dxDJysLV5rArr[i] = DxDJysLV5r.OooO0O0(OooO0O0.OooOOOO(i));
        }
        return dxDJysLV5rArr;
    }

    public Set getCriticalExtensionOIDs() {
        return C8935eyd3OXAZgV.HISPj7KHQ7(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.attrCert.getEncoded();
    }

    public OooO0OO getExtension(C8812OooO oooO) {
        C8902OooO0Oo oooO0Oo = this.extensions;
        if (oooO0Oo != null) {
            return oooO0Oo.OooO00o(oooO);
        }
        return null;
    }

    public List getExtensionOIDs() {
        return C8935eyd3OXAZgV.Wja3o2vx62(this.extensions);
    }

    public C8902OooO0Oo getExtensions() {
        return this.extensions;
    }

    public C8933HISPj7KHQ7 getHolder() {
        return new C8933HISPj7KHQ7((C8827OooOOOo) this.attrCert.o0000OO0.OooO0Oo().BsUTWEAMAI());
    }

    public C8934Wja3o2vx62 getIssuer() {
        return new C8934Wja3o2vx62(this.attrCert.o0000OO0.OooO0o());
    }

    public boolean[] getIssuerUniqueID() {
        C8878eyd3OXAZgV OooO0oO = this.attrCert.o0000OO0.OooO0oO();
        int i = C8935eyd3OXAZgV.HISPj7KHQ7;
        if (OooO0oO == null) {
            return null;
        }
        byte[] OooOO0o = OooO0oO.OooOO0o();
        int length = (OooOO0o.length * 8) - OooO0oO.Wja3o2vx62();
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 != length; i2++) {
            zArr[i2] = (OooOO0o[i2 / 8] & (128 >>> (i2 % 8))) != 0;
        }
        return zArr;
    }

    public Set getNonCriticalExtensionOIDs() {
        return C8935eyd3OXAZgV.eyd3OXAZgV(this.extensions);
    }

    public Date getNotAfter() {
        return C8935eyd3OXAZgV.BsUTWEAMAI(this.attrCert.o0000OO0.OooO00o().o0000OO);
    }

    public Date getNotBefore() {
        return C8935eyd3OXAZgV.BsUTWEAMAI(this.attrCert.o0000OO0.OooO00o().o0000OO0);
    }

    public BigInteger getSerialNumber() {
        return this.attrCert.o0000OO0.OooO0oo().OooOOO0();
    }

    public byte[] getSignature() {
        return this.attrCert.o0000OOO.OooOOO();
    }

    public HISPj7KHQ7 getSignatureAlgorithm() {
        return this.attrCert.o0000OO;
    }

    public int getVersion() {
        return this.attrCert.o0000OO0.OooOO0().OooOOo() + 1;
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.attrCert.hashCode();
    }

    public boolean isSignatureValid(C9060eyd3OXAZgV eyd3oxazgv) throws CertException {
        if (!C8935eyd3OXAZgV.DxDJysLV5r(this.attrCert.o0000OO0.OooO(), this.attrCert.o0000OO)) {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
        try {
            eyd3oxazgv.get();
            throw null;
        } catch (Exception e) {
            throw new CertException(C3038OoooO.OooO0Oo(e, new StringBuilder("unable to process signature: ")), e);
        }
    }

    public boolean isValidOn(Date date) {
        eyd3OXAZgV OooO00o = this.attrCert.o0000OO0.OooO00o();
        return !date.before(C8935eyd3OXAZgV.BsUTWEAMAI(OooO00o.o0000OO0)) && !date.after(C8935eyd3OXAZgV.BsUTWEAMAI(OooO00o.o0000OO));
    }

    public BsUTWEAMAI toASN1Structure() {
        return this.attrCert;
    }

    public X509AttributeCertificateHolder(byte[] bArr) throws IOException {
        this(parseBytes(bArr));
    }

    public DxDJysLV5r[] getAttributes(C8812OooO oooO) {
        C8827OooOOOo OooO0O0 = this.attrCert.o0000OO0.OooO0O0();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i != OooO0O0.size(); i++) {
            DxDJysLV5r OooO0O02 = DxDJysLV5r.OooO0O0(OooO0O0.OooOOOO(i));
            if (OooO0O02.OooO00o().OooO0oO(oooO)) {
                arrayList.add(OooO0O02);
            }
        }
        return arrayList.size() == 0 ? EMPTY_ARRAY : (DxDJysLV5r[]) arrayList.toArray(new DxDJysLV5r[arrayList.size()]);
    }
}
