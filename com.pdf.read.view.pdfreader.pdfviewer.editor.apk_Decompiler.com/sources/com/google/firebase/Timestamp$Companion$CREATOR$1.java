package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Timestamp$Companion$CREATOR$1 implements Parcelable.Creator<Timestamp> {
    public Timestamp createFromParcel(Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new Timestamp(parcel.readLong(), parcel.readInt());
    }

    public Timestamp[] newArray(int i) {
        return new Timestamp[i];
    }
}
