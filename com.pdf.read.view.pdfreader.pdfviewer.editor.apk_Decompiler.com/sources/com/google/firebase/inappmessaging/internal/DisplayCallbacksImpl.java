package com.google.firebase.inappmessaging.internal;

import android.text.TextUtils;
import com.facebook.OooO0O0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplayCallbacks;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.inappmessaging.model.Action;
import com.google.firebase.inappmessaging.model.InAppMessage;
import com.google.firebase.inappmessaging.model.RateLimit;
import io.reactivex.internal.operators.maybe.BsUTWEAMAI;
import io.reactivex.internal.operators.maybe.DxDJysLV5r;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0o00OOO.C4773BsUTWEAMAI;
import oOOO0O0O.o0o00OOO.C4774DxDJysLV5r;
import oOOO0O0O.o0o00OOO.C4775HISPj7KHQ7;
import oOOO0O0O.o0o00OOO.C4785R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5574Wja3o2vx62;
import oOOO0O0O.o0o00oOO.C5576eyd3OXAZgV;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOoO.C7879HISPj7KHQ7;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0O.C7901BsUTWEAMAI;
import oOOO0O0O.oO0Oo0O.C7906cWbN6pumKk;
import oOOO0O0O.oO0Oo0O.C7907eyd3OXAZgV;
import oOOO0O0O.oO0Oo0o.C7911DxDJysLV5r;
import oOOO0O0O.oO0Oo0o.C7917OooO0o;
import oOOO0O0O.oO0Oo0o.C7921SJowARcXwM;

public class DisplayCallbacksImpl implements FirebaseInAppMessagingDisplayCallbacks {
    private static final String MESSAGE_CLICK = "message click to metrics logger";
    private final RateLimit appForegroundRateLimit;
    private final CampaignCacheClient campaignCacheClient;
    private final Clock clock;
    private final DataCollectionHelper dataCollectionHelper;
    private final ImpressionStorageClient impressionStorageClient;
    private final InAppMessage inAppMessage;
    private final MetricsLoggerClient metricsLoggerClient;
    private final RateLimiterClient rateLimiterClient;
    private final Schedulers schedulers;
    private final String triggeringEvent;
    private boolean wasImpressed = false;

    public DisplayCallbacksImpl(ImpressionStorageClient impressionStorageClient2, Clock clock2, Schedulers schedulers2, RateLimiterClient rateLimiterClient2, CampaignCacheClient campaignCacheClient2, RateLimit rateLimit, MetricsLoggerClient metricsLoggerClient2, DataCollectionHelper dataCollectionHelper2, InAppMessage inAppMessage2, String str) {
        this.impressionStorageClient = impressionStorageClient2;
        this.clock = clock2;
        this.schedulers = schedulers2;
        this.rateLimiterClient = rateLimiterClient2;
        this.campaignCacheClient = campaignCacheClient2;
        this.appForegroundRateLimit = rateLimit;
        this.metricsLoggerClient = metricsLoggerClient2;
        this.dataCollectionHelper = dataCollectionHelper2;
        this.inAppMessage = inAppMessage2;
        this.triggeringEvent = str;
    }

