package oOOO0O0O.oOOOO0o0;

import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOOOO0o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9251eyd3OXAZgV implements C9249HISPj7KHQ7 {
    @NotNull
    private final KClass<?> type;
    @NotNull
    private final String value;

    public C9251eyd3OXAZgV(C8267cWbN6pumKk cwbn6pumkk) {
        this.type = cwbn6pumkk;
        this.value = C9252HISPj7KHQ7.HISPj7KHQ7(cwbn6pumkk);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C9251eyd3OXAZgV.class == obj.getClass() && C8255OooO0o0.OooO0o(this.value, ((C9251eyd3OXAZgV) obj).value);
    }

    public final String getValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return this.value;
    }
}
