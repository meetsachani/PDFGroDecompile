package com.google.android.material.sidesheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new SideSheetBehavior.SavedState(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new SideSheetBehavior.SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new SideSheetBehavior.SavedState(parcel, (ClassLoader) null);
    }
}
