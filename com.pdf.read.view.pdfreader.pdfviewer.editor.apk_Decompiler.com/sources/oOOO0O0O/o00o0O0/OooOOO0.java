package oOOO0O0O.o00o0O0;

import androidx.window.embedding.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 {
    public static final OooOOO0 HISPj7KHQ7 = new OooOOO0("expandContainers", 0.0f);
    public static final OooOOO0 Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62(0.5f);
    public static final OooOOO0 eyd3OXAZgV = new OooOOO0("hinge", -1.0f);
    private final String description;
    private final float value;

    public OooOOO0(String str, float f) {
        C8255OooO0o0.OooOOO0(str, "description");
        this.description = str;
        this.value = f;
    }

    public final float HISPj7KHQ7() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooOOO0)) {
            return false;
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        return this.value == oooOOO0.value && C8255OooO0o0.OooO0o(this.description, oooOOO0.description);
    }

    public final int hashCode() {
        return (Float.hashCode(this.value) * 31) + this.description.hashCode();
    }

    public final String toString() {
        return this.description;
    }
}
