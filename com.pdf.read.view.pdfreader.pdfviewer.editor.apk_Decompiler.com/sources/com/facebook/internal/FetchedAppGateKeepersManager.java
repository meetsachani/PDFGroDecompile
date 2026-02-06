package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.internal.gatekeeper.GateKeeper;
import com.facebook.internal.gatekeeper.GateKeeperRuntimeCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class FetchedAppGateKeepersManager {
    @NotNull
    private static final String APPLICATION_FIELDS = "fields";
    private static final long APPLICATION_GATEKEEPER_CACHE_TIMEOUT = 3600000;
    @NotNull
    private static final String APPLICATION_GATEKEEPER_EDGE = "mobile_sdk_gk";
    @NotNull
    private static final String APPLICATION_GATEKEEPER_FIELD = "gatekeepers";
    @NotNull
    private static final String APPLICATION_GRAPH_DATA = "data";
    @NotNull
    private static final String APPLICATION_PLATFORM = "platform";
    @NotNull
    private static final String APPLICATION_SDK_VERSION = "sdk_version";
    @NotNull
    private static final String APP_GATEKEEPERS_PREFS_KEY_FORMAT = "com.facebook.internal.APP_GATEKEEPERS.%s";
    @NotNull
    private static final String APP_GATEKEEPERS_PREFS_STORE = "com.facebook.internal.preferences.APP_GATEKEEPERS";
    @NotNull
    private static final String APP_PLATFORM = "android";
    @NotNull
    public static final FetchedAppGateKeepersManager INSTANCE = new Object();
    @Nullable
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(FetchedAppGateKeepersManager.class).getSimpleName();
    @NotNull
    private static final ConcurrentLinkedQueue<Callback> callbacks = new ConcurrentLinkedQueue<>();
    @NotNull
    private static final Map<String, JSONObject> fetchedAppGateKeepers = new ConcurrentHashMap();
    @Nullable
    private static GateKeeperRuntimeCache gateKeeperRuntimeCache;
    @NotNull
    private static final AtomicBoolean isLoading = new AtomicBoolean(false);
    @Nullable
    private static Long timestamp;

    public interface Callback {
        void onCompleted();
    }

    public static void HISPj7KHQ7(Context context, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "$applicationId");
        INSTANCE.getClass();
        JSONObject Wja3o2vx62 = Wja3o2vx62();
        if (Wja3o2vx62.length() != 0) {
            parseAppGateKeepersFromJSON$facebook_core_release(str, Wja3o2vx62);
            context.getSharedPreferences(APP_GATEKEEPERS_PREFS_STORE, 0).edit().putString(str2, Wja3o2vx62.toString()).apply();
            timestamp = Long.valueOf(System.currentTimeMillis());
        }
        eyd3OXAZgV();
        isLoading.set(false);
    }

    public static JSONObject Wja3o2vx62() {
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("platform", "android");
        DxDJysLV5r.putString(APPLICATION_SDK_VERSION, FacebookSdk.getSdkVersion());
        DxDJysLV5r.putString("fields", APPLICATION_GATEKEEPER_FIELD);
        GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest((AccessToken) null, String.format("app/%s", Arrays.copyOf(new Object[]{APPLICATION_GATEKEEPER_EDGE}, 1)), (GraphRequest.Callback) null);
        newGraphPathRequest.setParameters(DxDJysLV5r);
        JSONObject jsonObject = newGraphPathRequest.executeAndWait().getJsonObject();
        return jsonObject == null ? new JSONObject() : jsonObject;
    }

    public static void eyd3OXAZgV() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue<Callback> concurrentLinkedQueue = callbacks;
            if (!concurrentLinkedQueue.isEmpty()) {
                Callback poll = concurrentLinkedQueue.poll();
                if (poll != null) {
                    handler.post(new DxDJysLV5r(poll, 5));
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r1 = r2.get(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean getGateKeeperForKey(@org.jetbrains.annotations.NotNull java.lang.String r1, @org.jetbrains.annotations.Nullable java.lang.String r2, boolean r3) {
        /*
            java.lang.String r0 = "name"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            com.facebook.internal.FetchedAppGateKeepersManager r0 = INSTANCE
            java.util.Map r2 = r0.getGateKeepersForApplication(r2)
            boolean r0 = r2.containsKey(r1)
            if (r0 != 0) goto L_0x0012
            goto L_0x001e
        L_0x0012:
            java.lang.Object r1 = r2.get(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L_0x001e
            boolean r3 = r1.booleanValue()
        L_0x001e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FetchedAppGateKeepersManager.getGateKeeperForKey(java.lang.String, java.lang.String, boolean):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
        r8 = r8.optJSONArray("data");
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized org.json.JSONObject parseAppGateKeepersFromJSON$facebook_core_release(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.Nullable org.json.JSONObject r8) {
        /*
            java.lang.Class<com.facebook.internal.FetchedAppGateKeepersManager> r0 = com.facebook.internal.FetchedAppGateKeepersManager.class
            monitor-enter(r0)
            java.lang.String r1 = "applicationId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)     // Catch:{ all -> 0x0018 }
            java.util.Map<java.lang.String, org.json.JSONObject> r1 = fetchedAppGateKeepers     // Catch:{ all -> 0x0018 }
            java.lang.Object r1 = r1.get(r7)     // Catch:{ all -> 0x0018 }
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x001a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x0018 }
            r1.<init>()     // Catch:{ all -> 0x0018 }
            goto L_0x001a
        L_0x0018:
            r7 = move-exception
            goto L_0x0069
        L_0x001a:
            r2 = 0
            if (r8 == 0) goto L_0x002a
            java.lang.String r3 = "data"
            org.json.JSONArray r8 = r8.optJSONArray(r3)     // Catch:{ all -> 0x0018 }
            if (r8 == 0) goto L_0x002a
            org.json.JSONObject r8 = r8.optJSONObject(r2)     // Catch:{ all -> 0x0018 }
            goto L_0x002b
        L_0x002a:
            r8 = 0
        L_0x002b:
            if (r8 != 0) goto L_0x0032
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ all -> 0x0018 }
            r8.<init>()     // Catch:{ all -> 0x0018 }
        L_0x0032:
            java.lang.String r3 = "gatekeepers"
            org.json.JSONArray r8 = r8.optJSONArray(r3)     // Catch:{ all -> 0x0018 }
            if (r8 != 0) goto L_0x003f
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch:{ all -> 0x0018 }
            r8.<init>()     // Catch:{ all -> 0x0018 }
        L_0x003f:
            int r3 = r8.length()     // Catch:{ all -> 0x0018 }
        L_0x0043:
            if (r2 >= r3) goto L_0x0062
            org.json.JSONObject r4 = r8.getJSONObject(r2)     // Catch:{ JSONException -> 0x0059 }
            java.lang.String r5 = "key"
            java.lang.String r5 = r4.getString(r5)     // Catch:{ JSONException -> 0x0059 }
            java.lang.String r6 = "value"
            boolean r4 = r4.getBoolean(r6)     // Catch:{ JSONException -> 0x0059 }
            r1.put(r5, r4)     // Catch:{ JSONException -> 0x0059 }
            goto L_0x005f
        L_0x0059:
            r4 = move-exception
            java.lang.String r5 = "FacebookSDK"
            com.facebook.internal.Utility.logd((java.lang.String) r5, (java.lang.Exception) r4)     // Catch:{ all -> 0x0018 }
        L_0x005f:
            int r2 = r2 + 1
            goto L_0x0043
        L_0x0062:
            java.util.Map<java.lang.String, org.json.JSONObject> r8 = fetchedAppGateKeepers     // Catch:{ all -> 0x0018 }
            r8.put(r7, r1)     // Catch:{ all -> 0x0018 }
            monitor-exit(r0)
            return r1
        L_0x0069:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FetchedAppGateKeepersManager.parseAppGateKeepersFromJSON$facebook_core_release(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    @NotNull
    public static final JSONObject queryAppGateKeepers(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "applicationId");
        if (!z) {
            Map<String, JSONObject> map = fetchedAppGateKeepers;
            if (map.containsKey(str)) {
                JSONObject jSONObject = map.get(str);
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        }
        INSTANCE.getClass();
        JSONObject Wja3o2vx62 = Wja3o2vx62();
        FacebookSdk.getApplicationContext().getSharedPreferences(APP_GATEKEEPERS_PREFS_STORE, 0).edit().putString(String.format(APP_GATEKEEPERS_PREFS_KEY_FORMAT, Arrays.copyOf(new Object[]{str}, 1)), Wja3o2vx62.toString()).apply();
        return parseAppGateKeepersFromJSON$facebook_core_release(str, Wja3o2vx62);
    }

    public static final void resetRuntimeGateKeeperCache() {
        GateKeeperRuntimeCache gateKeeperRuntimeCache2 = gateKeeperRuntimeCache;
        if (gateKeeperRuntimeCache2 != null) {
            GateKeeperRuntimeCache.resetCache$default(gateKeeperRuntimeCache2, (String) null, 1, (Object) null);
        }
    }

    public static final void setRuntimeGateKeeper(@NotNull String str, @NotNull GateKeeper gateKeeper) {
        C8255OooO0o0.OooOOO0(str, "applicationId");
        C8255OooO0o0.OooOOO0(gateKeeper, "gateKeeper");
        GateKeeperRuntimeCache gateKeeperRuntimeCache2 = gateKeeperRuntimeCache;
        if ((gateKeeperRuntimeCache2 != null ? gateKeeperRuntimeCache2.getGateKeeper(str, gateKeeper.getName()) : null) != null) {
            GateKeeperRuntimeCache gateKeeperRuntimeCache3 = gateKeeperRuntimeCache;
            if (gateKeeperRuntimeCache3 != null) {
                gateKeeperRuntimeCache3.setGateKeeper(str, gateKeeper);
                return;
            }
            return;
        }
        Log.w(TAG, "Missing gatekeeper runtime cache");
    }

    public static /* synthetic */ void setRuntimeGateKeeper$default(String str, GateKeeper gateKeeper, int i, Object obj) {
        if ((i & 1) != 0) {
            str = FacebookSdk.getApplicationId();
        }
        setRuntimeGateKeeper(str, gateKeeper);
    }

    @NotNull
    public final Map<String, Boolean> getGateKeepersForApplication(@Nullable String str) {
        loadAppGateKeepersAsync();
        if (str != null) {
            Map<String, JSONObject> map = fetchedAppGateKeepers;
            if (map.containsKey(str)) {
                GateKeeperRuntimeCache gateKeeperRuntimeCache2 = gateKeeperRuntimeCache;
                List<GateKeeper> dumpGateKeepers = gateKeeperRuntimeCache2 != null ? gateKeeperRuntimeCache2.dumpGateKeepers(str) : null;
                if (dumpGateKeepers != null) {
                    HashMap hashMap = new HashMap();
                    for (GateKeeper gateKeeper : dumpGateKeepers) {
                        hashMap.put(gateKeeper.getName(), Boolean.valueOf(gateKeeper.getValue()));
                    }
                    return hashMap;
                }
                HashMap hashMap2 = new HashMap();
                JSONObject jSONObject = map.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    C8255OooO0o0.OooOO0o(next, "key");
                    hashMap2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                GateKeeperRuntimeCache gateKeeperRuntimeCache3 = gateKeeperRuntimeCache;
                if (gateKeeperRuntimeCache3 == null) {
                    gateKeeperRuntimeCache3 = new GateKeeperRuntimeCache();
                }
                ArrayList arrayList = new ArrayList(hashMap2.size());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    arrayList.add(new GateKeeper((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                gateKeeperRuntimeCache3.setGateKeepers(str, arrayList);
                gateKeeperRuntimeCache = gateKeeperRuntimeCache3;
                return hashMap2;
            }
        }
        return new HashMap();
    }

    public final void loadAppGateKeepersAsync() {
        loadAppGateKeepersAsync((Callback) null);
    }

    public static final synchronized void loadAppGateKeepersAsync(@Nullable Callback callback) {
        synchronized (FetchedAppGateKeepersManager.class) {
            if (callback != null) {
                try {
                    callbacks.add(callback);
                } catch (JSONException e) {
                    Utility.logd(Utility.LOG_TAG, (Exception) e);
                } catch (Throwable th) {
                    throw th;
                }
            }
            String applicationId = FacebookSdk.getApplicationId();
            FetchedAppGateKeepersManager fetchedAppGateKeepersManager = INSTANCE;
            Long l = timestamp;
            fetchedAppGateKeepersManager.getClass();
            if (l != null) {
                if (System.currentTimeMillis() - l.longValue() < APPLICATION_GATEKEEPER_CACHE_TIMEOUT && fetchedAppGateKeepers.containsKey(applicationId)) {
                    eyd3OXAZgV();
                    return;
                }
            }
            Context applicationContext = FacebookSdk.getApplicationContext();
            String format = String.format(APP_GATEKEEPERS_PREFS_KEY_FORMAT, Arrays.copyOf(new Object[]{applicationId}, 1));
            if (applicationContext != null) {
                JSONObject jSONObject = null;
                String string = applicationContext.getSharedPreferences(APP_GATEKEEPERS_PREFS_STORE, 0).getString(format, (String) null);
                if (!Utility.isNullOrEmpty(string)) {
                    jSONObject = new JSONObject(string);
                    if (jSONObject != null) {
                        parseAppGateKeepersFromJSON$facebook_core_release(applicationId, jSONObject);
                    }
                }
                Executor executor = FacebookSdk.getExecutor();
                if (executor != null) {
                    if (isLoading.compareAndSet(false, true)) {
                        executor.execute(new cWbN6pumKk(applicationContext, applicationId, format));
                    }
                }
            }
        }
    }
}
