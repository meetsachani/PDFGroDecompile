package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4059DxDJysLV5r implements ObjectEncoder {
    private static final FieldDescriptor ANDROIDCLIENTINFO_DESCRIPTOR = FieldDescriptor.of("androidClientInfo");
    private static final FieldDescriptor CLIENTTYPE_DESCRIPTOR = FieldDescriptor.of("clientType");
    public static final C4059DxDJysLV5r HISPj7KHQ7 = new Object();

    public final void encode(Object obj, Object obj2) {
        C4078OooOoO0 oooOoO0 = (C4078OooOoO0) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(CLIENTTYPE_DESCRIPTOR, (Object) oooOoO0.Wja3o2vx62());
        objectEncoderContext.add(ANDROIDCLIENTINFO_DESCRIPTOR, (Object) oooOoO0.HISPj7KHQ7());
    }
}
