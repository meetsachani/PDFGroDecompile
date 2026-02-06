package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservablePublish$InnerDisposable<T> extends AtomicReference<ObservablePublish$PublishConnection<T>> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 7463222674719692880L;
    final C8081OooO0Oo downstream;

    public ObservablePublish$InnerDisposable(C8081OooO0Oo oooO0Oo, ObservablePublish$PublishConnection<T> observablePublish$PublishConnection) {
        this.downstream = oooO0Oo;
        lazySet(observablePublish$PublishConnection);
    }

    public void dispose() {
        ObservablePublish$PublishConnection observablePublish$PublishConnection = (ObservablePublish$PublishConnection) getAndSet((Object) null);
        if (observablePublish$PublishConnection != null) {
            observablePublish$PublishConnection.remove(this);
        }
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
