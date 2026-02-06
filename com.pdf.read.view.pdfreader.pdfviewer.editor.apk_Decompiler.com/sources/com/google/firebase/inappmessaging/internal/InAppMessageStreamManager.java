package com.google.firebase.inappmessaging.internal;

import android.text.TextUtils;
import com.facebook.login.BsUTWEAMAI;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.inappmessaging.CommonTypesProto;
import com.google.firebase.inappmessaging.internal.injection.qualifiers.AppForeground;
import com.google.firebase.inappmessaging.internal.injection.qualifiers.ProgrammaticTrigger;
import com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.inappmessaging.model.InAppMessage;
import com.google.firebase.inappmessaging.model.MessageType;
import com.google.firebase.inappmessaging.model.ProtoMarshallerClient;
import com.google.firebase.inappmessaging.model.RateLimit;
import com.google.firebase.inappmessaging.model.TriggeredInAppMessage;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.internal.firebase.inappmessaging.v1.CampaignProto$ThickContent$PayloadCase;
import com.moloco.sdk.acm.db.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.flowable.OooO0OO;
import io.reactivex.internal.operators.flowable.SJowARcXwM;
import io.reactivex.internal.operators.flowable.cWbN6pumKk;
import io.reactivex.internal.operators.single.HISPj7KHQ7;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OO0Ooo.C3972eyd3OXAZgV;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0o00OOO.C4773BsUTWEAMAI;
import oOOO0O0O.o0o00OOO.C4776OooO00o;
import oOOO0O0O.o0o00OOO.C4777OooO0O0;
import oOOO0O0O.o0o00OOO.C4778OooO0OO;
import oOOO0O0O.o0o00OOO.C4779OooO0Oo;
import oOOO0O0O.o0o00OOO.C4781OooO0o0;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.o0o00oOO.C5568OooO0o0;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7782OooO00o;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7894BsUTWEAMAI;
import oOOO0O0O.oO0Oo0O.C7906cWbN6pumKk;
import oOOO0O0O.oO0Oo0o.C7911DxDJysLV5r;
import oOOO0O0O.oO0Oo0o.C7917OooO0o;
import oOOO0O0O.oO0Oo0o.C7920R7N8DF4OVS;
import oOOO0O0O.oO0Oo0o.C7923cWbN6pumKk;
import oOOO0O0O.oO0Oo0o0.C7925OooO0Oo;
import oOOO0O0O.oO0Oo0o0.C7927OooO0oO;
import oOOO0O0O.oO0Oo0o0.OooO00o;
import oOOO0O0O.oO0Oo0o0.OooOOO;
import oOOO0O0O.oO0OoO.DxDJysLV5r;
import oOOO0O0O.oO0OoO.eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;

@FirebaseAppScope
public class InAppMessageStreamManager {
    public static final String ON_FOREGROUND = "ON_FOREGROUND";
    private final AbtIntegrationHelper abtIntegrationHelper;
    private final AnalyticsEventsManager analyticsEventsManager;
    private final ApiClient apiClient;
    private final C7812HISPj7KHQ7 appForegroundEventFlowable;
    private final RateLimit appForegroundRateLimit;
    @Blocking
    private final Executor blockingExecutor;
    private final CampaignCacheClient campaignCacheClient;
    private final Clock clock;
    private final DataCollectionHelper dataCollectionHelper;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final ImpressionStorageClient impressionStorageClient;
    private final C7812HISPj7KHQ7 programmaticTriggerEventFlowable;
    private final RateLimiterClient rateLimiterClient;
    private final Schedulers schedulers;
    private final TestDeviceHelper testDeviceHelper;

