package oOOO0O0O.o000O00;

import androidx.compose.ui.window.SecureFlagPolicy;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    private final boolean dismissOnBackPress = true;
    private final boolean dismissOnClickOutside = true;
    private final SecureFlagPolicy securePolicy;
    private final boolean usePlatformDefaultWidth;

    public DxDJysLV5r() {
        SecureFlagPolicy secureFlagPolicy = SecureFlagPolicy.Inherit;
        C8255OooO0o0.OooOOO0(secureFlagPolicy, "securePolicy");
        this.securePolicy = secureFlagPolicy;
        this.usePlatformDefaultWidth = true;
    }

    public final boolean DxDJysLV5r() {
        return this.usePlatformDefaultWidth;
    }

    public final boolean HISPj7KHQ7() {
        return this.dismissOnBackPress;
    }

    public final boolean Wja3o2vx62() {
        return this.dismissOnClickOutside;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return this.dismissOnBackPress == dxDJysLV5r.dismissOnBackPress && this.dismissOnClickOutside == dxDJysLV5r.dismissOnClickOutside && this.securePolicy == dxDJysLV5r.securePolicy && this.usePlatformDefaultWidth == dxDJysLV5r.usePlatformDefaultWidth;
    }

    public final SecureFlagPolicy eyd3OXAZgV() {
        return this.securePolicy;
    }

    public final int hashCode() {
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.dismissOnBackPress) * 31, 31, this.dismissOnClickOutside);
        return Boolean.hashCode(this.usePlatformDefaultWidth) + ((this.securePolicy.hashCode() + R7N8DF4OVS) * 31);
    }
}
