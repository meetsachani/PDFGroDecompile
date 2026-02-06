package oOOO0O0O.Ooooo0o;

import android.os.Build;
import androidx.compose.foundation.OooO00o;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1489R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooOO0 {
    private static final OooOO0 Default;
    /* access modifiers changed from: private */
    public static final OooOO0 TextDefault;
    private final boolean clippingEnabled;
    private final float cornerRadius;
    private final float elevation;
    private final boolean fishEyeEnabled;
    private final long size;
    private final boolean useTextDefault;

    static {
        OooOO0 oooOO0 = new OooOO0(false, C1489R7N8DF4OVS.Unspecified, C1482DxDJysLV5r.Unspecified, C1482DxDJysLV5r.Unspecified, true, false);
        Default = oooOO0;
        TextDefault = new OooOO0(true, oooOO0.size, oooOO0.cornerRadius, oooOO0.elevation, oooOO0.clippingEnabled, oooOO0.fishEyeEnabled);
    }

    public OooOO0(boolean z, long j, float f, float f2, boolean z2, boolean z3) {
        this.useTextDefault = z;
        this.size = j;
        this.cornerRadius = f;
        this.elevation = f2;
        this.clippingEnabled = z2;
        this.fishEyeEnabled = z3;
    }

    public final long BsUTWEAMAI() {
        return this.size;
    }

    public final float DxDJysLV5r() {
        return this.elevation;
    }

    public final boolean R7N8DF4OVS() {
        int i = Build.VERSION.SDK_INT;
        int i2 = OooO00o.HISPj7KHQ7;
        if (this.fishEyeEnabled) {
            return false;
        }
        return this.useTextDefault || equals(Default) || i >= 29;
    }

    public final boolean Wja3o2vx62() {
        return this.clippingEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0)) {
            return false;
        }
        OooOO0 oooOO0 = (OooOO0) obj;
        return this.useTextDefault == oooOO0.useTextDefault && this.size == oooOO0.size && C1482DxDJysLV5r.eyd3OXAZgV(this.cornerRadius, oooOO0.cornerRadius) && C1482DxDJysLV5r.eyd3OXAZgV(this.elevation, oooOO0.elevation) && this.clippingEnabled == oooOO0.clippingEnabled && this.fishEyeEnabled == oooOO0.fishEyeEnabled;
    }

    public final float eyd3OXAZgV() {
        return this.cornerRadius;
    }

    public final int hashCode() {
        long j = this.size;
        int i = C1489R7N8DF4OVS.HISPj7KHQ7;
        return Boolean.hashCode(this.fishEyeEnabled) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.HISPj7KHQ7(this.elevation, C0810OooO0o.HISPj7KHQ7(this.cornerRadius, C0810OooO0o.DxDJysLV5r(Boolean.hashCode(this.useTextDefault) * 31, 31, j), 31), 31), 31, this.clippingEnabled);
    }

    public final String toString() {
        if (this.useTextDefault) {
            return "MagnifierStyle.TextDefault";
        }
        StringBuilder sb = new StringBuilder("MagnifierStyle(size=");
        sb.append(C1489R7N8DF4OVS.R7N8DF4OVS(this.size));
        sb.append(", cornerRadius=");
        sb.append(C1482DxDJysLV5r.DxDJysLV5r(this.cornerRadius));
        sb.append(", elevation=");
        sb.append(C1482DxDJysLV5r.DxDJysLV5r(this.elevation));
        sb.append(", clippingEnabled=");
        sb.append(this.clippingEnabled);
        sb.append(", fishEyeEnabled=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.fishEyeEnabled, ')');
    }
}
