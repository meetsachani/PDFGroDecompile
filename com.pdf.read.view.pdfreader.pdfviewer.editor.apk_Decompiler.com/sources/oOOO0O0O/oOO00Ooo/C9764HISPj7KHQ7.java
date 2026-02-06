package oOOO0O0O.oOo00OOo;

import java.lang.reflect.Type;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8261OooOOO;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00OOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9764HISPj7KHQ7 {
    @Nullable
    private final KType kotlinType;
    @NotNull
    private final Type reifiedType;
    @NotNull
    private final KClass<?> type;

    public C9764HISPj7KHQ7(Type type2, C8267cWbN6pumKk cwbn6pumkk, C8261OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(type2, "reifiedType");
        this.type = cwbn6pumkk;
        this.reifiedType = type2;
        this.kotlinType = oooOOO;
    }

    public final KType HISPj7KHQ7() {
        return this.kotlinType;
    }

    public final KClass Wja3o2vx62() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9764HISPj7KHQ7)) {
            return false;
        }
        C9764HISPj7KHQ7 hISPj7KHQ7 = (C9764HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.type, hISPj7KHQ7.type) && C8255OooO0o0.OooO0o(this.reifiedType, hISPj7KHQ7.reifiedType) && C8255OooO0o0.OooO0o(this.kotlinType, hISPj7KHQ7.kotlinType);
    }

    public final int hashCode() {
        int hashCode = (this.reifiedType.hashCode() + (this.type.hashCode() * 31)) * 31;
        KType kType = this.kotlinType;
        return hashCode + (kType == null ? 0 : kType.hashCode());
    }

    public final String toString() {
        return "TypeInfo(type=" + this.type + ", reifiedType=" + this.reifiedType + ", kotlinType=" + this.kotlinType + ')';
    }
}
