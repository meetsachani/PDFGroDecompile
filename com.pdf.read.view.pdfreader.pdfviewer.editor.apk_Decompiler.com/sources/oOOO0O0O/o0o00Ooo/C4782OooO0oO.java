package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.RateLimitProto;
import com.google.firebase.inappmessaging.internal.RateLimiterClient;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C4782OooO0oO implements C7869cWbN6pumKk, C7867SJowARcXwM {
    public final /* synthetic */ RateLimiterClient o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4782OooO0oO(RateLimiterClient rateLimiterClient, int i) {
        this.o0000OO0 = i;
        this.o0000OO = rateLimiterClient;
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$increment$2((RateLimitProto.RateLimit) obj);
                return;
            default:
                this.o0000OO.lambda$getRateLimits$7((Throwable) obj);
                return;
        }
    }

    public Object apply(Object obj) {
        return this.o0000OO.lambda$increment$3((RateLimitProto.RateLimit) obj);
    }
}
