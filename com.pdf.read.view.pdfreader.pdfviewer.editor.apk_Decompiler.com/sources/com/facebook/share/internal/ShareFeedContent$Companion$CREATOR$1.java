package com.facebook.share.internal;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ShareFeedContent$Companion$CREATOR$1 implements Parcelable.Creator<ShareFeedContent> {
    @NotNull
    public ShareFeedContent createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        return new ShareFeedContent(parcel);
    }

    @NotNull
    public ShareFeedContent[] newArray(int i) {
        return new ShareFeedContent[i];
    }
}
