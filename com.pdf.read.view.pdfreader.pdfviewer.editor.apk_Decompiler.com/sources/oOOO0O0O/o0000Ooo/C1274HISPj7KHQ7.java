package oOOO0O0O.o0000OoO;

import oOOO0O0O.o00000oo.C1137BsUTWEAMAI;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1274HISPj7KHQ7 {
    private final int configFlags;
    private final C1137BsUTWEAMAI imageVector;

    public C1274HISPj7KHQ7(C1137BsUTWEAMAI bsUTWEAMAI, int i) {
        this.imageVector = bsUTWEAMAI;
        this.configFlags = i;
    }

    public final int HISPj7KHQ7() {
        return this.configFlags;
    }

    public final C1137BsUTWEAMAI Wja3o2vx62() {
        return this.imageVector;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1274HISPj7KHQ7)) {
            return false;
        }
        C1274HISPj7KHQ7 hISPj7KHQ7 = (C1274HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.imageVector, hISPj7KHQ7.imageVector) && this.configFlags == hISPj7KHQ7.configFlags;
    }

    public final int hashCode() {
        return Integer.hashCode(this.configFlags) + (this.imageVector.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.imageVector);
        sb.append(", configFlags=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.configFlags, ')');
    }
}
