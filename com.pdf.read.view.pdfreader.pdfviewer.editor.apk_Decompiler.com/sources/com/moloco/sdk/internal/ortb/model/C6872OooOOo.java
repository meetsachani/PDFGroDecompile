package com.moloco.sdk.internal.ortb.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooOOo  reason: case insensitive filesystem */
public final class C6872OooOOo implements OooOo {
    public static final C6872OooOOo HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.OooOOo, oOOO0O0O.oO0ooO00.OooOo, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Player", obj, 10);
        pluginGeneratedSerialDescriptor.OooO0O0("skip", true);
        pluginGeneratedSerialDescriptor.OooO0O0("close", false);
        pluginGeneratedSerialDescriptor.OooO0O0("progress_bar", true);
        pluginGeneratedSerialDescriptor.OooO0O0(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
        pluginGeneratedSerialDescriptor.OooO0O0("cta", true);
        pluginGeneratedSerialDescriptor.OooO0O0("is_all_area_clickable", false);
        pluginGeneratedSerialDescriptor.OooO0O0("auto_store", true);
        pluginGeneratedSerialDescriptor.OooO0O0("vast_privacy_icon", true);
        pluginGeneratedSerialDescriptor.OooO0O0("dec", true);
        pluginGeneratedSerialDescriptor.OooO0O0("countdown_timer", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        C6878OooOoO oooOoO = C6878OooOoO.HISPj7KHQ7;
        return new KSerializer[]{C8259OooOO0O.Oooo00O(oooOoO), oooOoO, C8259OooOO0O.Oooo00O(OooOo00.HISPj7KHQ7), C6871OooOOOo.HISPj7KHQ7, C8259OooOO0O.Oooo00O(OooO0O0.HISPj7KHQ7), C8706cWbN6pumKk.HISPj7KHQ7, C8259OooOO0O.Oooo00O(HISPj7KHQ7.HISPj7KHQ7), C8259OooOO0O.Oooo00O(C6882OooOoo0.HISPj7KHQ7), C8259OooOO0O.Oooo00O(C6868OooO0oO.HISPj7KHQ7), C8259OooOO0O.Oooo00O(C6867OooO0o0.HISPj7KHQ7)};
    }

    public final Object deserialize(Decoder decoder) {
        Decoder decoder2 = decoder;
        C8255OooO0o0.OooOOO0(decoder2, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder2.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        Object obj7 = null;
        Object obj8 = null;
        Object obj9 = null;
        int i = 0;
        boolean z2 = false;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 0, C6878OooOoO.HISPj7KHQ7, obj);
                    i |= 1;
                    break;
                case 1:
                    obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 1, C6878OooOoO.HISPj7KHQ7, obj2);
                    i |= 2;
                    break;
                case 2:
                    obj3 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 2, OooOo00.HISPj7KHQ7, obj3);
                    i |= 4;
                    break;
                case 3:
                    obj4 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 3, C6871OooOOOo.HISPj7KHQ7, obj4);
                    i |= 8;
                    break;
                case 4:
                    obj5 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 4, OooO0O0.HISPj7KHQ7, obj5);
                    i |= 16;
                    break;
                case 5:
                    z2 = Wja3o2vx622.OooOOo(pluginGeneratedSerialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    obj6 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 6, HISPj7KHQ7.HISPj7KHQ7, obj6);
                    i |= 64;
                    break;
                case 7:
                    obj7 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 7, C6882OooOoo0.HISPj7KHQ7, obj7);
                    i |= 128;
                    break;
                case 8:
                    obj8 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 8, C6868OooO0oO.HISPj7KHQ7, obj8);
                    i |= 256;
                    break;
                case 9:
                    obj9 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 9, C6867OooO0o0.HISPj7KHQ7, obj9);
                    i |= 512;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new C6874OooOOoo(i, (C6880OooOoOO) obj, (C6880OooOoOO) obj2, (C6875OooOo0) obj3, (C6873OooOOo0) obj4, (OooO0OO) obj5, z2, (Wja3o2vx62) obj6, (C6881OooOoo) obj7, (C6869OooO0oo) obj8, (OooO0o) obj9);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C6874OooOOoo oooOOoo = (C6874OooOOoo) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooOOoo, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C6880OooOoOO oooOoOO = oooOOoo.HISPj7KHQ7;
        if (OooO0o || oooOoOO != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 0, C6878OooOoO.HISPj7KHQ7, oooOoOO);
        }
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 1, C6878OooOoO.HISPj7KHQ7, oooOOoo.Wja3o2vx62);
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C6875OooOo0 oooOo0 = oooOOoo.eyd3OXAZgV;
        if (OooO0o2 || oooOo0 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 2, OooOo00.HISPj7KHQ7, oooOo0);
        }
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 3, C6871OooOOOo.HISPj7KHQ7, oooOOoo.DxDJysLV5r);
        boolean OooO0o3 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooO0OO oooO0OO = oooOOoo.BsUTWEAMAI;
        if (OooO0o3 || oooO0OO != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 4, OooO0O0.HISPj7KHQ7, oooO0OO);
        }
        Wja3o2vx622.OooOOOo(pluginGeneratedSerialDescriptor, 5, oooOOoo.R7N8DF4OVS);
        boolean OooO0o4 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        Wja3o2vx62 wja3o2vx62 = oooOOoo.cWbN6pumKk;
        if (OooO0o4 || wja3o2vx62 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 6, HISPj7KHQ7.HISPj7KHQ7, wja3o2vx62);
        }
        boolean OooO0o5 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C6881OooOoo oooOoo = oooOOoo.SJowARcXwM;
        if (OooO0o5 || oooOoo != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 7, C6882OooOoo0.HISPj7KHQ7, oooOoo);
        }
        boolean OooO0o6 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C6869OooO0oo oooO0oo = oooOOoo.OyIbF7L6XB;
        if (OooO0o6 || oooO0oo != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 8, C6868OooO0oO.HISPj7KHQ7, oooO0oo);
        }
        boolean OooO0o7 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooO0o oooO0o = oooOOoo.OooO00o;
        if (OooO0o7 || oooO0o != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 9, C6867OooO0o0.HISPj7KHQ7, oooO0o);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
