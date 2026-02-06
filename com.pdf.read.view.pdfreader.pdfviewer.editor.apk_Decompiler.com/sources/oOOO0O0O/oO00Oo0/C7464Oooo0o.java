package oOOO0O0O.oO00oO0;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.Oooo0o  reason: case insensitive filesystem */
public final class C7464Oooo0o implements OooOo {
    @NotNull
    public static final C7464Oooo0o INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7464Oooo0o oooo0o = new C7464Oooo0o();
        INSTANCE = oooo0o;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.GDPR", oooo0o, 4);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_status", false);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_source", false);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_timestamp", false);
        pluginGeneratedSerialDescriptor.OooO0O0("consent_message_version", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7464Oooo0o() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{o00o0o, o00o0o, C8681Oooo0oO.HISPj7KHQ7, o00o0o};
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
    public C7467Oooo0oo deserialize(@NotNull Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(descriptor2);
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                str = Wja3o2vx62.OooO0OO(descriptor2, 0);
                i |= 1;
            } else if (OooO0Oo == 1) {
                str2 = Wja3o2vx62.OooO0OO(descriptor2, 1);
                i |= 2;
            } else if (OooO0Oo == 2) {
                j = Wja3o2vx62.R7N8DF4OVS(descriptor2, 2);
                i |= 4;
            } else if (OooO0Oo == 3) {
                str3 = Wja3o2vx62.OooO0OO(descriptor2, 3);
                i |= 8;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7467Oooo0oo(i, str, str2, j, str3, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7467Oooo0oo oooo0oo) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooo0oo, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7467Oooo0oo.write$Self(oooo0oo, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
