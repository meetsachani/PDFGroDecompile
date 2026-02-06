package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.internal.AppCall;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Validate;
import com.facebook.share.internal.GameRequestValidation;
import com.facebook.share.internal.WebDialogParameters;
import com.facebook.share.model.GameRequestContent;

/* renamed from: com.facebook.gamingservices.OooO0o0  reason: case insensitive filesystem */
public final class C3559OooO0o0 extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ GameRequestDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3559OooO0o0(GameRequestDialog gameRequestDialog) {
        super(gameRequestDialog);
        this.HISPj7KHQ7 = gameRequestDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        if (CustomTabUtils.getChromePackage() != null) {
            int i = GameRequestDialog.HISPj7KHQ7;
            if (Validate.hasCustomTabRedirectActivity(this.HISPj7KHQ7.DxDJysLV5r(), CustomTabUtils.getDefaultRedirectURI())) {
                return true;
            }
        }
        return false;
    }

    public final AppCall createAppCall(Object obj) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        GameRequestValidation.validate(gameRequestContent);
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        Bundle create = WebDialogParameters.create(gameRequestContent);
        AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        if (currentAccessToken != null) {
            create.putString("app_id", currentAccessToken.getApplicationId());
        } else {
            create.putString("app_id", FacebookSdk.getApplicationId());
        }
        create.putString(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, CustomTabUtils.getDefaultRedirectURI());
        DialogPresenter.setupAppCallForCustomTabDialog(eyd3OXAZgV, "apprequests", create);
        return eyd3OXAZgV;
    }
}
