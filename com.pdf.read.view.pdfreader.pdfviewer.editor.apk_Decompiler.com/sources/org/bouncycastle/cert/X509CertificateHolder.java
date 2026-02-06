package org.bouncycastle.cert;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOO.SJowARcXwM;
import oOOO0O0O.oOO00Oo0.C8935eyd3OXAZgV;
import oOOO0O0O.oOO0o0O.C9060eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;

public class X509CertificateHolder implements C9191DxDJysLV5r, Serializable {
    private static final long serialVersionUID = 20170722001L;
    private transient C8902OooO0Oo extensions;
    private transient SJowARcXwM x509Certificate;

    public X509CertificateHolder(SJowARcXwM sJowARcXwM) {
        init(sJowARcXwM);
    }

    private void init(SJowARcXwM sJowARcXwM) {
        this.x509Certificate = sJowARcXwM;
        this.extensions = sJowARcXwM.o0000OO.o0000oO0;
    }

    private static SJowARcXwM parseBytes(byte[] bArr) throws IOException {
        try {
            int i = C8935eyd3OXAZgV.HISPj7KHQ7;
            C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo(bArr);
            if (OooO0oo != null) {
                return SJowARcXwM.OooO00o(OooO0oo);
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
        init(SJowARcXwM.OooO00o(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CertificateHolder)) {
            return false;
        }
        return this.x509Certificate.equals(((X509CertificateHolder) obj).x509Certificate);
    }

    public Set getCriticalExtensionOIDs() {
        return C8935eyd3OXAZgV.HISPj7KHQ7(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.x509Certificate.getEncoded();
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

    public eyd3OXAZgV getIssuer() {
        return eyd3OXAZgV.OooO00o(this.x509Certificate.o0000OO.o0000Oo0);
    }

    public Set getNonCriticalExtensionOIDs() {
        return C8935eyd3OXAZgV.eyd3OXAZgV(this.extensions);
    }

    public Date getNotAfter() {
        return this.x509Certificate.o0000OO.o0000OoO.OooO00o();
    }

    public Date getNotBefore() {
        return this.x509Certificate.o0000OO.o0000Oo.OooO00o();
    }

    public BigInteger getSerialNumber() {
        return this.x509Certificate.o0000OO.o0000OOO.OooOOO0();
    }

    public byte[] getSignature() {
        return this.x509Certificate.o0000OOo.OooOOO();
    }

    public HISPj7KHQ7 getSignatureAlgorithm() {
        return this.x509Certificate.o0000OOO;
    }

    public eyd3OXAZgV getSubject() {
        return eyd3OXAZgV.OooO00o(this.x509Certificate.o0000OO.o0000o0);
    }

    public OooOOO getSubjectPublicKeyInfo() {
        return this.x509Certificate.o0000OO.o0000o0O;
    }

    public int getVersion() {
        return this.x509Certificate.o0000OO.o0000OO.OooOOo() + 1;
    }

    public int getVersionNumber() {
        return this.x509Certificate.o0000OO.o0000OO.OooOOo() + 1;
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.x509Certificate.hashCode();
    }

    public boolean isSignatureValid(C9060eyd3OXAZgV eyd3oxazgv) throws CertException {
        SJowARcXwM sJowARcXwM = this.x509Certificate;
        if (!C8935eyd3OXAZgV.DxDJysLV5r(sJowARcXwM.o0000OO.o0000OOo, sJowARcXwM.o0000OOO)) {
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
        return !date.before(this.x509Certificate.o0000OO.o0000Oo.OooO00o()) && !date.after(this.x509Certificate.o0000OO.o0000OoO.OooO00o());
    }

    public SJowARcXwM toASN1Structure() {
        return this.x509Certificate;
    }

    public X509CertificateHolder(byte[] bArr) throws IOException {
        this(parseBytes(bArr));
    }
}
