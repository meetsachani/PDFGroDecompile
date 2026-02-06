package com.facebook.appevents.integrity;

import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.d9;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class RedactedEventsManager {
    @NotNull
    public static final RedactedEventsManager INSTANCE = new Object();
    private static boolean enabled;
    @NotNull
    private static Map<String, HashSet<String>> redactedEvents = new HashMap();

    public static final void disable() {
        Class<RedactedEventsManager> cls = RedactedEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = false;
                redactedEvents = new HashMap();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void enable() {
        Class<RedactedEventsManager> cls = RedactedEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                INSTANCE.HISPj7KHQ7();
                if (!redactedEvents.isEmpty()) {
                    enabled = true;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @NotNull
    public static final String processEventsRedaction(@NotNull String str) {
        RedactedEventsManager redactedEventsManager;
        Class<RedactedEventsManager> cls = RedactedEventsManager.class;
        String str2 = null;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, d9.h.j0);
            if (enabled) {
                redactedEventsManager = INSTANCE;
                redactedEventsManager.getClass();
                if (!CrashShieldHandler.isObjectCrashing(redactedEventsManager)) {
                    Iterator it2 = redactedEvents.keySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str3 = (String) it2.next();
                            HashSet hashSet = redactedEvents.get(str3);
                            if (hashSet != null && hashSet.contains(str)) {
                                str2 = str3;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (str2 != null) {
                    return str2;
                }
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
        return str;
    }

    public final void HISPj7KHQ7() {
        HashSet<String> convertJSONArrayToHashSet;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                if (queryAppSettings != null) {
                    try {
                        redactedEvents = new HashMap();
                        JSONArray redactedEvents2 = queryAppSettings.getRedactedEvents();
                        if (redactedEvents2 != null && redactedEvents2.length() != 0) {
                            int length = redactedEvents2.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = redactedEvents2.getJSONObject(i);
                                boolean has = jSONObject.has("key");
                                boolean has2 = jSONObject.has("value");
                                if (has && has2) {
                                    String string = jSONObject.getString("key");
                                    JSONArray jSONArray = jSONObject.getJSONArray("value");
                                    if (!(string == null || (convertJSONArrayToHashSet = Utility.convertJSONArrayToHashSet(jSONArray)) == null)) {
                                        redactedEvents.put(string, convertJSONArrayToHashSet);
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
