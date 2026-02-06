package com.google.android.material.bottomappbar;

import android.os.Parcel;
import android.os.Parcelable;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new BottomAppBar$SavedState(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new BottomAppBar$SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new BottomAppBar$SavedState(parcel, (ClassLoader) null);
    }
}
