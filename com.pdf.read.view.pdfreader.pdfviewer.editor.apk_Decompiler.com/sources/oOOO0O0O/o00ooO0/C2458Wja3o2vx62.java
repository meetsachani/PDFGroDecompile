package oOOO0O0O.o00OoO0;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2458Wja3o2vx62 {
    private final String adsSdkName;
    private final boolean shouldRecordObservation;

    public C2458Wja3o2vx62(String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "adsSdkName");
        this.adsSdkName = str;
        this.shouldRecordObservation = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2458Wja3o2vx62)) {
            return false;
        }
        C2458Wja3o2vx62 wja3o2vx62 = (C2458Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.adsSdkName, wja3o2vx62.adsSdkName) && this.shouldRecordObservation == wja3o2vx62.shouldRecordObservation;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldRecordObservation) + (this.adsSdkName.hashCode() * 31);
    }

    public final String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.adsSdkName + ", shouldRecordObservation=" + this.shouldRecordObservation;
    }
}
