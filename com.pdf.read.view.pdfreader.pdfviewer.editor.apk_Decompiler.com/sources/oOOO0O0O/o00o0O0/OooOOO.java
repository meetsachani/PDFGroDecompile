package oOOO0O0O.o00o0O0;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO {
    /* access modifiers changed from: private */
    public static final String TAG = "OooOOO";
    private final C2777OooOO0o layoutDirection;
    private final OooOOO0 splitType;

    public OooOOO(OooOOO0 oooOOO0, C2777OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(oooOOO0, "splitType");
        C8255OooO0o0.OooOOO0(oooOO0o, "layoutDirection");
        this.splitType = oooOOO0;
        this.layoutDirection = oooOO0o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOOO)) {
            return false;
        }
        OooOOO oooOOO = (OooOOO) obj;
        return C8255OooO0o0.OooO0o(this.splitType, oooOOO.splitType) && C8255OooO0o0.OooO0o(this.layoutDirection, oooOOO.layoutDirection);
    }

    public final int hashCode() {
        return this.layoutDirection.hashCode() + (this.splitType.hashCode() * 31);
    }

    public final String toString() {
        return OooOOO.class.getSimpleName() + ":{splitType=" + this.splitType + ", layoutDir=" + this.layoutDirection + " }";
    }
}
