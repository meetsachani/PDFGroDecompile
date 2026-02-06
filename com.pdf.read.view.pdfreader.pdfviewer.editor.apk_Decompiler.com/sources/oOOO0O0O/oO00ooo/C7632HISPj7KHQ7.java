package oOOO0O0O.oO00ooo;

import com.ironsource.mediationsdk.logger.IronSourceError;
import io.grpc.okhttp.internal.CipherSuite;
import io.grpc.okhttp.internal.HISPj7KHQ7;
import io.grpc.okhttp.internal.TlsVersion;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSocket;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO00ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7632HISPj7KHQ7 {
    private static final CipherSuite[] APPROVED_CIPHER_SUITES;
    public static final C7632HISPj7KHQ7 eyd3OXAZgV;
    public final boolean HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    /* access modifiers changed from: private */
    public final String[] cipherSuites;
    /* access modifiers changed from: private */
    public final String[] tlsVersions;

    static {
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        APPROVED_CIPHER_SUITES = cipherSuiteArr;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(true);
        hISPj7KHQ7.BsUTWEAMAI(cipherSuiteArr);
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        hISPj7KHQ7.SJowARcXwM(tlsVersion, tlsVersion2);
        hISPj7KHQ7.cWbN6pumKk();
        C7632HISPj7KHQ7 hISPj7KHQ72 = new C7632HISPj7KHQ7(hISPj7KHQ7);
        eyd3OXAZgV = hISPj7KHQ72;
        HISPj7KHQ7 hISPj7KHQ73 = new HISPj7KHQ7(hISPj7KHQ72);
        hISPj7KHQ73.SJowARcXwM(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        hISPj7KHQ73.cWbN6pumKk();
        new C7632HISPj7KHQ7(hISPj7KHQ73);
        new C7632HISPj7KHQ7(new HISPj7KHQ7(false));
    }

    public C7632HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = hISPj7KHQ7.tls;
        this.cipherSuites = hISPj7KHQ7.cipherSuites;
        this.tlsVersions = hISPj7KHQ7.tlsVersions;
        this.Wja3o2vx62 = hISPj7KHQ7.supportsTlsExtensions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7632HISPj7KHQ7)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C7632HISPj7KHQ7 hISPj7KHQ7 = (C7632HISPj7KHQ7) obj;
        boolean z = hISPj7KHQ7.HISPj7KHQ7;
        boolean z2 = this.HISPj7KHQ7;
        if (z2 != z) {
            return false;
        }
        return !z2 || (Arrays.equals(this.cipherSuites, hISPj7KHQ7.cipherSuites) && Arrays.equals(this.tlsVersions, hISPj7KHQ7.tlsVersions) && this.Wja3o2vx62 == hISPj7KHQ7.Wja3o2vx62);
    }

    public final void eyd3OXAZgV(SSLSocket sSLSocket) {
        String[] strArr;
        if (this.cipherSuites != null) {
            strArr = (String[]) C7636OooO0Oo.HISPj7KHQ7(this.cipherSuites, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this);
        hISPj7KHQ7.R7N8DF4OVS(strArr);
        hISPj7KHQ7.OyIbF7L6XB((String[]) C7636OooO0Oo.HISPj7KHQ7(this.tlsVersions, enabledProtocols));
        C7632HISPj7KHQ7 hISPj7KHQ72 = new C7632HISPj7KHQ7(hISPj7KHQ7);
        sSLSocket.setEnabledProtocols(hISPj7KHQ72.tlsVersions);
        String[] strArr2 = hISPj7KHQ72.cipherSuites;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public final int hashCode() {
        if (this.HISPj7KHQ7) {
            return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.cipherSuites)) * 31) + Arrays.hashCode(this.tlsVersions)) * 31) + (this.Wja3o2vx62 ^ true ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List list;
        if (!this.HISPj7KHQ7) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.cipherSuites;
        int i = 0;
        if (strArr == null) {
            list = null;
        } else {
            CipherSuite[] cipherSuiteArr = new CipherSuite[strArr.length];
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.cipherSuites;
                if (i2 >= strArr2.length) {
                    break;
                }
                cipherSuiteArr[i2] = CipherSuite.forJavaName(strArr2[i2]);
                i2++;
            }
            String[] strArr3 = C7636OooO0Oo.HISPj7KHQ7;
            list = Collections.unmodifiableList(Arrays.asList((Object[]) cipherSuiteArr.clone()));
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("ConnectionSpec(cipherSuites=", list == null ? "[use default]" : list.toString(), ", tlsVersions=");
        TlsVersion[] tlsVersionArr = new TlsVersion[this.tlsVersions.length];
        while (true) {
            String[] strArr4 = this.tlsVersions;
            if (i < strArr4.length) {
                tlsVersionArr[i] = TlsVersion.forJavaName(strArr4[i]);
                i++;
            } else {
                String[] strArr5 = C7636OooO0Oo.HISPj7KHQ7;
                OooOOO0.append(Collections.unmodifiableList(Arrays.asList((Object[]) tlsVersionArr.clone())));
                OooOOO0.append(", supportsTlsExtensions=");
                return C2371HISPj7KHQ7.OooO0O0(")", OooOOO0, this.Wja3o2vx62);
            }
        }
    }
}
