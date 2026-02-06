package com.facebook.appevents.cloudbridge;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.qt;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o0O0oOoo.C3941HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class AppEventsCAPIManager {
    @NotNull
    public static final AppEventsCAPIManager INSTANCE = new Object();
    @NotNull
    private static final String SETTINGS_PATH = "/cloudbridge_settings";
    private static final String TAG = "com.facebook.appevents.cloudbridge.AppEventsCAPIManager";
    private static boolean isEnabled;

    public static final void enable() {
        try {
            C3941HISPj7KHQ7 hISPj7KHQ7 = new C3941HISPj7KHQ7(0);
            GraphRequest graphRequest = new GraphRequest((AccessToken) null, FacebookSdk.getApplicationId() + SETTINGS_PATH, (Bundle) null, HttpMethod.GET, hISPj7KHQ7, (String) null, 32, (C8263OyIbF7L6XB) null);
            Logger.Companion companion = Logger.Companion;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = TAG;
            C8255OooO0o0.OooOO0O(str, "null cannot be cast to non-null type kotlin.String");
            companion.log(loggingBehavior, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
            graphRequest.executeAsync();
        } catch (JSONException e) {
            Logger.Companion companion2 = Logger.Companion;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
            String str2 = TAG;
            C8255OooO0o0.OooOO0O(str2, "null cannot be cast to non-null type kotlin.String");
            companion2.log(loggingBehavior2, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", C6887OooO0oo.OoooOO0(e));
        }
    }

    @Nullable
    public static final Map<String, Object> getSavedCloudBridgeCredentials$facebook_core_release() {
        Class<AppEventsCAPIManager> cls = AppEventsCAPIManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = FacebookSdk.getApplicationContext().getSharedPreferences(FacebookSdk.CLOUDBRIDGE_SAVED_CREDENTIALS, 0);
            if (sharedPreferences == null) {
                return null;
            }
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
            String string = sharedPreferences.getString(settingsAPIFields.getRawValue(), (String) null);
            SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
            String string2 = sharedPreferences.getString(settingsAPIFields2.getRawValue(), (String) null);
            SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
            String string3 = sharedPreferences.getString(settingsAPIFields3.getRawValue(), (String) null);
            if (string != null) {
                if (!OooOO0.o0000Ooo(string)) {
                    if (string2 != null) {
                        if (!OooOO0.o0000Ooo(string2)) {
                            if (string3 != null) {
                                if (!OooOO0.o0000Ooo(string3)) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put(settingsAPIFields2.getRawValue(), string2);
                                    linkedHashMap.put(settingsAPIFields.getRawValue(), string);
                                    linkedHashMap.put(settingsAPIFields3.getRawValue(), string3);
                                    Logger.Companion.log(LoggingBehavior.APP_EVENTS, TAG.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                                    return linkedHashMap;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final void getCAPIGSettingsFromGraphResponse$facebook_core_release(@NotNull GraphResponse graphResponse) {
        Object obj;
        boolean z;
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        if (graphResponse.getError() != null) {
            Logger.Companion companion = Logger.Companion;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = TAG;
            C8255OooO0o0.OooOO0O(str, "null cannot be cast to non-null type kotlin.String");
            companion.log(loggingBehavior, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", graphResponse.getError().toString(), String.valueOf(graphResponse.getError().getException()));
            Map<String, Object> savedCloudBridgeCredentials$facebook_core_release = getSavedCloudBridgeCredentials$facebook_core_release();
            if (savedCloudBridgeCredentials$facebook_core_release != null) {
                URL url = new URL(String.valueOf(savedCloudBridgeCredentials$facebook_core_release.get(SettingsAPIFields.URL.getRawValue())));
                String valueOf = String.valueOf(savedCloudBridgeCredentials$facebook_core_release.get(SettingsAPIFields.DATASETID.getRawValue()));
                AppEventsConversionsAPITransformerWebRequests.configure(valueOf, url.getProtocol() + "://" + url.getHost(), String.valueOf(savedCloudBridgeCredentials$facebook_core_release.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
                isEnabled = true;
                return;
            }
            return;
        }
        Logger.Companion companion2 = Logger.Companion;
        LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
        String str2 = TAG;
        C8255OooO0o0.OooOO0O(str2, "null cannot be cast to non-null type kotlin.String");
        companion2.log(loggingBehavior2, str2, " \n\nGraph Response Received: \n================\n%s\n\n ", graphResponse);
        JSONObject jSONObject = graphResponse.getJSONObject();
        if (jSONObject != null) {
            try {
                obj = jSONObject.get("data");
            } catch (JSONException e) {
                Logger.Companion companion3 = Logger.Companion;
                LoggingBehavior loggingBehavior3 = LoggingBehavior.APP_EVENTS;
                String str3 = TAG;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                companion3.log(loggingBehavior3, str3, "CloudBridge Settings API response is not a valid json: \n%s ", C6887OooO0oo.OoooOO0(e));
                return;
            } catch (NullPointerException e2) {
                Logger.Companion companion4 = Logger.Companion;
                LoggingBehavior loggingBehavior4 = LoggingBehavior.APP_EVENTS;
                String str4 = TAG;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                companion4.log(loggingBehavior4, str4, "CloudBridge Settings API response is not a valid json: \n%s ", C6887OooO0oo.OoooOO0(e2));
                return;
            }
        } else {
            obj = null;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type org.json.JSONArray");
        Map<String, Object> convertJSONObjectToHashMap = Utility.convertJSONObjectToHashMap(new JSONObject((String) oOOO0O0O.oO0oO0.OooOO0.o0000(Utility.convertJSONArrayToList((JSONArray) obj))));
        String str5 = (String) convertJSONObjectToHashMap.get(SettingsAPIFields.URL.getRawValue());
        String str6 = (String) convertJSONObjectToHashMap.get(SettingsAPIFields.DATASETID.getRawValue());
        String str7 = (String) convertJSONObjectToHashMap.get(SettingsAPIFields.ACCESSKEY.getRawValue());
        if (str5 == null || str6 == null || str7 == null) {
            C8255OooO0o0.OooOO0o(str2, "TAG");
            companion2.log(loggingBehavior2, str2, "CloudBridge Settings API response doesn't have valid data");
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests.configure(str6, str5, str7);
            setSavedCloudBridgeCredentials$facebook_core_release(convertJSONObjectToHashMap);
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.ENABLED;
            if (convertJSONObjectToHashMap.get(settingsAPIFields.getRawValue()) != null) {
                Object obj2 = convertJSONObjectToHashMap.get(settingsAPIFields.getRawValue());
                C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                z = ((Boolean) obj2).booleanValue();
            } else {
                z = false;
            }
            isEnabled = z;
        } catch (MalformedURLException e3) {
            Logger.Companion companion5 = Logger.Companion;
            LoggingBehavior loggingBehavior5 = LoggingBehavior.APP_EVENTS;
            String str8 = TAG;
            C8255OooO0o0.OooOO0o(str8, "TAG");
            companion5.log(loggingBehavior5, str8, "CloudBridge Settings API response doesn't have valid url\n %s ", C6887OooO0oo.OoooOO0(e3));
        }
    }

    public final boolean isEnabled$facebook_core_release() {
        return isEnabled;
    }

    public final void setEnabled$facebook_core_release(boolean z) {
        isEnabled = z;
    }

    public final void setSavedCloudBridgeCredentials$facebook_core_release(@Nullable Map<String, ? extends Object> map) {
        SharedPreferences sharedPreferences = FacebookSdk.getApplicationContext().getSharedPreferences(FacebookSdk.CLOUDBRIDGE_SAVED_CREDENTIALS, 0);
        if (sharedPreferences != null) {
            if (map == null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.clear();
                edit.apply();
                return;
            }
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
            Object obj = map.get(settingsAPIFields.getRawValue());
            SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
            Object obj2 = map.get(settingsAPIFields2.getRawValue());
            SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
            Object obj3 = map.get(settingsAPIFields3.getRawValue());
            if (obj != null && obj2 != null && obj3 != null) {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                edit2.putString(settingsAPIFields.getRawValue(), obj.toString());
                edit2.putString(settingsAPIFields2.getRawValue(), obj2.toString());
                edit2.putString(settingsAPIFields3.getRawValue(), obj3.toString());
                edit2.apply();
                Logger.Companion.log(LoggingBehavior.APP_EVENTS, TAG.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
            }
        }
    }
}
