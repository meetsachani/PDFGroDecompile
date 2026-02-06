package kotlinx.serialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0o.C8749DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1 extends Lambda implements Function2<KClass<Object>, List<? extends KType>, KSerializer> {
    public static final SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1 INSTANCE = new SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1();

    public SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1() {
        super(2);
    }

    @Nullable
    public final KSerializer invoke(@NotNull KClass<Object> kClass, @NotNull final List<? extends KType> list) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        C8255OooO0o0.OooOOO0(list, "types");
        ArrayList Ooooo0o = C8368OooOo0o.Ooooo0o(C8749DxDJysLV5r.HISPj7KHQ7(), list, true);
        C8255OooO0o0.OooOO0(Ooooo0o);
        KSerializer OoooO0 = C8368OooOo0o.OoooO0(kClass, Ooooo0o, new Function0<KClassifier>() {
            @Nullable
            public final KClassifier invoke() {
                return list.get(0).getClassifier();
            }
        });
        if (OoooO0 != null) {
            return C8259OooOO0O.Oooo00O(OoooO0);
        }
        return null;
    }
}
