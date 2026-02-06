package com.google.android.material.search;

import android.os.Parcel;
import android.os.Parcelable;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new SearchBar$SavedState(parcel, classLoader);
            default:
                return new SearchView$SavedState(parcel, classLoader);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new SearchBar$SavedState[i];
            default:
                return new SearchView$SavedState[i];
        }
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new SearchBar$SavedState(parcel, (ClassLoader) null);
            default:
                return new SearchView$SavedState(parcel, (ClassLoader) null);
        }
    }
}
