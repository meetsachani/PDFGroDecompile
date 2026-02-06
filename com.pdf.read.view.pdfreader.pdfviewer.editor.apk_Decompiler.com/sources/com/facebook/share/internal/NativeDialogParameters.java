package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.Utility;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class NativeDialogParameters {
    @NotNull
    public static final NativeDialogParameters INSTANCE = new Object();

    public static Bundle HISPj7KHQ7(ShareContent shareContent, boolean z) {
        Bundle bundle = new Bundle();
        Utility.putUri(bundle, ShareConstants.CONTENT_URL, shareContent.getContentUrl());
        Utility.putNonEmptyString(bundle, ShareConstants.PLACE_ID, shareContent.getPlaceId());
        Utility.putNonEmptyString(bundle, ShareConstants.PAGE_ID, shareContent.getPageId());
        Utility.putNonEmptyString(bundle, ShareConstants.REF, shareContent.getRef());
        Utility.putNonEmptyString(bundle, ShareConstants.REF, shareContent.getRef());
        bundle.putBoolean(ShareConstants.DATA_FAILURES_FATAL, z);
        Collection peopleIds = shareContent.getPeopleIds();
        if (peopleIds != null && !peopleIds.isEmpty()) {
            bundle.putStringArrayList(ShareConstants.PEOPLE_IDS, new ArrayList(peopleIds));
        }
        ShareHashtag shareHashtag = shareContent.getShareHashtag();
        Utility.putNonEmptyString(bundle, ShareConstants.HASHTAG, shareHashtag != null ? shareHashtag.getHashtag() : null);
        return bundle;
    }

    @Nullable
    public static final Bundle create(@NotNull UUID uuid, @NotNull ShareContent<?, ?> shareContent, boolean z) {
        Bundle HISPj7KHQ7;
        Bundle HISPj7KHQ72;
        C8255OooO0o0.OooOOO0(uuid, "callId");
        C8255OooO0o0.OooOOO0(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            ShareLinkContent shareLinkContent = (ShareLinkContent) shareContent;
            INSTANCE.getClass();
            Bundle HISPj7KHQ73 = HISPj7KHQ7(shareLinkContent, z);
            Utility.putNonEmptyString(HISPj7KHQ73, ShareConstants.QUOTE, shareLinkContent.getQuote());
            Utility.putUri(HISPj7KHQ73, ShareConstants.MESSENGER_URL, shareLinkContent.getContentUrl());
            Utility.putUri(HISPj7KHQ73, ShareConstants.TARGET_DISPLAY, shareLinkContent.getContentUrl());
            return HISPj7KHQ73;
        }
        if (shareContent instanceof SharePhotoContent) {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            Collection photoUrls = ShareInternalUtility.getPhotoUrls(sharePhotoContent, uuid);
            if (photoUrls == null) {
                photoUrls = EmptyList.INSTANCE;
            }
            INSTANCE.getClass();
            HISPj7KHQ72 = HISPj7KHQ7(sharePhotoContent, z);
            HISPj7KHQ72.putStringArrayList(ShareConstants.PHOTOS, new ArrayList(photoUrls));
        } else {
            if (shareContent instanceof ShareVideoContent) {
                ShareVideoContent shareVideoContent = (ShareVideoContent) shareContent;
                String videoUrl = ShareInternalUtility.getVideoUrl(shareVideoContent, uuid);
                INSTANCE.getClass();
                HISPj7KHQ7 = HISPj7KHQ7(shareVideoContent, z);
                Utility.putNonEmptyString(HISPj7KHQ7, ShareConstants.TITLE, shareVideoContent.getContentTitle());
                Utility.putNonEmptyString(HISPj7KHQ7, ShareConstants.DESCRIPTION, shareVideoContent.getContentDescription());
                Utility.putNonEmptyString(HISPj7KHQ7, ShareConstants.VIDEO_URL, videoUrl);
            } else if (shareContent instanceof ShareMediaContent) {
                ShareMediaContent shareMediaContent = (ShareMediaContent) shareContent;
                Collection mediaInfos = ShareInternalUtility.getMediaInfos(shareMediaContent, uuid);
                if (mediaInfos == null) {
                    mediaInfos = EmptyList.INSTANCE;
                }
                INSTANCE.getClass();
                HISPj7KHQ72 = HISPj7KHQ7(shareMediaContent, z);
                HISPj7KHQ72.putParcelableArrayList(ShareConstants.MEDIA, new ArrayList(mediaInfos));
            } else if (shareContent instanceof ShareCameraEffectContent) {
                ShareCameraEffectContent shareCameraEffectContent = (ShareCameraEffectContent) shareContent;
                Bundle textureUrlBundle = ShareInternalUtility.getTextureUrlBundle(shareCameraEffectContent, uuid);
                INSTANCE.getClass();
                HISPj7KHQ7 = HISPj7KHQ7(shareCameraEffectContent, z);
                Utility.putNonEmptyString(HISPj7KHQ7, ShareConstants.EFFECT_ID, shareCameraEffectContent.getEffectId());
                if (textureUrlBundle != null) {
                    HISPj7KHQ7.putBundle(ShareConstants.EFFECT_TEXTURES, textureUrlBundle);
                }
                try {
                    JSONObject convertToJSON = CameraEffectJSONUtility.convertToJSON(shareCameraEffectContent.getArguments());
                    if (convertToJSON != null) {
                        Utility.putNonEmptyString(HISPj7KHQ7, ShareConstants.EFFECT_ARGS, convertToJSON.toString());
                    }
                } catch (JSONException e) {
                    throw new FacebookException("Unable to create a JSON Object from the provided CameraEffectArguments: " + e.getMessage());
                }
            } else if (!(shareContent instanceof ShareStoryContent)) {
                return null;
            } else {
                ShareStoryContent shareStoryContent = (ShareStoryContent) shareContent;
                Bundle backgroundAssetMediaInfo = ShareInternalUtility.getBackgroundAssetMediaInfo(shareStoryContent, uuid);
                Bundle stickerUrl = ShareInternalUtility.getStickerUrl(shareStoryContent, uuid);
                INSTANCE.getClass();
                HISPj7KHQ7 = HISPj7KHQ7(shareStoryContent, z);
                if (backgroundAssetMediaInfo != null) {
                    HISPj7KHQ7.putParcelable(ShareConstants.STORY_BG_ASSET, backgroundAssetMediaInfo);
                }
                if (stickerUrl != null) {
                    HISPj7KHQ7.putParcelable(ShareConstants.STORY_INTERACTIVE_ASSET_URI, stickerUrl);
                }
                Collection backgroundColorList = shareStoryContent.getBackgroundColorList();
                if (backgroundColorList != null && !backgroundColorList.isEmpty()) {
                    HISPj7KHQ7.putStringArrayList(ShareConstants.STORY_INTERACTIVE_COLOR_LIST, new ArrayList(backgroundColorList));
                }
                Utility.putNonEmptyString(HISPj7KHQ7, ShareConstants.STORY_DEEP_LINK_URL, shareStoryContent.getAttributionLink());
            }
            return HISPj7KHQ7;
        }
        return HISPj7KHQ72;
    }
}
