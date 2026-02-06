package com.facebook.appevents.suggestedevents;

import android.content.SharedPreferences;
import com.facebook.FacebookSdk;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PredictionHistoryManager {
    @NotNull
    private static final String CLICKED_PATH_STORE = "com.facebook.internal.SUGGESTED_EVENTS_HISTORY";
    @NotNull
    public static final PredictionHistoryManager INSTANCE = new Object();
    @NotNull
    private static final String SUGGESTED_EVENTS_HISTORY = "SUGGESTED_EVENTS_HISTORY";
    @NotNull
    private static final Map<String, String> clickedViewPaths = new LinkedHashMap();
    @NotNull
    private static final AtomicBoolean initialized = new AtomicBoolean(false);
    private static SharedPreferences shardPreferences;

    public static final void addPrediction(@NotNull String str, @NotNull String str2) {
        Class<PredictionHistoryManager> cls = PredictionHistoryManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(str, "pathID");
                C8255OooO0o0.OooOOO0(str2, "predictedEvent");
                if (!initialized.get()) {
                    INSTANCE.HISPj7KHQ7();
                }
                Map<String, String> map = clickedViewPaths;
                map.put(str, str2);
                SharedPreferences sharedPreferences = shardPreferences;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putString(SUGGESTED_EVENTS_HISTORY, Utility.mapToJsonStr(HISPj7KHQ7.OooO0Oo(map))).apply();
                } else {
                    C8255OooO0o0.Ooooo00("shardPreferences");
                    throw null;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: org.json.JSONObject} */
    /* JADX WARNING: type inference failed for: r2v2, types: [org.json.JSONObject] */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: Can't wrap try/catch for region: R(10:4|5|6|7|(1:9)|18|12|13|14|15) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003a */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String getPathID(@org.jetbrains.annotations.NotNull android.view.View r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            java.lang.String r0 = "text"
            java.lang.Class<com.facebook.appevents.suggestedevents.PredictionHistoryManager> r1 = com.facebook.appevents.suggestedevents.PredictionHistoryManager.class
            boolean r2 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)
            r3 = 0
            if (r2 == 0) goto L_0x000c
            return r3
        L_0x000c:
            java.lang.String r2 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r2)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)     // Catch:{ all -> 0x0033 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x0033 }
            r2.<init>()     // Catch:{ all -> 0x0033 }
            r2.put(r0, r5)     // Catch:{ JSONException -> 0x003a }
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch:{ JSONException -> 0x003a }
            r5.<init>()     // Catch:{ JSONException -> 0x003a }
        L_0x0021:
            if (r4 == 0) goto L_0x0035
            java.lang.Class r0 = r4.getClass()     // Catch:{ JSONException -> 0x003a }
            java.lang.String r0 = r0.getSimpleName()     // Catch:{ JSONException -> 0x003a }
            r5.put(r0)     // Catch:{ JSONException -> 0x003a }
            android.view.ViewGroup r4 = com.facebook.appevents.codeless.internal.ViewHierarchy.getParentOfView(r4)     // Catch:{ JSONException -> 0x003a }
            goto L_0x0021
        L_0x0033:
            r4 = move-exception
            goto L_0x0043
        L_0x0035:
            java.lang.String r4 = "classname"
            r2.put(r4, r5)     // Catch:{ JSONException -> 0x003a }
        L_0x003a:
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x0033 }
            java.lang.String r4 = com.facebook.internal.Utility.sha256hash((java.lang.String) r4)     // Catch:{ all -> 0x0033 }
            return r4
        L_0x0043:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r4, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.suggestedevents.PredictionHistoryManager.getPathID(android.view.View, java.lang.String):java.lang.String");
    }

    @Nullable
    public static final String queryEvent(@NotNull String str) {
        Class<PredictionHistoryManager> cls = PredictionHistoryManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "pathID");
            Map<String, String> map = clickedViewPaths;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final void HISPj7KHQ7() {
        String str = "";
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                AtomicBoolean atomicBoolean = initialized;
                if (!atomicBoolean.get()) {
                    SharedPreferences sharedPreferences = FacebookSdk.getApplicationContext().getSharedPreferences(CLICKED_PATH_STORE, 0);
                    C8255OooO0o0.OooOO0o(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
                    shardPreferences = sharedPreferences;
                    Map<String, String> map = clickedViewPaths;
                    String string = sharedPreferences.getString(SUGGESTED_EVENTS_HISTORY, str);
                    if (string != null) {
                        str = string;
                    }
                    map.putAll(Utility.jsonStrToMap(str));
                    atomicBoolean.set(true);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
