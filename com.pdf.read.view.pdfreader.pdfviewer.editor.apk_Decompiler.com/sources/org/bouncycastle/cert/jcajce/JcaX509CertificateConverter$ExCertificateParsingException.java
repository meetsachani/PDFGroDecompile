package org.bouncycastle.cert.jcajce;

import java.security.cert.CertificateParsingException;

class JcaX509CertificateConverter$ExCertificateParsingException extends CertificateParsingException {
    private Throwable cause;

    public JcaX509CertificateConverter$ExCertificateParsingException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
