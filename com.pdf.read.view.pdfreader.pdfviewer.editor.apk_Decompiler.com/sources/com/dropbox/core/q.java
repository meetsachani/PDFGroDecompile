package com.dropbox.core;

import com.ironsource.d9;
import java.io.IOException;
import java.security.cert.CertPathValidatorException;
import javax.net.ssl.SSLHandshakeException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class q extends h {
    public q(IOException iOException) {
        super(a(iOException), (Throwable) iOException);
    }

    /* renamed from: a */
    public IOException getCause() {
        return (IOException) super.getCause();
    }

    private static String a(IOException iOException) {
        String message = iOException.getMessage();
        if (!(iOException instanceof SSLHandshakeException)) {
            return message;
        }
        Throwable cause = iOException.getCause();
        if (!(cause instanceof CertPathValidatorException)) {
            return message;
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(message, "[CERT PATH: ");
        OooOO0o.append(((CertPathValidatorException) cause).getCertPath());
        OooOO0o.append(d9.i.e);
        return OooOO0o.toString();
    }
}
