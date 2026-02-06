package org.bouncycastle.jce.provider;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6683Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooo0.C8886HISPj7KHQ7;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00Ooo.C8937DxDJysLV5r;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOO0O0o0.HISPj7KHQ7;
import oOOO0O0O.oOO0OOO.Wja3o2vx62;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOO0oo.C9153HISPj7KHQ7;
import org.bouncycastle.crypto.CryptoServiceConstraintsException;
import org.bouncycastle.pqc.jcajce.provider.picnic.BCPicnicPublicKey;

public final class BouncyCastleProvider extends Provider {
    private static final String[] ASYMMETRIC_CIPHERS = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus"};
    private static final String[] ASYMMETRIC_GENERIC = {"X509", "IES", "COMPOSITE", "EXTERNAL"};
    private static final String ASYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.asymmetric.";
    public static final HISPj7KHQ7 CONFIGURATION = new Wja3o2vx62();
    private static final String[] DIGESTS = {"GOST3411", "Keccak", "MD2", "MD4", SameMD5.TAG, "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};
    private static final String DIGEST_PACKAGE = "org.bouncycastle.jcajce.provider.digest.";
    private static final String[] KEYSTORES = {PROVIDER_NAME, "BCFKS", "PKCS12"};
    private static final String KEYSTORE_PACKAGE = "org.bouncycastle.jcajce.provider.keystore.";
    private static final Logger LOG;
    public static final String PROVIDER_NAME = "BC";
    private static final String[] SECURE_RANDOMS = {"DRBG"};
    private static final String SECURE_RANDOM_PACKAGE = "org.bouncycastle.jcajce.provider.drbg.";
    private static final C8937DxDJysLV5r[] SYMMETRIC_CIPHERS = {service("AES", 256), service("ARC4", 20), service("ARIA", 256), service("Blowfish", 128), service("Camellia", 256), service("CAST5", 128), service("CAST6", 256), service("ChaCha", 128), service("DES", 56), service("DESede", 112), service("GOST28147", 128), service("Grainv1", 128), service("Grain128", 128), service("HC128", 128), service("HC256", 256), service("IDEA", 128), service("Noekeon", 128), service("RC2", 128), service("RC5", 128), service("RC6", 256), service("Rijndael", 256), service("Salsa20", 128), service("SEED", 128), service("Serpent", 256), service("Shacal2", 128), service("Skipjack", 80), service("SM4", 128), service("TEA", 128), service("Twofish", 256), service("Threefish", 128), service("VMPC", 128), service("VMPCKSA3", 128), service("XTEA", 128), service("XSalsa20", 128), service("OpenSSLPBKDF", 128), service("DSTU7624", 256), service("GOST3412_2015", 256), service("Zuc", 128)};
    private static final String[] SYMMETRIC_GENERIC = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
    private static final String[] SYMMETRIC_MACS = {"SipHash", "SipHash128", "Poly1305"};
    private static final String SYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.symmetric.";
    private static String info = "BouncyCastle Security Provider v1.72";
    private static final Map keyInfoConverters = new HashMap();
    private static final Class revChkClass;

    static {
        Class<BouncyCastleProvider> cls = BouncyCastleProvider.class;
        LOG = Logger.getLogger(cls.getName());
        revChkClass = eyd3OXAZgV.OooOOO0(cls, "java.security.cert.PKIXRevocationChecker");
    }

    public BouncyCastleProvider() {
        super(PROVIDER_NAME, 1.72d, info);
        AccessController.doPrivileged(new C6683Wja3o2vx62(this, 2));
    }

    private static oOOO0O0O.oOO0O.HISPj7KHQ7 getAsymmetricKeyInfoConverter(C8812OooO oooO) {
        oOOO0O0O.oOO0O.HISPj7KHQ7 hISPj7KHQ7;
        Map map = keyInfoConverters;
        synchronized (map) {
            hISPj7KHQ7 = (oOOO0O0O.oOO0O.HISPj7KHQ7) map.get(oooO);
        }
        return hISPj7KHQ7;
    }

    public static PrivateKey getPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        oOOO0O0O.oOO0O.HISPj7KHQ7 asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(bsUTWEAMAI.OooO0Oo().OooO00o());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.HISPj7KHQ7(bsUTWEAMAI);
    }

