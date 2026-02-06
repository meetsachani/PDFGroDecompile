package com.moloco.sdk.internal.ortb.model;

import android.graphics.Color;
import kotlin.NotImplementedError;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8695OooooO0;

/* renamed from: com.moloco.sdk.internal.ortb.model.OooO0Oo  reason: case insensitive filesystem */
public final class C6866OooO0Oo implements KSerializer {
    public static final C6866OooO0Oo HISPj7KHQ7 = new Object();
    public static final C8695OooooO0 Wja3o2vx62 = Wja3o2vx62.HISPj7KHQ7("Color");

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return new OooOO0O(C6676OooO0o.OooOoO0(Color.parseColor(decoder.OooOOOO())));
    }

    public final SerialDescriptor getDescriptor() {
        return Wja3o2vx62;
    }

    public final void serialize(Encoder encoder, Object obj) {
        ((OooOO0O) obj).OooO0oo();
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        throw new NotImplementedError("Color encoding is not supported");
    }
}
