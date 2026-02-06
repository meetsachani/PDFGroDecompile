package okhttp3.internal.connection;

import oOOO0O0O.oO0oooOO.C8804R7N8DF4OVS;

public final class RealCall$timeout$1 extends C8804R7N8DF4OVS {
    final /* synthetic */ RealCall this$0;

    public RealCall$timeout$1(RealCall realCall) {
        this.this$0 = realCall;
    }

    public void timedOut() {
        this.this$0.cancel();
    }
}
