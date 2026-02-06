package oOOO0O0O.oO0ooO0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.HISPj7KHQ7;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO0O.C8726OooOO0;
import oOOO0O0O.oO0ooO0O.C8730OooOOO0;
import oOOO0O0O.oO0ooO0O.C8731OooOOOO;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooOOO  reason: case insensitive filesystem */
public abstract class C8634OooOOO implements KSerializer {
    @NotNull
    private final KSerializer tSerializer;

    public C8634OooOOO(Oooo0 oooo0) {
        this.tSerializer = oooo0;
    }

    @NotNull
    public final Object deserialize(@NotNull Decoder decoder) {
        C8638SJowARcXwM sJowARcXwM;
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        C8638SJowARcXwM OooO0Oo = C6887OooO0oo.OooO0Oo(decoder);
        Wja3o2vx62 cWbN6pumKk = OooO0Oo.cWbN6pumKk();
        C8639Wja3o2vx62 DxDJysLV5r = OooO0Oo.DxDJysLV5r();
        KSerializer kSerializer = this.tSerializer;
        Wja3o2vx62 transformDeserialize = transformDeserialize(cWbN6pumKk);
        DxDJysLV5r.getClass();
        C8255OooO0o0.OooOOO0(kSerializer, "deserializer");
        C8255OooO0o0.OooOOO0(transformDeserialize, "element");
        if (transformDeserialize instanceof DxDJysLV5r) {
            sJowARcXwM = new C8730OooOOO0(DxDJysLV5r, (DxDJysLV5r) transformDeserialize, (String) null, (SerialDescriptor) null);
        } else if (transformDeserialize instanceof HISPj7KHQ7) {
            sJowARcXwM = new C8731OooOOOO(DxDJysLV5r, (HISPj7KHQ7) transformDeserialize);
        } else {
            if (transformDeserialize instanceof C8628OooO0o0 ? true : transformDeserialize.equals(JsonNull.INSTANCE)) {
                sJowARcXwM = new C8726OooOO0(DxDJysLV5r, (BsUTWEAMAI) transformDeserialize);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return oOOO0O0O.o0000O0.DxDJysLV5r.OooO0OO(sJowARcXwM, kSerializer);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    public final void serialize(@NotNull Encoder encoder, @NotNull Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(obj, "value");
        C8624OooO0O0 OooO0o0 = C6887OooO0oo.OooO0o0(encoder);
        OooO0o0.OooOOo(transformSerialize(kotlinx.serialization.json.internal.BsUTWEAMAI.HISPj7KHQ7(OooO0o0.DxDJysLV5r(), obj, this.tSerializer)));
    }

    public abstract Wja3o2vx62 transformDeserialize(Wja3o2vx62 wja3o2vx62);

    @NotNull
    public Wja3o2vx62 transformSerialize(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        return wja3o2vx62;
    }
}
