package com.moloco.sdk.internal.ortb.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.OooOo;

public final class OooOO0O implements OooOo {
    public static final OooOO0O HISPj7KHQ7 = new Object();
    public static final /* synthetic */ HISPj7KHQ7 Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.OooOO0O, java.lang.Object] */
    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7("com.moloco.sdk.internal.ortb.model.HorizontalAlignment", 5);
        hISPj7KHQ7.OooO0O0("start", false);
        hISPj7KHQ7.OooO0O0(TtmlNode.CENTER, false);
        hISPj7KHQ7.OooO0O0(TtmlNode.END, false);
        hISPj7KHQ7.OooO0O0("left", false);
        hISPj7KHQ7.OooO0O0(TtmlNode.RIGHT, false);
        Wja3o2vx62 = hISPj7KHQ7;
    }

    public final KSerializer[] childSerializers() {
        return new KSerializer[0];
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return l.values()[decoder.BsUTWEAMAI(Wja3o2vx62)];
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(lVar, "value");
        encoder.OooO0O0(Wja3o2vx62, lVar.ordinal());
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
