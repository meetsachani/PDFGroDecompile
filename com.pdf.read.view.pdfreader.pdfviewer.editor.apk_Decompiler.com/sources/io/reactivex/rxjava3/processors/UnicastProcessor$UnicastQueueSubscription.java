package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;

final class UnicastProcessor$UnicastQueueSubscription extends BasicIntQueueSubscription<Object> {
    private static final long serialVersionUID = -4896760517184205454L;
    final /* synthetic */ HISPj7KHQ7 this$0;

    public UnicastProcessor$UnicastQueueSubscription(HISPj7KHQ7 hISPj7KHQ7) {
        this.this$0 = hISPj7KHQ7;
    }

    public void cancel() {
        if (!this.this$0.o0000o0) {
            this.this$0.o0000o0 = true;
            Runnable runnable = (Runnable) this.this$0.o0000OOO.getAndSet((Object) null);
            if (runnable != null) {
                runnable.run();
            }
            this.this$0.o0000OoO.lazySet((Object) null);
            if (this.this$0.o0000o0o.getAndIncrement() == 0) {
                this.this$0.o0000OoO.lazySet((Object) null);
                HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
                if (!hISPj7KHQ7.o0000oO0) {
                    hISPj7KHQ7.o0000OO.clear();
                }
            }
        }
    }

    public void clear() {
        this.this$0.o0000OO.clear();
    }

    public boolean isEmpty() {
        return this.this$0.o0000OO.isEmpty();
    }

    public Object poll() {
        return this.this$0.o0000OO.poll();
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.this$0.o0000o, j);
            this.this$0.BsUTWEAMAI();
        }
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.this$0.o0000oO0 = true;
        return 2;
    }
}
