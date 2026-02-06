package kotlin.reflect;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KClasses {
    @NotNull
    public static final <T> T cast(@NotNull KClass<T> kClass, @Nullable Object obj) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        if (kClass.isInstance(obj)) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + kClass.getQualifiedName());
    }

    @Nullable
    public static final <T> T safeCast(@NotNull KClass<T> kClass, @Nullable Object obj) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        if (!kClass.isInstance(obj)) {
            return null;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
        return obj;
    }
}
