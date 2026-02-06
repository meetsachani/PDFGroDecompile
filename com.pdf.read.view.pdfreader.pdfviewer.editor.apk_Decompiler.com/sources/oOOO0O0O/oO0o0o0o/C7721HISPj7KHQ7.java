package oOOO0O0O.oO0O0o0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7721HISPj7KHQ7 {
    @NotNull
    private final String name;

    public C7721HISPj7KHQ7(String str) {
        this.name = str;
        if (str.length() == 0) {
            throw new IllegalStateException("Name can't be blank");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C7721HISPj7KHQ7.class == obj.getClass() && C8255OooO0o0.OooO0o(this.name, ((C7721HISPj7KHQ7) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return "AttributeKey: " + this.name;
    }
}
