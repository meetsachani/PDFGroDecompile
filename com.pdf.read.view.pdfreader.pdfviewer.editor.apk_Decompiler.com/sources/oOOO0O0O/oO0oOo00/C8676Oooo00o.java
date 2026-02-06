package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo00o  reason: case insensitive filesystem */
public abstract class C8676Oooo00o implements KSerializer {
    @NotNull
    private final KSerializer keySerializer;
    @NotNull
    private final KSerializer valueSerializer;

    public C8676Oooo00o(KSerializer kSerializer, KSerializer kSerializer2) {
        this.keySerializer = kSerializer;
        this.valueSerializer = kSerializer2;
    }

    public abstract Object HISPj7KHQ7(Object obj);

    public abstract Object Wja3o2vx62(Object obj);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(descriptor);
        Object HISPj7KHQ7 = o00Ooo.NULL;
        Object HISPj7KHQ72 = o00Ooo.NULL;
        while (true) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(getDescriptor());
            if (OooO0Oo != -1) {
                if (OooO0Oo == 0) {
                    HISPj7KHQ7 = Wja3o2vx62.OooOOO0(getDescriptor(), 0, this.keySerializer, (Object) null);
                } else if (OooO0Oo == 1) {
                    HISPj7KHQ72 = Wja3o2vx62.OooOOO0(getDescriptor(), 1, this.valueSerializer, (Object) null);
                } else {
                    throw new SerializationException(C2371HISPj7KHQ7.cWbN6pumKk(OooO0Oo, "Invalid index: "));
                }
            } else if (HISPj7KHQ7 == o00Ooo.NULL) {
                throw new SerializationException("Element 'key' is missing");
            } else if (HISPj7KHQ72 != o00Ooo.NULL) {
                Object eyd3OXAZgV = eyd3OXAZgV(HISPj7KHQ7, HISPj7KHQ72);
                Wja3o2vx62.eyd3OXAZgV(descriptor);
                return eyd3OXAZgV;
            } else {
                throw new SerializationException("Element 'value' is missing");
            }
        }
    }

    public abstract Object eyd3OXAZgV(Object obj, Object obj2);

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(getDescriptor());
        Wja3o2vx62.cWbN6pumKk(getDescriptor(), 0, this.keySerializer, HISPj7KHQ7(obj));
        Wja3o2vx62.cWbN6pumKk(getDescriptor(), 1, this.valueSerializer, Wja3o2vx62(obj));
        Wja3o2vx62.eyd3OXAZgV(getDescriptor());
    }
}
