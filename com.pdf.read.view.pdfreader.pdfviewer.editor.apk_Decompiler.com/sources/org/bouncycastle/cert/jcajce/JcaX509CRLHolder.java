package org.bouncycastle.cert.jcajce;

import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import oOOO0O0O.oOO00OOO.OyIbF7L6XB;
import org.bouncycastle.cert.X509CRLHolder;

public class JcaX509CRLHolder extends X509CRLHolder {
    public JcaX509CRLHolder(X509CRL x509crl) throws CRLException {
        super(OyIbF7L6XB.OooO00o(x509crl.getEncoded()));
    }
}
