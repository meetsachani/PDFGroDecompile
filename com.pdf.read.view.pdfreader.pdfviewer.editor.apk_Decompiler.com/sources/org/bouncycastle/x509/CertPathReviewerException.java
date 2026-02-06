package org.bouncycastle.x509;

import java.security.cert.CertPath;
import oOOO0O0O.oOO00ooO.C8967HISPj7KHQ7;
import org.bouncycastle.i18n.LocalizedException;

public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath = null;
    private int index = -1;

    public CertPathReviewerException(C8967HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7);
    }

    public CertPath getCertPath() {
        return this.certPath;
    }

    public int getIndex() {
        return this.index;
    }

    public CertPathReviewerException(C8967HISPj7KHQ7 hISPj7KHQ7, Throwable th) {
        super(hISPj7KHQ7, th);
    }

    public CertPathReviewerException(C8967HISPj7KHQ7 hISPj7KHQ7, Throwable th, CertPath certPath2, int i) {
        super(hISPj7KHQ7, th);
        if (certPath2 == null || i == -1) {
            throw new IllegalArgumentException();
        } else if (i < -1 || i >= certPath2.getCertificates().size()) {
            throw new IndexOutOfBoundsException();
        } else {
            this.certPath = certPath2;
            this.index = i;
        }
    }

    public CertPathReviewerException(C8967HISPj7KHQ7 hISPj7KHQ7, CertPath certPath2, int i) {
        super(hISPj7KHQ7);
        if (certPath2 == null || i == -1) {
            throw new IllegalArgumentException();
        } else if (i < -1 || i >= certPath2.getCertificates().size()) {
            throw new IndexOutOfBoundsException();
        } else {
            this.certPath = certPath2;
            this.index = i;
        }
    }
}
