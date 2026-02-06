package oOOO0O0O.oO0ooO00;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0ooO00.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8644HISPj7KHQ7 implements KSerializer {
    public final Object BsUTWEAMAI(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        Object HISPj7KHQ7 = HISPj7KHQ7();
        int Wja3o2vx62 = Wja3o2vx62(HISPj7KHQ7);
        C8534HISPj7KHQ7 Wja3o2vx622 = decoder.Wja3o2vx62(getDescriptor());
        while (true) {
            int OooO0Oo = Wja3o2vx622.OooO0Oo(getDescriptor());
            if (OooO0Oo != -1) {
                R7N8DF4OVS(Wja3o2vx622, OooO0Oo + Wja3o2vx62, HISPj7KHQ7, true);
            } else {
                Wja3o2vx622.eyd3OXAZgV(getDescriptor());
                return SJowARcXwM(HISPj7KHQ7);
            }
        }
    }

    public abstract int DxDJysLV5r(Object obj);

    public abstract Object HISPj7KHQ7();

    public abstract void R7N8DF4OVS(C8534HISPj7KHQ7 hISPj7KHQ7, int i, Object obj, boolean z);

    public abstract Object SJowARcXwM(Object obj);

    public abstract int Wja3o2vx62(Object obj);

    public abstract Object cWbN6pumKk(Object obj);

    public Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return BsUTWEAMAI(decoder);
    }

    public abstract Iterator eyd3OXAZgV(Object obj);
}
