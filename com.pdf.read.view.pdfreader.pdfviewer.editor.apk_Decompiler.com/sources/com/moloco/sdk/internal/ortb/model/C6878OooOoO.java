package com.moloco.sdk.internal.ortb.model;

import com.facebook.internal.AnalyticsEvents;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8711o0ooOO0;
import oOOO0O0O.oO0ooO00.OooOo;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooOoO  reason: case insensitive filesystem */
public final class C6878OooOoO implements OooOo {
    public static final C6878OooOoO HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.OooOoO, oOOO0O0O.oO0ooO00.OooOo, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.SkipClose", obj, 7);
        pluginGeneratedSerialDescriptor.OooO0O0("delay_seconds", false);
        pluginGeneratedSerialDescriptor.OooO0O0("padding", false);
        pluginGeneratedSerialDescriptor.OooO0O0("control_size", false);
        pluginGeneratedSerialDescriptor.OooO0O0(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
        pluginGeneratedSerialDescriptor.OooO0O0("vertical_alignment", false);
        pluginGeneratedSerialDescriptor.OooO0O0("foreground_color", false);
        pluginGeneratedSerialDescriptor.OooO0O0("background_color", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(oooO0Oo);
        C8711o0ooOO0 o0oooo0 = C8711o0ooOO0.HISPj7KHQ7;
        return new KSerializer[]{o0oooo0, o0oooo0, o0oooo0, OooOO0O.HISPj7KHQ7, C6883OooOooO.HISPj7KHQ7, oooO0Oo, Oooo00O};
    }

    public final Object deserialize(Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder2.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        Object obj7 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 0, C8711o0ooOO0.HISPj7KHQ7, obj);
                    i |= 1;
                    break;
                case 1:
                    obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 1, C8711o0ooOO0.HISPj7KHQ7, obj2);
                    i |= 2;
                    break;
                case 2:
                    obj3 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 2, C8711o0ooOO0.HISPj7KHQ7, obj3);
                    i |= 4;
                    break;
                case 3:
                    obj4 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 3, OooOO0O.HISPj7KHQ7, obj4);
                    i |= 8;
                    break;
                case 4:
                    obj5 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 4, C6883OooOooO.HISPj7KHQ7, obj5);
                    i |= 16;
                    break;
                case 5:
                    obj6 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 5, C6866OooO0Oo.HISPj7KHQ7, obj6);
                    i |= 32;
                    break;
                case 6:
                    obj7 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 6, C6866OooO0Oo.HISPj7KHQ7, obj7);
                    i |= 64;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new C6880OooOoOO(i, (C8207OooO0oO) obj, (C8207OooO0oO) obj2, (C8207OooO0oO) obj3, (l) obj4, (v) obj5, (OooOO0O) obj6, (OooOO0O) obj7);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C6880OooOoOO oooOoOO = (C6880OooOoOO) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooOoOO, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        C8711o0ooOO0 o0oooo0 = C8711o0ooOO0.HISPj7KHQ7;
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 0, o0oooo0, new C8207OooO0oO(oooOoOO.HISPj7KHQ7));
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 1, o0oooo0, new C8207OooO0oO(oooOoOO.Wja3o2vx62));
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 2, o0oooo0, new C8207OooO0oO(oooOoOO.eyd3OXAZgV));
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 3, OooOO0O.HISPj7KHQ7, oooOoOO.DxDJysLV5r);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 4, C6883OooOooO.HISPj7KHQ7, oooOoOO.BsUTWEAMAI);
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 5, oooO0Oo, new OooOO0O(oooOoOO.R7N8DF4OVS));
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooOO0O oooOO0O = oooOoOO.cWbN6pumKk;
        if (OooO0o || oooOO0O != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 6, oooO0Oo, oooOO0O);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
