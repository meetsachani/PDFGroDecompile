package oOOO0O0O.o0OOOoO;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: oOOO0O0O.o0OOOoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4085OyIbF7L6XB implements ObjectEncoder {
    private static final FieldDescriptor COMPLIANCEDATA_DESCRIPTOR = FieldDescriptor.of("complianceData");
    private static final FieldDescriptor EVENTCODE_DESCRIPTOR = FieldDescriptor.of("eventCode");
    private static final FieldDescriptor EVENTTIMEMS_DESCRIPTOR = FieldDescriptor.of("eventTimeMs");
    private static final FieldDescriptor EVENTUPTIMEMS_DESCRIPTOR = FieldDescriptor.of("eventUptimeMs");
    private static final FieldDescriptor EXPERIMENTIDS_DESCRIPTOR = FieldDescriptor.of("experimentIds");
    public static final C4085OyIbF7L6XB HISPj7KHQ7 = new Object();
    private static final FieldDescriptor NETWORKCONNECTIONINFO_DESCRIPTOR = FieldDescriptor.of("networkConnectionInfo");
    private static final FieldDescriptor SOURCEEXTENSIONJSONPROTO3_DESCRIPTOR = FieldDescriptor.of("sourceExtensionJsonProto3");
    private static final FieldDescriptor SOURCEEXTENSION_DESCRIPTOR = FieldDescriptor.of("sourceExtension");
    private static final FieldDescriptor TIMEZONEOFFSETSECONDS_DESCRIPTOR = FieldDescriptor.of("timezoneOffsetSeconds");

    public final void encode(Object obj, Object obj2) {
        C4082OooOooO oooOooO = (C4082OooOooO) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(EVENTTIMEMS_DESCRIPTOR, oooOooO.eyd3OXAZgV());
        objectEncoderContext.add(EVENTCODE_DESCRIPTOR, (Object) oooOooO.Wja3o2vx62());
        objectEncoderContext.add(COMPLIANCEDATA_DESCRIPTOR, (Object) oooOooO.HISPj7KHQ7());
        objectEncoderContext.add(EVENTUPTIMEMS_DESCRIPTOR, oooOooO.DxDJysLV5r());
        objectEncoderContext.add(SOURCEEXTENSION_DESCRIPTOR, (Object) oooOooO.cWbN6pumKk());
        objectEncoderContext.add(SOURCEEXTENSIONJSONPROTO3_DESCRIPTOR, (Object) oooOooO.SJowARcXwM());
        objectEncoderContext.add(TIMEZONEOFFSETSECONDS_DESCRIPTOR, oooOooO.OyIbF7L6XB());
        objectEncoderContext.add(NETWORKCONNECTIONINFO_DESCRIPTOR, (Object) oooOooO.R7N8DF4OVS());
        objectEncoderContext.add(EXPERIMENTIDS_DESCRIPTOR, (Object) oooOooO.BsUTWEAMAI());
    }
}
