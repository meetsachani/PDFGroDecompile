package kotlinx.serialization.internal;

import kotlin.Triple;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.o00Ooo;
import org.jetbrains.annotations.NotNull;

public final class cWbN6pumKk implements KSerializer {
    /* access modifiers changed from: private */
    @NotNull
    public final KSerializer aSerializer;
    /* access modifiers changed from: private */
    @NotNull
    public final KSerializer bSerializer;
    /* access modifiers changed from: private */
    @NotNull
    public final KSerializer cSerializer;
    @NotNull
    private final SerialDescriptor descriptor = Wja3o2vx62.Wja3o2vx62("kotlin.Triple", new SerialDescriptor[0], new TripleSerializer$descriptor$1(this));

    public cWbN6pumKk(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        this.aSerializer = kSerializer;
        this.bSerializer = kSerializer2;
        this.cSerializer = kSerializer3;
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(this.descriptor);
        Object HISPj7KHQ7 = o00Ooo.NULL;
        Object HISPj7KHQ72 = o00Ooo.NULL;
        Object HISPj7KHQ73 = o00Ooo.NULL;
        while (true) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(this.descriptor);
            if (OooO0Oo == -1) {
                Wja3o2vx62.eyd3OXAZgV(this.descriptor);
                if (HISPj7KHQ7 == o00Ooo.NULL) {
                    throw new SerializationException("Element 'first' is missing");
                } else if (HISPj7KHQ72 == o00Ooo.NULL) {
                    throw new SerializationException("Element 'second' is missing");
                } else if (HISPj7KHQ73 != o00Ooo.NULL) {
                    return new Triple(HISPj7KHQ7, HISPj7KHQ72, HISPj7KHQ73);
                } else {
                    throw new SerializationException("Element 'third' is missing");
                }
            } else if (OooO0Oo == 0) {
                HISPj7KHQ7 = Wja3o2vx62.OooOOO0(this.descriptor, 0, this.aSerializer, (Object) null);
            } else if (OooO0Oo == 1) {
                HISPj7KHQ72 = Wja3o2vx62.OooOOO0(this.descriptor, 1, this.bSerializer, (Object) null);
            } else if (OooO0Oo == 2) {
                HISPj7KHQ73 = Wja3o2vx62.OooOOO0(this.descriptor, 2, this.cSerializer, (Object) null);
            } else {
                throw new SerializationException(C2371HISPj7KHQ7.cWbN6pumKk(OooO0Oo, "Unexpected index "));
            }
        }
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        Triple triple = (Triple) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(triple, "value");
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(this.descriptor);
        Wja3o2vx62.cWbN6pumKk(this.descriptor, 0, this.aSerializer, triple.getFirst());
        Wja3o2vx62.cWbN6pumKk(this.descriptor, 1, this.bSerializer, triple.getSecond());
        Wja3o2vx62.cWbN6pumKk(this.descriptor, 2, this.cSerializer, triple.getThird());
        Wja3o2vx62.eyd3OXAZgV(this.descriptor);
    }
}
