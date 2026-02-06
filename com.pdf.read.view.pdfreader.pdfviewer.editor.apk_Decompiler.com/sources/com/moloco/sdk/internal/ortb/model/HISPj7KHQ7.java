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
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;

public final class HISPj7KHQ7 implements OooOo {
    public static final HISPj7KHQ7 HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, java.lang.Object, com.moloco.sdk.internal.ortb.model.HISPj7KHQ7] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.AutoStore", obj, 3);
        pluginGeneratedSerialDescriptor.OooO0O0("enabled", false);
        pluginGeneratedSerialDescriptor.OooO0O0("on_skip", true);
        pluginGeneratedSerialDescriptor.OooO0O0("event_link", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(o00O0O.HISPj7KHQ7);
        C8706cWbN6pumKk cwbn6pumkk = C8706cWbN6pumKk.HISPj7KHQ7;
        return new KSerializer[]{cwbn6pumkk, cwbn6pumkk, Oooo00O};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                z2 = Wja3o2vx622.OooOOo(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (OooO0Oo == 1) {
                z3 = Wja3o2vx622.OooOOo(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 2, o00O0O.HISPj7KHQ7, obj);
                i |= 4;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new Wja3o2vx62((String) obj, i, z2, z3);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOOo(pluginGeneratedSerialDescriptor, 0, wja3o2vx62.HISPj7KHQ7);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        boolean z = wja3o2vx62.Wja3o2vx62;
        if (OooO0o || !z) {
            Wja3o2vx622.OooOOOo(pluginGeneratedSerialDescriptor, 1, z);
        }
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str = wja3o2vx62.eyd3OXAZgV;
        if (OooO0o2 || str != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 2, o00O0O.HISPj7KHQ7, str);
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
