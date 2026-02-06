package kotlinx.serialization.modules;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class SerializersModuleCollector$contextual$1 extends Lambda implements Function1<List<? extends KSerializer>, KSerializer> {
    final /* synthetic */ KSerializer $serializer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SerializersModuleCollector$contextual$1(KSerializer kSerializer) {
        super(1);
        this.$serializer = kSerializer;
    }

    @NotNull
    public final KSerializer invoke(@NotNull List<? extends KSerializer> list) {
        C8255OooO0o0.OooOOO0(list, "it");
        return this.$serializer;
    }
}
