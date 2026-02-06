package com.google.android.material.button;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.button.MaterialButton;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new MaterialButton.SavedState(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new MaterialButton.SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new MaterialButton.SavedState(parcel, (ClassLoader) null);
    }
}
