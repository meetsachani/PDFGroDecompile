package oOOO0O0O.o0o000O0;

import android.os.Bundle;
import com.google.firebase.crashlytics.AnalyticsDeferredProxy;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* renamed from: oOOO0O0O.o0o000O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4760HISPj7KHQ7 implements BreadcrumbSource, AnalyticsEventLogger, Deferred.DeferredHandler {
    public final /* synthetic */ AnalyticsDeferredProxy o0000OO0;

    public /* synthetic */ C4760HISPj7KHQ7(AnalyticsDeferredProxy analyticsDeferredProxy) {
        this.o0000OO0 = analyticsDeferredProxy;
    }

    public void handle(Provider provider) {
        this.o0000OO0.lambda$init$2(provider);
    }

    public void logEvent(String str, Bundle bundle) {
        this.o0000OO0.lambda$getAnalyticsEventLogger$1(str, bundle);
    }

    public void registerBreadcrumbHandler(BreadcrumbHandler breadcrumbHandler) {
        this.o0000OO0.lambda$getDeferredBreadcrumbSource$0(breadcrumbHandler);
    }
}
