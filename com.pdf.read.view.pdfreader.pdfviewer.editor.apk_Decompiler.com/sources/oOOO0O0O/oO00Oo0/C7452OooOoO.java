package oOOO0O0O.oO00oO0;

import com.facebook.internal.ServerProtocol;
import com.vungle.ads.internal.model.BidPayload;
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
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.OooOoO  reason: case insensitive filesystem */
public final class C7452OooOoO implements OooOo {
    @NotNull
    public static final C7452OooOoO INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7452OooOoO oooOoO = new C7452OooOoO();
        INSTANCE = oooOoO;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.BidPayload", oooOoO, 4);
        pluginGeneratedSerialDescriptor.OooO0O0(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, true);
        pluginGeneratedSerialDescriptor.OooO0O0("adunit", true);
        pluginGeneratedSerialDescriptor.OooO0O0("impression", true);
        pluginGeneratedSerialDescriptor.OooO0O0("ad", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7452OooOoO() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(Oooo000.HISPj7KHQ7);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(new C8643DxDJysLV5r(o00o0o)), C8259OooOO0O.Oooo00O(C7487Wja3o2vx62.INSTANCE)};
    }

    @NotNull
    public BidPayload deserialize(@NotNull Decoder decoder) {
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
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, o00O0O.HISPj7KHQ7, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx62.OooO00o(descriptor2, 2, new C8643DxDJysLV5r(o00O0O.HISPj7KHQ7), obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx62.OooO00o(descriptor2, 3, C7487Wja3o2vx62.INSTANCE, obj4);
                i |= 8;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new BidPayload(i, (Integer) obj, (String) obj2, (List) obj3, (C7449OooOo0) obj4, (C8698Oooooo) null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull BidPayload bidPayload) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(bidPayload, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        BidPayload.write$Self(bidPayload, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
