package com.moloco.sdk.internal.ortb.model;

import android.graphics.Color;
import com.facebook.internal.AnalyticsEvents;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.C8711o0ooOO0;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooO0o0  reason: case insensitive filesystem */
public final class C6867OooO0o0 implements OooOo {
    public static final C6867OooO0o0 HISPj7KHQ7;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.OooO0o0, oOOO0O0O.oO0ooO00.OooOo, java.lang.Object] */
    static {
        ? obj = new Object();
        HISPj7KHQ7 = obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.CountDownTimer", obj, 8);
        pluginGeneratedSerialDescriptor.OooO0O0("custom_timer_desc", true);
        pluginGeneratedSerialDescriptor.OooO0O0("is_default_timer", true);
        pluginGeneratedSerialDescriptor.OooO0O0("control_size", true);
        pluginGeneratedSerialDescriptor.OooO0O0("padding", true);
        pluginGeneratedSerialDescriptor.OooO0O0(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, true);
        pluginGeneratedSerialDescriptor.OooO0O0("vertical_alignment", true);
        pluginGeneratedSerialDescriptor.OooO0O0("foreground_color", true);
        pluginGeneratedSerialDescriptor.OooO0O0("background_color", true);
        Wja3o2vx62 = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(o00O0O.HISPj7KHQ7);
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(Oooo000.HISPj7KHQ7);
        C6866OooO0Oo oooO0Oo = C6866OooO0Oo.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, C8706cWbN6pumKk.HISPj7KHQ7, C8711o0ooOO0.HISPj7KHQ7, Oooo00O2, OooOO0O.HISPj7KHQ7, C6883OooOooO.HISPj7KHQ7, oooO0Oo, oooO0Oo};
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
        Object obj7 = null;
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
                    z2 = Wja3o2vx622.OooOOo(pluginGeneratedSerialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    obj2 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 2, C8711o0ooOO0.HISPj7KHQ7, obj2);
                    i |= 4;
                    break;
                case 3:
                    obj3 = Wja3o2vx622.OooO00o(pluginGeneratedSerialDescriptor, 3, Oooo000.HISPj7KHQ7, obj3);
                    i |= 8;
                    break;
                case 4:
                    obj4 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 4, OooOO0O.HISPj7KHQ7, obj4);
                    i |= 16;
                    break;
                case 5:
                    obj5 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 5, C6883OooOooO.HISPj7KHQ7, obj5);
                    i |= 32;
                    break;
                case 6:
                    obj6 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 6, C6866OooO0Oo.HISPj7KHQ7, obj6);
                    i |= 64;
                    break;
                case 7:
                    obj7 = Wja3o2vx622.OooOOO0(pluginGeneratedSerialDescriptor, 7, C6866OooO0Oo.HISPj7KHQ7, obj7);
                    i |= 128;
                    break;
                default:
                    throw new UnknownFieldException(OooO0Oo);
            }
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
        return new OooO0o(i, (String) obj, z2, (C8207OooO0oO) obj2, (Integer) obj3, (l) obj4, (v) obj5, (OooOO0O) obj6, (OooOO0O) obj7);
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        OooO0o oooO0o = (OooO0o) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooO0o, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = Wja3o2vx62;
        C8535Wja3o2vx62 Wja3o2vx622 = encoder.Wja3o2vx62(pluginGeneratedSerialDescriptor);
        boolean OooO0o = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        String str = oooO0o.HISPj7KHQ7;
        if (OooO0o || str != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 0, o00O0O.HISPj7KHQ7, str);
        }
        boolean OooO0o2 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        boolean z = oooO0o.Wja3o2vx62;
        if (OooO0o2 || !z) {
            Wja3o2vx622.OooOOOo(pluginGeneratedSerialDescriptor, 1, z);
        }
        boolean OooO0o3 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        int i = oooO0o.eyd3OXAZgV;
        if (OooO0o3 || i != 30) {
            Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 2, C8711o0ooOO0.HISPj7KHQ7, new C8207OooO0oO(i));
        }
        boolean OooO0o4 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        Integer num = oooO0o.DxDJysLV5r;
        if (OooO0o4 || num != null) {
            Wja3o2vx622.OyIbF7L6XB(pluginGeneratedSerialDescriptor, 3, Oooo000.HISPj7KHQ7, num);
        }
        boolean OooO0o5 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        l lVar = oooO0o.BsUTWEAMAI;
        if (OooO0o5 || lVar != l.Right) {
            Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 4, OooOO0O.HISPj7KHQ7, lVar);
        }
        boolean OooO0o6 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        v vVar = oooO0o.R7N8DF4OVS;
        if (OooO0o6 || vVar != v.Top) {
            Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 5, C6883OooOooO.HISPj7KHQ7, vVar);
        }
        boolean OooO0o7 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        long j = oooO0o.cWbN6pumKk;
        if (OooO0o7 || !OooOO0O.OooO00o(j, C6676OooO0o.OooOoO0(Color.parseColor("#FF4285f4")))) {
            Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 6, C6866OooO0Oo.HISPj7KHQ7, new OooOO0O(j));
        }
        boolean OooO0o8 = Wja3o2vx622.OooO0o(pluginGeneratedSerialDescriptor);
        long j2 = oooO0o.SJowARcXwM;
        if (OooO0o8 || !OooOO0O.OooO00o(j2, C6676OooO0o.OooOoO0(Color.parseColor("#FFFFFFFF")))) {
            Wja3o2vx622.cWbN6pumKk(pluginGeneratedSerialDescriptor, 7, C6866OooO0Oo.HISPj7KHQ7, new OooOO0O(j2));
        }
        Wja3o2vx622.eyd3OXAZgV(pluginGeneratedSerialDescriptor);
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
