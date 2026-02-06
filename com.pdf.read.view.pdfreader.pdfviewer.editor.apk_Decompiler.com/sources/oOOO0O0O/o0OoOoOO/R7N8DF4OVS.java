package oOOO0O0O.o0OOOoOo;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOOooO.C4117OooO00o;

public final class R7N8DF4OVS implements ObjectEncoder {
    private static final FieldDescriptor CURRENTCACHESIZEBYTES_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(1, FieldDescriptor.builder("currentCacheSizeBytes"));
    public static final R7N8DF4OVS HISPj7KHQ7 = new Object();
    private static final FieldDescriptor MAXCACHESIZEBYTES_DESCRIPTOR = C3038OoooO.OyIbF7L6XB(2, FieldDescriptor.builder("maxCacheSizeBytes"));

    public final void encode(Object obj, Object obj2) {
        C4117OooO00o oooO00o = (C4117OooO00o) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(CURRENTCACHESIZEBYTES_DESCRIPTOR, oooO00o.HISPj7KHQ7());
        objectEncoderContext.add(MAXCACHESIZEBYTES_DESCRIPTOR, oooO00o.Wja3o2vx62());
    }
}
