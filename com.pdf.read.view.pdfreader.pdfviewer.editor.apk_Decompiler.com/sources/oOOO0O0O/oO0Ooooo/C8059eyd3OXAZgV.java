package oOOO0O0O.oO0OoooO;

import com.vungle.ads.internal.network.HttpMethod;
import java.util.Map;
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
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8059eyd3OXAZgV implements OooOo {
    @NotNull
    public static final C8059eyd3OXAZgV INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C8059eyd3OXAZgV eyd3oxazgv = new C8059eyd3OXAZgV();
        INSTANCE = eyd3oxazgv;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.network.FailedTpat", eyd3oxazgv, 6);
        pluginGeneratedSerialDescriptor.OooO0O0("method", true);
        pluginGeneratedSerialDescriptor.OooO0O0("headers", true);
        pluginGeneratedSerialDescriptor.OooO0O0("body", true);
        pluginGeneratedSerialDescriptor.OooO0O0("retryAttempt", true);
        pluginGeneratedSerialDescriptor.OooO0O0("retryCount", false);
        pluginGeneratedSerialDescriptor.OooO0O0("tpatKey", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C8059eyd3OXAZgV() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(new Oooo0(o00o0o, o00o0o));
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(o00o0o);
        KSerializer Oooo00O3 = C8259OooOO0O.Oooo00O(o00o0o);
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{C8055R7N8DF4OVS.INSTANCE, Oooo00O, Oooo00O2, oooo000, oooo000, Oooo00O3};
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
    public C8036BsUTWEAMAI deserialize(@NotNull Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder2.Wja3o2vx62(descriptor2);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj = Wja3o2vx62.OooOOO0(descriptor2, 0, C8055R7N8DF4OVS.INSTANCE, obj);
                    i |= 1;
                    break;
                case 1:
                    o00O0O o00o0o = o00O0O.HISPj7KHQ7;
                    obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, new Oooo0(o00o0o, o00o0o), obj2);
                    i |= 2;
                    break;
                case 2:
                    obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, o00O0O.HISPj7KHQ7, obj3);
                    i |= 4;
                    break;
                case 3:
                    i2 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 3);
                    i |= 8;
                    break;
                case 4:
                    i3 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 4);
                    i |= 16;
                    break;
                case 5:
                    obj4 = Wja3o2vx62.OooO00o(descriptor2, 5, o00O0O.HISPj7KHQ7, obj4);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C8036BsUTWEAMAI(i, (HttpMethod) obj, (Map) obj2, (String) obj3, i2, i3, (String) obj4, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C8036BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C8036BsUTWEAMAI.write$Self(bsUTWEAMAI, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
