package oOOO0O0O.oO0O0O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooOOO {
    @NotNull
    private static final OooOOO HTTP_1_0 = new OooOOO("HTTP", 1, 0);
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOO HTTP_1_1 = new OooOOO("HTTP", 1, 1);
    @NotNull
    private static final OooOOO HTTP_2_0 = new OooOOO("HTTP", 2, 0);
    @NotNull
    private static final OooOOO QUIC = new OooOOO("QUIC", 1, 0);
    @NotNull
    private static final OooOOO SPDY_3 = new OooOOO("SPDY", 3, 0);
    private final int major;
    private final int minor;
    @NotNull
    private final String name;

    public OooOOO(String str, int i, int i2) {
        this.name = str;
        this.major = i;
        this.minor = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOOO)) {
            return false;
        }
        OooOOO oooOOO = (OooOOO) obj;
        return C8255OooO0o0.OooO0o(this.name, oooOOO.name) && this.major == oooOOO.major && this.minor == oooOOO.minor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.minor) + C0810OooO0o.Wja3o2vx62(this.major, this.name.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.name + '/' + this.major + '.' + this.minor;
    }
}
