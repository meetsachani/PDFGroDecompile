package oOOO0O0O.oO00oO0;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import org.jetbrains.annotations.NotNull;

public final class o0OoOo0 implements OooOo {
    @NotNull
    public static final o0OoOo0 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        INSTANCE = o0oooo0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.ConfigSettings", o0oooo0, 1);
        pluginGeneratedSerialDescriptor.OooO0O0("refresh_interval", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private o0OoOo0() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        return new KSerializer[]{C8259OooOO0O.Oooo00O(C8681Oooo0oO.HISPj7KHQ7)};
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }

    @NotNull
    public o00O0O deserialize(@NotNull Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(descriptor2);
        boolean z = true;
        int i = 0;
        Object obj = null;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, C8681Oooo0oO.HISPj7KHQ7, obj);
                i = 1;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new o00O0O(i, (Long) obj, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull o00O0O o00o0o) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(o00o0o, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        o00O0O.write$Self(o00o0o, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
