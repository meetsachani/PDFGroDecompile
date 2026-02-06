package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C4087SJowARcXwM implements ObjectEncoder {
    public static final C4087SJowARcXwM HISPj7KHQ7 = new Object();
    private static final FieldDescriptor PREQUEST_DESCRIPTOR = FieldDescriptor.of("prequest");

    public final void encode(Object obj, Object obj2) {
        ((ObjectEncoderContext) obj2).add(PREQUEST_DESCRIPTOR, (Object) ((C4080OooOoo) obj).HISPj7KHQ7());
    }
}
