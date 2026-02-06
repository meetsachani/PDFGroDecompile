package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.codeless.internal.UnityReflection;
import com.facebook.appevents.internal.AutomaticAnalyticsLogger;
import com.facebook.appevents.internal.Constants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.facebook.internal.FetchedAppSettings;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class FetchedAppSettingsManager {
    @NotNull
    private static final String ANDROID_DEDUPE_KEY = "FBAndroidSDK";
    @NotNull
    private static final String APPLICATION_FIELDS = "fields";
    @NotNull
    private static final String APP_SETTINGS_PREFS_KEY_FORMAT = "com.facebook.internal.APP_SETTINGS.%s";
    @NotNull
    private static final String APP_SETTINGS_PREFS_STORE = "com.facebook.internal.preferences.APP_SETTINGS";
    @NotNull
    private static final String APP_SETTING_ANDROID_SDK_ERROR_CATEGORIES = "android_sdk_error_categories";
    @NotNull
    private static final String APP_SETTING_APP_EVENTS_AAM_RULE = "aam_rules";
    @NotNull
    private static final String APP_SETTING_APP_EVENTS_CONFIG = "app_events_config";
    @NotNull
    private static final String APP_SETTING_APP_EVENTS_EVENT_BINDINGS = "auto_event_mapping_android";
    @NotNull
    private static final String APP_SETTING_APP_EVENTS_FEATURE_BITMASK = "app_events_feature_bitmask";
    @NotNull
    private static final String APP_SETTING_APP_EVENTS_SESSION_TIMEOUT = "app_events_session_timeout";
    @NotNull
    private static final String APP_SETTING_DIALOG_CONFIGS = "android_dialog_configs";
    @NotNull
    private static final List<String> APP_SETTING_FIELDS = OooOO0O.o00Ooo(APP_SETTING_SUPPORTS_IMPLICIT_SDK_LOGGING, APP_SETTING_NUX_CONTENT, APP_SETTING_NUX_ENABLED, APP_SETTING_DIALOG_CONFIGS, APP_SETTING_ANDROID_SDK_ERROR_CATEGORIES, APP_SETTING_APP_EVENTS_SESSION_TIMEOUT, APP_SETTING_APP_EVENTS_FEATURE_BITMASK, APP_SETTING_APP_EVENTS_EVENT_BINDINGS, APP_SETTING_SMART_LOGIN_OPTIONS, SMART_LOGIN_BOOKMARK_ICON_URL, SMART_LOGIN_MENU_ICON_URL, APP_SETTING_RESTRICTIVE_EVENT_FILTER_FIELD, APP_SETTING_APP_EVENTS_AAM_RULE, SUGGESTED_EVENTS_SETTING, PROTECTED_MODE_RULES, AUTO_LOG_APP_EVENTS_DEFAULT_FIELD, AUTO_LOG_APP_EVENT_ENABLED_FIELD, OooOOO0.OooO0OO(new StringBuilder("app_events_config.os_version("), Build.VERSION.RELEASE, ')'));
    @NotNull
    private static final String APP_SETTING_NUX_CONTENT = "gdpv4_nux_content";
    @NotNull
    private static final String APP_SETTING_NUX_ENABLED = "gdpv4_nux_enabled";
    @NotNull
    private static final String APP_SETTING_RESTRICTIVE_EVENT_FILTER_FIELD = "restrictive_data_filter_params";
    @NotNull
    private static final String APP_SETTING_SMART_LOGIN_OPTIONS = "seamless_login";
    @NotNull
    private static final String APP_SETTING_SUPPORTS_IMPLICIT_SDK_LOGGING = "supports_implicit_sdk_logging";
    private static final int AUTOMATIC_LOGGING_ENABLED_BITMASK_FIELD = 8;
    @NotNull
    public static final String AUTO_LOG_APP_EVENTS_DEFAULT_FIELD = "auto_log_app_events_default";
    @NotNull
    public static final String AUTO_LOG_APP_EVENT_ENABLED_FIELD = "auto_log_app_events_enabled";
    @NotNull
    private static final String BLOCKLIST_EVENTS_KEY = "blocklist_events";
    private static final int CODELESS_EVENTS_ENABLED_BITMASK_FIELD = 32;
    @NotNull
    private static final String DEDUPE_KEY = "iap_manual_and_auto_log_dedup_keys";
    @NotNull
    private static final String DEDUPE_WINDOW = "iap_manual_and_auto_log_dedup_window_millis";
    private static final int IAP_AUTOMATIC_LOGGING_ENABLED_BITMASK_FIELD = 16;
    @NotNull
    public static final FetchedAppSettingsManager INSTANCE = new Object();
    @NotNull
    private static final String KEY = "key";
    @NotNull
    private static final String MACA_RULES_KEY = "maca_rules";
    private static final int MONITOR_ENABLED_BITMASK_FIELD = 16384;
    @NotNull
    private static final String PROD_DEDUPE_KEY = "prod_keys";
    @NotNull
    private static final String PROTECTED_MODE_RULES = "protected_mode_rules";
    @NotNull
    private static final String REDACTED_EVENTS_KEY = "redacted_events";
    @NotNull
    private static final String SDK_UPDATE_MESSAGE = "sdk_update_message";
    @NotNull
    private static final String SENSITIVE_PARAMS_KEY = "sensitive_params";
    @NotNull
    private static final String SMART_LOGIN_BOOKMARK_ICON_URL = "smart_login_bookmark_icon_url";
    @NotNull
    private static final String SMART_LOGIN_MENU_ICON_URL = "smart_login_menu_icon_url";
    @NotNull
    private static final String STANDARD_PARAMS_KEY = "standard_params";
    @NotNull
    private static final String STD_PARAMS_BLOCKED_KEY = "standard_params_blocked";
    @NotNull
    private static final String STD_PARAMS_SCHEMA_KEY = "standard_params_schema";
    @NotNull
    private static final String SUGGESTED_EVENTS_SETTING = "suggested_events_setting";
    private static final String TAG = "FetchedAppSettingsManager";
    @NotNull
    private static final String TEST_DEDUPE_KEY = "test_keys";
    private static final int TRACK_UNINSTALL_ENABLED_BITMASK_FIELD = 256;
    @NotNull
    private static final String VALUE = "value";
    @NotNull
    private static final Map<String, FetchedAppSettings> fetchedAppSettings = new ConcurrentHashMap();
    @NotNull
    private static final ConcurrentLinkedQueue<FetchedAppSettingsCallback> fetchedAppSettingsCallbacks = new ConcurrentLinkedQueue<>();
    private static boolean isUnityInit;
    @NotNull
    private static final AtomicReference<FetchAppSettingState> loadingState = new AtomicReference<>(FetchAppSettingState.NOT_LOADED);
    private static boolean printedSDKUpdatedMessage;
    @Nullable
    private static JSONArray unityEventBindings;

    public enum FetchAppSettingState {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }

    public interface FetchedAppSettingsCallback {
        void onError();

        void onSuccess(@Nullable FetchedAppSettings fetchedAppSettings);
    }

    public static HashMap BsUTWEAMAI(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (!jSONObject.isNull(AUTO_LOG_APP_EVENTS_DEFAULT_FIELD)) {
            try {
                hashMap.put(AUTO_LOG_APP_EVENTS_DEFAULT_FIELD, Boolean.valueOf(jSONObject.getBoolean(AUTO_LOG_APP_EVENTS_DEFAULT_FIELD)));
            } catch (JSONException e) {
                Utility.logd(Utility.LOG_TAG, (Exception) e);
            }
        }
        if (!jSONObject.isNull(AUTO_LOG_APP_EVENT_ENABLED_FIELD)) {
            try {
                hashMap.put(AUTO_LOG_APP_EVENT_ENABLED_FIELD, Boolean.valueOf(jSONObject.getBoolean(AUTO_LOG_APP_EVENT_ENABLED_FIELD)));
            } catch (JSONException e2) {
                Utility.logd(Utility.LOG_TAG, (Exception) e2);
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    public static ArrayList DxDJysLV5r(JSONObject jSONObject, boolean z) {
        JSONArray jSONArray;
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 != null) {
            try {
                jSONArray = jSONObject2.getJSONArray(DEDUPE_KEY);
            } catch (Exception unused) {
                return null;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList = null;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            String string = jSONObject3.getString("key");
            if (!C8255OooO0o0.OooO0o(string, PROD_DEDUPE_KEY) || !z) {
                if (!C8255OooO0o0.OooO0o(string, TEST_DEDUPE_KEY) || z) {
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("value");
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                        String string2 = jSONObject4.getString("key");
                        if (!C8255OooO0o0.OooO0o(string2, AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM)) {
                            if (!C8255OooO0o0.OooO0o(string2, AppEventsConstants.EVENT_PARAM_CURRENCY)) {
                                JSONArray jSONArray3 = jSONObject4.getJSONArray("value");
                                ArrayList arrayList2 = new ArrayList();
                                int length3 = jSONArray3.length();
                                for (int i3 = 0; i3 < length3; i3++) {
                                    arrayList2.add(jSONArray3.getJSONObject(i3).getString("value"));
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(new Pair(string2, arrayList2));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static void HISPj7KHQ7(Context context, String str, String str2) {
        JSONObject jSONObject;
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(str2, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences(APP_SETTINGS_PREFS_STORE, 0);
        FetchedAppSettings fetchedAppSettings2 = null;
        String string = sharedPreferences.getString(str, (String) null);
        if (!Utility.isNullOrEmpty(string)) {
            if (string != null) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e) {
                    Utility.logd(Utility.LOG_TAG, (Exception) e);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    fetchedAppSettings2 = INSTANCE.parseAppSettingsFromJSON$facebook_core_release(str2, jSONObject);
                }
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        FetchedAppSettingsManager fetchedAppSettingsManager = INSTANCE;
        fetchedAppSettingsManager.getClass();
        JSONObject Wja3o2vx62 = Wja3o2vx62();
        fetchedAppSettingsManager.parseAppSettingsFromJSON$facebook_core_release(str2, Wja3o2vx62);
        sharedPreferences.edit().putString(str, Wja3o2vx62.toString()).apply();
        if (fetchedAppSettings2 != null) {
            String sdkUpdateMessage = fetchedAppSettings2.getSdkUpdateMessage();
            if (!printedSDKUpdatedMessage && sdkUpdateMessage != null && sdkUpdateMessage.length() > 0) {
                printedSDKUpdatedMessage = true;
                Log.w(TAG, sdkUpdateMessage);
            }
        }
        FetchedAppGateKeepersManager.queryAppGateKeepers(str2, true);
        AutomaticAnalyticsLogger.logActivateAppEvent();
        loadingState.set(fetchedAppSettings.containsKey(str2) ? FetchAppSettingState.SUCCESS : FetchAppSettingState.ERROR);
        fetchedAppSettingsManager.cWbN6pumKk();
    }

    public static JSONArray R7N8DF4OVS(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public static JSONObject Wja3o2vx62() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(APP_SETTING_FIELDS);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest((AccessToken) null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, (GraphRequest.Callback) null);
        newGraphPathRequest.setForceApplicationRequest(true);
        newGraphPathRequest.setParameters(bundle);
        JSONObject jsonObject = newGraphPathRequest.executeAndWait().getJsonObject();
        return jsonObject == null ? new JSONObject() : jsonObject;
    }

    public static ArrayList eyd3OXAZgV(JSONObject jSONObject, String str) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray(DEDUPE_KEY);
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (C8255OooO0o0.OooO0o(jSONObject2.getString("key"), PROD_DEDUPE_KEY)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                int i2 = 0;
                while (i2 < length2) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                    if (!C8255OooO0o0.OooO0o(jSONObject3.getString("key"), str)) {
                        i2++;
                    } else {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            arrayList.add(jSONArray3.getJSONObject(i3).getString("value"));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(arrayList);
                        return arrayList2;
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static final void getAppSettingsAsync(@NotNull FetchedAppSettingsCallback fetchedAppSettingsCallback) {
        C8255OooO0o0.OooOOO0(fetchedAppSettingsCallback, "callback");
        fetchedAppSettingsCallbacks.add(fetchedAppSettingsCallback);
        loadAppSettingsAsync();
    }

    @Nullable
    public static final FetchedAppSettings getAppSettingsWithoutQuery(@Nullable String str) {
        if (str != null) {
            return fetchedAppSettings.get(str);
        }
        return null;
    }

    @Nullable
    public static final Map<String, Boolean> getCachedMigratedAutoLogValuesInAppSettings() {
        JSONObject jSONObject;
        String string = FacebookSdk.getApplicationContext().getSharedPreferences(APP_SETTINGS_PREFS_STORE, 0).getString(String.format(APP_SETTINGS_PREFS_KEY_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getApplicationId()}, 1)), (String) null);
        if (!Utility.isNullOrEmpty(string)) {
            if (string != null) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e) {
                    Utility.logd(Utility.LOG_TAG, (Exception) e);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    INSTANCE.getClass();
                    return BsUTWEAMAI(jSONObject);
                }
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        return null;
    }

    public static final void loadAppSettingsAsync() {
        Context applicationContext = FacebookSdk.getApplicationContext();
        String applicationId = FacebookSdk.getApplicationId();
        if (Utility.isNullOrEmpty(applicationId)) {
            loadingState.set(FetchAppSettingState.ERROR);
            INSTANCE.cWbN6pumKk();
        } else if (fetchedAppSettings.containsKey(applicationId)) {
            loadingState.set(FetchAppSettingState.SUCCESS);
            INSTANCE.cWbN6pumKk();
        } else {
            AtomicReference<FetchAppSettingState> atomicReference = loadingState;
            FetchAppSettingState fetchAppSettingState = FetchAppSettingState.NOT_LOADED;
            FetchAppSettingState fetchAppSettingState2 = FetchAppSettingState.LOADING;
            while (true) {
                if (atomicReference.compareAndSet(fetchAppSettingState, fetchAppSettingState2)) {
                    break;
                } else if (atomicReference.get() != fetchAppSettingState) {
                    AtomicReference<FetchAppSettingState> atomicReference2 = loadingState;
                    FetchAppSettingState fetchAppSettingState3 = FetchAppSettingState.ERROR;
                    FetchAppSettingState fetchAppSettingState4 = FetchAppSettingState.LOADING;
                    while (!atomicReference2.compareAndSet(fetchAppSettingState3, fetchAppSettingState4)) {
                        if (atomicReference2.get() != fetchAppSettingState3) {
                            INSTANCE.cWbN6pumKk();
                            return;
                        }
                    }
                }
            }
            FacebookSdk.getExecutor().execute(new cWbN6pumKk(applicationContext, String.format(APP_SETTINGS_PREFS_KEY_FORMAT, Arrays.copyOf(new Object[]{applicationId}, 1)), applicationId, 1));
        }
    }

    @Nullable
    public static final FetchedAppSettings queryAppSettings(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "applicationId");
        if (!z) {
            Map<String, FetchedAppSettings> map = fetchedAppSettings;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        FetchedAppSettingsManager fetchedAppSettingsManager = INSTANCE;
        fetchedAppSettingsManager.getClass();
        FetchedAppSettings parseAppSettingsFromJSON$facebook_core_release = fetchedAppSettingsManager.parseAppSettingsFromJSON$facebook_core_release(str, Wja3o2vx62());
        if (str.equals(FacebookSdk.getApplicationId())) {
            loadingState.set(FetchAppSettingState.SUCCESS);
            fetchedAppSettingsManager.cWbN6pumKk();
        }
        return parseAppSettingsFromJSON$facebook_core_release;
    }

    public static final void setIsUnityInit(boolean z) {
        isUnityInit = z;
        JSONArray jSONArray = unityEventBindings;
        if (jSONArray != null && z) {
            UnityReflection.sendEventMapping(String.valueOf(jSONArray));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void cWbN6pumKk() {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.concurrent.atomic.AtomicReference<com.facebook.internal.FetchedAppSettingsManager$FetchAppSettingState> r0 = loadingState     // Catch:{ all -> 0x0043 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0043 }
            com.facebook.internal.FetchedAppSettingsManager$FetchAppSettingState r0 = (com.facebook.internal.FetchedAppSettingsManager.FetchAppSettingState) r0     // Catch:{ all -> 0x0043 }
            com.facebook.internal.FetchedAppSettingsManager$FetchAppSettingState r1 = com.facebook.internal.FetchedAppSettingsManager.FetchAppSettingState.NOT_LOADED     // Catch:{ all -> 0x0043 }
            if (r1 == r0) goto L_0x0061
            com.facebook.internal.FetchedAppSettingsManager$FetchAppSettingState r1 = com.facebook.internal.FetchedAppSettingsManager.FetchAppSettingState.LOADING     // Catch:{ all -> 0x0043 }
            if (r1 != r0) goto L_0x0012
            goto L_0x0061
        L_0x0012:
            java.lang.String r1 = com.facebook.FacebookSdk.getApplicationId()     // Catch:{ all -> 0x0043 }
            java.util.Map<java.lang.String, com.facebook.internal.FetchedAppSettings> r2 = fetchedAppSettings     // Catch:{ all -> 0x0043 }
            java.lang.Object r1 = r2.get(r1)     // Catch:{ all -> 0x0043 }
            com.facebook.internal.FetchedAppSettings r1 = (com.facebook.internal.FetchedAppSettings) r1     // Catch:{ all -> 0x0043 }
            android.os.Handler r2 = new android.os.Handler     // Catch:{ all -> 0x0043 }
            android.os.Looper r3 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x0043 }
            r2.<init>(r3)     // Catch:{ all -> 0x0043 }
            com.facebook.internal.FetchedAppSettingsManager$FetchAppSettingState r3 = com.facebook.internal.FetchedAppSettingsManager.FetchAppSettingState.ERROR     // Catch:{ all -> 0x0043 }
            if (r3 != r0) goto L_0x0047
        L_0x002b:
            java.util.concurrent.ConcurrentLinkedQueue<com.facebook.internal.FetchedAppSettingsManager$FetchedAppSettingsCallback> r0 = fetchedAppSettingsCallbacks     // Catch:{ all -> 0x0043 }
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x0043 }
            if (r1 != 0) goto L_0x0045
            java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0043 }
            com.facebook.internal.FetchedAppSettingsManager$FetchedAppSettingsCallback r0 = (com.facebook.internal.FetchedAppSettingsManager.FetchedAppSettingsCallback) r0     // Catch:{ all -> 0x0043 }
            com.facebook.appevents.DxDJysLV5r r1 = new com.facebook.appevents.DxDJysLV5r     // Catch:{ all -> 0x0043 }
            r3 = 6
            r1.<init>(r0, r3)     // Catch:{ all -> 0x0043 }
            r2.post(r1)     // Catch:{ all -> 0x0043 }
            goto L_0x002b
        L_0x0043:
            r0 = move-exception
            goto L_0x0063
        L_0x0045:
            monitor-exit(r5)
            return
        L_0x0047:
            java.util.concurrent.ConcurrentLinkedQueue<com.facebook.internal.FetchedAppSettingsManager$FetchedAppSettingsCallback> r0 = fetchedAppSettingsCallbacks     // Catch:{ all -> 0x0043 }
            boolean r3 = r0.isEmpty()     // Catch:{ all -> 0x0043 }
            if (r3 != 0) goto L_0x005f
            java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0043 }
            com.facebook.internal.FetchedAppSettingsManager$FetchedAppSettingsCallback r0 = (com.facebook.internal.FetchedAppSettingsManager.FetchedAppSettingsCallback) r0     // Catch:{ all -> 0x0043 }
            com.facebook.HISPj7KHQ7 r3 = new com.facebook.HISPj7KHQ7     // Catch:{ all -> 0x0043 }
            r4 = 7
            r3.<init>(r4, r0, r1)     // Catch:{ all -> 0x0043 }
            r2.post(r3)     // Catch:{ all -> 0x0043 }
            goto L_0x0047
        L_0x005f:
            monitor-exit(r5)
            return
        L_0x0061:
            monitor-exit(r5)
            return
        L_0x0063:
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FetchedAppSettingsManager.cWbN6pumKk():void");
    }

    @NotNull
    public final FetchedAppSettings parseAppSettingsFromJSON$facebook_core_release(@NotNull String str, @NotNull JSONObject jSONObject) {
        JSONArray optJSONArray;
        JSONObject jSONObject2 = jSONObject;
        C8255OooO0o0.OooOOO0(str, "applicationId");
        C8255OooO0o0.OooOOO0(jSONObject2, "settingsJSON");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray(APP_SETTING_ANDROID_SDK_ERROR_CATEGORIES);
        FacebookRequestErrorClassification.Companion companion = FacebookRequestErrorClassification.Companion;
        FacebookRequestErrorClassification createFromJSON = companion.createFromJSON(optJSONArray2);
        if (createFromJSON == null) {
            createFromJSON = companion.getDefaultErrorClassification();
        }
        FacebookRequestErrorClassification facebookRequestErrorClassification = createFromJSON;
        int optInt = jSONObject2.optInt(APP_SETTING_APP_EVENTS_FEATURE_BITMASK, 0);
        boolean z = (optInt & 8) != 0;
        boolean z2 = (optInt & 16) != 0;
        boolean z3 = (optInt & 32) != 0;
        boolean z4 = (optInt & 256) != 0;
        boolean z5 = (optInt & 16384) != 0;
        JSONArray optJSONArray3 = jSONObject2.optJSONArray(APP_SETTING_APP_EVENTS_EVENT_BINDINGS);
        unityEventBindings = optJSONArray3;
        if (optJSONArray3 != null && InternalSettings.isUnityApp()) {
            UnityReflection.sendEventMapping(optJSONArray3.toString());
        }
        JSONObject optJSONObject = jSONObject2.optJSONObject(APP_SETTING_APP_EVENTS_CONFIG);
        boolean optBoolean = jSONObject2.optBoolean(APP_SETTING_SUPPORTS_IMPLICIT_SDK_LOGGING, false);
        String optString = jSONObject2.optString(APP_SETTING_NUX_CONTENT, "");
        C8255OooO0o0.OooOO0o(optString, "settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")");
        boolean optBoolean2 = jSONObject2.optBoolean(APP_SETTING_NUX_ENABLED, false);
        int optInt2 = jSONObject2.optInt(APP_SETTING_APP_EVENTS_SESSION_TIMEOUT, Constants.getDefaultAppEventsSessionTimeoutInSeconds());
        JSONObject jSONObject3 = optJSONObject;
        EnumSet<SmartLoginOption> parseOptions = SmartLoginOption.Companion.parseOptions(jSONObject2.optLong(APP_SETTING_SMART_LOGIN_OPTIONS));
        JSONObject optJSONObject2 = jSONObject2.optJSONObject(APP_SETTING_DIALOG_CONFIGS);
        HashMap hashMap = new HashMap();
        if (!(optJSONObject2 == null || (optJSONArray = optJSONObject2.optJSONArray("data")) == null)) {
            int length = optJSONArray.length();
            int i = 0;
            while (i < length) {
                int i2 = length;
                FetchedAppSettings.DialogFeatureConfig.Companion companion2 = FetchedAppSettings.DialogFeatureConfig.Companion;
                boolean z6 = z3;
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                JSONArray jSONArray = optJSONArray;
                C8255OooO0o0.OooOO0o(optJSONObject3, "dialogConfigData.optJSONObject(i)");
                FetchedAppSettings.DialogFeatureConfig parseDialogConfig = companion2.parseDialogConfig(optJSONObject3);
                if (parseDialogConfig != null) {
                    String dialogName = parseDialogConfig.getDialogName();
                    Map map = (Map) hashMap.get(dialogName);
                    if (map == null) {
                        map = new HashMap();
                        hashMap.put(dialogName, map);
                    }
                    map.put(parseDialogConfig.getFeatureName(), parseDialogConfig);
                }
                i++;
                length = i2;
                z3 = z6;
                optJSONArray = jSONArray;
            }
        }
        boolean z7 = z3;
        String optString2 = jSONObject2.optString(SMART_LOGIN_BOOKMARK_ICON_URL);
        C8255OooO0o0.OooOO0o(optString2, "settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)");
        String optString3 = jSONObject2.optString(SMART_LOGIN_MENU_ICON_URL);
        C8255OooO0o0.OooOO0o(optString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String optString4 = jSONObject2.optString(SDK_UPDATE_MESSAGE);
        C8255OooO0o0.OooOO0o(optString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        String optString5 = jSONObject2.optString(APP_SETTING_APP_EVENTS_AAM_RULE);
        String optString6 = jSONObject2.optString(SUGGESTED_EVENTS_SETTING);
        String optString7 = jSONObject2.optString(APP_SETTING_RESTRICTIVE_EVENT_FILTER_FIELD);
        String str2 = optString4;
        HashMap hashMap2 = hashMap;
        JSONArray R7N8DF4OVS = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), STANDARD_PARAMS_KEY);
        JSONArray R7N8DF4OVS2 = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), MACA_RULES_KEY);
        HashMap BsUTWEAMAI = BsUTWEAMAI(jSONObject);
        JSONArray R7N8DF4OVS3 = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), BLOCKLIST_EVENTS_KEY);
        JSONArray R7N8DF4OVS4 = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), REDACTED_EVENTS_KEY);
        JSONArray R7N8DF4OVS5 = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), SENSITIVE_PARAMS_KEY);
        JSONArray R7N8DF4OVS6 = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), STD_PARAMS_SCHEMA_KEY);
        JSONArray R7N8DF4OVS7 = R7N8DF4OVS(jSONObject2.optJSONObject(PROTECTED_MODE_RULES), STD_PARAMS_BLOCKED_KEY);
        JSONObject jSONObject4 = jSONObject3;
        ArrayList eyd3OXAZgV = eyd3OXAZgV(jSONObject4, AppEventsConstants.EVENT_PARAM_CURRENCY);
        ArrayList eyd3OXAZgV2 = eyd3OXAZgV(jSONObject4, AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);
        ArrayList DxDJysLV5r = DxDJysLV5r(jSONObject4, false);
        ArrayList DxDJysLV5r2 = DxDJysLV5r(jSONObject4, true);
        JSONObject optJSONObject4 = jSONObject2.optJSONObject(APP_SETTING_APP_EVENTS_CONFIG);
        Long l = null;
        if (optJSONObject4 != null) {
            try {
                l = Long.valueOf(optJSONObject4.optLong(DEDUPE_WINDOW));
            } catch (Exception unused) {
            }
        }
        String str3 = optString2;
        FetchedAppSettings fetchedAppSettings2 = r3;
        FetchedAppSettings fetchedAppSettings3 = new FetchedAppSettings(optBoolean, optString, optBoolean2, optInt2, parseOptions, hashMap2, z, facebookRequestErrorClassification, str3, optString3, z2, z7, optJSONArray3, str2, z4, z5, optString5, optString6, optString7, R7N8DF4OVS, R7N8DF4OVS2, BsUTWEAMAI, R7N8DF4OVS3, R7N8DF4OVS4, R7N8DF4OVS5, R7N8DF4OVS6, R7N8DF4OVS7, eyd3OXAZgV, eyd3OXAZgV2, DxDJysLV5r, DxDJysLV5r2, l);
        fetchedAppSettings.put(str, fetchedAppSettings2);
        return fetchedAppSettings2;
    }
}
