package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.FacebookSdkNotInitializedException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Validate {
    @NotNull
    private static final String CONTENT_PROVIDER_BASE = "com.facebook.app.FacebookContentProvider";
    @NotNull
    private static final String CONTENT_PROVIDER_NOT_FOUND_REASON = "A ContentProvider for this app was not set up in the AndroidManifest.xml, please add %s as a provider to your AndroidManifest.xml file. See https://developers.facebook.com/docs/sharing/android for more info.";
    @NotNull
    public static final String CUSTOM_TAB_REDIRECT_URI_PREFIX = "fbconnect://cct.";
    @NotNull
    private static final String FACEBOOK_ACTIVITY_NOT_FOUND_REASON = "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.";
    @NotNull
    public static final Validate INSTANCE = new Object();
    @NotNull
    private static final String NO_INTERNET_PERMISSION_REASON = "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.";
    private static final String TAG = "com.facebook.internal.Validate";

    public static final void containsNoNullOrEmpty(@NotNull Collection<String> collection, @NotNull String str) {
        C8255OooO0o0.OooOOO0(collection, "container");
        C8255OooO0o0.OooOOO0(str, "name");
        for (String next : collection) {
            if (next == null) {
                throw new NullPointerException(OooOOO0.OooO00o("Container '", str, "' cannot contain null values"));
            } else if (next.length() <= 0) {
                throw new IllegalArgumentException(OooOOO0.OooO00o("Container '", str, "' cannot contain empty values").toString());
            }
        }
    }

    public static final <T> void containsNoNulls(@NotNull Collection<? extends T> collection, @NotNull String str) {
        C8255OooO0o0.OooOOO0(collection, "container");
        C8255OooO0o0.OooOOO0(str, "name");
        for (Object obj : collection) {
            if (obj == null) {
                throw new NullPointerException(OooOOO0.OooO00o("Container '", str, "' cannot contain null values"));
            }
        }
    }

    @NotNull
    public static final String hasAppID() {
        String applicationId = FacebookSdk.getApplicationId();
        if (applicationId != null) {
            return applicationId;
        }
        throw new IllegalStateException("No App ID found, please set the App ID.".toString());
    }

    public static final boolean hasBluetoothPermission(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return hasPermission(context, "android.permission.BLUETOOTH") && hasPermission(context, "android.permission.BLUETOOTH_ADMIN");
    }

    public static final boolean hasChangeWifiStatePermission(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return hasPermission(context, "android.permission.CHANGE_WIFI_STATE");
    }

    @NotNull
    public static final String hasClientToken() {
        String clientToken = FacebookSdk.getClientToken();
        if (clientToken != null) {
            return clientToken;
        }
        throw new IllegalStateException("No Client Token found, please set the Client Token. Please follow https://developers.facebook.com/docs/android/getting-started/#client-access-token to get the token and fill it in AndroidManifest.xml".toString());
    }

    public static final void hasContentProvider(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        String hasAppID = hasAppID();
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            String OooO0o = C0810OooO0o.OooO0o(CONTENT_PROVIDER_BASE, hasAppID);
            if (packageManager.resolveContentProvider(OooO0o, 0) == null) {
                throw new IllegalStateException(String.format(CONTENT_PROVIDER_NOT_FOUND_REASON, Arrays.copyOf(new Object[]{OooO0o}, 1)).toString());
            }
        }
    }

    public static final boolean hasCustomTabRedirectActivity(@NotNull Context context, @NotNull String str) {
        List<ResolveInfo> list;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "redirectURI");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(str));
            list = packageManager.queryIntentActivities(intent, 64);
        } else {
            list = null;
        }
        if (list == null) {
            return false;
        }
        boolean z = false;
        for (ResolveInfo resolveInfo : list) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!C8255OooO0o0.OooO0o(activityInfo.name, "com.facebook.CustomTabActivity") || !C8255OooO0o0.OooO0o(activityInfo.packageName, context.getPackageName())) {
                return false;
            }
            z = true;
        }
        return z;
    }

    public static final void hasFacebookActivity(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        hasFacebookActivity(context, true);
    }

    public static final void hasInternetPermissions(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        hasInternetPermissions(context, true);
    }

    public static final boolean hasLocationPermission(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return hasPermission(context, "android.permission.ACCESS_COARSE_LOCATION") || hasPermission(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static final boolean hasPermission(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "permission");
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public static final boolean hasWiFiPermission(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return hasPermission(context, "android.permission.ACCESS_WIFI_STATE");
    }

    public static final <T> void notEmpty(@NotNull Collection<? extends T> collection, @NotNull String str) {
        C8255OooO0o0.OooOOO0(collection, "container");
        C8255OooO0o0.OooOOO0(str, "name");
        if (!(!collection.isEmpty())) {
            throw new IllegalArgumentException(OooOOO0.OooO00o("Container '", str, "' cannot be empty").toString());
        }
    }

    public static final <T> void notEmptyAndContainsNoNulls(@NotNull Collection<? extends T> collection, @NotNull String str) {
        C8255OooO0o0.OooOOO0(collection, "container");
        C8255OooO0o0.OooOOO0(str, "name");
        containsNoNulls(collection, str);
        notEmpty(collection, str);
    }

    public static final void notNull(@Nullable Object obj, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        if (obj == null) {
            throw new NullPointerException(OooOOO0.OooO00o("Argument '", str, "' cannot be null"));
        }
    }

    @NotNull
    public static final String notNullOrEmpty(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "name");
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Argument '", str2, "' cannot be null or empty").toString());
    }

    public static final void oneOf(@Nullable Object obj, @NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(objArr, "values");
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            if (!C8255OooO0o0.OooO0o(objArr[i], obj)) {
                i++;
            } else {
                return;
            }
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Argument '", str, "' was not one of the allowed values"));
    }

    public static final void runningOnUiThread() {
        if (!C8255OooO0o0.OooO0o(Looper.getMainLooper(), Looper.myLooper())) {
            throw new FacebookException("This method should be called from the UI thread");
        }
    }

    public static final void sdkInitialized() {
        if (!FacebookSdk.isInitialized()) {
            throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void hasFacebookActivity(@org.jetbrains.annotations.NotNull android.content.Context r4, boolean r5) {
        /*
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            r1 = 1
            if (r0 == 0) goto L_0x0018
            android.content.ComponentName r2 = new android.content.ComponentName
            java.lang.String r3 = "com.facebook.FacebookActivity"
            r2.<init>(r4, r3)
            android.content.pm.ActivityInfo r4 = r0.getActivityInfo(r2, r1)     // Catch:{ NameNotFoundException -> 0x0018 }
            goto L_0x0019
        L_0x0018:
            r4 = 0
        L_0x0019:
            if (r4 != 0) goto L_0x0031
            r4 = r5 ^ 1
            java.lang.String r5 = "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info."
            if (r4 == 0) goto L_0x0027
            java.lang.String r4 = TAG
            android.util.Log.w(r4, r5)
            goto L_0x0031
        L_0x0027:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.Validate.hasFacebookActivity(android.content.Context, boolean):void");
    }

    public static final void hasInternetPermissions(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (context.checkCallingOrSelfPermission("android.permission.INTERNET") != -1) {
            return;
        }
        if (!z) {
            Log.w(TAG, NO_INTERNET_PERMISSION_REASON);
            return;
        }
        throw new IllegalStateException(NO_INTERNET_PERMISSION_REASON.toString());
    }

    public static final void notEmpty(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "arg");
        C8255OooO0o0.OooOOO0(str2, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException(OooOOO0.OooO00o("Argument '", str2, "' cannot be empty").toString());
        }
    }
}
