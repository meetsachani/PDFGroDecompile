package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o0oO0.C8155eyd3OXAZgV;

final class ObservableReplay$SizeAndTimeBoundReplayBuffer<T> extends ObservableReplay$BoundedReplayBuffer<T> {
    private static final long serialVersionUID = 3457957419649567404L;
    final int limit;
    final long maxAge;
    final OooO0o scheduler;
    final TimeUnit unit;

    public ObservableReplay$SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, OooO0o oooO0o, boolean z) {
        super(z);
        this.limit = i;
        this.maxAge = j;
        this.unit = timeUnit;
    }

    public Object enterTransform(Object obj) {
        throw null;
    }

    public ObservableReplay$Node getHead() {
        throw null;
    }

    public Object leaveTransform(Object obj) {
        return ((C8155eyd3OXAZgV) obj).HISPj7KHQ7;
    }

    public void truncate() {
        throw null;
    }

    public void truncateFinal() {
        throw null;
    }
}
