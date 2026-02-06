package org.bouncycastle.pqc.jcajce.provider;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6683Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0O0o.eyd3OXAZgV;
import oOOO0O0O.oOO0O0o0.HISPj7KHQ7;

public class BouncyCastlePQCProvider extends Provider {
    private static final String[] ALGORITHMS = {"SPHINCS", "LMS", "NH", "XMSS", "SPHINCSPlus", "CMCE", "Frodo", "SABER", "Picnic", "NTRU", "Falcon", "Kyber", "Dilithium", "NTRUPrime", "BIKE", "HQC"};
    private static final String ALGORITHM_PACKAGE = "org.bouncycastle.pqc.jcajce.provider.";
    public static final HISPj7KHQ7 CONFIGURATION = null;
    public static String PROVIDER_NAME = "BCPQC";
    private static String info = "BouncyCastle Post-Quantum Security Provider v1.72";
    private static final Map keyInfoConverters = new HashMap();

    public BouncyCastlePQCProvider() {
        super(PROVIDER_NAME, 1.72d, info);
        AccessController.doPrivileged(new C6683Wja3o2vx62(this, 3));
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
        oOOO0O0O.oOO0O.HISPj7KHQ7 asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(oooOOO.OooO00o().OooO00o());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.Wja3o2vx62(oooOOO);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        int i = 0;
        while (i != strArr.length) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(strArr[i]);
            OooOO0O.append("$Mappings");
            Class loadClass = loadClass(BouncyCastlePQCProvider.class, OooOO0O.toString());
            if (loadClass == null) {
                i++;
            } else {
                try {
                    C2371HISPj7KHQ7.OooOo00(loadClass.newInstance());
                    throw null;
                } catch (Exception e) {
                    throw new InternalError("cannot create instance of " + str + strArr[i] + "$Mappings : " + e);
                }
            }
        }
    }

    public static Class loadClass(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new eyd3OXAZgV(str, 2));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void setup() {
        loadAlgorithms(ALGORITHM_PACKAGE, ALGORITHMS);
    }

    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException(OooOOO0.OooO00o("duplicate provider key (", str, ") found"));
    }

    public void addAttributes(String str, Map<String, String> map) {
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
        synchronized (CONFIGURATION) {
        }
    }

    public void addAlgorithm(String str, String str2, Map<String, String> map) {
        addAlgorithm(str, str2);
        addAttributes(str, map);
    }

    public void addAlgorithm(String str, C8812OooO oooO, String str2) {
        if (containsKey(str + "." + str2)) {
            addAlgorithm(str + "." + oooO, str2);
            addAlgorithm(str + ".OID." + oooO, str2);
            return;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.OooO00o("primary key (", str, ".", str2, ") not found"));
    }

    public void addAlgorithm(String str, C8812OooO oooO, String str2, Map<String, String> map) {
        addAlgorithm(str, oooO, str2);
        addAttributes(str + "." + oooO, map);
        addAttributes(str + ".OID." + oooO, map);
    }
}
