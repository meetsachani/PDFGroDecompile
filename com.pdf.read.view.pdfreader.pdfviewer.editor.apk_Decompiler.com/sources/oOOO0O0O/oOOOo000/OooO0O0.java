package oOOO0O0O.ooooO000;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import org.bouncycastle.cert.X509CertificateHolder;

public final class OooO0O0 extends C10016OooOO0o {
    private byte[] keyIdentifier;

    public OooO0O0(byte[] bArr) {
        super(1);
        this.keyIdentifier = bArr;
    }

    public final boolean Oooo00O(X509CertificateHolder x509CertificateHolder) {
        if (x509CertificateHolder instanceof byte[]) {
            return Arrays.equals(this.keyIdentifier, (byte[]) x509CertificateHolder);
        }
        return false;
    }

    public final Object clone() {
        return new OooO0O0(this.keyIdentifier);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        return Arrays.equals(this.keyIdentifier, ((OooO0O0) obj).keyIdentifier);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.keyIdentifier);
    }
}
