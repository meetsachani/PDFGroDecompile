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
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;

public final class Wja3o2vx62 implements OooOo {
    public static final Wja3o2vx62 HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, java.lang.Object, com.moloco.sdk.internal.ilrd.Wja3o2vx62] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ilrd.IlrdActiveSession.ImpressionCounts", obj, 6);
        pluginGeneratedSerialDescriptor.OooO0O0("lastEventReceivedTs", false);
        pluginGeneratedSerialDescriptor.OooO0O0("banner", false);
        pluginGeneratedSerialDescriptor.OooO0O0("mrec", false);
        pluginGeneratedSerialDescriptor.OooO0O0("native", false);
        pluginGeneratedSerialDescriptor.OooO0O0("interstitial", false);
        pluginGeneratedSerialDescriptor.OooO0O0("rewarded", false);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{C8681Oooo0oO.HISPj7KHQ7, oooo000, oooo000, oooo000, oooo000, oooo000};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        long j = 0;
        boolean z = true;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            switch (OooO0Oo) {
                case -1:
                    z = false;
                    break;
                case 0:
                    j = Wja3o2vx622.R7N8DF4OVS(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    i2 = Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    i3 = Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    i4 = Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    i5 = Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    i6 = Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 5);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new eyd3OXAZgV(i, j, i2, i3, i4, i5, i6);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOo0O(pluginGeneratedSerialDescriptor, 0, eyd3oxazgv.HISPj7KHQ7);
        Wja3o2vx622.OooOOO0(1, eyd3oxazgv.Wja3o2vx62, pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOO0(2, eyd3oxazgv.eyd3OXAZgV, pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOO0(3, eyd3oxazgv.DxDJysLV5r, pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOO0(4, eyd3oxazgv.BsUTWEAMAI, pluginGeneratedSerialDescriptor);
        Wja3o2vx622.OooOOO0(5, eyd3oxazgv.R7N8DF4OVS, pluginGeneratedSerialDescriptor);
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
