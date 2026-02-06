package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.gamingservices.model.ContextCreateContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ContextCreateDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(ContextCreateDialog contextCreateDialog) {
        super(contextCreateDialog);
        this.HISPj7KHQ7 = contextCreateDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        C8255OooO0o0.OooOOO0((ContextCreateContent) obj, "content");
        return true;
    }

    public final AppCall createAppCall(Object obj) {
        ContextCreateContent contextCreateContent = (ContextCreateContent) obj;
        C8255OooO0o0.OooOOO0(contextCreateContent, "content");
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        Bundle bundle = new Bundle();
        bundle.putString("player_id", contextCreateContent.getSuggestedPlayerID());
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        if (currentAccessToken != null) {
            bundle.putString("dialog_access_token", currentAccessToken.getToken());
        }
        DialogPresenter.setupAppCallForWebDialog(eyd3OXAZgV, "context", bundle);
        return eyd3OXAZgV;
    }
}
