package com.facebook.login;

import android.app.Activity;
import android.content.Intent;
import android.util.Pair;
import com.facebook.CallbackManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.CallbackManagerImpl;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO00o implements StartActivityDelegate {
    @NotNull
    private final oOOO0O0O.Oooo0.OooO00o activityResultRegistryOwner;
    @NotNull
    private final CallbackManager callbackManager;

    public OooO00o(oOOO0O0O.Oooo0.OooO00o oooO00o, CallbackManager callbackManager2) {
        C8255OooO0o0.OooOOO0(oooO00o, "activityResultRegistryOwner");
        C8255OooO0o0.OooOOO0(callbackManager2, "callbackManager");
        this.activityResultRegistryOwner = oooO00o;
        this.callbackManager = callbackManager2;
    }

    public static void HISPj7KHQ7(OooO00o oooO00o, LoginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder, Pair pair) {
        C8255OooO0o0.OooOOO0(oooO00o, "this$0");
        C8255OooO0o0.OooOOO0(loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder, "$launcherHolder");
        CallbackManager callbackManager2 = oooO00o.callbackManager;
        int requestCode = CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
        Object obj = pair.first;
        C8255OooO0o0.OooOO0o(obj, "result.first");
        callbackManager2.onActivityResult(requestCode, ((Number) obj).intValue(), (Intent) pair.second);
        DxDJysLV5r launcher = loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder.getLauncher();
        if (launcher != null) {
            launcher.eyd3OXAZgV();
        }
        loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder.setLauncher((DxDJysLV5r) null);
    }

    public final Activity getActivityContext() {
        oOOO0O0O.Oooo0.OooO00o oooO00o = this.activityResultRegistryOwner;
        if (oooO00o instanceof Activity) {
            return (Activity) oooO00o;
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.Oooo0O0.Wja3o2vx62] */
    public final void startActivityForResult(Intent intent, int i) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        LoginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder = new LoginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder();
        loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder.setLauncher(this.activityResultRegistryOwner.getActivityResultRegistry().OooO00o("facebook-login", new Object(), new BsUTWEAMAI(1, this, loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder)));
        DxDJysLV5r launcher = loginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder.getLauncher();
        if (launcher != null) {
            launcher.Wja3o2vx62(intent);
        }
    }
}
