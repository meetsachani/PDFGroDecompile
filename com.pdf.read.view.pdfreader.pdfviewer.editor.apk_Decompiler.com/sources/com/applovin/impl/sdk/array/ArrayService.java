package com.applovin.impl.sdk.array;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback;
import com.applovin.array.apphub.aidl.IAppHubService;
import com.applovin.impl.b;
import com.applovin.impl.k0;
import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.impl.q2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public class ArrayService extends IAppHubDirectDownloadServiceCallback.Stub {
    public static final String DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED = "APP_DETAILS_DISMISSED";
    public static final String DIRECT_DOWNLOAD_EVENT_APP_DETAILS_SHOWN = "APP_DETAILS_SHOWN";
    public static final String KEY_AD_TOKEN = "ad_token";
    private static final int MAX_RECONNECT_RETRY_COUNT = 3;
    private static final String SERVICE_INTENT_CLASS_NAME = "com.applovin.oem.am.android.external.AppHubService";
    private static final String SERVICE_INTENT_FILTER_ACTION = "com.applovin.am.intent.action.APPHUB_SERVICE";
    private static final String TAG = "ArrayService";
    private String appHubPackageName;
    /* access modifiers changed from: private */
    public IAppHubService appHubService;
    private final Intent appHubServiceIntent;
    private long appHubVersionCode = -1;
    /* access modifiers changed from: private */
    public DirectDownloadState currentDownloadState;
    private int currentRetryCount;
    private final ArrayDataCollector dataCollector;
    private Boolean isDirectDownloadEnabled;
    /* access modifiers changed from: private */
    public final o logger;
    private final int minVersionCodeWithGenericEventsSupport;
    private String randomUserToken;
    private final k sdk;

    public interface DirectDownloadListener {
        void onEvent(String str, Bundle bundle);

        void onFailure();
    }

    public static class DirectDownloadState {
        /* access modifiers changed from: private */
        public final String adToken;
        /* access modifiers changed from: private */
        public final AtomicBoolean errorCallbackInvoked = new AtomicBoolean();
        /* access modifiers changed from: private */
        public final DirectDownloadListener listener;
        /* access modifiers changed from: private */
        public final Bundle parameters;

        public DirectDownloadState(String str, Bundle bundle, DirectDownloadListener directDownloadListener) {
            this.adToken = str;
            this.parameters = bundle;
            this.listener = directDownloadListener;
        }

        public boolean canEqual(Object obj) {
            return obj instanceof DirectDownloadState;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DirectDownloadState)) {
                return false;
            }
            DirectDownloadState directDownloadState = (DirectDownloadState) obj;
            if (!directDownloadState.canEqual(this)) {
                return false;
            }
            AtomicBoolean errorCallbackInvoked2 = getErrorCallbackInvoked();
            AtomicBoolean errorCallbackInvoked3 = directDownloadState.getErrorCallbackInvoked();
            if (errorCallbackInvoked2 != null ? !errorCallbackInvoked2.equals(errorCallbackInvoked3) : errorCallbackInvoked3 != null) {
                return false;
            }
            String adToken2 = getAdToken();
            String adToken3 = directDownloadState.getAdToken();
            if (adToken2 != null ? !adToken2.equals(adToken3) : adToken3 != null) {
                return false;
            }
            Bundle parameters2 = getParameters();
            Bundle parameters3 = directDownloadState.getParameters();
            if (parameters2 != null ? !parameters2.equals(parameters3) : parameters3 != null) {
                return false;
            }
            DirectDownloadListener listener2 = getListener();
            DirectDownloadListener listener3 = directDownloadState.getListener();
            return listener2 != null ? listener2.equals(listener3) : listener3 == null;
        }

        public String getAdToken() {
            return this.adToken;
        }

        public AtomicBoolean getErrorCallbackInvoked() {
            return this.errorCallbackInvoked;
        }

        public DirectDownloadListener getListener() {
            return this.listener;
        }

        public Bundle getParameters() {
            return this.parameters;
        }

        public int hashCode() {
            AtomicBoolean errorCallbackInvoked2 = getErrorCallbackInvoked();
            int i = 43;
            int hashCode = errorCallbackInvoked2 == null ? 43 : errorCallbackInvoked2.hashCode();
            String adToken2 = getAdToken();
            int hashCode2 = ((hashCode + 59) * 59) + (adToken2 == null ? 43 : adToken2.hashCode());
            Bundle parameters2 = getParameters();
            int hashCode3 = (hashCode2 * 59) + (parameters2 == null ? 43 : parameters2.hashCode());
            DirectDownloadListener listener2 = getListener();
            int i2 = hashCode3 * 59;
            if (listener2 != null) {
                i = listener2.hashCode();
            }
            return i2 + i;
        }

        public String toString() {
            return "ArrayService.DirectDownloadState(errorCallbackInvoked=" + getErrorCallbackInvoked() + ", adToken=" + getAdToken() + ", parameters=" + getParameters() + ", listener=" + getListener() + ")";
        }
    }

    public ArrayService(final k kVar) {
        this.sdk = kVar;
        this.logger = kVar.O();
        this.dataCollector = new ArrayDataCollector(kVar);
        Intent createAppHubServiceIntent = createAppHubServiceIntent();
        this.appHubServiceIntent = createAppHubServiceIntent;
        this.minVersionCodeWithGenericEventsSupport = ((Integer) kVar.a(l4.d0)).intValue();
        if (createAppHubServiceIntent != null) {
            bindAppHubService();
        }
        kVar.e().a(new b() {
            public void onActivityStopped(Activity activity) {
                DirectDownloadState access$000 = ArrayService.this.currentDownloadState;
                if (ArrayService.this.appHubService != null && access$000 != null) {
                    try {
                        o unused = ArrayService.this.logger;
                        if (o.a()) {
                            ArrayService.this.logger.a(ArrayService.TAG, "Dismissing Direct Download Activity");
                        }
                        ArrayService.this.appHubService.dismissDirectDownloadAppDetails(access$000.adToken);
                        access$000.listener.onEvent(ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED, ArrayService.this.createBaseExtras(access$000.adToken));
                        DirectDownloadState unused2 = ArrayService.this.currentDownloadState = null;
                    } catch (RemoteException e) {
                        o unused3 = ArrayService.this.logger;
                        if (o.a()) {
                            ArrayService.this.logger.a(ArrayService.TAG, "Failed dismiss Direct Download Activity", e);
                        }
                        kVar.E().a(ArrayService.TAG, "dismissDirectDownloadActivity", (Throwable) e, ArrayService.this.getHealthEventExtraParameters());
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void bindAppHubService() {
        if (this.currentRetryCount <= 3) {
            if (o.a()) {
                this.logger.a(TAG, "Attempting connection to App Hub service...");
            }
            int i = 1;
            this.currentRetryCount++;
            try {
                if (k0.c()) {
                    i = 513;
                }
                if (!k.o().bindService(this.appHubServiceIntent, new ServiceConnection() {
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        o unused = ArrayService.this.logger;
                        if (o.a()) {
                            o access$200 = ArrayService.this.logger;
                            access$200.a(ArrayService.TAG, "Connection successful: " + componentName);
                        }
                        IAppHubService unused2 = ArrayService.this.appHubService = IAppHubService.Stub.asInterface(iBinder);
                    }

                    public void onServiceDisconnected(ComponentName componentName) {
                        o unused = ArrayService.this.logger;
                        if (o.a()) {
                            o access$200 = ArrayService.this.logger;
                            access$200.b(ArrayService.TAG, "Service disconnected: " + componentName);
                        }
                        IAppHubService unused2 = ArrayService.this.appHubService = null;
                        o unused3 = ArrayService.this.logger;
                        if (o.a()) {
                            ArrayService.this.logger.b(ArrayService.TAG, "Retrying...");
                        }
                        ArrayService.this.bindAppHubService();
                    }
                }, i) && o.a()) {
                    this.logger.k(TAG, "App Hub not available");
                }
            } catch (Throwable th) {
                if (o.a()) {
                    this.logger.a(TAG, "Failed to bind to service", th);
                }
                this.sdk.E().a(TAG, "bindAppHubService", th, (Map) getHealthEventExtraParameters());
            }
        } else if (o.a()) {
            this.logger.k(TAG, "Exceeded maximum retry count");
        }
    }

    private Intent createAppHubServiceIntent() {
        Intent intent = new Intent(SERVICE_INTENT_FILTER_ACTION);
        List<ResolveInfo> queryIntentServices = k.o().getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
            String str = queryIntentServices.get(0).serviceInfo.packageName;
            this.appHubPackageName = str;
            intent.setClassName(str, SERVICE_INTENT_CLASS_NAME);
            return intent;
        } else if (!o.a()) {
            return null;
        } else {
            this.logger.k(TAG, "App Hub not available");
            return null;
        }
    }

    /* access modifiers changed from: private */
    public Bundle createBaseExtras(String str) {
        Bundle bundle = new Bundle();
        BundleUtils.putString(KEY_AD_TOKEN, str, bundle);
        return bundle;
    }

    /* access modifiers changed from: private */
    public Map<String, String> getHealthEventExtraParameters() {
        HashMap hashMap = new HashMap(2);
        CollectionUtils.putStringIfValid("array_version_code", String.valueOf(getAppHubVersionCode()), hashMap);
        CollectionUtils.putStringIfValid("array_sdk_package_name", getAppHubPackageName(), hashMap);
        return hashMap;
    }

    private void handleEvent(String str, Bundle bundle) {
        DirectDownloadState directDownloadState = this.currentDownloadState;
        if (directDownloadState != null) {
            if (!directDownloadState.adToken.equalsIgnoreCase(bundle.getString(KEY_AD_TOKEN))) {
                String OooO00o = OooOOO0.OooO00o("Ignoring event (", str, ") for mismatched token.");
                if (o.a()) {
                    this.logger.a(TAG, OooO00o);
                }
                Map<String, String> healthEventExtraParameters = getHealthEventExtraParameters();
                healthEventExtraParameters.put("source", "ArrayService:handleEvent");
                healthEventExtraParameters.put("details", OooO00o);
                this.sdk.E().d(y1.E0, (Map) healthEventExtraParameters);
                return;
            }
            directDownloadState.listener.onEvent(str, bundle);
            if (DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED.equals(str)) {
                this.currentDownloadState = null;
            }
        }
    }

    private boolean shouldUseGenericDirectDownloadEvent() {
        return this.minVersionCodeWithGenericEventsSupport >= 0 && getAppHubVersionCode() >= ((long) this.minVersionCodeWithGenericEventsSupport);
    }

    public void collectAppHubData() {
        if (isAppHubInstalled()) {
            if (o.a()) {
                this.logger.a(TAG, "Collecting data...");
            }
            if (this.isDirectDownloadEnabled == null && ((Boolean) this.sdk.a(l4.a0)).booleanValue()) {
                this.isDirectDownloadEnabled = this.dataCollector.collectDirectDownloadEnabled(this.appHubService);
            }
            if (this.appHubVersionCode == -1 && ((Boolean) this.sdk.a(l4.Z)).booleanValue()) {
                this.appHubVersionCode = this.dataCollector.collectAppHubVersionCode(this.appHubService);
            }
            if (TextUtils.isEmpty(this.randomUserToken) && ((Boolean) this.sdk.a(l4.b0)).booleanValue()) {
                this.randomUserToken = this.dataCollector.collectRandomUserToken(this.appHubService);
            }
        }
    }

    public String getAppHubPackageName() {
        return this.appHubPackageName;
    }

    public long getAppHubVersionCode() {
        return this.appHubVersionCode;
    }

    public Boolean getIsDirectDownloadEnabled() {
        return this.isDirectDownloadEnabled;
    }

    public String getJavaScript(String str, Bundle bundle) {
        JSONObject jSONObject = BundleUtils.toJSONObject(bundle);
        return "javascript:al_onDirectDownloadEvent('" + str + "'," + jSONObject + ");";
    }

    public String getRandomUserToken() {
        return this.randomUserToken;
    }

    public boolean isAppHubInstalled() {
        return this.appHubService != null;
    }

    public void maybeSendAdEvent(q2 q2Var, String str) {
        IAppHubService iAppHubService;
        if (((Boolean) this.sdk.a(l4.c0)).booleanValue() && (iAppHubService = this.appHubService) != null && l3.b((Object) q2Var)) {
            if (o.a()) {
                o oVar = this.logger;
                oVar.a(TAG, "Sending ad event: " + str + " for ad: " + q2Var);
            }
            Bundle bundle = new Bundle();
            BundleUtils.putString("sdk_version", AppLovinSdk.VERSION, bundle);
            BundleUtils.putString(FirebaseAnalytics.Param.AD_FORMAT, q2Var.getFormat().getLabel(), bundle);
            Bundle B = q2Var.B();
            if (B != null) {
                bundle.putAll(B);
            }
            try {
                iAppHubService.onAdSdkEvent(str, bundle);
            } catch (Throwable th) {
                if (o.a()) {
                    o oVar2 = this.logger;
                    oVar2.a(TAG, "Failed to send ad event: " + str, th);
                }
                Map map = CollectionUtils.map("name", str);
                map.putAll(getHealthEventExtraParameters());
                this.sdk.E().a(TAG, "failedToSendAdEvent", th, map);
            }
        }
    }

    public void onAppDetailsDismissed(String str) {
        if (o.a()) {
            this.logger.a(TAG, "App details dismissed");
        }
        if (!shouldUseGenericDirectDownloadEvent()) {
            handleEvent(DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED, createBaseExtras(str));
        }
    }

    public void onAppDetailsShown(String str) {
        if (o.a()) {
            this.logger.a(TAG, "App details shown");
        }
        if (!shouldUseGenericDirectDownloadEvent()) {
            handleEvent(DIRECT_DOWNLOAD_EVENT_APP_DETAILS_SHOWN, createBaseExtras(str));
        }
    }

    public void onDownloadStarted(String str) {
        if (o.a()) {
            this.logger.a(TAG, "Download started");
        }
    }

    public void onError(String str, String str2) {
        if (o.a()) {
            o oVar = this.logger;
            oVar.b(TAG, "Encountered error: " + str2);
        }
        Map<String, String> healthEventExtraParameters = getHealthEventExtraParameters();
        CollectionUtils.putStringIfValid("error_message", str2, healthEventExtraParameters);
        this.sdk.E().d(y1.n0, (Map) healthEventExtraParameters);
        DirectDownloadState directDownloadState = this.currentDownloadState;
        if (directDownloadState != null) {
            if (!directDownloadState.adToken.equalsIgnoreCase(str)) {
                if (o.a()) {
                    this.logger.a(TAG, "Ignoring error callback for mismatched token.");
                }
                healthEventExtraParameters.put("details", "Ignoring error callback for mismatched token.");
                this.sdk.E().a(y1.E0, "ArrayService:onError", (Map) healthEventExtraParameters);
            } else if (directDownloadState.errorCallbackInvoked.compareAndSet(false, true)) {
                directDownloadState.listener.onFailure();
                this.currentDownloadState = null;
            }
        }
    }

    public void onEvent(String str, Bundle bundle) {
        if (o.a()) {
            C3038OoooO.OooOOO0("Received event: ", str, this.logger, TAG);
        }
        if (shouldUseGenericDirectDownloadEvent()) {
            handleEvent(str, bundle);
        }
    }

    public void startDirectInstallOrDownloadProcess(ArrayDirectDownloadAd arrayDirectDownloadAd, Bundle bundle, DirectDownloadListener directDownloadListener) {
        if (this.appHubService == null) {
            if (o.a()) {
                this.logger.b(TAG, "Cannot begin Direct Install / Download process - service disconnected");
            }
            directDownloadListener.onFailure();
        } else if (!arrayDirectDownloadAd.isDirectDownloadEnabled()) {
            if (o.a()) {
                this.logger.b(TAG, "Cannot begin Direct Install / Download process - missing token");
            }
            directDownloadListener.onFailure();
        } else {
            try {
                Bundle directDownloadParameters = arrayDirectDownloadAd.getDirectDownloadParameters();
                if (bundle != null) {
                    directDownloadParameters.putAll(bundle);
                }
                this.currentDownloadState = new DirectDownloadState(arrayDirectDownloadAd.getDirectDownloadToken(), directDownloadParameters, directDownloadListener);
                if (o.a()) {
                    this.logger.a(TAG, "Starting Direct Download Activity");
                }
                if (this.appHubVersionCode >= 21) {
                    this.appHubService.showDirectDownloadAppDetailsWithExtra(this.currentDownloadState.adToken, this.currentDownloadState.parameters, this);
                } else {
                    this.appHubService.showDirectDownloadAppDetails(this.currentDownloadState.adToken, this);
                }
                if (o.a()) {
                    this.logger.a(TAG, "Activity started");
                }
            } catch (Throwable th) {
                if (o.a()) {
                    this.logger.a(TAG, "Failed to execute Direct Install / Download process", th);
                }
                this.sdk.E().a(TAG, "directInstallDownload", th, (Map) getHealthEventExtraParameters());
                this.currentDownloadState = null;
                directDownloadListener.onFailure();
            }
        }
    }
}
