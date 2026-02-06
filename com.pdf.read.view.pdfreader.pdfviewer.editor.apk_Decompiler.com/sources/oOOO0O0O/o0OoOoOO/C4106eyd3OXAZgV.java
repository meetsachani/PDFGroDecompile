package oOOO0O0O.o0OOOoOo;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOooO.C4121R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0OOOoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4106eyd3OXAZgV implements ObjectEncoder {
    private static final FieldDescriptor EVENTSDROPPEDCOUNT_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(1, FieldDescriptor.builder("eventsDroppedCount"));
    public static final C4106eyd3OXAZgV HISPj7KHQ7 = new Object();
    private static final FieldDescriptor REASON_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(3, FieldDescriptor.builder("reason"));

    public final void encode(Object obj, Object obj2) {
        C4121R7N8DF4OVS r7n8df4ovs = (C4121R7N8DF4OVS) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(EVENTSDROPPEDCOUNT_DESCRIPTOR, r7n8df4ovs.HISPj7KHQ7());
        objectEncoderContext.add(REASON_DESCRIPTOR, (Object) r7n8df4ovs.Wja3o2vx62());
    }
}
