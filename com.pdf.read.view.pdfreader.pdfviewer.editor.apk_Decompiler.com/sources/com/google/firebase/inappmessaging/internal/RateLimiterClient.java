package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.internal.RateLimitProto;
import com.google.firebase.inappmessaging.internal.injection.qualifiers.RateLimit;
import com.google.firebase.inappmessaging.internal.time.Clock;
import io.reactivex.internal.operators.maybe.DxDJysLV5r;
import io.reactivex.internal.operators.maybe.Wja3o2vx62;
import io.reactivex.internal.operators.observable.HISPj7KHQ7;
import oOOO0O0O.o0o00OOO.C4775HISPj7KHQ7;
import oOOO0O0O.o0o00OOO.C4782OooO0oO;
import oOOO0O0O.o0o00OOO.C4783OooO0oo;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7911DxDJysLV5r;
import oOOO0O0O.oO0Oo0o.C7915OooO0OO;
import oOOO0O0O.oO0Oo0o.C7916OooO0Oo;
import oOOO0O0O.oO0Oo0o.C7917OooO0o;
import oOOO0O0O.oO0Oo0o.C7920R7N8DF4OVS;
import oOOO0O0O.oO0OoO0.C7946OooO0O0;
import oOOO0O0O.oO0OoO0.C7955SJowARcXwM;

public class RateLimiterClient {
    private static final RateLimitProto.RateLimit EMPTY_RATE_LIMITS = RateLimitProto.RateLimit.getDefaultInstance();
    private C7798OyIbF7L6XB cachedRateLimts = C7911DxDJysLV5r.o0000OO0;
    private final Clock clock;
    private final ProtoStorageClient storageClient;

    public RateLimiterClient(@RateLimit ProtoStorageClient protoStorageClient, Clock clock2) {
        this.storageClient = protoStorageClient;
        this.clock = clock2;
    }

    private void clearInMemCache() {
        this.cachedRateLimts = C7911DxDJysLV5r.o0000OO0;
    }

    private C7798OyIbF7L6XB getRateLimits() {
        C7798OyIbF7L6XB oyIbF7L6XB = this.cachedRateLimts;
        C7798OyIbF7L6XB read = this.storageClient.read(RateLimitProto.RateLimit.parser());
        C4782OooO0oO oooO0oO = new C4782OooO0oO(this, 0);
        read.getClass();
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.DxDJysLV5r;
        C7917OooO0o oooO0o = new C7917OooO0o(read, oooO0oO, hISPj7KHQ7);
        oyIbF7L6XB.getClass();
        return new C7917OooO0o(new DxDJysLV5r(oyIbF7L6XB, oooO0o, 2), hISPj7KHQ7, new C4782OooO0oO(this, 1));
    }

    private static RateLimitProto.Counter increment(RateLimitProto.Counter counter) {
        return (RateLimitProto.Counter) RateLimitProto.Counter.newBuilder(counter).clearValue().setValue(counter.getValue() + 1).build();
    }

    /* access modifiers changed from: private */
    /* renamed from: initInMemCache */
    public void lambda$increment$2(RateLimitProto.RateLimit rateLimit) {
        this.cachedRateLimts = C7798OyIbF7L6XB.HISPj7KHQ7(rateLimit);
    }

    private boolean isLimitExpired(RateLimitProto.Counter counter, com.google.firebase.inappmessaging.model.RateLimit rateLimit) {
        return this.clock.now() - counter.getStartTimeEpoch() > rateLimit.timeToLiveMillis();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getRateLimits$7(Throwable th) throws Exception {
        clearInMemCache();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$increment$0(com.google.firebase.inappmessaging.model.RateLimit rateLimit, RateLimitProto.Counter counter) throws Exception {
        return !isLimitExpired(counter, rateLimit);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ RateLimitProto.RateLimit lambda$increment$1(RateLimitProto.RateLimit rateLimit, com.google.firebase.inappmessaging.model.RateLimit rateLimit2, RateLimitProto.Counter counter) throws Exception {
        return (RateLimitProto.RateLimit) RateLimitProto.RateLimit.newBuilder(rateLimit).putLimits(rateLimit2.limiterKey(), increment(counter)).build();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ C7803eyd3OXAZgV lambda$increment$3(RateLimitProto.RateLimit rateLimit) throws Exception {
        return this.storageClient.write(rateLimit).Wja3o2vx62(new C4775HISPj7KHQ7(4, this, rateLimit));
    }

    /* access modifiers changed from: private */
    public C7803eyd3OXAZgV lambda$increment$4(com.google.firebase.inappmessaging.model.RateLimit rateLimit, RateLimitProto.RateLimit rateLimit2) throws Exception {
        RateLimitProto.Counter limitsOrDefault = rateLimit2.getLimitsOrDefault(rateLimit.limiterKey(), newCounter());
        C7880Wja3o2vx62.Wja3o2vx62(limitsOrDefault, "item is null");
        C7955SJowARcXwM sJowARcXwM = new C7955SJowARcXwM(new C7946OooO0O0(limitsOrDefault), new C4783OooO0oo(this, rateLimit, 1), 0);
        RateLimitProto.Counter newCounter = newCounter();
        C7880Wja3o2vx62.Wja3o2vx62(newCounter, "item is null");
        return new HISPj7KHQ7(new C7955SJowARcXwM(new C7955SJowARcXwM(sJowARcXwM, new C7946OooO0O0(newCounter), 2), new C4784OyIbF7L6XB(1, rateLimit2, rateLimit), 1), new C4782OooO0oO(this, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ RateLimitProto.Counter lambda$isRateLimited$5(com.google.firebase.inappmessaging.model.RateLimit rateLimit, RateLimitProto.RateLimit rateLimit2) throws Exception {
        return rateLimit2.getLimitsOrDefault(rateLimit.limiterKey(), newCounter());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$isRateLimited$6(com.google.firebase.inappmessaging.model.RateLimit rateLimit, RateLimitProto.Counter counter) throws Exception {
        return isLimitExpired(counter, rateLimit) || counter.getValue() < rateLimit.limit();
    }

    private RateLimitProto.Counter newCounter() {
        return (RateLimitProto.Counter) RateLimitProto.Counter.newBuilder().setValue(0).setStartTimeEpoch(this.clock.now()).build();
    }

    public C7795OooOOOO isRateLimited(com.google.firebase.inappmessaging.model.RateLimit rateLimit) {
        C7798OyIbF7L6XB rateLimits = getRateLimits();
        C7916OooO0Oo HISPj7KHQ7 = C7798OyIbF7L6XB.HISPj7KHQ7(RateLimitProto.RateLimit.getDefaultInstance());
        rateLimits.getClass();
        return new C7915OooO0OO(new C7920R7N8DF4OVS(new C7920R7N8DF4OVS(new DxDJysLV5r(rateLimits, HISPj7KHQ7, 2), new C4783OooO0oo(this, rateLimit, 2), 1), new C4783OooO0oo(this, rateLimit, 3), 0));
    }

    public C7780HISPj7KHQ7 increment(com.google.firebase.inappmessaging.model.RateLimit rateLimit) {
        C7798OyIbF7L6XB rateLimits = getRateLimits();
        RateLimitProto.RateLimit rateLimit2 = EMPTY_RATE_LIMITS;
        rateLimits.getClass();
        C7880Wja3o2vx62.Wja3o2vx62(rateLimit2, "defaultItem is null");
        return new Wja3o2vx62(new DxDJysLV5r(rateLimits, C7798OyIbF7L6XB.HISPj7KHQ7(rateLimit2), 2), new C4783OooO0oo(this, rateLimit, 0));
    }
}
