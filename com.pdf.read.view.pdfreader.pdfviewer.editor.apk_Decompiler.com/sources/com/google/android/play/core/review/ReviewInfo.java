package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator<ReviewInfo> CREATOR = new Object();

    public abstract PendingIntent HISPj7KHQ7();

    public final int describeContents() {
        return 0;
    }

    public abstract boolean eyd3OXAZgV();

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(HISPj7KHQ7(), 0);
        parcel.writeInt(eyd3OXAZgV() ? 1 : 0);
    }
}
