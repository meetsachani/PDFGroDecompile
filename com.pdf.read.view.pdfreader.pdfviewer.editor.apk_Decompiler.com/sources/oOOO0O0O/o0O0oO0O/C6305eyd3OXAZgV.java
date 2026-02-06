package oOOO0O0O.o0o0Oo0o;

import com.grow.common.utilities.caller.activity.CallEndActivity;

/* renamed from: oOOO0O0O.o0o0Oo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6305eyd3OXAZgV implements Runnable {
    public final /* synthetic */ CallEndActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6305eyd3OXAZgV(CallEndActivity callEndActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = callEndActivity;
    }

    public final void run() {
        CallEndActivity callEndActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = CallEndActivity.o0000OO;
                callEndActivity.OooOO0(callEndActivity, false);
                return;
            default:
                int i2 = CallEndActivity.o0000OO;
                callEndActivity.OooOO0(callEndActivity, true);
                return;
        }
    }
}
