package com.facebook.applinks;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.bolts.AppLink;
import com.facebook.bolts.AppLinkResolver;
import com.facebook.bolts.Task;
import com.facebook.bolts.TaskCompletionSource;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class FacebookAppLinkResolver implements AppLinkResolver {
    private static final String APP_LINK_ANDROID_TARGET_KEY = "android";
    private static final String APP_LINK_KEY = "app_links";
    private static final String APP_LINK_TARGET_APP_NAME_KEY = "app_name";
    private static final String APP_LINK_TARGET_CLASS_KEY = "class";
    private static final String APP_LINK_TARGET_PACKAGE_KEY = "package";
    private static final String APP_LINK_TARGET_SHOULD_FALLBACK_KEY = "should_fallback";
    private static final String APP_LINK_TARGET_URL_KEY = "url";
    private static final String APP_LINK_WEB_TARGET_KEY = "web";
    private final HashMap<Uri, AppLink> cachedAppLinks = new HashMap<>();

    public static String DxDJysLV5r(JSONObject jSONObject, String str) {
        Class<FacebookAppLinkResolver> cls = FacebookAppLinkResolver.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static AppLink.Target HISPj7KHQ7(JSONObject jSONObject) {
        Class<FacebookAppLinkResolver> cls = FacebookAppLinkResolver.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            if (CrashShieldHandler.isObjectCrashing(cls)) {
                return null;
            }
            String DxDJysLV5r = DxDJysLV5r(jSONObject, APP_LINK_TARGET_PACKAGE_KEY);
            if (DxDJysLV5r == null) {
                return null;
            }
            String DxDJysLV5r2 = DxDJysLV5r(jSONObject, APP_LINK_TARGET_CLASS_KEY);
            String DxDJysLV5r3 = DxDJysLV5r(jSONObject, "app_name");
            String DxDJysLV5r4 = DxDJysLV5r(jSONObject, "url");
            return new AppLink.Target(DxDJysLV5r, DxDJysLV5r2, DxDJysLV5r4 != null ? Uri.parse(DxDJysLV5r4) : null, DxDJysLV5r3);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static Uri Wja3o2vx62(Uri uri, JSONObject jSONObject) {
        Class<FacebookAppLinkResolver> cls = FacebookAppLinkResolver.class;
        Uri uri2 = null;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            if (!CrashShieldHandler.isObjectCrashing(cls)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("web");
                boolean z = false;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        z = jSONObject2.getBoolean(APP_LINK_TARGET_SHOULD_FALLBACK_KEY);
                    } catch (JSONException unused) {
                        z = true;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                    }
                }
                if (z) {
                    String DxDJysLV5r = DxDJysLV5r(jSONObject2, "url");
                    if (DxDJysLV5r != null) {
                        uri2 = Uri.parse(DxDJysLV5r);
                    }
                    if (uri2 == null) {
                        return uri;
                    }
                }
            }
        } catch (JSONException unused2) {
            return uri;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, cls);
            return null;
        }
        return uri2;
    }

    public static /* synthetic */ HashMap eyd3OXAZgV(FacebookAppLinkResolver facebookAppLinkResolver) {
        Class<FacebookAppLinkResolver> cls = FacebookAppLinkResolver.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return facebookAppLinkResolver.cachedAppLinks;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public Task<AppLink> getAppLinkFromUrlInBackground(Uri uri) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(uri);
            return getAppLinkFromUrlsInBackground(arrayList).onSuccess(new Wja3o2vx62(uri));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public Task<Map<Uri, AppLink>> getAppLinkFromUrlsInBackground(List<Uri> list) {
        AppLink appLink;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder();
            for (Uri next : list) {
                synchronized (this.cachedAppLinks) {
                    appLink = this.cachedAppLinks.get(next);
                }
                if (appLink != null) {
                    hashMap.put(next, appLink);
                } else {
                    if (!hashSet.isEmpty()) {
                        sb.append(',');
                    }
                    sb.append(next.toString());
                    hashSet.add(next);
                }
            }
            if (hashSet.isEmpty()) {
                return Task.forResult(hashMap);
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            Bundle bundle = new Bundle();
            bundle.putString("ids", sb.toString());
            bundle.putString(GraphRequest.FIELDS_PARAM, APP_LINK_KEY + ".fields(" + "android" + "," + "web" + ")");
            new GraphRequest(AccessToken.getCurrentAccessToken(), "", bundle, (HttpMethod) null, new eyd3OXAZgV(this, taskCompletionSource, hashMap, hashSet)).executeAsync();
            return taskCompletionSource.getTask();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
