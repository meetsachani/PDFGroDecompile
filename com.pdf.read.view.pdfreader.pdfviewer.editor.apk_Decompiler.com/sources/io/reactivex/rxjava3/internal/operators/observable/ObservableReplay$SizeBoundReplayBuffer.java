package io.reactivex.rxjava3.internal.operators.observable;

final class ObservableReplay$SizeBoundReplayBuffer<T> extends ObservableReplay$BoundedReplayBuffer<T> {
    private static final long serialVersionUID = -5898283885385201806L;
    final int limit;

    public ObservableReplay$SizeBoundReplayBuffer(int i, boolean z) {
        super(z);
        this.limit = i;
    }

    public void truncate() {
        if (this.size > this.limit) {
            removeFirst();
        }
    }
}
