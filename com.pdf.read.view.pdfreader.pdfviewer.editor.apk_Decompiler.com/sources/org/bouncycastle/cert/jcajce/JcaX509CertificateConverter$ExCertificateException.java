package org.bouncycastle.cert.jcajce;

import java.security.cert.CertificateException;

class JcaX509CertificateConverter$ExCertificateException extends CertificateException {
    private Throwable cause;

    public JcaX509CertificateConverter$ExCertificateException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
