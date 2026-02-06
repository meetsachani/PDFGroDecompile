package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.model.ContextSwitchContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ContextSwitchDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(ContextSwitchDialog contextSwitchDialog) {
        super(contextSwitchDialog);
        this.HISPj7KHQ7 = contextSwitchDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        C8255OooO0o0.OooOOO0((ContextSwitchContent) obj, "content");
        return true;
    }

    public final AppCall createAppCall(Object obj) {
        ContextSwitchContent contextSwitchContent = (ContextSwitchContent) obj;
        C8255OooO0o0.OooOOO0(contextSwitchContent, "content");
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.PARAM_CONTEXT_CONTEXT_ID, contextSwitchContent.getContextID());
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        if (currentAccessToken != null) {
            bundle.putString("dialog_access_token", currentAccessToken.getToken());
        }
        DialogPresenter.setupAppCallForWebDialog(eyd3OXAZgV, "context", bundle);
        return eyd3OXAZgV;
    }
}
