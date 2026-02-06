package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class DxDJysLV5r implements Deferred.DeferredHandler {
    public final /* synthetic */ Deferred.DeferredHandler o0000OO;
    public final /* synthetic */ Deferred.DeferredHandler o0000OO0;

    public /* synthetic */ DxDJysLV5r(Deferred.DeferredHandler deferredHandler, Deferred.DeferredHandler deferredHandler2) {
        this.o0000OO0 = deferredHandler;
        this.o0000OO = deferredHandler2;
    }

    public final void handle(Provider provider) {
        OptionalProvider.lambda$whenAvailable$2(this.o0000OO0, this.o0000OO, provider);
    }
}
