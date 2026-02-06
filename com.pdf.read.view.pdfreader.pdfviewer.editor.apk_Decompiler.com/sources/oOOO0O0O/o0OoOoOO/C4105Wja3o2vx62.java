package oOOO0O0O.o0OOOoOo;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOooO.C4115DxDJysLV5r;

/* renamed from: oOOO0O0O.o0OOOoOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4105Wja3o2vx62 implements ObjectEncoder {
    public static final C4105Wja3o2vx62 HISPj7KHQ7 = new Object();
    private static final FieldDescriptor STORAGEMETRICS_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(1, FieldDescriptor.builder("storageMetrics"));

    public final void encode(Object obj, Object obj2) {
        ((ObjectEncoderContext) obj2).add(STORAGEMETRICS_DESCRIPTOR, (Object) ((C4115DxDJysLV5r) obj).HISPj7KHQ7());
    }
}
