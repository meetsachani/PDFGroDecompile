package oOOO0O0O.oO0ooO0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.internal.JsonDecodingException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooO  reason: case insensitive filesystem */
public final class C8622OooO implements KSerializer {
    public static final C8622OooO HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = Wja3o2vx62.eyd3OXAZgV("kotlinx.serialization.json.JsonNull", C8606OooO00o.HISPj7KHQ7, new SerialDescriptor[0], SerialDescriptorsKt$buildSerialDescriptor$1.INSTANCE);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        C6887OooO0oo.OooO0Oo(decoder);
        if (!decoder.OooOo00()) {
            return JsonNull.INSTANCE;
        }
        throw new JsonDecodingException("Expected 'null' literal");
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0((JsonNull) obj, "value");
        C6887OooO0oo.OooO0o0(encoder);
        encoder.OooO0oo();
    }
}
