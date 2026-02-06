package oOOO0O0O.oO00o0oO;

import com.google.firebase.analytics.FirebaseAnalytics;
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
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o0oO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7426BsUTWEAMAI implements OooOo {
    @NotNull
    public static final C7426BsUTWEAMAI INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7426BsUTWEAMAI bsUTWEAMAI = new C7426BsUTWEAMAI();
        INSTANCE = bsUTWEAMAI;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.FirstPartyData", bsUTWEAMAI, 5);
        pluginGeneratedSerialDescriptor.OooO0O0("session_context", true);
        pluginGeneratedSerialDescriptor.OooO0O0("demographic", true);
        pluginGeneratedSerialDescriptor.OooO0O0(FirebaseAnalytics.Param.LOCATION, true);
        pluginGeneratedSerialDescriptor.OooO0O0("revenue", true);
        pluginGeneratedSerialDescriptor.OooO0O0("custom_data", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7426BsUTWEAMAI() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(C7432OooO0oo.INSTANCE);
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(C7434Wja3o2vx62.INSTANCE);
        KSerializer Oooo00O3 = C8259OooOO0O.Oooo00O(OyIbF7L6XB.INSTANCE);
        KSerializer Oooo00O4 = C8259OooOO0O.Oooo00O(C7430OooO0o0.INSTANCE);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, Oooo00O2, Oooo00O3, Oooo00O4, C8259OooOO0O.Oooo00O(new Oooo0(o00o0o, o00o0o))};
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
    public cWbN6pumKk deserialize(@NotNull Decoder decoder) {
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
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, C7432OooO0oo.INSTANCE, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, C7434Wja3o2vx62.INSTANCE, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, OyIbF7L6XB.INSTANCE, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, C7430OooO0o0.INSTANCE, obj4);
                i |= 8;
            } else if (OooO0Oo == 4) {
                o00O0O o00o0o = o00O0O.HISPj7KHQ7;
                obj5 = Wja3o2vx62.OooO00o(descriptor2, 4, new Oooo0(o00o0o, o00o0o), obj5);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new cWbN6pumKk(i, (OooOO0) obj, (C7427DxDJysLV5r) obj2, (OooO0O0) obj3, (C7431OooO0oO) obj4, (Map) obj5, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        cWbN6pumKk.write$Self(cwbn6pumkk, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
