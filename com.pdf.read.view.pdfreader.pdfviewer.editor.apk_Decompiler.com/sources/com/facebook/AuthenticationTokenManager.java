package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.Utility;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AuthenticationTokenManager {
    @NotNull
    public static final String ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED = "com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String EXTRA_NEW_AUTHENTICATION_TOKEN = "com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN";
    @NotNull
    public static final String EXTRA_OLD_AUTHENTICATION_TOKEN = "com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN";
    @NotNull
    public static final String SHARED_PREFERENCES_NAME = "com.facebook.AuthenticationTokenManager.SharedPreferences";
    @NotNull
    public static final String TAG = "AuthenticationTokenManager";
    /* access modifiers changed from: private */
    @Nullable
    public static AuthenticationTokenManager instanceField;
    @NotNull
    private final AuthenticationTokenCache authenticationTokenCache;
    @Nullable
    private AuthenticationToken currentAuthenticationTokenField;
    @NotNull
    private final LocalBroadcastManager localBroadcastManager;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final AuthenticationTokenManager getInstance() {
            AuthenticationTokenManager access$getInstanceField$cp;
            AuthenticationTokenManager access$getInstanceField$cp2 = AuthenticationTokenManager.instanceField;
            if (access$getInstanceField$cp2 != null) {
                return access$getInstanceField$cp2;
            }
            synchronized (this) {
                access$getInstanceField$cp = AuthenticationTokenManager.instanceField;
                if (access$getInstanceField$cp == null) {
                    LocalBroadcastManager instance = LocalBroadcastManager.getInstance(FacebookSdk.getApplicationContext());
                    C8255OooO0o0.OooOO0o(instance, "getInstance(applicationContext)");
                    AuthenticationTokenManager authenticationTokenManager = new AuthenticationTokenManager(instance, new AuthenticationTokenCache());
                    AuthenticationTokenManager.instanceField = authenticationTokenManager;
                    access$getInstanceField$cp = authenticationTokenManager;
                }
            }
            return access$getInstanceField$cp;
        }
    }

    public static final class CurrentAuthenticationTokenChangedBroadcastReceiver extends BroadcastReceiver {
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        }
    }

    public AuthenticationTokenManager(@NotNull LocalBroadcastManager localBroadcastManager2, @NotNull AuthenticationTokenCache authenticationTokenCache2) {
        C8255OooO0o0.OooOOO0(localBroadcastManager2, "localBroadcastManager");
        C8255OooO0o0.OooOOO0(authenticationTokenCache2, "authenticationTokenCache");
        this.localBroadcastManager = localBroadcastManager2;
        this.authenticationTokenCache = authenticationTokenCache2;
    }

    @NotNull
    public static final AuthenticationTokenManager getInstance() {
        return Companion.getInstance();
    }

    public final void HISPj7KHQ7(AuthenticationToken authenticationToken, AuthenticationToken authenticationToken2) {
        Intent intent = new Intent(FacebookSdk.getApplicationContext(), CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction(ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED);
        intent.putExtra(EXTRA_OLD_AUTHENTICATION_TOKEN, authenticationToken);
        intent.putExtra(EXTRA_NEW_AUTHENTICATION_TOKEN, authenticationToken2);
        this.localBroadcastManager.sendBroadcast(intent);
    }

    public final void Wja3o2vx62(AuthenticationToken authenticationToken, boolean z) {
        AuthenticationToken currentAuthenticationToken = getCurrentAuthenticationToken();
        this.currentAuthenticationTokenField = authenticationToken;
        if (z) {
            if (authenticationToken != null) {
                this.authenticationTokenCache.save(authenticationToken);
            } else {
                this.authenticationTokenCache.clear();
                Utility.clearFacebookCookies(FacebookSdk.getApplicationContext());
            }
        }
        if (!Utility.areObjectsEqual(currentAuthenticationToken, authenticationToken)) {
            HISPj7KHQ7(currentAuthenticationToken, authenticationToken);
        }
    }

    public final void currentAuthenticationTokenChanged() {
        HISPj7KHQ7(getCurrentAuthenticationToken(), getCurrentAuthenticationToken());
    }

    @Nullable
    public final AuthenticationToken getCurrentAuthenticationToken() {
        return this.currentAuthenticationTokenField;
    }

    public final boolean loadCurrentAuthenticationToken() {
        AuthenticationToken load = this.authenticationTokenCache.load();
        if (load == null) {
            return false;
        }
        Wja3o2vx62(load, false);
        return true;
    }

    public final void setCurrentAuthenticationToken(@Nullable AuthenticationToken authenticationToken) {
        Wja3o2vx62(authenticationToken, true);
    }
}
