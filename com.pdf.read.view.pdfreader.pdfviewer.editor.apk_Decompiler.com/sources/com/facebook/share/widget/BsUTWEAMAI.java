package com.facebook.share.widget;

import android.os.Bundle;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.internal.WebDialogParameters;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.ShareDialog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ShareDialog HISPj7KHQ7;
    @NotNull
    private Object mode = ShareDialog.Mode.FEED;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(ShareDialog shareDialog) {
        super(shareDialog);
        this.HISPj7KHQ7 = shareDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        return (shareContent instanceof ShareLinkContent) || (shareContent instanceof ShareFeedContent);
    }

    public final AppCall createAppCall(Object obj) {
        Bundle bundle;
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        ShareDialog shareDialog = this.HISPj7KHQ7;
        ShareDialog.access$logDialogShare(shareDialog, shareDialog.DxDJysLV5r(), shareContent, ShareDialog.Mode.FEED);
        AppCall eyd3OXAZgV = shareDialog.eyd3OXAZgV();
        if (shareContent instanceof ShareLinkContent) {
            ShareContentValidation.validateForWebShare(shareContent);
            bundle = WebDialogParameters.createForFeed((ShareLinkContent) shareContent);
        } else if (!(shareContent instanceof ShareFeedContent)) {
            return null;
        } else {
            bundle = WebDialogParameters.createForFeed((ShareFeedContent) shareContent);
        }
        DialogPresenter.setupAppCallForWebDialog(eyd3OXAZgV, "feed", bundle);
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
