package androidx.preference;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.EditTextPreference;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new EditTextPreference.SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new EditTextPreference.SavedState[i];
    }
}
