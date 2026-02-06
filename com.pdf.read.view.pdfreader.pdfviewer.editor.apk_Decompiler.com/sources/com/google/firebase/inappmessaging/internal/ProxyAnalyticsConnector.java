package com.google.firebase.inappmessaging.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;

public class ProxyAnalyticsConnector implements AnalyticsConnector {
    private volatile Object instance;

    public static class ProxyAnalyticsConnectorHandle implements AnalyticsConnector.AnalyticsConnectorHandle {
        private static final Object UNREGISTERED = new Object();
        private Set<String> eventNames;
        private volatile Object instance;

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(String str, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener, Provider provider) {
            if (this.instance != UNREGISTERED) {
                AnalyticsConnector.AnalyticsConnectorHandle registerAnalyticsConnectorListener = ((AnalyticsConnector) provider.get()).registerAnalyticsConnectorListener(str, analyticsConnectorListener);
                this.instance = registerAnalyticsConnectorListener;
                synchronized (this) {
                    try {
                        if (!this.eventNames.isEmpty()) {
                            registerAnalyticsConnectorListener.registerEventNames(this.eventNames);
                            this.eventNames = new HashSet();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public void registerEventNames(@NonNull Set<String> set) {
            Object obj = this.instance;
            if (obj != UNREGISTERED) {
                if (obj != null) {
                    ((AnalyticsConnector.AnalyticsConnectorHandle) obj).registerEventNames(set);
                    return;
                }
                synchronized (this) {
                    this.eventNames.addAll(set);
                }
            }
        }

        public void unregister() {
            Object obj = this.instance;
            Object obj2 = UNREGISTERED;
            if (obj != obj2) {
                if (obj != null) {
                    ((AnalyticsConnector.AnalyticsConnectorHandle) obj).unregister();
                }
                this.instance = obj2;
                synchronized (this) {
                    this.eventNames.clear();
                }
            }
        }

        public void unregisterEventNames() {
            Object obj = this.instance;
            if (obj != UNREGISTERED) {
                if (obj != null) {
                    ((AnalyticsConnector.AnalyticsConnectorHandle) obj).unregisterEventNames();
                    return;
                }
                synchronized (this) {
                    this.eventNames.clear();
                }
            }
        }

        private ProxyAnalyticsConnectorHandle(String str, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener, Deferred<AnalyticsConnector> deferred) {
            this.eventNames = new HashSet();
            deferred.whenAvailable(new eyd3OXAZgV(this, str, analyticsConnectorListener));
        }
    }

    public ProxyAnalyticsConnector(Deferred<AnalyticsConnector> deferred) {
        this.instance = deferred;
        deferred.whenAvailable(new C4762BsUTWEAMAI(this, 5));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Provider provider) {
        this.instance = provider.get();
    }

    private AnalyticsConnector safeGet() {
        Object obj = this.instance;
        if (obj instanceof AnalyticsConnector) {
            return (AnalyticsConnector) obj;
        }
        return null;
    }

    public void clearConditionalUserProperty(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
    }

    @NonNull
    public List<AnalyticsConnector.ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @Nullable String str2) {
        return Collections.emptyList();
    }

    public int getMaxUserProperties(@NonNull String str) {
        return 0;
    }

    @NonNull
    public Map<String, Object> getUserProperties(boolean z) {
        return Collections.emptyMap();
    }

    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        AnalyticsConnector safeGet = safeGet();
        if (safeGet != null) {
            safeGet.logEvent(str, str2, bundle);
        }
    }

    @NonNull
    public AnalyticsConnector.AnalyticsConnectorHandle registerAnalyticsConnectorListener(@NonNull String str, @NonNull AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        Object obj = this.instance;
        return obj instanceof AnalyticsConnector ? ((AnalyticsConnector) obj).registerAnalyticsConnectorListener(str, analyticsConnectorListener) : new ProxyAnalyticsConnectorHandle(str, analyticsConnectorListener, (Deferred) obj);
    }

    public void setConditionalUserProperty(@NonNull AnalyticsConnector.ConditionalUserProperty conditionalUserProperty) {
    }

    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        AnalyticsConnector safeGet = safeGet();
        if (safeGet != null) {
            safeGet.setUserProperty(str, str2, obj);
        }
    }
}
