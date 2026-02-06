package oOOO0O0O.oO0OoooO;

import com.ironsource.ko;
import com.vungle.ads.internal.network.HttpMethod;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.OooOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoooO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8055R7N8DF4OVS implements OooOo {
    @NotNull
    public static final C8055R7N8DF4OVS INSTANCE = new C8055R7N8DF4OVS();
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7("com.vungle.ads.internal.network.HttpMethod", 2);
        hISPj7KHQ7.OooO0O0(ko.a, false);
        hISPj7KHQ7.OooO0O0(ko.f4878b, false);
        descriptor = hISPj7KHQ7;
    }

    private C8055R7N8DF4OVS() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        return new KSerializer[0];
    }

    @NotNull
    public HttpMethod deserialize(@NotNull Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return HttpMethod.values()[decoder.BsUTWEAMAI(getDescriptor())];
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull HttpMethod httpMethod) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(httpMethod, "value");
        encoder.OooO0O0(getDescriptor(), httpMethod.ordinal());
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
