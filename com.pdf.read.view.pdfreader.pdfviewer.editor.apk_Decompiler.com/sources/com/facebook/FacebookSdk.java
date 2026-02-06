package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import com.facebook.GraphRequest;
import com.facebook.Profile;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.appevents.ondeviceprocessing.OnDeviceProcessingManager;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppGateKeepersManager;
import com.facebook.internal.LockOnGetVariable;
import com.facebook.internal.Logger;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class FacebookSdk {
    @NotNull
    public static final String ADVERTISER_ID_COLLECTION_ENABLED_PROPERTY = "com.facebook.sdk.AdvertiserIDCollectionEnabled";
    @NotNull
    public static final String APPLICATION_ID_PROPERTY = "com.facebook.sdk.ApplicationId";
    @NotNull
    public static final String APPLICATION_NAME_PROPERTY = "com.facebook.sdk.ApplicationName";
    @NotNull
    public static final String APP_EVENT_PREFERENCES = "com.facebook.sdk.appEventPreferences";
    @NotNull
    private static final String ATTRIBUTION_PREFERENCES = "com.facebook.sdk.attributionTracking";
    @NotNull
    public static final String AUTO_INIT_ENABLED_PROPERTY = "com.facebook.sdk.AutoInitEnabled";
    @NotNull
    public static final String AUTO_LOG_APP_EVENTS_ENABLED_PROPERTY = "com.facebook.sdk.AutoLogAppEventsEnabled";
    @NotNull
    public static final String CALLBACK_OFFSET_CHANGED_AFTER_INIT = "The callback request code offset can't be updated once the SDK is initialized. Call FacebookSdk.setCallbackRequestCodeOffset inside your Application.onCreate method";
    @NotNull
    public static final String CALLBACK_OFFSET_NEGATIVE = "The callback request code offset can't be negative.";
    @NotNull
    public static final String CALLBACK_OFFSET_PROPERTY = "com.facebook.sdk.CallbackOffset";
    @NotNull
    public static final String CLIENT_TOKEN_PROPERTY = "com.facebook.sdk.ClientToken";
    @NotNull
    public static final String CLOUDBRIDGE_SAVED_CREDENTIALS = "com.facebook.sdk.CloudBridgeSavedCredentials";
    @NotNull
    public static final String CODELESS_DEBUG_LOG_ENABLED_PROPERTY = "com.facebook.sdk.CodelessDebugLogEnabled";
    @NotNull
    public static final String DATA_PROCESSING_OPTIONS_PREFERENCES = "com.facebook.sdk.DataProcessingOptions";
    @NotNull
    public static final String DATA_PROCESSION_OPTIONS = "data_processing_options";
    @NotNull
    public static final String DATA_PROCESSION_OPTIONS_COUNTRY = "data_processing_options_country";
    @NotNull
    public static final String DATA_PROCESSION_OPTIONS_STATE = "data_processing_options_state";
    private static final int DEFAULT_CALLBACK_REQUEST_CODE_OFFSET = 64206;
    @NotNull
    public static final String FACEBOOK_COM = "facebook.com";
    @NotNull
    public static final String FB_GG = "fb.gg";
    @NotNull
    public static final String GAMING = "gaming";
    @NotNull
    public static final String INSTAGRAM = "instagram";
    @NotNull
    public static final String INSTAGRAM_COM = "instagram.com";
    @NotNull
    public static final FacebookSdk INSTANCE = new Object();
    @NotNull
    private static final ReentrantLock LOCK = new ReentrantLock();
    private static final int MAX_REQUEST_CODE_RANGE = 100;
    @NotNull
    public static final String MONITOR_ENABLED_PROPERTY = "com.facebook.sdk.MonitorEnabled";
    @NotNull
    private static final String PUBLISH_ACTIVITY_PATH = "%s/activities";
    private static final String TAG = "com.facebook.FacebookSdk";
    @NotNull
    public static final String WEB_DIALOG_THEME = "com.facebook.sdk.WebDialogTheme";
    @Nullable
    private static volatile String appClientToken;
    private static Context applicationContext;
    @Nullable
    private static volatile String applicationId;
    @Nullable
    private static volatile String applicationName;
    public static boolean bypassAppSwitch;
    private static LockOnGetVariable<File> cacheDir;
    private static int callbackRequestCodeOffset = DEFAULT_CALLBACK_REQUEST_CODE_OFFSET;
    @Nullable
    private static volatile Boolean codelessDebugLogEnabled;
    @Nullable
    private static Executor executor;
    @NotNull
    private static volatile String facebookDomain = FACEBOOK_COM;
    @NotNull
    private static String graphApiVersion = ServerProtocol.getDefaultAPIVersion();
    @NotNull
    private static GraphRequestCreator graphRequestCreator = new OyIbF7L6XB(0);
    public static boolean hasCustomTabsPrefetching;
    public static boolean ignoreAppSwitchToLoggedOut;
    @NotNull
    private static volatile String instagramDomain = INSTAGRAM_COM;
    private static volatile boolean isDebugEnabledField;
    private static boolean isFullyInitialized;
    private static boolean isLegacyTokenUpgradeSupported;
    @NotNull
    private static final HashSet<LoggingBehavior> loggingBehaviors = C8194OooOooO.OooooO0(LoggingBehavior.DEVELOPER_ERRORS);
    @NotNull
    private static AtomicLong onProgressThreshold = new AtomicLong(65536);
    @NotNull
    private static final AtomicBoolean sdkInitialized = new AtomicBoolean(false);

    public interface GraphRequestCreator {
        @NotNull
        GraphRequest createPostRequest(@Nullable AccessToken accessToken, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable GraphRequest.Callback callback);
    }

    public interface InitializeCallback {
        void onInitialized();
    }

    public static void HISPj7KHQ7(Context context, String str) {
        C8255OooO0o0.OooOOO0(str, "$applicationId");
        FacebookSdk facebookSdk = INSTANCE;
        facebookSdk.getClass();
        if (!CrashShieldHandler.isObjectCrashing(facebookSdk)) {
            try {
                AttributionIdentifiers attributionIdentifiers = AttributionIdentifiers.Companion.getAttributionIdentifiers(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences(ATTRIBUTION_PREFERENCES, 0);
                String concat = str.concat("ping");
                long j = sharedPreferences.getLong(concat, 0);
                JSONObject jSONObjectForGraphAPICall = AppEventsLoggerUtility.getJSONObjectForGraphAPICall(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, attributionIdentifiers, AppEventsLogger.Companion.getAnonymousAppDeviceGUID(context), getLimitEventAndDataUsage(context), context);
                String installReferrer = AppEventsLoggerImpl.Companion.getInstallReferrer();
                if (installReferrer != null) {
                    jSONObjectForGraphAPICall.put("install_referrer", installReferrer);
                }
                GraphRequest createPostRequest = graphRequestCreator.createPostRequest((AccessToken) null, String.format(PUBLISH_ACTIVITY_PATH, Arrays.copyOf(new Object[]{str}, 1)), jSONObjectForGraphAPICall, (GraphRequest.Callback) null);
                if (j == 0 && createPostRequest.executeAndWait().getError() == null) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putLong(concat, System.currentTimeMillis());
                    edit.apply();
                    Logger.Companion companion = Logger.Companion;
                    LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                    String str2 = TAG;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    companion.log(loggingBehavior, str2, "MOBILE_APP_INSTALL has been logged");
                }
            } catch (JSONException e) {
                throw new FacebookException("An error occurred while publishing install.", (Throwable) e);
            } catch (Exception e2) {
                Utility.logd("Facebook-publish", e2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, facebookSdk);
            }
        }
    }

    public static void Wja3o2vx62(InitializeCallback initializeCallback) {
        AccessTokenManager.Companion.getInstance().loadCurrentAccessToken();
        ProfileManager.Companion.getInstance().loadCurrentProfile();
        if (AccessToken.Companion.isCurrentAccessTokenActive()) {
            Profile.Companion companion = Profile.Companion;
            if (companion.getCurrentProfile() == null) {
                companion.fetchProfileForCurrentAccessToken();
            }
        }
        if (initializeCallback != null) {
            initializeCallback.onInitialized();
        }
        AppEventsLogger.Companion companion2 = AppEventsLogger.Companion;
        companion2.initializeLib(getApplicationContext(), applicationId);
        UserSettingsManager.logIfAutoAppLinkEnabled();
        Context applicationContext2 = getApplicationContext().getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext2, "getApplicationContext().applicationContext");
        companion2.newLogger(applicationContext2).flush();
    }

    public static final void addLoggingBehavior(@NotNull LoggingBehavior loggingBehavior) {
        C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
        HashSet<LoggingBehavior> hashSet = loggingBehaviors;
        synchronized (hashSet) {
            hashSet.add(loggingBehavior);
            INSTANCE.getClass();
            if (hashSet.contains(LoggingBehavior.GRAPH_API_DEBUG_INFO)) {
                LoggingBehavior loggingBehavior2 = LoggingBehavior.GRAPH_API_DEBUG_WARNING;
                if (!hashSet.contains(loggingBehavior2)) {
                    hashSet.add(loggingBehavior2);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void clearLoggingBehaviors() {
        HashSet<LoggingBehavior> hashSet = loggingBehaviors;
        synchronized (hashSet) {
            hashSet.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static File eyd3OXAZgV() {
        Context context = applicationContext;
        if (context != null) {
            return context.getCacheDir();
        }
        C8255OooO0o0.Ooooo00("applicationContext");
        throw null;
    }

    public static final void fullyInitialize() {
        isFullyInitialized = true;
    }

    public static final boolean getAdvertiserIDCollectionEnabled() {
        return UserSettingsManager.getAdvertiserIDCollectionEnabled();
    }

    @NotNull
    public static final Context getApplicationContext() {
        Validate.sdkInitialized();
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        C8255OooO0o0.Ooooo00("applicationContext");
        throw null;
    }

    @NotNull
    public static final String getApplicationId() {
        Validate.sdkInitialized();
        String str = applicationId;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    @Nullable
    public static final String getApplicationName() {
        Validate.sdkInitialized();
        return applicationName;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String getApplicationSignature(@org.jetbrains.annotations.Nullable android.content.Context r4) {
        /*
            java.lang.Class<com.facebook.FacebookSdk> r0 = com.facebook.FacebookSdk.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            com.facebook.internal.Validate.sdkInitialized()     // Catch:{ all -> 0x0046 }
            if (r4 != 0) goto L_0x0010
            return r2
        L_0x0010:
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch:{ all -> 0x0046 }
            if (r1 != 0) goto L_0x0017
            return r2
        L_0x0017:
            java.lang.String r4 = r4.getPackageName()     // Catch:{ all -> 0x0046 }
            r3 = 64
            android.content.pm.PackageInfo r4 = r1.getPackageInfo(r4, r3)     // Catch:{ NameNotFoundException -> 0x0048 }
            android.content.pm.Signature[] r1 = r4.signatures     // Catch:{ all -> 0x0046 }
            if (r1 == 0) goto L_0x0048
            int r1 = r1.length     // Catch:{ all -> 0x0046 }
            if (r1 != 0) goto L_0x0029
            goto L_0x0048
        L_0x0029:
            java.lang.String r1 = "SHA-1"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch:{  }
            android.content.pm.Signature[] r4 = r4.signatures     // Catch:{ all -> 0x0046 }
            r3 = 0
            r4 = r4[r3]     // Catch:{ all -> 0x0046 }
            byte[] r4 = r4.toByteArray()     // Catch:{ all -> 0x0046 }
            r1.update(r4)     // Catch:{ all -> 0x0046 }
            byte[] r4 = r1.digest()     // Catch:{ all -> 0x0046 }
            r1 = 9
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r1)     // Catch:{ all -> 0x0046 }
            return r4
        L_0x0046:
            r4 = move-exception
            goto L_0x0049
        L_0x0048:
            return r2
        L_0x0049:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r4, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.FacebookSdk.getApplicationSignature(android.content.Context):java.lang.String");
    }

    public static final boolean getAutoInitEnabled() {
        return UserSettingsManager.getAutoInitEnabled();
    }

    public static final boolean getAutoLogAppEventsEnabled() {
        return UserSettingsManager.getAutoLogAppEventsEnabled();
    }

    @Nullable
    public static final File getCacheDir() {
        Validate.sdkInitialized();
        LockOnGetVariable<File> lockOnGetVariable = cacheDir;
        if (lockOnGetVariable != null) {
            return lockOnGetVariable.getValue();
        }
        C8255OooO0o0.Ooooo00("cacheDir");
        throw null;
    }

    public static final int getCallbackRequestCodeOffset() {
        Validate.sdkInitialized();
        return callbackRequestCodeOffset;
    }

    @NotNull
    public static final String getClientToken() {
        Validate.sdkInitialized();
        String str = appClientToken;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean getCodelessDebugLogEnabled() {
        Validate.sdkInitialized();
        Boolean bool = codelessDebugLogEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean getCodelessSetupEnabled() {
        return UserSettingsManager.getCodelessSetupEnabled();
    }

    @NotNull
    public static final Executor getExecutor() {
        ReentrantLock reentrantLock = LOCK;
        reentrantLock.lock();
        try {
            if (executor == null) {
                executor = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            Executor executor2 = executor;
            if (executor2 != null) {
                return executor2;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public static final String getFacebookDomain() {
        return facebookDomain;
    }

    @NotNull
    public static final String getFacebookGamingDomain() {
        return "fb.gg";
    }

    @NotNull
    public static final String getGraphApiVersion() {
        Utility.logd(TAG, String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{graphApiVersion}, 1)));
        return graphApiVersion;
    }

    @NotNull
    public static final String getGraphDomain() {
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        return Utility.getGraphDomainFromTokenDomain(currentAccessToken != null ? currentAccessToken.getGraphDomain() : null);
    }

    @NotNull
    public static final String getInstagramDomain() {
        return instagramDomain;
    }

    public static final boolean getLimitEventAndDataUsage(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Validate.sdkInitialized();
        return context.getSharedPreferences(APP_EVENT_PREFERENCES, 0).getBoolean("limitEventUsage", false);
    }

    @NotNull
    public static final Set<LoggingBehavior> getLoggingBehaviors() {
        Set<LoggingBehavior> unmodifiableSet;
        HashSet<LoggingBehavior> hashSet = loggingBehaviors;
        synchronized (hashSet) {
            unmodifiableSet = Collections.unmodifiableSet(new HashSet(hashSet));
            C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(HashSet(loggingBehaviors))");
        }
        return unmodifiableSet;
    }

    public static final boolean getMonitorEnabled() {
        return UserSettingsManager.getMonitorEnabled();
    }

    public static final long getOnProgressThreshold() {
        Validate.sdkInitialized();
        return onProgressThreshold.get();
    }

    @NotNull
    public static final String getSdkVersion() {
        return FacebookSdkVersion.BUILD;
    }

    public static final boolean isDebugEnabled() {
        return isDebugEnabledField;
    }

    public static final boolean isFacebookRequestCode(int i) {
        int i2 = callbackRequestCodeOffset;
        return i >= i2 && i < i2 + 100;
    }

    public static final synchronized boolean isFullyInitialized() {
        boolean z;
        synchronized (FacebookSdk.class) {
            z = isFullyInitialized;
        }
        return z;
    }

    public static final boolean isInitialized() {
        return sdkInitialized.get();
    }

    public static final boolean isLegacyTokenUpgradeSupported() {
        return isLegacyTokenUpgradeSupported;
    }

    public static final boolean isLoggingBehaviorEnabled(@NotNull LoggingBehavior loggingBehavior) {
        boolean z;
        C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
        HashSet<LoggingBehavior> hashSet = loggingBehaviors;
        synchronized (hashSet) {
            z = isDebugEnabled() && hashSet.contains(loggingBehavior);
        }
        return z;
    }

    public static final void loadDefaultsFromMetadata$facebook_core_release(@Nullable Context context) {
        if (context != null) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                C8255OooO0o0.OooOO0o(applicationInfo, "try {\n                co…     return\n            }");
                if (applicationInfo.metaData != null) {
                    if (applicationId == null) {
                        Object obj = applicationInfo.metaData.get(APPLICATION_ID_PROPERTY);
                        if (obj instanceof String) {
                            String str = (String) obj;
                            Locale locale = Locale.ROOT;
                            if (C8337OooOOo0.o0ooOOo(OooOOO0.OooO0o(locale, "ROOT", str, locale, "this as java.lang.String).toLowerCase(locale)"), "fb", false)) {
                                String substring = str.substring(2);
                                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                                applicationId = substring;
                            } else {
                                applicationId = str;
                            }
                        } else if (obj instanceof Number) {
                            throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                        }
                    }
                    if (applicationName == null) {
                        applicationName = applicationInfo.metaData.getString(APPLICATION_NAME_PROPERTY);
                    }
                    if (appClientToken == null) {
                        appClientToken = applicationInfo.metaData.getString(CLIENT_TOKEN_PROPERTY);
                    }
                    if (callbackRequestCodeOffset == DEFAULT_CALLBACK_REQUEST_CODE_OFFSET) {
                        callbackRequestCodeOffset = applicationInfo.metaData.getInt(CALLBACK_OFFSET_PROPERTY, DEFAULT_CALLBACK_REQUEST_CODE_OFFSET);
                    }
                    if (codelessDebugLogEnabled == null) {
                        codelessDebugLogEnabled = Boolean.valueOf(applicationInfo.metaData.getBoolean(CODELESS_DEBUG_LOG_ENABLED_PROPERTY, false));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    public static final void publishInstallAsync(@NotNull Context context, @NotNull String str) {
        Class<FacebookSdk> cls = FacebookSdk.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(str, "applicationId");
                Context applicationContext2 = context.getApplicationContext();
                if (applicationContext2 != null) {
                    if (!FetchedAppGateKeepersManager.getGateKeeperForKey(AppEventsLoggerImpl.APP_EVENTS_KILLSWITCH, getApplicationId(), false)) {
                        getExecutor().execute(new OooO0OO(applicationContext2, str, 0));
                    }
                    if (FeatureManager.isEnabled(FeatureManager.Feature.OnDeviceEventProcessing) && OnDeviceProcessingManager.isOnDeviceProcessingEnabled()) {
                        OnDeviceProcessingManager.sendInstallEventAsync(str, ATTRIBUTION_PREFERENCES);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void removeLoggingBehavior(@NotNull LoggingBehavior loggingBehavior) {
        C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
        HashSet<LoggingBehavior> hashSet = loggingBehaviors;
        synchronized (hashSet) {
            hashSet.remove(loggingBehavior);
        }
    }

    @C8197BsUTWEAMAI
    public static final synchronized void sdkInitialize(@NotNull Context context, int i) {
        synchronized (FacebookSdk.class) {
            C8255OooO0o0.OooOOO0(context, "applicationContext");
            sdkInitialize(context, i, (InitializeCallback) null);
        }
    }

    public static final void setAdvertiserIDCollectionEnabled(boolean z) {
        UserSettingsManager.setAdvertiserIDCollectionEnabled(z);
    }

    public static final void setApplicationId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "applicationId");
        Validate.notEmpty(str, "applicationId");
        applicationId = str;
    }

    public static final void setApplicationName(@Nullable String str) {
        applicationName = str;
    }

    public static final void setAutoInitEnabled(boolean z) {
        UserSettingsManager.setAutoInitEnabled(z);
        if (z) {
            fullyInitialize();
        }
    }

    public static final void setAutoLogAppEventsEnabled(boolean z) {
        UserSettingsManager.setAutoLogAppEventsEnabled(z);
        if (z) {
            Context applicationContext2 = getApplicationContext();
            C8255OooO0o0.OooOO0O(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ActivityLifecycleTracker.startTracking((Application) applicationContext2, getApplicationId());
        }
    }

    public static final void setCacheDir(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "cacheDir");
        cacheDir = new LockOnGetVariable<>(file);
    }

    public static final void setClientToken(@Nullable String str) {
        appClientToken = str;
    }

    public static final void setCodelessDebugLogEnabled(boolean z) {
        codelessDebugLogEnabled = Boolean.valueOf(z);
    }

    public static final void setDataProcessingOptions(@Nullable String[] strArr) {
        Class<FacebookSdk> cls = FacebookSdk.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                setDataProcessingOptions(strArr, 0, 0);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void setExecutor(@NotNull Executor executor2) {
        C8255OooO0o0.OooOOO0(executor2, "executor");
        ReentrantLock reentrantLock = LOCK;
        reentrantLock.lock();
        try {
            executor = executor2;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void setFacebookDomain(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "facebookDomain");
        Log.w(TAG, "WARNING: Calling setFacebookDomain from non-DEBUG code.");
        facebookDomain = str;
    }

    public static final void setGraphApiVersion(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "graphApiVersion");
        Log.w(TAG, "WARNING: Calling setGraphApiVersion from non-DEBUG code.");
        if (!Utility.isNullOrEmpty(str) && !C8255OooO0o0.OooO0o(graphApiVersion, str)) {
            graphApiVersion = str;
        }
    }

    public static final void setGraphRequestCreator$facebook_core_release(@NotNull GraphRequestCreator graphRequestCreator2) {
        C8255OooO0o0.OooOOO0(graphRequestCreator2, "graphRequestCreator");
        graphRequestCreator = graphRequestCreator2;
    }

    public static final void setIsDebugEnabled(boolean z) {
        isDebugEnabledField = z;
    }

    public static final void setLegacyTokenUpgradeSupported(boolean z) {
        isLegacyTokenUpgradeSupported = z;
    }

    public static final void setLimitEventAndDataUsage(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "context");
        context.getSharedPreferences(APP_EVENT_PREFERENCES, 0).edit().putBoolean("limitEventUsage", z).apply();
    }

    public static final void setMonitorEnabled(boolean z) {
        UserSettingsManager.setMonitorEnabled(z);
    }

    public static final void setOnProgressThreshold(long j) {
        onProgressThreshold.set(j);
    }

    @C8197BsUTWEAMAI
    public static final synchronized void sdkInitialize(@NotNull Context context, int i, @Nullable InitializeCallback initializeCallback) {
        synchronized (FacebookSdk.class) {
            try {
                C8255OooO0o0.OooOOO0(context, "applicationContext");
                if (sdkInitialized.get()) {
                    if (i != callbackRequestCodeOffset) {
                        throw new FacebookException(CALLBACK_OFFSET_CHANGED_AFTER_INIT);
                    }
                }
                if (i >= 0) {
                    callbackRequestCodeOffset = i;
                    sdkInitialize(context, initializeCallback);
                } else {
                    throw new FacebookException(CALLBACK_OFFSET_NEGATIVE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void setDataProcessingOptions(@Nullable String[] strArr, int i, int i2) {
        Class<FacebookSdk> cls = FacebookSdk.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            if (strArr == null) {
                try {
                    strArr = new String[0];
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, cls);
                    return;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(DATA_PROCESSION_OPTIONS, new JSONArray(C8179OooO0oO.o000000(strArr)));
                jSONObject.put(DATA_PROCESSION_OPTIONS_COUNTRY, i);
                jSONObject.put(DATA_PROCESSION_OPTIONS_STATE, i2);
                Context context = applicationContext;
                if (context != null) {
                    context.getSharedPreferences(DATA_PROCESSING_OPTIONS_PREFERENCES, 0).edit().putString(DATA_PROCESSION_OPTIONS, jSONObject.toString()).apply();
                } else {
                    C8255OooO0o0.Ooooo00("applicationContext");
                    throw null;
                }
            } catch (JSONException unused) {
            }
        }
    }

    @C8197BsUTWEAMAI
    public static final synchronized void sdkInitialize(@NotNull Context context) {
        synchronized (FacebookSdk.class) {
            C8255OooO0o0.OooOOO0(context, "applicationContext");
            sdkInitialize(context, (InitializeCallback) null);
        }
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, java.util.concurrent.Callable] */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        return;
     */
    @oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized void sdkInitialize(@org.jetbrains.annotations.NotNull android.content.Context r4, @org.jetbrains.annotations.Nullable com.facebook.FacebookSdk.InitializeCallback r5) {
        /*
            java.lang.Class<com.facebook.FacebookSdk> r0 = com.facebook.FacebookSdk.class
            monitor-enter(r0)
            java.lang.String r1 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r1)     // Catch:{ all -> 0x0016 }
            java.util.concurrent.atomic.AtomicBoolean r1 = sdkInitialized     // Catch:{ all -> 0x0016 }
            boolean r2 = r1.get()     // Catch:{ all -> 0x0016 }
            if (r2 == 0) goto L_0x001b
            if (r5 == 0) goto L_0x0019
            r5.onInitialized()     // Catch:{ all -> 0x0016 }
            goto L_0x0019
        L_0x0016:
            r4 = move-exception
            goto L_0x011e
        L_0x0019:
            monitor-exit(r0)
            return
        L_0x001b:
            r2 = 0
            com.facebook.internal.Validate.hasFacebookActivity(r4, r2)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.Validate.hasInternetPermissions(r4, r2)     // Catch:{ all -> 0x0016 }
            android.content.Context r2 = r4.getApplicationContext()     // Catch:{ all -> 0x0016 }
            java.lang.String r3 = "applicationContext.applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ all -> 0x0016 }
            applicationContext = r2     // Catch:{ all -> 0x0016 }
            com.facebook.appevents.AppEventsLogger$Companion r2 = com.facebook.appevents.AppEventsLogger.Companion     // Catch:{ all -> 0x0016 }
            r2.getAnonymousAppDeviceGUID(r4)     // Catch:{ all -> 0x0016 }
            android.content.Context r4 = applicationContext     // Catch:{ all -> 0x0016 }
            r2 = 0
            if (r4 == 0) goto L_0x0118
            loadDefaultsFromMetadata$facebook_core_release(r4)     // Catch:{ all -> 0x0016 }
            java.lang.String r4 = applicationId     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0110
            int r4 = r4.length()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0110
            java.lang.String r4 = appClientToken     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0108
            int r4 = r4.length()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0108
            r4 = 1
            r1.set(r4)     // Catch:{ all -> 0x0016 }
            boolean r4 = getAutoInitEnabled()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x005b
            fullyInitialize()     // Catch:{ all -> 0x0016 }
        L_0x005b:
            android.content.Context r4 = applicationContext     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0102
            boolean r4 = r4 instanceof android.app.Application     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x007b
            boolean r4 = com.facebook.UserSettingsManager.getAutoLogAppEventsEnabled()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x007b
            android.content.Context r4 = applicationContext     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0075
            android.app.Application r4 = (android.app.Application) r4     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = applicationId     // Catch:{ all -> 0x0016 }
            com.facebook.appevents.internal.ActivityLifecycleTracker.startTracking(r4, r1)     // Catch:{ all -> 0x0016 }
            goto L_0x007e
        L_0x0075:
            java.lang.String r4 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)     // Catch:{ all -> 0x0016 }
            throw r2     // Catch:{ all -> 0x0016 }
        L_0x007b:
            com.facebook.appevents.iap.InAppPurchaseLoggerManager.updateLatestPossiblePurchaseTime()     // Catch:{ all -> 0x0016 }
        L_0x007e:
            com.facebook.appevents.internal.AppLinkManager$Companion r4 = com.facebook.appevents.internal.AppLinkManager.Companion     // Catch:{ all -> 0x0016 }
            com.facebook.appevents.internal.AppLinkManager r4 = r4.getInstance()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0096
            android.content.Context r1 = applicationContext     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0090
            android.app.Application r1 = (android.app.Application) r1     // Catch:{ all -> 0x0016 }
            r4.setupLifecycleListener(r1)     // Catch:{ all -> 0x0016 }
            goto L_0x0096
        L_0x0090:
            java.lang.String r4 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)     // Catch:{ all -> 0x0016 }
            throw r2     // Catch:{ all -> 0x0016 }
        L_0x0096:
            com.facebook.internal.FetchedAppSettingsManager.loadAppSettingsAsync()     // Catch:{ all -> 0x0016 }
            com.facebook.internal.NativeProtocol.updateAllAvailableProtocolVersionsAsync()     // Catch:{ all -> 0x0016 }
            com.facebook.internal.BoltsMeasurementEventListener$Companion r4 = com.facebook.internal.BoltsMeasurementEventListener.Companion     // Catch:{ all -> 0x0016 }
            android.content.Context r1 = applicationContext     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x00fc
            r4.getInstance(r1)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.LockOnGetVariable r4 = new com.facebook.internal.LockOnGetVariable     // Catch:{ all -> 0x0016 }
            com.facebook.OooO00o r1 = new com.facebook.OooO00o     // Catch:{ all -> 0x0016 }
            r1.<init>()     // Catch:{ all -> 0x0016 }
            r4.<init>(r1)     // Catch:{ all -> 0x0016 }
            cacheDir = r4     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.Instrument     // Catch:{ all -> 0x0016 }
            com.facebook.OyIbF7L6XB r1 = new com.facebook.OyIbF7L6XB     // Catch:{ all -> 0x0016 }
            r2 = 1
            r1.<init>(r2)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager.checkFeature(r4, r1)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.AppEvents     // Catch:{ all -> 0x0016 }
            com.facebook.OyIbF7L6XB r1 = new com.facebook.OyIbF7L6XB     // Catch:{ all -> 0x0016 }
            r2 = 2
            r1.<init>(r2)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager.checkFeature(r4, r1)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.ChromeCustomTabsPrefetching     // Catch:{ all -> 0x0016 }
            com.facebook.OyIbF7L6XB r1 = new com.facebook.OyIbF7L6XB     // Catch:{ all -> 0x0016 }
            r2 = 3
            r1.<init>(r2)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager.checkFeature(r4, r1)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.IgnoreAppSwitchToLoggedOut     // Catch:{ all -> 0x0016 }
            com.facebook.OyIbF7L6XB r1 = new com.facebook.OyIbF7L6XB     // Catch:{ all -> 0x0016 }
            r2 = 4
            r1.<init>(r2)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager.checkFeature(r4, r1)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.BypassAppSwitch     // Catch:{ all -> 0x0016 }
            com.facebook.OyIbF7L6XB r1 = new com.facebook.OyIbF7L6XB     // Catch:{ all -> 0x0016 }
            r2 = 5
            r1.<init>(r2)     // Catch:{ all -> 0x0016 }
            com.facebook.internal.FeatureManager.checkFeature(r4, r1)     // Catch:{ all -> 0x0016 }
            java.util.concurrent.FutureTask r4 = new java.util.concurrent.FutureTask     // Catch:{ all -> 0x0016 }
            com.facebook.OooO0O0 r1 = new com.facebook.OooO0O0     // Catch:{ all -> 0x0016 }
            r2 = 0
            r1.<init>(r5, r2)     // Catch:{ all -> 0x0016 }
            r4.<init>(r1)     // Catch:{ all -> 0x0016 }
            java.util.concurrent.Executor r5 = getExecutor()     // Catch:{ all -> 0x0016 }
            r5.execute(r4)     // Catch:{ all -> 0x0016 }
            monitor-exit(r0)
            return
        L_0x00fc:
            java.lang.String r4 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)     // Catch:{ all -> 0x0016 }
            throw r2     // Catch:{ all -> 0x0016 }
        L_0x0102:
            java.lang.String r4 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)     // Catch:{ all -> 0x0016 }
            throw r2     // Catch:{ all -> 0x0016 }
        L_0x0108:
            com.facebook.FacebookException r4 = new com.facebook.FacebookException     // Catch:{ all -> 0x0016 }
            java.lang.String r5 = "A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk."
            r4.<init>((java.lang.String) r5)     // Catch:{ all -> 0x0016 }
            throw r4     // Catch:{ all -> 0x0016 }
        L_0x0110:
            com.facebook.FacebookException r4 = new com.facebook.FacebookException     // Catch:{ all -> 0x0016 }
            java.lang.String r5 = "A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk."
            r4.<init>((java.lang.String) r5)     // Catch:{ all -> 0x0016 }
            throw r4     // Catch:{ all -> 0x0016 }
        L_0x0118:
            java.lang.String r4 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)     // Catch:{ all -> 0x0016 }
            throw r2     // Catch:{ all -> 0x0016 }
        L_0x011e:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.FacebookSdk.sdkInitialize(android.content.Context, com.facebook.FacebookSdk$InitializeCallback):void");
    }
}
