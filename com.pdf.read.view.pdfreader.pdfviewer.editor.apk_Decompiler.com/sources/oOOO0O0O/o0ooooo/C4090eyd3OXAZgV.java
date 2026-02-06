package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4090eyd3OXAZgV implements ObjectEncoder {
    public static final C4090eyd3OXAZgV HISPj7KHQ7 = new Object();
    private static final FieldDescriptor LOGREQUEST_DESCRIPTOR = FieldDescriptor.of("logRequest");

    public final void encode(Object obj, Object obj2) {
        ((ObjectEncoderContext) obj2).add(LOGREQUEST_DESCRIPTOR, (Object) ((OooOo) obj).HISPj7KHQ7());
    }
}
