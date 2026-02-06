package com.facebook.login;

import com.facebook.login.LoginClient;

public final class LoginFragment$onCreateView$1 implements LoginClient.BackgroundProcessingListener {
    public final /* synthetic */ LoginFragment HISPj7KHQ7;

    public LoginFragment$onCreateView$1(LoginFragment loginFragment) {
        this.HISPj7KHQ7 = loginFragment;
    }

    public void onBackgroundProcessingStarted() {
        LoginFragment.access$showSpinner(this.HISPj7KHQ7);
    }

    public void onBackgroundProcessingStopped() {
        LoginFragment.access$hideSpinner(this.HISPj7KHQ7);
    }
}
