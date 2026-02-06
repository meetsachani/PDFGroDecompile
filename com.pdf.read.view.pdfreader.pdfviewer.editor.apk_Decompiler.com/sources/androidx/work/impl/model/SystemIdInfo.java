package androidx.work.impl.model;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SystemIdInfo {
    public final String HISPj7KHQ7;
    public final int Wja3o2vx62;
    private final int generation;

    public SystemIdInfo(String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "workSpecId");
        this.HISPj7KHQ7 = str;
        this.generation = i;
        this.Wja3o2vx62 = i2;
    }

    public final int HISPj7KHQ7() {
        return this.generation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemIdInfo)) {
            return false;
        }
        SystemIdInfo systemIdInfo = (SystemIdInfo) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, systemIdInfo.HISPj7KHQ7) && this.generation == systemIdInfo.generation && this.Wja3o2vx62 == systemIdInfo.Wja3o2vx62;
    }

    public final int hashCode() {
        return Integer.hashCode(this.Wja3o2vx62) + C0810OooO0o.Wja3o2vx62(this.generation, this.HISPj7KHQ7.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", generation=");
        sb.append(this.generation);
        sb.append(", systemId=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.Wja3o2vx62, ')');
    }
}
