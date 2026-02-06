package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.OooO0O0  reason: case insensitive filesystem */
public final class C4062OooO0O0 implements ObjectEncoder {
    public static final C4062OooO0O0 HISPj7KHQ7 = new Object();
    private static final FieldDescriptor MOBILESUBTYPE_DESCRIPTOR = FieldDescriptor.of("mobileSubtype");
    private static final FieldDescriptor NETWORKTYPE_DESCRIPTOR = FieldDescriptor.of("networkType");

    public final void encode(Object obj, Object obj2) {
        C4084Oooo00O oooo00O = (C4084Oooo00O) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(NETWORKTYPE_DESCRIPTOR, (Object) oooo00O.Wja3o2vx62());
        objectEncoderContext.add(MOBILESUBTYPE_DESCRIPTOR, (Object) oooo00O.HISPj7KHQ7());
    }
}
