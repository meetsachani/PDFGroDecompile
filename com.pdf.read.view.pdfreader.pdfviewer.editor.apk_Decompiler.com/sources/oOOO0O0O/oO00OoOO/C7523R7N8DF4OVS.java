package oOOO0O0O.oO00oOOo;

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
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oOOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7523R7N8DF4OVS implements OooOo {
    @NotNull
    public static final C7523R7N8DF4OVS INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7523R7N8DF4OVS r7n8df4ovs = new C7523R7N8DF4OVS();
        INSTANCE = r7n8df4ovs;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SignaledAd", r7n8df4ovs, 5);
        pluginGeneratedSerialDescriptor.OooO0O0("500", true);
        pluginGeneratedSerialDescriptor.OooO0O0("109", false);
        pluginGeneratedSerialDescriptor.OooO0O0("107", true);
        pluginGeneratedSerialDescriptor.OooO0O0("110", true);
        pluginGeneratedSerialDescriptor.OooO0O0("108", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7523R7N8DF4OVS() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(o00o0o);
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(o00o0o);
        C8681Oooo0oO oooo0oO = C8681Oooo0oO.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, oooo0oO, Oooo00O2, oooo0oO, Oooo000.HISPj7KHQ7};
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
    public C7524SJowARcXwM deserialize(@NotNull Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder2.Wja3o2vx62(descriptor2);
        Object obj = null;
        int i = 0;
        int i2 = 0;
        long j = 0;
        long j2 = 0;
        boolean z = true;
        Object obj2 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, o00O0O.HISPj7KHQ7, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                j = Wja3o2vx62.R7N8DF4OVS(descriptor2, 1);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 2, o00O0O.HISPj7KHQ7, obj2);
                i |= 4;
            } else if (OooO0Oo == 3) {
                j2 = Wja3o2vx62.R7N8DF4OVS(descriptor2, 3);
                i |= 8;
            } else if (OooO0Oo == 4) {
                i2 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 4);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7524SJowARcXwM(i, (String) obj, j, (String) obj2, j2, i2, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7524SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7524SJowARcXwM.write$Self(sJowARcXwM, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
