package com.facebook.share.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareContentValidation {
    @NotNull
    public static final ShareContentValidation INSTANCE = new Object();
    @NotNull
    private static final Validator apiValidator = new Validator();
    @NotNull
    private static final Validator defaultValidator = new Validator();
    @NotNull
    private static final Validator storyValidator = new Validator();
    @NotNull
    private static final Validator webShareValidator = new Validator();

    public static class Validator {
        public void validate(@NotNull ShareLinkContent shareLinkContent) {
            C8255OooO0o0.OooOOO0(shareLinkContent, "linkContent");
            ShareContentValidation.access$validateLinkContent(ShareContentValidation.INSTANCE, shareLinkContent, this);
        }

        public void validate(@NotNull SharePhotoContent sharePhotoContent) {
            C8255OooO0o0.OooOOO0(sharePhotoContent, "photoContent");
            ShareContentValidation.access$validatePhotoContent(ShareContentValidation.INSTANCE, sharePhotoContent, this);
        }

        public void validate(@NotNull ShareVideoContent shareVideoContent) {
            C8255OooO0o0.OooOOO0(shareVideoContent, "videoContent");
            ShareContentValidation.access$validateVideoContent(ShareContentValidation.INSTANCE, shareVideoContent, this);
        }

        public void validate(@NotNull ShareMediaContent shareMediaContent) {
            C8255OooO0o0.OooOOO0(shareMediaContent, "mediaContent");
            ShareContentValidation.access$validateMediaContent(ShareContentValidation.INSTANCE, shareMediaContent, this);
        }

        public void validate(@NotNull ShareCameraEffectContent shareCameraEffectContent) {
            C8255OooO0o0.OooOOO0(shareCameraEffectContent, "cameraEffectContent");
            ShareContentValidation.access$validateCameraEffectContent(ShareContentValidation.INSTANCE, shareCameraEffectContent);
        }

        public void validate(@NotNull SharePhoto sharePhoto) {
            C8255OooO0o0.OooOOO0(sharePhoto, AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO);
            ShareContentValidation.access$validatePhotoForNativeDialog(ShareContentValidation.INSTANCE, sharePhoto, this);
        }

        public void validate(@Nullable ShareVideo shareVideo) {
            ShareContentValidation.access$validateVideo(ShareContentValidation.INSTANCE, shareVideo, this);
        }

        public void validate(@NotNull ShareMedia<?, ?> shareMedia) {
            C8255OooO0o0.OooOOO0(shareMedia, "medium");
            ShareContentValidation.validateMedium(shareMedia, this);
        }

        public void validate(@Nullable ShareStoryContent shareStoryContent) {
            ShareContentValidation.access$validateStoryContent(ShareContentValidation.INSTANCE, shareStoryContent, this);
        }
    }

    public static void HISPj7KHQ7(ShareContent shareContent, Validator validator) {
        if (shareContent == null) {
            throw new FacebookException("Must provide non-null content to share");
        } else if (shareContent instanceof ShareLinkContent) {
            validator.validate((ShareLinkContent) shareContent);
        } else if (shareContent instanceof SharePhotoContent) {
            validator.validate((SharePhotoContent) shareContent);
        } else if (shareContent instanceof ShareVideoContent) {
            validator.validate((ShareVideoContent) shareContent);
        } else if (shareContent instanceof ShareMediaContent) {
            validator.validate((ShareMediaContent) shareContent);
        } else if (shareContent instanceof ShareCameraEffectContent) {
            validator.validate((ShareCameraEffectContent) shareContent);
        } else if (shareContent instanceof ShareStoryContent) {
            validator.validate((ShareStoryContent) shareContent);
        }
    }

    public static final void access$validateCameraEffectContent(ShareContentValidation shareContentValidation, ShareCameraEffectContent shareCameraEffectContent) {
        shareContentValidation.getClass();
        if (Utility.isNullOrEmpty(shareCameraEffectContent.getEffectId())) {
            throw new FacebookException("Must specify a non-empty effectId");
        }
    }

    public static final void access$validateLinkContent(ShareContentValidation shareContentValidation, ShareLinkContent shareLinkContent, Validator validator) {
        shareContentValidation.getClass();
        Uri contentUrl = shareLinkContent.getContentUrl();
        if (contentUrl != null && !Utility.isWebUri(contentUrl)) {
            throw new FacebookException("Content Url must be an http:// or https:// url");
        }
    }

    public static final void access$validateMediaContent(ShareContentValidation shareContentValidation, ShareMediaContent shareMediaContent, Validator validator) {
        shareContentValidation.getClass();
        List<ShareMedia<?, ?>> media = shareMediaContent.getMedia();
        if (media == null || media.isEmpty()) {
            throw new FacebookException("Must specify at least one medium in ShareMediaContent.");
        } else if (media.size() <= 6) {
            for (ShareMedia<?, ?> validate : media) {
                validator.validate(validate);
            }
        } else {
            throw new FacebookException(String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1)));
        }
    }

    public static final void access$validatePhotoContent(ShareContentValidation shareContentValidation, SharePhotoContent sharePhotoContent, Validator validator) {
        shareContentValidation.getClass();
        List<SharePhoto> photos = sharePhotoContent.getPhotos();
        if (photos == null || photos.isEmpty()) {
            throw new FacebookException("Must specify at least one Photo in SharePhotoContent.");
        } else if (photos.size() <= 6) {
            for (SharePhoto validate : photos) {
                validator.validate(validate);
            }
        } else {
            throw new FacebookException(String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1)));
        }
    }

    public static final void access$validatePhotoForApi(ShareContentValidation shareContentValidation, SharePhoto sharePhoto, Validator validator) {
        shareContentValidation.getClass();
        if (sharePhoto != null) {
            Bitmap bitmap = sharePhoto.getBitmap();
            Uri imageUrl = sharePhoto.getImageUrl();
            if (bitmap == null && imageUrl == null) {
                throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
            }
            Bitmap bitmap2 = sharePhoto.getBitmap();
            Uri imageUrl2 = sharePhoto.getImageUrl();
            if (bitmap2 == null && Utility.isWebUri(imageUrl2)) {
                throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
            }
            return;
        }
        throw new FacebookException("Cannot share a null SharePhoto");
    }

    public static final void access$validatePhotoForNativeDialog(ShareContentValidation shareContentValidation, SharePhoto sharePhoto, Validator validator) {
        shareContentValidation.getClass();
        if (sharePhoto != null) {
            Bitmap bitmap = sharePhoto.getBitmap();
            Uri imageUrl = sharePhoto.getImageUrl();
            if (bitmap == null && imageUrl == null) {
                throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
            }
            Bitmap bitmap2 = sharePhoto.getBitmap();
            Uri imageUrl2 = sharePhoto.getImageUrl();
            if (bitmap2 == null && Utility.isWebUri(imageUrl2)) {
                throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
            } else if (sharePhoto.getBitmap() != null || !Utility.isWebUri(sharePhoto.getImageUrl())) {
                Validate.hasContentProvider(FacebookSdk.getApplicationContext());
            }
        } else {
            throw new FacebookException("Cannot share a null SharePhoto");
        }
    }

    public static final void access$validatePhotoForWebDialog(ShareContentValidation shareContentValidation, SharePhoto sharePhoto, Validator validator) {
        shareContentValidation.getClass();
        if (sharePhoto != null) {
            Bitmap bitmap = sharePhoto.getBitmap();
            Uri imageUrl = sharePhoto.getImageUrl();
            if (bitmap == null && imageUrl == null) {
                throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
            }
            return;
        }
        throw new FacebookException("Cannot share a null SharePhoto");
    }

    public static final void access$validateStoryContent(ShareContentValidation shareContentValidation, ShareStoryContent shareStoryContent, Validator validator) {
        shareContentValidation.getClass();
        if (shareStoryContent == null || (shareStoryContent.getBackgroundAsset() == null && shareStoryContent.getStickerAsset() == null)) {
            throw new FacebookException("Must pass the Facebook app a background asset, a sticker asset, or both");
        }
        if (shareStoryContent.getBackgroundAsset() != null) {
            validator.validate(shareStoryContent.getBackgroundAsset());
        }
        if (shareStoryContent.getStickerAsset() != null) {
            validator.validate(shareStoryContent.getStickerAsset());
        }
    }

    public static final void access$validateVideo(ShareContentValidation shareContentValidation, ShareVideo shareVideo, Validator validator) {
        shareContentValidation.getClass();
        if (shareVideo != null) {
            Uri localUrl = shareVideo.getLocalUrl();
            if (localUrl == null) {
                throw new FacebookException("ShareVideo does not have a LocalUrl specified");
            } else if (!Utility.isContentUri(localUrl) && !Utility.isFileUri(localUrl)) {
                throw new FacebookException("ShareVideo must reference a video that is on the device");
            }
        } else {
            throw new FacebookException("Cannot share a null ShareVideo");
        }
    }

    public static final void access$validateVideoContent(ShareContentValidation shareContentValidation, ShareVideoContent shareVideoContent, Validator validator) {
        shareContentValidation.getClass();
        validator.validate(shareVideoContent.getVideo());
        SharePhoto previewPhoto = shareVideoContent.getPreviewPhoto();
        if (previewPhoto != null) {
            validator.validate(previewPhoto);
        }
    }

    public static final void validateForApiShare(@Nullable ShareContent<?, ?> shareContent) {
        ShareContentValidation shareContentValidation = INSTANCE;
        Validator validator = apiValidator;
        shareContentValidation.getClass();
        HISPj7KHQ7(shareContent, validator);
    }

    public static final void validateForMessage(@Nullable ShareContent<?, ?> shareContent) {
        ShareContentValidation shareContentValidation = INSTANCE;
        Validator validator = defaultValidator;
        shareContentValidation.getClass();
        HISPj7KHQ7(shareContent, validator);
    }

    public static final void validateForNativeShare(@Nullable ShareContent<?, ?> shareContent) {
        ShareContentValidation shareContentValidation = INSTANCE;
        Validator validator = defaultValidator;
        shareContentValidation.getClass();
        HISPj7KHQ7(shareContent, validator);
    }

    public static final void validateForStoryShare(@Nullable ShareContent<?, ?> shareContent) {
        ShareContentValidation shareContentValidation = INSTANCE;
        Validator validator = storyValidator;
        shareContentValidation.getClass();
        HISPj7KHQ7(shareContent, validator);
    }

    public static final void validateForWebShare(@Nullable ShareContent<?, ?> shareContent) {
        ShareContentValidation shareContentValidation = INSTANCE;
        Validator validator = webShareValidator;
        shareContentValidation.getClass();
        HISPj7KHQ7(shareContent, validator);
    }

    public static final void validateMedium(@NotNull ShareMedia<?, ?> shareMedia, @NotNull Validator validator) {
        C8255OooO0o0.OooOOO0(shareMedia, "medium");
        C8255OooO0o0.OooOOO0(validator, "validator");
        if (shareMedia instanceof SharePhoto) {
            validator.validate((SharePhoto) shareMedia);
        } else if (shareMedia instanceof ShareVideo) {
            validator.validate((ShareVideo) shareMedia);
        } else {
            throw new FacebookException(String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{shareMedia.getClass().getSimpleName()}, 1)));
        }
    }
}
