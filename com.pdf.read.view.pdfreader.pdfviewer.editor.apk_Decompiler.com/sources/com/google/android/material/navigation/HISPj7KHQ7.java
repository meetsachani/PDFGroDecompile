package com.google.android.material.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.ParcelableSparseArray;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.android.material.navigation.NavigationBarPresenter$SavedState] */
    public final Object createFromParcel(Parcel parcel) {
        ? obj = new Object();
        obj.o0000OO0 = parcel.readInt();
        obj.o0000OO = (ParcelableSparseArray) parcel.readParcelable(NavigationBarPresenter$SavedState.class.getClassLoader());
        return obj;
    }

    public final Object[] newArray(int i) {
        return new NavigationBarPresenter$SavedState[i];
    }
}
