package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r implements KSerializer {
    /* access modifiers changed from: private */
    @NotNull
    public List<? extends Annotation> _annotations = EmptyList.INSTANCE;
    @NotNull
    private final C8218SJowARcXwM descriptor$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.PUBLICATION, new ObjectSerializer$descriptor$2("kotlin.Unit", this));
    @NotNull
    private final Object objectInstance;

    public DxDJysLV5r(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "objectInstance");
        this.objectInstance = obj;
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(descriptor);
        int OooO0Oo = Wja3o2vx62.OooO0Oo(getDescriptor());
        if (OooO0Oo == -1) {
            Unit unit = Unit.INSTANCE;
            Wja3o2vx62.eyd3OXAZgV(descriptor);
            return this.objectInstance;
        }
        throw new SerializationException(C2371HISPj7KHQ7.cWbN6pumKk(OooO0Oo, "Unexpected index "));
    }

    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor$delegate.getValue();
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(obj, "value");
        encoder.Wja3o2vx62(getDescriptor()).eyd3OXAZgV(getDescriptor());
    }
}
