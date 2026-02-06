package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedOutputStream;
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
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import oOOO0O0O.o00O0OoO.C2183OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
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
import oOOO0O0O.oOO0.Wja3o2vx62;
import oOOO0O0O.oOO000Oo.C8894HISPj7KHQ7;
import oOOO0O0O.oOO00O0o.C8901HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.C8903OooO0o0;
import oOOO0O0O.oOO00OOO.C8910OooOOoo;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.OooOO0;
import oOOO0O0O.oOO00OOO.SJowARcXwM;
import oOOO0O0O.oOO00OOO.cWbN6pumKk;
import oOOO0O0O.oOO0O0Oo.C8971HISPj7KHQ7;
import oOOO0O0O.oOO0O0Oo.C8972Wja3o2vx62;
import oOOO0O0O.oOO0OO0O.eyd3OXAZgV;
import oOOO0O0O.oOO0OO0o.C8976HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;
import org.bouncycastle.jcajce.CompositePublicKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

abstract class X509CertificateImpl extends X509Certificate {
    protected cWbN6pumKk basicConstraints;
    protected eyd3OXAZgV bcHelper;
    protected SJowARcXwM c;
    protected boolean[] keyUsage;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    public X509CertificateImpl(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, cWbN6pumKk cwbn6pumkk, boolean[] zArr, String str, byte[] bArr) {
        this.bcHelper = eyd3oxazgv;
        this.c = sJowARcXwM;
        this.basicConstraints = cwbn6pumkk;
        this.keyUsage = zArr;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
    }

