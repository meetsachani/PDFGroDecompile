package org.bouncycastle.operator.jcajce;

import java.security.cert.CertificateException;

class OperatorHelper$OpCertificateException extends CertificateException {
    private Throwable cause;

    public OperatorHelper$OpCertificateException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
