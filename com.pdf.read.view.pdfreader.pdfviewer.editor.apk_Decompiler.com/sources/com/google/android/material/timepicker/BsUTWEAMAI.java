package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;

public final class BsUTWEAMAI implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new TimeModel(parcel);
    }

    public final Object[] newArray(int i) {
        return new TimeModel[i];
    }
}
