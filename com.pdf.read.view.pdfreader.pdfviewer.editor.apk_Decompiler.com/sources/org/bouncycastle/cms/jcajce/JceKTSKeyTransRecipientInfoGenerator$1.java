package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.cert.CertificateEncodingException;

final class JceKTSKeyTransRecipientInfoGenerator$1 extends CertificateEncodingException {
    final /* synthetic */ IOException val$e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JceKTSKeyTransRecipientInfoGenerator$1(String str, IOException iOException) {
        super(str);
        this.val$e = iOException;
    }

    public Throwable getCause() {
        return this.val$e;
    }
}
