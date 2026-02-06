package io.reactivex.rxjava3.internal.jdk8;

import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import java.util.function.BiConsumer;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFromCompletionStage$CompletionStageHandler<T> extends DeferredScalarSubscription<T> implements BiConsumer<T, Throwable> {
    private static final long serialVersionUID = 4665335664328839859L;
    final FlowableFromCompletionStage$BiConsumerAtomicReference<T> whenReference;

    public FlowableFromCompletionStage$CompletionStageHandler(eyd3OXAZgV eyd3oxazgv, FlowableFromCompletionStage$BiConsumerAtomicReference<T> flowableFromCompletionStage$BiConsumerAtomicReference) {
        super(eyd3oxazgv);
        this.whenReference = flowableFromCompletionStage$BiConsumerAtomicReference;
    }

    public void cancel() {
        super.cancel();
        this.whenReference.set((Object) null);
    }

    public void accept(T t, Throwable th) {
        if (th != null) {
            this.downstream.onError(th);
        } else if (t != null) {
            complete(t);
        } else {
            this.downstream.onError(new NullPointerException("The CompletionStage terminated with null."));
        }
    }
}