    private boolean actionMatches(Action action, Action action2) {
        return action == null ? action2 == null || TextUtils.isEmpty(action2.getActionUrl()) : action.getActionUrl().equals(action2.getActionUrl());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$displayErrorEncountered$4(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason inAppMessagingErrorReason) throws Exception {
        this.metricsLoggerClient.logRenderError(this.inAppMessage, inAppMessagingErrorReason);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$impressionDetected$0() throws Exception {
        this.metricsLoggerClient.logImpression(this.inAppMessage);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$logMessageClick$3(Action action) throws Exception {
        this.metricsLoggerClient.logMessageClick(this.inAppMessage, action);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ C7784OooO0OO lambda$maybeToTask$10(TaskCompletionSource taskCompletionSource, Throwable th) throws Exception {
        if (th instanceof Exception) {
            taskCompletionSource.setException((Exception) th);
        } else {
            taskCompletionSource.setException(new RuntimeException(th));
        }
        return C7911DxDJysLV5r.o0000OO0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$messageDismissed$2(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingDismissType inAppMessagingDismissType) throws Exception {
        this.metricsLoggerClient.logDismiss(this.inAppMessage, inAppMessagingDismissType);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$updateWasImpressed$1() throws Exception {
        this.wasImpressed = true;
    }

    private void logActionNotTaken(String str, C7798OyIbF7L6XB oyIbF7L6XB) {
        if (oyIbF7L6XB != null) {
            Logging.logd(String.format("Not recording: %s. Reason: %s", new Object[]{str, oyIbF7L6XB}));
        } else if (this.inAppMessage.getCampaignMetadata().getIsTestMessage()) {
            Logging.logd("Not recording: " + str + ". Reason: Message is test message");
        } else if (!this.dataCollectionHelper.isAutomaticDataCollectionEnabled()) {
            Logging.logd("Not recording: " + str + ". Reason: Data collection is disabled");
        } else {
            Logging.logd("Not recording: " + str);
        }
    }

    private Task<Void> logImpressionIfNeeded(C7780HISPj7KHQ7 hISPj7KHQ7) {
        if (!this.wasImpressed) {
            impressionDetected();
        }
        return maybeToTask(hISPj7KHQ7.BsUTWEAMAI(), this.schedulers.io());
    }

    private Task<Void> logMessageClick(Action action) {
        Logging.logd("Attempting to record: message click to metrics logger");
        return logImpressionIfNeeded(new C7907eyd3OXAZgV(new C4775HISPj7KHQ7(2, this, action), 0));
    }

    private C7780HISPj7KHQ7 logToImpressionStore() {
        String campaignId = this.inAppMessage.getCampaignMetadata().getCampaignId();
        Logging.logd("Attempting to record message impression in impression store for id: " + campaignId);
        ImpressionStorageClient impressionStorageClient2 = this.impressionStorageClient;
        C5574Wja3o2vx62 DxDJysLV5r = C5576eyd3OXAZgV.DxDJysLV5r();
        DxDJysLV5r.Wja3o2vx62(this.clock.now());
        DxDJysLV5r.HISPj7KHQ7(campaignId);
        C7780HISPj7KHQ7 storeImpression = impressionStorageClient2.storeImpression((C5576eyd3OXAZgV) DxDJysLV5r.build());
        C4430OooOo0 oooOo0 = new C4430OooOo0(21);
        storeImpression.getClass();
        C7879HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.eyd3OXAZgV;
        C7906cWbN6pumKk Wja3o2vx62 = new C7906cWbN6pumKk(storeImpression, oooOo0, hISPj7KHQ7).Wja3o2vx62(new C4773BsUTWEAMAI(0));
        if (!InAppMessageStreamManager.isAppForegroundEvent(this.triggeringEvent)) {
            return Wja3o2vx62;
        }
        C7780HISPj7KHQ7 increment = this.rateLimiterClient.increment(this.appForegroundRateLimit);
        C4430OooOo0 oooOo02 = new C4430OooOo0(22);
        increment.getClass();
        return new C7901BsUTWEAMAI(new C7906cWbN6pumKk(increment, oooOo02, hISPj7KHQ7).Wja3o2vx62(new C4773BsUTWEAMAI(1))).HISPj7KHQ7(Wja3o2vx62);
    }

    private static <T> Task<T> maybeToTask(C7798OyIbF7L6XB oyIbF7L6XB, C7793OooOOO oooOOO) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C4785R7N8DF4OVS r7n8df4ovs = new C4785R7N8DF4OVS(taskCompletionSource);
        oyIbF7L6XB.getClass();
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.DxDJysLV5r;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(new DxDJysLV5r(new C7917OooO0o(oyIbF7L6XB, r7n8df4ovs, hISPj7KHQ7), new C7921SJowARcXwM(new OooO0O0(taskCompletionSource, 4)), 2), new C4785R7N8DF4OVS(taskCompletionSource), 1);
        C7880Wja3o2vx62.Wja3o2vx62(oooOOO, "scheduler is null");
        new BsUTWEAMAI(dxDJysLV5r, oooOOO, 1).Wja3o2vx62(new MaybeCallbackObserver(hISPj7KHQ7, C7880Wja3o2vx62.BsUTWEAMAI, C7880Wja3o2vx62.eyd3OXAZgV));
        return taskCompletionSource.getTask();
    }

    private boolean shouldLog() {
        return this.dataCollectionHelper.isAutomaticDataCollectionEnabled();
    }

    private C7780HISPj7KHQ7 updateWasImpressed() {
        return new C7907eyd3OXAZgV(new C4774DxDJysLV5r(this, 0), 0);
    }

    public Task<Void> displayErrorEncountered(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason inAppMessagingErrorReason) {
        if (shouldLog()) {
            Logging.logd("Attempting to record: render error to metrics logger");
            return maybeToTask(logToImpressionStore().HISPj7KHQ7(new C7907eyd3OXAZgV(new C4775HISPj7KHQ7(3, this, inAppMessagingErrorReason), 0)).HISPj7KHQ7(updateWasImpressed()).BsUTWEAMAI(), this.schedulers.io());
        }
        logActionNotTaken("render error to metrics logger");
        return new TaskCompletionSource().getTask();
    }

    public Task<Void> impressionDetected() {
        if (!shouldLog() || this.wasImpressed) {
            logActionNotTaken("message impression to metrics logger");
            return new TaskCompletionSource().getTask();
        }
        Logging.logd("Attempting to record: message impression to metrics logger");
        return maybeToTask(logToImpressionStore().HISPj7KHQ7(new C7907eyd3OXAZgV(new C4774DxDJysLV5r(this, 1), 0)).HISPj7KHQ7(updateWasImpressed()).BsUTWEAMAI(), this.schedulers.io());
    }

    @Deprecated
    public Task<Void> messageClicked() {
        return messageClicked(this.inAppMessage.getAction());
    }

    public Task<Void> messageDismissed(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingDismissType inAppMessagingDismissType) {
        if (shouldLog()) {
            Logging.logd("Attempting to record: message dismissal to metrics logger");
            return logImpressionIfNeeded(new C7907eyd3OXAZgV(new C4775HISPj7KHQ7(1, this, inAppMessagingDismissType), 0));
        }
        logActionNotTaken("message dismissal to metrics logger");
        return new TaskCompletionSource().getTask();
    }

    public boolean wasImpressed() {
        return this.wasImpressed;
    }

    public Task<Void> messageClicked(Action action) {
        if (!shouldLog()) {
            logActionNotTaken(MESSAGE_CLICK);
            return new TaskCompletionSource().getTask();
        } else if (action.getActionUrl() == null) {
            return messageDismissed(FirebaseInAppMessagingDisplayCallbacks.InAppMessagingDismissType.CLICK);
        } else {
            return logMessageClick(action);
        }
    }

    private void logActionNotTaken(String str) {
        logActionNotTaken(str, (C7798OyIbF7L6XB) null);
    }
}
