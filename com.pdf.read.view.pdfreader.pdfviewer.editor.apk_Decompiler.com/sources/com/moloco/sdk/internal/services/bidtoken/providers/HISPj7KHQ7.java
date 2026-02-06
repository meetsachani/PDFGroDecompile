package com.moloco.sdk.internal.services.bidtoken.providers;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    public final Float DxDJysLV5r;
    public final Boolean HISPj7KHQ7;
    public final Boolean Wja3o2vx62;
    public final Boolean eyd3OXAZgV;

    public HISPj7KHQ7(Boolean bool, Boolean bool2, Boolean bool3, Float f) {
        this.HISPj7KHQ7 = bool;
        this.Wja3o2vx62 = bool2;
        this.eyd3OXAZgV = bool3;
        this.DxDJysLV5r = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, hISPj7KHQ7.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, hISPj7KHQ7.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, hISPj7KHQ7.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, hISPj7KHQ7.DxDJysLV5r);
    }

    public final int hashCode() {
        int i = 0;
        Boolean bool = this.HISPj7KHQ7;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.eyd3OXAZgV;
        int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Float f = this.DxDJysLV5r;
        if (f != null) {
            i = f.hashCode();
        }
        return hashCode3 + i;
    }

    public final String toString() {
        return "AccessibilitySignal(accessibilityCaptioningEnabled=" + this.HISPj7KHQ7 + ", accessibilityLargePointerIcon=" + this.Wja3o2vx62 + ", reduceBrightColorsActivated=" + this.eyd3OXAZgV + ", fontScale=" + this.DxDJysLV5r + ')';
    }
}
