package com.facebook.login.widget;

import com.facebook.login.LoginManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class LoginButton$loginManagerLazy$1 extends Lambda implements Function0<LoginManager> {
    public static final LoginButton$loginManagerLazy$1 INSTANCE = new LoginButton$loginManagerLazy$1();

    public LoginButton$loginManagerLazy$1() {
        super(0);
    }

    @NotNull
    public final LoginManager invoke() {
        return LoginManager.Companion.getInstance();
    }
}
