package com.moloco.sdk.internal.ilrd;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;

public final class DxDJysLV5r implements OooOo {
    public static final DxDJysLV5r HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, com.moloco.sdk.internal.ilrd.DxDJysLV5r, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ilrd.IlrdActiveSession.SessionData", obj, 4);
        pluginGeneratedSerialDescriptor.OooO0O0("sessionId", false);
        pluginGeneratedSerialDescriptor.OooO0O0("impressionCounts", false);
        pluginGeneratedSerialDescriptor.OooO0O0("isExpired", false);
        pluginGeneratedSerialDescriptor.OooO0O0("sessionStartTs", false);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o00O0O.HISPj7KHQ7, Wja3o2vx62.HISPj7KHQ7, C8706cWbN6pumKk.HISPj7KHQ7, C8681Oooo0oO.HISPj7KHQ7};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        String str = null;
        int i = 0;
        boolean z = false;
        long j = 0;
        boolean z2 = true;
        while (z2) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            if (OooO0Oo == -1) {
                z2 = false;
            } else if (OooO0Oo == 0) {
                str = Wja3o2vx622.OooO0OO(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 1, Wja3o2vx62.HISPj7KHQ7, obj);
                i |= 2;
            } else if (OooO0Oo == 2) {
                z = Wja3o2vx622.OooOOo(pluginGeneratedSerialDescriptor, 2);
                i |= 4;
            } else if (OooO0Oo == 3) {
                j = Wja3o2vx622.R7N8DF4OVS(pluginGeneratedSerialDescriptor, 3);
                i |= 8;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new BsUTWEAMAI(i, str, (eyd3OXAZgV) obj, z, j);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOo0(pluginGeneratedSerialDescriptor, 0, bsUTWEAMAI.HISPj7KHQ7);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 1, Wja3o2vx62.HISPj7KHQ7, bsUTWEAMAI.Wja3o2vx62);
        Wja3o2vx622.OooOOOo(pluginGeneratedSerialDescriptor, 2, bsUTWEAMAI.eyd3OXAZgV);
        Wja3o2vx622.OooOo0O(pluginGeneratedSerialDescriptor, 3, bsUTWEAMAI.DxDJysLV5r);
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
