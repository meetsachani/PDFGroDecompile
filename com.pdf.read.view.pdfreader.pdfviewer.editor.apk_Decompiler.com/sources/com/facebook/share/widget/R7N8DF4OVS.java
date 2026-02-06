package com.facebook.share.widget;

import com.facebook.internal.AppCall;
import com.facebook.internal.DialogFeature;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.model.ShareContent;
import com.facebook.share.widget.ShareDialog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class R7N8DF4OVS extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ShareDialog HISPj7KHQ7;
    @NotNull
    private Object mode = ShareDialog.Mode.NATIVE;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(ShareDialog shareDialog) {
        super(shareDialog);
        this.HISPj7KHQ7 = shareDialog;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean canShow(java.lang.Object r4, boolean r5) {
        /*
            r3 = this;
            com.facebook.share.model.ShareContent r4 = (com.facebook.share.model.ShareContent) r4
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            boolean r0 = r4 instanceof com.facebook.share.model.ShareCameraEffectContent
            r1 = 0
            if (r0 != 0) goto L_0x0053
            boolean r0 = r4 instanceof com.facebook.share.model.ShareStoryContent
            if (r0 == 0) goto L_0x0011
            goto L_0x0053
        L_0x0011:
            r0 = 1
            if (r5 != 0) goto L_0x0043
            com.facebook.share.model.ShareHashtag r5 = r4.getShareHashtag()
            if (r5 == 0) goto L_0x0021
            com.facebook.share.internal.ShareDialogFeature r5 = com.facebook.share.internal.ShareDialogFeature.HASHTAG
            boolean r5 = com.facebook.internal.DialogPresenter.canPresentNativeDialogWithFeature(r5)
            goto L_0x0022
        L_0x0021:
            r5 = r0
        L_0x0022:
            boolean r2 = r4 instanceof com.facebook.share.model.ShareLinkContent
            if (r2 == 0) goto L_0x0044
            r2 = r4
            com.facebook.share.model.ShareLinkContent r2 = (com.facebook.share.model.ShareLinkContent) r2
            java.lang.String r2 = r2.getQuote()
            if (r2 == 0) goto L_0x0044
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0036
            goto L_0x0044
        L_0x0036:
            if (r5 == 0) goto L_0x0041
            com.facebook.share.internal.ShareDialogFeature r5 = com.facebook.share.internal.ShareDialogFeature.LINK_SHARE_QUOTES
            boolean r5 = com.facebook.internal.DialogPresenter.canPresentNativeDialogWithFeature(r5)
            if (r5 == 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r5 = r1
            goto L_0x0044
        L_0x0043:
            r5 = r0
        L_0x0044:
            if (r5 == 0) goto L_0x0053
            com.facebook.share.widget.ShareDialog$Companion r5 = com.facebook.share.widget.ShareDialog.Companion
            java.lang.Class r4 = r4.getClass()
            boolean r4 = com.facebook.share.widget.ShareDialog.Companion.access$canShowNative(r5, r4)
            if (r4 == 0) goto L_0x0053
            r1 = r0
        L_0x0053:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.share.widget.R7N8DF4OVS.canShow(java.lang.Object, boolean):boolean");
    }

    public final AppCall createAppCall(Object obj) {
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        ShareDialog shareDialog = this.HISPj7KHQ7;
        ShareDialog.access$logDialogShare(shareDialog, shareDialog.DxDJysLV5r(), shareContent, ShareDialog.Mode.NATIVE);
        ShareContentValidation.validateForNativeShare(shareContent);
        AppCall eyd3OXAZgV = shareDialog.eyd3OXAZgV();
        boolean shouldFailOnDataError = shareDialog.getShouldFailOnDataError();
        DialogFeature access$getFeature = ShareDialog.Companion.getClass();
        if (access$getFeature == null) {
            return null;
        }
        DialogPresenter.setupAppCallForNativeDialog(eyd3OXAZgV, new ShareDialog$NativeHandler$createAppCall$1(eyd3OXAZgV, shareContent, shouldFailOnDataError), access$getFeature);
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
