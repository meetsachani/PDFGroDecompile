package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.SeekBarPreference;

public final class R7N8DF4OVS implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new SeekBarPreference.SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new SeekBarPreference.SavedState[i];
    }
}
