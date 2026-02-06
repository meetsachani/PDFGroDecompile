package oOOO0O0O.o000O00;

import androidx.compose.ui.window.SecureFlagPolicy;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO {
    private final boolean clippingEnabled;
    private final boolean dismissOnBackPress;
    private final boolean dismissOnClickOutside;
    private final boolean excludeFromSystemGesture;
    private final boolean focusable;
    private final SecureFlagPolicy securePolicy;
    private final boolean usePlatformDefaultWidth;

    public OooO0OO(int i, boolean z, boolean z2) {
        z = (i & 1) != 0 ? false : z;
        SecureFlagPolicy secureFlagPolicy = SecureFlagPolicy.Inherit;
        z2 = (i & 16) != 0 ? true : z2;
        boolean z3 = (i & 32) != 0;
        C8255OooO0o0.OooOOO0(secureFlagPolicy, "securePolicy");
        this.focusable = z;
        this.dismissOnBackPress = true;
        this.dismissOnClickOutside = true;
        this.securePolicy = secureFlagPolicy;
        this.excludeFromSystemGesture = z2;
        this.clippingEnabled = z3;
        this.usePlatformDefaultWidth = false;
    }

    public final boolean BsUTWEAMAI() {
        return this.focusable;
    }

    public final boolean DxDJysLV5r() {
        return this.excludeFromSystemGesture;
    }

    public final boolean HISPj7KHQ7() {
        return this.clippingEnabled;
    }

    public final SecureFlagPolicy R7N8DF4OVS() {
        return this.securePolicy;
    }

    public final boolean Wja3o2vx62() {
        return this.dismissOnBackPress;
    }

    public final boolean cWbN6pumKk() {
        return this.usePlatformDefaultWidth;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return this.focusable == oooO0OO.focusable && this.dismissOnBackPress == oooO0OO.dismissOnBackPress && this.dismissOnClickOutside == oooO0OO.dismissOnClickOutside && this.securePolicy == oooO0OO.securePolicy && this.excludeFromSystemGesture == oooO0OO.excludeFromSystemGesture && this.clippingEnabled == oooO0OO.clippingEnabled && this.usePlatformDefaultWidth == oooO0OO.usePlatformDefaultWidth;
    }

    public final boolean eyd3OXAZgV() {
        return this.dismissOnClickOutside;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.usePlatformDefaultWidth) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS((this.securePolicy.hashCode() + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.dismissOnBackPress) * 31, 31, this.focusable), 31, this.dismissOnBackPress), 31, this.dismissOnClickOutside)) * 31, 31, this.excludeFromSystemGesture), 31, this.clippingEnabled);
    }
}
