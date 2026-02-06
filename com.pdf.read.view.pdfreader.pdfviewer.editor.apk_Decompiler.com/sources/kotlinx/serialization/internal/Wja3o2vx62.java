package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.HISPj7KHQ7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Wja3o2vx62 implements KSerializer {
    @NotNull
    private final C8218SJowARcXwM descriptor$delegate;
    /* access modifiers changed from: private */
    @Nullable
    public SerialDescriptor overriddenDescriptor;
    @NotNull
    private final Enum<Object>[] values;

    public Wja3o2vx62(String str, Enum[] enumArr) {
        this.values = enumArr;
        this.descriptor$delegate = HISPj7KHQ7.Wja3o2vx62(new EnumSerializer$descriptor$2(this, str));
    }

    public static final HISPj7KHQ7 HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, String str) {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(str, wja3o2vx62.values.length);
        for (Enum<Object> name : wja3o2vx62.values) {
            hISPj7KHQ7.OooO0O0(name.name(), false);
        }
        return hISPj7KHQ7;
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        int BsUTWEAMAI = decoder.BsUTWEAMAI(getDescriptor());
        if (BsUTWEAMAI >= 0) {
            Enum<Object>[] enumArr = this.values;
            if (BsUTWEAMAI < enumArr.length) {
                return enumArr[BsUTWEAMAI];
            }
        }
        throw new SerializationException(BsUTWEAMAI + " is not among valid " + getDescriptor().SJowARcXwM() + " enum values, values size is " + this.values.length);
    }

    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor$delegate.getValue();
    }

    public final void serialize(Encoder encoder, Object obj) {
        Enum enumR = (Enum) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(enumR, "value");
        int o0ooOO0 = C8179OooO0oO.o0ooOO0(this.values, enumR);
        if (o0ooOO0 != -1) {
            encoder.OooO0O0(getDescriptor(), o0ooOO0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(enumR);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().SJowARcXwM());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(this.values);
        C8255OooO0o0.OooOO0o(arrays, "toString(...)");
        sb.append(arrays);
        throw new SerializationException(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().SJowARcXwM() + '>';
    }
}
