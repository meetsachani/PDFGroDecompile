package kotlinx.serialization;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0o0.C8602eyd3OXAZgV;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.C8614eyd3OXAZgV;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

final class SealedClassSerializer$descriptor$2 extends Lambda implements Function0<SerialDescriptor> {
    final /* synthetic */ String $serialName;
    final /* synthetic */ C8602eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SealedClassSerializer$descriptor$2(String str, C8602eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.$serialName = str;
    }

    @NotNull
    public final SerialDescriptor invoke() {
        return Wja3o2vx62.eyd3OXAZgV(this.$serialName, C8614eyd3OXAZgV.Wja3o2vx62, new SerialDescriptor[0], new Function1<C8605HISPj7KHQ7, Unit>((C8602eyd3OXAZgV) null) {
            final /* synthetic */ C8602eyd3OXAZgV this$0;

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C8605HISPj7KHQ7) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull C8605HISPj7KHQ7 hISPj7KHQ7) {
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$buildSerialDescriptor");
                C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "type", o00O0O.HISPj7KHQ7.getDescriptor());
                throw null;
            }
        });
    }
}
