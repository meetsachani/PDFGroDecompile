package kotlinx.serialization;

import java.util.ArrayList;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8649OooO0Oo;
import oOOO0O0O.oO0ooO00.C8689OoooOOo;
import oOOO0O0O.oO0ooO00.C8700OoooooO;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    @NotNull
    private static final C8689OoooOOo PARAMETRIZED_SERIALIZERS_CACHE = C8649OooO0Oo.Wja3o2vx62(SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE$1.INSTANCE);
    @NotNull
    private static final C8689OoooOOo PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE = C8649OooO0Oo.Wja3o2vx62(SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1.INSTANCE);
    @NotNull
    private static final C8700OoooooO SERIALIZERS_CACHE = C8649OooO0Oo.HISPj7KHQ7(SerializersCacheKt$SERIALIZERS_CACHE$1.INSTANCE);
    @NotNull
    private static final C8700OoooooO SERIALIZERS_CACHE_NULLABLE = C8649OooO0Oo.HISPj7KHQ7(SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1.INSTANCE);

    public static final KSerializer HISPj7KHQ7(KClass kClass, boolean z) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        if (z) {
            return SERIALIZERS_CACHE_NULLABLE.HISPj7KHQ7(kClass);
        }
        KSerializer HISPj7KHQ7 = SERIALIZERS_CACHE.HISPj7KHQ7(kClass);
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7;
        }
        return null;
    }

    public static final Object Wja3o2vx62(KClass kClass, ArrayList arrayList, boolean z) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        return !z ? PARAMETRIZED_SERIALIZERS_CACHE.HISPj7KHQ7(kClass, arrayList) : PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.HISPj7KHQ7(kClass, arrayList);
    }
}
