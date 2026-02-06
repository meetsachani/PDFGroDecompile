package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.internal.Utility;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AccessTokenManager {
    @NotNull
    public static final String ACTION_CURRENT_ACCESS_TOKEN_CHANGED = "com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String EXTRA_NEW_ACCESS_TOKEN = "com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN";
    @NotNull
    public static final String EXTRA_OLD_ACCESS_TOKEN = "com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN";
    @NotNull
    private static final String ME_PERMISSIONS_GRAPH_PATH = "me/permissions";
    @NotNull
    public static final String SHARED_PREFERENCES_NAME = "com.facebook.AccessTokenManager.SharedPreferences";
    @NotNull
    public static final String TAG = "AccessTokenManager";
    private static final int TOKEN_EXTEND_RETRY_SECONDS = 3600;
    private static final int TOKEN_EXTEND_THRESHOLD_SECONDS = 86400;
    /* access modifiers changed from: private */
    @Nullable
    public static AccessTokenManager instanceField;
    @NotNull
    private final AccessTokenCache accessTokenCache;
    @Nullable
    private AccessToken currentAccessTokenField;
    @NotNull
    private Date lastAttemptedTokenExtendDate = new Date(0);
    @NotNull
    private final LocalBroadcastManager localBroadcastManager;
    @NotNull
    private final AtomicBoolean tokenRefreshInProgress = new AtomicBoolean(false);

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final GraphRequest access$createExtendAccessTokenRequest(Companion companion, AccessToken accessToken, GraphRequest.Callback callback) {
            companion.getClass();
            String graphDomain = accessToken.getGraphDomain();
            if (graphDomain == null) {
                graphDomain = AccessToken.DEFAULT_GRAPH_DOMAIN;
            }
            RefreshTokenInfo instagramRefreshTokenInfo = graphDomain.equals(FacebookSdk.INSTAGRAM) ? new InstagramRefreshTokenInfo() : new FacebookRefreshTokenInfo();
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", instagramRefreshTokenInfo.getGrantType());
            bundle.putString("client_id", accessToken.getApplicationId());
            bundle.putString(GraphRequest.FIELDS_PARAM, "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest(accessToken, instagramRefreshTokenInfo.getGraphPath(), callback);
            newGraphPathRequest.setParameters(bundle);
            newGraphPathRequest.setHttpMethod(HttpMethod.GET);
            return newGraphPathRequest;
        }

        public static final GraphRequest access$createGrantedPermissionsRequest(Companion companion, AccessToken accessToken, GraphRequest.Callback callback) {
            companion.getClass();
            Bundle bundle = new Bundle();
            bundle.putString(GraphRequest.FIELDS_PARAM, "permission,status");
            GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest(accessToken, AccessTokenManager.ME_PERMISSIONS_GRAPH_PATH, callback);
            newGraphPathRequest.setParameters(bundle);
            newGraphPathRequest.setHttpMethod(HttpMethod.GET);
            return newGraphPathRequest;
        }

        @NotNull
        public final AccessTokenManager getInstance() {
            AccessTokenManager access$getInstanceField$cp;
            AccessTokenManager access$getInstanceField$cp2 = AccessTokenManager.instanceField;
            if (access$getInstanceField$cp2 != null) {
                return access$getInstanceField$cp2;
            }
            synchronized (this) {
                access$getInstanceField$cp = AccessTokenManager.instanceField;
                if (access$getInstanceField$cp == null) {
                    LocalBroadcastManager instance = LocalBroadcastManager.getInstance(FacebookSdk.getApplicationContext());
                    C8255OooO0o0.OooOO0o(instance, "getInstance(applicationContext)");
                    AccessTokenManager accessTokenManager = new AccessTokenManager(instance, new AccessTokenCache());
                    AccessTokenManager.instanceField = accessTokenManager;
                    access$getInstanceField$cp = accessTokenManager;
                }
            }
            return access$getInstanceField$cp;
        }
    }

    public static final class FacebookRefreshTokenInfo implements RefreshTokenInfo {
        @NotNull
        private final String grantType = "fb_extend_sso_token";
        @NotNull
        private final String graphPath = "oauth/access_token";

        @NotNull
        public String getGrantType() {
            return this.grantType;
        }

        @NotNull
        public String getGraphPath() {
            return this.graphPath;
        }
    }

    public static final class InstagramRefreshTokenInfo implements RefreshTokenInfo {
        @NotNull
        private final String grantType = "ig_refresh_token";
        @NotNull
        private final String graphPath = "refresh_access_token";

        @NotNull
        public String getGrantType() {
            return this.grantType;
        }

        @NotNull
        public String getGraphPath() {
            return this.graphPath;
        }
    }

    public interface RefreshTokenInfo {
        @NotNull
        String getGrantType();

        @NotNull
        String getGraphPath();
    }

    public AccessTokenManager(@NotNull LocalBroadcastManager localBroadcastManager2, @NotNull AccessTokenCache accessTokenCache2) {
        C8255OooO0o0.OooOOO0(localBroadcastManager2, "localBroadcastManager");
        C8255OooO0o0.OooOOO0(accessTokenCache2, "accessTokenCache");
        this.localBroadcastManager = localBroadcastManager2;
        this.accessTokenCache = accessTokenCache2;
    }

    public static void HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, AccessToken accessToken, AccessToken.AccessTokenRefreshCallback accessTokenRefreshCallback, AtomicBoolean atomicBoolean, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, AccessTokenManager accessTokenManager, GraphRequestBatch graphRequestBatch) {
        AccessToken.AccessTokenRefreshCallback accessTokenRefreshCallback2 = accessTokenRefreshCallback;
        AccessTokenManager accessTokenManager2 = accessTokenManager;
        C8255OooO0o0.OooOOO0(accessTokenManager2, "this$0");
        C8255OooO0o0.OooOOO0(graphRequestBatch, "it");
        String HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
        int eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV();
        Long Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
        String BsUTWEAMAI = bsUTWEAMAI.BsUTWEAMAI();
        AccessToken accessToken2 = null;
        try {
            Companion companion = Companion;
            if (companion.getInstance().getCurrentAccessToken() != null) {
                AccessToken currentAccessToken = companion.getInstance().getCurrentAccessToken();
                if ((currentAccessToken != null ? currentAccessToken.getUserId() : null) == accessToken.getUserId()) {
                    if (!atomicBoolean.get() && HISPj7KHQ7 == null && eyd3OXAZgV == 0) {
                        if (accessTokenRefreshCallback2 != null) {
                            accessTokenRefreshCallback2.OnTokenRefreshFailed(new FacebookException("Failed to refresh access token"));
                        }
                        accessTokenManager2.tokenRefreshInProgress.set(false);
                    }
                    Date expires = accessToken.getExpires();
                    if (bsUTWEAMAI.eyd3OXAZgV() != 0) {
                        expires = new Date(((long) bsUTWEAMAI.eyd3OXAZgV()) * 1000);
                    } else if (bsUTWEAMAI.DxDJysLV5r() != 0) {
                        expires = new Date((((long) bsUTWEAMAI.DxDJysLV5r()) * 1000) + new Date().getTime());
                    }
                    Date date = expires;
                    if (HISPj7KHQ7 == null) {
                        HISPj7KHQ7 = accessToken.getToken();
                    }
                    String str = HISPj7KHQ7;
                    String applicationId = accessToken.getApplicationId();
                    String userId = accessToken.getUserId();
                    Collection permissions = atomicBoolean.get() ? hashSet : accessToken.getPermissions();
                    Collection declinedPermissions = atomicBoolean.get() ? hashSet2 : accessToken.getDeclinedPermissions();
                    Collection expiredPermissions = atomicBoolean.get() ? hashSet3 : accessToken.getExpiredPermissions();
                    AccessTokenSource source = accessToken.getSource();
                    Date date2 = new Date();
                    Date date3 = Wja3o2vx62 != null ? new Date(Wja3o2vx62.longValue() * 1000) : accessToken.getDataAccessExpirationTime();
                    if (BsUTWEAMAI == null) {
                        BsUTWEAMAI = accessToken.getGraphDomain();
                    }
                    AccessToken accessToken3 = new AccessToken(str, applicationId, userId, permissions, declinedPermissions, expiredPermissions, source, date, date2, date3, BsUTWEAMAI);
                    try {
                        companion.getInstance().setCurrentAccessToken(accessToken3);
                        accessTokenManager2.tokenRefreshInProgress.set(false);
                        if (accessTokenRefreshCallback2 != null) {
                            accessTokenRefreshCallback2.OnTokenRefreshed(accessToken3);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        accessToken2 = accessToken3;
                        accessTokenManager2.tokenRefreshInProgress.set(false);
                        if (!(accessTokenRefreshCallback2 == null || accessToken2 == null)) {
                            accessTokenRefreshCallback2.OnTokenRefreshed(accessToken2);
                        }
                        throw th;
                    }
                }
            }
            if (accessTokenRefreshCallback2 != null) {
                accessTokenRefreshCallback2.OnTokenRefreshFailed(new FacebookException("No current access token to refresh"));
            }
            accessTokenManager2.tokenRefreshInProgress.set(false);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @NotNull
    public static final AccessTokenManager getInstance() {
        return Companion.getInstance();
    }

    public final void DxDJysLV5r(AccessToken accessToken, boolean z) {
        AccessToken accessToken2 = this.currentAccessTokenField;
        this.currentAccessTokenField = accessToken;
        this.tokenRefreshInProgress.set(false);
        this.lastAttemptedTokenExtendDate = new Date(0);
        if (z) {
            if (accessToken != null) {
                this.accessTokenCache.save(accessToken);
            } else {
                this.accessTokenCache.clear();
                Utility.clearFacebookCookies(FacebookSdk.getApplicationContext());
            }
        }
        if (!Utility.areObjectsEqual(accessToken2, accessToken)) {
            eyd3OXAZgV(accessToken2, accessToken);
            Context applicationContext = FacebookSdk.getApplicationContext();
            AccessToken.Companion companion = AccessToken.Companion;
            AccessToken currentAccessToken = companion.getCurrentAccessToken();
            AlarmManager alarmManager = (AlarmManager) applicationContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (companion.isCurrentAccessTokenActive()) {
                if ((currentAccessToken != null ? currentAccessToken.getExpires() : null) != null && alarmManager != null) {
                    Intent intent = new Intent(applicationContext, CurrentAccessTokenExpirationBroadcastReceiver.class);
                    intent.setAction(ACTION_CURRENT_ACCESS_TOKEN_CHANGED);
                    try {
                        alarmManager.set(1, currentAccessToken.getExpires().getTime(), PendingIntent.getBroadcast(applicationContext, 0, intent, 67108864));
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [com.facebook.BsUTWEAMAI, java.lang.Object] */
    public final void Wja3o2vx62(AccessToken.AccessTokenRefreshCallback accessTokenRefreshCallback) {
        AccessToken.AccessTokenRefreshCallback accessTokenRefreshCallback2 = accessTokenRefreshCallback;
        AccessToken currentAccessToken = getCurrentAccessToken();
        if (currentAccessToken == null) {
            if (accessTokenRefreshCallback2 != null) {
                accessTokenRefreshCallback2.OnTokenRefreshFailed(new FacebookException("No current access token to refresh"));
            }
        } else if (this.tokenRefreshInProgress.compareAndSet(false, true)) {
            this.lastAttemptedTokenExtendDate = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ? obj = new Object();
            Companion companion = Companion;
            Wja3o2vx62 wja3o2vx62 = r10;
            Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(atomicBoolean, hashSet, hashSet2, hashSet3, 0);
            GraphRequestBatch graphRequestBatch = new GraphRequestBatch(Companion.access$createGrantedPermissionsRequest(companion, currentAccessToken, wja3o2vx62), Companion.access$createExtendAccessTokenRequest(companion, currentAccessToken, new eyd3OXAZgV(obj, 0)));
            graphRequestBatch.addCallback(new DxDJysLV5r(obj, currentAccessToken, accessTokenRefreshCallback, atomicBoolean, hashSet, hashSet2, hashSet3, this));
            graphRequestBatch.executeAsync();
        } else if (accessTokenRefreshCallback2 != null) {
            accessTokenRefreshCallback2.OnTokenRefreshFailed(new FacebookException("Refresh already in progress"));
        }
    }

    public final void currentAccessTokenChanged() {
        eyd3OXAZgV(getCurrentAccessToken(), getCurrentAccessToken());
    }

    public final void extendAccessTokenIfNeeded() {
        AccessToken currentAccessToken = getCurrentAccessToken();
        if (currentAccessToken != null) {
            long Wja3o2vx62 = OooOOO0.Wja3o2vx62();
            if (currentAccessToken.getSource().canExtendToken() && Wja3o2vx62 - this.lastAttemptedTokenExtendDate.getTime() > 3600000 && Wja3o2vx62 - currentAccessToken.getLastRefresh().getTime() > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                refreshCurrentAccessToken((AccessToken.AccessTokenRefreshCallback) null);
            }
        }
    }

    public final void eyd3OXAZgV(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(FacebookSdk.getApplicationContext(), CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction(ACTION_CURRENT_ACCESS_TOKEN_CHANGED);
        intent.putExtra(EXTRA_OLD_ACCESS_TOKEN, accessToken);
        intent.putExtra(EXTRA_NEW_ACCESS_TOKEN, accessToken2);
        this.localBroadcastManager.sendBroadcast(intent);
    }

    @Nullable
    public final AccessToken getCurrentAccessToken() {
        return this.currentAccessTokenField;
    }

    public final boolean loadCurrentAccessToken() {
        AccessToken load = this.accessTokenCache.load();
        if (load == null) {
            return false;
        }
        DxDJysLV5r(load, false);
        return true;
    }

    public final void refreshCurrentAccessToken(@Nullable AccessToken.AccessTokenRefreshCallback accessTokenRefreshCallback) {
        if (C8255OooO0o0.OooO0o(Looper.getMainLooper(), Looper.myLooper())) {
            Wja3o2vx62(accessTokenRefreshCallback);
        } else {
            new Handler(Looper.getMainLooper()).post(new HISPj7KHQ7(0, this, accessTokenRefreshCallback));
        }
    }

    public final void setCurrentAccessToken(@Nullable AccessToken accessToken) {
        DxDJysLV5r(accessToken, true);
    }
}
