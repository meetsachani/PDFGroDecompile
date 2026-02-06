package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4089cWbN6pumKk implements ObjectEncoder {
    public static final C4089cWbN6pumKk HISPj7KHQ7 = new Object();
    private static final FieldDescriptor ORIGINASSOCIATEDPRODUCTID_DESCRIPTOR = FieldDescriptor.of("originAssociatedProductId");

    public final void encode(Object obj, Object obj2) {
        ((ObjectEncoderContext) obj2).add(ORIGINASSOCIATEDPRODUCTID_DESCRIPTOR, (Object) ((C4081OooOoo0) obj).HISPj7KHQ7());
    }
}
