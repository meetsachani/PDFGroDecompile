package oOOO0O0O.oO00oOOo;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO00oO0.o0000OO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7522HISPj7KHQ7 implements OooOo {
    @NotNull
    public static final C7522HISPj7KHQ7 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7522HISPj7KHQ7 hISPj7KHQ7 = new C7522HISPj7KHQ7();
        INSTANCE = hISPj7KHQ7;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SessionData", hISPj7KHQ7, 7);
        pluginGeneratedSerialDescriptor.OooO0O0("103", false);
        pluginGeneratedSerialDescriptor.OooO0O0(StatisticData.ERROR_CODE_IO_ERROR, true);
        pluginGeneratedSerialDescriptor.OooO0O0(StatisticData.ERROR_CODE_NOT_FOUND, true);
        pluginGeneratedSerialDescriptor.OooO0O0("106", true);
        pluginGeneratedSerialDescriptor.OooO0O0("102", true);
        pluginGeneratedSerialDescriptor.OooO0O0("104", true);
        pluginGeneratedSerialDescriptor.OooO0O0("105", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7522HISPj7KHQ7() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        C8643DxDJysLV5r dxDJysLV5r = new C8643DxDJysLV5r(C7523R7N8DF4OVS.INSTANCE);
        C8643DxDJysLV5r dxDJysLV5r2 = new C8643DxDJysLV5r(o0000OO0.INSTANCE);
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        C8681Oooo0oO oooo0oO = C8681Oooo0oO.HISPj7KHQ7;
        return new KSerializer[]{oooo000, o00O0O.HISPj7KHQ7, oooo0oO, dxDJysLV5r, oooo0oO, oooo000, dxDJysLV5r2};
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
    public C7527eyd3OXAZgV deserialize(@NotNull Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder2.Wja3o2vx62(descriptor2);
        Object obj = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        String str = null;
        long j = 0;
        long j2 = 0;
        boolean z = true;
        Object obj2 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(descriptor2);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    i2 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 0);
                    i |= 1;
                    break;
                case 1:
                    str = Wja3o2vx62.OooO0OO(descriptor2, 1);
                    i |= 2;
                    break;
                case 2:
                    j = Wja3o2vx62.R7N8DF4OVS(descriptor2, 2);
                    i |= 4;
                    break;
                case 3:
                    obj = Wja3o2vx62.OooOOO0(descriptor2, 3, new C8643DxDJysLV5r(C7523R7N8DF4OVS.INSTANCE), obj);
                    i |= 8;
                    break;
                case 4:
                    j2 = Wja3o2vx62.R7N8DF4OVS(descriptor2, 4);
                    i |= 16;
                    break;
                case 5:
                    i3 = Wja3o2vx62.OyIbF7L6XB(descriptor2, 5);
                    i |= 32;
                    break;
                case 6:
                    obj2 = Wja3o2vx62.OooOOO0(descriptor2, 6, new C8643DxDJysLV5r(o0000OO0.INSTANCE), obj2);
                    i |= 64;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
        return new C7527eyd3OXAZgV(i, i2, str, j, (List) obj, j2, i3, (List) obj2, (C8698Oooooo) null);
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7527eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7527eyd3OXAZgV.write$Self(eyd3oxazgv, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
