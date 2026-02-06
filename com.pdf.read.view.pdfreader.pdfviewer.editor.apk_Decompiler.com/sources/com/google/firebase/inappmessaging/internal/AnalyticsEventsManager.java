package com.google.firebase.inappmessaging.internal;

import android.text.TextUtils;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inappmessaging.CommonTypesProto;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.operators.flowable.OooO0o;
import io.reactivex.internal.operators.flowable.Wja3o2vx62;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7799R7N8DF4OVS;
import oOOO0O0O.oO0OOO0.C7802cWbN6pumKk;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

public class AnalyticsEventsManager {
    static final String TOO_MANY_CONTEXTUAL_TRIGGERS_ERROR = "Too many contextual triggers defined - limiting to 50";
    /* access modifiers changed from: private */
    public final AnalyticsConnector analyticsConnector;
    private final C7812HISPj7KHQ7 flowable;
    /* access modifiers changed from: private */
    public AnalyticsConnector.AnalyticsConnectorHandle handle;

    public class AnalyticsFlowableSubscriber implements C7802cWbN6pumKk {
        public AnalyticsFlowableSubscriber() {
        }

        public void subscribe(C7799R7N8DF4OVS r7n8df4ovs) {
            Logging.logd("Subscribing to analytics events.");
            AnalyticsEventsManager analyticsEventsManager = AnalyticsEventsManager.this;
            AnalyticsConnector.AnalyticsConnectorHandle unused = analyticsEventsManager.handle = analyticsEventsManager.analyticsConnector.registerAnalyticsConnectorListener("fiam", new FiamAnalyticsConnectorListener(r7n8df4ovs));
        }
    }

    public AnalyticsEventsManager(AnalyticsConnector analyticsConnector2) {
        this.analyticsConnector = analyticsConnector2;
        AnalyticsFlowableSubscriber analyticsFlowableSubscriber = new AnalyticsFlowableSubscriber();
        BackpressureStrategy backpressureStrategy = BackpressureStrategy.BUFFER;
        int i = C7778BsUTWEAMAI.o0000OO0;
        C7880Wja3o2vx62.Wja3o2vx62(backpressureStrategy, "mode is null");
        OooO0o Wja3o2vx62 = new Wja3o2vx62(analyticsFlowableSubscriber, backpressureStrategy).Wja3o2vx62();
        this.flowable = Wja3o2vx62;
        Wja3o2vx62.BsUTWEAMAI(new C7678HISPj7KHQ7(11));
    }

    public static Set<String> extractAnalyticsEventNames(C5567OooO0o oooO0o) {
        HashSet hashSet = new HashSet();
        for (C5556R7N8DF4OVS cWbN6pumKk : oooO0o.BsUTWEAMAI()) {
            for (CommonTypesProto.TriggeringCondition triggeringCondition : cWbN6pumKk.cWbN6pumKk()) {
                if (!TextUtils.isEmpty(triggeringCondition.getEvent().getName())) {
                    hashSet.add(triggeringCondition.getEvent().getName());
                }
            }
        }
        if (hashSet.size() > 50) {
            Logging.logi(TOO_MANY_CONTEXTUAL_TRIGGERS_ERROR);
        }
        return hashSet;
    }

    public C7812HISPj7KHQ7 getAnalyticsEventsFlowable() {
        return this.flowable;
    }

    public AnalyticsConnector.AnalyticsConnectorHandle getHandle() {
        return this.handle;
    }

    public void updateContextualTriggers(C5567OooO0o oooO0o) {
        Set<String> extractAnalyticsEventNames = extractAnalyticsEventNames(oooO0o);
        Logging.logd("Updating contextual triggers for the following analytics events: " + extractAnalyticsEventNames);
        this.handle.registerEventNames(extractAnalyticsEventNames);
    }
}
