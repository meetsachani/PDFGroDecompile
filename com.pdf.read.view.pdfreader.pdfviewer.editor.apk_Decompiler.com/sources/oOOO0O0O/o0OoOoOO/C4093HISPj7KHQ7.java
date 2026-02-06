package oOOO0O0O.o0OOOoOo;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOooO.C4123Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OOOoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4093HISPj7KHQ7 implements ObjectEncoder {
    private static final FieldDescriptor APPNAMESPACE_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(4, FieldDescriptor.builder("appNamespace"));
    private static final FieldDescriptor GLOBALMETRICS_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(3, FieldDescriptor.builder("globalMetrics"));
    public static final C4093HISPj7KHQ7 HISPj7KHQ7 = new Object();
    private static final FieldDescriptor LOGSOURCEMETRICS_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(2, FieldDescriptor.builder("logSourceMetrics"));
    private static final FieldDescriptor WINDOW_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(1, FieldDescriptor.builder("window"));

    public final void encode(Object obj, Object obj2) {
        C4123Wja3o2vx62 wja3o2vx62 = (C4123Wja3o2vx62) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(WINDOW_DESCRIPTOR, (Object) wja3o2vx62.DxDJysLV5r());
        objectEncoderContext.add(LOGSOURCEMETRICS_DESCRIPTOR, (Object) wja3o2vx62.eyd3OXAZgV());
        objectEncoderContext.add(GLOBALMETRICS_DESCRIPTOR, (Object) wja3o2vx62.Wja3o2vx62());
        objectEncoderContext.add(APPNAMESPACE_DESCRIPTOR, (Object) wja3o2vx62.HISPj7KHQ7());
    }
}
