package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8815OooO0OO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8830OooOOoo;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8857OoooO0O;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000Oo.C8894HISPj7KHQ7;
import oOOO0O0O.oOO00O0o.C8901HISPj7KHQ7;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.C8903OooO0o0;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.OooOO0;
import oOOO0O0O.oOO00OOO.SJowARcXwM;
import oOOO0O0O.oOO00OOO.cWbN6pumKk;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OO0o.C8976HISPj7KHQ7;
import oOOO0O0O.oOO0OOO.DxDJysLV5r;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public class X509CertificateObject extends X509Certificate implements Wja3o2vx62 {
    private Wja3o2vx62 attrCarrier = new BsUTWEAMAI();
    private cWbN6pumKk basicConstraints;
    private SJowARcXwM c;
    private int hashValue;
    private boolean hashValueSet;
    private boolean[] keyUsage;

    public X509CertificateObject(SJowARcXwM sJowARcXwM) throws CertificateParsingException {
        this.c = sJowARcXwM;
        try {
            byte[] extensionBytes = getExtensionBytes("2.5.29.19");
            if (extensionBytes != null) {
                this.basicConstraints = cWbN6pumKk.OooO00o(C8825OooOOO0.OooO0oo(extensionBytes));
            }
            try {
                byte[] extensionBytes2 = getExtensionBytes("2.5.29.15");
                if (extensionBytes2 != null) {
                    C8850Oooo0o OooOOOO = C8850Oooo0o.OooOOOO(C8825OooOOO0.OooO0oo(extensionBytes2));
                    byte[] OooOO0o = OooOOOO.OooOO0o();
                    int length = (OooOO0o.length * 8) - OooOOOO.Wja3o2vx62();
                    int i = 9;
                    if (length >= 9) {
                        i = length;
                    }
                    this.keyUsage = new boolean[i];
                    for (int i2 = 0; i2 != length; i2++) {
                        this.keyUsage[i2] = (OooOO0o[i2 / 8] & (128 >>> (i2 % 8))) != 0;
                    }
                    return;
                }
                this.keyUsage = null;
            } catch (Exception e) {
                throw new CertificateParsingException("cannot construct KeyUsage: " + e);
            }
        } catch (Exception e2) {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + e2);
        }
    }

    private int calculateHashCode() {
        try {
            byte[] encoded = getEncoded();
            int i = 0;
            for (int i2 = 1; i2 < encoded.length; i2++) {
                i += encoded[i2] * i2;
            }
            return i;
        } catch (CertificateEncodingException unused) {
            return 0;
        }
    }

    private void checkSignature(PublicKey publicKey, Signature signature) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        SJowARcXwM sJowARcXwM = this.c;
        if (isAlgIdEqual(sJowARcXwM.o0000OOO, sJowARcXwM.o0000OO.o0000OOo)) {
            DxDJysLV5r.eyd3OXAZgV(signature, this.c.o0000OOO.OooO0OO());
            signature.initVerify(publicKey);
            signature.update(getTBSCertificate());
            if (!signature.verify(getSignature())) {
                throw new SignatureException("certificate does not verify with supplied key");
            }
            return;
        }
        throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
    }

    private static Collection getAlternativeNames(byte[] bArr) throws CertificateParsingException {
        String R7N8DF4OVS;
        if (bArr == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration OooOOOo = C8827OooOOOo.OooOOO0(bArr).OooOOOo();
            while (OooOOOo.hasMoreElements()) {
                C8903OooO0o0 OooO00o = C8903OooO0o0.OooO00o(OooOOOo.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(OooO00o.OooO0OO()));
                switch (OooO00o.OooO0OO()) {
                    case 0:
                    case 3:
                    case 5:
                        arrayList2.add(OooO00o.getEncoded());
                        break;
                    case 1:
                    case 2:
                    case 6:
                        R7N8DF4OVS = ((C8830OooOOoo) OooO00o.OooO0O0()).R7N8DF4OVS();
                        break;
                    case 4:
                        R7N8DF4OVS = eyd3OXAZgV.OooO0O0(oOOO0O0O.oOO00OO.Wja3o2vx62.Wja3o2vx62, OooO00o.OooO0O0()).toString();
                        break;
                    case 7:
                        try {
                            R7N8DF4OVS = InetAddress.getByAddress(C8821OooOO0.OooOO0O(OooO00o.OooO0O0()).o0000OO0).getHostAddress();
                            break;
                        } catch (UnknownHostException unused) {
                            break;
                        }
                    case 8:
                        R7N8DF4OVS = C8812OooO.OooOOOO(OooO00o.OooO0O0()).OooOOO();
                        break;
                    default:
                        throw new IOException("Bad tag number: " + OooO00o.OooO0OO());
                }
                arrayList2.add(R7N8DF4OVS);
                arrayList.add(Collections.unmodifiableList(arrayList2));
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e) {
            throw new CertificateParsingException(e.getMessage());
        }
    }

    private byte[] getExtensionBytes(String str) {
        OooO0OO OooO00o;
        C8902OooO0Oo oooO0Oo = this.c.o0000OO.o0000oO0;
        if (oooO0Oo == null || (OooO00o = oooO0Oo.OooO00o(new C8812OooO(str))) == null) {
            return null;
        }
        return OooO00o.OooO0O0().o0000OO0;
    }

    private boolean isAlgIdEqual(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        if (!hISPj7KHQ7.OooO00o().OooO0oO(hISPj7KHQ72.OooO00o())) {
            return false;
        }
        C8877cWbN6pumKk OooO0OO = hISPj7KHQ7.OooO0OO();
        C8854OoooO ooooO = C8854OoooO.o0000OO0;
        return OooO0OO == null ? hISPj7KHQ72.OooO0OO() == null || hISPj7KHQ72.OooO0OO().equals(ooooO) : hISPj7KHQ72.OooO0OO() == null ? hISPj7KHQ7.OooO0OO() == null || hISPj7KHQ7.OooO0OO().equals(ooooO) : hISPj7KHQ7.OooO0OO().equals(hISPj7KHQ72.OooO0OO());
    }

    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Certificate)) {
            return false;
        }
        try {
            return Arrays.equals(getEncoded(), ((Certificate) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public int getBasicConstraints() {
        cWbN6pumKk cwbn6pumkk = this.basicConstraints;
        if (cwbn6pumkk == null || !cwbn6pumkk.OooO0O0()) {
            return -1;
        }
        C8816OooO0Oo oooO0Oo = this.basicConstraints.o0000OO;
        BigInteger bigInteger = null;
        if ((oooO0Oo != null ? oooO0Oo.OooOOO0() : null) == null) {
            return Integer.MAX_VALUE;
        }
        C8816OooO0Oo oooO0Oo2 = this.basicConstraints.o0000OO;
        if (oooO0Oo2 != null) {
            bigInteger = oooO0Oo2.OooOOO0();
        }
        return bigInteger.intValue();
    }

    public Set getCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        C8902OooO0Oo oooO0Oo = this.c.o0000OO.o0000oO0;
        if (oooO0Oo == null) {
            return null;
        }
        Enumeration OooO0o0 = oooO0Oo.OooO0o0();
        while (OooO0o0.hasMoreElements()) {
            C8812OooO oooO = (C8812OooO) OooO0o0.nextElement();
            if (oooO0Oo.OooO00o(oooO).OooO0o0()) {
                hashSet.add(oooO.OooOOO());
            }
        }
        return hashSet;
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        try {
            return this.c.SJowARcXwM();
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] extensionBytes = getExtensionBytes("2.5.29.37");
        if (extensionBytes == null) {
            return null;
        }
        try {
            C8827OooOOOo oooOOOo = (C8827OooOOOo) new C8815OooO0OO(extensionBytes).OooO0oo();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i != oooOOOo.size(); i++) {
                arrayList.add(((C8812OooO) oooOOOo.OooOOOO(i)).OooOOO());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    public byte[] getExtensionValue(String str) {
        OooO0OO OooO00o;
        C8902OooO0Oo oooO0Oo = this.c.o0000OO.o0000oO0;
        if (oooO0Oo == null || (OooO00o = oooO0Oo.OooO00o(new C8812OooO(str))) == null) {
            return null;
        }
        try {
            return OooO00o.OooO0O0().getEncoded();
        } catch (Exception e) {
            throw new IllegalStateException("error parsing " + e.toString());
        }
    }

    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(OooO0OO.o0000OOo.OooOOO()));
    }

    public Principal getIssuerDN() {
        return new C8976HISPj7KHQ7(this.c.o0000OO.o0000Oo0);
    }

    public boolean[] getIssuerUniqueID() {
        C8850Oooo0o oooo0o = this.c.o0000OO.o0000o0o;
        if (oooo0o == null) {
            return null;
        }
        byte[] OooOO0o = oooo0o.OooOO0o();
        int length = (OooOO0o.length * 8) - oooo0o.Wja3o2vx62();
        boolean[] zArr = new boolean[length];
        for (int i = 0; i != length; i++) {
            zArr[i] = (OooOO0o[i / 8] & (128 >>> (i % 8))) != 0;
        }
        return zArr;
    }

    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.c.o0000OO.o0000Oo0.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public boolean[] getKeyUsage() {
        return this.keyUsage;
    }

    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        C8902OooO0Oo oooO0Oo = this.c.o0000OO.o0000oO0;
        if (oooO0Oo == null) {
            return null;
        }
        Enumeration OooO0o0 = oooO0Oo.OooO0o0();
        while (OooO0o0.hasMoreElements()) {
            C8812OooO oooO = (C8812OooO) OooO0o0.nextElement();
            if (!oooO0Oo.OooO00o(oooO).OooO0o0()) {
                hashSet.add(oooO.OooOOO());
            }
        }
        return hashSet;
    }

    public Date getNotAfter() {
        return this.c.o0000OO.o0000OoO.OooO00o();
    }

    public Date getNotBefore() {
        return this.c.o0000OO.o0000Oo.OooO00o();
    }

    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.getPublicKey(this.c.o0000OO.o0000o0O);
        } catch (IOException unused) {
            return null;
        }
    }

    public BigInteger getSerialNumber() {
        return this.c.o0000OO.o0000OOO.OooOOO0();
    }

    public String getSigAlgName() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null) {
            String property = provider.getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if (property != null) {
                return property;
            }
        }
        Provider[] providers = Security.getProviders();
        for (int i = 0; i != providers.length; i++) {
            Provider provider2 = providers[i];
            String property2 = provider2.getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if (property2 != null) {
                return property2;
            }
        }
        return getSigAlgOID();
    }

    public String getSigAlgOID() {
        return this.c.o0000OOO.OooO00o().OooOOO();
    }

    public byte[] getSigAlgParams() {
        if (this.c.o0000OOO.OooO0OO() != null) {
            try {
                return this.c.o0000OOO.OooO0OO().BsUTWEAMAI().SJowARcXwM();
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public byte[] getSignature() {
        return this.c.o0000OOo.OooOOO();
    }

    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(OooO0OO.o0000OOO.OooOOO()));
    }

    public Principal getSubjectDN() {
        return new C8976HISPj7KHQ7(this.c.o0000OO.o0000o0);
    }

    public boolean[] getSubjectUniqueID() {
        C8850Oooo0o oooo0o = this.c.o0000OO.o0000o;
        if (oooo0o == null) {
            return null;
        }
        byte[] OooOO0o = oooo0o.OooOO0o();
        int length = (OooOO0o.length * 8) - oooo0o.Wja3o2vx62();
        boolean[] zArr = new boolean[length];
        for (int i = 0; i != length; i++) {
            zArr[i] = (OooOO0o[i / 8] & (128 >>> (i % 8))) != 0;
        }
        return zArr;
    }

    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.c.o0000OO.o0000o0.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.c.o0000OO.SJowARcXwM();
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    public int getVersion() {
        return this.c.o0000OO.o0000OO.OooOOo() + 1;
    }

    public boolean hasUnsupportedCriticalExtension() {
        C8902OooO0Oo oooO0Oo;
        if (getVersion() != 3 || (oooO0Oo = this.c.o0000OO.o0000oO0) == null) {
            return false;
        }
        Enumeration OooO0o0 = oooO0Oo.OooO0o0();
        while (OooO0o0.hasMoreElements()) {
            C8812OooO oooO = (C8812OooO) OooO0o0.nextElement();
            String OooOOO = oooO.OooOOO();
            if (!OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.OooO0O0) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.HISPj7KHQ7) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.Wja3o2vx62) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.eyd3OXAZgV) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.SJowARcXwM) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.DxDJysLV5r) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.BsUTWEAMAI) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.R7N8DF4OVS) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.cWbN6pumKk) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.OyIbF7L6XB) && !OooOOO.equals(oOOO0O0O.oOO0OOO.eyd3OXAZgV.OooO00o) && oooO0Oo.OooO00o(oooO).OooO0o0()) {
                return true;
            }
        }
        return false;
    }

    public synchronized int hashCode() {
        try {
            if (!this.hashValueSet) {
                this.hashValue = calculateHashCode();
                this.hashValueSet = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.hashValue;
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public String toString() {
        Object eyd3oxazgv;
        StringBuffer stringBuffer = new StringBuffer("  [0]         Version: ");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(getVersion());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("         SerialNumber: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("             IssuerDN: ");
        stringBuffer.append(getIssuerDN());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("           Start Date: ");
        stringBuffer.append(getNotBefore());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("           Final Date: ");
        stringBuffer.append(getNotAfter());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            SubjectDN: ");
        stringBuffer.append(getSubjectDN());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("           Public Key: ");
        stringBuffer.append(getPublicKey());
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("  Signature Algorithm: ");
        stringBuffer.append(getSigAlgName());
        stringBuffer.append(Wja3o2vx62);
        byte[] signature = getSignature();
        stringBuffer.append("            Signature: ");
        stringBuffer.append(new String(C9200eyd3OXAZgV.DxDJysLV5r(0, 20, signature)));
        stringBuffer.append(Wja3o2vx62);
        int i = 20;
        while (i < signature.length) {
            int length = signature.length - 20;
            stringBuffer.append("                       ");
            stringBuffer.append(i < length ? new String(C9200eyd3OXAZgV.DxDJysLV5r(i, 20, signature)) : new String(C9200eyd3OXAZgV.DxDJysLV5r(i, signature.length - i, signature)));
            stringBuffer.append(Wja3o2vx62);
            i += 20;
        }
        C8902OooO0Oo oooO0Oo = this.c.o0000OO.o0000oO0;
        if (oooO0Oo != null) {
            Enumeration OooO0o0 = oooO0Oo.OooO0o0();
            if (OooO0o0.hasMoreElements()) {
                stringBuffer.append("       Extensions: \n");
            }
            while (OooO0o0.hasMoreElements()) {
                C8812OooO oooO = (C8812OooO) OooO0o0.nextElement();
                OooO0OO OooO00o = oooO0Oo.OooO00o(oooO);
                if (OooO00o.OooO0O0() != null) {
                    C8815OooO0OO oooO0OO = new C8815OooO0OO(OooO00o.OooO0O0().o0000OO0);
                    stringBuffer.append("                       critical(");
                    stringBuffer.append(OooO00o.OooO0o0());
                    stringBuffer.append(") ");
                    try {
                        if (oooO.OooO0oO(OooO0OO.o0000Oo0)) {
                            eyd3oxazgv = cWbN6pumKk.OooO00o(oooO0OO.OooO0oo());
                        } else if (oooO.OooO0oO(OooO0OO.o0000OO)) {
                            eyd3oxazgv = OooOO0.OooO00o(oooO0OO.OooO0oo());
                        } else if (oooO.OooO0oO(C8894HISPj7KHQ7.HISPj7KHQ7)) {
                            eyd3oxazgv = new oOOO0O0O.oOO000Oo.Wja3o2vx62((C8850Oooo0o) oooO0OO.OooO0oo());
                        } else if (oooO.OooO0oO(C8894HISPj7KHQ7.Wja3o2vx62)) {
                            eyd3oxazgv = new oOOO0O0O.oOO000Oo.eyd3OXAZgV((C8857OoooO0O) oooO0OO.OooO0oo(), 0);
                        } else if (oooO.OooO0oO(C8894HISPj7KHQ7.eyd3OXAZgV)) {
                            eyd3oxazgv = new oOOO0O0O.oOO000Oo.eyd3OXAZgV((C8857OoooO0O) oooO0OO.OooO0oo(), 1);
                        } else {
                            stringBuffer.append(oooO.OooOOO());
                            stringBuffer.append(" value = ");
                            stringBuffer.append(C8901HISPj7KHQ7.Wja3o2vx62(oooO0OO.OooO0oo()));
                            stringBuffer.append(Wja3o2vx62);
                        }
                        stringBuffer.append(eyd3oxazgv);
                        stringBuffer.append(Wja3o2vx62);
                    } catch (Exception unused) {
                        stringBuffer.append(oooO.OooOOO());
                        stringBuffer.append(" value = *****");
                    }
                }
                stringBuffer.append(Wja3o2vx62);
            }
        }
        return stringBuffer.toString();
    }

    public final void verify(PublicKey publicKey) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        Signature signature;
        String Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(this.c.o0000OOO);
        try {
            signature = Signature.getInstance(Wja3o2vx62, BouncyCastleProvider.PROVIDER_NAME);
        } catch (Exception unused) {
            signature = Signature.getInstance(Wja3o2vx62);
        }
        checkSignature(publicKey, signature);
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.c.o0000OO.o0000OoO.OooO0OO());
        } else if (date.getTime() < getNotBefore().getTime()) {
            throw new CertificateNotYetValidException("certificate not valid till " + this.c.o0000OO.o0000Oo.OooO0OO());
        }
    }

    public final void verify(PublicKey publicKey, String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        String Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(this.c.o0000OOO);
        checkSignature(publicKey, str != null ? Signature.getInstance(Wja3o2vx62, str) : Signature.getInstance(Wja3o2vx62));
    }

    public final void verify(PublicKey publicKey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        String Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(this.c.o0000OOO);
        checkSignature(publicKey, provider != null ? Signature.getInstance(Wja3o2vx62, provider) : Signature.getInstance(Wja3o2vx62));
    }
}
