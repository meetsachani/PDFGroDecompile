package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.GraphRequest;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

public final class UserSettingsManager {
    @NotNull
    private static final String ADVERTISERID_COLLECTION_FALSE_WARNING = "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.";
    @NotNull
    private static final String ADVERTISERID_COLLECTION_NOT_SET_WARNING = "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.";
    @NotNull
    private static final String ADVERTISER_ID_KEY = "advertiser_id";
    @NotNull
    private static final String APPLICATION_FIELDS = "fields";
    @NotNull
    private static final String AUTO_APP_LINK_WARNING = "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest";
    @NotNull
    private static final String EVENTS_CODELESS_SETUP_ENABLED = "auto_event_setup_enabled";
    @NotNull
    public static final UserSettingsManager INSTANCE = new Object();
    @NotNull
    private static final String LAST_TIMESTAMP = "last_timestamp";
    private static final String TAG = "com.facebook.UserSettingsManager";
    private static final long TIMEOUT_7D = 604800000;
    @NotNull
    private static final String USER_SETTINGS = "com.facebook.sdk.USER_SETTINGS";
    @NotNull
    private static final String USER_SETTINGS_BITMASK = "com.facebook.sdk.USER_SETTINGS_BITMASK";
    @NotNull
    private static final String VALUE = "value";
    @NotNull
    private static final OooO advertiserIDCollectionEnabled = new OooO(true, FacebookSdk.ADVERTISER_ID_COLLECTION_ENABLED_PROPERTY);
    @NotNull
    private static final OooO autoInitEnabled = new OooO(true, FacebookSdk.AUTO_INIT_ENABLED_PROPERTY);
    @NotNull
    private static final OooO autoLogAppEventsEnabledLocally = new OooO(true, FacebookSdk.AUTO_LOG_APP_EVENTS_ENABLED_PROPERTY);
    @NotNull
    private static final OooO codelessSetupEnabled = new OooO(false, EVENTS_CODELESS_SETUP_ENABLED);
    @NotNull
    private static final AtomicBoolean isFetchingCodelessStatus = new AtomicBoolean(false);
    @NotNull
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);
    @NotNull
    private static final OooO monitorEnabled = new OooO(true, FacebookSdk.MONITOR_ENABLED_PROPERTY);
    private static SharedPreferences userSettingPref;

    public static void HISPj7KHQ7(long j) {
        FetchedAppSettings queryAppSettings;
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (advertiserIDCollectionEnabled.BsUTWEAMAI() && (queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false)) != null && queryAppSettings.getCodelessEventsEnabled()) {
                    AttributionIdentifiers attributionIdentifiers = AttributionIdentifiers.Companion.getAttributionIdentifiers(FacebookSdk.getApplicationContext());
                    String androidAdvertiserId = (attributionIdentifiers == null || attributionIdentifiers.getAndroidAdvertiserId() == null) ? null : attributionIdentifiers.getAndroidAdvertiserId();
                    if (androidAdvertiserId != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString(ADVERTISER_ID_KEY, androidAdvertiserId);
                        bundle.putString("fields", EVENTS_CODELESS_SETUP_ENABLED);
                        GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest((AccessToken) null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, (GraphRequest.Callback) null);
                        newGraphPathRequest.setParameters(bundle);
                        JSONObject jSONObject = newGraphPathRequest.executeAndWait().getJSONObject();
                        if (jSONObject != null) {
                            OooO oooO = codelessSetupEnabled;
                            oooO.cWbN6pumKk(Boolean.valueOf(jSONObject.optBoolean(EVENTS_CODELESS_SETUP_ENABLED, false)));
                            oooO.R7N8DF4OVS(j);
                            INSTANCE.OooO0OO(oooO);
                        }
                    }
                }
                isFetchingCodelessStatus.set(false);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final Boolean OyIbF7L6XB() {
        String str = "";
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            INSTANCE.OooO0O0();
            SharedPreferences sharedPreferences = userSettingPref;
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString(autoLogAppEventsEnabledLocally.Wja3o2vx62(), str);
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                }
                return null;
            }
            C8255OooO0o0.Ooooo00("userSettingPref");
            throw null;
        } catch (JSONException e) {
            Utility.logd(TAG, (Exception) e);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final boolean getAdvertiserIDCollectionEnabled() {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            INSTANCE.DxDJysLV5r();
            return advertiserIDCollectionEnabled.BsUTWEAMAI();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean getAutoInitEnabled() {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            INSTANCE.DxDJysLV5r();
            return autoInitEnabled.BsUTWEAMAI();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean getAutoLogAppEventsEnabled() {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            UserSettingsManager userSettingsManager = INSTANCE;
            userSettingsManager.DxDJysLV5r();
            return userSettingsManager.Wja3o2vx62();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean getCodelessSetupEnabled() {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            INSTANCE.DxDJysLV5r();
            return codelessSetupEnabled.BsUTWEAMAI();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean getMonitorEnabled() {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            INSTANCE.DxDJysLV5r();
            return monitorEnabled.BsUTWEAMAI();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final void logIfAutoAppLinkEnabled() {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Context applicationContext = FacebookSdk.getApplicationContext();
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                C8255OooO0o0.OooOO0o(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                    InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(applicationContext);
                    Bundle bundle2 = new Bundle();
                    if (!Utility.isAutoAppLinkSetup()) {
                        bundle2.putString("SchemeWarning", AUTO_APP_LINK_WARNING);
                        Log.w(TAG, AUTO_APP_LINK_WARNING);
                    }
                    internalAppEventsLogger.logEvent("fb_auto_applink", bundle2);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void setAdvertiserIDCollectionEnabled(boolean z) {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                OooO oooO = advertiserIDCollectionEnabled;
                oooO.cWbN6pumKk(Boolean.valueOf(z));
                oooO.R7N8DF4OVS(System.currentTimeMillis());
                if (isInitialized.get()) {
                    INSTANCE.OooO0OO(oooO);
                } else {
                    INSTANCE.DxDJysLV5r();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void setAutoInitEnabled(boolean z) {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                OooO oooO = autoInitEnabled;
                oooO.cWbN6pumKk(Boolean.valueOf(z));
                oooO.R7N8DF4OVS(System.currentTimeMillis());
                if (isInitialized.get()) {
                    INSTANCE.OooO0OO(oooO);
                } else {
                    INSTANCE.DxDJysLV5r();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void setAutoLogAppEventsEnabled(boolean z) {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                OooO oooO = autoLogAppEventsEnabledLocally;
                oooO.cWbN6pumKk(Boolean.valueOf(z));
                oooO.R7N8DF4OVS(System.currentTimeMillis());
                if (isInitialized.get()) {
                    INSTANCE.OooO0OO(oooO);
                } else {
                    INSTANCE.DxDJysLV5r();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void setMonitorEnabled(boolean z) {
        Class<UserSettingsManager> cls = UserSettingsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                OooO oooO = monitorEnabled;
                oooO.cWbN6pumKk(Boolean.valueOf(z));
                oooO.R7N8DF4OVS(System.currentTimeMillis());
                if (isInitialized.get()) {
                    INSTANCE.OooO0OO(oooO);
                } else {
                    INSTANCE.DxDJysLV5r();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final Boolean BsUTWEAMAI() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            OooO0O0();
            Context applicationContext = FacebookSdk.getApplicationContext();
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            C8255OooO0o0.OooOO0o(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                OooO oooO = autoLogAppEventsEnabledLocally;
                if (bundle.containsKey(oooO.Wja3o2vx62())) {
                    return Boolean.valueOf(applicationInfo.metaData.getBoolean(oooO.Wja3o2vx62()));
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Utility.logd(TAG, (Exception) e);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
        return null;
    }

    public final void DxDJysLV5r() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (FacebookSdk.isInitialized()) {
                    if (isInitialized.compareAndSet(false, true)) {
                        SharedPreferences sharedPreferences = FacebookSdk.getApplicationContext().getSharedPreferences(USER_SETTINGS, 0);
                        C8255OooO0o0.OooOO0o(sharedPreferences, "getApplicationContext()\n…GS, Context.MODE_PRIVATE)");
                        userSettingPref = sharedPreferences;
                        OooO[] oooOArr = {autoLogAppEventsEnabledLocally, advertiserIDCollectionEnabled, autoInitEnabled};
                        if (!CrashShieldHandler.isObjectCrashing(this)) {
                            for (int i = 0; i < 3; i++) {
                                OooO oooO = oooOArr[i];
                                if (oooO == codelessSetupEnabled) {
                                    eyd3OXAZgV();
                                } else if (oooO.DxDJysLV5r() == null) {
                                    OooO00o(oooO);
                                    if (oooO.DxDJysLV5r() == null) {
                                        R7N8DF4OVS(oooO);
                                    }
                                } else {
                                    OooO0OO(oooO);
                                }
                            }
                        }
                        eyd3OXAZgV();
                        SJowARcXwM();
                        cWbN6pumKk();
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO00o(OooO oooO) {
        String str = "";
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                OooO0O0();
                SharedPreferences sharedPreferences = userSettingPref;
                if (sharedPreferences != null) {
                    String string = sharedPreferences.getString(oooO.Wja3o2vx62(), str);
                    if (string != null) {
                        str = string;
                    }
                    if (str.length() > 0) {
                        JSONObject jSONObject = new JSONObject(str);
                        oooO.cWbN6pumKk(Boolean.valueOf(jSONObject.getBoolean("value")));
                        oooO.R7N8DF4OVS(jSONObject.getLong(LAST_TIMESTAMP));
                        return;
                    }
                    return;
                }
                C8255OooO0o0.Ooooo00("userSettingPref");
                throw null;
            } catch (JSONException e) {
                Utility.logd(TAG, (Exception) e);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO0O0() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (!isInitialized.get()) {
                    throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO0OO(OooO oooO) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                OooO0O0();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", oooO.DxDJysLV5r());
                jSONObject.put(LAST_TIMESTAMP, oooO.eyd3OXAZgV());
                SharedPreferences sharedPreferences = userSettingPref;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putString(oooO.Wja3o2vx62(), jSONObject.toString()).apply();
                    cWbN6pumKk();
                    return;
                }
                C8255OooO0o0.Ooooo00("userSettingPref");
                throw null;
            } catch (Exception e) {
                Utility.logd(TAG, e);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void R7N8DF4OVS(OooO oooO) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                OooO0O0();
                Context applicationContext = FacebookSdk.getApplicationContext();
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                C8255OooO0o0.OooOO0o(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null && bundle.containsKey(oooO.Wja3o2vx62())) {
                    oooO.cWbN6pumKk(Boolean.valueOf(applicationInfo.metaData.getBoolean(oooO.Wja3o2vx62(), oooO.HISPj7KHQ7())));
                }
            } catch (PackageManager.NameNotFoundException e) {
                Utility.logd(TAG, (Exception) e);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void SJowARcXwM() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Context applicationContext = FacebookSdk.getApplicationContext();
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                C8255OooO0o0.OooOO0o(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    if (!bundle.containsKey(FacebookSdk.ADVERTISER_ID_COLLECTION_ENABLED_PROPERTY)) {
                        Log.w(TAG, ADVERTISERID_COLLECTION_NOT_SET_WARNING);
                    }
                    if (!getAdvertiserIDCollectionEnabled()) {
                        Log.w(TAG, ADVERTISERID_COLLECTION_FALSE_WARNING);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean Wja3o2vx62() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            Map<String, Boolean> cachedMigratedAutoLogValuesInAppSettings = FetchedAppSettingsManager.getCachedMigratedAutoLogValuesInAppSettings();
            if (cachedMigratedAutoLogValuesInAppSettings != null) {
                if (!cachedMigratedAutoLogValuesInAppSettings.isEmpty()) {
                    Boolean bool = cachedMigratedAutoLogValuesInAppSettings.get(FetchedAppSettingsManager.AUTO_LOG_APP_EVENT_ENABLED_FIELD);
                    Boolean bool2 = cachedMigratedAutoLogValuesInAppSettings.get(FetchedAppSettingsManager.AUTO_LOG_APP_EVENTS_DEFAULT_FIELD);
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    Boolean bool3 = null;
                    if (!CrashShieldHandler.isObjectCrashing(this)) {
                        Boolean OyIbF7L6XB = OyIbF7L6XB();
                        if (!(OyIbF7L6XB == null && (OyIbF7L6XB = BsUTWEAMAI()) == null)) {
                            bool3 = OyIbF7L6XB;
                        }
                    }
                    if (bool3 != null) {
                        return bool3.booleanValue();
                    }
                    if (bool2 != null) {
                        return bool2.booleanValue();
                    }
                    return true;
                }
            }
            return autoLogAppEventsEnabledLocally.BsUTWEAMAI();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final void cWbN6pumKk() {
        int i;
        int i2;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (isInitialized.get() && FacebookSdk.isInitialized()) {
                    Context applicationContext = FacebookSdk.getApplicationContext();
                    int i3 = 0;
                    boolean BsUTWEAMAI = autoInitEnabled.BsUTWEAMAI() | ((autoLogAppEventsEnabledLocally.BsUTWEAMAI() ? 1 : 0) << true) | ((advertiserIDCollectionEnabled.BsUTWEAMAI() ? 1 : 0) << true) | ((monitorEnabled.BsUTWEAMAI() ? 1 : 0) << true);
                    SharedPreferences sharedPreferences = userSettingPref;
                    if (sharedPreferences != null) {
                        int i4 = sharedPreferences.getInt(USER_SETTINGS_BITMASK, 0);
                        if (i4 != BsUTWEAMAI) {
                            SharedPreferences sharedPreferences2 = userSettingPref;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().putInt(USER_SETTINGS_BITMASK, BsUTWEAMAI ? 1 : 0).apply();
                                try {
                                    ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                                    C8255OooO0o0.OooOO0o(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                                    if (applicationInfo.metaData != null) {
                                        String[] strArr = {FacebookSdk.AUTO_INIT_ENABLED_PROPERTY, FacebookSdk.AUTO_LOG_APP_EVENTS_ENABLED_PROPERTY, FacebookSdk.ADVERTISER_ID_COLLECTION_ENABLED_PROPERTY, FacebookSdk.MONITOR_ENABLED_PROPERTY};
                                        boolean[] zArr = {true, true, true, true};
                                        i = 0;
                                        i2 = 0;
                                        while (i3 < 4) {
                                            try {
                                                i2 |= (applicationInfo.metaData.containsKey(strArr[i3]) ? 1 : 0) << i3;
                                                i |= (applicationInfo.metaData.getBoolean(strArr[i3], zArr[i3]) ? 1 : 0) << i3;
                                                i3++;
                                            } catch (PackageManager.NameNotFoundException unused) {
                                                i3 = i;
                                                i = i3;
                                                i3 = i2;
                                                InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(applicationContext);
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("usage", i3);
                                                bundle.putInt("initial", i);
                                                bundle.putInt("previous", i4);
                                                bundle.putInt("current", BsUTWEAMAI);
                                                internalAppEventsLogger.logChangedSettingsEvent(bundle);
                                            }
                                        }
                                        i3 = i2;
                                        InternalAppEventsLogger internalAppEventsLogger2 = new InternalAppEventsLogger(applicationContext);
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putInt("usage", i3);
                                        bundle2.putInt("initial", i);
                                        bundle2.putInt("previous", i4);
                                        bundle2.putInt("current", BsUTWEAMAI);
                                        internalAppEventsLogger2.logChangedSettingsEvent(bundle2);
                                    }
                                    i = 0;
                                    InternalAppEventsLogger internalAppEventsLogger22 = new InternalAppEventsLogger(applicationContext);
                                    Bundle bundle22 = new Bundle();
                                    bundle22.putInt("usage", i3);
                                    bundle22.putInt("initial", i);
                                    bundle22.putInt("previous", i4);
                                    bundle22.putInt("current", BsUTWEAMAI);
                                    internalAppEventsLogger22.logChangedSettingsEvent(bundle22);
                                } catch (PackageManager.NameNotFoundException unused2) {
                                    i2 = 0;
                                    i = i3;
                                    i3 = i2;
                                    InternalAppEventsLogger internalAppEventsLogger222 = new InternalAppEventsLogger(applicationContext);
                                    Bundle bundle222 = new Bundle();
                                    bundle222.putInt("usage", i3);
                                    bundle222.putInt("initial", i);
                                    bundle222.putInt("previous", i4);
                                    bundle222.putInt("current", BsUTWEAMAI);
                                    internalAppEventsLogger222.logChangedSettingsEvent(bundle222);
                                }
                            } else {
                                C8255OooO0o0.Ooooo00("userSettingPref");
                                throw null;
                            }
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("userSettingPref");
                        throw null;
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                OooO oooO = codelessSetupEnabled;
                OooO00o(oooO);
                long currentTimeMillis = System.currentTimeMillis();
                if (oooO.DxDJysLV5r() == null || currentTimeMillis - oooO.eyd3OXAZgV() >= TIMEOUT_7D) {
                    oooO.cWbN6pumKk((Boolean) null);
                    oooO.R7N8DF4OVS(0);
                    if (isFetchingCodelessStatus.compareAndSet(false, true)) {
                        FacebookSdk.getExecutor().execute(new C3557OooO0oo(currentTimeMillis, 0));
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
