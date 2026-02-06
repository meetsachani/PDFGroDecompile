package oOOO0O0O.o00o0o0O;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2882HISPj7KHQ7 {
    private final boolean isConnected;
    private final boolean isMetered;
    private final boolean isNotRoaming;
    private final boolean isValidated;

    public C2882HISPj7KHQ7(boolean z, boolean z2, boolean z3, boolean z4) {
        this.isConnected = z;
        this.isValidated = z2;
        this.isMetered = z3;
        this.isNotRoaming = z4;
    }

    public final boolean DxDJysLV5r() {
        return this.isValidated;
    }

    public final boolean HISPj7KHQ7() {
        return this.isConnected;
    }

    public final boolean Wja3o2vx62() {
        return this.isMetered;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2882HISPj7KHQ7)) {
            return false;
        }
        C2882HISPj7KHQ7 hISPj7KHQ7 = (C2882HISPj7KHQ7) obj;
        return this.isConnected == hISPj7KHQ7.isConnected && this.isValidated == hISPj7KHQ7.isValidated && this.isMetered == hISPj7KHQ7.isMetered && this.isNotRoaming == hISPj7KHQ7.isNotRoaming;
    }

    public final boolean eyd3OXAZgV() {
        return this.isNotRoaming;
    }

    public final int hashCode() {
        boolean z = this.isConnected;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (z ? 1 : 0) * true;
        boolean z3 = this.isValidated;
        if (z3) {
            z3 = true;
        }
        int i2 = (i + (z3 ? 1 : 0)) * 31;
        boolean z4 = this.isMetered;
        if (z4) {
            z4 = true;
        }
        int i3 = (i2 + (z4 ? 1 : 0)) * 31;
        boolean z5 = this.isNotRoaming;
        if (!z5) {
            z2 = z5;
        }
        return i3 + (z2 ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkState(isConnected=");
        sb.append(this.isConnected);
        sb.append(", isValidated=");
        sb.append(this.isValidated);
        sb.append(", isMetered=");
        sb.append(this.isMetered);
        sb.append(", isNotRoaming=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.isNotRoaming, ')');
    }
}
