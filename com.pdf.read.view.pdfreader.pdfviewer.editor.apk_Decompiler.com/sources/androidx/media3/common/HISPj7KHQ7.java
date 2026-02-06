package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.DrmInitData;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new DrmInitData.SchemeData(parcel);
    }

    public final Object[] newArray(int i) {
        return new DrmInitData.SchemeData[i];
    }
}
