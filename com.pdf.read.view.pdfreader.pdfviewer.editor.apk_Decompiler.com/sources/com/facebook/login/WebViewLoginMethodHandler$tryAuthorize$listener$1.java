package com.facebook.login;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.WebDialog;
import com.facebook.login.LoginClient;
import org.jetbrains.annotations.Nullable;

public final class WebViewLoginMethodHandler$tryAuthorize$listener$1 implements WebDialog.OnCompleteListener {
    public final /* synthetic */ WebViewLoginMethodHandler HISPj7KHQ7;
    public final /* synthetic */ LoginClient.Request Wja3o2vx62;

    public WebViewLoginMethodHandler$tryAuthorize$listener$1(WebViewLoginMethodHandler webViewLoginMethodHandler, LoginClient.Request request) {
        this.HISPj7KHQ7 = webViewLoginMethodHandler;
        this.Wja3o2vx62 = request;
    }

    public void onComplete(@Nullable Bundle bundle, @Nullable FacebookException facebookException) {
        this.HISPj7KHQ7.onWebDialogComplete(this.Wja3o2vx62, bundle, facebookException);
    }
}
