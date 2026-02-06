package oOOO0O0O.o00o0oO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0oO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2904OyIbF7L6XB {
    private final int generation;
    private final String workSpecId;

    public C2904OyIbF7L6XB(String str, int i) {
        C8255OooO0o0.OooOOO0(str, "workSpecId");
        this.workSpecId = str;
        this.generation = i;
    }

    public final int HISPj7KHQ7() {
        return this.generation;
    }

    public final String Wja3o2vx62() {
        return this.workSpecId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2904OyIbF7L6XB)) {
            return false;
        }
        C2904OyIbF7L6XB oyIbF7L6XB = (C2904OyIbF7L6XB) obj;
        return C8255OooO0o0.OooO0o(this.workSpecId, oyIbF7L6XB.workSpecId) && this.generation == oyIbF7L6XB.generation;
    }

    public final int hashCode() {
        return Integer.hashCode(this.generation) + (this.workSpecId.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.workSpecId);
        sb.append(", generation=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.generation, ')');
    }
}
