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
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7488eyd3OXAZgV implements OooOo {
    @NotNull
    public static final C7488eyd3OXAZgV INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7488eyd3OXAZgV eyd3oxazgv = new C7488eyd3OXAZgV();
        INSTANCE = eyd3oxazgv;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.AdSizeInfo", eyd3oxazgv, 2);
        pluginGeneratedSerialDescriptor.OooO0O0("w", true);
        pluginGeneratedSerialDescriptor.OooO0O0("h", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7488eyd3OXAZgV() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooo000)};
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
    public BsUTWEAMAI deserialize(@NotNull Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(descriptor2);
        boolean z = true;
        int i = 0;
        Object obj = null;
        Object obj2 = null;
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
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new BsUTWEAMAI(i, (Integer) obj, (Integer) obj2, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        BsUTWEAMAI.write$Self(bsUTWEAMAI, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
