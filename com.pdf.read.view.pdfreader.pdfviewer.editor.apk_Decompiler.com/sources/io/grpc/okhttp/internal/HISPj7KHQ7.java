package io.grpc.okhttp.internal;

import oOOO0O0O.oO00ooo.C7632HISPj7KHQ7;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public String[] cipherSuites;
    /* access modifiers changed from: private */
    public boolean supportsTlsExtensions;
    /* access modifiers changed from: private */
    public boolean tls;
    /* access modifiers changed from: private */
    public String[] tlsVersions;

    public HISPj7KHQ7(boolean z) {
        this.tls = z;
    }

    public final void BsUTWEAMAI(CipherSuite... cipherSuiteArr) {
        if (this.tls) {
            String[] strArr = new String[cipherSuiteArr.length];
            for (int i = 0; i < cipherSuiteArr.length; i++) {
                strArr[i] = cipherSuiteArr[i].javaName;
            }
            this.cipherSuites = strArr;
            return;
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    public final void OyIbF7L6XB(String... strArr) {
        if (!this.tls) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        } else if (strArr == null) {
            this.tlsVersions = null;
        } else {
            this.tlsVersions = (String[]) strArr.clone();
        }
    }

    public final void R7N8DF4OVS(String... strArr) {
        if (!this.tls) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        } else if (strArr == null) {
            this.cipherSuites = null;
        } else {
            this.cipherSuites = (String[]) strArr.clone();
        }
    }

    public final void SJowARcXwM(TlsVersion... tlsVersionArr) {
        if (!this.tls) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        } else if (tlsVersionArr.length != 0) {
            String[] strArr = new String[tlsVersionArr.length];
            for (int i = 0; i < tlsVersionArr.length; i++) {
                strArr[i] = tlsVersionArr[i].javaName;
            }
            this.tlsVersions = strArr;
        } else {
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
    }

    public final void cWbN6pumKk() {
        if (this.tls) {
            this.supportsTlsExtensions = true;
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public HISPj7KHQ7(C7632HISPj7KHQ7 hISPj7KHQ7) {
        this.tls = hISPj7KHQ7.HISPj7KHQ7;
        this.cipherSuites = hISPj7KHQ7.cipherSuites;
        this.tlsVersions = hISPj7KHQ7.tlsVersions;
        this.supportsTlsExtensions = hISPj7KHQ7.Wja3o2vx62;
    }
}
