package kotlinx.serialization.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import org.jetbrains.annotations.NotNull;

final class ObjectSerializer$descriptor$2 extends Lambda implements Function0<SerialDescriptor> {
    final /* synthetic */ String $serialName;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ObjectSerializer$descriptor$2(String str, DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.$serialName = str;
        this.this$0 = dxDJysLV5r;
    }

    @NotNull
    public final SerialDescriptor invoke() {
        final DxDJysLV5r dxDJysLV5r = this.this$0;
        return Wja3o2vx62.eyd3OXAZgV(this.$serialName, OooO0OO.DxDJysLV5r, new SerialDescriptor[0], new Function1<C8605HISPj7KHQ7, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C8605HISPj7KHQ7) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull C8605HISPj7KHQ7 hISPj7KHQ7) {
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$buildSerialDescriptor");
                hISPj7KHQ7.cWbN6pumKk(dxDJysLV5r._annotations);
            }
        });
    }
}
