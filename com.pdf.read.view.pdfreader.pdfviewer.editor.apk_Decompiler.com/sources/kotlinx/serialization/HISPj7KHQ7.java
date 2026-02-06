package kotlinx.serialization;

import java.util.List;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oO0oo0oo.C8609OyIbF7L6XB;
import oOOO0O0O.oO0oo0oo.C8612Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8690OoooOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 implements KSerializer {
    @NotNull
    private final SerialDescriptor descriptor;
    /* access modifiers changed from: private */
    @Nullable
    public final KSerializer fallbackSerializer = null;
    @NotNull
    private final KClass<Object> serializableClass;
    @NotNull
    private final List<KSerializer> typeArgumentsSerializers;

    public HISPj7KHQ7(C8267cWbN6pumKk cwbn6pumkk, KSerializer[] kSerializerArr) {
        this.serializableClass = cwbn6pumkk;
        this.typeArgumentsSerializers = C8179OooO0oO.OoooOo0(kSerializerArr);
        this.descriptor = new C8612Wja3o2vx62(Wja3o2vx62.eyd3OXAZgV("kotlinx.serialization.ContextualSerializer", C8609OyIbF7L6XB.HISPj7KHQ7, new SerialDescriptor[0], new ContextualSerializer$descriptor$1(this)), cwbn6pumkk);
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        decoder.HISPj7KHQ7().Wja3o2vx62(this.serializableClass, this.typeArgumentsSerializers);
        KSerializer kSerializer = this.fallbackSerializer;
        if (kSerializer != null) {
            return decoder.OooOOoo(kSerializer);
        }
        C8690OoooOo0.DxDJysLV5r(this.serializableClass);
        throw null;
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(obj, "value");
        encoder.HISPj7KHQ7().Wja3o2vx62(this.serializableClass, this.typeArgumentsSerializers);
        KSerializer kSerializer = this.fallbackSerializer;
        if (kSerializer != null) {
            encoder.OooO0Oo(kSerializer, obj);
        } else {
            C8690OoooOo0.DxDJysLV5r(this.serializableClass);
            throw null;
        }
    }
}
