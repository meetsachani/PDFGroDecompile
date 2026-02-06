package oOOO0O0O.oO00oO0;

import com.mbridge.msdk.foundation.entity.b;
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
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

public final class o00Oo0 implements OooOo {
    @NotNull
    public static final o00Oo0 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        o00Oo0 o00oo0 = new o00Oo0();
        INSTANCE = o00oo0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.Endpoints", o00oo0, 5);
        pluginGeneratedSerialDescriptor.OooO0O0(b.JSON_KEY_ADS, true);
        pluginGeneratedSerialDescriptor.OooO0O0("ri", true);
        pluginGeneratedSerialDescriptor.OooO0O0("error_logs", true);
        pluginGeneratedSerialDescriptor.OooO0O0("metrics", true);
        pluginGeneratedSerialDescriptor.OooO0O0("mraid_js", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private o00Oo0() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o)};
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
    public C7497o00o0O deserialize(@NotNull Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder2.Wja3o2vx62(descriptor2);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, o00O0O.HISPj7KHQ7, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, o00O0O.HISPj7KHQ7, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, o00O0O.HISPj7KHQ7, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, o00O0O.HISPj7KHQ7, obj4);
                i |= 8;
            } else if (OooO0Oo == 4) {
                obj5 = Wja3o2vx62.OooO00o(descriptor2, 4, o00O0O.HISPj7KHQ7, obj5);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7497o00o0O(i, (String) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7497o00o0O o00o0o) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(o00o0o, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7497o00o0O.write$Self(o00o0o, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
