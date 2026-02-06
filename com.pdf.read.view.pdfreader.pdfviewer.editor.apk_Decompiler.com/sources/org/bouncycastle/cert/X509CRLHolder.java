package org.bouncycastle.cert;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8815OooO0OO;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.C8903OooO0o0;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.OooO0o;
import oOOO0O0O.oOO00OOO.OooOo00;
import oOOO0O0O.oOO00OOO.OyIbF7L6XB;
import oOOO0O0O.oOO00Oo0.C8935eyd3OXAZgV;
import oOOO0O0O.oOO0o0O.C9060eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;

public class X509CRLHolder implements C9191DxDJysLV5r, Serializable {
    private static final long serialVersionUID = 20170722001L;
    private transient C8902OooO0Oo extensions;
    private transient boolean isIndirect;
    private transient OooO0o issuerName;
    private transient OyIbF7L6XB x509CRL;

    public X509CRLHolder(InputStream inputStream) throws IOException {
        this(parseStream(inputStream));
    }

    private void init(OyIbF7L6XB oyIbF7L6XB) {
        this.x509CRL = oyIbF7L6XB;
        C8902OooO0Oo oooO0Oo = oyIbF7L6XB.o0000OO0.o0000OoO;
        this.extensions = oooO0Oo;
        this.isIndirect = isIndirectCRL(oooO0Oo);
        this.issuerName = new OooO0o(new C8903OooO0o0(oyIbF7L6XB.o0000OO0.o0000OOO));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r2 = r2.OooO00o(oOOO0O0O.oOO00OOO.OooO0OO.o0000o0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isIndirectCRL(oOOO0O0O.oOO00OOO.C8902OooO0Oo r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            oOOO0O0O.oO0oooOo.OooO r1 = oOOO0O0O.oOO00OOO.OooO0OO.o0000o0
            oOOO0O0O.oOO00OOO.OooO0OO r2 = r2.OooO00o(r1)
            if (r2 == 0) goto L_0x001b
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r2.OooO0Oo()
            oOOO0O0O.oOO00OOO.OooO r2 = oOOO0O0O.oOO00OOO.OooO.OooO0O0(r2)
            boolean r2 = r2.OooO0OO()
            if (r2 == 0) goto L_0x001b
            r0 = 1
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.X509CRLHolder.isIndirectCRL(oOOO0O0O.oOO00OOO.OooO0Oo):boolean");
    }

    private static OyIbF7L6XB parseStream(InputStream inputStream) throws IOException {
        try {
            C8825OooOOO0 OooO0oo = new C8815OooO0OO(inputStream, C3595DxDJysLV5r.OooOo0o(inputStream), true).OooO0oo();
            if (OooO0oo != null) {
                return OyIbF7L6XB.OooO00o(OooO0oo);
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
        init(OyIbF7L6XB.OooO00o(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CRLHolder)) {
            return false;
        }
        return this.x509CRL.equals(((X509CRLHolder) obj).x509CRL);
    }

    public Set getCriticalExtensionOIDs() {
        return C8935eyd3OXAZgV.HISPj7KHQ7(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.x509CRL.getEncoded();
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
        return eyd3OXAZgV.OooO00o(this.x509CRL.o0000OO0.o0000OOO);
    }

    public Date getNextUpdate() {
        OooOo00 oooOo00 = this.x509CRL.o0000OO0.o0000Oo0;
        if (oooOo00 != null) {
            return oooOo00.OooO00o();
        }
        return null;
    }

    public Set getNonCriticalExtensionOIDs() {
        return C8935eyd3OXAZgV.eyd3OXAZgV(this.extensions);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: oOOO0O0O.oOO00OOO.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: oOOO0O0O.oOO00OOO.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: oOOO0O0O.oOO00OOO.OooOOo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.oOO00Oo0.C8932DxDJysLV5r getRevokedCertificate(java.math.BigInteger r7) {
        /*
            r6 = this;
            oOOO0O0O.oOO00OOO.OooO0o r0 = r6.issuerName
            oOOO0O0O.oOO00OOO.OyIbF7L6XB r1 = r6.x509CRL
            oOOO0O0O.oOO00OOO.OooOOo r1 = r1.o0000OO0
            oOOO0O0O.oO0oooOo.OooOOOo r1 = r1.o0000Oo
            if (r1 != 0) goto L_0x0010
            oOOO0O0O.oOO00OOO.OooOOOo r1 = new oOOO0O0O.oOO00OOO.OooOOOo
            r1.<init>()
            goto L_0x001a
        L_0x0010:
            oOOO0O0O.oOO00OOO.OooOOo0 r2 = new oOOO0O0O.oOO00OOO.OooOOo0
            java.util.Enumeration r1 = r1.OooOOOo()
            r2.<init>(r1)
            r1 = r2
        L_0x001a:
            boolean r2 = r1.hasMoreElements()
            if (r2 == 0) goto L_0x0076
            java.lang.Object r2 = r1.nextElement()
            oOOO0O0O.oOO00OOO.OooOOOO r2 = (oOOO0O0O.oOO00OOO.OooOOOO) r2
            oOOO0O0O.oO0oooOo.OooOOOo r3 = r2.o0000OO0
            r4 = 0
            oOOO0O0O.oO0oooOo.cWbN6pumKk r3 = r3.OooOOOO(r4)
            oOOO0O0O.oO0oooOo.OooO0Oo r3 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r3)
            boolean r3 = r3.OooOOOO(r7)
            if (r3 == 0) goto L_0x003f
            oOOO0O0O.oOO00Oo0.DxDJysLV5r r7 = new oOOO0O0O.oOO00Oo0.DxDJysLV5r
            boolean r1 = r6.isIndirect
            r7.<init>(r2, r1, r0)
            return r7
        L_0x003f:
            boolean r3 = r6.isIndirect
            if (r3 == 0) goto L_0x001a
            oOOO0O0O.oO0oooOo.OooOOOo r3 = r2.o0000OO0
            int r3 = r3.size()
            r4 = 3
            if (r3 != r4) goto L_0x001a
            oOOO0O0O.oOO00OOO.OooO0Oo r3 = r2.o0000OO
            if (r3 != 0) goto L_0x0063
            oOOO0O0O.oO0oooOo.OooOOOo r3 = r2.o0000OO0
            int r5 = r3.size()
            if (r5 != r4) goto L_0x0063
            r4 = 2
            oOOO0O0O.oO0oooOo.cWbN6pumKk r3 = r3.OooOOOO(r4)
            oOOO0O0O.oOO00OOO.OooO0Oo r3 = oOOO0O0O.oOO00OOO.C8902OooO0Oo.OooO0Oo(r3)
            r2.o0000OO = r3
        L_0x0063:
            oOOO0O0O.oOO00OOO.OooO0Oo r2 = r2.o0000OO
            oOOO0O0O.oO0oooOo.OooO r3 = oOOO0O0O.oOO00OOO.OooO0OO.o0000o0O
            oOOO0O0O.oOO00OOO.OooO0OO r2 = r2.OooO00o(r3)
            if (r2 == 0) goto L_0x001a
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r2.OooO0Oo()
            oOOO0O0O.oOO00OOO.OooO0o r0 = oOOO0O0O.oOO00OOO.OooO0o.OooO00o(r0)
            goto L_0x001a
        L_0x0076:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.X509CRLHolder.getRevokedCertificate(java.math.BigInteger):oOOO0O0O.oOO00Oo0.DxDJysLV5r");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.oOO00OOO.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: oOOO0O0O.oOO00OOO.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: oOOO0O0O.oOO00OOO.OooOOo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Collection getRevokedCertificates() {
        /*
            r6 = this;
            oOOO0O0O.oOO00OOO.OyIbF7L6XB r0 = r6.x509CRL
            oOOO0O0O.oOO00OOO.OooOOo r0 = r0.o0000OO0
            oOOO0O0O.oO0oooOo.OooOOOo r0 = r0.o0000Oo
            r1 = 0
            if (r0 != 0) goto L_0x000c
            oOOO0O0O.oOO00OOO.OooOOOO[] r0 = new oOOO0O0O.oOO00OOO.OooOOOO[r1]
            goto L_0x0022
        L_0x000c:
            int r2 = r0.size()
            oOOO0O0O.oOO00OOO.OooOOOO[] r3 = new oOOO0O0O.oOO00OOO.OooOOOO[r2]
        L_0x0012:
            if (r1 >= r2) goto L_0x0021
            oOOO0O0O.oO0oooOo.cWbN6pumKk r4 = r0.OooOOOO(r1)
            oOOO0O0O.oOO00OOO.OooOOOO r4 = oOOO0O0O.oOO00OOO.OooOOOO.OooO00o(r4)
            r3[r1] = r4
            int r1 = r1 + 1
            goto L_0x0012
        L_0x0021:
            r0 = r3
        L_0x0022:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r0 = r0.length
            r1.<init>(r0)
            oOOO0O0O.oOO00OOO.OooO0o r0 = r6.issuerName
            oOOO0O0O.oOO00OOO.OyIbF7L6XB r2 = r6.x509CRL
            oOOO0O0O.oOO00OOO.OooOOo r2 = r2.o0000OO0
            oOOO0O0O.oO0oooOo.OooOOOo r2 = r2.o0000Oo
            if (r2 != 0) goto L_0x0038
            oOOO0O0O.oOO00OOO.OooOOOo r2 = new oOOO0O0O.oOO00OOO.OooOOOo
            r2.<init>()
            goto L_0x0042
        L_0x0038:
            oOOO0O0O.oOO00OOO.OooOOo0 r3 = new oOOO0O0O.oOO00OOO.OooOOo0
            java.util.Enumeration r2 = r2.OooOOOo()
            r3.<init>(r2)
            r2 = r3
        L_0x0042:
            boolean r3 = r2.hasMoreElements()
            if (r3 == 0) goto L_0x005d
            java.lang.Object r3 = r2.nextElement()
            oOOO0O0O.oOO00OOO.OooOOOO r3 = (oOOO0O0O.oOO00OOO.OooOOOO) r3
            oOOO0O0O.oOO00Oo0.DxDJysLV5r r4 = new oOOO0O0O.oOO00Oo0.DxDJysLV5r
            boolean r5 = r6.isIndirect
            r4.<init>(r3, r5, r0)
            r1.add(r4)
            oOOO0O0O.oOO00OOO.OooO0o r0 = r4.HISPj7KHQ7()
            goto L_0x0042
        L_0x005d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.X509CRLHolder.getRevokedCertificates():java.util.Collection");
    }

    public Date getThisUpdate() {
        return this.x509CRL.o0000OO0.o0000OOo.OooO00o();
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.x509CRL.hashCode();
    }

    public boolean isSignatureValid(C9060eyd3OXAZgV eyd3oxazgv) throws CertException {
        OyIbF7L6XB oyIbF7L6XB = this.x509CRL;
        if (!C8935eyd3OXAZgV.DxDJysLV5r(oyIbF7L6XB.o0000OO0.o0000OO, oyIbF7L6XB.o0000OO)) {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
        try {
            eyd3oxazgv.get();
            throw null;
        } catch (Exception e) {
            throw new CertException(C3038OoooO.OooO0Oo(e, new StringBuilder("unable to process signature: ")), e);
        }
    }

    public OyIbF7L6XB toASN1Structure() {
        return this.x509CRL;
    }

    public X509CRLHolder(OyIbF7L6XB oyIbF7L6XB) {
        init(oyIbF7L6XB);
    }

    public X509CRLHolder(byte[] bArr) throws IOException {
        this(parseStream(new ByteArrayInputStream(bArr)));
    }
}
