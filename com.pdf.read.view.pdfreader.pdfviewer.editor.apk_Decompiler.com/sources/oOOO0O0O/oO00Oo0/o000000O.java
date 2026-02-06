package oOOO0O0O.oO00oO0;

import com.ironsource.ne;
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
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

public final class o000000O implements OooOo {
    @NotNull
    public static final o000000O INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        o000000O o000000o = new o000000O();
        INSTANCE = o000000o;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode", o000000o, 11);
        pluginGeneratedSerialDescriptor.OooO0O0(ne.t, false);
        pluginGeneratedSerialDescriptor.OooO0O0("model", false);
        pluginGeneratedSerialDescriptor.OooO0O0(ne.F, false);
        pluginGeneratedSerialDescriptor.OooO0O0(ne.O0, true);
        pluginGeneratedSerialDescriptor.OooO0O0(ne.E, false);
        pluginGeneratedSerialDescriptor.OooO0O0("w", false);
        pluginGeneratedSerialDescriptor.OooO0O0("h", false);
        pluginGeneratedSerialDescriptor.OooO0O0(ne.c0, true);
        pluginGeneratedSerialDescriptor.OooO0O0("ifa", true);
        pluginGeneratedSerialDescriptor.OooO0O0("lmt", true);
        pluginGeneratedSerialDescriptor.OooO0O0("ext", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private o000000O() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(o00o0o);
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{o00o0o, o00o0o, o00o0o, Oooo00O, o00o0o, oooo000, oooo000, C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(o00000.INSTANCE)};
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
    public o00000OO deserialize(@NotNull Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder2.Wja3o2vx62(descriptor2);
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        String str = null;
        Object obj4 = null;
        Object obj5 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = Wja3o2vx62.OooO0OO(descriptor2, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = Wja3o2vx62.OooO0OO(descriptor2, 1);
                    i |= 2;
                    break;
                case 2:
                    str3 = Wja3o2vx62.OooO0OO(descriptor2, 2);
                    i |= 4;
                    break;
                case 3:
                    obj = Wja3o2vx62.OooO00o(descriptor2, 3, o00O0O.HISPj7KHQ7, obj);
                    i |= 8;
                    break;
                case 4:
                    str4 = Wja3o2vx62.OooO0OO(descriptor2, 4);
                    i |= 16;
                    break;
                case 5:
                    i2 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 5);
                    i |= 32;
                    break;
                case 6:
                    i3 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 6);
                    i |= 64;
                    break;
                case 7:
                    obj2 = Wja3o2vx62.OooO00o(descriptor2, 7, o00O0O.HISPj7KHQ7, obj2);
                    i |= 128;
                    break;
                case 8:
                    obj3 = Wja3o2vx62.OooO00o(descriptor2, 8, o00O0O.HISPj7KHQ7, obj3);
                    i |= 256;
                    break;
                case 9:
                    obj4 = Wja3o2vx62.OooO00o(descriptor2, 9, Oooo000.HISPj7KHQ7, obj4);
                    i |= 512;
                    break;
                case 10:
                    obj5 = Wja3o2vx62.OooO00o(descriptor2, 10, o00000.INSTANCE, obj5);
                    i |= 1024;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new o00000OO(i, str, str2, str3, (String) obj, str4, i2, i3, (String) obj2, (String) obj3, (Integer) obj4, (o00000O) obj5, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull o00000OO o00000oo) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(o00000oo, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        o00000OO.write$Self(o00000oo, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
