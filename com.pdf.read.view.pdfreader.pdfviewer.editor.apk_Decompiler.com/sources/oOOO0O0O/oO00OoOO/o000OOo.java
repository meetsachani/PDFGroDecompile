package oOOO0O0O.oO00ooOo;

import com.google.firebase.sessions.settings.RemoteSettings;
import io.grpc.MethodDescriptor$MethodType;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;
import oOOO0O0O.oO00oooo.C7662Wja3o2vx62;

public final class o000OOo {
    private final String fullMethodName;
    private final boolean idempotent;
    private final AtomicReferenceArray<Object> rawMethodNames = new AtomicReferenceArray<>(2);
    private final o0O0O00 requestMarshaller;
    private final o0O0O00 responseMarshaller;
    private final boolean safe;
    private final boolean sampledToLocalTracing;
    private final Object schemaDescriptor;
    private final String serviceName;
    private final MethodDescriptor$MethodType type;

    public o000OOo(MethodDescriptor$MethodType methodDescriptor$MethodType, String str, o0O0O00 o0o0o00, o0O0O00 o0o0o002, Object obj, boolean z, boolean z2, boolean z3) {
        C5505OooOOO0.OoooO0O(methodDescriptor$MethodType, "type");
        this.type = methodDescriptor$MethodType;
        C5505OooOOO0.OoooO0O(str, "fullMethodName");
        this.fullMethodName = str;
        int lastIndexOf = str.lastIndexOf(47);
        this.serviceName = lastIndexOf == -1 ? null : str.substring(0, lastIndexOf);
        C5505OooOOO0.OoooO0O(o0o0o00, "requestMarshaller");
        this.requestMarshaller = o0o0o00;
        C5505OooOOO0.OoooO0O(o0o0o002, "responseMarshaller");
        this.responseMarshaller = o0o0o002;
        this.schemaDescriptor = obj;
        this.idempotent = z;
        this.safe = z2;
        this.sampledToLocalTracing = z3;
    }

    public static String HISPj7KHQ7(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        C5505OooOOO0.OoooO0O(str, "fullServiceName");
        sb.append(str);
        sb.append(RemoteSettings.FORWARD_SLASH_STRING);
        C5505OooOOO0.OoooO0O(str2, "methodName");
        sb.append(str2);
        return sb.toString();
    }

    public final boolean BsUTWEAMAI() {
        return this.safe;
    }

    public final MethodDescriptor$MethodType DxDJysLV5r() {
        return this.type;
    }

    public final o0O0O00 R7N8DF4OVS(InputStream inputStream) {
        return ((C7662Wja3o2vx62) this.responseMarshaller).HISPj7KHQ7(inputStream);
    }

    public final String Wja3o2vx62() {
        return this.fullMethodName;
    }

    public final C7661HISPj7KHQ7 cWbN6pumKk(Object obj) {
        return ((C7662Wja3o2vx62) this.requestMarshaller).Wja3o2vx62(obj);
    }

    public final String eyd3OXAZgV() {
        return this.serviceName;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.fullMethodName, "fullMethodName");
        o000oOoO.eyd3OXAZgV(this.type, "type");
        o000oOoO.BsUTWEAMAI("idempotent", this.idempotent);
        o000oOoO.BsUTWEAMAI("safe", this.safe);
        o000oOoO.BsUTWEAMAI("sampledToLocalTracing", this.sampledToLocalTracing);
        o000oOoO.eyd3OXAZgV(this.requestMarshaller, "requestMarshaller");
        o000oOoO.eyd3OXAZgV(this.responseMarshaller, "responseMarshaller");
        o000oOoO.eyd3OXAZgV(this.schemaDescriptor, "schemaDescriptor");
        o000oOoO.SJowARcXwM();
        return o000oOoO.toString();
    }
}
