package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.OooO00o  reason: case insensitive filesystem */
public final class C4061OooO00o implements ObjectEncoder {
    private static final FieldDescriptor CLIENTINFO_DESCRIPTOR = FieldDescriptor.of("clientInfo");
    public static final C4061OooO00o HISPj7KHQ7 = new Object();
    private static final FieldDescriptor LOGEVENT_DESCRIPTOR = FieldDescriptor.of("logEvent");
    private static final FieldDescriptor LOGSOURCENAME_DESCRIPTOR = FieldDescriptor.of("logSourceName");
    private static final FieldDescriptor LOGSOURCE_DESCRIPTOR = FieldDescriptor.of("logSource");
    private static final FieldDescriptor QOSTIER_DESCRIPTOR = FieldDescriptor.of("qosTier");
    private static final FieldDescriptor REQUESTTIMEMS_DESCRIPTOR = FieldDescriptor.of("requestTimeMs");
    private static final FieldDescriptor REQUESTUPTIMEMS_DESCRIPTOR = FieldDescriptor.of("requestUptimeMs");

    public final void encode(Object obj, Object obj2) {
        C4083OooOooo oooOooo = (C4083OooOooo) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(REQUESTTIMEMS_DESCRIPTOR, oooOooo.R7N8DF4OVS());
        objectEncoderContext.add(REQUESTUPTIMEMS_DESCRIPTOR, oooOooo.cWbN6pumKk());
        objectEncoderContext.add(CLIENTINFO_DESCRIPTOR, (Object) oooOooo.HISPj7KHQ7());
        objectEncoderContext.add(LOGSOURCE_DESCRIPTOR, (Object) oooOooo.eyd3OXAZgV());
        objectEncoderContext.add(LOGSOURCENAME_DESCRIPTOR, (Object) oooOooo.DxDJysLV5r());
        objectEncoderContext.add(LOGEVENT_DESCRIPTOR, (Object) oooOooo.Wja3o2vx62());
        objectEncoderContext.add(QOSTIER_DESCRIPTOR, (Object) oooOooo.BsUTWEAMAI());
    }
}
