package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C4781OooO0o0 implements C7867SJowARcXwM {
    public final /* synthetic */ InAppMessageStreamManager o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ C4781OooO0o0(InAppMessageStreamManager inAppMessageStreamManager, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = inAppMessageStreamManager;
        this.o0000OOO = str;
    }

    public final Object apply(Object obj) {
        C5556R7N8DF4OVS r7n8df4ovs = (C5556R7N8DF4OVS) obj;
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.lambda$getTriggeredInAppMessageMaybe$27(this.o0000OOO, r7n8df4ovs);
            default:
                return this.o0000OO.lambda$createFirebaseInAppMessageStream$12(this.o0000OOO, r7n8df4ovs);
        }
    }
}
