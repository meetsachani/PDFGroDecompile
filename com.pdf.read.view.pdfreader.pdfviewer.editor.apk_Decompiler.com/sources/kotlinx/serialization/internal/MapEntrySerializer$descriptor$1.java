package kotlinx.serialization.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class MapEntrySerializer$descriptor$1 extends Lambda implements Function1<C8605HISPj7KHQ7, Unit> {
    final /* synthetic */ KSerializer $keySerializer;
    final /* synthetic */ KSerializer $valueSerializer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MapEntrySerializer$descriptor$1(KSerializer kSerializer, KSerializer kSerializer2) {
        super(1);
        this.$keySerializer = kSerializer;
        this.$valueSerializer = kSerializer2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C8605HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull C8605HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$buildSerialDescriptor");
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "key", this.$keySerializer.getDescriptor());
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "value", this.$valueSerializer.getDescriptor());
    }
}
