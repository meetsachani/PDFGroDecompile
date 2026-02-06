package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservablePublishAlt$InnerDisposable<T> extends AtomicReference<ObservablePublishAlt$PublishConnection<T>> implements Wja3o2vx62 {
    private static final long serialVersionUID = 7463222674719692880L;
    final C7781OooO downstream;

    public ObservablePublishAlt$InnerDisposable(C7781OooO oooO, ObservablePublishAlt$PublishConnection<T> observablePublishAlt$PublishConnection) {
        this.downstream = oooO;
        lazySet(observablePublishAlt$PublishConnection);
    }

    public void dispose() {
        ObservablePublishAlt$PublishConnection observablePublishAlt$PublishConnection = (ObservablePublishAlt$PublishConnection) getAndSet((Object) null);
        if (observablePublishAlt$PublishConnection != null) {
            observablePublishAlt$PublishConnection.remove(this);
        }
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
