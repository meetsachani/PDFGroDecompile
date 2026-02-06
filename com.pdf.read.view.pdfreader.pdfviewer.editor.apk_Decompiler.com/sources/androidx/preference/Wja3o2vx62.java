package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.ListPreference;

public final class Wja3o2vx62 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new ListPreference.SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new ListPreference.SavedState[i];
    }
}
