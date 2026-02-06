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
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.C8711o0ooOO0;
import oOOO0O0O.oO0ooO00.OooOo;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooOOOo  reason: case insensitive filesystem */
public final class C6871OooOOOo implements OooOo {
    public static final C6871OooOOOo HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, com.moloco.sdk.internal.ortb.model.OooOOOo, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Mute", obj, 7);
        pluginGeneratedSerialDescriptor.OooO0O0(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
        pluginGeneratedSerialDescriptor.OooO0O0("padding", false);
        pluginGeneratedSerialDescriptor.OooO0O0(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
        pluginGeneratedSerialDescriptor.OooO0O0("vertical_alignment", false);
        pluginGeneratedSerialDescriptor.OooO0O0("foreground_color", false);
        pluginGeneratedSerialDescriptor.OooO0O0("control_size", true);
        pluginGeneratedSerialDescriptor.OooO0O0("background_color", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        C8711o0ooOO0 o0oooo0 = C8711o0ooOO0.HISPj7KHQ7;
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        return new KSerializer[]{C8706cWbN6pumKk.HISPj7KHQ7, o0oooo0, OooOO0O.HISPj7KHQ7, C6883OooOooO.HISPj7KHQ7, oooO0Oo, C8259OooOO0O.Oooo00O(o0oooo0), C8259OooOO0O.Oooo00O(oooO0Oo)};
    }

    public final Object deserialize(Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder2.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        Object obj2 = null;
        Object obj3 = null;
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
                    z2 = Wja3o2vx622.OooOOo(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    obj = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 1, C8711o0ooOO0.HISPj7KHQ7, obj);
                    i |= 2;
                    break;
                case 2:
                    obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 2, OooOO0O.HISPj7KHQ7, obj2);
                    i |= 4;
                    break;
                case 3:
                    obj3 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 3, C6883OooOooO.HISPj7KHQ7, obj3);
                    i |= 8;
                    break;
                case 4:
                    obj4 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 4, C6866OooO0Oo.HISPj7KHQ7, obj4);
                    i |= 16;
                    break;
                case 5:
                    obj5 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 5, C8711o0ooOO0.HISPj7KHQ7, obj5);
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
        return new C6873OooOOo0(i, z2, (C8207OooO0oO) obj, (l) obj2, (v) obj3, (OooOO0O) obj4, (C8207OooO0oO) obj5, (OooOO0O) obj6);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C6873OooOOo0 oooOOo0 = (C6873OooOOo0) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooOOo0, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOOo(pluginGeneratedSerialDescriptor, 0, oooOOo0.HISPj7KHQ7);
        C8711o0ooOO0 o0oooo0 = C8711o0ooOO0.HISPj7KHQ7;
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 1, o0oooo0, new C8207OooO0oO(oooOOo0.Wja3o2vx62));
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 2, OooOO0O.HISPj7KHQ7, oooOOo0.eyd3OXAZgV);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 3, C6883OooOooO.HISPj7KHQ7, oooOOo0.DxDJysLV5r);
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 4, oooO0Oo, new OooOO0O(oooOOo0.BsUTWEAMAI));
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C8207OooO0oO oooO0oO = oooOOo0.R7N8DF4OVS;
        if (OooO0o || oooO0oO != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 5, o0oooo0, oooO0oO);
        }
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooOO0O oooOO0O = oooOOo0.cWbN6pumKk;
        if (OooO0o2 || oooOO0O != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 6, oooO0Oo, oooOO0O);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