    public static PublicKey getPublicKey(OooOOO oooOOO) throws IOException {
        if (oooOOO.OooO00o().OooO00o().OooOOo0(C8886HISPj7KHQ7.OooO0Oo)) {
            new C9153HISPj7KHQ7(5);
            return new BCPicnicPublicKey(oooOOO);
        }
        oOOO0O0O.oOO0O.HISPj7KHQ7 asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(oooOOO.OooO00o().OooO00o());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.Wja3o2vx62(oooOOO);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i = 0; i != strArr.length; i++) {
            loadServiceClass(str, strArr[i]);
        }
    }

    private void loadPQCKeys() {
        addKeyInfoConverter(C8886HISPj7KHQ7.cWbN6pumKk, new C9153HISPj7KHQ7(9));
        addKeyInfoConverter(C8886HISPj7KHQ7.SJowARcXwM, new C9153HISPj7KHQ7(9));
        addKeyInfoConverter(C8886HISPj7KHQ7.OyIbF7L6XB, new C9153HISPj7KHQ7(9));
        addKeyInfoConverter(C8886HISPj7KHQ7.OooO00o, new C9153HISPj7KHQ7(9));
        addKeyInfoConverter(C8886HISPj7KHQ7.OooO0O0, new C9153HISPj7KHQ7(9));
        addKeyInfoConverter(cWbN6pumKk.DxDJysLV5r, new C9153HISPj7KHQ7(7));
        addKeyInfoConverter(cWbN6pumKk.BsUTWEAMAI, new C9153HISPj7KHQ7(4));
        addKeyInfoConverter(cWbN6pumKk.R7N8DF4OVS, new C9153HISPj7KHQ7(10));
        addKeyInfoConverter(oOOO0O0O.oOO000.HISPj7KHQ7.HISPj7KHQ7, new C9153HISPj7KHQ7(10));
        addKeyInfoConverter(cWbN6pumKk.cWbN6pumKk, new C9153HISPj7KHQ7(11));
        addKeyInfoConverter(oOOO0O0O.oOO000.HISPj7KHQ7.Wja3o2vx62, new C9153HISPj7KHQ7(11));
        addKeyInfoConverter(cWbN6pumKk.Wja3o2vx62, new C9153HISPj7KHQ7(1));
        addKeyInfoConverter(cWbN6pumKk.eyd3OXAZgV, new C9153HISPj7KHQ7(0));
        addKeyInfoConverter(cWbN6pumKk.HISPj7KHQ7, new C9153HISPj7KHQ7(8));
        addKeyInfoConverter(cWbN6pumKk.SJowARcXwM, new C9153HISPj7KHQ7(6));
        addKeyInfoConverter(cWbN6pumKk.OyIbF7L6XB, new C9153HISPj7KHQ7(6));
        addKeyInfoConverter(DxDJysLV5r.OoooOOo, new C9153HISPj7KHQ7(3));
        addKeyInfoConverter(C8886HISPj7KHQ7.OooO0Oo, new C9153HISPj7KHQ7(5));
        addKeyInfoConverter(C8886HISPj7KHQ7.OooOOo0, new C9153HISPj7KHQ7(2));
        addKeyInfoConverter(C8886HISPj7KHQ7.OooOOo, new C9153HISPj7KHQ7(2));
    }

    private void loadServiceClass(String str, String str2) {
        Class OooOOO0 = eyd3OXAZgV.OooOOO0(BouncyCastleProvider.class, str + str2 + "$Mappings");
        if (OooOOO0 != null) {
            try {
                C2371HISPj7KHQ7.OooOo00(OooOOO0.newInstance());
                throw null;
            } catch (Exception e) {
                throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e);
            }
        }
    }

    private static C8937DxDJysLV5r service(String str, int i) {
        return new oOOO0O0O.oOO0OOO.HISPj7KHQ7(str, i);
    }

    /* access modifiers changed from: private */
    public void setup() {
        String str;
        String str2;
        loadAlgorithms(DIGEST_PACKAGE, DIGESTS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_GENERIC);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_MACS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_CIPHERS);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_GENERIC);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_CIPHERS);
        loadAlgorithms(KEYSTORE_PACKAGE, KEYSTORES);
        loadAlgorithms(SECURE_RANDOM_PACKAGE, SECURE_RANDOMS);
        loadPQCKeys();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = revChkClass;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", str);
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", str);
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException(OooOOO0.OooO00o("duplicate provider key (", str, ") found"));
    }

    public void addAttributes(String str, Map<String, String> map) {
        put(str + " ImplementedIn", "Software");
        for (String next : map.keySet()) {
            String OooO0oo = C0810OooO0o.OooO0oo(str, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, next);
            if (!containsKey(OooO0oo)) {
                put(OooO0oo, map.get(next));
            } else {
                throw new IllegalStateException(OooOOO0.OooO00o("duplicate provider attribute key (", OooO0oo, ") found"));
            }
        }
    }

    public void addKeyInfoConverter(C8812OooO oooO, oOOO0O0O.oOO0O.HISPj7KHQ7 hISPj7KHQ7) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(oooO, hISPj7KHQ7);
        }
    }

    public oOOO0O0O.oOO0O.HISPj7KHQ7 getKeyInfoConverter(C8812OooO oooO) {
        return (oOOO0O0O.oOO0O.HISPj7KHQ7) keyInfoConverters.get(oooO);
    }

    public boolean hasAlgorithm(String str, String str2) {
        if (!containsKey(str + "." + str2)) {
            StringBuilder sb = new StringBuilder("Alg.Alias.");
            sb.append(str);
            sb.append(".");
            sb.append(str2);
            return containsKey(sb.toString());
        }
    }

    public void setParameter(String str, Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = CONFIGURATION;
        synchronized (hISPj7KHQ7) {
            ((Wja3o2vx62) hISPj7KHQ7).DxDJysLV5r(str, obj);
        }
    }

    private void loadAlgorithms(String str, C8937DxDJysLV5r[] dxDJysLV5rArr) {
        for (int i = 0; i != dxDJysLV5rArr.length; i++) {
            C8937DxDJysLV5r dxDJysLV5r = dxDJysLV5rArr[i];
            try {
                C8944OyIbF7L6XB.HISPj7KHQ7();
                loadServiceClass(str, dxDJysLV5r.HISPj7KHQ7());
            } catch (CryptoServiceConstraintsException unused) {
                Logger logger = LOG;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine("service for " + dxDJysLV5r.HISPj7KHQ7() + " ignored due to constraints");
                }
            }
        }
    }

    public void addAlgorithm(String str, String str2, Map<String, String> map) {
        addAlgorithm(str, str2);
        addAttributes(str, map);
    }

    public void addAlgorithm(String str, C8812OooO oooO, String str2) {
        addAlgorithm(str + "." + oooO, str2);
        addAlgorithm(str + ".OID." + oooO, str2);
    }

    public void addAlgorithm(String str, C8812OooO oooO, String str2, Map<String, String> map) {
        addAlgorithm(str, oooO, str2);
        addAttributes(str + "." + oooO, map);
        addAttributes(str + ".OID." + oooO, map);
    }
}
