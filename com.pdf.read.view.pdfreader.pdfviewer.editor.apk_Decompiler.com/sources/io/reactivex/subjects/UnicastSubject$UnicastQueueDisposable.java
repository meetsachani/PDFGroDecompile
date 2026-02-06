package io.reactivex.subjects;

import io.reactivex.internal.observers.BasicIntQueueDisposable;

final class UnicastSubject$UnicastQueueDisposable extends BasicIntQueueDisposable<Object> {
    private static final long serialVersionUID = 7926949470189395511L;
    final /* synthetic */ HISPj7KHQ7 this$0;

    public UnicastSubject$UnicastQueueDisposable(HISPj7KHQ7 hISPj7KHQ7) {
        this.this$0 = hISPj7KHQ7;
    }

    public void clear() {
        this.this$0.o0000OO0.clear();
    }

    public void dispose() {
        if (!this.this$0.o0000Oo0) {
            this.this$0.o0000Oo0 = true;
            this.this$0.Wja3o2vx62();
            this.this$0.o0000OO.lazySet((Object) null);
            if (this.this$0.o0000o0O.getAndIncrement() == 0) {
                this.this$0.o0000OO.lazySet((Object) null);
                HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
                if (!hISPj7KHQ7.o0000o0o) {
                    hISPj7KHQ7.o0000OO0.clear();
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.this$0.o0000Oo0;
    }

    public boolean isEmpty() {
        return this.this$0.o0000OO0.isEmpty();
    }

    public Object poll() throws Exception {
        return this.this$0.o0000OO0.poll();
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.this$0.o0000o0o = true;
        return 2;
    }
}
