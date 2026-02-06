package com.moloco.sdk.internal.ortb.model;

import com.facebook.internal.NativeProtocol;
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
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooO0oO  reason: case insensitive filesystem */
public final class C6868OooO0oO implements OooOo {
    public static final C6868OooO0oO HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, com.moloco.sdk.internal.ortb.model.OooO0oO, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DEC", obj, 8);
        pluginGeneratedSerialDescriptor.OooO0O0("app_icon_url", true);
        pluginGeneratedSerialDescriptor.OooO0O0(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, true);
        pluginGeneratedSerialDescriptor.OooO0O0("imp_link", true);
        pluginGeneratedSerialDescriptor.OooO0O0("click_through", true);
        pluginGeneratedSerialDescriptor.OooO0O0("click_tracking", true);
        pluginGeneratedSerialDescriptor.OooO0O0("cta_text", true);
        pluginGeneratedSerialDescriptor.OooO0O0("skip_event", true);
        pluginGeneratedSerialDescriptor.OooO0O0("close", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(OooO.HISPj7KHQ7)};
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
        Object obj8 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 0, o00O0O.HISPj7KHQ7, obj);
                    i |= 1;
                    break;
                case 1:
                    obj2 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 1, o00O0O.HISPj7KHQ7, obj2);
                    i |= 2;
                    break;
                case 2:
                    obj3 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 2, o00O0O.HISPj7KHQ7, obj3);
                    i |= 4;
                    break;
                case 3:
                    obj4 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 3, o00O0O.HISPj7KHQ7, obj4);
                    i |= 8;
                    break;
                case 4:
                    obj5 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 4, o00O0O.HISPj7KHQ7, obj5);
                    i |= 16;
                    break;
                case 5:
                    obj6 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 5, o00O0O.HISPj7KHQ7, obj6);
                    i |= 32;
                    break;
                case 6:
                    obj7 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 6, o00O0O.HISPj7KHQ7, obj7);
                    i |= 64;
                    break;
                case 7:
                    obj8 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 7, OooO.HISPj7KHQ7, obj8);
                    i |= 128;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new C6869OooO0oo(i, (String) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (String) obj7, (OooOO0) obj8);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C6869OooO0oo oooO0oo = (C6869OooO0oo) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooO0oo, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str = oooO0oo.HISPj7KHQ7;
        if (OooO0o || str != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 0, o00O0O.HISPj7KHQ7, str);
        }
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str2 = oooO0oo.Wja3o2vx62;
        if (OooO0o2 || str2 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 1, o00O0O.HISPj7KHQ7, str2);
        }
        boolean OooO0o3 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str3 = oooO0oo.eyd3OXAZgV;
        if (OooO0o3 || str3 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 2, o00O0O.HISPj7KHQ7, str3);
        }
        boolean OooO0o4 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str4 = oooO0oo.DxDJysLV5r;
        if (OooO0o4 || str4 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 3, o00O0O.HISPj7KHQ7, str4);
        }
        boolean OooO0o5 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str5 = oooO0oo.BsUTWEAMAI;
        if (OooO0o5 || str5 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 4, o00O0O.HISPj7KHQ7, str5);
        }
        boolean OooO0o6 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str6 = oooO0oo.R7N8DF4OVS;
        if (OooO0o6 || str6 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 5, o00O0O.HISPj7KHQ7, str6);
        }
        boolean OooO0o7 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str7 = oooO0oo.cWbN6pumKk;
        if (OooO0o7 || str7 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 6, o00O0O.HISPj7KHQ7, str7);
        }
        boolean OooO0o8 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooOO0 oooOO0 = oooO0oo.SJowARcXwM;
        if (OooO0o8 || oooOO0 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 7, OooO.HISPj7KHQ7, oooOO0);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
