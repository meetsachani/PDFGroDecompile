package androidx.slidingpanelayout.widget;

import android.os.Parcel;
import android.os.Parcelable;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new SlidingPaneLayout$SavedState(parcel);
    }

    public final Object[] newArray(int i) {
        return new SlidingPaneLayout$SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new SlidingPaneLayout$SavedState(parcel);
    }
}
