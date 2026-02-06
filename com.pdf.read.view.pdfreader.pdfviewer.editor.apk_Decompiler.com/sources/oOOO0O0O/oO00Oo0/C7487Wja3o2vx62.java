package oOOO0O0O.oO00oO0;

import com.mbridge.msdk.foundation.entity.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.HISPj7KHQ7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7487Wja3o2vx62 implements OooOo {
    @NotNull
    public static final C7487Wja3o2vx62 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7487Wja3o2vx62 wja3o2vx62 = new C7487Wja3o2vx62();
        INSTANCE = wja3o2vx62;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload", wja3o2vx62, 5);
        pluginGeneratedSerialDescriptor.OooO0O0(b.JSON_KEY_ADS, true);
        pluginGeneratedSerialDescriptor.OooO0O0("config", true);
        pluginGeneratedSerialDescriptor.OooO0O0("mraidFiles", true);
        pluginGeneratedSerialDescriptor.OooO0O0("incentivizedTextSettings", true);
        pluginGeneratedSerialDescriptor.OooO0O0("assetsFullyDownloaded", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7487Wja3o2vx62() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(new C8643DxDJysLV5r(C7440OooO0Oo.INSTANCE));
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(C7479Ooooo0o.INSTANCE);
        C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(ConcurrentHashMap.class);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, Oooo00O2, new HISPj7KHQ7(Wja3o2vx62, new KSerializer[]{o00o0o, o00o0o}), new Oooo0(o00o0o, o00o0o), C8706cWbN6pumKk.HISPj7KHQ7};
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
    public C7449OooOo0 deserialize(@NotNull Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder2.Wja3o2vx62(descriptor2);
        Object obj = null;
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        while (z2) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            if (OooO0Oo == -1) {
                z2 = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx62.OooO00o(descriptor2, 0, new C8643DxDJysLV5r(C7440OooO0Oo.INSTANCE), obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx62.OooO00o(descriptor2, 1, C7479Ooooo0o.INSTANCE, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                C8267cWbN6pumKk Wja3o2vx622 = C8256OooO0oO.Wja3o2vx62(ConcurrentHashMap.class);
                o00O0O o00o0o = o00O0O.HISPj7KHQ7;
                obj3 = Wja3o2vx62.OooOOO0(descriptor2, 2, new HISPj7KHQ7(Wja3o2vx622, new KSerializer[]{o00o0o, o00o0o}), obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                o00O0O o00o0o2 = o00O0O.HISPj7KHQ7;
                obj4 = Wja3o2vx62.OooOOO0(descriptor2, 3, new Oooo0(o00o0o2, o00o0o2), obj4);
                i |= 8;
            } else if (OooO0Oo == 4) {
                z = Wja3o2vx62.OooOOo(descriptor2, 4);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7449OooOo0(i, (List) obj, (o000000) obj2, (ConcurrentHashMap) obj3, (Map) obj4, z, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooOo0, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7449OooOo0.write$Self(oooOo0, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
