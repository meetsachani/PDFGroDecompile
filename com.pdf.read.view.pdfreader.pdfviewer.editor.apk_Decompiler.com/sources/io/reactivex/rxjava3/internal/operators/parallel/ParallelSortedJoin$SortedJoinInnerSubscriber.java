package io.reactivex.rxjava3.internal.operators.parallel;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class ParallelSortedJoin$SortedJoinInnerSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
    private static final long serialVersionUID = 6751017204873808094L;
    final int index;
    final ParallelSortedJoin$SortedJoinSubscription<T> parent;

    public ParallelSortedJoin$SortedJoinInnerSubscriber(ParallelSortedJoin$SortedJoinSubscription<T> parallelSortedJoin$SortedJoinSubscription, int i) {
        this.parent = parallelSortedJoin$SortedJoinSubscription;
        this.index = i;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void onComplete() {
    }

    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }

    public void onNext(List<T> list) {
        this.parent.innerNext(list, this.index);
    }
}
