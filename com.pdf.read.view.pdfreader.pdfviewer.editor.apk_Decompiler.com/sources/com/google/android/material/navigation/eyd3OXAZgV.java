package com.google.android.material.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.navigation.NavigationView;

public final class eyd3OXAZgV implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new NavigationView.SavedState(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new NavigationView.SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new NavigationView.SavedState(parcel, (ClassLoader) null);
    }
}
