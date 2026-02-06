package oOOO0O0O.o0o00O0;

import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;

/* renamed from: oOOO0O0O.o0o00O0.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4770Wja3o2vx62 implements ValueEncoder {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4770Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void encode(Object obj, Object obj2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((ValueEncoderContext) obj2).add((String) obj);
                return;
            default:
                ((ValueEncoderContext) obj2).add(((Boolean) obj).booleanValue());
                return;
        }
    }
}
