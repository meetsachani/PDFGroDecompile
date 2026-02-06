package kotlinx.serialization;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1 extends Lambda implements Function1<KClass<?>, KSerializer> {
    public static final SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1 INSTANCE = new SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1();

    public SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1() {
        super(1);
    }

    @Nullable
    public final KSerializer invoke(@NotNull KClass<?> kClass) {
        C8255OooO0o0.OooOOO0(kClass, "it");
        KSerializer Ooooo00 = C8368OooOo0o.Ooooo00(kClass);
        if (Ooooo00 != null) {
            return C8259OooOO0O.Oooo00O(Ooooo00);
        }
        return null;
    }
}
