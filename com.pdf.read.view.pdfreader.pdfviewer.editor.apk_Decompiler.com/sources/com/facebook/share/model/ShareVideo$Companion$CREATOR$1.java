package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ShareVideo$Companion$CREATOR$1 implements Parcelable.Creator<ShareVideo> {
    @NotNull
    public ShareVideo createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new ShareVideo(parcel);
    }

    @NotNull
    public ShareVideo[] newArray(int i) {
        return new ShareVideo[i];
    }
}
