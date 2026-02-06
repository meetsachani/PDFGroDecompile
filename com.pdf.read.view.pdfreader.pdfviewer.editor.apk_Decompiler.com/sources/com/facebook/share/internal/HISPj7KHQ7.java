package com.facebook.share.internal;

import com.facebook.FacebookException;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.Utility;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareVideoContent;
import java.util.Collection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends ShareContentValidation.Validator {
    public final void validate(SharePhoto sharePhoto) {
        C8255OooO0o0.OooOOO0(sharePhoto, AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO);
        ShareContentValidation.access$validatePhotoForApi(ShareContentValidation.INSTANCE, sharePhoto, this);
    }

    public final void validate(ShareVideoContent shareVideoContent) {
        C8255OooO0o0.OooOOO0(shareVideoContent, "videoContent");
        if (!Utility.isNullOrEmpty(shareVideoContent.getPlaceId())) {
            throw new FacebookException("Cannot share video content with place IDs using the share api");
        } else if (!Utility.isNullOrEmpty((Collection<?>) shareVideoContent.getPeopleIds())) {
            throw new FacebookException("Cannot share video content with people IDs using the share api");
        } else if (!Utility.isNullOrEmpty(shareVideoContent.getRef())) {
            throw new FacebookException("Cannot share video content with referrer URL using the share api");
        }
    }

    public final void validate(ShareMediaContent shareMediaContent) {
        C8255OooO0o0.OooOOO0(shareMediaContent, "mediaContent");
        throw new FacebookException("Cannot share ShareMediaContent using the share api");
    }

    public final void validate(ShareLinkContent shareLinkContent) {
        C8255OooO0o0.OooOOO0(shareLinkContent, "linkContent");
        if (!Utility.isNullOrEmpty(shareLinkContent.getQuote())) {
            throw new FacebookException("Cannot share link content with quote using the share api");
        }
    }
}
