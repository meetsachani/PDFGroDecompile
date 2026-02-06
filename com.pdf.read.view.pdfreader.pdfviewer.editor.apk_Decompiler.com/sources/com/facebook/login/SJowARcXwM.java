package com.facebook.login;

import android.content.Intent;
import com.facebook.FacebookCallback;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.login.LoginManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class SJowARcXwM implements CallbackManagerImpl.Callback {
    public final /* synthetic */ LoginManager HISPj7KHQ7;

    public /* synthetic */ SJowARcXwM(LoginManager loginManager) {
        this.HISPj7KHQ7 = loginManager;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        LoginManager.Companion companion = LoginManager.Companion;
        LoginManager loginManager = this.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(loginManager, "this$0");
        return LoginManager.onActivityResult$default(loginManager, i, intent, (FacebookCallback) null, 4, (Object) null);
    }
}
