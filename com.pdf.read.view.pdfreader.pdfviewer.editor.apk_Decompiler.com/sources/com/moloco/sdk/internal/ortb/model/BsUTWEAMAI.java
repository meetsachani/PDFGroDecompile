package com.moloco.sdk.internal.ortb.model;

import com.ironsource.m5;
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
import oOOO0O0O.oO0ooO00.C8666OooOo0o;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;

public final class BsUTWEAMAI implements OooOo {
    public static final BsUTWEAMAI HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, java.lang.Object, com.moloco.sdk.internal.ortb.model.BsUTWEAMAI] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Bid", obj, 4);
        pluginGeneratedSerialDescriptor.OooO0O0("adm", false);
        pluginGeneratedSerialDescriptor.OooO0O0("price", false);
        pluginGeneratedSerialDescriptor.OooO0O0(m5.y, true);
        pluginGeneratedSerialDescriptor.OooO0O0("ext", false);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new KSerializer[]{o00o0o, C8666OooOo0o.HISPj7KHQ7, C8259OooOO0O.Oooo00O(o00o0o), cWbN6pumKk.HISPj7KHQ7};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        String str = null;
        int i = 0;
        float f = 0.0f;
        Object obj2 = null;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                str = Wja3o2vx622.OooO0OO(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (OooO0Oo == 1) {
                f = Wja3o2vx622.OooO(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 2, o00O0O.HISPj7KHQ7, obj);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 3, cWbN6pumKk.HISPj7KHQ7, obj2);
                i |= 8;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new R7N8DF4OVS(i, str, f, (String) obj, (SJowARcXwM) obj2);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOo0(pluginGeneratedSerialDescriptor, 0, r7n8df4ovs.HISPj7KHQ7);
        Wja3o2vx622.OooOO0o(pluginGeneratedSerialDescriptor, 1, r7n8df4ovs.Wja3o2vx62);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str = r7n8df4ovs.eyd3OXAZgV;
        if (OooO0o || str != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 2, o00O0O.HISPj7KHQ7, str);
        }
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 3, cWbN6pumKk.HISPj7KHQ7, r7n8df4ovs.DxDJysLV5r);
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
