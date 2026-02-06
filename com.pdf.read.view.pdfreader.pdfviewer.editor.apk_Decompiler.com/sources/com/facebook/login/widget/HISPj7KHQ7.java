package com.facebook.login.widget;

import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DeviceLoginManager;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginManager;
import com.facebook.login.widget.LoginButton;

public final class HISPj7KHQ7 extends LoginButton.LoginClickListener {
    public final /* synthetic */ DeviceLoginButton o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(DeviceLoginButton deviceLoginButton) {
        super();
        this.o0000OO = deviceLoginButton;
    }

    public final LoginManager HISPj7KHQ7() {
        DeviceLoginButton deviceLoginButton = this.o0000OO;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            DeviceLoginManager instance = DeviceLoginManager.Companion.getInstance();
            instance.setDefaultAudience(deviceLoginButton.getDefaultAudience());
            instance.setLoginBehavior(LoginBehavior.DEVICE_AUTH);
            instance.setDeviceRedirectUri(deviceLoginButton.getDeviceRedirectUri());
            return instance;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
