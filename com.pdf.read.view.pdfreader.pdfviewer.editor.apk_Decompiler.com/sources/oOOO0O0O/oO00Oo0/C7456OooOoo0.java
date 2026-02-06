package oOOO0O0O.oO00oO0;

import com.mbridge.msdk.MBridgeConstans;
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
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.OooOoo0  reason: case insensitive filesystem */
public final class C7456OooOoo0 implements OooOo {
    @NotNull
    public static final C7456OooOoo0 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7456OooOoo0 oooOoo0 = new C7456OooOoo0();
        INSTANCE = oooOoo0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody", oooOoo0, 5);
        pluginGeneratedSerialDescriptor.OooO0O0("device", false);
        pluginGeneratedSerialDescriptor.OooO0O0(MBridgeConstans.DYNAMIC_VIEW_WX_APP, true);
        pluginGeneratedSerialDescriptor.OooO0O0("user", true);
        pluginGeneratedSerialDescriptor.OooO0O0("ext", true);
        pluginGeneratedSerialDescriptor.OooO0O0("request", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7456OooOoo0() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        return new KSerializer[]{o000000O.INSTANCE, C8259OooOO0O.Oooo00O(C7451OooOo0o.INSTANCE), C8259OooOO0O.Oooo00O(C7475OoooOo0.INSTANCE), C8259OooOO0O.Oooo00O(C7471OoooO0O.INSTANCE), C8259OooOO0O.Oooo00O(o000oOoO.INSTANCE)};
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
    public C7478Ooooo00 deserialize(@NotNull Decoder decoder) {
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
                obj = Wja3o2vx62.OooOOO0(descriptor2, 0, o000000O.INSTANCE, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, C7451OooOo0o.INSTANCE, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, C7475OoooOo0.INSTANCE, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, C7471OoooO0O.INSTANCE, obj4);
                i |= 8;
            } else if (OooO0Oo == 4) {
                obj5 = Wja3o2vx62.OooO00o(descriptor2, 4, o000oOoO.INSTANCE, obj5);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7478Ooooo00(i, (o00000OO) obj, (C7453OooOoO0) obj2, (C7477OoooOoo) obj3, (C7472OoooOO0) obj4, (C7474OoooOOo) obj5, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7478Ooooo00 ooooo00) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(ooooo00, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7478Ooooo00.write$Self(ooooo00, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