    /* renamed from: com.google.firebase.inappmessaging.internal.InAppMessageStreamManager$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$inappmessaging$MessagesProto$Content$MessageDetailsCase;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.google.firebase.inappmessaging.MessagesProto$Content$MessageDetailsCase[] r0 = com.google.firebase.inappmessaging.MessagesProto.Content.MessageDetailsCase.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$firebase$inappmessaging$MessagesProto$Content$MessageDetailsCase = r0
                com.google.firebase.inappmessaging.MessagesProto$Content$MessageDetailsCase r1 = com.google.firebase.inappmessaging.MessagesProto.Content.MessageDetailsCase.BANNER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$google$firebase$inappmessaging$MessagesProto$Content$MessageDetailsCase     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.firebase.inappmessaging.MessagesProto$Content$MessageDetailsCase r1 = com.google.firebase.inappmessaging.MessagesProto.Content.MessageDetailsCase.IMAGE_ONLY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$google$firebase$inappmessaging$MessagesProto$Content$MessageDetailsCase     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.firebase.inappmessaging.MessagesProto$Content$MessageDetailsCase r1 = com.google.firebase.inappmessaging.MessagesProto.Content.MessageDetailsCase.MODAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$google$firebase$inappmessaging$MessagesProto$Content$MessageDetailsCase     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.firebase.inappmessaging.MessagesProto$Content$MessageDetailsCase r1 = com.google.firebase.inappmessaging.MessagesProto.Content.MessageDetailsCase.CARD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.inappmessaging.internal.InAppMessageStreamManager.AnonymousClass1.<clinit>():void");
        }
    }

    public InAppMessageStreamManager(@AppForeground C7812HISPj7KHQ7 hISPj7KHQ7, @ProgrammaticTrigger C7812HISPj7KHQ7 hISPj7KHQ72, CampaignCacheClient campaignCacheClient2, Clock clock2, ApiClient apiClient2, AnalyticsEventsManager analyticsEventsManager2, Schedulers schedulers2, ImpressionStorageClient impressionStorageClient2, RateLimiterClient rateLimiterClient2, @AppForeground RateLimit rateLimit, TestDeviceHelper testDeviceHelper2, FirebaseInstallationsApi firebaseInstallationsApi, DataCollectionHelper dataCollectionHelper2, AbtIntegrationHelper abtIntegrationHelper2, @Blocking Executor executor) {
        this.appForegroundEventFlowable = hISPj7KHQ7;
        this.programmaticTriggerEventFlowable = hISPj7KHQ72;
        this.campaignCacheClient = campaignCacheClient2;
        this.clock = clock2;
        this.apiClient = apiClient2;
        this.analyticsEventsManager = analyticsEventsManager2;
        this.schedulers = schedulers2;
        this.impressionStorageClient = impressionStorageClient2;
        this.rateLimiterClient = rateLimiterClient2;
        this.appForegroundRateLimit = rateLimit;
        this.testDeviceHelper = testDeviceHelper2;
        this.dataCollectionHelper = dataCollectionHelper2;
        this.firebaseInstallations = firebaseInstallationsApi;
        this.abtIntegrationHelper = abtIntegrationHelper2;
        this.blockingExecutor = executor;
    }

    public static C5567OooO0o cacheExpiringResponse() {
        C5568OooO0o0 R7N8DF4OVS = C5567OooO0o.R7N8DF4OVS();
        R7N8DF4OVS.HISPj7KHQ7(1);
        return (C5567OooO0o) R7N8DF4OVS.build();
    }

    /* access modifiers changed from: private */
    public static int compareByPriority(C5556R7N8DF4OVS r7n8df4ovs, C5556R7N8DF4OVS r7n8df4ovs2) {
        if (r7n8df4ovs.DxDJysLV5r() && !r7n8df4ovs2.DxDJysLV5r()) {
            return -1;
        }
        if (!r7n8df4ovs2.DxDJysLV5r() || r7n8df4ovs.DxDJysLV5r()) {
            return Integer.compare(r7n8df4ovs.R7N8DF4OVS().getValue(), r7n8df4ovs2.R7N8DF4OVS().getValue());
        }
        return 1;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean containsTriggeringCondition(java.lang.String r3, oOOO0O0O.o0o00oO.C5556R7N8DF4OVS r4) {
        /*
            boolean r0 = isAppForegroundEvent((java.lang.String) r3)
            r1 = 1
            if (r0 == 0) goto L_0x000e
            boolean r0 = r4.DxDJysLV5r()
            if (r0 == 0) goto L_0x000e
            return r1
        L_0x000e:
            oOOO0O0O.o0o00oo0.OoooOOo r4 = r4.cWbN6pumKk()
            java.util.Iterator r4 = r4.iterator()
        L_0x0016:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0045
            java.lang.Object r0 = r4.next()
            com.google.firebase.inappmessaging.CommonTypesProto$TriggeringCondition r0 = (com.google.firebase.inappmessaging.CommonTypesProto.TriggeringCondition) r0
            boolean r2 = hasFiamTrigger(r0, r3)
            if (r2 != 0) goto L_0x002e
            boolean r0 = hasAnalyticsTrigger(r0, r3)
            if (r0 == 0) goto L_0x0016
        L_0x002e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "The event "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = " is contained in the list of triggers"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.google.firebase.inappmessaging.internal.Logging.logd(r3)
            return r1
        L_0x0045:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.inappmessaging.internal.InAppMessageStreamManager.containsTriggeringCondition(java.lang.String, oOOO0O0O.o0o00oO.R7N8DF4OVS):boolean");
    }

    /* access modifiers changed from: private */
    /* renamed from: getContentIfNotRateLimited */
    public C7798OyIbF7L6XB lambda$createFirebaseInAppMessageStream$12(String str, C5556R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs.DxDJysLV5r() || !isAppForegroundEvent(str)) {
            return C7798OyIbF7L6XB.HISPj7KHQ7(r7n8df4ovs);
        }
        C7795OooOOOO isRateLimited = this.rateLimiterClient.isRateLimited(this.appForegroundRateLimit);
        C4430OooOo0 oooOo0 = new C4430OooOo0(26);
        isRateLimited.getClass();
        return new C7920R7N8DF4OVS(new C7923cWbN6pumKk(new HISPj7KHQ7(new eyd3OXAZgV(1, isRateLimited, oooOo0), new R7N8DF4OVS(new DxDJysLV5r(), 7)), new C4776OooO00o(1)), new C4779OooO0Oo(r7n8df4ovs, 1), 1);
    }

    /* access modifiers changed from: private */
    /* renamed from: getTriggeredInAppMessageMaybe */
    public C7798OyIbF7L6XB lambda$createFirebaseInAppMessageStream$14(String str, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, C7867SJowARcXwM sJowARcXwM3, C5567OooO0o oooO0o) {
        C6147OoooOOo BsUTWEAMAI = oooO0o.BsUTWEAMAI();
        int i = C7778BsUTWEAMAI.o0000OO0;
        C7880Wja3o2vx62.Wja3o2vx62(BsUTWEAMAI, "source is null");
        C7927OooO0oO oooO0oO = new C7927OooO0oO(new OooO0OO(new C7927OooO0oO(new C7927OooO0oO(new SJowARcXwM(BsUTWEAMAI, 1), new C4777OooO0O0(this, 2), 0), new com.facebook.SJowARcXwM(str), 0).HISPj7KHQ7(sJowARcXwM).HISPj7KHQ7(sJowARcXwM2).HISPj7KHQ7(sJowARcXwM3), ArrayListSupplier.asCallable()), new C3471R7N8DF4OVS(new C6937OooO0Oo(27), 11), 1);
        int i2 = C7778BsUTWEAMAI.o0000OO0;
        C7880Wja3o2vx62.eyd3OXAZgV(i2, "bufferSize");
        return new io.reactivex.internal.operators.maybe.DxDJysLV5r(new oOOO0O0O.oO0Oo0o0.OooO0OO(new cWbN6pumKk(oooO0oO, i2)), new C4781OooO0o0(this, str, 0), 0);
    }

    private static boolean hasAnalyticsTrigger(CommonTypesProto.TriggeringCondition triggeringCondition, String str) {
        return triggeringCondition.getEvent().getName().equals(str);
    }

    private static boolean hasFiamTrigger(CommonTypesProto.TriggeringCondition triggeringCondition, String str) {
        return triggeringCondition.getFiamTrigger().toString().equals(str);
    }

    private static boolean isActive(Clock clock2, C5556R7N8DF4OVS r7n8df4ovs) {
        long j;
        long j2;
        if (r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.VANILLA_PAYLOAD)) {
            j2 = r7n8df4ovs.SJowARcXwM().DxDJysLV5r();
            j = r7n8df4ovs.SJowARcXwM().Wja3o2vx62();
        } else if (!r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.EXPERIMENTAL_PAYLOAD)) {
            return false;
        } else {
            j2 = r7n8df4ovs.eyd3OXAZgV().DxDJysLV5r();
            j = r7n8df4ovs.eyd3OXAZgV().Wja3o2vx62();
        }
        long now = clock2.now();
        return now > j2 && now < j;
    }

    public static boolean isAppForegroundEvent(CommonTypesProto.TriggeringCondition triggeringCondition) {
        return triggeringCondition.getFiamTrigger().toString().equals(ON_FOREGROUND);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ C5556R7N8DF4OVS lambda$createFirebaseInAppMessageStream$10(C5556R7N8DF4OVS r7n8df4ovs, Boolean bool) throws Exception {
        return r7n8df4ovs;
    }

    /* access modifiers changed from: private */
    public C7798OyIbF7L6XB lambda$createFirebaseInAppMessageStream$11(C5556R7N8DF4OVS r7n8df4ovs) throws Exception {
        if (r7n8df4ovs.DxDJysLV5r()) {
            return C7798OyIbF7L6XB.HISPj7KHQ7(r7n8df4ovs);
        }
        C7795OooOOOO isImpressed = this.impressionStorageClient.isImpressed(r7n8df4ovs);
        C4776OooO00o oooO00o = new C4776OooO00o(6);
        isImpressed.getClass();
        return new C7920R7N8DF4OVS(new C7923cWbN6pumKk(new eyd3OXAZgV(1, new HISPj7KHQ7(new eyd3OXAZgV(0, isImpressed, oooO00o), new R7N8DF4OVS(new DxDJysLV5r(), 7)), new C4779OooO0Oo(r7n8df4ovs, 0)), new C4776OooO00o(7)), new C4779OooO0Oo(r7n8df4ovs, 2), 1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ C7798OyIbF7L6XB lambda$createFirebaseInAppMessageStream$13(C5556R7N8DF4OVS r7n8df4ovs) throws Exception {
        int i = AnonymousClass1.$SwitchMap$com$google$firebase$inappmessaging$MessagesProto$Content$MessageDetailsCase[r7n8df4ovs.getContent().getMessageDetailsCase().ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return C7798OyIbF7L6XB.HISPj7KHQ7(r7n8df4ovs);
        }
        Logging.logd("Filtering non-displayable message");
        return C7911DxDJysLV5r.o0000OO0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ C5567OooO0o lambda$createFirebaseInAppMessageStream$16(C5572R7N8DF4OVS r7n8df4ovs, InstallationIdResult installationIdResult) throws Exception {
        return this.apiClient.getFiams(installationIdResult, r7n8df4ovs);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$createFirebaseInAppMessageStream$17(C5567OooO0o oooO0o) throws Exception {
        Locale locale = Locale.US;
        int size = oooO0o.BsUTWEAMAI().size();
        Logging.logi("Successfully fetched " + size + " messages from backend");
    }

    /* access modifiers changed from: private */
    public void lambda$createFirebaseInAppMessageStream$18(C5567OooO0o oooO0o) throws Exception {
        C7780HISPj7KHQ7 clearImpressions = this.impressionStorageClient.clearImpressions(oooO0o);
        clearImpressions.getClass();
        clearImpressions.eyd3OXAZgV(new EmptyCompletableObserver());
    }

    /* access modifiers changed from: private */
    public C7798OyIbF7L6XB lambda$createFirebaseInAppMessageStream$20(C7798OyIbF7L6XB oyIbF7L6XB, C5572R7N8DF4OVS r7n8df4ovs) throws Exception {
        if (!this.dataCollectionHelper.isAutomaticDataCollectionEnabled()) {
            Logging.logi("Automatic data collection is disabled, not attempting campaign fetch from service.");
            return C7798OyIbF7L6XB.HISPj7KHQ7(cacheExpiringResponse());
        }
        C4430OooOo0 oooOo0 = new C4430OooOo0(29);
        oyIbF7L6XB.getClass();
        io.reactivex.internal.operators.maybe.DxDJysLV5r dxDJysLV5r = new io.reactivex.internal.operators.maybe.DxDJysLV5r(new C7920R7N8DF4OVS(new C7920R7N8DF4OVS(oyIbF7L6XB, oooOo0, 0), new C4784OyIbF7L6XB(0, this, r7n8df4ovs), 1), C7798OyIbF7L6XB.HISPj7KHQ7(cacheExpiringResponse()), 2);
        C4776OooO00o oooO00o = new C4776OooO00o(0);
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.DxDJysLV5r;
        C7917OooO0o oooO0o = new C7917OooO0o(new C7917OooO0o(dxDJysLV5r, oooO00o, hISPj7KHQ7), new C4777OooO0O0(this, 0), hISPj7KHQ7);
        AnalyticsEventsManager analyticsEventsManager2 = this.analyticsEventsManager;
        Objects.requireNonNull(analyticsEventsManager2);
        C7917OooO0o oooO0o2 = new C7917OooO0o(oooO0o, new C4762BsUTWEAMAI(analyticsEventsManager2, 3), hISPj7KHQ7);
        TestDeviceHelper testDeviceHelper2 = this.testDeviceHelper;
        Objects.requireNonNull(testDeviceHelper2);
        return new io.reactivex.internal.operators.maybe.DxDJysLV5r(new C7917OooO0o(new C7917OooO0o(oooO0o2, new C4762BsUTWEAMAI(testDeviceHelper2, 4), hISPj7KHQ7), hISPj7KHQ7, new C4776OooO00o(2)), new R7N8DF4OVS(C7911DxDJysLV5r.o0000OO0, 7), 1);
    }

    /* access modifiers changed from: private */
    public Wja3o2vx62 lambda$createFirebaseInAppMessageStream$21(String str) throws Exception {
        C7798OyIbF7L6XB oyIbF7L6XB = this.campaignCacheClient.get();
        C4776OooO00o oooO00o = new C4776OooO00o(8);
        oyIbF7L6XB.getClass();
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.DxDJysLV5r;
        io.reactivex.internal.operators.maybe.DxDJysLV5r dxDJysLV5r = new io.reactivex.internal.operators.maybe.DxDJysLV5r(new C7917OooO0o(new C7917OooO0o(oyIbF7L6XB, oooO00o, hISPj7KHQ7), hISPj7KHQ7, new C4776OooO00o(9)), new R7N8DF4OVS(C7911DxDJysLV5r.o0000OO0, 7), 1);
        C4777OooO0O0 oooO0O0 = new C4777OooO0O0(this, 3);
        C3972eyd3OXAZgV eyd3oxazgv = r0;
        C4777OooO0O0 oooO0O02 = oooO0O0;
        C3972eyd3OXAZgV eyd3oxazgv2 = new C3972eyd3OXAZgV(this, str, new C4777OooO0O0(this, 4), new C4781OooO0o0(this, str, 1), new C4776OooO00o(10), 2);
        C7798OyIbF7L6XB allImpressions = this.impressionStorageClient.getAllImpressions();
        C4430OooOo0 oooOo0 = new C4430OooOo0(27);
        allImpressions.getClass();
        C7917OooO0o oooO0o = new C7917OooO0o(allImpressions, hISPj7KHQ7, oooOo0);
        C5572R7N8DF4OVS DxDJysLV5r = C5572R7N8DF4OVS.DxDJysLV5r();
        C7880Wja3o2vx62.Wja3o2vx62(DxDJysLV5r, "defaultItem is null");
        io.reactivex.internal.operators.maybe.DxDJysLV5r dxDJysLV5r2 = new io.reactivex.internal.operators.maybe.DxDJysLV5r(new io.reactivex.internal.operators.maybe.DxDJysLV5r(oooO0o, C7798OyIbF7L6XB.HISPj7KHQ7(DxDJysLV5r), 2), new R7N8DF4OVS(C7798OyIbF7L6XB.HISPj7KHQ7(C5572R7N8DF4OVS.DxDJysLV5r()), 7), 1);
        C7798OyIbF7L6XB taskToMaybe = taskToMaybe(this.firebaseInstallations.getId(), this.blockingExecutor);
        C7798OyIbF7L6XB taskToMaybe2 = taskToMaybe(this.firebaseInstallations.getToken(false), this.blockingExecutor);
        C4430OooOo0 oooOo02 = new C4430OooOo0(28);
        C7880Wja3o2vx62.Wja3o2vx62(taskToMaybe, "source1 is null");
        C7880Wja3o2vx62.Wja3o2vx62(taskToMaybe2, "source2 is null");
        C3471R7N8DF4OVS r7n8df4ovs = new C3471R7N8DF4OVS(oooOo02, 10);
        io.reactivex.internal.operators.maybe.cWbN6pumKk cwbn6pumkk = new io.reactivex.internal.operators.maybe.cWbN6pumKk(new C7784OooO0OO[]{taskToMaybe, taskToMaybe2}, r7n8df4ovs);
        C7793OooOOO io2 = this.schedulers.io();
        C7880Wja3o2vx62.Wja3o2vx62(io2, "scheduler is null");
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(28, this, new io.reactivex.internal.operators.maybe.BsUTWEAMAI(cwbn6pumkk, io2, 0));
        if (shouldIgnoreCache(str)) {
            boolean isDeviceInTestMode = this.testDeviceHelper.isDeviceInTestMode();
            boolean isAppInstallFresh = this.testDeviceHelper.isAppInstallFresh();
            Logging.logi("Forcing fetch from service rather than cache. Test Device: " + isDeviceInTestMode + " | App Fresh Install: " + isAppInstallFresh);
            return new io.reactivex.internal.operators.maybe.R7N8DF4OVS(new io.reactivex.internal.operators.maybe.DxDJysLV5r(new io.reactivex.internal.operators.maybe.DxDJysLV5r(dxDJysLV5r2, bsUTWEAMAI, 0), eyd3oxazgv, 0));
        }
        Logging.logd("Attempting to fetch campaigns using cache");
        return new io.reactivex.internal.operators.maybe.R7N8DF4OVS(new io.reactivex.internal.operators.maybe.DxDJysLV5r(new io.reactivex.internal.operators.maybe.DxDJysLV5r(dxDJysLV5r, new C7917OooO0o(new io.reactivex.internal.operators.maybe.DxDJysLV5r(dxDJysLV5r2, bsUTWEAMAI, 0), oooO0O02, hISPj7KHQ7), 2), eyd3oxazgv, 0));
    }

    /* access modifiers changed from: private */
    public void lambda$createFirebaseInAppMessageStream$6(C5567OooO0o oooO0o) throws Exception {
        new io.reactivex.internal.operators.completable.HISPj7KHQ7(new C7906cWbN6pumKk(this.campaignCacheClient.put(oooO0o).Wja3o2vx62(new C4773BsUTWEAMAI(2)), new C4776OooO00o(4), C7880Wja3o2vx62.eyd3OXAZgV), new C4776OooO00o(5), 1).eyd3OXAZgV(new EmptyCompletableObserver());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$createFirebaseInAppMessageStream$9(Boolean bool) throws Exception {
        return !bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getContentIfNotRateLimited$23(Boolean bool) throws Exception {
        return !bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ C5556R7N8DF4OVS lambda$getContentIfNotRateLimited$24(C5556R7N8DF4OVS r7n8df4ovs, Boolean bool) throws Exception {
        return r7n8df4ovs;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getTriggeredInAppMessageMaybe$25(C5556R7N8DF4OVS r7n8df4ovs) throws Exception {
        return this.testDeviceHelper.isDeviceInTestMode() || isActive(this.clock, r7n8df4ovs);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$taskToMaybe$28(C7782OooO00o oooO00o, Object obj) {
        oooO00o.onSuccess(obj);
        oooO00o.onComplete();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$taskToMaybe$29(C7782OooO00o oooO00o, Exception exc) {
        oooO00o.onError(exc);
        oooO00o.onComplete();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$taskToMaybe$30(Task task, Executor executor, C7782OooO00o oooO00o) throws Exception {
        task.addOnSuccessListener(executor, new C4778OooO0OO(oooO00o));
        task.addOnFailureListener(executor, (OnFailureListener) new C4778OooO0OO(oooO00o));
    }

    /* access modifiers changed from: private */
    public static void logImpressionStatus(C5556R7N8DF4OVS r7n8df4ovs, Boolean bool) {
        if (r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.VANILLA_PAYLOAD)) {
            String eyd3OXAZgV = r7n8df4ovs.SJowARcXwM().eyd3OXAZgV();
            Logging.logi("Already impressed campaign " + eyd3OXAZgV + " ? : " + bool);
        } else if (r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.EXPERIMENTAL_PAYLOAD)) {
            String eyd3OXAZgV2 = r7n8df4ovs.eyd3OXAZgV().eyd3OXAZgV();
            Logging.logi("Already impressed experiment " + eyd3OXAZgV2 + " ? : " + bool);
        }
    }

    private boolean shouldIgnoreCache(String str) {
        return this.testDeviceHelper.isAppInstallFresh() ? isAppForegroundEvent(str) : this.testDeviceHelper.isDeviceInTestMode();
    }

    private static <T> C7798OyIbF7L6XB taskToMaybe(Task<T> task, @Blocking Executor executor) {
        return new io.reactivex.internal.operators.maybe.HISPj7KHQ7(new BsUTWEAMAI(29, task, executor));
    }

    /* access modifiers changed from: private */
    /* renamed from: triggeredInAppMessage */
    public C7798OyIbF7L6XB lambda$getTriggeredInAppMessageMaybe$27(C5556R7N8DF4OVS r7n8df4ovs, String str) {
        String str2;
        String str3;
        boolean equals = r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.VANILLA_PAYLOAD);
        C7911DxDJysLV5r dxDJysLV5r = C7911DxDJysLV5r.o0000OO0;
        if (equals) {
            str3 = r7n8df4ovs.SJowARcXwM().getCampaignId();
            str2 = r7n8df4ovs.SJowARcXwM().eyd3OXAZgV();
        } else if (!r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.EXPERIMENTAL_PAYLOAD)) {
            return dxDJysLV5r;
        } else {
            str3 = r7n8df4ovs.eyd3OXAZgV().getCampaignId();
            str2 = r7n8df4ovs.eyd3OXAZgV().eyd3OXAZgV();
            if (!r7n8df4ovs.DxDJysLV5r()) {
                this.abtIntegrationHelper.setExperimentActive(r7n8df4ovs.eyd3OXAZgV().R7N8DF4OVS());
            }
        }
        InAppMessage decode = ProtoMarshallerClient.decode(r7n8df4ovs.getContent(), str3, str2, r7n8df4ovs.DxDJysLV5r(), r7n8df4ovs.Wja3o2vx62());
        return decode.getMessageType().equals(MessageType.UNSUPPORTED) ? dxDJysLV5r : C7798OyIbF7L6XB.HISPj7KHQ7(new TriggeredInAppMessage(decode, str));
    }

    /* access modifiers changed from: private */
    public static boolean validIID(InstallationIdResult installationIdResult) {
        return !TextUtils.isEmpty(installationIdResult.installationId()) && !TextUtils.isEmpty(installationIdResult.installationTokenResult().getToken());
    }

    public C7778BsUTWEAMAI createFirebaseInAppMessageStream() {
        C7778BsUTWEAMAI bsUTWEAMAI;
        C7778BsUTWEAMAI bsUTWEAMAI2;
        C7812HISPj7KHQ7 hISPj7KHQ7 = this.appForegroundEventFlowable;
        C7812HISPj7KHQ7 analyticsEventsFlowable = this.analyticsEventsManager.getAnalyticsEventsFlowable();
        C7812HISPj7KHQ7 hISPj7KHQ72 = this.programmaticTriggerEventFlowable;
        int i = C7778BsUTWEAMAI.o0000OO0;
        C7880Wja3o2vx62.Wja3o2vx62(hISPj7KHQ7, "source1 is null");
        C7880Wja3o2vx62.Wja3o2vx62(analyticsEventsFlowable, "source2 is null");
        C7880Wja3o2vx62.Wja3o2vx62(hISPj7KHQ72, "source3 is null");
        SJowARcXwM sJowARcXwM = new SJowARcXwM(new Wja3o2vx62[]{hISPj7KHQ7, analyticsEventsFlowable, hISPj7KHQ72}, 0);
        C7678HISPj7KHQ7 hISPj7KHQ73 = C7880Wja3o2vx62.HISPj7KHQ7;
        C7880Wja3o2vx62.eyd3OXAZgV(3, "maxConcurrency");
        int i2 = C7778BsUTWEAMAI.o0000OO0;
        C7880Wja3o2vx62.eyd3OXAZgV(i2, "bufferSize");
        if (sJowARcXwM instanceof C7894BsUTWEAMAI) {
            Object call = ((C7894BsUTWEAMAI) sJowARcXwM).call();
            bsUTWEAMAI = call == null ? C7925OooO0Oo.o0000OO : new OooOOO(call, hISPj7KHQ73);
        } else {
            bsUTWEAMAI = new io.reactivex.internal.operators.flowable.BsUTWEAMAI(sJowARcXwM, i2);
        }
        OooO00o oooO00o = new OooO00o(bsUTWEAMAI, new C4776OooO00o(3));
        C7793OooOOO io2 = this.schedulers.io();
        C7880Wja3o2vx62.Wja3o2vx62(io2, "scheduler is null");
        C7880Wja3o2vx62.eyd3OXAZgV(i2, "bufferSize");
        io.reactivex.internal.operators.flowable.R7N8DF4OVS r7n8df4ovs = new io.reactivex.internal.operators.flowable.R7N8DF4OVS(oooO00o, io2, i2);
        C4777OooO0O0 oooO0O0 = new C4777OooO0O0(this, 1);
        C7880Wja3o2vx62.eyd3OXAZgV(2, "prefetch");
        if (r7n8df4ovs instanceof C7894BsUTWEAMAI) {
            Object call2 = ((C7894BsUTWEAMAI) r7n8df4ovs).call();
            bsUTWEAMAI2 = call2 == null ? C7925OooO0Oo.o0000OO : new OooOOO(call2, oooO0O0);
        } else {
            bsUTWEAMAI2 = new io.reactivex.internal.operators.flowable.HISPj7KHQ7(r7n8df4ovs, oooO0O0, ErrorMode.IMMEDIATE);
        }
        C7793OooOOO mainThread = this.schedulers.mainThread();
        C7880Wja3o2vx62.Wja3o2vx62(mainThread, "scheduler is null");
        C7880Wja3o2vx62.eyd3OXAZgV(i2, "bufferSize");
        return new io.reactivex.internal.operators.flowable.R7N8DF4OVS(bsUTWEAMAI2, mainThread, i2);
    }

    public static boolean isAppForegroundEvent(String str) {
        return str.equals(ON_FOREGROUND);
    }
}
