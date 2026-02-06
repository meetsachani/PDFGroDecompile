package com.google.firebase.inappmessaging.internal;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import oOOO0O0O.oO0OOO0.C7799R7N8DF4OVS;

final class FiamAnalyticsConnectorListener implements AnalyticsConnector.AnalyticsConnectorListener {
    private C7799R7N8DF4OVS emitter;

    public FiamAnalyticsConnectorListener(C7799R7N8DF4OVS r7n8df4ovs) {
        this.emitter = r7n8df4ovs;
    }

    public void onMessageTriggered(int i, Bundle bundle) {
        if (i == 2) {
            this.emitter.onNext(bundle.getString("events"));
        }
    }
}
