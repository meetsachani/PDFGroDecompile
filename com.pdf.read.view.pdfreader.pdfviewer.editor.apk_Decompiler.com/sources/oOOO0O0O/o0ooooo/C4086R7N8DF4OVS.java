package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4086R7N8DF4OVS implements ObjectEncoder {
    private static final FieldDescriptor CLEARBLOB_DESCRIPTOR = FieldDescriptor.of("clearBlob");
    private static final FieldDescriptor ENCRYPTEDBLOB_DESCRIPTOR = FieldDescriptor.of("encryptedBlob");
    public static final C4086R7N8DF4OVS HISPj7KHQ7 = new Object();

    public final void encode(Object obj, Object obj2) {
        C4079OooOoOO oooOoOO = (C4079OooOoOO) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(CLEARBLOB_DESCRIPTOR, (Object) oooOoOO.HISPj7KHQ7());
        objectEncoderContext.add(ENCRYPTEDBLOB_DESCRIPTOR, (Object) oooOoOO.Wja3o2vx62());
    }
}
