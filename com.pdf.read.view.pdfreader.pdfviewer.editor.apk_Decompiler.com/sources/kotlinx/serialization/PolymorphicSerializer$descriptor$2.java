package kotlinx.serialization;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.HISPj7KHQ7;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.C8609OyIbF7L6XB;
import oOOO0O0O.oO0oo0oo.C8612Wja3o2vx62;
import oOOO0O0O.oO0oo0oo.C8614eyd3OXAZgV;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

final class PolymorphicSerializer$descriptor$2 extends Lambda implements Function0<SerialDescriptor> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PolymorphicSerializer$descriptor$2(Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.this$0 = wja3o2vx62;
    }

    @NotNull
    public final SerialDescriptor invoke() {
        final Wja3o2vx62 wja3o2vx62 = this.this$0;
        HISPj7KHQ7 eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV("kotlinx.serialization.Polymorphic", C8614eyd3OXAZgV.HISPj7KHQ7, new SerialDescriptor[0], new Function1<C8605HISPj7KHQ7, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C8605HISPj7KHQ7) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull C8605HISPj7KHQ7 hISPj7KHQ7) {
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$buildSerialDescriptor");
                C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "type", o00O0O.HISPj7KHQ7.getDescriptor());
                C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "value", Wja3o2vx62.eyd3OXAZgV("kotlinx.serialization.Polymorphic<" + wja3o2vx62.HISPj7KHQ7().getSimpleName() + '>', C8609OyIbF7L6XB.HISPj7KHQ7, new SerialDescriptor[0], SerialDescriptorsKt$buildSerialDescriptor$1.INSTANCE));
                hISPj7KHQ7.cWbN6pumKk(wja3o2vx62._annotations);
            }
        });
        KClass HISPj7KHQ7 = this.this$0.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "context");
        return new C8612Wja3o2vx62(eyd3OXAZgV, HISPj7KHQ7);
    }
}
