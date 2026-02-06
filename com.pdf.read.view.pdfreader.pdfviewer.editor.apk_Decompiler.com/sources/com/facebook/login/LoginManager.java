package com.facebook.login;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookActivity;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphResponse;
import com.facebook.LoginStatusCallback;
import com.facebook.Profile;
import com.facebook.gamingservices.HISPj7KHQ7;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.FragmentWrapper;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Validate;
import com.facebook.login.LoginClient;
import com.ironsource.m5;
import com.ironsource.qt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import oOOO0O0O.Oooo0.OooO00o;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000oOoO.C1649DxDJysLV5r;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LoginManager {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final String EXPRESS_LOGIN_ALLOWED = "express_login_allowed";
    @NotNull
    private static final String MANAGE_PERMISSION_PREFIX = "manage";
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<String> OTHER_PUBLISH_PERMISSIONS;
    @NotNull
    private static final String PREFERENCE_LOGIN_MANAGER = "com.facebook.loginManager";
    @NotNull
    private static final String PUBLISH_PERMISSION_PREFIX = "publish";
    @NotNull
    private static final String TAG;
    /* access modifiers changed from: private */
    public static volatile LoginManager instance;
    @NotNull
    private String authType = ServerProtocol.DIALOG_REREQUEST_AUTH_TYPE;
    @NotNull
    private DefaultAudience defaultAudience = DefaultAudience.FRIENDS;
    private boolean isFamilyLogin;
    @NotNull
    private LoginBehavior loginBehavior = LoginBehavior.NATIVE_WITH_FALLBACK;
    @NotNull
    private LoginTargetApp loginTargetApp = LoginTargetApp.FACEBOOK;
    @Nullable
    private String messengerPageId;
    private boolean resetMessengerState;
    @NotNull
    private final SharedPreferences sharedPreferences;
    private boolean shouldSkipAccountDeduplication;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final Set access$getOtherPublishPermissions(Companion companion) {
            companion.getClass();
            return C8179OooO0oO.o00000O0(new String[]{"ads_management", "create_event", "rsvp_event"});
        }

        public static final void access$handleLoginStatusError(Companion companion, String str, String str2, String str3, LoginLogger loginLogger, LoginStatusCallback loginStatusCallback) {
            companion.getClass();
            FacebookException facebookException = new FacebookException(C0810OooO0o.OooO0oo(str, ": ", str2));
            loginLogger.logLoginStatusError(str3, facebookException);
            loginStatusCallback.onError(facebookException);
        }

        @NotNull
        public final LoginResult computeLoginResult(@NotNull LoginClient.Request request, @NotNull AccessToken accessToken, @Nullable AuthenticationToken authenticationToken) {
            C8255OooO0o0.OooOOO0(request, "request");
            C8255OooO0o0.OooOOO0(accessToken, "newToken");
            Set<String> permissions = request.getPermissions();
            Set o000O000 = OooOO0.o000O000(OooOO0.o00000o0(accessToken.getPermissions()));
            if (request.isRerequest()) {
                o000O000.retainAll(permissions);
            }
            Set o000O0002 = OooOO0.o000O000(OooOO0.o00000o0(permissions));
            o000O0002.removeAll(o000O000);
            return new LoginResult(accessToken, authenticationToken, o000O000, o000O0002);
        }

        @Nullable
        public final Map<String, String> getExtraDataFromIntent(@Nullable Intent intent) {
            if (intent == null) {
                return null;
            }
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra(LoginFragment.RESULT_KEY);
            if (result == null) {
                return null;
            }
            return result.extraData;
        }

        @NotNull
        public LoginManager getInstance() {
            if (LoginManager.instance == null) {
                synchronized (this) {
                    LoginManager.instance = new LoginManager();
                    Unit unit = Unit.INSTANCE;
                }
            }
            LoginManager access$getInstance$cp = LoginManager.instance;
            if (access$getInstance$cp != null) {
                return access$getInstance$cp;
            }
            C8255OooO0o0.Ooooo00(m5.p);
            throw null;
        }

        public final boolean isPublishPermission(@Nullable String str) {
            if (str != null) {
                return C8337OooOOo0.o0ooOOo(str, LoginManager.PUBLISH_PERMISSION_PREFIX, false) || C8337OooOOo0.o0ooOOo(str, LoginManager.MANAGE_PERMISSION_PREFIX, false) || LoginManager.OTHER_PUBLISH_PERMISSIONS.contains(str);
            }
            return false;
        }
    }

    public final class FacebookLoginActivityResultContract extends C0613Wja3o2vx62 {
        @Nullable
        private CallbackManager callbackManager;
        @Nullable
        private String loggerID;

        public FacebookLoginActivityResultContract(@Nullable CallbackManager callbackManager2, @Nullable String str) {
            this.callbackManager = callbackManager2;
            this.loggerID = str;
        }

        @Nullable
        public final CallbackManager getCallbackManager() {
            return this.callbackManager;
        }

        @Nullable
        public final String getLoggerID() {
            return this.loggerID;
        }

        public final void setCallbackManager(@Nullable CallbackManager callbackManager2) {
            this.callbackManager = callbackManager2;
        }

        public final void setLoggerID(@Nullable String str) {
            this.loggerID = str;
        }

        @NotNull
        public Intent createIntent(@NotNull Context context, @NotNull Collection<String> collection) {
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(collection, "permissions");
            LoginConfiguration loginConfiguration = new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null);
            LoginManager loginManager = LoginManager.this;
            LoginClient.Request eyd3OXAZgV = loginManager.eyd3OXAZgV(loginConfiguration);
            String str = this.loggerID;
            if (str != null) {
                eyd3OXAZgV.setAuthId(str);
            }
            LoginManager.access$logStartLogin(loginManager, context, eyd3OXAZgV);
            Intent BsUTWEAMAI = LoginManager.BsUTWEAMAI(eyd3OXAZgV);
            if (LoginManager.access$resolveIntent(loginManager, BsUTWEAMAI)) {
                return BsUTWEAMAI;
            }
            FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            LoginManager.access$logCompleteLogin(LoginManager.this, context, LoginClient.Result.Code.ERROR, (Map) null, facebookException, false, eyd3OXAZgV);
            throw facebookException;
        }

        @NotNull
        public CallbackManager.ActivityResultParameters parseResult(int i, @Nullable Intent intent) {
            LoginManager.onActivityResult$default(LoginManager.this, i, intent, (FacebookCallback) null, 4, (Object) null);
            int requestCode = CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
            CallbackManager callbackManager2 = this.callbackManager;
            if (callbackManager2 != null) {
                callbackManager2.onActivityResult(requestCode, i, intent);
            }
            return new CallbackManager.ActivityResultParameters(requestCode, i, intent);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ FacebookLoginActivityResultContract(LoginManager loginManager, CallbackManager callbackManager2, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? null : callbackManager2, (i & 2) != 0 ? null : str);
        }
    }

    static {
        Companion companion = new Companion((C8263OyIbF7L6XB) null);
        Companion = companion;
        OTHER_PUBLISH_PERMISSIONS = Companion.access$getOtherPublishPermissions(companion);
        String cls = LoginManager.class.toString();
        C8255OooO0o0.OooOO0o(cls, "LoginManager::class.java.toString()");
        TAG = cls;
    }

    public LoginManager() {
        Validate.sdkInitialized();
        SharedPreferences sharedPreferences2 = FacebookSdk.getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, 0);
        C8255OooO0o0.OooOO0o(sharedPreferences2, "getApplicationContext().…ER, Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences2;
        if (FacebookSdk.hasCustomTabsPrefetching && CustomTabUtils.getChromePackage() != null) {
            C1653OooO0O0.HISPj7KHQ7(FacebookSdk.getApplicationContext(), "com.android.chrome", new CustomTabPrefetchHelper());
            Context applicationContext = FacebookSdk.getApplicationContext();
            String packageName = FacebookSdk.getApplicationContext().getPackageName();
            if (packageName != null) {
                Context applicationContext2 = applicationContext.getApplicationContext();
                try {
                    C1653OooO0O0.HISPj7KHQ7(applicationContext2, packageName, new C1649DxDJysLV5r(applicationContext2));
                } catch (SecurityException unused) {
                }
            }
        }
    }

    public static Intent BsUTWEAMAI(LoginClient.Request request) {
        C8255OooO0o0.OooOOO0(request, "request");
        Intent intent = new Intent();
        intent.setClass(FacebookSdk.getApplicationContext(), FacebookActivity.class);
        intent.setAction(request.getLoginBehavior().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", request);
        intent.putExtra(LoginFragment.REQUEST_KEY, bundle);
        return intent;
    }

    public static void OyIbF7L6XB(Collection collection) {
        if (collection != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (Companion.isPublishPermission(str)) {
                    throw new FacebookException(OooOOO0.OooO00o("Cannot pass a publish or manage permission (", str, ") to a request for read authorization"));
                }
            }
        }
    }

    public static void R7N8DF4OVS(Context context, LoginClient.Result.Code code, Map map, Exception exc, boolean z, LoginClient.Request request) {
        LoginLogger HISPj7KHQ7 = OooO0OO.HISPj7KHQ7.HISPj7KHQ7(context);
        if (HISPj7KHQ7 != null) {
            if (request == null) {
                LoginLogger.logUnexpectedError$default(HISPj7KHQ7, LoginLogger.EVENT_NAME_LOGIN_COMPLETE, "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", (String) null, 4, (Object) null);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(LoginLogger.EVENT_EXTRAS_TRY_LOGIN_ACTIVITY, z ? "1" : "0");
            HISPj7KHQ7.logCompleteLogin(request.getAuthId(), hashMap, code, map, exc, request.isFamilyLogin() ? LoginLogger.EVENT_NAME_FOA_LOGIN_COMPLETE : LoginLogger.EVENT_NAME_LOGIN_COMPLETE);
        }
    }

    public static void SJowARcXwM(Collection collection) {
        if (collection != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!Companion.isPublishPermission(str)) {
                    throw new FacebookException(OooOOO0.OooO00o("Cannot pass a read permission (", str, ") to a request for publish authorization"));
                }
            }
        }
    }

    public static final /* synthetic */ void access$logCompleteLogin(LoginManager loginManager, Context context, LoginClient.Result.Code code, Map map, Exception exc, boolean z, LoginClient.Request request) {
        loginManager.getClass();
        R7N8DF4OVS(context, code, map, exc, z, request);
    }

    public static final void access$logStartLogin(LoginManager loginManager, Context context, LoginClient.Request request) {
        loginManager.getClass();
        LoginLogger HISPj7KHQ7 = OooO0OO.HISPj7KHQ7.HISPj7KHQ7(context);
        if (HISPj7KHQ7 != null && request != null) {
            HISPj7KHQ7.logStartLogin(request, request.isFamilyLogin() ? LoginLogger.EVENT_NAME_FOA_LOGIN_START : LoginLogger.EVENT_NAME_LOGIN_START);
        }
    }

    public static final boolean access$resolveIntent(LoginManager loginManager, Intent intent) {
        loginManager.getClass();
        return FacebookSdk.getApplicationContext().getPackageManager().resolveActivity(intent, 0) != null;
    }

    @NotNull
    public static final LoginResult computeLoginResult(@NotNull LoginClient.Request request, @NotNull AccessToken accessToken, @Nullable AuthenticationToken authenticationToken) {
        return Companion.computeLoginResult(request, accessToken, authenticationToken);
    }

    public static /* synthetic */ FacebookLoginActivityResultContract createLogInActivityResultContract$default(LoginManager loginManager, CallbackManager callbackManager, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                callbackManager = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return loginManager.createLogInActivityResultContract(callbackManager, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogInActivityResultContract");
    }

    @Nullable
    public static final Map<String, String> getExtraDataFromIntent(@Nullable Intent intent) {
        return Companion.getExtraDataFromIntent(intent);
    }

    @NotNull
    public static LoginManager getInstance() {
        return Companion.getInstance();
    }

    public static final boolean isPublishPermission(@Nullable String str) {
        return Companion.isPublishPermission(str);
    }

    public static /* synthetic */ boolean onActivityResult$default(LoginManager loginManager, int i, Intent intent, FacebookCallback facebookCallback, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                facebookCallback = null;
            }
            return loginManager.onActivityResult(i, intent, facebookCallback);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
    }

    public final LoginClient.Request DxDJysLV5r() {
        LoginClient.Request request = new LoginClient.Request(LoginBehavior.DIALOG_ONLY, new HashSet(), this.defaultAudience, "reauthorize", FacebookSdk.getApplicationId(), OooOOO0.cWbN6pumKk("randomUUID().toString()"), this.loginTargetApp, (String) null, (String) null, (String) null, (CodeChallengeMethod) null, 1920, (C8263OyIbF7L6XB) null);
        request.setFamilyLogin(this.isFamilyLogin);
        request.setShouldSkipAccountDeduplication(this.shouldSkipAccountDeduplication);
        return request;
    }

    public LoginClient.Request HISPj7KHQ7(ArrayList arrayList) {
        LoginClient.Request request = new LoginClient.Request(this.loginBehavior, arrayList != null ? OooOO0.o000OoO(arrayList) : null, this.defaultAudience, this.authType, FacebookSdk.getApplicationId(), OooOOO0.cWbN6pumKk("randomUUID().toString()"), this.loginTargetApp, (String) null, (String) null, (String) null, (CodeChallengeMethod) null, 1920, (C8263OyIbF7L6XB) null);
        request.setRerequest(AccessToken.Companion.isCurrentAccessTokenActive());
        request.setMessengerPageId(this.messengerPageId);
        request.setResetMessengerState(this.resetMessengerState);
        request.setFamilyLogin(this.isFamilyLogin);
        request.setShouldSkipAccountDeduplication(this.shouldSkipAccountDeduplication);
        return request;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r1 = r1.getPermissions();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facebook.login.LoginClient.Request Wja3o2vx62(com.facebook.GraphResponse r1) {
        /*
            r0 = this;
            com.facebook.GraphRequest r1 = r1.getRequest()
            com.facebook.AccessToken r1 = r1.getAccessToken()
            if (r1 == 0) goto L_0x0017
            java.util.Set r1 = r1.getPermissions()
            if (r1 == 0) goto L_0x0017
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r1 = oOOO0O0O.oO0oO0.OooOO0.o00000o0(r1)
            goto L_0x0018
        L_0x0017:
            r1 = 0
        L_0x0018:
            com.facebook.login.LoginClient$Request r1 = r0.HISPj7KHQ7(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.LoginManager.Wja3o2vx62(com.facebook.GraphResponse):com.facebook.login.LoginClient$Request");
    }

    public final void cWbN6pumKk(StartActivityDelegate startActivityDelegate, LoginClient.Request request) {
        LoginLogger HISPj7KHQ7 = OooO0OO.HISPj7KHQ7.HISPj7KHQ7(startActivityDelegate.getActivityContext());
        if (!(HISPj7KHQ7 == null || request == null)) {
            HISPj7KHQ7.logStartLogin(request, request.isFamilyLogin() ? LoginLogger.EVENT_NAME_FOA_LOGIN_START : LoginLogger.EVENT_NAME_LOGIN_START);
        }
        CallbackManagerImpl.Companion.registerStaticCallback(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode(), new SJowARcXwM(this));
        Intent BsUTWEAMAI = BsUTWEAMAI(request);
        if (FacebookSdk.getApplicationContext().getPackageManager().resolveActivity(BsUTWEAMAI, 0) != null) {
            try {
                startActivityDelegate.startActivityForResult(BsUTWEAMAI, LoginClient.Companion.getLoginRequestCode());
                return;
            } catch (ActivityNotFoundException unused) {
            }
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        R7N8DF4OVS(startActivityDelegate.getActivityContext(), LoginClient.Result.Code.ERROR, (Map) null, facebookException, false, request);
        throw facebookException;
    }

    @NotNull
    public final FacebookLoginActivityResultContract createLogInActivityResultContract() {
        return createLogInActivityResultContract$default(this, (CallbackManager) null, (String) null, 3, (Object) null);
    }

    public final LoginClient.Request eyd3OXAZgV(LoginConfiguration loginConfiguration) {
        String codeVerifier;
        C8255OooO0o0.OooOOO0(loginConfiguration, "loginConfig");
        CodeChallengeMethod codeChallengeMethod = CodeChallengeMethod.S256;
        try {
            codeVerifier = PKCEUtil.generateCodeChallenge(loginConfiguration.getCodeVerifier(), codeChallengeMethod);
        } catch (FacebookException unused) {
            codeChallengeMethod = CodeChallengeMethod.PLAIN;
            codeVerifier = loginConfiguration.getCodeVerifier();
        }
        LoginClient.Request request = new LoginClient.Request(this.loginBehavior, OooOO0.o000OoO(loginConfiguration.getPermissions()), this.defaultAudience, this.authType, FacebookSdk.getApplicationId(), OooOOO0.cWbN6pumKk("randomUUID().toString()"), this.loginTargetApp, loginConfiguration.getNonce(), loginConfiguration.getCodeVerifier(), codeVerifier, codeChallengeMethod);
        request.setRerequest(AccessToken.Companion.isCurrentAccessTokenActive());
        request.setMessengerPageId(this.messengerPageId);
        request.setResetMessengerState(this.resetMessengerState);
        request.setFamilyLogin(this.isFamilyLogin);
        request.setShouldSkipAccountDeduplication(this.shouldSkipAccountDeduplication);
        return request;
    }

    @NotNull
    public final String getAuthType() {
        return this.authType;
    }

    @NotNull
    public final DefaultAudience getDefaultAudience() {
        return this.defaultAudience;
    }

    @NotNull
    public final LoginBehavior getLoginBehavior() {
        return this.loginBehavior;
    }

    @NotNull
    public final LoginTargetApp getLoginTargetApp() {
        return this.loginTargetApp;
    }

    public final boolean getShouldSkipAccountDeduplication() {
        return this.shouldSkipAccountDeduplication;
    }

    public final boolean isFamilyLogin() {
        return this.isFamilyLogin;
    }

    public final void logIn(@NotNull Fragment fragment, @Nullable Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        logIn(new FragmentWrapper(fragment), collection);
    }

    public final void logInWithConfiguration(@NotNull Fragment fragment, @NotNull LoginConfiguration loginConfiguration) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(loginConfiguration, "loginConfig");
        logIn(new FragmentWrapper(fragment), loginConfiguration);
    }

    @C8197BsUTWEAMAI
    public final void logInWithPublishPermissions(@NotNull Fragment fragment, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        FragmentWrapper fragmentWrapper = new FragmentWrapper(fragment);
        SJowARcXwM(collection);
        logIn(fragmentWrapper, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    @C8197BsUTWEAMAI
    public final void logInWithReadPermissions(@NotNull Fragment fragment, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        FragmentWrapper fragmentWrapper = new FragmentWrapper(fragment);
        OyIbF7L6XB(collection);
        logIn(fragmentWrapper, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public void logOut() {
        AccessToken.Companion.setCurrentAccessToken((AccessToken) null);
        AuthenticationToken.Companion.setCurrentAuthenticationToken((AuthenticationToken) null);
        Profile.Companion.setCurrentProfile((Profile) null);
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putBoolean(EXPRESS_LOGIN_ALLOWED, false);
        edit.apply();
    }

    public final void loginWithConfiguration(@NotNull Activity activity, @NotNull LoginConfiguration loginConfiguration) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(loginConfiguration, "loginConfig");
        logIn(activity, loginConfiguration);
    }

    public final boolean onActivityResult(int i, @Nullable Intent intent) {
        return onActivityResult$default(this, i, intent, (FacebookCallback) null, 4, (Object) null);
    }

    public final void reauthorizeDataAccess(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        cWbN6pumKk(new OyIbF7L6XB(activity), DxDJysLV5r());
    }

    public final void registerCallback(@Nullable CallbackManager callbackManager, @Nullable FacebookCallback<LoginResult> facebookCallback) {
        if (callbackManager instanceof CallbackManagerImpl) {
            ((CallbackManagerImpl) callbackManager).registerCallback(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode(), new HISPj7KHQ7(5, this, facebookCallback));
            return;
        }
        throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
    }

    public final void resolveError(@NotNull Activity activity, @NotNull GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        cWbN6pumKk(new OyIbF7L6XB(activity), Wja3o2vx62(graphResponse));
    }

    public final void retrieveLoginStatus(@NotNull Context context, @NotNull LoginStatusCallback loginStatusCallback) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(loginStatusCallback, "responseCallback");
        retrieveLoginStatus(context, 5000, loginStatusCallback);
    }

    @NotNull
    public final LoginManager setAuthType(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "authType");
        this.authType = str;
        return this;
    }

    @NotNull
    public final LoginManager setDefaultAudience(@NotNull DefaultAudience defaultAudience2) {
        C8255OooO0o0.OooOOO0(defaultAudience2, "defaultAudience");
        this.defaultAudience = defaultAudience2;
        return this;
    }

    @NotNull
    public final LoginManager setFamilyLogin(boolean z) {
        this.isFamilyLogin = z;
        return this;
    }

    @NotNull
    public final LoginManager setLoginBehavior(@NotNull LoginBehavior loginBehavior2) {
        C8255OooO0o0.OooOOO0(loginBehavior2, "loginBehavior");
        this.loginBehavior = loginBehavior2;
        return this;
    }

    @NotNull
    public final LoginManager setLoginTargetApp(@NotNull LoginTargetApp loginTargetApp2) {
        C8255OooO0o0.OooOOO0(loginTargetApp2, "targetApp");
        this.loginTargetApp = loginTargetApp2;
        return this;
    }

    @NotNull
    public final LoginManager setMessengerPageId(@Nullable String str) {
        this.messengerPageId = str;
        return this;
    }

    @NotNull
    public final LoginManager setResetMessengerState(boolean z) {
        this.resetMessengerState = z;
        return this;
    }

    @NotNull
    public final LoginManager setShouldSkipAccountDeduplication(boolean z) {
        this.shouldSkipAccountDeduplication = z;
        return this;
    }

    public final void unregisterCallback(@Nullable CallbackManager callbackManager) {
        if (callbackManager instanceof CallbackManagerImpl) {
            ((CallbackManagerImpl) callbackManager).unregisterCallback(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode());
            return;
        }
        throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
    }

    @NotNull
    public final FacebookLoginActivityResultContract createLogInActivityResultContract(@Nullable CallbackManager callbackManager) {
        return createLogInActivityResultContract$default(this, callbackManager, (String) null, 2, (Object) null);
    }

    public final void logIn(@NotNull Fragment fragment, @Nullable Collection<String> collection, @Nullable String str) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        logIn(new FragmentWrapper(fragment), collection, str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: com.facebook.AuthenticationToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: com.facebook.AuthenticationToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: com.facebook.AuthenticationToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.facebook.AccessToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: com.facebook.AuthenticationToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.facebook.AccessToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: com.facebook.AccessToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: com.facebook.AccessToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: com.facebook.AccessToken} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: com.facebook.AccessToken} */
    /* JADX WARNING: type inference failed for: r5v7, types: [com.facebook.AuthenticationToken] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onActivityResult(int r12, @org.jetbrains.annotations.Nullable android.content.Intent r13, @org.jetbrains.annotations.Nullable com.facebook.FacebookCallback<com.facebook.login.LoginResult> r14) {
        /*
            r11 = this;
            com.facebook.login.LoginClient$Result$Code r0 = com.facebook.login.LoginClient.Result.Code.ERROR
            r1 = 1
            r2 = 0
            r3 = 0
            if (r13 == 0) goto L_0x004a
            java.lang.Class<com.facebook.login.LoginClient$Result> r4 = com.facebook.login.LoginClient.Result.class
            java.lang.ClassLoader r4 = r4.getClassLoader()
            r13.setExtrasClassLoader(r4)
            java.lang.String r4 = "com.facebook.LoginFragment:Result"
            android.os.Parcelable r13 = r13.getParcelableExtra(r4)
            com.facebook.login.LoginClient$Result r13 = (com.facebook.login.LoginClient.Result) r13
            if (r13 == 0) goto L_0x0056
            com.facebook.login.LoginClient$Request r0 = r13.request
            com.facebook.login.LoginClient$Result$Code r4 = r13.code
            r5 = -1
            if (r12 == r5) goto L_0x002d
            if (r12 == 0) goto L_0x0028
            r12 = r2
            r6 = r12
        L_0x0025:
            r5 = r3
            r3 = r6
            goto L_0x0043
        L_0x0028:
            r5 = r1
            r12 = r2
            r3 = r12
            r6 = r3
            goto L_0x0043
        L_0x002d:
            com.facebook.login.LoginClient$Result$Code r12 = com.facebook.login.LoginClient.Result.Code.SUCCESS
            if (r4 != r12) goto L_0x003a
            com.facebook.AccessToken r12 = r13.token
            com.facebook.AuthenticationToken r5 = r13.authenticationToken
            r6 = r5
            r5 = r3
            r3 = r12
            r12 = r2
            goto L_0x0043
        L_0x003a:
            com.facebook.FacebookAuthorizationException r12 = new com.facebook.FacebookAuthorizationException
            java.lang.String r5 = r13.errorMessage
            r12.<init>((java.lang.String) r5)
            r6 = r2
            goto L_0x0025
        L_0x0043:
            java.util.Map<java.lang.String, java.lang.String> r13 = r13.loggingExtras
            r9 = r5
            r10 = r6
            r5 = r13
            r13 = r3
            goto L_0x005d
        L_0x004a:
            if (r12 != 0) goto L_0x0056
            com.facebook.login.LoginClient$Result$Code r0 = com.facebook.login.LoginClient.Result.Code.CANCEL
            r4 = r0
            r9 = r1
            r12 = r2
            r13 = r12
            r0 = r13
            r5 = r0
            r10 = r5
            goto L_0x005d
        L_0x0056:
            r4 = r0
            r12 = r2
            r13 = r12
            r0 = r13
            r5 = r0
            r10 = r5
            r9 = r3
        L_0x005d:
            if (r12 != 0) goto L_0x006a
            if (r13 != 0) goto L_0x006a
            if (r9 != 0) goto L_0x006a
            com.facebook.FacebookException r12 = new com.facebook.FacebookException
            java.lang.String r3 = "Unexpected call to LoginManager.onActivityResult"
            r12.<init>((java.lang.String) r3)
        L_0x006a:
            r7 = 1
            r3 = 0
            r6 = r12
            r8 = r0
            R7N8DF4OVS(r3, r4, r5, r6, r7, r8)
            if (r13 == 0) goto L_0x007d
            com.facebook.AccessToken$Companion r3 = com.facebook.AccessToken.Companion
            r3.setCurrentAccessToken(r13)
            com.facebook.Profile$Companion r3 = com.facebook.Profile.Companion
            r3.fetchProfileForCurrentAccessToken()
        L_0x007d:
            if (r10 == 0) goto L_0x0084
            com.facebook.AuthenticationToken$Companion r3 = com.facebook.AuthenticationToken.Companion
            r3.setCurrentAuthenticationToken(r10)
        L_0x0084:
            if (r14 == 0) goto L_0x00be
            if (r13 == 0) goto L_0x0090
            if (r0 == 0) goto L_0x0090
            com.facebook.login.LoginManager$Companion r2 = Companion
            com.facebook.login.LoginResult r2 = r2.computeLoginResult(r0, r13, r10)
        L_0x0090:
            if (r9 != 0) goto L_0x00bb
            if (r2 == 0) goto L_0x009f
            java.util.Set r0 = r2.getRecentlyGrantedPermissions()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x009f
            goto L_0x00bb
        L_0x009f:
            if (r12 == 0) goto L_0x00a5
            r14.onError(r12)
            goto L_0x00be
        L_0x00a5:
            if (r13 == 0) goto L_0x00be
            if (r2 == 0) goto L_0x00be
            android.content.SharedPreferences r12 = r11.sharedPreferences
            android.content.SharedPreferences$Editor r12 = r12.edit()
            java.lang.String r13 = "express_login_allowed"
            r12.putBoolean(r13, r1)
            r12.apply()
            r14.onSuccess(r2)
            goto L_0x00be
        L_0x00bb:
            r14.onCancel()
        L_0x00be:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.LoginManager.onActivityResult(int, android.content.Intent, com.facebook.FacebookCallback):boolean");
    }

    @C8197BsUTWEAMAI
    public final void resolveError(@NotNull Fragment fragment, @NotNull GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        cWbN6pumKk(new OooO0O0(new FragmentWrapper(fragment)), Wja3o2vx62(graphResponse));
    }

    public final void retrieveLoginStatus(@NotNull Context context, long j, @NotNull LoginStatusCallback loginStatusCallback) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(loginStatusCallback, "responseCallback");
        String applicationId = FacebookSdk.getApplicationId();
        String cWbN6pumKk = OooOOO0.cWbN6pumKk("randomUUID().toString()");
        LoginLogger loginLogger = new LoginLogger(context, applicationId);
        if (!this.sharedPreferences.getBoolean(EXPRESS_LOGIN_ALLOWED, true)) {
            loginLogger.logLoginStatusFailure(cWbN6pumKk);
            loginStatusCallback.onFailure();
            return;
        }
        LoginStatusClient newInstance$facebook_common_release = LoginStatusClient.Companion.newInstance$facebook_common_release(context, applicationId, cWbN6pumKk, FacebookSdk.getGraphApiVersion(), j, (String) null);
        newInstance$facebook_common_release.setCompletedListener(new cWbN6pumKk(cWbN6pumKk, loginLogger, loginStatusCallback, applicationId));
        loginLogger.logLoginStatusStart(cWbN6pumKk);
        if (!newInstance$facebook_common_release.start()) {
            loginLogger.logLoginStatusFailure(cWbN6pumKk);
            loginStatusCallback.onFailure();
        }
    }

    @NotNull
    public final FacebookLoginActivityResultContract createLogInActivityResultContract(@Nullable CallbackManager callbackManager, @Nullable String str) {
        return new FacebookLoginActivityResultContract(callbackManager, str);
    }

    public final void logIn(@NotNull android.app.Fragment fragment, @Nullable Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        logIn(new FragmentWrapper(fragment), collection);
    }

    public final void reauthorizeDataAccess(@NotNull Fragment fragment) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        FragmentWrapper fragmentWrapper = new FragmentWrapper(fragment);
        cWbN6pumKk(new OooO0O0(fragmentWrapper), DxDJysLV5r());
    }

    public final void logIn(@NotNull android.app.Fragment fragment, @Nullable Collection<String> collection, @Nullable String str) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        logIn(new FragmentWrapper(fragment), collection, str);
    }

    public final void resolveError(@NotNull Fragment fragment, @NotNull CallbackManager callbackManager, @NotNull GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            resolveError((OooO00o) activity, callbackManager, graphResponse);
            return;
        }
        throw new FacebookException("Cannot obtain activity context on the fragment " + fragment);
    }

    public final void logIn(@NotNull FragmentWrapper fragmentWrapper, @Nullable Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragmentWrapper, "fragment");
        logIn(fragmentWrapper, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public final void logInWithPublishPermissions(@NotNull Fragment fragment, @NotNull CallbackManager callbackManager, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            logInWithPublishPermissions((OooO00o) activity, callbackManager, collection);
            return;
        }
        throw new FacebookException("Cannot obtain activity context on the fragment " + fragment);
    }

    public final void logInWithReadPermissions(@NotNull Fragment fragment, @NotNull CallbackManager callbackManager, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            logInWithReadPermissions((OooO00o) activity, callbackManager, collection);
            return;
        }
        throw new FacebookException("Cannot obtain activity context on the fragment " + fragment);
    }

    public final void logIn(@NotNull FragmentWrapper fragmentWrapper, @Nullable Collection<String> collection, @Nullable String str) {
        C8255OooO0o0.OooOOO0(fragmentWrapper, "fragment");
        LoginClient.Request eyd3OXAZgV = eyd3OXAZgV(new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
        if (str != null) {
            eyd3OXAZgV.setAuthId(str);
        }
        cWbN6pumKk(new OooO0O0(fragmentWrapper), eyd3OXAZgV);
    }

    public final void resolveError(@NotNull android.app.Fragment fragment, @NotNull GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        cWbN6pumKk(new OooO0O0(new FragmentWrapper(fragment)), Wja3o2vx62(graphResponse));
    }

    public final void logInWithPublishPermissions(@NotNull android.app.Fragment fragment, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        FragmentWrapper fragmentWrapper = new FragmentWrapper(fragment);
        SJowARcXwM(collection);
        logIn(fragmentWrapper, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public final void logInWithReadPermissions(@NotNull android.app.Fragment fragment, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        FragmentWrapper fragmentWrapper = new FragmentWrapper(fragment);
        OyIbF7L6XB(collection);
        logIn(fragmentWrapper, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public final void resolveError(@NotNull OooO00o oooO00o, @NotNull CallbackManager callbackManager, @NotNull GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(oooO00o, "activityResultRegistryOwner");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        cWbN6pumKk(new OooO00o(oooO00o, callbackManager), Wja3o2vx62(graphResponse));
    }

    public final void logIn(@NotNull Activity activity, @Nullable Collection<String> collection) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        logIn(activity, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public final void logInWithPublishPermissions(@NotNull Activity activity, @Nullable Collection<String> collection) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        SJowARcXwM(collection);
        loginWithConfiguration(activity, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public final void logInWithReadPermissions(@NotNull Activity activity, @Nullable Collection<String> collection) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        OyIbF7L6XB(collection);
        logIn(activity, new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
    }

    public final void logIn(@NotNull FragmentWrapper fragmentWrapper, @NotNull LoginConfiguration loginConfiguration) {
        C8255OooO0o0.OooOOO0(fragmentWrapper, "fragment");
        C8255OooO0o0.OooOOO0(loginConfiguration, "loginConfig");
        cWbN6pumKk(new OooO0O0(fragmentWrapper), eyd3OXAZgV(loginConfiguration));
    }

    public final void logIn(@NotNull Activity activity, @NotNull LoginConfiguration loginConfiguration) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(loginConfiguration, "loginConfig");
        if (activity instanceof OooO00o) {
            Log.w(TAG, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        cWbN6pumKk(new OyIbF7L6XB(activity), eyd3OXAZgV(loginConfiguration));
    }

    public final void logInWithPublishPermissions(@NotNull OooO00o oooO00o, @NotNull CallbackManager callbackManager, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(oooO00o, "activityResultRegistryOwner");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        SJowARcXwM(collection);
        cWbN6pumKk(new OooO00o(oooO00o, callbackManager), eyd3OXAZgV(new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null)));
    }

    public final void logInWithReadPermissions(@NotNull OooO00o oooO00o, @NotNull CallbackManager callbackManager, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(oooO00o, "activityResultRegistryOwner");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        OyIbF7L6XB(collection);
        cWbN6pumKk(new OooO00o(oooO00o, callbackManager), eyd3OXAZgV(new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null)));
    }

    public final void logIn(@NotNull Activity activity, @Nullable Collection<String> collection, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        LoginClient.Request eyd3OXAZgV = eyd3OXAZgV(new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
        if (str != null) {
            eyd3OXAZgV.setAuthId(str);
        }
        cWbN6pumKk(new OyIbF7L6XB(activity), eyd3OXAZgV);
    }

    public final void logIn(@NotNull OooO00o oooO00o, @NotNull CallbackManager callbackManager, @NotNull Collection<String> collection, @Nullable String str) {
        C8255OooO0o0.OooOOO0(oooO00o, "activityResultRegistryOwner");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        LoginClient.Request eyd3OXAZgV = eyd3OXAZgV(new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null));
        if (str != null) {
            eyd3OXAZgV.setAuthId(str);
        }
        cWbN6pumKk(new OooO00o(oooO00o, callbackManager), eyd3OXAZgV);
    }

    public final void logIn(@NotNull OooO00o oooO00o, @NotNull CallbackManager callbackManager, @NotNull Collection<String> collection) {
        C8255OooO0o0.OooOOO0(oooO00o, "activityResultRegistryOwner");
        C8255OooO0o0.OooOOO0(callbackManager, "callbackManager");
        C8255OooO0o0.OooOOO0(collection, "permissions");
        cWbN6pumKk(new OooO00o(oooO00o, callbackManager), eyd3OXAZgV(new LoginConfiguration(collection, (String) null, 2, (C8263OyIbF7L6XB) null)));
    }
}
