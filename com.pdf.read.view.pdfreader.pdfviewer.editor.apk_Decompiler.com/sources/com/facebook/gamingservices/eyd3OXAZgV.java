package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.model.ContextChooseContent;
import com.facebook.internal.AppCall;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.ServerProtocol;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;

public final class eyd3OXAZgV extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ContextChooseDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(ContextChooseDialog contextChooseDialog) {
        super(contextChooseDialog);
        this.HISPj7KHQ7 = contextChooseDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        C8255OooO0o0.OooOOO0((ContextChooseContent) obj, "content");
        return CustomTabUtils.getChromePackage() != null;
    }

    public final AppCall createAppCall(Object obj) {
        String str;
        ContextChooseContent contextChooseContent = (ContextChooseContent) obj;
        C8255OooO0o0.OooOOO0(contextChooseContent, "content");
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        if (currentAccessToken == null || (str = currentAccessToken.getApplicationId()) == null) {
            str = FacebookSdk.getApplicationId();
        }
        bundle.putString("app_id", str);
        if (contextChooseContent.getMinSize() != null) {
            bundle3.putString("min_size", contextChooseContent.getMinSize().toString());
        }
        if (contextChooseContent.getMaxSize() != null) {
            bundle3.putString("max_size", contextChooseContent.getMaxSize().toString());
        }
        if (contextChooseContent.getFilters() != null) {
            bundle3.putString("filters", new JSONArray(contextChooseContent.getFilters()).toString());
        }
        bundle2.putString("filters", bundle3.toString());
        bundle.putString("payload", bundle2.toString());
        bundle.putString(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, CustomTabUtils.getDefaultRedirectURI());
        DialogPresenter.setupAppCallForCustomTabDialog(eyd3OXAZgV, "context_choose", bundle);
        return eyd3OXAZgV;
    }
}
