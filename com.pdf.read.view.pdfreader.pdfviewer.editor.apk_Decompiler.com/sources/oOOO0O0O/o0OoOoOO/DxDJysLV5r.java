package oOOO0O0O.o0OOOoOo;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOooO.C4122SJowARcXwM;

public final class DxDJysLV5r implements ObjectEncoder {
    public static final DxDJysLV5r HISPj7KHQ7 = new Object();
    private static final FieldDescriptor LOGEVENTDROPPED_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(2, FieldDescriptor.builder("logEventDropped"));
    private static final FieldDescriptor LOGSOURCE_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(1, FieldDescriptor.builder("logSource"));

    public final void encode(Object obj, Object obj2) {
        C4122SJowARcXwM sJowARcXwM = (C4122SJowARcXwM) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(LOGSOURCE_DESCRIPTOR, (Object) sJowARcXwM.Wja3o2vx62());
        objectEncoderContext.add(LOGEVENTDROPPED_DESCRIPTOR, (Object) sJowARcXwM.HISPj7KHQ7());
    }
}
