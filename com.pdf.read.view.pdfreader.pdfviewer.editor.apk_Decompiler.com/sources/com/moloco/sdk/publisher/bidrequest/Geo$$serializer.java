package com.moloco.sdk.publisher.bidrequest;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8666OooOo0o;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

@C8197BsUTWEAMAI
public final class Geo$$serializer implements OooOo {
    public static final int $stable = 0;
    @NotNull
    public static final Geo$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Geo$$serializer geo$$serializer = new Geo$$serializer();
        INSTANCE = geo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.publisher.bidrequest.Geo", geo$$serializer, 6);
        pluginGeneratedSerialDescriptor.OooO0O0("city", false);
        pluginGeneratedSerialDescriptor.OooO0O0("country", false);
        pluginGeneratedSerialDescriptor.OooO0O0(TtmlNode.TAG_REGION, false);
        pluginGeneratedSerialDescriptor.OooO0O0("zipCode", false);
        pluginGeneratedSerialDescriptor.OooO0O0("latitude", false);
        pluginGeneratedSerialDescriptor.OooO0O0("longitude", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Geo$$serializer() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(o00o0o);
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(o00o0o);
        KSerializer Oooo00O3 = C8259OooOO0O.Oooo00O(o00o0o);
        KSerializer Oooo00O4 = C8259OooOO0O.Oooo00O(o00o0o);
        C8666OooOo0o oooOo0o = C8666OooOo0o.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, Oooo00O2, Oooo00O3, Oooo00O4, C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o)};
    }

    @NotNull
    public Geo deserialize(@NotNull Decoder decoder) {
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
                    obj = Wja3o2vx62.OooO00o(descriptor2, 0, o00O0O.HISPj7KHQ7, obj);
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
                    obj5 = Wja3o2vx62.OooO00o(descriptor2, 4, C8666OooOo0o.HISPj7KHQ7, obj5);
                    i |= 16;
                    break;
                case 5:
                    obj6 = Wja3o2vx62.OooO00o(descriptor2, 5, C8666OooOo0o.HISPj7KHQ7, obj6);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new Geo(i, (String) obj, (String) obj2, (String) obj3, (String) obj4, (Float) obj5, (Float) obj6, (C8698Oooooo) null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull Geo geo) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(geo, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        Geo.write$Self(geo, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
