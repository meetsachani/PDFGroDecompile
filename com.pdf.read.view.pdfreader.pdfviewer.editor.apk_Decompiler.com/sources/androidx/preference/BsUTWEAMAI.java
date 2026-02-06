package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.PreferenceGroup;

public final class BsUTWEAMAI implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new PreferenceGroup.SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new PreferenceGroup.SavedState[i];
    }
}
