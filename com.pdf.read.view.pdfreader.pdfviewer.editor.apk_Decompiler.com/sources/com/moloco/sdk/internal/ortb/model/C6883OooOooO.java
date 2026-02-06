package com.moloco.sdk.internal.ortb.model;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.OooOo;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooOooO  reason: case insensitive filesystem */
public final class C6883OooOooO implements OooOo {
    public static final C6883OooOooO HISPj7KHQ7 = new Object();
    public static final /* synthetic */ HISPj7KHQ7 Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.internal.ortb.model.OooOooO, java.lang.Object] */
    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7("com.moloco.sdk.internal.ortb.model.VerticalAlignment", 3);
        hISPj7KHQ7.OooO0O0(ViewHierarchyConstants.DIMENSION_TOP_KEY, false);
        hISPj7KHQ7.OooO0O0(TtmlNode.CENTER, false);
        hISPj7KHQ7.OooO0O0("bottom", false);
        Wja3o2vx62 = hISPj7KHQ7;
    }

    public final KSerializer[] childSerializers() {
        return new KSerializer[0];
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return v.values()[decoder.BsUTWEAMAI(Wja3o2vx62)];
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        v vVar = (v) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(vVar, "value");
        encoder.OooO0O0(Wja3o2vx62, vVar.ordinal());
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
