package oOOO0O0O.oO00ooOo;

import io.grpc.MethodDescriptor$MethodType;
import oOOO0O0O.oO00oooo.C7662Wja3o2vx62;

public final class oo0o0Oo {
    private String fullMethodName;
    private boolean idempotent;
    private o0O0O00 requestMarshaller;
    private o0O0O00 responseMarshaller;
    private boolean safe;
    private boolean sampledToLocalTracing;
    private Object schemaDescriptor;
    private MethodDescriptor$MethodType type;

    public final void BsUTWEAMAI() {
        this.sampledToLocalTracing = true;
    }

    public final void DxDJysLV5r(C7662Wja3o2vx62 wja3o2vx62) {
        this.responseMarshaller = wja3o2vx62;
    }

    public final o000OOo HISPj7KHQ7() {
        return new o000OOo(this.type, this.fullMethodName, this.requestMarshaller, this.responseMarshaller, this.schemaDescriptor, this.idempotent, this.safe, this.sampledToLocalTracing);
    }

    public final void R7N8DF4OVS(MethodDescriptor$MethodType methodDescriptor$MethodType) {
        this.type = methodDescriptor$MethodType;
    }

    public final void Wja3o2vx62(String str) {
        this.fullMethodName = str;
    }

    public final void eyd3OXAZgV(C7662Wja3o2vx62 wja3o2vx62) {
        this.requestMarshaller = wja3o2vx62;
    }
}
