package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ShareLinkContent$Companion$CREATOR$1 implements Parcelable.Creator<ShareLinkContent> {
    @NotNull
    public ShareLinkContent createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new ShareLinkContent(parcel);
    }

    @NotNull
    public ShareLinkContent[] newArray(int i) {
        return new ShareLinkContent[i];
    }
}
