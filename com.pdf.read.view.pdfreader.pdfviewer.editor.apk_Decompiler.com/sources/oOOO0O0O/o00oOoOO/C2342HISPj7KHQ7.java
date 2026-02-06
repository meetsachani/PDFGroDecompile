package oOOO0O0O.o00OOooO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2342HISPj7KHQ7 {
    private final String adId;
    private final boolean isLimitAdTrackingEnabled;

    public C2342HISPj7KHQ7(String str, boolean z) {
        this.adId = str;
        this.isLimitAdTrackingEnabled = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2342HISPj7KHQ7)) {
            return false;
        }
        C2342HISPj7KHQ7 hISPj7KHQ7 = (C2342HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.adId, hISPj7KHQ7.adId) && this.isLimitAdTrackingEnabled == hISPj7KHQ7.isLimitAdTrackingEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isLimitAdTrackingEnabled) + (this.adId.hashCode() * 31);
    }

    public final String toString() {
        return "AdId: adId=" + this.adId + ", isLimitAdTrackingEnabled=" + this.isLimitAdTrackingEnabled;
    }
}
