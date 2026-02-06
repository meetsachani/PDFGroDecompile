package oOOO0O0O.o0OOOoO;

import com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin;

public final class OooOO0 extends C4077OooOoO {
    private final C4080OooOoo privacyContext;
    private final ComplianceData$ProductIdOrigin productIdOrigin;

    public OooOO0(C4080OooOoo oooOoo, ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin) {
        this.privacyContext = oooOoo;
        this.productIdOrigin = complianceData$ProductIdOrigin;
    }

    public final C4080OooOoo HISPj7KHQ7() {
        return this.privacyContext;
    }

    public final ComplianceData$ProductIdOrigin Wja3o2vx62() {
        return this.productIdOrigin;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4077OooOoO)) {
            return false;
        }
        C4077OooOoO oooOoO = (C4077OooOoO) obj;
        C4080OooOoo oooOoo = this.privacyContext;
        if (oooOoo != null ? oooOoo.equals(((OooOO0) oooOoO).privacyContext) : ((OooOO0) oooOoO).privacyContext == null) {
            ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin = this.productIdOrigin;
            if (complianceData$ProductIdOrigin == null) {
                if (((OooOO0) oooOoO).productIdOrigin == null) {
                    return true;
                }
            } else if (complianceData$ProductIdOrigin.equals(((OooOO0) oooOoO).productIdOrigin)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        C4080OooOoo oooOoo = this.privacyContext;
        int i = 0;
        int hashCode = ((oooOoo == null ? 0 : oooOoo.hashCode()) ^ 1000003) * 1000003;
        ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin = this.productIdOrigin;
        if (complianceData$ProductIdOrigin != null) {
            i = complianceData$ProductIdOrigin.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.privacyContext + ", productIdOrigin=" + this.productIdOrigin + "}";
    }
}
