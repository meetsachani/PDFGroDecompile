package oOOO0O0O.o0OOOoOo;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOooO.C4119OooO0OO;

public final class cWbN6pumKk implements ObjectEncoder {
    private static final FieldDescriptor ENDMS_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(2, FieldDescriptor.builder("endMs"));
    public static final cWbN6pumKk HISPj7KHQ7 = new Object();
    private static final FieldDescriptor STARTMS_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(1, FieldDescriptor.builder("startMs"));

    public final void encode(Object obj, Object obj2) {
        C4119OooO0OO oooO0OO = (C4119OooO0OO) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(STARTMS_DESCRIPTOR, oooO0OO.Wja3o2vx62());
        objectEncoderContext.add(ENDMS_DESCRIPTOR, oooO0OO.HISPj7KHQ7());
    }
}
