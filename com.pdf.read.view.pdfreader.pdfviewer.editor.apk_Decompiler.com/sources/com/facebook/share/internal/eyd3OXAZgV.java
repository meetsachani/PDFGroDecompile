package com.facebook.share.internal;

import com.facebook.FacebookException;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareVideoContent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV extends ShareContentValidation.Validator {
    public final void validate(ShareVideoContent shareVideoContent) {
        C8255OooO0o0.OooOOO0(shareVideoContent, "videoContent");
        throw new FacebookException("Cannot share ShareVideoContent via web sharing dialogs");
    }

    public final void validate(ShareMediaContent shareMediaContent) {
        C8255OooO0o0.OooOOO0(shareMediaContent, "mediaContent");
        throw new FacebookException("Cannot share ShareMediaContent via web sharing dialogs");
    }

    public final void validate(SharePhoto sharePhoto) {
        C8255OooO0o0.OooOOO0(sharePhoto, AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO);
        ShareContentValidation.access$validatePhotoForWebDialog(ShareContentValidation.INSTANCE, sharePhoto, this);
    }
}
