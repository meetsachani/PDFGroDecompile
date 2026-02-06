package com.itextpdf.text.pdf.security;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import oOOO0O0O.o000ooo0.OooOOO0;

public class VerificationException extends GeneralSecurityException {
    private static final long serialVersionUID = 2978604513926438256L;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VerificationException(Certificate certificate, String str) {
        super(OooOOO0.OooO0O0("Certificate ", certificate == null ? "Unknown" : ((X509Certificate) certificate).getSubjectDN().getName(), " failed: ", str));
    }
}
