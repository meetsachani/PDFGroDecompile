package oOOO0O0O.oO0;

import io.grpc.StatusRuntimeException;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.oO00ooOo.C7556OooO0Oo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;

public final class eyd3OXAZgV extends C7556OooO0Oo {
    private boolean isValueReceived = false;
    private final Wja3o2vx62 responseFuture;
    private Object value;

    public eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        this.responseFuture = wja3o2vx62;
    }

    public final void BsUTWEAMAI() {
        this.responseFuture.call.eyd3OXAZgV();
    }

    public final void HISPj7KHQ7(C7622o0000oO o0000oo, o0OO00O o0oo00o) {
        if (o0000oo.OooO00o()) {
            if (!this.isValueReceived) {
                this.responseFuture.OooOOO(new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO("No value received for unary call"), o0oo00o));
            }
            this.responseFuture.OooOOO0(this.value);
            return;
        }
        this.responseFuture.OooOOO(new StatusRuntimeException(o0000oo, o0oo00o));
    }

    public final void Wja3o2vx62(o0OO00O o0oo00o) {
    }

    public final void eyd3OXAZgV(o0O0O00 o0o0o00) {
        if (!this.isValueReceived) {
            this.value = o0o0o00;
            this.isValueReceived = true;
            return;
        }
        throw new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO("More than one value received for unary call"));
    }
}
