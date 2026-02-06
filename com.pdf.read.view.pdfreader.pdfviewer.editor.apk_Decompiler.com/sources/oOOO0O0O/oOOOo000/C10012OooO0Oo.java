package oOOO0O0O.ooooO000;

import java.math.BigInteger;
import oOOO0O0O.oOO00Oo.eyd3OXAZgV;
import org.bouncycastle.cert.X509CertificateHolder;

/* renamed from: oOOO0O0O.ooooO000.OooO0Oo  reason: case insensitive filesystem */
public final class C10012OooO0Oo extends C10016OooOO0o {
    private eyd3OXAZgV baseSelector;

    public C10012OooO0Oo(oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv, BigInteger bigInteger, byte[] bArr) {
        this(new eyd3OXAZgV(eyd3oxazgv, bigInteger, bArr));
    }

    public final boolean Oooo00O(X509CertificateHolder x509CertificateHolder) {
        return this.baseSelector.Oooo00O(x509CertificateHolder);
    }

    public final Object clone() {
        return new C10012OooO0Oo(this.baseSelector);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10012OooO0Oo)) {
            return false;
        }
        return this.baseSelector.equals(((C10012OooO0Oo) obj).baseSelector);
    }

    public final int hashCode() {
        return this.baseSelector.hashCode();
    }

    public C10012OooO0Oo(eyd3OXAZgV eyd3oxazgv) {
        super(2);
        this.baseSelector = eyd3oxazgv;
    }
}
