package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.CheckableImageButton;

public final class HISPj7KHQ7 implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new CheckableImageButton.SavedState(parcel, classLoader);
    }

    public final Object[] newArray(int i) {
        return new CheckableImageButton.SavedState[i];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new CheckableImageButton.SavedState(parcel, (ClassLoader) null);
    }
}
