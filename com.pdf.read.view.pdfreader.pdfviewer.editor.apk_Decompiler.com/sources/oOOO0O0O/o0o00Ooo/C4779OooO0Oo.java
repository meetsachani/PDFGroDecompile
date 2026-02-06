package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C4779OooO0Oo implements C7869cWbN6pumKk, C7867SJowARcXwM {
    public final /* synthetic */ C5556R7N8DF4OVS o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4779OooO0Oo(C5556R7N8DF4OVS r7n8df4ovs, int i) {
        this.o0000OO0 = i;
        this.o0000OO = r7n8df4ovs;
    }

    public void accept(Object obj) {
        InAppMessageStreamManager.logImpressionStatus(this.o0000OO, (Boolean) obj);
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                return InAppMessageStreamManager.lambda$getContentIfNotRateLimited$24(this.o0000OO, (Boolean) obj);
            default:
                return InAppMessageStreamManager.lambda$createFirebaseInAppMessageStream$10(this.o0000OO, (Boolean) obj);
        }
    }
}
