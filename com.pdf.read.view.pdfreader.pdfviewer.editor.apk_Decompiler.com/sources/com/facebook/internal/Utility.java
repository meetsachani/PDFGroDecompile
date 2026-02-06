package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.internal.AppLinkManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.d9;
import com.ironsource.e9;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

public final class Utility {
    @NotNull
    private static final String ARC_DEVICE_PATTERN = ".+_cheets|cheets_.+";
    public static final int DEFAULT_STREAM_BUFFER_SIZE = 8192;
    @NotNull
    private static final String EXTRA_APP_EVENTS_INFO_FORMAT_VERSION = "a2";
    @NotNull
    private static final String FACEBOOK_PROFILE_FIELDS = "id,name,first_name,middle_name,last_name";
    @NotNull
    private static final String HASH_ALGORITHM_MD5 = "MD5";
    @NotNull
    private static final String HASH_ALGORITHM_SHA1 = "SHA-1";
    @NotNull
    private static final String HASH_ALGORITHM_SHA256 = "SHA-256";
    @NotNull
    private static final String INSTAGRAM_PROFILE_FIELDS = "id,name,profile_picture";
    @NotNull
    public static final Utility INSTANCE = new Object();
    @NotNull
    public static final String LOG_TAG = "FacebookSDK";
    @NotNull
    private static final String NO_CARRIER = "NoCarrier";
    private static final int REFRESH_TIME_FOR_EXTENDED_DEVICE_INFO_MILLIS = 1800000;
    @NotNull
    private static final String URL_SCHEME = "https";
    @NotNull
    private static final String UTF8 = "UTF-8";
    private static long availableExternalStorageGB = -1;
    @NotNull
    private static String carrierName = "NoCarrier";
    @NotNull
    private static String deviceTimeZoneName = "";
    @NotNull
    private static String deviceTimezoneAbbreviation = "";
    @Nullable
    private static Locale locale = null;
    private static int numCPUCores = 0;
    private static long timestampOfLastCheck = -1;
    private static long totalExternalStorageGB = -1;
    @Nullable
    private static String versionName = "";

    public interface GraphMeRequestWithCacheCallback {
        void onFailure(@Nullable FacebookException facebookException);

        void onSuccess(@Nullable JSONObject jSONObject);
    }

    public static boolean DxDJysLV5r(Context context) {
        Method methodQuietly = getMethodQuietly("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", (Class<?>[]) new Class[]{Context.class});
        if (methodQuietly == null) {
            return false;
        }
        Object invokeMethodQuietly = invokeMethodQuietly((Object) null, methodQuietly, context);
        return (invokeMethodQuietly instanceof Integer) && C8255OooO0o0.OooO0o(invokeMethodQuietly, 0);
    }

    public static void HISPj7KHQ7(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager instance = CookieManager.getInstance();
        String cookie = instance.getCookie(str);
        if (cookie != null) {
            for (String o0000OO : (String[]) OooOO0.o0000OO(cookie, new String[]{";"}, 0, 6).toArray(new String[0])) {
                String[] strArr = (String[]) OooOO0.o0000OO(o0000OO, new String[]{d9.i.f4696b}, 0, 6).toArray(new String[0]);
                if (strArr.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = strArr[0];
                    int length = str2.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i : length), 32) <= 0;
                        if (!z) {
                            if (!z2) {
                                z = true;
                            } else {
                                i++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    sb.append(str2.subSequence(i, length + 1).toString());
                    sb.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                    instance.setCookie(str, sb.toString());
                }
            }
            instance.removeExpiredCookie();
        }
    }

    public static GraphRequest Wja3o2vx62(String str) {
        Bundle bundle = new Bundle();
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        bundle.putString(GraphRequest.FIELDS_PARAM, C8255OooO0o0.OooO0o((currentAccessToken == null || currentAccessToken.getGraphDomain() == null) ? AccessToken.DEFAULT_GRAPH_DOMAIN : currentAccessToken.getGraphDomain(), FacebookSdk.INSTAGRAM) ? INSTAGRAM_PROFILE_FIELDS : FACEBOOK_PROFILE_FIELDS);
        bundle.putString("access_token", str);
        GraphRequest newMeRequest = GraphRequest.Companion.newMeRequest((AccessToken) null, (GraphRequest.GraphJSONObjectCallback) null);
        newMeRequest.setParameters(bundle);
        newMeRequest.setHttpMethod(HttpMethod.GET);
        return newMeRequest;
    }

    public static final <T> boolean areObjectsEqual(@Nullable T t, @Nullable T t2) {
        return t == null ? t2 == null : t.equals(t2);
    }

