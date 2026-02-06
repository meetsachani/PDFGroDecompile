package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4058BsUTWEAMAI implements ObjectEncoder {
    public static final C4058BsUTWEAMAI HISPj7KHQ7 = new Object();
    private static final FieldDescriptor PRIVACYCONTEXT_DESCRIPTOR = FieldDescriptor.of("privacyContext");
    private static final FieldDescriptor PRODUCTIDORIGIN_DESCRIPTOR = FieldDescriptor.of("productIdOrigin");

    public final void encode(Object obj, Object obj2) {
        C4077OooOoO oooOoO = (C4077OooOoO) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(PRIVACYCONTEXT_DESCRIPTOR, (Object) oooOoO.HISPj7KHQ7());
        objectEncoderContext.add(PRODUCTIDORIGIN_DESCRIPTOR, (Object) oooOoO.Wja3o2vx62());
    }
}
