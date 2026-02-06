package oOOO0O0O.oO00o0oO;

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
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7434Wja3o2vx62 implements OooOo {
    @NotNull
    public static final C7434Wja3o2vx62 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7434Wja3o2vx62 wja3o2vx62 = new C7434Wja3o2vx62();
        INSTANCE = wja3o2vx62;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Demographic", wja3o2vx62, 4);
        pluginGeneratedSerialDescriptor.OooO0O0("age_range", true);
        pluginGeneratedSerialDescriptor.OooO0O0("length_of_residence", true);
        pluginGeneratedSerialDescriptor.OooO0O0("median_home_value_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("monthly_housing_payment_usd", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7434Wja3o2vx62() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooo000)};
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
    public C7427DxDJysLV5r deserialize(@NotNull Decoder decoder) {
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
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, Oooo000.HISPj7KHQ7, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, Oooo000.HISPj7KHQ7, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, Oooo000.HISPj7KHQ7, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, Oooo000.HISPj7KHQ7, obj4);
                i |= 8;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7427DxDJysLV5r(i, (Integer) obj, (Integer) obj2, (Integer) obj3, (Integer) obj4, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7427DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7427DxDJysLV5r.write$Self(dxDJysLV5r, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
