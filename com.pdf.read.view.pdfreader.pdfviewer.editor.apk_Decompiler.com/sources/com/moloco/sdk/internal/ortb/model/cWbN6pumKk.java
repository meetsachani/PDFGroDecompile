package com.moloco.sdk.internal.ortb.model;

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

public final class cWbN6pumKk implements OooOo {
    public static final cWbN6pumKk HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.cWbN6pumKk, oOOO0O0O.oO0ooO00.OooOo, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.BidExt", obj, 5);
        pluginGeneratedSerialDescriptor.OooO0O0("player", true);
        pluginGeneratedSerialDescriptor.OooO0O0("mtid", true);
        pluginGeneratedSerialDescriptor.OooO0O0("moloco_sdk_configs", true);
        pluginGeneratedSerialDescriptor.OooO0O0("moloco_sdk_events", true);
        pluginGeneratedSerialDescriptor.OooO0O0("moloco_sdk_click_metadata", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C8259OooOO0O.Oooo00O(C6872OooOOo.HISPj7KHQ7), C8259OooOO0O.Oooo00O(o00O0O.HISPj7KHQ7), C8259OooOO0O.Oooo00O(OooOOO.HISPj7KHQ7), C8259OooOO0O.Oooo00O(C6876OooOo0O.HISPj7KHQ7), C8259OooOO0O.Oooo00O(C6870OooOO0o.HISPj7KHQ7)};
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
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 0, C6872OooOOo.HISPj7KHQ7, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 1, o00O0O.HISPj7KHQ7, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 2, OooOOO.HISPj7KHQ7, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 3, C6876OooOo0O.HISPj7KHQ7, obj4);
                i |= 8;
            } else if (OooO0Oo == 4) {
                obj5 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 4, C6870OooOO0o.HISPj7KHQ7, obj5);
                i |= 16;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new SJowARcXwM(i, (C6874OooOOoo) obj, (String) obj2, (OooOOOO) obj3, (C6877OooOo0o) obj4, (OooOOO0) obj5);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C6874OooOOoo oooOOoo = sJowARcXwM.HISPj7KHQ7;
        if (OooO0o || oooOOoo != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 0, C6872OooOOo.HISPj7KHQ7, oooOOoo);
        }
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str = sJowARcXwM.Wja3o2vx62;
        if (OooO0o2 || str != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 1, o00O0O.HISPj7KHQ7, str);
        }
        boolean OooO0o3 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooOOOO oooOOOO = sJowARcXwM.eyd3OXAZgV;
        if (OooO0o3 || oooOOOO != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 2, OooOOO.HISPj7KHQ7, oooOOOO);
        }
        boolean OooO0o4 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        C6877OooOo0o oooOo0o = sJowARcXwM.DxDJysLV5r;
        if (OooO0o4 || oooOo0o != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 3, C6876OooOo0O.HISPj7KHQ7, oooOo0o);
        }
        boolean OooO0o5 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        OooOOO0 oooOOO0 = sJowARcXwM.BsUTWEAMAI;
        if (OooO0o5 || oooOOO0 != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 4, C6870OooOO0o.HISPj7KHQ7, oooOOO0);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
