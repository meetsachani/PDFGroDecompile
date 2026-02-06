package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ShareHashtag$Companion$CREATOR$1 implements Parcelable.Creator<ShareHashtag> {
    @NotNull
    public ShareHashtag createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new ShareHashtag(parcel);
    }

    @NotNull
    public ShareHashtag[] newArray(int i) {
        return new ShareHashtag[i];
    }
}
