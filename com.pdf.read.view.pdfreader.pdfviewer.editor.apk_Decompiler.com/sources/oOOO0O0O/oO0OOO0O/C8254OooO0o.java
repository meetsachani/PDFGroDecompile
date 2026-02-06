package oOOO0O0O.oO0oOO0O;

import java.util.Collection;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOO0O.OooO0o  reason: case insensitive filesystem */
public final class C8254OooO0o implements C8264R7N8DF4OVS {
    @NotNull
    private final Class<?> jClass;
    @NotNull
    private final String moduleName = "";

    public C8254OooO0o(Class cls) {
        C8255OooO0o0.OooOOO0(cls, "jClass");
        this.jClass = cls;
    }

    public final Class HISPj7KHQ7() {
        return this.jClass;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8254OooO0o) && C8255OooO0o0.OooO0o(this.jClass, ((C8254OooO0o) obj).jClass);
    }

    public final Collection getMembers() {
        throw new KotlinReflectionNotSupportedError();
    }

    public final int hashCode() {
        return this.jClass.hashCode();
    }

    public final String toString() {
        return this.jClass + " (Kotlin reflection is not available)";
    }
}
