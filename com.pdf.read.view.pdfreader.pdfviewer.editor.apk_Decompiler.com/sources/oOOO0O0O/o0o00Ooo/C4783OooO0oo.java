package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.RateLimitProto;
import com.google.firebase.inappmessaging.internal.RateLimiterClient;
import com.google.firebase.inappmessaging.model.RateLimit;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C4783OooO0oo implements C7867SJowARcXwM, C7865OyIbF7L6XB {
    public final /* synthetic */ RateLimiterClient o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ RateLimit o0000OOO;

    public /* synthetic */ C4783OooO0oo(RateLimiterClient rateLimiterClient, RateLimit rateLimit, int i) {
        this.o0000OO0 = i;
        this.o0000OO = rateLimiterClient;
        this.o0000OOO = rateLimit;
    }

    public Object apply(Object obj) {
        RateLimitProto.RateLimit rateLimit = (RateLimitProto.RateLimit) obj;
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.lambda$increment$4(this.o0000OOO, rateLimit);
            default:
                return this.o0000OO.lambda$isRateLimited$5(this.o0000OOO, rateLimit);
        }
    }

    public boolean test(Object obj) {
        RateLimitProto.Counter counter = (RateLimitProto.Counter) obj;
        switch (this.o0000OO0) {
            case 1:
                return this.o0000OO.lambda$increment$0(this.o0000OOO, counter);
            default:
                return this.o0000OO.lambda$isRateLimited$6(this.o0000OOO, counter);
        }
    }
}
