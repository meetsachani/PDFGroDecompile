package com.facebook.share.widget;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.AppCall;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.NativeAppCallAttachmentStore;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.internal.WebDialogParameters;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.widget.ShareDialog;
import java.util.ArrayList;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ ShareDialog HISPj7KHQ7;
    @NotNull
    private Object mode = ShareDialog.Mode.WEB;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(ShareDialog shareDialog) {
        super(shareDialog);
        this.HISPj7KHQ7 = shareDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        return ShareDialog.Companion.access$canShowWebCheck(ShareDialog.Companion, shareContent);
    }

    public final AppCall createAppCall(Object obj) {
        Bundle bundle;
        ShareContent shareContent = (ShareContent) obj;
        C8255OooO0o0.OooOOO0(shareContent, "content");
        ShareDialog shareDialog = this.HISPj7KHQ7;
        ShareDialog.access$logDialogShare(shareDialog, shareDialog.DxDJysLV5r(), shareContent, ShareDialog.Mode.WEB);
        AppCall eyd3OXAZgV = shareDialog.eyd3OXAZgV();
        ShareContentValidation.validateForWebShare(shareContent);
        boolean z = shareContent instanceof ShareLinkContent;
        String str = null;
        if (z) {
            bundle = WebDialogParameters.create((ShareLinkContent) shareContent);
        } else if (!(shareContent instanceof SharePhotoContent)) {
            return null;
        } else {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            UUID callId = eyd3OXAZgV.getCallId();
            SharePhotoContent.Builder readFrom = new SharePhotoContent.Builder().readFrom(sharePhotoContent);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = sharePhotoContent.getPhotos().size();
            for (int i = 0; i < size; i++) {
                SharePhoto sharePhoto = sharePhotoContent.getPhotos().get(i);
                Bitmap bitmap = sharePhoto.getBitmap();
                if (bitmap != null) {
                    NativeAppCallAttachmentStore.Attachment createAttachment = NativeAppCallAttachmentStore.createAttachment(callId, bitmap);
                    sharePhoto = new SharePhoto.Builder().readFrom(sharePhoto).setImageUrl(Uri.parse(createAttachment.getAttachmentUrl())).setBitmap((Bitmap) null).build();
                    arrayList2.add(createAttachment);
                }
                arrayList.add(sharePhoto);
            }
            readFrom.setPhotos(arrayList);
            NativeAppCallAttachmentStore.addAttachments(arrayList2);
            bundle = WebDialogParameters.create(readFrom.build());
        }
        if (z || (shareContent instanceof SharePhotoContent)) {
            str = "share";
        }
        DialogPresenter.setupAppCallForWebDialog(eyd3OXAZgV, str, bundle);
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
