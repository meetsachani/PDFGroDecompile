package oOOO0O0O.oO00oO0;

import com.ironsource.uq;
import java.util.List;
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
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

public final class o000oOoO implements OooOo {
    @NotNull
    public static final o000oOoO INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        o000oOoO o000oooo = new o000oOoO();
        INSTANCE = o000oooo;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", o000oooo, 6);
        pluginGeneratedSerialDescriptor.OooO0O0(uq.c, true);
        pluginGeneratedSerialDescriptor.OooO0O0("ad_size", true);
        pluginGeneratedSerialDescriptor.OooO0O0("ad_start_time", true);
        pluginGeneratedSerialDescriptor.OooO0O0("app_id", true);
        pluginGeneratedSerialDescriptor.OooO0O0("placement_reference_id", true);
        pluginGeneratedSerialDescriptor.OooO0O0("user", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private o000oOoO() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{C8259OooOO0O.Oooo00O(new C8643DxDJysLV5r(o00o0o)), C8259OooOO0O.Oooo00O(C7455OooOoo.INSTANCE), C8259OooOO0O.Oooo00O(C8681Oooo0oO.HISPj7KHQ7), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o)};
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
    public C7474OoooOOo deserialize(@NotNull Decoder decoder) {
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
                    obj = Wja3o2vx62.OooO00o(descriptor2, 0, new C8643DxDJysLV5r(o00O0O.HISPj7KHQ7), obj);
                    i |= 1;
                    break;
                case 1:
                    obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, C7455OooOoo.INSTANCE, obj2);
                    i |= 2;
                    break;
                case 2:
                    obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, C8681Oooo0oO.HISPj7KHQ7, obj3);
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
        return new C7474OoooOOo(i, (List) obj, (C7458OooOooo) obj2, (Long) obj3, (String) obj4, (String) obj5, (String) obj6, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7474OoooOOo ooooOOo) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(ooooOOo, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7474OoooOOo.write$Self(ooooOOo, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
