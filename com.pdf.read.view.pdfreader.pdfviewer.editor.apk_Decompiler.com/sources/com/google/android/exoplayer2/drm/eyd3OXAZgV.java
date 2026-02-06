package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.drm.DrmInitData;

public final class eyd3OXAZgV implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new DrmInitData.SchemeData(parcel);
    }

    public final Object[] newArray(int i) {
        return new DrmInitData.SchemeData[i];
    }
}
