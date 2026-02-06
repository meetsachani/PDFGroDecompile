package oOOO0O0O.o0oooo00;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.OooO0O0  reason: case insensitive filesystem */
public final class C7111OooO0O0 {
    private final int id;
    private boolean isSetAsDefault;
    @NotNull
    private final String name;

    public C7111OooO0O0(int i, String str, boolean z) {
        this.id = i;
        this.name = str;
        this.isSetAsDefault = z;
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }

    public final boolean Wja3o2vx62() {
        return this.isSetAsDefault;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7111OooO0O0)) {
            return false;
        }
        C7111OooO0O0 oooO0O0 = (C7111OooO0O0) obj;
        return this.id == oooO0O0.id && C8255OooO0o0.OooO0o(this.name, oooO0O0.name) && this.isSetAsDefault == oooO0O0.isSetAsDefault;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSetAsDefault) + OooOOO0.HISPj7KHQ7(Integer.hashCode(this.id) * 31, 31, this.name);
    }

    public final String toString() {
        int i = this.id;
        String str = this.name;
        boolean z = this.isSetAsDefault;
        StringBuilder sb = new StringBuilder("FileType(id=");
        sb.append(i);
        sb.append(", name=");
        sb.append(str);
        sb.append(", isSetAsDefault=");
        return C2371HISPj7KHQ7.OooO0O0(")", sb, z);
    }
}
