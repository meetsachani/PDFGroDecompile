package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;

public final class Wja3o2vx62 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new SlowMotionData.Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
    }

    public final Object[] newArray(int i) {
        return new SlowMotionData.Segment[i];
    }
}
