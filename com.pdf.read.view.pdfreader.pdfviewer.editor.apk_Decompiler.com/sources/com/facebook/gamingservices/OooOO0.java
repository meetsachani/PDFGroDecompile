package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.internal.AppCall;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.ServerProtocol;

public final class OooOO0 extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ TournamentJoinDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0(TournamentJoinDialog tournamentJoinDialog) {
        super(tournamentJoinDialog);
        this.HISPj7KHQ7 = tournamentJoinDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        String str = (String) obj;
        return CustomTabUtils.getChromePackage() != null;
    }

    public final AppCall createAppCall(Object obj) {
        String str;
        String str2 = (String) obj;
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        if (currentAccessToken == null || (str = currentAccessToken.getApplicationId()) == null) {
            str = FacebookSdk.getApplicationId();
        }
        bundle.putString("app_id", str);
        bundle.putString("payload", bundle2.toString());
        if (currentAccessToken != null) {
            currentAccessToken.getToken();
        }
        bundle.putString("access_token", currentAccessToken != null ? currentAccessToken.getToken() : null);
        bundle.putString(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, CustomTabUtils.getDefaultRedirectURI());
        DialogPresenter.setupAppCallForCustomTabDialog(eyd3OXAZgV, "join_tournament", bundle);
        return eyd3OXAZgV;
    }
}
