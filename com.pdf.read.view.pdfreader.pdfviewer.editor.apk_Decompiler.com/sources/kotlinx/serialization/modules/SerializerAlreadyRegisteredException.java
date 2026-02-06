package kotlinx.serialization.modules;

import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class SerializerAlreadyRegisteredException extends IllegalArgumentException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SerializerAlreadyRegisteredException(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "msg");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SerializerAlreadyRegisteredException(@NotNull KClass<?> kClass, @NotNull KClass<?> kClass2) {
        this("Serializer for " + kClass2 + " already registered in the scope of " + kClass);
        C8255OooO0o0.OooOOO0(kClass, "baseClass");
        C8255OooO0o0.OooOOO0(kClass2, "concreteClass");
    }
}
