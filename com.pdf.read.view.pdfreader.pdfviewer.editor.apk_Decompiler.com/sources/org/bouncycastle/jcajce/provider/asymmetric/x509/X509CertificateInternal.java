package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CertificateEncodingException;
import oOOO0O0O.oOO00OOO.SJowARcXwM;
import oOOO0O0O.oOO00OOO.cWbN6pumKk;
import oOOO0O0O.oOO0OO0O.eyd3OXAZgV;

class X509CertificateInternal extends X509CertificateImpl {
    private final byte[] encoding;
    private final CertificateEncodingException exception;

    public X509CertificateInternal(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, cWbN6pumKk cwbn6pumkk, boolean[] zArr, String str, byte[] bArr, byte[] bArr2, CertificateEncodingException certificateEncodingException) {
        super(eyd3oxazgv, sJowARcXwM, cwbn6pumkk, zArr, str, bArr);
        this.encoding = bArr2;
        this.exception = certificateEncodingException;
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        CertificateEncodingException certificateEncodingException = this.exception;
        if (certificateEncodingException == null) {
            byte[] bArr = this.encoding;
            if (bArr != null) {
                return bArr;
            }
            throw new CertificateEncodingException();
        }
        throw certificateEncodingException;
    }
}
