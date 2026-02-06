package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable;

public final class DxDJysLV5r implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new SearchView$SavedState(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new SearchView$SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new SearchView$SavedState(parcel, (ClassLoader) null);
    }
}
