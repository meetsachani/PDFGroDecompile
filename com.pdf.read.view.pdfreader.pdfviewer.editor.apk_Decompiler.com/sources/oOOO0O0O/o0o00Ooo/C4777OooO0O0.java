package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C4777OooO0O0 implements C7869cWbN6pumKk, C7867SJowARcXwM, C7865OyIbF7L6XB {
    public final /* synthetic */ InAppMessageStreamManager o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4777OooO0O0(InAppMessageStreamManager inAppMessageStreamManager, int i) {
        this.o0000OO0 = i;
        this.o0000OO = inAppMessageStreamManager;
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$createFirebaseInAppMessageStream$18((C5567OooO0o) obj);
                return;
            default:
                this.o0000OO.lambda$createFirebaseInAppMessageStream$6((C5567OooO0o) obj);
                return;
        }
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                return this.o0000OO.lambda$createFirebaseInAppMessageStream$21((String) obj);
            default:
                return this.o0000OO.lambda$createFirebaseInAppMessageStream$11((C5556R7N8DF4OVS) obj);
        }
    }

    public boolean test(Object obj) {
        return this.o0000OO.lambda$getTriggeredInAppMessageMaybe$25((C5556R7N8DF4OVS) obj);
    }
}
