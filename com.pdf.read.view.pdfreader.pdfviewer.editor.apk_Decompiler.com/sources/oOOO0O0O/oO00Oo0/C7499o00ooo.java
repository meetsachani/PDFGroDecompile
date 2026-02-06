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
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.o00ooo  reason: case insensitive filesystem */
public final class C7499o00ooo implements OooOo {
    @NotNull
    public static final C7499o00ooo INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7499o00ooo o00ooo = new C7499o00ooo();
        INSTANCE = o00ooo;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", o00ooo, 6);
        pluginGeneratedSerialDescriptor.OooO0O0("is_country_data_protected", true);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_title", true);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_message", true);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_message_version", true);
        pluginGeneratedSerialDescriptor.OooO0O0("button_accept", true);
        pluginGeneratedSerialDescriptor.OooO0O0("button_deny", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7499o00ooo() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(C8706cWbN6pumKk.HISPj7KHQ7);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o)};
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
    public C7498o00oO0o deserialize(@NotNull Decoder decoder) {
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
        Object obj6 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj = Wja3o2vx62.OooO00o(descriptor2, 0, C8706cWbN6pumKk.HISPj7KHQ7, obj);
                    i |= 1;
                    break;
                case 1:
                    obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, o00O0O.HISPj7KHQ7, obj2);
                    i |= 2;
                    break;
                case 2:
                    obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, o00O0O.HISPj7KHQ7, obj3);
                    i |= 4;
                    break;
                case 3:
                    obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, o00O0O.HISPj7KHQ7, obj4);
                    i |= 8;
                    break;
                case 4:
                    obj5 = Wja3o2vx62.OooO00o(descriptor2, 4, o00O0O.HISPj7KHQ7, obj5);
                    i |= 16;
                    break;
                case 5:
                    obj6 = Wja3o2vx62.OooO00o(descriptor2, 5, o00O0O.HISPj7KHQ7, obj6);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7498o00oO0o(i, (Boolean) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7498o00oO0o o00oo0o) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(o00oo0o, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7498o00oO0o.write$Self(o00oo0o, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
