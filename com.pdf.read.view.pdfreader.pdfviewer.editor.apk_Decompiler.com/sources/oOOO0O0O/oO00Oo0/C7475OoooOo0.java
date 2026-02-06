package oOOO0O0O.oO00oO0;

import com.inmobi.sdk.InMobiSdk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO00o0oO.C7426BsUTWEAMAI;
import oOOO0O0O.oO00o0oO.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.OoooOo0  reason: case insensitive filesystem */
public final class C7475OoooOo0 implements OooOo {
    @NotNull
    public static final C7475OoooOo0 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7475OoooOo0 ooooOo0 = new C7475OoooOo0();
        INSTANCE = ooooOo0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.User", ooooOo0, 5);
        pluginGeneratedSerialDescriptor.OooO0O0(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, true);
        pluginGeneratedSerialDescriptor.OooO0O0("ccpa", true);
        pluginGeneratedSerialDescriptor.OooO0O0("coppa", true);
        pluginGeneratedSerialDescriptor.OooO0O0("fpd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("iab", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7475OoooOo0() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        return new KSerializer[]{C8259OooOO0O.Oooo00O(C7464Oooo0o.INSTANCE), C8259OooOO0O.Oooo00O(Oooo000.INSTANCE), C8259OooOO0O.Oooo00O(Oooo0.INSTANCE), C8259OooOO0O.Oooo00O(C7426BsUTWEAMAI.INSTANCE), C8259OooOO0O.Oooo00O(C7459Oooo.INSTANCE)};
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
    public C7477OoooOoo deserialize(@NotNull Decoder decoder) {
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
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, C7464Oooo0o.INSTANCE, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, Oooo000.INSTANCE, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, Oooo0.INSTANCE, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, C7426BsUTWEAMAI.INSTANCE, obj4);
                i |= 8;
            } else if (OooO0Oo == 4) {
                obj5 = Wja3o2vx62.OooO00o(descriptor2, 4, C7459Oooo.INSTANCE, obj5);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7477OoooOoo(i, (C7467Oooo0oo) obj, (C7461Oooo00o) obj2, (C7463Oooo0OO) obj3, (cWbN6pumKk) obj4, (C7469OoooO0) obj5, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7477OoooOoo ooooOoo) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(ooooOoo, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7477OoooOoo.write$Self(ooooOoo, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
