package com.facebook.login;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.Fragment;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {
    public static final /* synthetic */ int o0000OO0 = 0;
    @NotNull
    private final AccessTokenSource tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        C8255OooO0o0.OooOOO0(loginClient, "loginClient");
    }

    public final void OooO00o(LoginClient.Request request, Bundle bundle) {
        try {
            LoginMethodHandler.Companion companion = LoginMethodHandler.Companion;
            SJowARcXwM(LoginClient.Result.Companion.createCompositeTokenResult(request, companion.createAccessTokenFromWebBundle(request.getPermissions(), bundle, getTokenSource(), request.getApplicationId()), companion.createAuthenticationTokenFromWebBundle(bundle, request.getNonce())));
        } catch (FacebookException e) {
            SJowARcXwM(LoginClient.Result.Companion.createErrorResult$default(LoginClient.Result.Companion, request, (String) null, e.getMessage(), (String) null, 8, (Object) null));
        }
    }

    public final boolean OooO0OO(Intent intent) {
        DxDJysLV5r launcher;
        if (intent != null) {
            List<ResolveInfo> queryIntentActivities = FacebookSdk.getApplicationContext().getPackageManager().queryIntentActivities(intent, 65536);
            C8255OooO0o0.OooOO0o(queryIntentActivities, "getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)");
            if (!queryIntentActivities.isEmpty()) {
                Fragment fragment = getLoginClient().getFragment();
                Unit unit = null;
                LoginFragment loginFragment = fragment instanceof LoginFragment ? (LoginFragment) fragment : null;
                if (!(loginFragment == null || (launcher = loginFragment.getLauncher()) == null)) {
                    launcher.Wja3o2vx62(intent);
                    unit = Unit.INSTANCE;
                }
                return unit != null;
            }
        }
        return false;
    }

    public final void OyIbF7L6XB(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && str.equals("logged_out")) {
            CustomTabLoginMethodHandler.calledThroughLoggedOutAppSwitch = true;
            SJowARcXwM((LoginClient.Result) null);
        } else if (OooOO0.o00000(ServerProtocol.getErrorsProxyAuthDisabled(), str)) {
            SJowARcXwM((LoginClient.Result) null);
        } else if (OooOO0.o00000(ServerProtocol.getErrorsUserCanceled(), str)) {
            SJowARcXwM(LoginClient.Result.Companion.createCancelResult(request, (String) null));
        } else {
            SJowARcXwM(LoginClient.Result.Companion.createErrorResult(request, str, str2, str3));
        }
    }

    public final void SJowARcXwM(LoginClient.Result result) {
        if (result != null) {
            getLoginClient().completeAndValidate(result);
        } else {
            getLoginClient().tryNextHandler();
        }
    }

    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    public boolean onActivityResult(int i, int i2, @Nullable Intent intent) {
        String str;
        String string;
        Object obj;
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        if (intent == null) {
            SJowARcXwM(LoginClient.Result.Companion.createCancelResult(pendingRequest, "Operation canceled"));
        } else {
            String str2 = null;
            if (i2 == 0) {
                Bundle extras = intent.getExtras();
                if (extras == null || (str = extras.getString("error")) == null) {
                    str = extras != null ? extras.getString("error_type") : null;
                }
                String obj2 = (extras == null || (obj = extras.get("error_code")) == null) ? null : obj.toString();
                if (C8255OooO0o0.OooO0o(ServerProtocol.getErrorConnectionFailure(), obj2)) {
                    if (extras != null && (string = extras.getString("error_message")) != null) {
                        str2 = string;
                    } else if (extras != null) {
                        str2 = extras.getString(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION);
                    }
                    SJowARcXwM(LoginClient.Result.Companion.createErrorResult(pendingRequest, str, str2, obj2));
                } else {
                    SJowARcXwM(LoginClient.Result.Companion.createCancelResult(pendingRequest, str));
                }
            } else if (i2 != -1) {
                SJowARcXwM(LoginClient.Result.Companion.createErrorResult$default(LoginClient.Result.Companion, pendingRequest, "Unexpected resultCode from authorization.", (String) null, (String) null, 8, (Object) null));
            } else {
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    SJowARcXwM(LoginClient.Result.Companion.createErrorResult$default(LoginClient.Result.Companion, pendingRequest, "Unexpected null from returned authorization data.", (String) null, (String) null, 8, (Object) null));
                    return true;
                }
                String string2 = extras2.getString("error");
                if (string2 == null) {
                    string2 = extras2.getString("error_type");
                }
                Object obj3 = extras2.get("error_code");
                if (obj3 != null) {
                    str2 = obj3.toString();
                }
                String string3 = extras2.getString("error_message");
                if (string3 == null) {
                    string3 = extras2.getString(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION);
                }
                String string4 = extras2.getString("e2e");
                if (!Utility.isNullOrEmpty(string4)) {
                    R7N8DF4OVS(string4);
                }
                if (string2 != null || str2 != null || string3 != null || pendingRequest == null) {
                    OyIbF7L6XB(pendingRequest, string2, string3, str2);
                } else if (!extras2.containsKey("code") || Utility.isNullOrEmpty(extras2.getString("code"))) {
                    OooO00o(pendingRequest, extras2);
                } else {
                    FacebookSdk.getExecutor().execute(new SJowARcXwM(this, 2, pendingRequest, extras2));
                }
            }
        }
        return true;
    }

    public abstract int tryAuthorize(@NotNull LoginClient.Request request);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "source");
    }
}
