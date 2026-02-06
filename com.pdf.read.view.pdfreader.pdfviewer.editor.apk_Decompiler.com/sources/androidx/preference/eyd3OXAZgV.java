package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.MultiSelectListPreference;

public final class eyd3OXAZgV implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new MultiSelectListPreference.SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new MultiSelectListPreference.SavedState[i];
    }
}
