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
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8711o0ooOO0;
import oOOO0O0O.oO0ooO00.OooOo;

public final class OooOo00 implements OooOo {
    public static final OooOo00 HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0ooO00.OooOo, com.moloco.sdk.internal.ortb.model.OooOo00, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.ProgressBar", obj, 4);
        pluginGeneratedSerialDescriptor.OooO0O0("padding", false);
        pluginGeneratedSerialDescriptor.OooO0O0(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
        pluginGeneratedSerialDescriptor.OooO0O0("vertical_alignment", false);
        pluginGeneratedSerialDescriptor.OooO0O0("foreground_color", false);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C8711o0ooOO0.HISPj7KHQ7, OooOO0O.HISPj7KHQ7, C6883OooOooO.HISPj7KHQ7, C6866OooO0Oo.HISPj7KHQ7};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        int i = 0;
        while (z) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(pluginGeneratedSerialDescriptor);
            if (OooO0Oo == -1) {
                z = false;
            } else if (OooO0Oo == 0) {
                obj = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 0, C8711o0ooOO0.HISPj7KHQ7, obj);
                i |= 1;
            } else if (OooO0Oo == 1) {
                obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 1, OooOO0O.HISPj7KHQ7, obj2);
                i |= 2;
            } else if (OooO0Oo == 2) {
                obj3 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 2, C6883OooOooO.HISPj7KHQ7, obj3);
                i |= 4;
            } else if (OooO0Oo == 3) {
                obj4 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 3, C6866OooO0Oo.HISPj7KHQ7, obj4);
                i |= 8;
            } else {
                throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new C6875OooOo0(i, (C8207OooO0oO) obj, (l) obj2, (v) obj3, (OooOO0O) obj4);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C6875OooOo0 oooOo0 = (C6875OooOo0) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooOo0, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 0, C8711o0ooOO0.HISPj7KHQ7, new C8207OooO0oO(oooOo0.HISPj7KHQ7));
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 1, OooOO0O.HISPj7KHQ7, oooOo0.Wja3o2vx62);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 2, C6883OooOooO.HISPj7KHQ7, oooOo0.eyd3OXAZgV);
        Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 3, C6866OooO0Oo.HISPj7KHQ7, new OooOO0O(oooOo0.DxDJysLV5r));
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
