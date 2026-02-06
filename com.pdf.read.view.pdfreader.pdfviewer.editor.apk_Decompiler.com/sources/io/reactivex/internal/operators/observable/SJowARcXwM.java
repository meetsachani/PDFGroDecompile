package io.reactivex.internal.operators.observable;

public final class SJowARcXwM implements Runnable {
    public final /* synthetic */ ObservableUnsubscribeOn$UnsubscribeObserver o0000OO0;

    public SJowARcXwM(ObservableUnsubscribeOn$UnsubscribeObserver observableUnsubscribeOn$UnsubscribeObserver) {
        this.o0000OO0 = observableUnsubscribeOn$UnsubscribeObserver;
    }

    public final void run() {
        this.o0000OO0.upstream.dispose();
    }
}
