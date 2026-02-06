package com.google.firebase.inappmessaging.internal;

import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inappmessaging.internal.ProxyAnalyticsConnector;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class eyd3OXAZgV implements Deferred.DeferredHandler {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ ProxyAnalyticsConnector.ProxyAnalyticsConnectorHandle o0000OO0;
    public final /* synthetic */ AnalyticsConnector.AnalyticsConnectorListener o0000OOO;

    public /* synthetic */ eyd3OXAZgV(ProxyAnalyticsConnector.ProxyAnalyticsConnectorHandle proxyAnalyticsConnectorHandle, String str, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.o0000OO0 = proxyAnalyticsConnectorHandle;
        this.o0000OO = str;
        this.o0000OOO = analyticsConnectorListener;
    }

    public final void handle(Provider provider) {
        this.o0000OO0.lambda$new$0(this.o0000OO, this.o0000OOO, provider);
    }
}
