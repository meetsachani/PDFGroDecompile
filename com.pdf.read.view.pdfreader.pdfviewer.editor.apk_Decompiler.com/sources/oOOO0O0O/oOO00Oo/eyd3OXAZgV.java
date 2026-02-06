package oOOO0O0O.oOO00Oo;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOOO00oO.SJowARcXwM;
import oOOO0O0O.oOo00o00.C9873BsUTWEAMAI;
import org.bouncycastle.cert.X509CertificateHolder;

public final class eyd3OXAZgV implements SJowARcXwM {
    private oOOO0O0O.oOO00OO0.eyd3OXAZgV issuer;
    private BigInteger serialNumber;
    private byte[] subjectKeyId;

    public eyd3OXAZgV(oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv, BigInteger bigInteger, byte[] bArr) {
        this.issuer = eyd3oxazgv;
        this.serialNumber = bigInteger;
        this.subjectKeyId = bArr;
    }

    public final oOOO0O0O.oOO00OO0.eyd3OXAZgV HISPj7KHQ7() {
        return this.issuer;
    }

    public final boolean Oooo00O(X509CertificateHolder x509CertificateHolder) {
        if (x509CertificateHolder instanceof X509CertificateHolder) {
            if (this.serialNumber != null) {
                C9873BsUTWEAMAI bsUTWEAMAI = new C9873BsUTWEAMAI(x509CertificateHolder.toASN1Structure());
                return bsUTWEAMAI.OooO0O0().equals(this.issuer) && bsUTWEAMAI.OooO0OO().OooOOOO(this.serialNumber);
            } else if (this.subjectKeyId != null) {
                OooO0OO extension = x509CertificateHolder.getExtension(OooO0OO.o0000OO0);
                if (extension == null) {
                    byte[] bArr = this.subjectKeyId;
                    OooOOO subjectPublicKeyInfo = x509CertificateHolder.getSubjectPublicKeyInfo();
                    C8931Wja3o2vx62 wja3o2vx62 = new C8931Wja3o2vx62();
                    byte[] bArr2 = new byte[20];
                    try {
                        byte[] SJowARcXwM = subjectPublicKeyInfo.SJowARcXwM();
                        wja3o2vx62.cWbN6pumKk(SJowARcXwM.length, SJowARcXwM);
                        wja3o2vx62.SJowARcXwM(bArr2);
                    } catch (IOException unused) {
                        bArr2 = new byte[0];
                    }
                    return Arrays.equals(bArr, bArr2);
                }
                return Arrays.equals(this.subjectKeyId, C8821OooOO0.OooOO0O(extension.OooO0Oo()).o0000OO0);
            }
        } else if (x509CertificateHolder instanceof byte[]) {
            return Arrays.equals(this.subjectKeyId, (byte[]) x509CertificateHolder);
        }
        return false;
    }

    public final BigInteger Wja3o2vx62() {
        return this.serialNumber;
    }

    public final Object clone() {
        return new eyd3OXAZgV(this.issuer, this.serialNumber, this.subjectKeyId);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        if (!Arrays.equals(this.subjectKeyId, eyd3oxazgv.subjectKeyId)) {
            return false;
        }
        BigInteger bigInteger = this.serialNumber;
        BigInteger bigInteger2 = eyd3oxazgv.serialNumber;
        if (!(bigInteger != null ? bigInteger.equals(bigInteger2) : bigInteger2 == null)) {
            return false;
        }
        oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv2 = this.issuer;
        oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv.issuer;
        return eyd3oxazgv2 != null ? eyd3oxazgv2.equals(eyd3oxazgv3) : eyd3oxazgv3 == null;
    }

    public final int hashCode() {
        int OooOoO = C3607eyd3OXAZgV.OooOoO(this.subjectKeyId);
        BigInteger bigInteger = this.serialNumber;
        if (bigInteger != null) {
            OooOoO ^= bigInteger.hashCode();
        }
        oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv = this.issuer;
        return eyd3oxazgv != null ? OooOoO ^ eyd3oxazgv.hashCode() : OooOoO;
    }
}