    private void checkSignature(PublicKey publicKey, Signature signature, C8877cWbN6pumKk cwbn6pumkk, byte[] bArr) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        SJowARcXwM sJowARcXwM = this.c;
        if (isAlgIdEqual(sJowARcXwM.o0000OOO, sJowARcXwM.o0000OO.o0000OOo)) {
            C8972Wja3o2vx62.DxDJysLV5r(signature, cwbn6pumkk);
            signature.initVerify(publicKey);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new Wja3o2vx62(signature), 512);
                this.c.o0000OO.BsUTWEAMAI().OooO0Oo(bufferedOutputStream);
                bufferedOutputStream.close();
                if (!signature.verify(bArr)) {
                    throw new SignatureException("certificate does not verify with supplied key");
                }
            } catch (IOException e) {
                throw new CertificateEncodingException(e.toString());
            }
        } else {
            throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
        }
    }

    private void doVerify(PublicKey publicKey, C8971HISPj7KHQ7 hISPj7KHQ7) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
        SignatureException e;
        boolean z = publicKey instanceof CompositePublicKey;
        int i = 0;
        if (z) {
            HISPj7KHQ7 hISPj7KHQ72 = this.c.o0000OOO;
            int i2 = C8972Wja3o2vx62.HISPj7KHQ7;
            if (C8894HISPj7KHQ7.OooO0O0.OooO0oO(hISPj7KHQ72.OooO00o())) {
                List<PublicKey> publicKeys = ((CompositePublicKey) publicKey).getPublicKeys();
                C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(this.c.o0000OOO.OooO0OO());
                C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(C8850Oooo0o.OooOOOO(this.c.o0000OOo).OooOO0o());
                boolean z2 = false;
                while (i != publicKeys.size()) {
                    if (publicKeys.get(i) != null) {
                        HISPj7KHQ7 OooO0O0 = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(i));
                        try {
                            checkSignature(publicKeys.get(i), hISPj7KHQ7.HISPj7KHQ7(C8972Wja3o2vx62.Wja3o2vx62(OooO0O0)), OooO0O0.OooO0OO(), C8850Oooo0o.OooOOOO(OooOOO02.OooOOOO(i)).OooOO0o());
                            e = null;
                            z2 = true;
                        } catch (SignatureException e2) {
                            e = e2;
                        }
                        if (e != null) {
                            throw e;
                        }
                    }
                    i++;
                }
                if (!z2) {
                    throw new InvalidKeyException("no matching key found");
                }
                return;
            }
        }
        HISPj7KHQ7 hISPj7KHQ73 = this.c.o0000OOO;
        int i3 = C8972Wja3o2vx62.HISPj7KHQ7;
        if (C8894HISPj7KHQ7.OooO0O0.OooO0oO(hISPj7KHQ73.OooO00o())) {
            C8827OooOOOo OooOOO03 = C8827OooOOOo.OooOOO0(this.c.o0000OOO.OooO0OO());
            C8827OooOOOo OooOOO04 = C8827OooOOOo.OooOOO0(C8850Oooo0o.OooOOOO(this.c.o0000OOo).OooOO0o());
            boolean z3 = false;
            while (i != OooOOO04.size()) {
                HISPj7KHQ7 OooO0O02 = HISPj7KHQ7.OooO0O0(OooOOO03.OooOOOO(i));
                try {
                    checkSignature(publicKey, hISPj7KHQ7.HISPj7KHQ7(C8972Wja3o2vx62.Wja3o2vx62(OooO0O02)), OooO0O02.OooO0OO(), C8850Oooo0o.OooOOOO(OooOOO04.OooOOOO(i)).OooOO0o());
                    e = null;
                    z3 = true;
                } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                    e = null;
                } catch (SignatureException e3) {
                    e = e3;
                }
                if (e == null) {
                    i++;
                } else {
                    throw e;
                }
            }
            if (!z3) {
                throw new InvalidKeyException("no matching key found");
            }
            return;
        }
        Signature HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7(C8972Wja3o2vx62.Wja3o2vx62(this.c.o0000OOO));
        if (z) {
            List<PublicKey> publicKeys2 = ((CompositePublicKey) publicKey).getPublicKeys();
            while (i != publicKeys2.size()) {
                try {
                    checkSignature(publicKeys2.get(i), HISPj7KHQ7, this.c.o0000OOO.OooO0OO(), getSignature());
                    return;
                } catch (InvalidKeyException unused2) {
                    i++;
                }
            }
            throw new InvalidKeyException("no matching signature found");
        }
        checkSignature(publicKey, HISPj7KHQ7, this.c.o0000OOO.OooO0OO(), getSignature());
    }

    private static Collection getAlternativeNames(SJowARcXwM sJowARcXwM, String str) throws CertificateParsingException {
        String R7N8DF4OVS;
        byte[] extensionOctets = getExtensionOctets(sJowARcXwM, str);
        if (extensionOctets == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration OooOOOo = C8827OooOOOo.OooOOO0(extensionOctets).OooOOOo();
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
                        R7N8DF4OVS = oOOO0O0O.oOO00OO0.eyd3OXAZgV.OooO0O0(oOOO0O0O.oOO00OO.Wja3o2vx62.Wja3o2vx62, OooO00o.OooO0O0()).toString();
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

    public static byte[] getExtensionOctets(SJowARcXwM sJowARcXwM, String str) {
        C8821OooOO0 extensionValue = getExtensionValue(sJowARcXwM, str);
        if (extensionValue != null) {
            return extensionValue.o0000OO0;
        }
        return null;
    }

    public static C8821OooOO0 getExtensionValue(SJowARcXwM sJowARcXwM, String str) {
        OooO0OO OooO00o;
        C8902OooO0Oo oooO0Oo = sJowARcXwM.o0000OO.o0000oO0;
        if (oooO0Oo == null || (OooO00o = oooO0Oo.OooO00o(new C8812OooO(str))) == null) {
            return null;
        }
        return OooO00o.OooO0O0();
    }

    private boolean isAlgIdEqual(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        if (!hISPj7KHQ7.OooO00o().OooO0oO(hISPj7KHQ72.OooO00o())) {
            return false;
        }
        if (oOOO0O0O.oOOO00oO.cWbN6pumKk.Wja3o2vx62("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            C8877cWbN6pumKk OooO0OO = hISPj7KHQ7.OooO0OO();
            C8854OoooO ooooO = C8854OoooO.o0000OO0;
            if (OooO0OO == null) {
                return hISPj7KHQ72.OooO0OO() == null || hISPj7KHQ72.OooO0OO().equals(ooooO);
            }
            if (hISPj7KHQ72.OooO0OO() == null) {
                return hISPj7KHQ7.OooO0OO() == null || hISPj7KHQ7.OooO0OO().equals(ooooO);
            }
        }
        if (hISPj7KHQ7.OooO0OO() != null) {
            return hISPj7KHQ7.OooO0OO().equals(hISPj7KHQ72.OooO0OO());
        }
        if (hISPj7KHQ72.OooO0OO() != null) {
            return hISPj7KHQ72.OooO0OO().equals(hISPj7KHQ7.OooO0OO());
        }
        return true;
    }

    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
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

    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] extensionOctets = getExtensionOctets(this.c, "2.5.29.37");
        if (extensionOctets == null) {
            return null;
        }
        try {
            C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(C8825OooOOO0.OooO0oo(extensionOctets));
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i != OooOOO0.size(); i++) {
                arrayList.add(((C8812OooO) OooOOO0.OooOOOO(i)).OooOOO());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(this.c, OooO0OO.o0000OOo.OooOOO());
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

    public oOOO0O0O.oOO00OO0.eyd3OXAZgV getIssuerX500Name() {
        return this.c.o0000OO.o0000Oo0;
    }

    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.c.o0000OO.o0000Oo0.SJowARcXwM());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public boolean[] getKeyUsage() {
        boolean[] zArr = this.keyUsage;
        if (zArr == null) {
            return null;
        }
        return (boolean[]) zArr.clone();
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
        return this.sigAlgName;
    }

    public String getSigAlgOID() {
        return this.c.o0000OOO.OooO00o().OooOOO();
    }

    public byte[] getSigAlgParams() {
        return C3607eyd3OXAZgV.OooO0o(this.sigAlgParams);
    }

    public byte[] getSignature() {
        return this.c.o0000OOo.OooOOO();
    }

    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(this.c, OooO0OO.o0000OOO.OooOOO());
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

    public oOOO0O0O.oOO00OO0.eyd3OXAZgV getSubjectX500Name() {
        return this.c.o0000OO.o0000o0;
    }

    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.c.o0000OO.o0000o0.SJowARcXwM());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode subject DN");
        }
    }

    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.c.o0000OO.SJowARcXwM();
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    public C8910OooOOoo getTBSCertificateNative() {
        return this.c.o0000OO;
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
            if (!oooO.OooO0oO(OooO0OO.o0000OO) && !oooO.OooO0oO(OooO0OO.o0000oO0) && !oooO.OooO0oO(OooO0OO.o0000oOO) && !oooO.OooO0oO(OooO0OO.o000) && !oooO.OooO0oO(OooO0OO.o0000o) && !oooO.OooO0oO(OooO0OO.o0000o0) && !oooO.OooO0oO(OooO0OO.o0000OoO) && !oooO.OooO0oO(OooO0OO.o0000oo0) && !oooO.OooO0oO(OooO0OO.o0000Oo0) && !oooO.OooO0oO(OooO0OO.o0000OOO) && !oooO.OooO0oO(OooO0OO.o0000o0o) && oooO0Oo.OooO00o(oooO).OooO0o0()) {
                return true;
            }
        }
        return false;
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
        int i = C8972Wja3o2vx62.HISPj7KHQ7;
        int length = signature.length;
        stringBuffer.append("            Signature: ");
        if (length > 20) {
            stringBuffer.append(C9200eyd3OXAZgV.BsUTWEAMAI(0, 20, signature));
            stringBuffer.append(Wja3o2vx62);
            int i2 = 20;
            while (i2 < signature.length) {
                int length2 = signature.length - 20;
                stringBuffer.append("                       ");
                stringBuffer.append(i2 < length2 ? C9200eyd3OXAZgV.BsUTWEAMAI(i2, 20, signature) : C9200eyd3OXAZgV.BsUTWEAMAI(i2, signature.length - i2, signature));
                stringBuffer.append(Wja3o2vx62);
                i2 += 20;
            }
        } else {
            stringBuffer.append(C9200eyd3OXAZgV.BsUTWEAMAI(0, signature.length, signature));
            stringBuffer.append(Wja3o2vx62);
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
                            eyd3oxazgv = new oOOO0O0O.oOO000Oo.Wja3o2vx62(C8850Oooo0o.OooOOOO(oooO0OO.OooO0oo()));
                        } else if (oooO.OooO0oO(C8894HISPj7KHQ7.Wja3o2vx62)) {
                            eyd3oxazgv = new oOOO0O0O.oOO000Oo.eyd3OXAZgV(C8857OoooO0O.OooOO0O(oooO0OO.OooO0oo()), 0);
                        } else if (oooO.OooO0oO(C8894HISPj7KHQ7.eyd3OXAZgV)) {
                            eyd3oxazgv = new oOOO0O0O.oOO000Oo.eyd3OXAZgV(C8857OoooO0O.OooOO0O(oooO0OO.OooO0oo()), 1);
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
        doVerify(publicKey, new HISPj7KHQ7(this));
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.c.o0000OO.o0000OoO.OooO0OO());
        } else if (date.getTime() < getNotBefore().getTime()) {
            throw new CertificateNotYetValidException("certificate not valid till " + this.c.o0000OO.o0000Oo.OooO0OO());
        }
    }

    public final void verify(PublicKey publicKey, String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        doVerify(publicKey, new C2183OooOOO0(str));
    }

    public final void verify(PublicKey publicKey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        try {
            doVerify(publicKey, new C3471R7N8DF4OVS(provider, 14));
        } catch (NoSuchProviderException e) {
            throw new NoSuchAlgorithmException("provider issue: " + e.getMessage());
        }
    }

    public byte[] getExtensionValue(String str) {
        C8821OooOO0 extensionValue = getExtensionValue(this.c, str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return extensionValue.getEncoded();
        } catch (Exception e) {
            throw new IllegalStateException("error parsing " + e.toString());
        }
    }
}