    @Nullable
    public static final JSONObject awaitGetGraphMeRequestWithCache(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, SDKConstants.PARAM_ACCESS_TOKEN);
        JSONObject profileInformation = ProfileInformationCache.getProfileInformation(str);
        if (profileInformation != null) {
            return profileInformation;
        }
        INSTANCE.getClass();
        GraphResponse executeAndWait = Wja3o2vx62(str).executeAndWait();
        if (executeAndWait.getError() != null) {
            return null;
        }
        return executeAndWait.getJsonObject();
    }

    @NotNull
    public static final Uri buildUri(@Nullable String str, @Nullable String str2, @Nullable Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                Object obj = bundle.get(next);
                if (obj instanceof String) {
                    builder.appendQueryParameter(next, (String) obj);
                }
            }
        }
        Uri build = builder.build();
        C8255OooO0o0.OooOO0o(build, "builder.build()");
        return build;
    }

    public static final void clearFacebookCookies(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            INSTANCE.getClass();
            HISPj7KHQ7(context, FacebookSdk.FACEBOOK_COM);
            HISPj7KHQ7(context, ".facebook.com");
            HISPj7KHQ7(context, "https://facebook.com");
            HISPj7KHQ7(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final void closeQuietly(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @Nullable
    public static final String coerceValueIfNullOrEmpty(@Nullable String str, @Nullable String str2) {
        return isNullOrEmpty(str) ? str2 : str;
    }

    @Nullable
    public static final HashSet<String> convertJSONArrayToHashSet(@Nullable JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet<String> hashSet = new HashSet<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            C8255OooO0o0.OooOO0o(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    @NotNull
    public static final List<String> convertJSONArrayToList(@NotNull JSONArray jSONArray) {
        C8255OooO0o0.OooOOO0(jSONArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArray.getString(i);
                C8255OooO0o0.OooOO0o(string, "jsonArray.getString(i)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    @NotNull
    public static final Map<String, Object> convertJSONObjectToHashMap(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        HashMap hashMap = new HashMap();
        JSONArray names = jSONObject.names();
        if (names == null) {
            return hashMap;
        }
        int length = names.length();
        for (int i = 0; i < length; i++) {
            try {
                String string = names.getString(i);
                C8255OooO0o0.OooOO0o(string, "keys.getString(i)");
                Object obj = jSONObject.get(string);
                if (obj instanceof JSONObject) {
                    obj = convertJSONObjectToHashMap((JSONObject) obj);
                }
                C8255OooO0o0.OooOO0o(obj, "value");
                hashMap.put(string, obj);
            } catch (JSONException unused) {
            }
        }
        return hashMap;
    }

    @NotNull
    public static final Map<String, String> convertJSONObjectToStringMap(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString = jSONObject.optString(next);
            if (optString != null) {
                C8255OooO0o0.OooOO0o(next, "key");
                hashMap.put(next, optString);
            }
        }
        return hashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int copyAndCloseInputStream(@org.jetbrains.annotations.Nullable java.io.InputStream r6, @org.jetbrains.annotations.NotNull java.io.OutputStream r7) throws java.io.IOException {
        /*
            java.lang.String r0 = "outputStream"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            r0 = 0
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch:{ all -> 0x0029 }
            r1.<init>(r6)     // Catch:{ all -> 0x0029 }
            r0 = 8192(0x2000, float:1.14794E-41)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x001d }
            r2 = 0
            r3 = r2
        L_0x0011:
            int r4 = r1.read(r0)     // Catch:{ all -> 0x001d }
            r5 = -1
            if (r4 == r5) goto L_0x0020
            r7.write(r0, r2, r4)     // Catch:{ all -> 0x001d }
            int r3 = r3 + r4
            goto L_0x0011
        L_0x001d:
            r7 = move-exception
            r0 = r1
            goto L_0x002a
        L_0x0020:
            r1.close()
            if (r6 == 0) goto L_0x0028
            r6.close()
        L_0x0028:
            return r3
        L_0x0029:
            r7 = move-exception
        L_0x002a:
            if (r0 == 0) goto L_0x002f
            r0.close()
        L_0x002f:
            if (r6 == 0) goto L_0x0034
            r6.close()
        L_0x0034:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.Utility.copyAndCloseInputStream(java.io.InputStream, java.io.OutputStream):int");
    }

    public static final void disconnectQuietly(@Nullable URLConnection uRLConnection) {
        if (uRLConnection != null && (uRLConnection instanceof HttpURLConnection)) {
            ((HttpURLConnection) uRLConnection).disconnect();
        }
    }

    public static String eyd3OXAZgV(String str, byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            C8255OooO0o0.OooOO0o(instance, "hash");
            instance.update(bArr);
            byte[] digest = instance.digest();
            StringBuilder sb = new StringBuilder();
            C8255OooO0o0.OooOO0o(digest, "digest");
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 >> 4) & 15));
                sb.append(Integer.toHexString(b2 & 15));
            }
            String sb2 = sb.toString();
            C8255OooO0o0.OooOO0o(sb2, "builder.toString()");
            return sb2;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @NotNull
    public static final String generateRandomString(int i) {
        String bigInteger = new BigInteger(i * 5, new Random()).toString(32);
        C8255OooO0o0.OooOO0o(bigInteger, "BigInteger(length * 5, r).toString(32)");
        return bigInteger;
    }

    @NotNull
    public static final String getActivityName(@Nullable Context context) {
        return context == null ? "null" : context == context.getApplicationContext() ? "unknown" : context.getClass().getSimpleName();
    }

    @NotNull
    public static final String getAppName(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            String applicationName = FacebookSdk.getApplicationName();
            if (applicationName != null) {
                return applicationName;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            if (i == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i);
            C8255OooO0o0.OooOO0o(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @Nullable
    public static final String getAppVersion() {
        Context applicationContext = FacebookSdk.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Nullable
    public static final Date getBundleLongAsDate(@Nullable Bundle bundle, @Nullable String str, @NotNull Date date) {
        long j;
        C8255OooO0o0.OooOOO0(date, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            j = ((Number) obj).longValue();
        } else {
            if (obj instanceof String) {
                try {
                    j = Long.parseLong((String) obj);
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        if (j == 0) {
            return new Date(Long.MAX_VALUE);
        }
        return new Date((j * 1000) + date.getTime());
    }

    public static final long getContentSize(@NotNull Uri uri) {
        C8255OooO0o0.OooOOO0(uri, "contentUri");
        Cursor cursor = null;
        try {
            Cursor query = FacebookSdk.getApplicationContext().getContentResolver().query(uri, (String[]) null, (String) null, (String[]) null, (String) null);
            if (query == null) {
                return 0;
            }
            int columnIndex = query.getColumnIndex("_size");
            query.moveToFirst();
            long j = query.getLong(columnIndex);
            query.close();
            return j;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @NotNull
    public static final Locale getCurrentLocale() {
        Locale resourceLocale = getResourceLocale();
        if (resourceLocale != null) {
            return resourceLocale;
        }
        Locale locale2 = Locale.getDefault();
        C8255OooO0o0.OooOO0o(locale2, "getDefault()");
        return locale2;
    }

    @Nullable
    public static final JSONObject getDataProcessingOptions() {
        Class<Utility> cls = Utility.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            String string = FacebookSdk.getApplicationContext().getSharedPreferences(FacebookSdk.DATA_PROCESSING_OPTIONS_PREFERENCES, 0).getString(FacebookSdk.DATA_PROCESSION_OPTIONS, (String) null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final String getGraphDomainFromTokenDomain(@Nullable String str) {
        String facebookDomain = FacebookSdk.getFacebookDomain();
        return str == null ? facebookDomain : str.equals(FacebookSdk.GAMING) ? C8337OooOOo0.o00oO0o(facebookDomain, FacebookSdk.FACEBOOK_COM, "fb.gg", false) : str.equals(FacebookSdk.INSTAGRAM) ? C8337OooOOo0.o00oO0o(facebookDomain, FacebookSdk.FACEBOOK_COM, FacebookSdk.INSTAGRAM_COM, false) : facebookDomain;
    }

    public static final void getGraphMeRequestWithCacheAsync(@NotNull String str, @NotNull GraphMeRequestWithCacheCallback graphMeRequestWithCacheCallback) {
        C8255OooO0o0.OooOOO0(str, SDKConstants.PARAM_ACCESS_TOKEN);
        C8255OooO0o0.OooOOO0(graphMeRequestWithCacheCallback, "callback");
        JSONObject profileInformation = ProfileInformationCache.getProfileInformation(str);
        if (profileInformation != null) {
            graphMeRequestWithCacheCallback.onSuccess(profileInformation);
            return;
        }
        C3568OooOOOo oooOOOo = new C3568OooOOOo(str, graphMeRequestWithCacheCallback);
        INSTANCE.getClass();
        GraphRequest Wja3o2vx62 = Wja3o2vx62(str);
        Wja3o2vx62.setCallback(oooOOOo);
        Wja3o2vx62.executeAsync();
    }

    @NotNull
    public static final String getMetadataApplicationId(@Nullable Context context) {
        Validate.notNull(context, "context");
        return FacebookSdk.getApplicationId();
    }

    @Nullable
    public static final Method getMethodQuietly(@NotNull Class<?> cls, @NotNull String str, @NotNull Class<?>... clsArr) {
        C8255OooO0o0.OooOOO0(cls, "clazz");
        C8255OooO0o0.OooOOO0(str, "methodName");
        C8255OooO0o0.OooOOO0(clsArr, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Nullable
    public static final Locale getResourceLocale() {
        try {
            return FacebookSdk.getApplicationContext().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static final Object getStringPropertyAsJSON(@NotNull JSONObject jSONObject, @Nullable String str, @Nullable String str2) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        Object opt = jSONObject.opt(str);
        if (opt != null && (opt instanceof String)) {
            opt = new JSONTokener((String) opt).nextValue();
        }
        if (opt == null || (opt instanceof JSONObject) || (opt instanceof JSONArray)) {
            return opt;
        }
        if (str2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(str2, opt);
            return jSONObject2;
        }
        throw new FacebookException("Got an unexpected non-JSON object.");
    }

    @Nullable
    public static final String getUriString(@Nullable Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    @Nullable
    public static final Object invokeMethodQuietly(@Nullable Object obj, @NotNull Method method, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(method, "method");
        C8255OooO0o0.OooOOO0(objArr, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean isAutoAppLinkSetup() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{FacebookSdk.getApplicationId()}, 1))));
            Context applicationContext = FacebookSdk.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            String packageName = applicationContext.getPackageName();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            C8255OooO0o0.OooOO0o(queryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (C8255OooO0o0.OooO0o(packageName, resolveInfo.activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ void isAutoAppLinkSetup$annotations() {
    }

    public static final boolean isAutofillAvailable(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        return autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled();
    }

    public static final boolean isChromeOS(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
    }

    public static final boolean isContentUri(@Nullable Uri uri) {
        return uri != null && "content".equalsIgnoreCase(uri.getScheme());
    }

    public static final boolean isCurrentAccessToken(@Nullable AccessToken accessToken) {
        return accessToken != null && accessToken.equals(AccessToken.Companion.getCurrentAccessToken());
    }

    public static final boolean isDataProcessingRestricted() {
        Class<Utility> cls = Utility.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            JSONObject dataProcessingOptions = getDataProcessingOptions();
            if (dataProcessingOptions == null) {
                return false;
            }
            try {
                JSONArray jSONArray = dataProcessingOptions.getJSONArray(FacebookSdk.DATA_PROCESSION_OPTIONS);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = jSONArray.getString(i);
                    C8255OooO0o0.OooOO0o(string, "options.getString(i)");
                    String lowerCase = string.toLowerCase();
                    C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                    if (lowerCase.equals("ldu")) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean isFileUri(@Nullable Uri uri) {
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public static final boolean isNullOrEmpty(@Nullable Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static final boolean isWebUri(@Nullable Uri uri) {
        return uri != null && ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme()));
    }

    @NotNull
    public static final Set<String> jsonArrayToSet(@NotNull JSONArray jSONArray) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            C8255OooO0o0.OooOO0o(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    @NotNull
    public static final List<String> jsonArrayToStringList(@NotNull JSONArray jSONArray) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    @NotNull
    public static final Map<String, String> jsonStrToMap(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                C8255OooO0o0.OooOO0o(next, "key");
                String string = jSONObject.getString(next);
                C8255OooO0o0.OooOO0o(string, "jsonObject.getString(key)");
                hashMap.put(next, string);
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final void logd(@Nullable String str, @Nullable Exception exc) {
        if (FacebookSdk.isDebugEnabled() && str != null && exc != null) {
            Log.d(str, exc.getClass().getSimpleName() + ": " + exc.getMessage());
        }
    }

    @NotNull
    public static final String mapToJsonStr(@NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(map, "map");
        String str = "";
        if (!map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry next : map.entrySet()) {
                    jSONObject.put((String) next.getKey(), (String) next.getValue());
                }
                str = jSONObject.toString();
            } catch (JSONException unused) {
            }
            C8255OooO0o0.OooOO0o(str, "{\n      try {\n        va…\n        \"\"\n      }\n    }");
        }
        return str;
    }

    @Nullable
    public static final String md5hash(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        INSTANCE.getClass();
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        return eyd3OXAZgV("MD5", bytes);
    }

    public static final boolean mustFixWindowParamsForAutofill(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return isAutofillAvailable(context);
    }

    @NotNull
    public static final Bundle parseUrlQueryString(@Nullable String str) {
        Bundle bundle = new Bundle();
        if (!isNullOrEmpty(str)) {
            if (str != null) {
                for (String o0000OO : (String[]) OooOO0.o0000OO(str, new String[]{d9.i.c}, 0, 6).toArray(new String[0])) {
                    String[] strArr = (String[]) OooOO0.o0000OO(o0000OO, new String[]{d9.i.f4696b}, 0, 6).toArray(new String[0]);
                    try {
                        if (strArr.length == 2) {
                            bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                        } else if (strArr.length == 1) {
                            bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), "");
                        }
                    } catch (UnsupportedEncodingException e) {
                        logd(LOG_TAG, (Exception) e);
                    }
                }
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        return bundle;
    }

    public static final void putCommaSeparatedStringList(@NotNull Bundle bundle, @Nullable String str, @Nullable List<String> list) {
        C8255OooO0o0.OooOOO0(bundle, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        if (list != null) {
            bundle.putString(str, TextUtils.join(",", list));
        }
    }

    public static final boolean putJSONValueInBundle(@NotNull Bundle bundle, @Nullable String str, @Nullable Object obj) {
        C8255OooO0o0.OooOOO0(bundle, "bundle");
        if (obj == null) {
            bundle.remove(str);
            return true;
        } else if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        } else if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        } else if (obj instanceof Double) {
            bundle.putDouble(str, ((Number) obj).doubleValue());
            return true;
        } else if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        } else if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return true;
        } else if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        } else if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return true;
        } else if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        } else if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        } else if (obj instanceof JSONArray) {
            bundle.putString(str, ((JSONArray) obj).toString());
            return true;
        } else if (!(obj instanceof JSONObject)) {
            return false;
        } else {
            bundle.putString(str, ((JSONObject) obj).toString());
            return true;
        }
    }

    public static final void putNonEmptyString(@NotNull Bundle bundle, @Nullable String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(bundle, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        if (!isNullOrEmpty(str2)) {
            bundle.putString(str, str2);
        }
    }

    public static final void putUri(@NotNull Bundle bundle, @Nullable String str, @Nullable Uri uri) {
        C8255OooO0o0.OooOOO0(bundle, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        if (uri != null) {
            putNonEmptyString(bundle, str, uri.toString());
        }
    }

    @Nullable
    public static final Map<String, String> readNonnullStringMapFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (!(readString == null || readString2 == null)) {
                hashMap.put(readString, readString2);
            }
        }
        return hashMap;
    }

    @NotNull
    public static final String readStreamToString(@Nullable InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[2048];
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        if (read != -1) {
                            sb.append(cArr, 0, read);
                        } else {
                            String sb2 = sb.toString();
                            C8255OooO0o0.OooOO0o(sb2, "{\n      bufferedInputStr…gBuilder.toString()\n    }");
                            closeQuietly(bufferedInputStream);
                            closeQuietly(inputStreamReader);
                            return sb2;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeQuietly(bufferedInputStream);
                    closeQuietly(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
                closeQuietly(bufferedInputStream);
                closeQuietly(inputStreamReader);
                throw th;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
            closeQuietly(bufferedInputStream);
            closeQuietly(inputStreamReader);
            throw th;
        }
    }

    @Nullable
    public static final Map<String, String> readStringMapFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            hashMap.put(parcel.readString(), parcel.readString());
        }
        return hashMap;
    }

    public static final void runOnNonUiThread(@Nullable Runnable runnable) {
        try {
            FacebookSdk.getExecutor().execute(runnable);
        } catch (Exception unused) {
        }
    }

    @NotNull
    public static final String safeGetStringFromResponse(@Nullable JSONObject jSONObject, @Nullable String str) {
        if (jSONObject == null) {
            return "";
        }
        String optString = jSONObject.optString(str, "");
        C8255OooO0o0.OooOO0o(optString, "response.optString(propertyName, \"\")");
        return optString;
    }

    public static final void setAppEventAttributionParameters(@NotNull JSONObject jSONObject, @Nullable AttributionIdentifiers attributionIdentifiers, @Nullable String str, boolean z, @NotNull Context context) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "params");
        C8255OooO0o0.OooOOO0(context, "context");
        FeatureManager.Feature feature = FeatureManager.Feature.ServiceUpdateCompliance;
        if (!FeatureManager.isEnabled(feature)) {
            jSONObject.put("anon_id", str);
        }
        jSONObject.put("application_tracking_enabled", !z);
        jSONObject.put("advertiser_id_collection_enabled", FacebookSdk.getAdvertiserIDCollectionEnabled());
        if (attributionIdentifiers != null) {
            if (FeatureManager.isEnabled(feature)) {
                Utility utility = INSTANCE;
                if (Build.VERSION.SDK_INT >= 31) {
                    utility.getClass();
                    if (DxDJysLV5r(context)) {
                        if (!attributionIdentifiers.isTrackingLimited()) {
                            jSONObject.put("anon_id", str);
                        }
                    }
                } else {
                    utility.getClass();
                }
                jSONObject.put("anon_id", str);
            }
            if (attributionIdentifiers.getAttributionId() != null) {
                if (FeatureManager.isEnabled(feature)) {
                    Utility utility2 = INSTANCE;
                    if (Build.VERSION.SDK_INT >= 31) {
                        utility2.getClass();
                        if (DxDJysLV5r(context)) {
                            if (!attributionIdentifiers.isTrackingLimited()) {
                                jSONObject.put(e9.c, attributionIdentifiers.getAttributionId());
                            }
                        }
                    } else {
                        utility2.getClass();
                    }
                    jSONObject.put(e9.c, attributionIdentifiers.getAttributionId());
                } else {
                    jSONObject.put(e9.c, attributionIdentifiers.getAttributionId());
                }
            }
            if (attributionIdentifiers.getAndroidAdvertiserId() != null) {
                jSONObject.put("advertiser_id", attributionIdentifiers.getAndroidAdvertiserId());
                jSONObject.put("advertiser_tracking_enabled", !attributionIdentifiers.isTrackingLimited());
            }
            if (!attributionIdentifiers.isTrackingLimited()) {
                String allHashedUserData = UserDataStore.getAllHashedUserData();
                if (allHashedUserData.length() != 0) {
                    jSONObject.put("ud", allHashedUserData);
                }
            }
            if (attributionIdentifiers.getAndroidInstallerPackage() != null) {
                jSONObject.put("installer_package", attributionIdentifiers.getAndroidInstallerPackage());
            }
        }
        AppLinkManager instance = AppLinkManager.Companion.getInstance();
        String info = instance != null ? instance.getInfo(AppLinkManager.CAMPAIGN_IDS_KEY) : null;
        if (info != null) {
            jSONObject.put(AppLinkManager.CAMPAIGN_IDS_KEY, info);
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x00ad */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00b7 A[Catch:{ Exception -> 0x00db }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x019f A[SYNTHETIC, Splitter:B:70:0x019f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void setAppEventExtendedDeviceInfoParameters(@org.jetbrains.annotations.NotNull org.json.JSONObject r11, @org.jetbrains.annotations.NotNull android.content.Context r12) throws org.json.JSONException {
        /*
            java.lang.String r0 = "mounted"
            java.lang.String r1 = "params"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            java.lang.String r1 = "appContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r1)
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            java.lang.String r2 = "a2"
            r1.put(r2)
            com.facebook.internal.Utility r2 = INSTANCE
            r2.getClass()
            long r2 = timestampOfLastCheck
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L_0x0032
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = timestampOfLastCheck
            long r4 = r4 - r6
            r6 = 1800000(0x1b7740, double:8.89318E-318)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x00db
        L_0x0032:
            long r4 = java.lang.System.currentTimeMillis()
            timestampOfLastCheck = r4
            java.util.TimeZone r2 = java.util.TimeZone.getDefault()     // Catch:{ AssertionError | Exception -> 0x005b }
            java.util.Date r4 = new java.util.Date     // Catch:{ AssertionError | Exception -> 0x005b }
            r4.<init>()     // Catch:{ AssertionError | Exception -> 0x005b }
            boolean r4 = r2.inDaylightTime(r4)     // Catch:{ AssertionError | Exception -> 0x005b }
            java.lang.String r4 = r2.getDisplayName(r4, r3)     // Catch:{ AssertionError | Exception -> 0x005b }
            java.lang.String r5 = "tz.getDisplayName(tz.inD…(Date()), TimeZone.SHORT)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)     // Catch:{ AssertionError | Exception -> 0x005b }
            deviceTimezoneAbbreviation = r4     // Catch:{ AssertionError | Exception -> 0x005b }
            java.lang.String r2 = r2.getID()     // Catch:{ AssertionError | Exception -> 0x005b }
            java.lang.String r4 = "tz.id"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ AssertionError | Exception -> 0x005b }
            deviceTimeZoneName = r2     // Catch:{ AssertionError | Exception -> 0x005b }
        L_0x005b:
            java.lang.String r2 = carrierName
            java.lang.String r4 = "NoCarrier"
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r4)
            if (r2 == 0) goto L_0x007d
            java.lang.String r2 = "phone"
            java.lang.Object r2 = r12.getSystemService(r2)     // Catch:{ Exception -> 0x007d }
            java.lang.String r4 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r4)     // Catch:{ Exception -> 0x007d }
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2     // Catch:{ Exception -> 0x007d }
            java.lang.String r2 = r2.getNetworkOperatorName()     // Catch:{ Exception -> 0x007d }
            java.lang.String r4 = "telephonyManager.networkOperatorName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ Exception -> 0x007d }
            carrierName = r2     // Catch:{ Exception -> 0x007d }
        L_0x007d:
            r4 = 4742290407621132288(0x41d0000000000000, double:1.073741824E9)
            java.lang.String r2 = android.os.Environment.getExternalStorageState()     // Catch:{ Exception -> 0x00ad }
            boolean r2 = r0.equals(r2)     // Catch:{ Exception -> 0x00ad }
            if (r2 == 0) goto L_0x00a3
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()     // Catch:{ Exception -> 0x00ad }
            android.os.StatFs r6 = new android.os.StatFs     // Catch:{ Exception -> 0x00ad }
            java.lang.String r2 = r2.getPath()     // Catch:{ Exception -> 0x00ad }
            r6.<init>(r2)     // Catch:{ Exception -> 0x00ad }
            int r2 = r6.getBlockCount()     // Catch:{ Exception -> 0x00ad }
            long r7 = (long) r2     // Catch:{ Exception -> 0x00ad }
            int r2 = r6.getBlockSize()     // Catch:{ Exception -> 0x00ad }
            long r9 = (long) r2     // Catch:{ Exception -> 0x00ad }
            long r7 = r7 * r9
            totalExternalStorageGB = r7     // Catch:{ Exception -> 0x00ad }
        L_0x00a3:
            long r6 = totalExternalStorageGB     // Catch:{ Exception -> 0x00ad }
            double r6 = (double) r6     // Catch:{ Exception -> 0x00ad }
            double r6 = r6 / r4
            long r6 = java.lang.Math.round(r6)     // Catch:{ Exception -> 0x00ad }
            totalExternalStorageGB = r6     // Catch:{ Exception -> 0x00ad }
        L_0x00ad:
            java.lang.String r2 = android.os.Environment.getExternalStorageState()     // Catch:{ Exception -> 0x00db }
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x00db }
            if (r0 == 0) goto L_0x00d1
            java.io.File r0 = android.os.Environment.getExternalStorageDirectory()     // Catch:{ Exception -> 0x00db }
            android.os.StatFs r2 = new android.os.StatFs     // Catch:{ Exception -> 0x00db }
            java.lang.String r0 = r0.getPath()     // Catch:{ Exception -> 0x00db }
            r2.<init>(r0)     // Catch:{ Exception -> 0x00db }
            int r0 = r2.getAvailableBlocks()     // Catch:{ Exception -> 0x00db }
            long r6 = (long) r0     // Catch:{ Exception -> 0x00db }
            int r0 = r2.getBlockSize()     // Catch:{ Exception -> 0x00db }
            long r8 = (long) r0     // Catch:{ Exception -> 0x00db }
            long r6 = r6 * r8
            availableExternalStorageGB = r6     // Catch:{ Exception -> 0x00db }
        L_0x00d1:
            long r6 = availableExternalStorageGB     // Catch:{ Exception -> 0x00db }
            double r6 = (double) r6     // Catch:{ Exception -> 0x00db }
            double r6 = r6 / r4
            long r4 = java.lang.Math.round(r6)     // Catch:{ Exception -> 0x00db }
            availableExternalStorageGB = r4     // Catch:{ Exception -> 0x00db }
        L_0x00db:
            java.lang.String r0 = r12.getPackageName()
            r2 = -1
            android.content.pm.PackageManager r4 = r12.getPackageManager()     // Catch:{ NameNotFoundException -> 0x00f1 }
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r0, r3)     // Catch:{ NameNotFoundException -> 0x00f1 }
            if (r4 != 0) goto L_0x00eb
            return
        L_0x00eb:
            int r2 = r4.versionCode     // Catch:{ NameNotFoundException -> 0x00f1 }
            java.lang.String r4 = r4.versionName     // Catch:{ NameNotFoundException -> 0x00f1 }
            versionName = r4     // Catch:{ NameNotFoundException -> 0x00f1 }
        L_0x00f1:
            r1.put(r0)
            r1.put(r2)
            java.lang.String r0 = versionName
            r1.put(r0)
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            r1.put(r0)
            java.lang.String r0 = android.os.Build.MODEL
            r1.put(r0)
            android.content.res.Resources r0 = r12.getResources()     // Catch:{ Exception -> 0x0111 }
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch:{ Exception -> 0x0111 }
            java.util.Locale r0 = r0.locale     // Catch:{ Exception -> 0x0111 }
            goto L_0x0115
        L_0x0111:
            java.util.Locale r0 = java.util.Locale.getDefault()
        L_0x0115:
            locale = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Locale r2 = locale
            r4 = 0
            if (r2 == 0) goto L_0x0126
            java.lang.String r2 = r2.getLanguage()
            goto L_0x0127
        L_0x0126:
            r2 = r4
        L_0x0127:
            java.lang.String r5 = ""
            if (r2 != 0) goto L_0x012c
            r2 = r5
        L_0x012c:
            r0.append(r2)
            r2 = 95
            r0.append(r2)
            java.util.Locale r2 = locale
            if (r2 == 0) goto L_0x013d
            java.lang.String r2 = r2.getCountry()
            goto L_0x013e
        L_0x013d:
            r2 = r4
        L_0x013e:
            if (r2 != 0) goto L_0x0141
            goto L_0x0142
        L_0x0141:
            r5 = r2
        L_0x0142:
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1.put(r0)
            java.lang.String r0 = deviceTimezoneAbbreviation
            r1.put(r0)
            java.lang.String r0 = carrierName
            r1.put(r0)
            r5 = 0
            java.lang.String r0 = "display"
            java.lang.Object r12 = r12.getSystemService(r0)     // Catch:{ Exception -> 0x0180 }
            boolean r0 = r12 instanceof android.hardware.display.DisplayManager     // Catch:{ Exception -> 0x0180 }
            if (r0 == 0) goto L_0x0165
            android.hardware.display.DisplayManager r12 = (android.hardware.display.DisplayManager) r12     // Catch:{ Exception -> 0x0180 }
            goto L_0x0166
        L_0x0165:
            r12 = r4
        L_0x0166:
            if (r12 == 0) goto L_0x016c
            android.view.Display r4 = r12.getDisplay(r3)     // Catch:{ Exception -> 0x0180 }
        L_0x016c:
            if (r4 == 0) goto L_0x0180
            android.util.DisplayMetrics r12 = new android.util.DisplayMetrics     // Catch:{ Exception -> 0x0180 }
            r12.<init>()     // Catch:{ Exception -> 0x0180 }
            r4.getMetrics(r12)     // Catch:{ Exception -> 0x0180 }
            int r0 = r12.widthPixels     // Catch:{ Exception -> 0x0180 }
            int r3 = r12.heightPixels     // Catch:{ Exception -> 0x017d }
            float r12 = r12.density     // Catch:{ Exception -> 0x017d }
            double r5 = (double) r12
        L_0x017d:
            r12 = r3
            r3 = r0
            goto L_0x0181
        L_0x0180:
            r12 = r3
        L_0x0181:
            r1.put(r3)
            r1.put(r12)
            java.text.DecimalFormat r12 = new java.text.DecimalFormat
            java.lang.String r0 = "#.##"
            r12.<init>(r0)
            java.lang.String r12 = r12.format(r5)
            r1.put(r12)
            com.facebook.internal.Utility r12 = INSTANCE
            r12.getClass()
            int r12 = numCPUCores
            if (r12 <= 0) goto L_0x019f
            goto L_0x01ca
        L_0x019f:
            java.io.File r12 = new java.io.File     // Catch:{ Exception -> 0x01b5 }
            java.lang.String r0 = "/sys/devices/system/cpu/"
            r12.<init>(r0)     // Catch:{ Exception -> 0x01b5 }
            com.facebook.internal.SJowARcXwM r0 = new com.facebook.internal.SJowARcXwM     // Catch:{ Exception -> 0x01b5 }
            r2 = 2
            r0.<init>(r2)     // Catch:{ Exception -> 0x01b5 }
            java.io.File[] r12 = r12.listFiles(r0)     // Catch:{ Exception -> 0x01b5 }
            if (r12 == 0) goto L_0x01b5
            int r12 = r12.length     // Catch:{ Exception -> 0x01b5 }
            numCPUCores = r12     // Catch:{ Exception -> 0x01b5 }
        L_0x01b5:
            int r12 = numCPUCores
            if (r12 > 0) goto L_0x01c8
            java.lang.Runtime r12 = java.lang.Runtime.getRuntime()
            int r12 = r12.availableProcessors()
            r0 = 1
            int r12 = java.lang.Math.max(r12, r0)
            numCPUCores = r12
        L_0x01c8:
            int r12 = numCPUCores
        L_0x01ca:
            r1.put(r12)
            long r2 = totalExternalStorageGB
            r1.put(r2)
            long r2 = availableExternalStorageGB
            r1.put(r2)
            java.lang.String r12 = deviceTimeZoneName
            r1.put(r12)
            java.lang.String r12 = "extinfo"
            java.lang.String r0 = r1.toString()
            r11.put(r12, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.Utility.setAppEventExtendedDeviceInfoParameters(org.json.JSONObject, android.content.Context):void");
    }

    @Nullable
    public static final String sha1hash(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        INSTANCE.getClass();
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        return eyd3OXAZgV(HASH_ALGORITHM_SHA1, bytes);
    }

    @Nullable
    public static final String sha256hash(@Nullable String str) {
        if (str == null) {
            return null;
        }
        INSTANCE.getClass();
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        return eyd3OXAZgV(HASH_ALGORITHM_SHA256, bytes);
    }

    public static final boolean stringsEqualOrEmpty(@Nullable String str, @Nullable String str2) {
        boolean z = str == null || str.length() == 0;
        boolean z2 = str2 == null || str2.length() == 0;
        if (z && z2) {
            return true;
        }
        if (z || z2) {
            return false;
        }
        return C8255OooO0o0.OooO0o(str, str2);
    }

    @Nullable
    public static final JSONArray tryGetJSONArrayFromResponse(@Nullable JSONObject jSONObject, @Nullable String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    @Nullable
    public static final JSONObject tryGetJSONObjectFromResponse(@Nullable JSONObject jSONObject, @Nullable String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    public static final void writeNonnullStringMapToParcel(@NotNull Parcel parcel, @Nullable Map<String, String> map) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeString((String) next.getKey());
            parcel.writeString((String) next.getValue());
        }
    }

    public static final void writeStringMapToParcel(@NotNull Parcel parcel, @Nullable Map<String, String> map) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeString((String) next.getKey());
            parcel.writeString((String) next.getValue());
        }
    }

    public final long getAvailableExternalStorageGB() {
        return availableExternalStorageGB;
    }

    @NotNull
    public final String getCarrierName() {
        return carrierName;
    }

    @NotNull
    public final String getDeviceTimeZoneName() {
        return deviceTimeZoneName;
    }

    @Nullable
    public final Locale getLocale() {
        return locale;
    }

    @Nullable
    public final String getVersionName() {
        return versionName;
    }

    public final void setAvailableExternalStorageGB(long j) {
        availableExternalStorageGB = j;
    }

    public final void setCarrierName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        carrierName = str;
    }

    public final void setDeviceTimeZoneName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        deviceTimeZoneName = str;
    }

    public final void setLocale(@Nullable Locale locale2) {
        locale = locale2;
    }

    public final void setVersionName(@Nullable String str) {
        versionName = str;
    }

    @Nullable
    public static final Method getMethodQuietly(@NotNull String str, @NotNull String str2, @NotNull Class<?>... clsArr) {
        C8255OooO0o0.OooOOO0(str, "className");
        C8255OooO0o0.OooOOO0(str2, "methodName");
        C8255OooO0o0.OooOOO0(clsArr, "parameterTypes");
        try {
            return getMethodQuietly(Class.forName(str), str2, (Class<?>[]) (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final boolean isNullOrEmpty(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    public static final void logd(@Nullable String str, @Nullable String str2) {
        if (FacebookSdk.isDebugEnabled() && str != null && str2 != null) {
            Log.d(str, str2);
        }
    }

    @Nullable
    public static final String sha1hash(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "bytes");
        INSTANCE.getClass();
        return eyd3OXAZgV(HASH_ALGORITHM_SHA1, bArr);
    }

    @Nullable
    public static final String sha256hash(@Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        INSTANCE.getClass();
        return eyd3OXAZgV(HASH_ALGORITHM_SHA256, bArr);
    }

    public static final void logd(@Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        if (FacebookSdk.isDebugEnabled() && !isNullOrEmpty(str)) {
            Log.d(str, str2, th);
        }
    }
}
