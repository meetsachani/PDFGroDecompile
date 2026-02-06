package com.moloco.sdk.internal.ortb.model;

import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import oOOO0O0O.oO0ooO00.o00O0O;

public final class OooO0O0 implements OooOo {
    public static final OooO0O0 HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.OooO0O0, oOOO0O0O.oO0ooO00.OooOo, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.CTA", obj, 7);
        pluginGeneratedSerialDescriptor.OooO0O0("text", false);
        pluginGeneratedSerialDescriptor.OooO0O0(CampaignEx.JSON_KEY_IMAGE_URL, true);
        pluginGeneratedSerialDescriptor.OooO0O0("padding", false);
        pluginGeneratedSerialDescriptor.OooO0O0(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
        pluginGeneratedSerialDescriptor.OooO0O0("vertical_alignment", false);
        pluginGeneratedSerialDescriptor.OooO0O0("foreground_color", false);
        pluginGeneratedSerialDescriptor.OooO0O0("background_color", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(o00o0o);
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        return new KSerializer[]{o00o0o, Oooo00O, C8711o0ooOO0.HISPj7KHQ7, OooOO0O.HISPj7KHQ7, C6883OooOooO.HISPj7KHQ7, oooO0Oo, C8259OooOO0O.Oooo00O(oooO0Oo)};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        String str = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = Wja3o2vx622.OooO0OO(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    obj = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 1, o00O0O.HISPj7KHQ7, obj);
                    i |= 2;
                    break;
                case 2:
                    obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 2, C8711o0ooOO0.HISPj7KHQ7, obj2);
                    i |= 4;
                    break;
                case 3:
                    obj3 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 3, OooOO0O.HISPj7KHQ7, obj3);
                    i |= 8;
                    break;
                case 4:
                    obj4 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 4, C6883OooOooO.HISPj7KHQ7, obj4);
                    i |= 16;
                    break;
                case 5:
                    obj5 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 5, C6866OooO0Oo.HISPj7KHQ7, obj5);
                    i |= 32;
                    break;
                case 6:
                    obj6 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 6, C6866OooO0Oo.HISPj7KHQ7, obj6);
                    i |= 64;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new OooO0OO(i, str, (String) obj, (C8207OooO0oO) obj2, (l) obj3, (v) obj4, (OooOO0O) obj5, (OooOO0O) obj6);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        OooO0OO oooO0OO = (OooO0OO) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooO0OO, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOo0(pluginGeneratedSerialDescriptor, 0, oooO0OO.HISPj7KHQ7);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str = oooO0OO.Wja3o2vx62;
        if (OooO0o || str != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 1, o00O0O.HISPj7KHQ7, str);
        }
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 2, C8711o0ooOO0.HISPj7KHQ7, new C8207OooO0oO(oooO0OO.eyd3OXAZgV));
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 3, OooOO0O.HISPj7KHQ7, oooO0OO.DxDJysLV5r);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 4, C6883OooOooO.HISPj7KHQ7, oooO0OO.BsUTWEAMAI);
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 5, oooO0Oo, new OooOO0O(oooO0OO.R7N8DF4OVS));
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooOO0O oooOO0O = oooO0OO.cWbN6pumKk;
        if (OooO0o2 || oooOO0O != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 6, oooO0Oo, oooOO0O);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
