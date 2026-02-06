package com.facebook.share.widget;

import com.facebook.internal.AppCall;
import com.facebook.internal.DialogFeature;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.widget.ShareDialog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ShareDialog HISPj7KHQ7;
    @NotNull
    private Object mode = ShareDialog.Mode.NATIVE;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(ShareDialog shareDialog) {
        super(shareDialog);
        this.HISPj7KHQ7 = shareDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        return (shareContent instanceof ShareCameraEffectContent) && ShareDialog.Companion.access$canShowNative(ShareDialog.Companion, shareContent.getClass());
    }

    public final AppCall createAppCall(Object obj) {
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        ShareContentValidation.validateForNativeShare(shareContent);
        ShareDialog shareDialog = this.HISPj7KHQ7;
        AppCall eyd3OXAZgV = shareDialog.eyd3OXAZgV();
        boolean shouldFailOnDataError = shareDialog.getShouldFailOnDataError();
        DialogFeature access$getFeature = ShareDialog.Companion.getClass();
        if (access$getFeature == null) {
            return null;
        }
        DialogPresenter.setupAppCallForNativeDialog(eyd3OXAZgV, new ShareDialog$CameraEffectHandler$createAppCall$1(eyd3OXAZgV, shareContent, shouldFailOnDataError), access$getFeature);
        return eyd3OXAZgV;
    }

    public final Object getMode() {
        return this.mode;
    }

    public final void setMode(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<set-?>");
        this.mode = obj;
    }
}
