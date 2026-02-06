package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.internal.Utility;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareVideoContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LegacyNativeDialogParameters {
    @NotNull
    public static final LegacyNativeDialogParameters INSTANCE = new Object();

    public static Bundle HISPj7KHQ7(ShareContent shareContent, boolean z) {
        Bundle bundle = new Bundle();
        Utility.putUri(bundle, ShareConstants.LEGACY_LINK, shareContent.getContentUrl());
        Utility.putNonEmptyString(bundle, ShareConstants.LEGACY_PLACE_TAG, shareContent.getPlaceId());
        Utility.putNonEmptyString(bundle, ShareConstants.LEGACY_REF, shareContent.getRef());
        bundle.putBoolean(ShareConstants.LEGACY_DATA_FAILURES_FATAL, z);
        Collection peopleIds = shareContent.getPeopleIds();
        if (peopleIds != null && !peopleIds.isEmpty()) {
            bundle.putStringArrayList(ShareConstants.LEGACY_FRIEND_TAGS, new ArrayList(peopleIds));
        }
        return bundle;
    }

    @Nullable
    public static final Bundle create(@NotNull UUID uuid, @NotNull ShareContent<?, ?> shareContent, boolean z) {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        C8255OooO0o0.OooOOO0(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            INSTANCE.getClass();
            return HISPj7KHQ7((ShareLinkContent) shareContent, z);
        } else if (shareContent instanceof SharePhotoContent) {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            Collection photoUrls = ShareInternalUtility.getPhotoUrls(sharePhotoContent, uuid);
            if (photoUrls == null) {
                photoUrls = EmptyList.INSTANCE;
            }
            INSTANCE.getClass();
            Bundle HISPj7KHQ7 = HISPj7KHQ7(sharePhotoContent, z);
            HISPj7KHQ7.putStringArrayList(ShareConstants.LEGACY_PHOTOS, new ArrayList(photoUrls));
            return HISPj7KHQ7;
        } else {
            boolean z2 = shareContent instanceof ShareVideoContent;
            return null;
        }
    }
}
