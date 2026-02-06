package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.TwoStatePreference;

public final class cWbN6pumKk implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new TwoStatePreference.SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new TwoStatePreference.SavedState[i];
    }
}
