package com.facebook.gamingservices;

import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.share.internal.GameRequestValidation;
import com.facebook.share.internal.WebDialogParameters;
import com.facebook.share.model.GameRequestContent;

/* renamed from: com.facebook.gamingservices.OooO0oO  reason: case insensitive filesystem */
public final class C3560OooO0oO extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ GameRequestDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3560OooO0oO(GameRequestDialog gameRequestDialog) {
        super(gameRequestDialog);
        this.HISPj7KHQ7 = gameRequestDialog;
    }

    public final /* bridge */ /* synthetic */ boolean canShow(Object obj, boolean z) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        return true;
    }

    public final AppCall createAppCall(Object obj) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        GameRequestValidation.validate(gameRequestContent);
        AppCall eyd3OXAZgV = this.HISPj7KHQ7.eyd3OXAZgV();
        DialogPresenter.setupAppCallForWebDialog(eyd3OXAZgV, "apprequests", WebDialogParameters.create(gameRequestContent));
        return eyd3OXAZgV;
    }
}
