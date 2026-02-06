package kotlinx.serialization;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import org.jetbrains.annotations.Nullable;

final class SerializersKt__SerializersKt$serializerByKTypeImpl$contextualSerializer$1 extends Lambda implements Function0<KClassifier> {
    final /* synthetic */ List<KType> $typeArguments;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SerializersKt__SerializersKt$serializerByKTypeImpl$contextualSerializer$1(List<? extends KType> list) {
        super(0);
        this.$typeArguments = list;
    }

    @Nullable
    public final KClassifier invoke() {
        return this.$typeArguments.get(0).getClassifier();
    }
}
