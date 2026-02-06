package oOOO0O0O.oO0ooO00;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Ooooo0o  reason: case insensitive filesystem */
public abstract class C8694Ooooo0o extends C8655OooOO0O {
    @NotNull
    private final SerialDescriptor descriptor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8694Ooooo0o(KSerializer kSerializer) {
        super(kSerializer);
        C8255OooO0o0.OooOOO0(kSerializer, "primitiveSerializer");
        this.descriptor = new C8693Ooooo00(kSerializer.getDescriptor());
    }

    public final Object HISPj7KHQ7() {
        return (C8692OoooOoo) cWbN6pumKk(OooO00o());
    }

    public abstract Object OooO00o();

    public abstract void OooO0O0(C8535Wja3o2vx62 wja3o2vx62, Object obj, int i);

    public final void OyIbF7L6XB(int i, Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0((C8692OoooOoo) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    public final Object SJowARcXwM(Object obj) {
        C8692OoooOoo ooooOoo = (C8692OoooOoo) obj;
        C8255OooO0o0.OooOOO0(ooooOoo, "<this>");
        return ooooOoo.HISPj7KHQ7();
    }

    public final int Wja3o2vx62(Object obj) {
        C8692OoooOoo ooooOoo = (C8692OoooOoo) obj;
        C8255OooO0o0.OooOOO0(ooooOoo, "<this>");
        return ooooOoo.DxDJysLV5r();
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return BsUTWEAMAI(decoder);
    }

    public final Iterator eyd3OXAZgV(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        int DxDJysLV5r = DxDJysLV5r(obj);
        SerialDescriptor serialDescriptor = this.descriptor;
        C8535Wja3o2vx62 OooO00o = encoder.OooO00o(serialDescriptor, DxDJysLV5r);
        OooO0O0(OooO00o, obj, DxDJysLV5r);
        OooO00o.eyd3OXAZgV(serialDescriptor);
    }
}
