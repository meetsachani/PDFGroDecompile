package oOOO0O0O.o00Ooo;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOO.C3548HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00Ooo.OoooOoO  reason: case insensitive filesystem */
public final class C2592OoooOoO {
    private final C3548HISPj7KHQ7 large;
    private final C3548HISPj7KHQ7 medium;
    private final C3548HISPj7KHQ7 small;

    public C2592OoooOoO(C3548HISPj7KHQ7 hISPj7KHQ7, C3548HISPj7KHQ7 hISPj7KHQ72, C3548HISPj7KHQ7 hISPj7KHQ73) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "small");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "medium");
        C8255OooO0o0.OooOOO0(hISPj7KHQ73, "large");
        this.small = hISPj7KHQ7;
        this.medium = hISPj7KHQ72;
        this.large = hISPj7KHQ73;
    }

    public final C3548HISPj7KHQ7 HISPj7KHQ7() {
        return this.large;
    }

    public final C3548HISPj7KHQ7 Wja3o2vx62() {
        return this.medium;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2592OoooOoO)) {
            return false;
        }
        C2592OoooOoO ooooOoO = (C2592OoooOoO) obj;
        return C8255OooO0o0.OooO0o(this.small, ooooOoO.small) && C8255OooO0o0.OooO0o(this.medium, ooooOoO.medium) && C8255OooO0o0.OooO0o(this.large, ooooOoO.large);
    }

    public final C3548HISPj7KHQ7 eyd3OXAZgV() {
        return this.small;
    }

    public final int hashCode() {
        int hashCode = this.medium.hashCode();
        return this.large.hashCode() + ((hashCode + (this.small.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ')';
    }
}
