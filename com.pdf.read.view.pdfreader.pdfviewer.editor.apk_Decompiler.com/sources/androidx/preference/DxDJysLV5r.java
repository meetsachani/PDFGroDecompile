package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.Preference;

public final class DxDJysLV5r implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new Preference.BaseSavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new Preference.BaseSavedState[i];
    }
}
